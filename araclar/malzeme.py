"""HTML oyununun malzemelerini, dokularını ve zemin gürültüsünü app/src/main/assets/malz.bin dosyasına aktarır."""
import sys,json,base64,struct,io,os; sys.path.insert(0,'/home/claude/w'); os.chdir('/home/claude/w')
from playwright.sync_api import sync_playwright
from PIL import Image
import numpy as np
K='/home/claude/cilekhanedani/'; h=open('dist/index.html',encoding='utf8').read(); a='makeMaterials(); makeSeasonal();'; assert h.count(a)==1
h=h.replace(a,'makeMaterials(); window.__S=[seed,Array.from(noise2)]; window.__M=M; makeSeasonal();')
JS=r"""()=>{const T=THREE,M=window.__M,texs=[],ti=new Map(),mats=[];const tex=t=>{if(!t||!t.image)return -1;if(ti.has(t))return ti.get(t);const c=document.createElement('canvas');c.width=t.image.width;c.height=t.image.height;c.getContext('2d').drawImage(t.image,0,0);const id=texs.length;ti.set(t,id);texs.push({srgb:t.colorSpace==='srgb',flip:t.flipY,rep:t.wrapS===1000,d:c.toDataURL('image/png').split(',')[1]});return id};
for(const k of Object.keys(M)){const m=M[k];if(!m||!m.isMaterial)continue;mats.push({n:k,t:m.type,c:m.color.toArray(),r:m.roughness??1,me:m.metalness??0,e:m.emissive?m.emissive.toArray():[0,0,0],ei:m.emissiveIntensity||0,vc:!!m.vertexColors,at:m.alphaTest||0,op:m.opacity,tr:!!m.transparent,dw:m.depthWrite,side:m.side,ns:m.normalScale?m.normalScale.x:0,map:tex(m.map),nm:tex(m.normalMap),am:tex(m.alphaMap),add:m.blending===2,po:!!m.polygonOffset})}
return{texs,mats,s:window.__S}}"""
with sync_playwright() as p:
    b=p.chromium.launch(args=['--use-gl=angle','--use-angle=swiftshader','--enable-unsafe-swiftshader','--ignore-gpu-blocklist']); pg=b.new_page(); pg.route('**/index.html',lambda r:r.fulfill(body=h,content_type='text/html; charset=utf-8')); pg.goto('http://localhost:8123/index.html'); pg.wait_for_function('window.__S&&GAME.world',timeout=60000); d=pg.evaluate(JS); b.close()
SEA={'ground':(.9,1),'blade':(.7,1),'foliage':(.55,2),'blossom':(.85,3),'road':(.22,0),'soil':(.14,0),'roof':(.95,0),'stone':(.35,0),'rock':(.55,0),'wood':(.55,0),'bark':(.5,0),'brick':(.6,0),'plaster':(.6,0),'cloth':(.18,0),'weed':(.3,0)}; WIND={'leaf':.05,'foliage':.012,'blossom':.012,'blade':.16,'blade2':.1,'weed':.07}
o=io.BytesIO(); W=lambda f,*a:o.write(struct.pack('<'+f,*a)); W('4sI',b'CLM1',len(d['texs']))
for t in d['texs']:
    im=Image.open(io.BytesIO(base64.b64decode(t['d']))).convert('RGBA'); im=im.transpose(Image.FLIP_TOP_BOTTOM) if t['flip'] else im; b=io.BytesIO(); im.save(b,'WEBP',lossless=True,exact=True,quality=100); W('BI',int(t['srgb'])|2*int(t['rep']),len(b.getvalue())); o.write(b.getvalue())
W('I',len(d['mats']))
for m in d['mats']:
    s=SEA.get(m['n'],(0,0)); n=m['n'].encode(); W('B',len(n)); o.write(n); W('14f3i2I',*m['c'],m['r'],m['me'],*m['e'],m['ei'],m['at'],m['op'],m['ns'],s[0],WIND.get(m['n'],0),m['map'],m['nm'],m['am'],m['vc']|m['tr']<<1|m['dw']<<2|(m['side']==2)<<3|m['add']<<4|m['po']<<5|(m['t']=='MeshBasicMaterial')<<6|(m['n'] in WIND)<<7,s[1])
W('d',d['s'][0]); o.write(np.float32(d['s'][1]).tobytes()); open(K+'app/src/main/assets/malz.bin','wb').write(o.getvalue()); print([m['n'] for m in d['mats']],len(d['texs']),len(o.getvalue())//1000,'KB seed',d['s'][0],len(d['s'][1]))
