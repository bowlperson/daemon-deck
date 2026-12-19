// Notes share the normal app backup and canonical phone state.
export const noteColors=['#50d9c0','#69b8ff','#ba98ff','#f4b66a','#ee8ca9','#a7ca71'];
export function validateNotes(s){
 if(s.notes===undefined)s.notes=[];
 if(!Array.isArray(s.notes)||s.notes.length>10000)throw Error('Invalid notes collection.');
 const ids=new Set();for(const n of s.notes){if(!n||typeof n.id!=='string'||!n.id||ids.has(n.id)||typeof n.title!=='string'||n.title.length>160||typeof n.body!=='string'||n.body.length>100000||!/^#[a-f\d]{6}$/i.test(n.color)||typeof n.pinned!=='boolean'||!Number.isFinite(Date.parse(n.createdAt))||!Number.isFinite(Date.parse(n.updatedAt)))throw Error('Invalid note.');if(n.images!==undefined&&(!Array.isArray(n.images)||n.images.length>6||!n.images.every(i=>i&&typeof i.name==='string'&&i.name.length<=200&&typeof i.data==='string'&&i.data.length<=1500000&&/^data:image\/(png|jpeg|webp);base64,[A-Za-z0-9+/=]+$/.test(i.data))))throw Error('Invalid note images.');ids.add(n.id);}
 for(const m of s.missions||[])if(m.noteIds!==undefined&&(!Array.isArray(m.noteIds)||new Set(m.noteIds).size!==m.noteIds.length||!m.noteIds.every(id=>ids.has(id))))throw Error('Invalid linked notes.');
 return s;
}
// A checkbox takes the text up to the next marker or newline. Plain lines stay prose.
export function noteParts(body){
 const parts=[],re=/\[([ xX])\]/g;let cursor=0,match;
 while((match=re.exec(body))){if(match.index<cursor)continue;if(match.index>cursor)parts.push({type:'text',text:body.slice(cursor,match.index)});
 const start=re.lastIndex,next=body.slice(start).search(/\n|\[[ xX]\]/),end=next<0?body.length:start+next;
 parts.push({type:'check',text:body.slice(start,end).trim(),done:match[1].toLowerCase()==='x',at:match.index});cursor=end;re.lastIndex=end;
 }if(cursor<body.length)parts.push({type:'text',text:body.slice(cursor)});return parts;
}
export function toggleNoteCheck(body,at,done){if(!Number.isInteger(at)||!/^\[[ xX]\]$/.test(body.slice(at,at+3)))throw Error('This checklist changed. Reopen the note.');return body.slice(0,at)+(done?'[x]':'[ ]')+body.slice(at+3);}
export function noteToMission(n){const p=noteParts(n.body);return {title:n.title,description:p.filter(x=>x.type==='text').map(x=>x.text).join('').replace(/\n[\t ]*\n(?:[\t ]*\n)+/g,'\n\n').trim(),subtasks:p.filter(x=>x.type==='check'&&x.text).map(x=>({title:x.text,done:x.done}))};}
export function noteStats(n){const text=[n.title,...noteParts(n.body).map(p=>p.text)].join('\n');return {words:(text.match(/\S+/gu)||[]).length,characters:Array.from(n.title+'\n'+n.body).length};}
export function orderedNotes(notes,query=''){const q=query.trim().toLocaleLowerCase();return notes.filter(n=>!q||(n.title+'\n'+n.body).toLocaleLowerCase().includes(q)).slice().sort((a,b)=>Number(b.pinned)-Number(a.pinned)||Date.parse(b.updatedAt)-Date.parse(a.updatedAt)||a.id.localeCompare(b.id));}
export function saveNote(s,input,now=new Date()){
 const title=input.title.trim(),body=input.body,old=s.notes.find(n=>n.id===input.id);if(!old&&!title&&!body.trim()&&!input.images?.length)throw Error('Write a title or some text.');
 const note={id:input.id,title,body,color:input.color,pinned:!!input.pinned,images:input.images??old?.images??[],createdAt:old?.createdAt||now.toISOString(),updatedAt:now.toISOString()};
 validateNotes({notes:[note]});if(old)s.notes=s.notes.map(n=>n.id===old.id?note:n);else s.notes.push(note);return note;
}
export function linkNoteToMission(s,noteId,missionId,linked=true){if(!s.notes.some(n=>n.id===noteId))throw Error('Note not found.');const m=s.missions.find(m=>m.id===missionId);if(!m)throw Error('Mission not found.');const ids=new Set(m.noteIds||[]);if(linked)ids.add(noteId);else ids.delete(noteId);m.noteIds=[...ids];}
export function deleteNotes(s,ids){const removed=new Set(ids);s.notes=s.notes.filter(n=>!removed.has(n.id));for(const m of s.missions)m.noteIds=(m.noteIds||[]).filter(id=>!removed.has(id));}
export function deleteNote(s,id){deleteNotes(s,[id]);}

// Pick the stronger black/white contrast for any user-selected sheet color.
export function noteInk(color){const rgb=color.slice(1).match(/../g).map(n=>parseInt(n,16)/255).map(v=>v<=.04045?v/12.92:((v+.055)/1.055)**2.4),l=rgb[0]*.2126+rgb[1]*.7152+rgb[2]*.0722;return (l+.05)/.05>=1.05/(l+.05)?'#000000':'#ffffff';}
