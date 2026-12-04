package app.daemon.deck;
import java.nio.*;
import java.util.*;
/** Small Zepp paletted image: SDK-compatible padded rows and SOMH header. */
public final class WatchImage {
 public static byte[] encode(int[] argb){
  if(argb.length!=24*24)throw new IllegalArgumentException("24px icon required");
  int[] colors=new int[argb.length];LinkedHashMap<Integer,Integer> palette=new LinkedHashMap<>();
  for(int i=0;i<argb.length;i++){
   int p=argb[i],a=(p>>>24)&255,r=(((p>>>16)&255)*a+19*(255-a)+127)/255,g=(((p>>>8)&255)*a+27*(255-a)+127)/255,b=((p&255)*a+37*(255-a)+127)/255;
   colors[i]=(r<<16)|(g<<8)|b;if(!palette.containsKey(colors[i]))palette.put(colors[i],palette.size());
  }
  boolean quantized=palette.size()>256;
  int[] entries=new int[256];
  if(quantized){for(int i=0;i<256;i++)entries[i]=(((i>>>5)*255/7)<<16)|((((i>>>2)&7)*255/7)<<8)|((i&3)*255/3);}else for(Map.Entry<Integer,Integer> e:palette.entrySet())entries[e.getValue()]=e.getKey();
  ByteBuffer out=ByteBuffer.allocate(64+1024+32*24).order(ByteOrder.LITTLE_ENDIAN);
  out.put((byte)46).put((byte)1).put((byte)1).putShort((short)0).putShort((short)256).put((byte)32).putInt(0).putShort((short)32).putShort((short)24).put((byte)8).put((byte)32);
  out.put(new byte[]{83,79,77,72}).putInt(24).putInt(1);out.position(64);
  for(int color:entries)out.put((byte)(color>>>16)).put((byte)(color>>>8)).put((byte)color).put((byte)255);
  for(int y=0;y<24;y++)for(int x=0;x<32;x++){int index=0;if(x<24){int color=colors[y*24+x];index=quantized?(((color>>>21)&7)<<5)|(((color>>>13)&7)<<2)|((color>>>6)&3):palette.get(color);}out.put((byte)index);}
  return out.array();
 }
}
