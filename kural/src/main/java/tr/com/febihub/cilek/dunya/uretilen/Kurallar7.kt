// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

fun wearShot(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var k: Any? = a1_
var L: Any? = nes(Yay(ob(GAME, "look")), null, yaz(c), k)
if ((!es(c, "sapka"))) {
ata(L, "sapka", "yok")
}
if ((!es(c, "aks"))) {
ata(L, "aks", "yok")
}
var f: Any? = (es(c, "sapka") || es(c, "sac"))
return snapshot(ob(farmerModel(L), "g"), yeni("Vector3", 0.0, (if (dogru(f)) 1.42 else 0.98), 0.0), (if (dogru(f)) (if (es(c, "sac")) 1.0 else 0.98) else 1.1), (if (es(k, "sepet")) 2.5 else (if (es(c, "sac")) 0.75 else 0.42)), 200.0)
}
val wearShot_f = Fn { a_ -> wearShot(a_.al(0), a_.al(1)) }

fun frame(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var dt: Any? = a0_
var skip: Any? = a1_
ata(uT, "value", art(ob(uT, "value"), dt))
var now: Any? = simdi()
updateCam(dt)
if (dogru(ob(dyn, "size"))) {
d748@ for (e748 in yinele(diz(Yay(dyn)))) {
var i: Any? = e748
writeTile(i, now)
}
dirtyInst()
}
stepPests(dt)
stepWorkers(now)
drawObs(now)
stepArea(dt)
stepActors(dt)
stepCrew(dt)
stepTruck(dt)
stepVisit(dt)
stepLife(dt)
stepFarmer(dt)
stepChest(dt)
stepStaff(dt)
stepCrows(dt)
stepFest(dt)
stepWeather(dt)
stepFx(dt)
stepBump(dt)
stepClouds(dt)
stepCart(dt)
stepLabels(dt)
if (dogru(ob(grid, "visible"))) {
ata(ob(pad, "material"), "opacity", ata(ob(pads, "material"), "opacity", (0.45 + (kotlin.math.sin((say(ob(uT, "value")) * 5.0)) * 0.12))))
}
edgePan(dt)
showRange()
ata(ob(sun, "shadow"), "needsUpdate", es((say(fr).also { q749 -> fr = q749 + 1.0 } % say(ob(q, "ev"))), 0.0))
if (!dogru(skip)) {
cm(renderer, "render", scene, camera)
}
return Yok
}
val frame_f = Fn { a_ -> frame(a_.al(0), a_.al(1)) }

fun makeSky(): Any? {
var m: Any? = (yeni("ShaderMaterial", nes("uniforms", nes("uN", nes("value", 0.0), "uD", nes("value", 0.0), "uW", nes("value", 0.0)), "side", ob(T, "BackSide"), "depthWrite", false, "fog", false, "vertexShader", "varying vec3 d; void main(){ d = position; gl_Position = projectionMatrix * modelViewMatrix * vec4(position,1.); }", "fragmentShader", ("uniform float uN,uD,uW; varying vec3 d; float h(vec2 p){return fract(sin(dot(p,vec2(41.3,289.1)))*43758.5);} float n(vec2 p){vec2 i=floor(p),f=fract(p);f=f*f*(3.-2.*f);return mix(mix(h(i),h(i+vec2(1,0)),f.x),mix(h(i+vec2(0,1)),h(i+vec2(1,1)),f.x),f.y);} float fb(vec2 p){return n(p)*.5+n(p*2.1)*.27+n(p*4.3)*.15+n(p*8.7)*.08;}\n      void main(){ vec3 v=normalize(d); float y=max(v.y,0.); vec3 c=mix(vec3(.72,.85,.93),vec3(.16,.42,.80),pow(y,.55)); if(v.y>.02){ vec2 p=v.xz/(v.y+.18)*1.6; float k=smoothstep(.48,.78,fb(p+3.)); c=mix(c,vec3(1.,.99,.97),k*.85*smoothstep(.02,.2,v.y)); } vec3 s=normalize(vec3(-34.,58.,26.)); float a=max(dot(v,s),0.); c+=vec3(1.,.85,.6)*(pow(a,60.)*.6+pow(a,900.)*6.); if(v.y<0.) c=mix(vec3(.72,.85,.93),vec3(.30,.36,.18),smoothstep(0.,-.25,v.y)); vec3 nc=mix(vec3(.10,.16,.32),vec3(.02,.04,.13),pow(y,.5)); vec2 sp=floor(v.xz/(v.y+.3)*90.); nc+=step(.9965,h(sp))*step(.05,v.y)*.8; c=mix(c,mix(vec3(1.,.62,.38),c*vec3(1.,.72,.68),smoothstep(0.,.5,y)),uD*.8); c=mix(c,nc,uN); c=mix(c,vec3(.50,.56,.61)*(1.-uN*.75),uW*.7); gl_FragColor=vec4(c,1.);\n      #include <tonemapping_fragment>\n      #include <colorspace_fragment>\n      }")))).also { q750 -> skyMat = q750 }
return yeni("Mesh", yeni("SphereGeometry", 400.0, 32.0, 20.0), m)
}
val makeSky_f = Fn { a_ -> makeSky() }

fun buildShot(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var o: Any? = makeModel(id)
var l: Any? = (if (dogru(ob(ob(GAME, "producers"), id))) ob(ob(ob(GAME, "producers"), id), "level") else 1.0)
ata(ob(o, "scaf"), "visible", false)
ata(ob(o, "lv5"), "visible", (say(l) >= 5.0))
ata(ob(o, "lv10"), "visible", (say(l) >= 10.0))
return shot(id, ob(o, "g"), 230.0)
}
val buildShot_f = Fn { a_ -> buildShot(a_.al(0)) }

fun treeShot(): Any? {
return shot("tree", ob(makeModel("tree"), "g"), 170.0)
}
val treeShot_f = Fn { a_ -> treeShot() }

fun spots(): Any? {
var L: Any? = diz()
var C: Any? = nes("market", "#e0533f", "house", "#d9483a", "tree", "#f3a6c8")
d751@ for (e751 in anahtarlar(objs)) {
var id: Any? = e751
if (!dogru(isItem(id))) {
cm(L, "push", diz((say(art(ob(ob(objs, id), "x"), HALF)) / say(CELL)), (say(art(ob(ob(objs, id), "z"), HALF)) / say(CELL)), veya(ob(C, id)) { "#5b86ae" }))
}
}
return L
}
val spots_f = Fn { a_ -> spots() }

fun sale(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var i: Any? = a0_
var v: Any? = a1_
var n: Any? = cm(G_performance, "now")
if ((((((say(n) - say(saleT)) < 1100.0) || (say(ob(cam, "dist")) > 64.0)) || dogru(sheetOpenC())) || dogru(ob(G_document, "hidden")))) {
return Yok
}
var b: Any? = ob(ob(veya(ob(labels, "market")) { nes("bub", diz()) }, "bub"), i)
if ((!dogru(b) || es(ob(ob(b, "style"), "display"), "none"))) {
return Yok
}
saleT = n
var o: Any? = cm(G_document, "createElement", "span")
ata(o, "className", "w-sale")
ata(o, "innerHTML", (("+" + yaz(fmtN(v))) + yaz(COIN)))
cm(b, "appendChild", o)
sonra(Fn f752@{ a_ -> 
return@f752 cm(o, "remove")
Yok }, 1200.0)
return Yok
}
val sale_f = Fn { a_ -> sale(a_.al(0), a_.al(1)) }
