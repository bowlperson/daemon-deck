import assert from 'node:assert/strict';
import {seed,validate,missionDefaults} from '../dist/engine.js';import {watchSnapshot} from '../dist/watch.js';import {makeCompletion} from '../watch/bip6/lib/queue.js';
const {chromium}=await import(process.env.PLAYWRIGHT_MODULE||'playwright');
const now=Date.now(),s=seed();s.missions=[{...missionDefaults(new Date(now-3600000)),title:'Background watch quest',dueAt:new Date(now+86400000).toISOString(),reminderCount:0}];validate(s);const req=makeCompletion(watchSnapshot(s).rows[0],true,now);
const browser=await chromium.launch({executablePath:'/usr/bin/chromium',args:['--no-sandbox']});
try{
 const p=await browser.newPage(),errors=[];p.on('pageerror',e=>errors.push(e.message));
 await p.addInitScript(({state,request})=>{
  window.testRecord={revision:5,state:JSON.stringify(state)};window.testResults=[];window.failOnce=true;window.receipt=null;
  window.WatchWorker={load:()=>JSON.stringify(testRecord),request:()=>JSON.stringify(request),enabled:()=>true,icon:()=> 'dd:01',projection:(revision,snapshot,alarms)=>{window.testProjection=JSON.parse(snapshot);window.testAlarms=JSON.parse(alarms);return revision===testRecord.revision;},commit:(rev,state,result,snapshot,alarms)=>{
   if(failOnce){failOnce=false;const external=JSON.parse(testRecord.state);external.profile.title='Phone edited this concurrently';testRecord={revision:6,state:JSON.stringify(external)};return -1;}
   if(rev!==testRecord.revision)return -1;testRecord={revision:rev+1,state};receipt=JSON.parse(result);window.testProjection=JSON.parse(snapshot);window.testAlarms=JSON.parse(alarms);return testRecord.revision;
  },finish:result=>testResults.push(JSON.parse(result))};
 },{state:s,request:req});
 await p.goto((process.env.WATCH_QA_ORIGIN||'http://localhost:5322')+'/watch-worker.html');
 await p.waitForFunction(()=>testResults.length>0);
 const data=await p.evaluate(()=>({result:testResults[0],state:JSON.parse(testRecord.state),revision:testRecord.revision,projection:testProjection,alarms:testAlarms}));
 assert.equal(data.result.status,'completed');assert.equal(data.state.profile.title,'Phone edited this concurrently');assert.equal(data.revision,7);assert.equal(data.state.missions[0].status,'completed');assert.ok(data.result.xp>0);assert.ok(data.result.coins>0);assert.equal(data.projection.rows.length,0);
 // Simulate an ACK lost after committing: same request and freshly loaded canonical state.
 await p.evaluate(state=>{window.testRecord={revision:7,state:JSON.stringify(state)};window.testResults=[];window.failOnce=false;},data.state);
 await p.evaluate(()=>import('/watch-worker.js?retry=1'));await p.waitForFunction(()=>testResults.length>0);
 const again=await p.evaluate(()=>({result:testResults[0],state:JSON.parse(testRecord.state)}));assert.equal(again.result.status,'already_completed');assert.equal(again.state.profile.coins,data.state.profile.coins);assert.equal(again.state.profile.xp,data.state.profile.xp);
 await p.evaluate(()=>{window.testResults=[];WatchWorker.request=()=>JSON.stringify({op:'snapshot',requestId:'projection_qa'});});
 const rev=await p.evaluate(()=>testRecord.revision);await p.evaluate(()=>import('/watch-worker.js?snapshot=1'));await p.waitForFunction(()=>testResults.length>0);assert.equal(await p.evaluate(()=>testResults[0].status),'ready');assert.equal(await p.evaluate(()=>testRecord.revision),rev);
 assert.deepEqual(errors,[]);console.log('PASS hidden worker module: normal full rewards, optimistic conflict retry preserving phone edits, and lost-ACK duplicate protection');
}finally{await browser.close();}
