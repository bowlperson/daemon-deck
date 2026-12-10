// Keep the core task visible; optional detail stays in place behind short disclosures.
function fold(nodes,label,open=false){
 nodes=nodes.filter(Boolean);if(!nodes.length)return;
 const details=document.createElement('details');details.className='creator-fold';details.open=open;
 const summary=document.createElement('summary');summary.textContent=label;details.append(summary);
 nodes[0].before(details);for(const node of nodes)details.append(node);return details;
}
export function streamlineCreator(form){
 const tabs=[...form.querySelectorAll('[data-creator-tab]')];form.querySelector('.creator-tabs').addEventListener('keydown',e=>{if(!['ArrowLeft','ArrowRight','Home','End'].includes(e.key))return;e.preventDefault();let i=tabs.indexOf(e.target);i=e.key==='Home'?0:e.key==='End'?tabs.length-1:(i+(e.key==='ArrowRight'?1:-1)+tabs.length)%tabs.length;tabs[i].click();tabs[i].focus();tabs[i].scrollIntoView({block:'nearest',inline:'nearest'});});
 const panel=id=>form.querySelector(`[data-creator-panel="${id}"]`);
 for(const [name,label] of [['notes','Private notes']]){
  const field=form.querySelector(`[name="${name}"]`)?.closest('.field');if(field)fold([field],label);
 }
 const steps=form.querySelector('[name=steps]')?.closest('.field');
 if(steps){const checks=[...form.querySelectorAll('[name=stepdone]')].map(i=>i.closest('label'));fold([steps,...checks],`Subtasks${checks.length?' · '+checks.length:''}`);}
 const schedule=panel('schedule'),count=form.querySelector('[name=reminderCount]'),mode=form.querySelector('[name=reminderMode]'),timeline=form.querySelector('#reminder-timeline');
 if(count&&mode&&timeline){const countField=count.closest('.field'),modeField=mode.closest('.field');const box=document.createElement('div');box.className='reminder-options';timeline.before(box);box.append(countField,modeField,timeline);const d=fold([box],'Reminders');const update=()=>d.querySelector('summary').textContent=`Reminders · ${count.value}`;count.addEventListener('change',update);update();}
 const alert=schedule?.querySelector('[data-mission-alerts]');if(alert)fold([alert],'Delivery & sounds');
 const repeat=form.querySelector('[data-repeat-details]');if(repeat){const inner=document.createElement('div');inner.replaceChildren(...repeat.childNodes);repeat.append(inner);fold([inner],'Repeat options');}
 const description=form.querySelector('[name=description]')?.closest('.field');if(description){const frame=document.createElement('section');frame.className='creator-fixed creator-fold';description.before(frame);frame.append(description);}
 const ratings=form.querySelector('#rating-fields'); // Effort stays visible whenever XP is enabled.

 for(const group of form.querySelectorAll('.xp-attribute-group')){
  const children=group.querySelector('.xp-skill-list');if(children&&children.children.length)fold([children],`Skills · ${children.children.length}`,!!children.querySelector('input:checked'));
 }
 const assignment=form.querySelector('.xp-assignment');if(assignment){const group=fold([assignment],'Attributes & Skills',!!assignment.querySelector('input:checked'));const payout=form.querySelector('.xp-preview');if(payout)payout.before(group);}
 const tags=panel('customize')?.querySelector('.tag-picker');if(tags)fold([tags],'Tags');
 const visual=panel('customize')?.querySelector('.icon-library');if(visual)visual.open=false;
 const upload=panel('customize')?.querySelector('input[type=file]')?.closest('label');if(upload)fold([upload],'Upload an image');
 const footer=form.querySelector('.modal-actions'),more=[...footer.querySelectorAll('[data-delete],[data-status],[data-duplicate]')];
 if(more.length){const menu=document.createElement('details');menu.className='creator-more';menu.innerHTML='<summary>More</summary><div></div>';footer.prepend(menu);menu.querySelector('div').append(...more);}
 form.querySelectorAll('p.muted,p.fine-print,.xp-help').forEach(node=>{
  const text=node.matches('.xp-help')?node.querySelector('p')?.textContent:node.textContent;
  if(!text||text.trim().length<40||node.closest('[data-quick-help]'))return;
  const b=document.createElement('button');b.type='button';b.className='quick-help';b.dataset.quickHelp=text.trim();b.textContent='i';b.setAttribute('aria-label','More information');
  const container=node.parentElement,heading=container.querySelector(':scope > h3,:scope > legend,:scope > .panel-title');
  if(heading){heading.append(b);node.remove();}else node.replaceWith(b);
 });
 form.querySelectorAll('.field small').forEach(node=>{if(node.textContent.length<55)return;const b=document.createElement('button');b.type='button';b.className='quick-help';b.textContent='i';b.dataset.quickHelp=node.textContent;b.setAttribute('aria-label','More information');node.replaceWith(b);});
}
export function installQuickHelp(){
 let active=null,timer;
 const close=()=>{clearTimeout(timer);if(active){active.button.setAttribute('aria-expanded','false');active.button.removeAttribute('aria-describedby');active.bubble.remove();active=null;}};
 document.addEventListener('click',e=>{
  const button=e.target.closest('[data-quick-help]');if(!button){if(!e.target.closest('.quick-help-bubble'))close();return;}
  e.preventDefault();const same=active?.button===button;close();if(same)return;
  const bubble=document.createElement('div');bubble.className='quick-help-bubble';bubble.id='creator-quick-help';bubble.role='tooltip';bubble.textContent=button.dataset.quickHelp;
  (button.closest('dialog')||document.body).append(bubble);button.setAttribute('aria-expanded','true');button.setAttribute('aria-describedby',bubble.id);active={button,bubble};
  const r=button.getBoundingClientRect(),width=Math.min(280,innerWidth-32);bubble.style.width=width+'px';bubble.style.left=Math.max(16,Math.min(innerWidth-width-16,r.left))+'px';bubble.style.top=Math.max(12,Math.min(innerHeight-bubble.offsetHeight-12,r.bottom+8))+'px';timer=setTimeout(close,5000);
 });
 document.addEventListener('keydown',e=>{if(e.key==='Escape'&&active){e.preventDefault();e.stopPropagation();close();}},true);
 document.addEventListener('close',close,true);window.addEventListener('resize',close);
}
