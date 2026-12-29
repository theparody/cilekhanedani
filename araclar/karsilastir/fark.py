import json,sys
A,B=[open(f,encoding='utf8').read().rstrip('\n').split('\n') for f in sys.argv[1:3]]; ATLA={'lastSave','startedAt'}
def d(a,b,p,o):
    if len(o)>25: return
    if isinstance(a,dict) and isinstance(b,dict):
        for k in list(a)+[k for k in b if k not in a]:
            if k in ATLA and p=='': continue
            if k not in a or k not in b: o.append((p+'.'+k,a.get(k,'-yok-'),b.get(k,'-yok-')))
            else: d(a[k],b[k],p+'.'+k,o)
        if p and list(a)!=list(b) and set(a)==set(b): o.append((p+' (sıra)',list(a)[:6],list(b)[:6]))
    elif isinstance(a,list) and isinstance(b,list):
        if len(a)!=len(b): o.append((p+'.length',len(a),len(b)))
        for i,(x,y) in enumerate(zip(a,b)): d(x,y,f'{p}[{i}]',o)
    elif isinstance(a,(int,float)) and isinstance(b,(int,float)) and not isinstance(a,bool):
        if abs(a-b)>1e-9*max(1,abs(a)): o.append((p,a,b))
    elif a!=b: o.append((p,a,b))
for i,(x,y) in enumerate(zip(A,B)):
    r1,j1=x.split('\t',1); r2,j2=y.split('\t',1); o=[]; d(json.loads(j1),json.loads(j2),'',o)
    if o or r1!=r2:
        print(f'FARK: {i}. kayıt, rastgele {"aynı" if r1==r2 else "farklı"}'); [print('  ',q[0],'| html',str(q[1])[:110],'| kotlin',str(q[2])[:110]) for q in o[:18]]; sys.exit(1)
print('AYNI:',min(len(A),len(B)),'kayıt,',len(A)==len(B))
