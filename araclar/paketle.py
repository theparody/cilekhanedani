import json,base64,struct,io,numpy as np
from PIL import Image
O='/home/claude/kt/cikti/'; d=json.load(open(O+'ham.json')); A='/home/claude/kt/app/src/main/assets/'; import os; os.makedirs(A,exist_ok=True)
F=lambda s,k: None if s is None else np.frombuffer(base64.b64decode(s),np.float32).reshape(-1,k).copy()
G=[]
for g in d['geos']:
    n=g['n']; ix=np.frombuffer(base64.b64decode(g['ix']),np.uint32) if g['ix'] else np.arange(n,dtype=np.uint32)
    if g['dr'][1]>=0: ix=ix[g['dr'][0]:g['dr'][0]+g['dr'][1]]
    no=F(g['no'],3); uv=F(g['uv'],2); co=F(g['co'],g['cs']) if g['co'] else None
    G.append([F(g['p'],3),no if no is not None else np.tile(np.float32([0,1,0]),(n,1)),uv if uv is not None else np.zeros((n,2),np.float32),co[:,:3] if co is not None else np.ones((n,3),np.float32),ix])
SEA={'ground':(.9,1),'blade':(.7,1),'foliage':(.55,2),'blossom':(.85,3),'road':(.22,0),'soil':(.14,0),'roof':(.95,0),'stone':(.35,0),'rock':(.55,0),'wood':(.55,0),'bark':(.5,0),'brick':(.6,0),'plaster':(.6,0),'cloth':(.18,0),'weed':(.3,0)}
WIND={'leaf':.05,'foliage':.012,'blossom':.012,'blade':.16,'blade2':.1,'weed':.07}
buf=io.BytesIO(); W=lambda f,*a: buf.write(struct.pack('<'+f,*a))
# dokular
texs=[]
for i,t in enumerate(d['texs']):
    im=Image.open(io.BytesIO(base64.b64decode(t['d']))).convert('RGBA')
    if t['flip']: im=im.transpose(Image.FLIP_TOP_BOTTOM)
    b=io.BytesIO(); im.save(b,'WEBP',lossless=True,exact=True,quality=100); texs.append(b.getvalue())
W('4sI',b'CLK1',len(texs))
for t,b in zip(d['texs'],texs): W('BI',int(t['srgb'])|2*int(t['rep']),len(b)); buf.write(b)
W('I',len(d['mats']))
for m in d['mats']:
    s=SEA.get(m['n'],(0,0)); op=m['op']
    fl=(m['vc'])|(m['tr']<<1)|(m['dw']<<2)|((m['side']==2)<<3)|(m['add']<<4)|(m['po']<<5)|((m['t']=='MeshBasicMaterial')<<6)|((m['n'] in WIND)<<7)
    W('16f3i2I',*m['c'],m['r'],m['me'],*m['e'],m['at'],op,m['ns'],s[0],WIND.get(m['n'],0),0,0,0,m['map'],m['nm'],m['am'],fl,s[1])
def norm(v): return v/np.maximum(np.linalg.norm(v,axis=1,keepdims=True),1e-9)
batches={}; inst=[]
for nd in d['nodes']:
    m=np.float32(nd['mw']).reshape(4,4).T; g=G[nd['g']]
    if len(g[4])==0: continue
    if nd['n']: inst.append((nd,m)); continue
    p=g[0]@m[:3,:3].T+m[:3,3]; N=norm(g[1]@np.linalg.inv(m[:3,:3])) if abs(np.linalg.det(m[:3,:3]))>1e-12 else g[1]
    ix=g[4] if np.linalg.det(m[:3,:3])>0 else g[4].reshape(-1,3)[:,::-1].reshape(-1)
    batches.setdefault((nd['m'],nd['cs'],nd['rs'],nd['ro']),[]).append((p,N,g[2],g[3],ix))
