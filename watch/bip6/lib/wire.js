// Zepp's 16-byte app envelope, as documented by the ZML transport implementation.
// Our payload is an independent, versioned read-only JSON protocol, not ZML RPC.
export const APP_ID=12583001;
export function frame(type, payload='', port=1) {
  const data=utf8(payload),bytes=new Uint8Array(16+data.length),v=new DataView(bytes.buffer);
  v.setUint8(0,1);v.setUint8(1,1);v.setUint16(2,type,true);
  v.setUint16(4,20,true);v.setUint16(6,port,true);v.setUint32(8,APP_ID,true);
  bytes.set(data,16);return bytes.buffer;
}
export function readFrame(buffer) {
  if(!(buffer instanceof ArrayBuffer)||buffer.byteLength<16||buffer.byteLength>3600)throw Error('Invalid packet size');
  const v=new DataView(buffer);
  if(v.getUint8(0)!==1||v.getUint8(1)!==1||v.getUint32(8,true)!==APP_ID||v.getUint16(4,true)!==20)throw Error('Wrong app packet');
  return {type:v.getUint16(2,true),port:v.getUint16(6,true),text:fromUtf8(new Uint8Array(buffer,16))};
}
export function utf8(text) {
  const escaped=encodeURIComponent(text),out=[];
  for(let i=0;i<escaped.length;i++){if(escaped[i]==='%'){out.push(parseInt(escaped.slice(i+1,i+3),16));i+=2;}else out.push(escaped.charCodeAt(i));}
  return new Uint8Array(out);
}
export function fromUtf8(bytes) {
  let escaped='';for(let i=0;i<bytes.length;i++)escaped+='%'+('0'+bytes[i].toString(16)).slice(-2);
  return decodeURIComponent(escaped);
}
export function validPage(p) {
  return p&&p.v===1&&p.op==='list'&&Number.isInteger(p.seq)&&['today','all','overdue','repeatable','notes'].includes(p.mode)&&
    Number.isInteger(p.page)&&p.page>=0&&Number.isInteger(p.total)&&p.total>=0&&
    Number.isFinite(p.updatedAt)&&Array.isArray(p.rows)&&p.rows.length<=(p.mode==='notes'?4:3)&&p.rows.every(r=>
      r&&typeof r.id==='string'&&typeof r.title==='string'&&r.title.length<=241&&typeof r.dueLabel==='string'&&typeof r.overdue==='boolean');
}
