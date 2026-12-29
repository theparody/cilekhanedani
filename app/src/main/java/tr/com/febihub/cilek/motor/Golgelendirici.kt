package tr.com.febihub.cilek.motor

import android.opengl.GLES30.*

class Program(tepe: String, piksel: String) {
    val id = glCreateProgram(); private val yer = HashMap<String, Int>()
    init { for ((t, s) in listOf(GL_VERTEX_SHADER to tepe, GL_FRAGMENT_SHADER to piksel)) { val h = glCreateShader(t); glShaderSource(h, s); glCompileShader(h); val r = IntArray(1); glGetShaderiv(h, GL_COMPILE_STATUS, r, 0); check(r[0] != 0) { "gölgelendirici: " + glGetShaderInfoLog(h) }; glAttachShader(id, h) }
        glLinkProgram(id); val r = IntArray(1); glGetProgramiv(id, GL_LINK_STATUS, r, 0); check(r[0] != 0) { "program: " + glGetProgramInfoLog(id) } }
    fun y(ad: String) = yer.getOrPut(ad) { glGetUniformLocation(id, ad) }
}

/** Işık hesabı, web oyunundaki malzemeyle aynı formülleri kullanır (GGX, gökyüzü ışığı, ACES renk eğrisi). */
object Golgelendirici {
    fun bayraklar(c: Int) = buildString {
        append("#version 300 es\n"); for ((b, ad) in listOf(1 to "DOKU", 2 to "NORMAL", 4 to "ESIK", 8 to "ALFA", 16 to "YAPRAK", 32 to "CIFT", 256 to "KAR", 512 to "DUZ")) if (c and b != 0) append("#define $ad\n"); append("#define MEVSIM ${c shr 6 and 3}\n")
    }
    private const val ORTAK = """precision highp float;
layout(location=0) in vec3 aP; layout(location=1) in vec3 aN; layout(location=2) in vec2 aU; layout(location=3) in vec3 aC; layout(location=4) in vec3 i0; layout(location=5) in vec3 i1; layout(location=6) in vec3 i2; layout(location=7) in vec3 i3; layout(location=8) in vec3 iC;
uniform mat4 uVP; uniform float uT, uR; out vec2 vU;
vec3 yer(){ vec3 p=aP; float k=max(aP.y,0.)*uR; p.x+=sin(uT*1.6+i3.x*.45+i3.z*.3+aP.x*.8)*k; p.z+=cos(uT*1.3+i3.z*.5+aP.z*.8)*k*.7; return mat3(i0,i1,i2)*p+i3; }
"""
    const val TEPE = ORTAK + """uniform mat4 uGVP; uniform vec3 uKay,uDK; out vec3 vW, vN, vC; out vec4 vG; uniform float uKose;
void main(){ vec3 w=yer()+uKay; mat3 m=mat3(i0,i1,i2); vN=normalize(m*(aN/vec3(dot(i0,i0),dot(i1,i1),dot(i2,i2)))); vW=w; vC=mix(vec3(1.),aC,uKose)*iC; vU=aU*(1.+uDK.z)+uDK.xy; vG=uGVP*vec4(w+vN*.045,1.); gl_Position=uVP*vec4(w,1.); }"""
    const val GOLGE_TEPE = ORTAK + "void main(){ vU=aU; gl_Position=uVP*vec4(yer(),1.); }"
    const val GOLGE_PIKSEL = """precision mediump float; in vec2 vU; uniform sampler2D uDoku; uniform float uEsik;
void main(){
#ifdef ESIK
 if(texture(uDoku,vU).a<uEsik) discard;
#endif
}"""
    private const val TON = """uniform float uTon; vec3 ton(vec3 c){ if(uTon<.5){ c=clamp(c,0.,1.); return mix(c*12.92,1.055*pow(max(c,vec3(1e-6)),vec3(.41666))-.055,step(.0031308,c)); } c*=1.02/.6; c=mat3(.59719,.07600,.02840,.35458,.90834,.13383,.04823,.01566,.83777)*c; vec3 a=c*(c+.0245786)-.000090537,b=c*(.983729*c+.4329510)+.238081; c=clamp(mat3(1.60475,-.10208,-.00327,-.53108,1.10813,-.07276,-.07367,-.00605,1.07602)*(a/b),0.,1.); return mix(c*12.92,1.055*pow(max(c,vec3(1e-6)),vec3(.41666))-.055,step(.0031308,c)); }
"""
    const val PIKSEL = """precision highp float; precision highp sampler2DShadow; precision highp samplerCube;
in vec2 vU; in vec3 vW,vN,vC; in vec4 vG; out vec4 oR;
uniform sampler2D uDoku,uNormal,uAlfa; uniform sampler2DShadow uGolge; uniform samplerCube uGok;
uniform vec3 uRenk,uIsima,uGoz,uGunes,uGunesR,uUst,uAlt,uSis,uMevR; uniform vec2 uSisM; uniform float uPuruz,uMetal,uEsik,uSaydam,uNG,uKar,uKarM,uMevK,uGokG,uGolgeB;
""" + TON + """
float golge(){ if(uGolgeB<0.) return 1.; vec3 s=vG.xyz*.5+.5; s.z-=.0006; if(any(lessThan(s,vec3(0.)))||any(greaterThan(s,vec3(1.)))) return 1.; float f=fract(52.9829189*fract(dot(gl_FragCoord.xy,vec2(.06711056,.00583715))))*6.2831853,t=0.; for(int i=0;i<5;i++){ float r=sqrt((float(i)+.5)/5.),a=float(i)*2.39996323+f; t+=texture(uGolge,vec3(s.xy+vec2(cos(a),sin(a))*r*2.5/uGolgeB,s.z)); } return t*.2; }
void main(){ vec4 d=vec4(uRenk*vC,uSaydam);
#ifdef DOKU
 vec4 t=texture(uDoku,vU); d*=t;
#endif
#ifdef ALFA
 d.a*=texture(uAlfa,vU).g;
#endif
#ifdef ESIK
 if(d.a<uEsik) discard; d.a=1.;
#endif
#ifdef DUZ
 oR=vec4(mix(ton(d.rgb),uSis,smoothstep(uSisM.x,uSisM.y,1./gl_FragCoord.w)),d.a); return;
#endif
 float yuz=1.;
#if defined(CIFT) && !defined(YAPRAK)
 yuz=gl_FrontFacing?1.:-1.;
#endif
 vec3 n0=normalize(vN)*yuz,n=n0;
#ifdef NORMAL
 vec3 q0=dFdx(vW),q1=dFdy(vW); vec2 s0=dFdx(vU),s1=dFdy(vU); vec3 a1=cross(q1,n0),a0=cross(n0,q0),T=a1*s0.x+a0*s1.x,B=a1*s0.y+a0*s1.y; float dt=max(dot(T,T),dot(B,B)),k=dt==0.?0.:inversesqrt(dt); vec3 m=texture(uNormal,vU).xyz*2.-1.; m.xy*=uNG*yuz; n=normalize(T*k*m.x+B*k*m.y+n0*m.z);
#endif
#if MEVSIM > 0
 float lm=dot(d.rgb,vec3(.3,.6,.1)); vec3 sc=uMevR;
 #if MEVSIM == 2
 sc*=mix(vec3(1.,1.55,1.),vec3(1.05,.62,1.),fract(vC.r*5.+vC.g*3.));
 #endif
 d.rgb=mix(d.rgb,lm*sc,uMevK);
#endif
#ifdef KAR
 d.rgb=mix(d.rgb,vec3(1.3,1.33,1.38),uKar*uKarM*smoothstep(.25,.75,n.y));
#endif
 vec3 v=normalize(uGoz-vW),gx=max(abs(dFdx(n0)),abs(dFdy(n0))); float pu=min(max(uPuruz,.0525)+max(max(gx.x,gx.y),gx.z),1.),al=pu*pu,a2=al*al,nv=clamp(dot(n,v),0.,1.),nl=clamp(dot(n,uGunes),0.,1.);
 vec3 df=d.rgb*(1.-uMetal),f0=mix(vec3(.04),d.rgb,uMetal),h=normalize(uGunes+v); float nh=clamp(dot(n,h),0.,1.),vh=clamp(dot(v,h),0.,1.);
 vec3 is=nl*uGunesR*(nl>0.?golge():1.); float D=nh*nh*(a2-1.)+1.; D=.31830989*a2/(D*D); float V=.5/max(nl*sqrt(a2+(1.-a2)*nv*nv)+nv*sqrt(a2+(1.-a2)*nl*nl),1e-6); vec3 Fr=f0+(1.-f0)*exp2((-5.55473*vh-6.98316)*vh);
 vec3 c=is*(df*.31830989+Fr*V*D)+mix(uAlt,uUst,.5*n.y+.5)*df*.31830989;
 vec4 r4=pu*vec4(-1.,-.0275,-.572,.022)+vec4(1.,.0425,1.04,-.04); float a04=min(r4.x*r4.x,exp2(-9.28*nv))*r4.x+r4.y; vec2 ab=vec2(-1.04,1.04)*a04+r4.zw; vec3 ss=f0*ab.x+ab.y; float em=1.-ab.x-ab.y; vec3 fa=f0+(1.-f0)*.047619,ms=ss*fa/(1.-em*fa)*em;
 vec3 rv=normalize(mix(reflect(-v,n),n,pu*pu*pu*pu)),ra=textureLod(uGok,rv,pu*5.).rgb*uGokG,ir=textureLod(uGok,n,5.).rgb*uGokG;
 c+=ra*ss+ms*ir+df*(1.-(ss+ms))*ir+uIsima;
 c=mix(ton(c),uSis,smoothstep(uSisM.x,uSisM.y,1./gl_FragCoord.w)); oR=vec4(c,d.a); }"""
    const val GOK_TEPE = "#version 300 es\nprecision highp float; uniform mat4 uTers; out vec3 d; void main(){ vec2 p=vec2(float((gl_VertexID<<1)&2),float(gl_VertexID&2))*2.-1.; vec4 a=uTers*vec4(p,1.,1.),b=uTers*vec4(p,-1.,1.); d=a.xyz/a.w-b.xyz/b.w; gl_Position=vec4(p,1.,1.); }"
    val GOK_PIKSEL = "#version 300 es\nprecision highp float; in vec3 d; out vec4 oR; uniform float uN,uD,uW;\n$TON" + """float h(vec2 p){return fract(sin(dot(p,vec2(41.3,289.1)))*43758.5);} float n(vec2 p){vec2 i=floor(p),f=fract(p);f=f*f*(3.-2.*f);return mix(mix(h(i),h(i+vec2(1,0)),f.x),mix(h(i+vec2(0,1)),h(i+vec2(1,1)),f.x),f.y);} float fb(vec2 p){return n(p)*.5+n(p*2.1)*.27+n(p*4.3)*.15+n(p*8.7)*.08;}
void main(){ vec3 v=normalize(d); float y=max(v.y,0.); vec3 c=mix(vec3(.72,.85,.93),vec3(.16,.42,.80),pow(y,.55)); if(v.y>.02){ vec2 p=v.xz/(v.y+.18)*1.6; float k=smoothstep(.48,.78,fb(p+3.)); c=mix(c,vec3(1.,.99,.97),k*.85*smoothstep(.02,.2,v.y)); } vec3 s=normalize(vec3(-34.,58.,26.)); float a=max(dot(v,s),0.); c+=vec3(1.,.85,.6)*(pow(a,60.)*.6+pow(a,900.)*6.); if(v.y<0.) c=mix(vec3(.72,.85,.93),vec3(.30,.36,.18),smoothstep(0.,.25,-v.y)); vec3 nc=mix(vec3(.10,.16,.32),vec3(.02,.04,.13),pow(y,.5)); vec2 sp=floor(v.xz/(v.y+.3)*90.); nc+=step(.9965,h(sp))*step(.05,v.y)*.8; c=mix(c,mix(vec3(1.,.62,.38),c*vec3(1.,.72,.68),smoothstep(0.,.5,y)),uD*.8); c=mix(c,nc,uN); c=mix(c,vec3(.50,.56,.61)*(1.-uN*.75),uW*.7); oR=vec4(ton(c),1.); }"""

