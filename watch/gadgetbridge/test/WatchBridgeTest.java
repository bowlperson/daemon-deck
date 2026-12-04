package nodomain.freeyourgadget.gadgetbridge.service.devices.huami.zeppos.services;
import java.nio.*;import java.nio.charset.StandardCharsets;
public class WatchBridgeTest {
 static int checks=0;static void check(boolean ok){checks++;if(!ok)throw new AssertionError("Check "+checks);}
 static byte[] request(int type,String text){byte[] data=text.getBytes(StandardCharsets.UTF_8);return ByteBuffer.allocate(16+data.length).order(ByteOrder.LITTLE_ENDIAN).put((byte)1).put((byte)1).putShort((short)type).putShort((short)20).putShort((short)1).putInt(DaemonWatchBridge.APP_ID).putInt(0).put(data).array();}
 public static void main(String[] args){
  check(DaemonWatchBridge.handshake(request(1,"" )).length==16);
  for(String op:new String[]{"list","detail","complete","icon"})check(DaemonWatchBridge.requestJson(request(4,"{\"v\":1,\"seq\":1,\"op\":\""+op+"\"}"))!=null);
  check(DaemonWatchBridge.requestJson(request(4,"{\"v\":1,\"seq\":1,\"op\":\"eval\"}"))==null);
  check(DaemonWatchBridge.requestJson(request(4,"{\"v\":1,\"seq\":-1,\"op\":\"complete\"}"))==null);
  check(DaemonWatchBridge.requestJson(request(2,"{}"))==null);
  check(DaemonWatchBridge.requestJson(request(4,"bad json"))==null);
  byte[] wrong=request(4,"{}");wrong[8]=0;check(!DaemonWatchBridge.accepts(wrong));check(!DaemonWatchBridge.accepts(new byte[3601]));check(!DaemonWatchBridge.accepts(new byte[15]));
  System.out.println(checks+" actual bridge framing/operation checks passed");
 }
}
