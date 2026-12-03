import {effectiveDeadline} from './timing.js';
import {orderedMissions} from './mission-filters.js';

// A deliberately small read-only projection: no notes, images, rewards or history.
export function watchSnapshot(state, now=Date.now()) {
  const rows=orderedMissions(state.missions.filter(m=>m.status==='active'),{
    deadline:m=>effectiveDeadline(state,m)
  }).map(m=>({
    id:m.id, title:m.title, kind:m.kind==='side'?'side':'main',
    due:m.repeatable||!effectiveDeadline(state,m)?'':new Date(effectiveDeadline(state,m)).toISOString(), repeatable:!!m.repeatable
  }));
  return {version:1,updatedAt:now,rows};
}

export function watchDay(value) {
  if(!value||!Number.isFinite(new Date(value).getTime()))return '';
  const d=new Date(value);
  return `${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`;
}

export function watchList(snapshot, mode='today', now=Date.now()) {
  const day=watchDay(now);
  return snapshot.rows.filter(m=>mode==='all'||!m.repeatable&&watchDay(m.due)===day);
}