def mesh(p,N,uv,co,ix):
    a=np.zeros(len(p),dtype=[('p','<f4',3),('n','i1',4),('uv','<f4',2),('c','<f2',4)]); a['p']=p; a['n'][:,:3]=np.round(np.clip(norm(N),-1,1)*127); a['uv']=uv; a['c'][:,:3]=co; a['c'][:,3]=1
    u,inv=np.unique(a,return_inverse=True) if len(a)<200000 else (a,np.arange(len(a))); ix=inv.reshape(-1)[ix].astype(np.uint32)
    f=np.unique(ix,return_index=True)[1]; order=np.unique(ix)[np.argsort(f)]; rem=np.zeros(len(u),np.uint32); rem[order]=np.arange(len(order)); return u[order],rem[ix]
tot=0; W('I',len(batches)+len(inst)); rap=[]
def yaz(m,cs,rs,ro,a,ix,im=None,ic=None,chunks=None):
    global tot; W('4i',m,int(cs)|2*int(rs),ro,0); W('2I',len(a),len(ix)); buf.write(a.tobytes()); buf.write((ix.astype('<u2') if len(a)<65536 else ix.astype('<u4')).tobytes())
    if len(a)<65536 and len(ix)%2: buf.write(b'\0\0')
    lo=a['p'].min(0); hi=a['p'].max(0); W('6f',*lo,*hi); n=0 if im is None else len(im); W('I',n)
    if n:
        r=np.concatenate([im[:,:,:3].reshape(n,12),ic],1).astype('<f4'); buf.write(r.tobytes()); W('I',len(chunks))
        for c in chunks: W('2I6f',*c)
    tot+=len(ix)//3*max(1,n); rap.append((d['mats'][m]['n'],len(a),len(ix)//3,n))
for (m,cs,rs,ro),L in batches.items():
    off=0; P=[[] for _ in range(5)]
    for x in L:
        for k in range(4): P[k].append(x[k])
        P[4].append(x[4]+off); off+=len(x[0])
    a,ix=mesh(*[np.concatenate(x) for x in P]); yaz(m,cs,rs,ro,a,ix)
for nd,m in inst:
    g=G[nd['g']]; a,ix=mesh(*g); im=np.frombuffer(base64.b64decode(nd['im']),np.float32).reshape(-1,4,4); im=np.einsum('nij,jk->nik',im,m.T) # satır-vektör düzeni
    ic=np.frombuffer(base64.b64decode(nd['ic']),np.float32).reshape(-1,3) if nd['ic'] else np.ones((len(im),3),np.float32)
    ok=np.abs(im[:,:3,:3]).sum((1,2))>1e-6; im,ic=im[ok],ic[ok]
    if not len(im): W; continue
    R=np.abs(a['p']).max(0); r=float(np.linalg.norm(R)); s=np.linalg.norm(im[:,:3,:3],axis=2).max(1)*r; c=im[:,3,:3]
    key=np.floor((c[:,0]+200)/12).astype(int)*1000+np.floor((c[:,2]+200)/12).astype(int); o=np.argsort(key,kind='stable'); im,ic,key,s,c=im[o],ic[o],key[o],s[o],c[o]
    ch=[]
    for k in np.unique(key): w=np.where(key==k)[0]; ch.append((w[0],len(w),*(c[w]-s[w,None]).min(0),*(c[w]+s[w,None]).max(0)))
    yaz(nd['m'],nd['cs'],nd['rs'],nd['ro'],a,ix,im,ic,ch)
