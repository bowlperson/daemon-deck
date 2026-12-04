// Bip 6: 390×450, rounded display. Insets shrink content, not the scroll viewport.
export const WATCH_SCREEN={width:390,height:450,radius:86,scale:.92};
export function insetWidget(props){
 const scale=WATCH_SCREEN.scale,out={...props};
 for(const [key,offset] of [['x',(390-390*scale)/2],['y',(450-450*scale)/2]])if(Number.isFinite(props[key]))out[key]=Math.round(offset+props[key]*scale);
 for(const key of ['w','h','text_size','radius'])if(Number.isFinite(props[key]))out[key]=Math.max(1,Math.round(props[key]*scale));
 return out;
}
