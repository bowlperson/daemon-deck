package app.daemon.deck;
import android.content.*;
import android.database.*;
import android.net.Uri;
import android.os.Bundle;
import org.json.*;
import java.util.*;
import java.text.SimpleDateFormat;
import java.nio.charset.StandardCharsets;

/** Signature-protected local protocol for the paired watch bridge. */
public class WatchProvider extends ContentProvider {
 public static final String AUTHORITY="app.daemon.deck.watch";
 @Override public boolean onCreate(){return true;}
 static boolean enabled(Context c){return c.getSharedPreferences("watch",0).getBoolean("enabled",false);}
 static void setEnabled(Context c,boolean value){synchronized(WatchStore.class){android.content.SharedPreferences.Editor e=c.getSharedPreferences("watch",0).edit().putBoolean("enabled",value);if(!value)e.remove("snapshot");e.commit();}}
 static boolean save(Context c,String json){return save(c,json,WatchStore.revision(c));}
 static boolean save(Context c,String json,long expected){synchronized(WatchStore.class){
  if(WatchStore.revision(c)!=expected)return false;
  if(!enabled(c)||json==null||json.length()>8*1024*1024)return false;
  try{
   JSONObject in=new JSONObject(json),out=new JSONObject();if(in.getInt("version")!=1)return false;
   JSONArray rows=in.getJSONArray("rows"),safe=new JSONArray();if(rows.length()>10000)return false;
   String[] keys={"id","title","due","kind","repeatable","seriesId","occurrence","uses","icon","border","steps","xp","coins"};
   for(int i=0;i<rows.length();i++){JSONObject r=rows.getJSONObject(i),s=new JSONObject();if(r.getString("id").length()>200||r.getString("title").length()>2000)return false;for(String key:keys)if(r.has(key))s.put(key,r.get(key));safe.put(s);}
   out.put("version",1).put("revision",expected).put("updatedAt",System.currentTimeMillis()).put("rows",safe);
   return c.getSharedPreferences("watch",0).edit().putString("snapshot",out.toString()).commit();
  }catch(Exception e){return false;}
 }}
 static String prepareIcon(Context c,String image){
  try{
   if(image==null||!image.matches("data:image/(png|jpeg|webp|gif);base64,[A-Za-z0-9+/=]+")||image.length()>4000000)return "dd:01";
   byte[] digest=java.security.MessageDigest.getInstance("SHA-256").digest(image.getBytes(StandardCharsets.UTF_8));StringBuilder key=new StringBuilder();for(byte b:digest)key.append(String.format(Locale.US,"%02x",b&255));
   String name=key.toString();java.io.File file=new java.io.File(c.getCacheDir(),"watch-"+name+".bin");
   if(!file.exists()){
    byte[] data=android.util.Base64.decode(image.substring(image.indexOf(',')+1),android.util.Base64.DEFAULT);
    android.graphics.BitmapFactory.Options options=new android.graphics.BitmapFactory.Options();options.inJustDecodeBounds=true;android.graphics.BitmapFactory.decodeByteArray(data,0,data.length,options);
    int sample=1;while(options.outWidth/sample>48||options.outHeight/sample>48)sample*=2;options.inJustDecodeBounds=false;options.inSampleSize=sample;
    android.graphics.Bitmap original=android.graphics.BitmapFactory.decodeByteArray(data,0,data.length,options);if(original==null)return "dd:01";
    android.graphics.Bitmap small=android.graphics.Bitmap.createBitmap(24,24,android.graphics.Bitmap.Config.ARGB_8888);android.graphics.Canvas canvas=new android.graphics.Canvas(small);float scale=Math.min(24f/original.getWidth(),24f/original.getHeight());float w=original.getWidth()*scale,h=original.getHeight()*scale;canvas.drawBitmap(original,null,new android.graphics.RectF((24-w)/2,(24-h)/2,(24+w)/2,(24+h)/2),new android.graphics.Paint(android.graphics.Paint.FILTER_BITMAP_FLAG));
    try(java.io.FileOutputStream out=new java.io.FileOutputStream(file)){int[] pixels=new int[24*24];small.getPixels(pixels,0,24,0,0,24,24);out.write(WatchImage.encode(pixels));}original.recycle();small.recycle();
   }
   return "asset:"+name;
  }catch(Exception e){return "dd:01";}
 }
 @Override public Bundle call(String method,String arg,Bundle extras){
  getContext().enforceCallingPermission("app.daemon.deck.permission.READ_WATCH","Matching signed bridge required");
  Bundle response=new Bundle();
  try{
   if(!"watch".equals(method)||arg==null||arg.length()>3584)throw new IllegalArgumentException();
   JSONObject r=new JSONObject(arg),out=new JSONObject().put("v",1).put("op",r.optString("op")).put("seq",r.getInt("seq")).put("mode",r.optString("mode","today")).put("page",r.optInt("page",0));
   if(!enabled(getContext()))out.put("error","sharing_disabled");
   else if("complete".equals(r.optString("op"))){
    JSONObject result=new JSONObject(WatchWorker.run(getContext(),r.getJSONObject("completion").toString()));
    out.put("requestId",r.getJSONObject("completion").getString("requestId")).put("result",result);
   }else if("list".equals(r.optString("op"))){
    if("notes".equals(r.optString("mode"))){WatchPresentation.notes(new JSONObject(WatchStore.load(getContext())).getString("state"),r,out);response.putString("json",out.toString());return response;}
    String snapshot=getContext().getSharedPreferences("watch",0).getString("snapshot","");JSONObject cached=snapshot.isEmpty()?new JSONObject():new JSONObject(snapshot);
    if(cached.optInt("version",0)<2||cached.optLong("revision",-1)!=WatchStore.revision(getContext())||System.currentTimeMillis()-cached.optLong("updatedAt")>60000){
     JSONObject job=new JSONObject().put("requestId","projection_"+UUID.randomUUID().toString()).put("op","snapshot");
     JSONObject result=new JSONObject(WatchWorker.run(getContext(),job.toString()));
     if(!"ready".equals(result.optString("status"))){out.put("error","open_phone");response.putString("json",out.toString());return response;}
     snapshot=getContext().getSharedPreferences("watch",0).getString("snapshot","");
    }
    WatchPresentation.list(snapshot,r,out,System.currentTimeMillis());
   }
   else if("detail".equals(r.optString("op"))){String text="notes".equals(r.optString("mode"))?WatchPresentation.noteDetails(new JSONObject(WatchStore.load(getContext())).getString("state"),r.getString("id")):WatchPresentation.details(new JSONObject(WatchStore.load(getContext())).getString("state"),getContext().getSharedPreferences("watch",0).getString("snapshot","{}"),r.getString("id"));int start=r.optInt("offset",0);if(start<0||start>text.length())throw new IllegalArgumentException();int end=Math.min(start+500,text.length());if(end<text.length()&&Character.isHighSurrogate(text.charAt(end-1)))end--;out.put("id",r.getString("id")).put("offset",start).put("next",end).put("done",end>=text.length()).put("text",text.substring(start,end));}
   else if("icon".equals(r.optString("op"))){String key=r.getString("key");if(!key.matches("[a-f0-9]{64}"))throw new IllegalArgumentException();java.io.File file=new java.io.File(getContext().getCacheDir(),"watch-"+key+".bin");byte[] data=java.nio.file.Files.readAllBytes(file.toPath());if(data.length>2450)throw new IllegalArgumentException();out.put("key",key).put("data",android.util.Base64.encodeToString(data,android.util.Base64.NO_WRAP));}
   else out.put("error","unsupported");
   if(out.toString().getBytes(StandardCharsets.UTF_8).length>3584)throw new IllegalArgumentException();
   response.putString("json",out.toString());
  }catch(Exception e){try{JSONObject r=new JSONObject(arg);response.putString("json",new JSONObject().put("v",1).put("seq",r.optInt("seq")).put("op",r.optString("op")).put("mode",r.optString("mode")).put("page",r.optInt("page")).put("error","icon".equals(r.optString("op"))?"icon_unavailable":"phone_error").toString());}catch(Exception ignored){response.putString("json","{\"v\":1,\"error\":\"phone_error\"}");}}
  return response;
 }
 @Override public Cursor query(Uri uri,String[] projection,String selection,String[] args,String sort){if(!"/snapshot".equals(uri.getPath()))throw new IllegalArgumentException();MatrixCursor c=new MatrixCursor(new String[]{"json"});if(enabled(getContext()))c.addRow(new Object[]{getContext().getSharedPreferences("watch",0).getString("snapshot","")});return c;}
 @Override public String getType(Uri uri){return "application/vnd.daemon.watch+json";}
 @Override public Uri insert(Uri uri,ContentValues values){throw new UnsupportedOperationException();}
 @Override public int update(Uri uri,ContentValues values,String selection,String[] args){throw new UnsupportedOperationException();}
 @Override public int delete(Uri uri,String selection,String[] args){throw new UnsupportedOperationException();}
}
