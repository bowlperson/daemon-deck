package nodomain.freeyourgadget.gadgetbridge.service.devices.huami.zeppos.services;
import org.json.*;
import java.nio.*;
import java.nio.charset.StandardCharsets;
import java.util.TimeZone;
public class WatchBridgeTest {
 static int checks=0;
 static void check(boolean ok){checks++;if(!ok)throw new AssertionError("Check "+checks);}
 static byte[] request(String json){byte[] b=json.getBytes(StandardCharsets.UTF_8);return ByteBuffer.allocate(16+b.length).order(ByteOrder.LITTLE_ENDIAN).put((byte)1).put((byte)1).putShort((short)4).putShort((short)20).putShort((short)1).putInt(DaemonWatchBridge.APP_ID).putInt(0).put(b).array();}
 static JSONObject decode(byte[] b) throws Exception {return new JSONObject(new String(b,16,b.length-16,StandardCharsets.UTF_8));}
 public static void main(String[] args) throws Exception {
  TimeZone.setDefault(TimeZone.getTimeZone("America/Phoenix"));long now=java.time.Instant.parse("2026-12-03T18:00:00Z").toEpochMilli();
  JSONObject data=new JSONObject().put("version",1).put("updatedAt",now).put("rows",new JSONArray()
   .put(new JSONObject().put("id","a").put("title","Past").put("due","2026-12-02T10:00:00Z").put("repeatable",false))
   .put(new JSONObject().put("id","b").put("title","Today 🧠").put("due","2026-12-04T06:00:00Z").put("repeatable",false))
   .put(new JSONObject().put("id","c").put("title","Tomorrow").put("due","2026-12-04T18:00:00Z").put("repeatable",false))
   .put(new JSONObject().put("id","d").put("title","Any").put("due","").put("repeatable",true)));
  String q="{\"v\":1,\"op\":\"list\",\"seq\":3,\"mode\":\"today\",\"page\":0}";
  JSONObject p=decode(DaemonWatchBridge.reply(request(q),data.toString(),"",now));check(p.getInt("total")==1);check(p.getJSONArray("rows").getJSONObject(0).getString("title").equals("Today 🧠"));
  String all=q.replace("today","all");p=decode(DaemonWatchBridge.reply(request(all),data.toString(),"",now));check(p.getInt("total")==4);check(p.getJSONArray("rows").length()==3);check(p.getJSONArray("rows").getJSONObject(0).getBoolean("overdue"));
  p=decode(DaemonWatchBridge.reply(request(all.replace("\"page\":0","\"page\":1")),data.toString(),"",now));check(p.getJSONArray("rows").length()==1);check(p.getJSONArray("rows").getJSONObject(0).getString("dueLabel").equals("Any time"));
  check(decode(DaemonWatchBridge.reply(request(q),null,"sharing_disabled",now)).getString("error").equals("sharing_disabled"));
  byte[] wrong=request(q);wrong[8]=0;check(!DaemonWatchBridge.accepts(wrong));check(DaemonWatchBridge.reply(request(q.replace("today","delete")),data.toString(),"",now)==null);
  byte[] handshake=request("");handshake[2]=1;check(DaemonWatchBridge.reply(handshake,null,"",now).length==16);
  System.out.println(checks+" bridge checks passed");
 }
}