# boş kalan örnekleri sayıdan düş
b=bytearray(buf.getvalue()); 
bos=sum(1 for nd,m in inst if not (np.abs(np.frombuffer(base64.b64decode(nd['im']),np.float32).reshape(-1,4,4)[:,:3,:3]).sum((1,2))>1e-6).any())
print('boş örnek',bos); cnt=len(batches)+len(inst); mark=struct.pack('<I',cnt)
head=io.BytesIO(); 
# konumu hesapla
pos=8+sum(5+len(t) for t in texs)+4+len(d['mats'])*struct.calcsize('<16f3i2I'); assert b[pos:pos+4]==mark; b[pos:pos+4]=struct.pack('<I',cnt-bos)
open(A+'sahne.bin','wb').write(b); import zlib
print('dosya KB',len(b)//1000,'sıkışmış KB',len(zlib.compress(bytes(b),9))//1000,'doku KB',sum(map(len,texs))//1000,'parti',cnt-bos,'üçgen',tot)
for r in sorted(rap,key=lambda r:-r[2]*max(1,r[3]))[:14]: print(r)
# gökyüzü ışığı
def sky(v):
    x,y0,z=v[...,0],v[...,1],v[...,2]; y=np.maximum(y0,0); fr=lambda q:q-np.floor(q); mix=lambda a,b,t:a+(b-a)*t[...,None]; ss=lambda a,b,t:(lambda q:q*q*(3-2*q))(np.clip((t-a)/(b-a),0,1))
    h=lambda a,b:fr(np.sin(a*41.3+b*289.1)*43758.5)
    def n(a,b): i,j=np.floor(a),np.floor(b); f,g=a-i,b-j; f=f*f*(3-2*f); g=g*g*(3-2*g); return (h(i,j)*(1-f)+h(i+1,j)*f)*(1-g)+(h(i,j+1)*(1-f)+h(i+1,j+1)*f)*g
    fb=lambda a,b:n(a,b)*.5+n(a*2.1,b*2.1)*.27+n(a*4.3,b*4.3)*.15+n(a*8.7,b*8.7)*.08
    c=mix(np.array([.72,.85,.93]),np.array([.16,.42,.80]),y**.55); k=ss(.48,.78,fb(x/(y0+.18+1e-9)*1.6+3,z/(y0+.18+1e-9)*1.6+3)); c=mix(c,np.array([1,.99,.97]),np.where(y0>.02,k*.85*ss(.02,.2,y0),0))
    s=np.array([-34,58,26.]); s/=np.linalg.norm(s); a=np.maximum(v@s,0); c=c+np.array([1,.85,.6])*(a**60*.6+a**900*6)[...,None]
    return np.where((y0<0)[...,None],mix(np.array([.72,.85,.93]),np.array([.30,.36,.18]),ss(0,.25,-y0)),c)
sz=[128,64,32,16,8,4]; ro=[0,.2,.4,.6,.8,1.]; e=io.BytesIO()
for S,r in zip(sz,ro):
    t=(np.arange(S)+.5)/S*2-1; u,v=np.meshgrid(t,t); o=np.ones_like(u)
    for D in ([o,-v,-u],[-o,-v,u],[u,o,v],[u,-o,-v],[u,-v,o],[-u,-v,-o]):
        N=np.stack(D,-1); N/=np.linalg.norm(N,axis=-1,keepdims=True)
        if r==0: C=sky(N)
        else:
            K=1024; i=np.arange(K); u1=(i+.5)/K; u2=(i*.6180339887)%1; a=r*r; ct=np.sqrt((1-u1)/(1+(a*a-1)*u1)); st=np.sqrt(1-ct*ct); H=np.stack([np.cos(6.2832*u2)*st,np.sin(6.2832*u2)*st,ct],-1)
            L=2*H[:,2:3]*H-np.array([0,0,1]); w=np.maximum(L[:,2],0)
            up=np.where(np.abs(N[...,1:2])<.99,np.array([0,1.,0]),np.array([1.,0,0])); X=np.cross(up,N); X/=np.linalg.norm(X,axis=-1,keepdims=True); Y=np.cross(N,X)
            q=L[:,0][:,None]*X[...,None,:]+L[:,1][:,None]*Y[...,None,:]+L[:,2][:,None]*N[...,None,:]; C=(sky(q)*w[:,None]).sum(-2)/w.sum()
        e.write(np.concatenate([C,np.ones(C.shape[:2]+(1,))],-1).astype('<f2').tobytes())
open(A+'gok.bin','wb').write(e.getvalue()); print('gök KB',len(e.getvalue())//1000)
