/* Copyright (C) 2026 Daemon Deck contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 * Local read-only Zepp app bridge. No network or mission-writing operations.
 */
package nodomain.freeyourgadget.gadgetbridge.service.devices.huami.zeppos.services;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class DaemonWatchBridge {
    public static final int APP_ID=12583001;
    private static final int DEVICE_PORT=20, SIDE_PORT=1;
    private DaemonWatchBridge(){}
    public static boolean accepts(byte[] p){
        if(p==null||p.length<16||p.length>3600||p[0]!=1||p[1]!=1)return false;
        ByteBuffer b=ByteBuffer.wrap(p).order(ByteOrder.LITTLE_ENDIAN);
        return b.getInt(8)==APP_ID&&b.getShort(4)==DEVICE_PORT;
    }
    public static byte[] receive(Context context,byte[] p){
        if(!accepts(p))return null;
        // Only contact the signature-protected provider for this app's messages.
        String snapshot=null;String error="sharing_disabled";
        try(Cursor c=context.getContentResolver().query(Uri.parse("content://app.daemon.deck.watch/snapshot"),null,null,null,null)){
            if(c!=null&&c.moveToFirst()){snapshot=c.getString(0);error="open_phone";}
        }catch(SecurityException e){error="bridge_denied";}
        catch(Exception e){error="open_phone";}
        return reply(p,snapshot,error,System.currentTimeMillis());
    }
    static byte[] reply(byte[] p,String snapshot,String error,long now){
        if(!accepts(p))return null;
        int type=ByteBuffer.wrap(p).order(ByteOrder.LITTLE_ENDIAN).getShort(2)&0xffff;
        if(type==1)return encode(1,"");
        if(type!=4)return null;
        try{
            JSONObject request=new JSONObject(new String(p,16,p.length-16,StandardCharsets.UTF_8));
            if(request.optInt("v")!=1||!"list".equals(request.optString("op")))return null;
            String mode=request.getString("mode");int page=request.getInt("page"),seq=request.getInt("seq");
            if(!("today".equals(mode)||"all".equals(mode))||page<0||page>3334||seq<0)return null;
            JSONObject out=new JSONObject().put("v",1).put("op","list").put("seq",seq).put("mode",mode).put("page",page);
            if(snapshot==null||snapshot.isEmpty())return encode(4,out.put("error",error).toString());
            JSONObject data=new JSONObject(snapshot);
            if(data.getInt("version")!=1)return encode(4,out.put("error","open_phone").toString());
            SimpleDateFormat day=new SimpleDateFormat("yyyy-MM-dd",Locale.US),label=new SimpleDateFormat("MMM d HH:mm",Locale.US);
            String today=day.format(new Date(now));JSONArray all=data.getJSONArray("rows"),filtered=new JSONArray(),rows=new JSONArray();
            // Provider projection is already sorted by the same effective deadline as the phone.
            for(int i=0;i<all.length();i++){
                JSONObject r=all.getJSONObject(i);Date due=parseDate(r.optString("due"));
                if("all".equals(mode)||!r.optBoolean("repeatable")&&due!=null&&today.equals(day.format(due)))filtered.put(r);
            }
            for(int i=page*3;i<Math.min(filtered.length(),page*3+3);i++){
                JSONObject r=filtered.getJSONObject(i);Date due=parseDate(r.optString("due"));
                String title=r.getString("title");if(title.length()>240){int end=239;if(Character.isHighSurrogate(title.charAt(end-1)))end--;title=title.substring(0,end)+"…";}
                rows.put(new JSONObject().put("id",shortId(r.getString("id"))).put("title",title).put("kind",r.optString("kind","main"))
                    .put("overdue",due!=null&&due.getTime()<now).put("dueLabel",due==null?"Any time":label.format(due)));
            }
            return encode(4,out.put("rows",rows).put("total",filtered.length()).put("updatedAt",data.getLong("updatedAt")).toString());
        }catch(Exception e){return null;}
    }
    private static String shortId(String id) throws Exception {
        if(id.length()<=80)return id;
        byte[] hash=java.security.MessageDigest.getInstance("SHA-256").digest(id.getBytes(StandardCharsets.UTF_8));
        StringBuilder out=new StringBuilder("hash:");
        for(byte b:hash)out.append(String.format(Locale.US,"%02x",b&255));
        return out.toString();
    }
    private static Date parseDate(String value){
        if(value==null||value.isEmpty())return null;
        try{return Date.from(java.time.Instant.parse(value));}catch(Exception e){return null;}
    }
    private static byte[] encode(int type,String text){
        byte[] utf8=text.getBytes(StandardCharsets.UTF_8);
        if(utf8.length>3584)return null;
        ByteBuffer b=ByteBuffer.allocate(16+utf8.length).order(ByteOrder.LITTLE_ENDIAN);
        b.put((byte)1).put((byte)1).putShort((short)type).putShort((short)DEVICE_PORT).putShort((short)SIDE_PORT).putInt(APP_ID).putInt(0).put(utf8);
        return b.array();
    }
}
