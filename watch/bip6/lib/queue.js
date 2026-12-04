export const finishedStatuses=['completed','already_completed'];
export function makeCompletion(row,offline,now=Date.now()){
 return {requestId:'w_'+now.toString(36)+'_'+Math.random().toString(36).slice(2,12),id:row.id,seriesId:row.seriesId,occurrence:row.occurrence,uses:row.uses||0,at:now,title:row.title,offline:!!offline};
}
export function sameOccurrence(a,b){return a.id===b.id&&a.seriesId===b.seriesId&&a.occurrence===b.occurrence&&a.uses===(b.uses||0);}
export function validCompletion(r){return r&&typeof r.requestId==='string'&&/^[a-zA-Z0-9_-]{1,100}$/.test(r.requestId)&&typeof r.id==='string'&&typeof r.seriesId==='string'&&Number.isInteger(r.occurrence)&&Number.isInteger(r.uses)&&Number.isFinite(r.at);}
