package app.daemon.deck;
import org.json.*;
/** The persisted mission projection must preserve the schema emitted by watchSnapshot. */
public final class WatchProjection {
 public static JSONObject sanitize(String json,long revision,long now) throws Exception {
  if(json==null||json.length()>8*1024*1024)throw new IllegalArgumentException("Projection too large");
  JSONObject in=new JSONObject(json),out=new JSONObject();int version=in.getInt("version");if(version!=1&&version!=2)throw new IllegalArgumentException("Unsupported projection version");
  JSONArray rows=in.getJSONArray("rows"),safe=new JSONArray();if(rows.length()>10000)throw new IllegalArgumentException("Too many missions");
  String[] keys={"id","title","due","kind","repeatable","seriesId","occurrence","uses","icon","border","steps","xp","coins","urgency","createdAt","shortRepeat"};
  for(int i=0;i<rows.length();i++){JSONObject r=rows.getJSONObject(i),s=new JSONObject();if(r.getString("id").length()>200||r.getString("title").length()>2000)throw new IllegalArgumentException("Invalid mission text");for(String key:keys)if(r.has(key))s.put(key,r.get(key));safe.put(s);}
  return out.put("version",version).put("revision",revision).put("updatedAt",now).put("rows",safe);
 }
}
