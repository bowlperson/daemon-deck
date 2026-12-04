package app.daemon.deck;
import android.content.Context;
import org.json.*;
// A durable inbox for deliveries made while the WebView is stopped.
public final class BillboardStore {
 static String key(JSONObject e){return e.optString("id")+":"+e.optLong("at");}
 public static synchronized void record(Context c,JSONObject event){try{JSONArray old=new JSONArray(c.getSharedPreferences("billboard",0).getString("events","[]")),out=new JSONArray();long oldest=System.currentTimeMillis()-9L*86400000;for(int i=Math.max(0,old.length()-9999);i<old.length();i++){JSONObject e=old.getJSONObject(i);if(e.optLong("at")>=oldest&&!key(e).equals(key(event)))out.put(e);}out.put(new JSONObject(event.toString()));c.getSharedPreferences("billboard",0).edit().putString("events",out.toString()).commit();}catch(Exception ignored){}}
 public static synchronized String peek(Context c){return c.getSharedPreferences("billboard",0).getString("events","[]");}
 public static synchronized void ack(Context c,String json){try{JSONArray keys=new JSONArray(json),old=new JSONArray(peek(c)),out=new JSONArray();java.util.Set<String> done=new java.util.HashSet<>();for(int i=0;i<keys.length();i++)done.add(keys.getString(i));for(int i=0;i<old.length();i++){JSONObject e=old.getJSONObject(i);if(!done.contains(key(e)))out.put(e);}c.getSharedPreferences("billboard",0).edit().putString("events",out.toString()).commit();}catch(Exception ignored){}}
}
