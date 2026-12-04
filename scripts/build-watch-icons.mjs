import {icons,iconSvg} from '../dist/icons.js';
import {mkdir,writeFile} from 'node:fs/promises';
import {createRequire} from 'node:module';
const require=createRequire(import.meta.url),sharp=require(process.env.WATCH_SHARP||'../watch/bip6/node_modules/sharp');
const root=new URL('../watch/bip6/assets/bip6/',import.meta.url);await mkdir(new URL('icons/',root),{recursive:true});const files={};
for(const icon of icons){const name=icon.id.replace(/[^a-zA-Z0-9_-]/g,'_')+'.png';const svg=iconSvg(icon.id).replace('<svg ','<svg xmlns="http://www.w3.org/2000/svg" width="28" height="28" ').replace('currentColor','#e4edf4');await sharp(Buffer.from(svg)).png().toFile(new URL('icons/'+name,root).pathname);files[icon.id]='icons/'+name;}
await writeFile(new URL('../watch/bip6/lib/icons.js',import.meta.url),'export const iconFiles='+JSON.stringify(files)+';\n');
const logo=new URL('../dist/icon.svg',import.meta.url);for(const [name,size] of [['icon.png',124],['brand.png',24]])await sharp(logo.pathname).resize(size,size).png().toFile(new URL(name,root).pathname);
console.log(icons.length+' shared icons and terminal logo built');
