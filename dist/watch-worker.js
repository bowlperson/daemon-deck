import {validate,alarmPlan} from './engine.js';
import {processMissionLifecycle} from './mission-lifecycle.js';
import {watchSnapshot,completeWatchRequest} from './watch.js';
try {
 const request=JSON.parse(WatchWorker.request());let committed=false;
 for(let attempt=0;attempt<4;attempt++){
  if(!WatchWorker.enabled()){WatchWorker.finish(JSON.stringify({status:'sharing_disabled'}));committed=true;break;}
  const record=JSON.parse(WatchWorker.load());
  if(!record.state){WatchWorker.finish(JSON.stringify({status:'retry',message:'Open Daemon Deck once to finish updating.'}));committed=true;break;}
  const state=validate(JSON.parse(record.state));
  if(request.op==='snapshot'&&!processMissionLifecycle(state)){
   const snapshot=watchSnapshot(state,Date.now(),m=>m.image?WatchWorker.icon(m.image):m.icon||'⌁');
   if(WatchWorker.projection(record.revision,JSON.stringify(snapshot),JSON.stringify(alarmPlan(state)))){WatchWorker.finish(JSON.stringify({status:'ready'}));committed=true;break;}continue;
  }
  const result=request.op==='snapshot'?{status:'ready'}:completeWatchRequest(state,request);
  if(['retry','blocked','clock','invalid'].includes(result.status)){WatchWorker.finish(JSON.stringify(result));committed=true;break;}
  const checked=validate(state);
  const next=WatchWorker.commit(record.revision,JSON.stringify(checked),JSON.stringify(result),JSON.stringify(watchSnapshot(checked,Date.now(),m=>m.image?WatchWorker.icon(m.image):m.icon||'⌁')),JSON.stringify(alarmPlan(checked)));
  if(next>=0){WatchWorker.finish(JSON.stringify(result));committed=true;break;}
 }
 if(!committed)WatchWorker.finish(JSON.stringify({status:'retry',message:'Phone changed during upload. Retry safely.'}));
}catch(e){WatchWorker.finish(JSON.stringify({status:'retry',message:'Could not process completion. Open the phone app and retry.'}));}
