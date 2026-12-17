import {effectiveDeadline} from './timing.js';
import {shortRepeatMission,orderedMissions} from './mission-filters.js';
import {urgencyPalette} from './urgency.js';
import {complete,xpFor,coinsFor} from './engine.js';
import {processMissionLifecycle,repeatCutoff} from './mission-lifecycle.js';
export function watchSnapshot(state,now=Date.now(),iconFor=m=>m.icon||'⌁'){
 const rows=orderedMissions(state.missions.filter(m=>m.status==='active'),{deadline:m=>effectiveDeadline(state,m)}).map(m=>({
  id:m.id,title:m.title,kind:m.kind==='side'?'side':'main',due:m.repeatable||!effectiveDeadline(state,m)?'':new Date(effectiveDeadline(state,m)).toISOString(),repeatable:!!m.repeatable,
  seriesId:m.seriesId,occurrence:m.occurrence,uses:m.completedUses||0,urgency:m.urgency||1,createdAt:m.createdAt,shortRepeat:shortRepeatMission(m),icon:iconFor(m),border:urgencyPalette(state)[(m.urgency||1)-1],steps:m.subtasks.filter(t=>!t.done).length,xp:xpFor(m),coins:coinsFor(m)
 }));return {version:2,updatedAt:now,rows};
}
export function watchDay(value){if(!value||!Number.isFinite(new Date(value).getTime()))return '';const d=new Date(value);return `${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`;}
export function watchList(snapshot,mode='today',now=Date.now()){const day=watchDay(now);return snapshot.rows.filter(m=>mode==='all'||!m.repeatable&&watchDay(m.due)===day);}
export function completeWatchRequest(state,r,now=Date.now()){
 if(!r||typeof r.requestId!=='string'||!/^[a-zA-Z0-9_-]{1,100}$/.test(r.requestId)||typeof r.id!=='string'||typeof r.seriesId!=='string'||!Number.isInteger(r.occurrence)||!Number.isInteger(r.uses)||!Number.isFinite(r.at))return {status:'invalid',message:'Invalid completion record.'};
 const m=state.missions.find(m=>m.id===r.id);
 if(!m)return {status:'removed',message:'Mission was removed on phone.'};
 if(m.status==='completed'||m.repeatable&&m.completedUses>r.uses)return {status:'already_completed',message:'Already completed. No duplicate rewards.'};
 if(m.seriesId!==r.seriesId||m.occurrence!==r.occurrence||m.completedUses!==r.uses)return {status:'changed',message:'Mission occurrence changed. Refresh before completing.'};
 if(r.at>now+300000||r.at<now-30*86400000||r.at<Date.parse(m.createdAt))return {status:'clock',message:'Check watch time and review this completion on phone.'};
 const cutoff=repeatCutoff(m),completedAt=Math.min(now,r.at);
 const reconcile=m.status==='failed'&&m.failureReason==='repeat-cutoff'&&completedAt<Date.parse(m.failedAt)&&completedAt<cutoff;
 if(m.status!=='active'&&!reconcile)return {status:'inactive',message:'Mission is failed or inactive. Review on phone.'};
 if(completedAt>=cutoff)return {status:'inactive',message:'The repeat deadline cutoff passed before this completion. Review on phone.'};
 const beforeState=structuredClone(state);
 try{
  const at=new Date(completedAt);
  if(reconcile){m.status='active';m.failedAt='';m.failureReason='';m.nextRepeat=null;}
  // A catch-up occurrence must not create a second copy of an existing repeat.
  const stopped=m.recurrenceStopped;
  if(state.missions.some(x=>x.seriesId===m.seriesId&&x.occurrence>m.occurrence))m.recurrenceStopped=true;
  const before={xp:state.profile.xp,coins:state.profile.coins};
  try{if(complete(state,m.id,at,{finishSubtasks:true,expectedUses:r.uses})===null)return {status:'already_completed',message:'Already completed. No duplicate rewards.'};}finally{if(stopped===undefined)delete m.recurrenceStopped;else m.recurrenceStopped=stopped;}
  const h=state.history[0];h.source='watch';h.watchRequestId=r.requestId;if(reconcile)h.reconciledAutomaticFailure=true;
  processMissionLifecycle(state,now);
  return {status:'completed',message:'Quest completed',xp:state.profile.xp-before.xp,coins:state.profile.coins-before.coins,health:h.healthRestored||0};
 }catch(e){for(const key of Object.keys(state))delete state[key];Object.assign(state,beforeState);return {status:'blocked',message:e.message};}
}
