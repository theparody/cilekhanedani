"""Web oyununun ürettiği sahneyi (şekiller, dokular, yerleşim) Kotlin motorunun okuyacağı dosyaya aktarır."""
import sys,json,base64,struct,os; sys.path.insert(0,'/home/claude/w'); os.chdir('/home/claude/w')
from shoth import *
from t18 import base
import numpy as np
OUT='/home/claude/kt/cikti/'; os.makedirs(OUT,exist_ok=True)
JS=r"""()=>{
 const sc=World.dbg.scene(), M=World.dbg.M, T=THREE; sc.updateMatrixWorld(true);
 const b64=a=>{const u=new Uint8Array(a.buffer,a.byteOffset,a.byteLength);let s='';for(let i=0;i<u.length;i+=32768)s+=String.fromCharCode.apply(null,u.subarray(i,i+32768));return btoa(s)};
 const names=new Map(); for(const k of Object.keys(M)) if(M[k]&&M[k].isMaterial) names.set(M[k],k);
 const geos=[],gi=new Map(),mats=[],mi=new Map(),texs=[],ti=new Map(),nodes=[],skip={};
 const tex=t=>{ if(!t||!t.image) return -1; if(ti.has(t)) return ti.get(t); const c=document.createElement('canvas'); c.width=t.image.width;c.height=t.image.height;c.getContext('2d').drawImage(t.image,0,0); const id=texs.length; ti.set(t,id); texs.push({w:c.width,h:c.height,srgb:t.colorSpace==='srgb',flip:t.flipY,rep:t.wrapS===T.RepeatWrapping,d:c.toDataURL('image/png').split(',')[1]}); return id; };
 const mat=m=>{ if(mi.has(m)) return mi.get(m); const id=mats.length; mi.set(m,id); mats.push({n:names.get(m)||'',t:m.type,c:m.color?m.color.toArray():[1,1,1],r:m.roughness??1,me:m.metalness??0,e:m.emissive?m.emissive.toArray().map(x=>x*m.emissiveIntensity):[0,0,0],env:m.envMapIntensity??1,vc:!!m.vertexColors,at:m.alphaTest||0,op:m.opacity,tr:!!m.transparent,dw:m.depthWrite,side:m.side,ns:m.normalScale?m.normalScale.x:0,map:tex(m.map),nm:tex(m.normalMap),am:tex(m.alphaMap),add:m.blending===T.AdditiveBlending,po:!!m.polygonOffset}); return id; };
 const geo=g=>{ if(gi.has(g)) return gi.get(g); const id=geos.length; gi.set(g,id); const a=g.attributes,f=n=>a[n]?b64(Float32Array.from({length:a[n].count*a[n].itemSize},(_,i)=>a[n].array[i]*(a[n].normalized&&a[n].array instanceof Uint8Array?1/255:1))):null; geos.push({n:a.position.count,p:f('position'),no:f('normal'),uv:f('uv'),co:f('color'),cs:a.color?a.color.itemSize:0,ix:g.index?b64(Uint32Array.from(g.index.array)):null,dr:[g.drawRange.start,g.drawRange.count===Infinity?-1:g.drawRange.count]}); return id; };
 const go=(o,ad)=>{ if(!o.visible) return; const nm=o.name||ad;
  if(o.isMesh&&o.geometry.attributes.position){ if(o.material.type==='ShaderMaterial'){skip.shader=(skip.shader||0)+1} else if(o.isInstancedMesh){ if(o.count){ const n=o.count; nodes.push({g:geo(o.geometry),m:mat(o.material),cs:o.castShadow,rs:o.receiveShadow,ro:o.renderOrder,n,im:b64(new Float32Array(o.instanceMatrix.array.slice(0,n*16))),ic:o.instanceColor?b64(new Float32Array(o.instanceColor.array.slice(0,n*3))):null,mw:o.matrixWorld.toArray()}); } } else { const ms=Array.isArray(o.material)?o.material:[o.material]; nodes.push({g:geo(o.geometry),m:mat(ms[0]),cs:o.castShadow,rs:o.receiveShadow,ro:o.renderOrder,n:0,mw:o.matrixWorld.toArray()}); } }
  else if(o.isSprite||o.isPoints||o.isLine) skip[o.type]=(skip[o.type]||0)+1;
  for(const c of o.children) go(c,nm); };
 go(sc,''); const L=[]; sc.traverse(o=>{ if(o.isLight) L.push([o.type,o.color.toArray(),o.intensity,o.groundColor&&o.groundColor.toArray(),o.position.toArray()]) });
 return {geos,mats,texs,nodes,skip,L,cam:{...World.dbg.cam},fog:[sc.fog.color.toArray(),sc.fog.near,sc.fog.far],env:sc.environmentIntensity,ut:0,calls:World.dbg.info().render.calls,tri:World.dbg.info().render.triangles};
}"""
s=base(); s['flags'].update(made=True); s['look']=dict(yuz='pala',ad='Ferhat',ust=1); s['settings']['gfx']='high'; s['settings']['night']=False
def f(pg):
    pg.wait_for_timeout(500)
    pg.evaluate("GAME.weather&&(GAME.weather.rain=false);World.dbg.cam.dist=World.dbg.cam.tdist=44"); step(pg,12)
    pg.add_style_tag(content='body>*:not(#scene){visibility:hidden!important}#scene{visibility:visible!important}')
    step(pg,1,.001); pg.screenshot(path=OUT+'web.png'); d=pg.evaluate(JS); pg.evaluate("Object.assign(World.dbg.cam,{x:2,z:2,tx:2,tz:2,dist:18,tdist:18,yaw:.38,tyaw:.38})"); step(pg,1,.001); pg.screenshot(path=OUT+'web2.png'); json.dump(d,open(OUT+'ham.json','w'))
    print({k:len(d[k]) for k in('geos','mats','texs','nodes')},d['skip'],'çizim',d['calls'],'üçgen',d['tri'],d['cam'],d['fog'],d['env'],d['L'],pg.evaluate("[innerWidth,innerHeight,document.getElementById('scene').width]"))
run(f,1200,540,s)
