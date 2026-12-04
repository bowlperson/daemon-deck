/* Copyright (C) 2026 Daemon Deck contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 * Local signature-protected Zepp companion bridge; no network transport.
 */
package nodomain.freeyourgadget.gadgetbridge.service.devices.huami.zeppos.services;
import android.content.Context;
import android.net.Uri;
import org.json.JSONObject;
import java.nio.*;
import java.nio.charset.StandardCharsets;

public final class DaemonWatchBridge {
 public static final int APP_ID=12583001;
 private DaemonWatchBridge(){}
 public static boolean accepts(byte[] p){if(p==null||p.length<16||p.length>3600||p[0]!=1||p[1]!=1)return false;ByteBuffer b=ByteBuffer.wrap(p).order(ByteOrder.LITTLE_ENDIAN);return b.getInt(8)==APP_ID&&b.getShort(4)==20;}
 static byte[] handshake(byte[] p){return accepts(p)&&ByteBuffer.wrap(p).order(ByteOrder.LITTLE_ENDIAN).getShort(2)==1?encode(1,""):null;}
 static String requestJson(byte[] p){
  if(!accepts(p)||ByteBuffer.wrap(p).order(ByteOrder.LITTLE_ENDIAN).getShort(2)!=4)return null;
  try{String json=new String(p,16,p.length-16,StandardCharsets.UTF_8);JSONObject r=new JSONObject(json);if(r.optInt("v")!=1||r.getInt("seq")<0||!java.util.Arrays.asList("list","detail","complete","icon").contains(r.optString("op")))return null;return json;}catch(Exception e){return null;}
 }
 public static byte[] receive(Context context,byte[] p){
  byte[] hello=handshake(p);if(hello!=null)return hello;
  String json=requestJson(p);if(json==null)return null;
  try{android.os.Bundle response=context.getContentResolver().call(Uri.parse("content://app.daemon.deck.watch"),"watch",json,null);return response==null?null:encode(4,response.getString("json","{}"));}
  catch(Exception e){return encode(4,"{\"v\":1,\"error\":\"bridge_denied\"}");}
 }
 private static byte[] encode(int type,String text){byte[] utf8=text.getBytes(StandardCharsets.UTF_8);if(utf8.length>3584)return null;return ByteBuffer.allocate(16+utf8.length).order(ByteOrder.LITTLE_ENDIAN).put((byte)1).put((byte)1).putShort((short)type).putShort((short)20).putShort((short)1).putInt(APP_ID).putInt(0).put(utf8).array();}
}
