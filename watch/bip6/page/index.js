import * as ui from '@zos/ui';
import * as ble from '@zos/ble';
import {LocalStorage} from '@zos/storage';
import {frame,readFrame,validPage} from '../lib/wire';

const C={bg:0x080e17,panel:0x111e2a,text:0xe0edf6,muted:0x90a6bb,signal:0x50f4d4,warn:0xffaa66};
Page({
  onInit(){
    this.storage=new LocalStorage();this.widgets=[];this.mode='today';this.page=0;this.seq=0;this.port=0;
    this.busy=false;this.message='Bridge required';this.cache=this.storage.getItem('pages',{})||{};
    if(typeof this.cache!=='object'||Array.isArray(this.cache))this.cache={};
    this.listener=(_index,data)=>this.receive(data);
    ble.createConnect(this.listener);
  },
  build(){this.draw();this.sync();this.poll=setInterval(()=>this.sync(),30000);},
  widget(type,props){const w=ui.createWidget(type,props);this.widgets.push(w);return w;},
  text(text,x,y,w,h,size=18,color=C.text){return this.widget(ui.widget.TEXT,{x,y,w,h,text,text_size:size,color,text_style:ui.text_style.WRAP});},
  button(text,x,y,w,h,click,selected=false){return this.widget(ui.widget.BUTTON,{x,y,w,h,text,text_size:18,color:selected?C.bg:C.text,normal_color:selected?C.signal:C.panel,press_color:0x286359,radius:8,click_func:click});},
  draw(){
    this.widgets.forEach(w=>ui.deleteWidget(w));this.widgets=[];
    this.widget(ui.widget.FILL_RECT,{x:0,y:0,w:390,h:450,color:C.bg});
    this.text('DAEMON / MISSIONS',16,10,350,27,19,C.signal);
    this.button('Today',16,44,175,42,()=>this.choose('today'),this.mode==='today');
    this.button('All',199,44,175,42,()=>this.choose('all'),this.mode==='all');
    const p=this.cache[this.mode+':'+this.page];
    const stamp=p?new Date(p.updatedAt):null;
    this.text(this.message+(stamp?' · phone '+(stamp.getMonth()+1)+'/'+stamp.getDate()+' '+('0'+stamp.getHours()).slice(-2)+':'+('0'+stamp.getMinutes()).slice(-2):''),16,92,358,25,15,C.muted);
    if(p&&validPage(p)&&p.rows.length){p.rows.forEach((r,i)=>{
      const y=124+i*84;
      this.widget(ui.widget.FILL_RECT,{x:16,y,w:358,h:76,color:C.panel,radius:7});
      this.widget(ui.widget.FILL_RECT,{x:16,y:y+8,w:3,h:60,color:r.overdue?C.warn:C.signal});
      this.text(r.title,28,y+4,332,45,18);
      this.text((r.kind==='side'?'SIDE':'MAIN')+' · '+r.dueLabel,28,y+50,332,22,14,r.overdue?C.warn:C.muted);
    });}else this.text(p?'No '+(this.mode==='today'?'missions due today':'active missions'):'Open Daemon Deck on phone. Enable watch sharing in Config. The custom bridge must be connected.',22,151,346,180,21,C.muted);
    this.button('‹',16,389,52,42,()=>this.turn(-1));
    this.text(p?(p.total===0?'0 missions':(this.page*3+1)+'–'+Math.min(this.page*3+3,p.total)+' / '+p.total):'OFFLINE',76,397,158,28,16,C.muted);
    this.button(this.busy?'…':'Sync',241,389,75,42,()=>this.sync());
    this.button('›',324,389,50,42,()=>this.turn(1));
  },
  choose(mode){this.mode=mode;this.page=0;this.busy=false;this.sync();},
  turn(delta){const p=this.cache[this.mode+':'+this.page];if(delta<0&&this.page===0||delta>0&&(!p||(this.page+1)*3>=p.total))return;this.page+=delta;this.busy=false;this.sync();},
  send(type,payload=''){const b=frame(type,payload,this.port);ble.send(b,b.byteLength);},
  sync(){
    if(this.busy)return;this.busy=true;this.message='Connecting…';this.draw();clearTimeout(this.timeout);
    this.timeout=setTimeout(()=>{this.busy=false;this.message='Offline · cached';this.draw();},10000);
    try{if(this.port)this.request();else this.send(1);}catch{this.busy=false;this.message='Bluetooth unavailable';this.draw();}
  },
  request(){this.seq++;this.message='Syncing…';this.send(4,JSON.stringify({v:1,op:'list',seq:this.seq,mode:this.mode,page:this.page}));},
  receive(buffer){
    try{
      const packet=readFrame(buffer);
      if(packet.type===1){this.port=packet.port;this.request();return;}
      if(packet.type!==4&&packet.type!==5)return;
      const p=JSON.parse(packet.text);
      if(p.seq!==this.seq||p.mode!==this.mode||p.page!==this.page)return;
      if(p.error){
        if(p.error==='sharing_disabled'){this.cache={};this.storage.removeItem('pages');}
        this.message=p.error==='sharing_disabled'?'Sharing off · cache cleared':p.error==='bridge_denied'?'Install matching bridge APK':'Open Daemon Deck on phone';
      }else{
        if(!validPage(p))throw Error('Invalid mission page');
        this.cache[this.mode+':'+this.page]=p;
        // Bound offline storage to the 20 most recently viewed pages.
        const keys=Object.keys(this.cache);while(keys.length>20)delete this.cache[keys.shift()];
        this.storage.setItem('pages',this.cache);this.message='Synced';
      }
      clearTimeout(this.timeout);this.busy=false;this.draw();
    }catch{this.message='Sync error · cached';this.busy=false;this.draw();}
  },
  onDestroy(){clearInterval(this.poll);clearTimeout(this.timeout);try{this.send(2);}catch{}ble.disConnect();}
});