    const val YAGMUR_TEPE = "#version 300 es\nprecision highp float; layout(location=0) in vec3 aP; layout(location=1) in float e; uniform mat4 uVP; uniform float uT; void main(){ vec3 p=aP; p.y=mod(p.y-uT*24.,26.)+e*.9; p.x+=e*.12; gl_Position=uVP*vec4(p,1.); }"
    const val YAGMUR_PIKSEL = "#version 300 es\nprecision mediump float; uniform float uA; out vec4 o; void main(){ o=vec4(.82,.9,1.,uA); }"
    const val KAR_TEPE = "#version 300 es\nprecision highp float; layout(location=0) in vec3 aP; uniform mat4 uVP; uniform float uT,uP; void main(){ vec3 p=aP; p.y=mod(p.y-uT*(1.6+fract(p.x*7.)),24.); p.x+=sin(uT*.8+p.z)*.7; p.z+=cos(uT*.6+p.x)*.5; gl_Position=uVP*vec4(p,1.); gl_PointSize=clamp(uP*(70.+60.*fract(p.z*3.))/gl_Position.w,1.5,9.*uP); }"
    const val KAR_PIKSEL = "#version 300 es\nprecision mediump float; uniform float uA; out vec4 o; void main(){ float d=length(gl_PointCoord-.5); o=vec4(1.,1.,1.,uA*smoothstep(.5,.15,d)); }"
    /** Hep kameraya bakan yumuşak yuvarlak (duman). */
    const val PUL_TEPE = "#version 300 es\nprecision highp float; uniform mat4 uVP; uniform vec3 uYer,uSag,uUst; uniform vec2 uBoy; out vec2 u; void main(){ vec2 q=vec2(float(gl_VertexID&1),float(gl_VertexID>>1))-.5; u=q*2.; gl_Position=uVP*vec4(uYer+uSag*q.x*uBoy.x+uUst*q.y*uBoy.y,1.); }"
    const val PUL_PIKSEL = "#version 300 es\nprecision mediump float; in vec2 u; uniform vec4 uRenk; out vec4 o; void main(){ float r=length(u); o=vec4(uRenk.rgb,uRenk.a*.75*clamp(1.-(r*32.-2.)/29.,0.,1.)); }"
    const val BULUT_TEPE = "#version 300 es\nprecision highp float; uniform mat4 uVP; uniform vec3 uK; uniform vec2 uD; out vec2 u; void main(){ vec2 q=vec2(float(gl_VertexID&1),float(gl_VertexID>>1)); u=q*2.2+uD; gl_Position=uVP*vec4(uK.x+(q.x-.5)*260.,9.,uK.z-(q.y-.5)*260.,1.); }"
    const val BULUT_PIKSEL = "#version 300 es\nprecision mediump float; in vec2 u; uniform sampler2D uDoku; uniform float uA; out vec4 o; void main(){ o=vec4(.0135,.0555,.1595,uA*texture(uDoku,u).r); }"
}
