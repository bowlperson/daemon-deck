import * as ui from '@zos/ui';
import * as ble from '@zos/ble';
import {LocalStorage} from '@zos/storage';
import * as interaction from '@zos/interaction';
import * as fs from '@zos/fs';
import * as pageApi from '@zos/page';
import {frame,readFrame,validPage} from '../lib/wire';
import {makeCompletion,sameOccurrence,validCompletion,finishedStatuses} from '../lib/queue';
import {iconFiles} from '../lib/icons';
import {insetWidget} from '../lib/layout';
const C={bg:0x080b10,panel:0x131b25,text:0xe4edf4,muted:0x94a7b8,signal:0xe6b800,warn:0xffaa66};
Page({
 onInit(){
  ui.setStatusBarVisible(false);this.storage=new LocalStorage();this.widgets=[];this.mode='today';this.scope='today';this.sort='due';this.page=0;this.seq=0;this.port=0;this.busy=false;this.connected=false;this.view='list';this.message='Connecting…';
  this.cache=this.storage.getItem('pages',{})||{};if(typeof this.cache!=='object'||Array.isArray(this.cache))this.cache={};
  const queue=this.storage.getItem('completions',[]);this.queue=Array.isArray(queue)?queue.filter(validCompletion):[];this.assets=this.storage.getItem('icons',{})||{};this.assetBusy=false;this.failedIcons=new Set();
  ble.createConnect((_i,data)=>this.receive(data));
  interaction.onGesture(event=>{if(event===interaction.GESTURE_LEFT||event===interaction.GESTURE_RIGHT){this.tapEpoch=(this.tapEpoch||0)+1;this.ignoreTap=Date.now()+600;if(this.view==='list')this.turn(event===interaction.GESTURE_LEFT?1:-1);else if(event===interaction.GESTURE_RIGHT){this.view='list';this.draw();}return true;}return false;});
 },
 build(){ui.setStatusBarVisible(false);this.draw();this.sync();this.poll=setInterval(()=>{if(this.view==='list'&&!this.uploading)this.sync();},30000);},
 widget(type,props){const background=type===ui.widget.FILL_RECT&&props.x===0&&props.y===0&&props.w===390&&props.h===450;const fitted=background?props:insetWidget(props);if(type===ui.widget.IMG)fitted.auto_scale=true;const w=ui.createWidget(type,fitted);this.widgets.push(w);if(ui.event.CLICK_DOWN!==undefined)w.addEventListener(ui.event.CLICK_DOWN,e=>{this.tapEpoch=(this.tapEpoch||0)+1;this.touchStart=e;this.touchActive=true;});w.addEventListener(ui.event.CLICK_UP,e=>{this.touchActive=false;if(this.touchStart&&e&&Math.hypot(e.x-this.touchStart.x,e.y-this.touchStart.y)>12){this.tapEpoch=(this.tapEpoch||0)+1;this.ignoreTap=Date.now()+600;}});return w;},
 text(text,x,y,w,h,size=18,color=C.text){return this.widget(ui.widget.TEXT,{x,y,w,h,text:String(text??''),text_size:size,color,text_style:ui.text_style.WRAP});},
 button(text,x,y,w,h,click,selected=false){return this.widget(ui.widget.BUTTON,{x,y,w,h,text,text_size:18,color:selected?C.bg:C.text,normal_color:selected?C.signal:C.panel,press_color:0x625220,radius:8,click_func:()=>{this.scheduleTap(click);}});},
 startDraw(){this.tapEpoch=(this.tapEpoch||0)+1;this.widgets.forEach(w=>ui.deleteWidget(w));this.widgets=[];pageApi.scrollTo({y:0});this.widget(ui.widget.FILL_RECT,{x:0,y:0,w:390,h:450,color:C.bg});},
 header(label,back=true){this.text(label,back?76:16,12,300,30,20,C.signal);if(back)this.button('Back',12,8,60,36,()=>{this.view='list';this.draw();});},
 draw(){
  this.startDraw();
  if(this.view==='actions')return this.drawActions();
  if(this.view==='confirm')return this.drawConfirm();
  if(this.view==='upload')return this.drawUpload();
  if(this.view==='info')return this.drawInfo();if(this.view==='discard')return this.drawDiscard();
  this.widget(ui.widget.IMG,{x:14,y:10,w:24,h:24,src:'brand.png'});this.text(this.mode==='notes'?'DAEMON / NOTES':'DAEMON / MISSIONS',48,8,326,30,19,C.signal);
  const scopes=['today','all','overdue','repeatable'],labels={today:'Today',all:'All',overdue:'Overdue',repeatable:'Repeatable'};
  this.button(labels[this.scope],14,46,116,42,()=>this.choose(this.mode==='notes'?this.scope:scopes[(scopes.indexOf(this.scope)+1)%scopes.length]),this.mode!=='notes');
  this.button({due:'Due Date',urgency:'Urgency',recent:'Most Recent'}[this.sort],137,46,116,42,()=>{const sorts=['due','urgency','recent'];this.sort=sorts[(sorts.indexOf(this.sort)+1)%sorts.length];this.choose(this.scope);});
  this.button('Notes',260,46,116,42,()=>this.choose('notes'),this.mode==='notes');
  const p=this.cache[this.cacheKey()],stamp=p?new Date(p.updatedAt):null;
  this.text(this.connected?this.message:'Phone is not connected',16,94,358,23,15,this.connected?C.muted:C.warn);
  if(this.mode==='notes'&&p&&validPage(p)){p.rows.forEach((r,i)=>{const y=123+i*58;this.button('',14,y,362,52,()=>{this.selected=r;this.openInfo();});const title=this.text(this.noteTitle(r.title||'Untitled note'),25,y+12,330,30,18);title.addEventListener(ui.event.CLICK_UP,()=>this.scheduleTap(()=>{this.selected=r;this.openInfo();}));});}else if(p&&validPage(p)&&p.rows.length)p.rows.forEach((r,i)=>{
   const y=123+i*85,border=/^#[0-9a-f]{6}$/i.test(r.border||'')?parseInt(r.border.slice(1),16):C.signal,pending=this.queue.some(q=>sameOccurrence(q,r));
   this.widget(ui.widget.FILL_RECT,{x:14,y,w:362,h:78,color:border,radius:8});this.widget(ui.widget.FILL_RECT,{x:16,y:y+2,w:358,h:74,color:C.panel,radius:7});
   this.button('',18,y+3,354,72,()=>{this.selected=r;this.view='actions';this.draw();});
   this.drawIcon(r,24,y+17);
   const title=this.text(r.title,63,y+5,300,47,20),sub=this.text(pending?'✓ Saved · upload pending':(r.kind==='side'?'SIDE':'MAIN')+' · '+r.dueLabel,63,y+52,300,23,16,pending?C.signal:r.overdue?C.warn:C.muted);
   for(const w of [title,sub])this.cardTap(w,r);
  });else this.text(p?'No '+(this.mode==='today'?'missions due today':'active missions'):'Open Daemon Deck on the phone once after updating. Cached missions will stay available offline.',22,150,346,170,21,C.muted);
  this.text(p?(p.total?`${this.page+1} / ${Math.ceil(p.total/(this.mode==='notes'?4:3))} · ${p.total} ${this.mode==='notes'?'notes':'quests'}`:(this.mode==='notes'?'0 notes':'0 missions')):'No cached missions',16,380,164,21,14,C.muted);
  if(stamp)this.text(`${stamp.getMonth()+1}/${stamp.getDate()} ${('0'+stamp.getHours()).slice(-2)}:${('0'+stamp.getMinutes()).slice(-2)}`,184,380,190,21,14,C.muted);
  this.button(this.busy?'Syncing…':'Sync',14,407,100,35,()=>this.sync());
  this.button(`Upload (${this.queue.length})`,122,407,254,35,()=>{this.view='upload';this.draw();},this.queue.length>0);
  if(this.connected&&!this.busy)setTimeout(()=>this.fetchNextIcon(),0);
 },
 scheduleTap(fn){const epoch=this.tapEpoch||0;setTimeout(()=>{if(this.touchActive||epoch!==(this.tapEpoch||0)||Date.now()<(this.ignoreTap||0))return;fn();},300);},
 noteTitle(value){const chars=Array.from(value);let n=Math.min(28,chars.length),title=chars.slice(0,n).join('')+(n<chars.length?'...':'');try{while(n>1&&ui.getTextLayout(title,{text_size:18,text_width:330}).height>30){n--;title=chars.slice(0,n).join('')+'...';}}catch{}return title;},
 cardTap(w,r){w.addEventListener(ui.event.CLICK_UP,()=>this.scheduleTap(()=>{this.selected=r;this.view='actions';this.draw();}));},
 drawIcon(r,x,y){let src=Object.prototype.hasOwnProperty.call(iconFiles,r.icon)?iconFiles[r.icon]:null;if(r.icon?.startsWith('asset:'))src=this.assets[r.icon.slice(6)];if(src){const w=this.widget(ui.widget.IMG,{x,y,w:28,h:28,src});this.cardTap(w,r);}else this.text(r.icon?.startsWith('dd:')||r.icon?.startsWith('asset:')?'◇':r.icon||'◇',x,y,30,35,23,C.signal);},
 drawActions(){const r=this.selected;this.header('QUEST');this.text(r.title,18,62,354,91,23);const q=this.queue.find(q=>sameOccurrence(q,r));this.text(q?(q.error||'Completion saved on watch. Upload to finish on phone.'):`${r.xp||0} XP · €$ ${r.coins||0}`,18,164,354,72,18,C.muted);this.button(q?'View saved completion':'Complete quest',16,258,358,58,()=>{if(q){this.view='upload';this.draw();}else{this.view='confirm';this.draw();}},true);this.button('See info',16,330,358,58,()=>this.openInfo());},
 drawConfirm(){this.header('COMPLETE QUEST');this.text(this.selected.title,18,65,354,88,22);this.text((this.selected.steps?`Also finish ${this.selected.steps} remaining subtasks.\n`:'')+(this.connected?'Rewards will be applied on the phone.':'Phone is not connected. This completion will be saved here until you confirm an upload.'),18,164,354,135,19,C.muted);this.button('Confirm completion',16,329,358,56,()=>this.completeSelected(),true);},
 completeSelected(){
  if(typeof ble.connectStatus==='function'&&!ble.connectStatus())this.connected=false;
  if(this.uploading)return;
  if(!this.selected.seriesId||!Number.isInteger(this.selected.occurrence)){this.message='Update phone and bridge, then Sync.';this.view='upload';this.uploadSummary=this.message;this.draw();return;}
  if(!this.queue.some(q=>sameOccurrence(q,this.selected))){if(this.queue.length>=250){this.message='Upload saved completions before adding more.';this.view='upload';this.draw();return;}this.queue.push(makeCompletion(this.selected,!this.connected));this.saveQueue();}
  this.view='list';this.draw();
  if(this.connected){this.uploading=[this.queue.find(q=>sameOccurrence(q,this.selected))];this.uploadNext();}
 },
 saveQueue(){this.storage.setItem('completions',this.queue);},
 drawUpload(){this.header('WATCH COMPLETIONS');let y=63;this.text(this.connected?'Upload saved completions?':'Phone is not connected',18,y,354,48,21,this.connected?C.text:C.warn);y+=55;
  this.text(this.queue.some(q=>q.offline)?'Some quests were marked complete while disconnected. Are you sure you want to push these watch completions to the phone? Already-completed quests will be skipped without extra rewards.':'Only phone-confirmed completions receive rewards. Already-completed quests will be skipped.',18,y,354,142,17,C.muted);y+=148;
  this.button(this.uploading?'Uploading…':`Push ${this.queue.length} completion${this.queue.length===1?'':'s'}`,16,y,358,50,()=>{if(!this.queue.length||this.uploading)return;this.uploading=this.queue.slice();if(!this.connected){this.uploadAfterSync=true;this.sync();}else this.uploadNext();},true);y+=64;
  if(this.uploadSummary){this.text(this.uploadSummary,18,y,354,88,17,C.signal);y+=96;}
  for(const q of this.queue){const text=q.title+'\n'+(q.error||'Saved '+new Date(q.at).toLocaleString());const h=this.textHeight(text,17,350);this.text(text,20,y,350,h,17,q.error?C.warn:C.text);y+=h+8;if(q.error){this.button('Discard this saved record',18,y,350,40,()=>{this.discard=q;this.uploadSummary='Tap Discard again to remove only this watch record.';this.view='discard';this.drawDiscard();});y+=50;}}
 },
 drawDiscard(){this.startDraw();this.header('DISCARD RECORD');this.text('Remove this saved watch completion? The phone mission will not be changed.',18,70,354,130,21);this.text(this.discard.title,18,215,354,70,19,C.muted);this.button('Discard record',18,330,354,56,()=>{this.queue=this.queue.filter(q=>q.requestId!==this.discard.requestId);this.saveQueue();this.view='upload';this.draw();},true);},
 uploadNext(){if(!this.uploading?.length){this.uploading=null;this.view='upload';this.draw();this.sync();return;}const q=this.uploading[0];this.request('complete',{completion:q});},
 openInfo(){if(this.uploading)return;this.view='info';const cached=this.storage.getItem('detail',null);this.infoText=cached?.id===this.selected.id&&cached?.mode===this.mode?cached.text:'';this.infoDone=!!this.infoText;if(this.connected){this.infoText='';this.infoDone=false;}this.draw();if(this.connected)this.request('detail',{id:this.selected.id,offset:0});},
 textHeight(text,size,width){try{return Math.max(size+8,ui.getTextLayout(text,{text_size:size,text_width:width}).height+8);}catch{return Math.max(size+8,Math.ceil(String(text).length/(width/(size*.58)))*(size+7));}},
 drawInfo(){this.header(this.mode==='notes'?'NOTE':'MISSION INFO');if(!this.infoText){this.text(this.connected?'Loading mission details…':'Phone is not connected. Reconnect to load uncached information.',18,70,354,150,20,C.muted);return;}let y=64;for(let start=0;start<this.infoText.length;start+=500){const block=this.infoText.slice(start,start+500),h=this.textHeight(block,19,350);this.text(block,20,y,350,h,19);y+=h+4;}if(!this.infoDone)this.text('Loading…',18,y,354,30,17,C.muted);},
 cacheKey(){return this.mode+':'+(this.mode==='notes'||this.sort==='due'?'':this.sort+':')+this.page;},
 choose(mode){if(this.uploading)return;this.mode=mode;if(mode!=='notes')this.scope=mode;this.page=0;this.view='list';this.busy=false;this.sync();},
 turn(delta){if(this.uploading)return;const p=this.cache[this.cacheKey()];if(delta<0&&this.page===0||delta>0&&(!p||(this.page+1)*(this.mode==='notes'?4:3)>=p.total))return;this.page+=delta;this.busy=false;this.sync();},
 send(type,payload=''){const b=frame(type,payload,this.port);if(ble.send(b,b.byteLength)===false)throw Error('Disconnected');},
 sync(){if(this.busy||this.uploading&&!this.uploadAfterSync)return;this.busy=true;this.draw();this.armTimeout();try{if(this.port)this.request('list');else this.send(1);}catch{this.offline();}},
 armTimeout(){clearTimeout(this.timeout);this.timeout=setTimeout(()=>this.offline(),(this.activeOp==='complete'||this.activeOp==='list'&&this.mode!=='notes')?22000:10000);},
 offline(){clearTimeout(this.timeout);this.busy=false;this.connected=false;this.assetBusy=false;this.port=0;this.uploading=null;this.uploadAfterSync=false;this.message='Phone is not connected';for(const q of this.queue)q.offline=true;this.saveQueue();this.draw();},
 request(op='list',data={}){if(op!=='icon')this.assetBusy=false;this.seq++;this.activeOp=op;this.busy=true;this.armTimeout();try{this.send(4,JSON.stringify({v:1,op,seq:this.seq,mode:this.mode,page:this.page,sort:this.sort,...data}));}catch{this.offline();}},
 receive(buffer){
  let responded=false;try{
   const packet=readFrame(buffer);if(packet.type===1){this.port=packet.port;this.request('list');return;}if(packet.type!==4&&packet.type!==5)return;responded=true;const p=JSON.parse(packet.text);
   if(p.error){if(p.seq!==undefined&&p.seq!==this.seq)return;if(p.error==='icon_unavailable'){clearTimeout(this.timeout);this.busy=false;this.assetBusy=false;this.failedIcons.add(this.requestedIcon);this.draw();return;}clearTimeout(this.timeout);this.busy=false;this.connected=true;this.dataError=true;this.uploading=null;this.message=p.error==='sharing_disabled'?'Connected · sharing is off':p.error==='bridge_denied'?'Connected · bridge access denied':p.error==='open_phone'?'Connected · open phone, then Sync':'Connected · mission data failed; retry Sync';if(p.error==='sharing_disabled'){this.cache={};this.storage.removeItem('pages');this.storage.removeItem('detail');}this.draw();return;}
   if(p.seq!==this.seq||p.mode!==this.mode||p.page!==this.page||p.op!==this.activeOp)return;
   clearTimeout(this.timeout);this.busy=false;this.connected=true;this.message='Connected';
   if(p.op==='list'){
    if(!validPage(p))throw Error('Invalid page');this.dataError=false;this.cache[this.cacheKey()]=p;const keys=Object.keys(this.cache);while(keys.length>20)delete this.cache[keys.shift()];this.storage.setItem('pages',this.cache);
    if(this.uploadAfterSync){this.uploadAfterSync=false;this.uploadNext();return;}this.draw();
   }else if(p.op==='complete'){
    const q=this.uploading?.[0];if(!q||p.requestId!==q.requestId)return;
    if(finishedStatuses.includes(p.result?.status)){this.queue=this.queue.filter(x=>x.requestId!==q.requestId);this.uploadSummary=(p.result.status==='completed'?'Completed: ':'Already completed — skipped: ')+q.title;}else{q.error=p.result?.message||'Not completed. Retry or review on phone.';this.uploadSummary=q.error;}
    this.saveQueue();this.uploading.shift();this.uploadNext();
   }else if(p.op==='detail'){
    if(p.id!==this.selected.id||p.offset!==this.infoText.length)return;if(typeof p.text!=='string'||p.text.length>500||p.next!==p.offset+p.text.length||typeof p.done!=='boolean')throw Error('Invalid details');if(p.next>32768){this.infoText=this.infoText.slice(0,32765)+'...';this.infoDone=true;this.draw();return;}this.infoText+=p.text;this.infoDone=p.done;
    // Keep the detail a single vertically scrollable page; do not reset its scroll as chunks arrive.
    if(p.done){this.storage.setItem('detail',{id:p.id,mode:this.mode,text:this.infoText});this.draw();}else this.request('detail',{id:p.id,offset:p.next});
   }else if(p.op==='icon'){this.assetBusy=false;this.storeIcon(p.key,p.data);if(this.view==='list')this.draw();}
  }catch{if(responded){clearTimeout(this.timeout);this.busy=false;this.connected=true;this.assetBusy=false;this.uploading=null;this.dataError=true;this.message='Connected · data error; retry Sync';this.draw();}else this.offline();}
 },
 fetchNextIcon(){if(this.dataError||this.busy||this.assetBusy||this.view!=='list')return;const p=this.cache[this.cacheKey()];if(!validPage(p))return;const row=p.rows.find(r=>r.icon?.startsWith('asset:')&&!this.assets[r.icon.slice(6)]&&!this.failedIcons.has(r.icon.slice(6)));if(row){this.assetBusy=true;this.requestedIcon=row.icon.slice(6);this.request('icon',{key:this.requestedIcon});}},
 storeIcon(key,png){if(!/^[a-f0-9]{64}$/.test(key)||typeof png!=='string'||png.length>3300)return;const chars='ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/',bytes=[];let value=0,bits=0;for(const c of png){const n=chars.indexOf(c);if(n<0)continue;value=(value<<6)|n;bits+=6;if(bits>=8){bits-=8;bytes.push((value>>bits)&255);}}const path='icon-'+key+'.png';fs.writeFileSync({path,data:new Uint8Array(bytes).buffer});this.assets[key]='data://'+path;const keys=Object.keys(this.assets);while(keys.length>64){const old=keys.shift();try{fs.rmSync({path:this.assets[old].replace('data://','')});}catch{}delete this.assets[old];}this.storage.setItem('icons',this.assets);},
 onDestroy(){clearInterval(this.poll);clearTimeout(this.timeout);try{this.send(2);}catch{}ble.disConnect();interaction.offGesture();ui.setStatusBarVisible(true);}
});
