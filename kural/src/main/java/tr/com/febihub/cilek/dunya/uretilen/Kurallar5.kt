// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

fun stepTruck(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var on: Any? = !!(dogru(ob(GAME, "truck")) && dogru(ob(ob(GAME, "truck"), "on")))
var v: Any? = 0.0
if (es(truckPh, "gone")) {
if (!dogru(on)) {
return Yok
}
truckPh = "in"
truckX = 74.0
}
if (es(truckPh, "in")) {
var d: Any? = (say(truckX) - say(TRX))
v = enk(13.0, ((say(d) * 1.4) + 0.3))
truckX = say(truckX) - (enk(say(d), (say(v) * say(dt))))
if ((say(d) < 0.05)) {
truckPh = "here"
}
}
if (((es(truckPh, "here") || es(truckPh, "in")) && !dogru(on))) {
truckPh = "out"
truckV = v
}
if (es(truckPh, "out")) {
truckV = enk(12.0, say(art(truckV, (say(dt) * 4.0))))
v = truckV
truckX = say(truckX) - ((say(v) * say(dt)))
if ((say(truckX) < (-84.0))) {
truckPh = "gone"
}
}
ata(truck, "visible", !es(truckPh, "gone"))
var x: Any? = truckX
var z: Any? = art(roadZ(x), 1.25)
var s: Any? = ((2.6 * 0.055) * kotlin.math.cos(((say(x) * 0.055) + 0.4)))
cm(ob(truck, "position"), "set", x, art(art(hillH(x, z), 0.02), (kotlin.math.sin((say(ob(uT, "value")) * 22.0)) * 0.008)), z)
ata(ob(truck, "rotation"), "y", (-kotlin.math.atan(say(s))))
d565@ for (e565 in yinele(truckW)) {
var w: Any? = e565
ata(ob(w, "rotation"), "z", art(ob(ob(w, "rotation"), "z"), ((say(v) * say(dt)) / 0.47)))
}
cm(ob(truckBox, "min"), "set", (say(x) - 3.0), 0.0, (say(z) - 1.1))
cm(ob(truckBox, "max"), "set", art(x, 2.8), 2.5, art(z, 1.1))
return Yok
}
val stepTruck_f = Fn { a_ -> stepTruck(a_.al(0)) }

fun truckLabel(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var s: Any? = a0_
var slow: Any? = a1_
var L: Any? = label("truck")
var q: Any? = ob(GAME, "truck")
if (((!dogru(ob(truck, "visible")) || !dogru(q)) || !dogru(ob(q, "on")))) {
ata(ob(ob(L, "e"), "style"), "display", "none")
return Yok
}
put(ob(L, "e"), truckX, 3.0, art(roadZ(truckX), 1.25), s)
if (dogru(slow)) {
var n: Any? = Yok
n = cm(ob(q, "items"), "reduce", Fn f566@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f566 art(a, ob(i, "n"))
Yok }, 0.0)
var h: Any? = Yok
h = cm(ob(q, "items"), "reduce", Fn f567@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f567 art(a, ob(i, "have"))
Yok }, 0.0)
setTxt(ob(L, "b"), "Kamyon")
setTxt(ob(L, "s"), ("Kalkış " + yaz(mmss(((say(ob(q, "until")) - simdi()) / 1000.0)))))
ata(ob(ob(L, "fill"), "style"), "width", (yaz(((say(h) / say(n)) * 100.0)) + "%"))
cm(ob(ob(L, "e"), "classList"), "toggle", "note", cm(ob(q, "items"), "some", Fn f568@{ a_ -> 
var i: Any? = a_.al(0)
return@f568 (kiyas("<", ob(i, "have"), ob(i, "n")) && (say(ob(ob(GAME, "inventory"), ob(i, "k"))) > 0.0))
Yok }))
}
return Yok
}
val truckLabel_f = Fn { a_ -> truckLabel(a_.al(0), a_.al(1)) }

fun fidLabel(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var id: Any? = a0_
var o: Any? = a1_
var s: Any? = a2_
var slow: Any? = a3_
var L: Any? = label(id)
if ((say(ob(cam, "dist")) > 64.0)) {
ata(ob(ob(L, "e"), "style"), "display", "none")
return Yok
}
put(ob(L, "e"), ob(o, "x"), art(ob(o, "h"), 0.3), ob(o, "z"), s)
if (!dogru(slow)) {
return Yok
}
var q: Any? = ob(ob(GAME, "mel"), "on")
var rd: Any? = fidReady()
setTxt(ob(L, "b"), "Fidanlık")
setTxt(ob(L, "s"), (if (dogru(rd)) "Filiz hazır" else (if (dogru(q)) ("Filizleniyor " + yaz(mmss(((say(ob(q, "e")) - simdi()) / 1000.0)))) else "Dokun, çaprazla")))
cm(ob(ob(L, "e"), "classList"), "toggle", "note", !!dogru(rd))
ata(ob(ob(L, "bar"), "style"), "display", (if ((dogru(q) && !dogru(rd))) "" else "none"))
if (dogru(q)) {
ata(ob(ob(L, "fill"), "style"), "width", (yaz(clamp((100.0 - (((say(ob(q, "e")) - simdi()) / say(ob(q, "ms"))) * 100.0)), 0.0, 100.0)) + "%"))
}
return Yok
}
val fidLabel_f = Fn { a_ -> fidLabel(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun chefLabel(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var id: Any? = a0_
var o: Any? = a1_
var s: Any? = a2_
var slow: Any? = a3_
var L: Any? = label(id)
if ((say(ob(cam, "dist")) > 64.0)) {
ata(ob(ob(L, "e"), "style"), "display", "none")
return Yok
}
put(ob(L, "e"), ob(o, "x"), art(ob(o, "h"), 0.4), ob(o, "z"), s)
if (!dogru(slow)) {
return Yok
}
if (!dogru(ob(L, "pop"))) {
var w: Any? = cm(G_document, "createElement", "div")
ata(w, "className", "w-pops")
ata(L, "pop", cm(G_document, "createElement", "button"))
ata(ob(L, "pop"), "className", "w-pop get")
cm(ob(L, "pop"), "setAttribute", "aria-label", "Yemekleri al")
ata(ob(L, "pop"), "onclick", Fn f569@{ a_ -> 
var e: Any? = a_.al(0)
cm(e, "stopPropagation")
chefTakeAll(ob(L, "pop"))
Yok })
cm(w, "appendChild", ob(L, "pop"))
cm(ob(L, "e"), "appendChild", w)
}
var C: Any? = ob(GAME, "chef")
var n: Any? = (if ((dogru(place) || dogru(inTutorial()))) 0.0 else chefReady())
var p: Any? = Yok
p = ob(cm(cm(ob(C, "p"), "filter", Fn f570@{ a_ -> 
var q: Any? = a_.al(0)
return@f570 !dogru(potReady(q))
Yok }), "sort", Fn f571@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f571 (say(ob(a, "end")) - say(ob(b, "end")))
Yok }), 0.0)
var k: Any? = art(n, (if (dogru(n)) ob(cm(ob(C, "p"), "find", potReady_f), "r") else ""))
if ((!es(ob(L, "pk"), k))) {
ata(L, "pk", k)
ata(ob(ob(L, "pop"), "style"), "display", (if (dogru(n)) "" else "none"))
if (dogru(n)) {
ata(ob(L, "pop"), "innerHTML", (yaz(ob(ob(ITEMS_INFO, ob(cm(ob(C, "p"), "find", potReady_f), "r")), "icon")) + ("<b>" + yaz(n) + "</b>")))
}
}
setTxt(ob(L, "b"), "Usta Mutfağı")
setTxt(ob(L, "s"), (if (dogru(n)) "Yemek hazır" else (if (dogru(p)) ("Pişiyor " + yaz(mmss(((say(ob(p, "end")) - simdi()) / 1000.0)))) else "Dokun, pişir")))
ata(ob(ob(L, "bar"), "style"), "display", (if (dogru(p)) "" else "none"))
if (dogru(p)) {
ata(ob(ob(L, "fill"), "style"), "width", (yaz(clamp((100.0 - (((say(ob(p, "end")) - simdi()) / say(ob(p, "ms"))) * 100.0)), 0.0, 100.0)) + "%"))
}
return Yok
}
val chefLabel_f = Fn { a_ -> chefLabel(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun itemLabel(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var id: Any? = a0_
var o: Any? = a1_
var s: Any? = a2_
var slow: Any? = a3_
var it: Any? = itemFind(id)
if ((dogru(it) && es(ob(it, "t"), "mutfak"))) {
return chefLabel(id, o, s, slow)
}
if ((dogru(it) && es(ob(it, "t"), "fidanlik"))) {
return fidLabel(id, o, s, slow)
}
if ((!dogru(it) || ((!es(ob(it, "t"), "kedievi")) && (!es(ob(it, "t"), "kumes"))))) {
return Yok
}
var cat: Any? = es(ob(it, "t"), "kedievi")
var f: Any? = isFed(it)
var sh: Any? = veya(veya(veya(cat) { f }) { (say(ob(it, "hs")) > 0.0) }) { (say(ob(ob(GAME, "inventory"), "balik")) > 0.0) }
var L: Any? = label(id)
if ((!dogru(sh) || (say(ob(cam, "dist")) > 60.0))) {
ata(ob(ob(L, "e"), "style"), "display", "none")
return Yok
}
put(ob(L, "e"), ob(o, "x"), art(ob(o, "h"), 0.5), ob(o, "z"), s)
if (dogru(slow)) {
if (!dogru(cat)) {
if (!dogru(ob(L, "pop"))) {
var w: Any? = cm(G_document, "createElement", "div")
ata(w, "className", "w-pops")
ata(L, "pop", cm(G_document, "createElement", "button"))
ata(ob(L, "pop"), "className", "w-pop get")
cm(ob(L, "pop"), "setAttribute", "aria-label", "Tavukları topla")
ata(ob(L, "pop"), "onclick", Fn f572@{ a_ -> 
var e: Any? = a_.al(0)
cm(e, "stopPropagation")
henTake(it, ob(L, "pop"))
Yok })
cm(w, "appendChild", ob(L, "pop"))
cm(ob(L, "e"), "appendChild", w)
}
var n: Any? = (if ((dogru(place) || dogru(inTutorial()))) 0.0 else bit("|", say(ob(it, "hs")), 0.0))
if ((!es(ob(L, "pk"), n))) {
ata(L, "pk", n)
ata(ob(ob(L, "pop"), "style"), "display", (if (dogru(n)) "" else "none"))
ata(ob(L, "pop"), "innerHTML", (yaz(svgI("drum")) + ("<b>" + yaz(n) + "</b>")))
}
}
setTxt(ob(L, "b"), (if (dogru(cat)) catName(it) else (if (dogru(f)) (if (kiyas(">=", ob(it, "hs"), HEN_MAX)) "Kümes dolu" else ("Tavuk " + yaz(mmss((say(henLeft(it)) / 1000.0))))) else "Tavuklar acıktı")))
setTxt(ob(L, "s"), (if (dogru(f)) ("Tok " + yaz(mmss(((say(ob(it, "fed")) - simdi()) / 1000.0)))) else (if (dogru(cat)) "Acıktı, dokun" else "Dokun, balık ver")))
ata(ob(ob(L, "bar"), "style"), "display", "none")
}
return Yok
}
val itemLabel_f = Fn { a_ -> itemLabel(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun makeWeather(): Any? {
var n: Any? = 900.0
var p: Any? = yeni("Float32Array", (say(n) * 6.0))
var e: Any? = yeni("Float32Array", (say(n) * 2.0))
run {
var i: Any? = 0.0
d573@ while (kiyas("<", i, n)) {
var x: Any? = rr((-34.0), 34.0)
var y: Any? = rr(0.0, 26.0)
var z: Any? = rr((-34.0), 34.0)
cm(p, "set", diz(x, y, z, x, y, z), (say(i) * 6.0))
ata(e, ((say(i) * 2.0) + 1.0), 1.0)
i = say(i) + 1.0
}
}
var g: Any? = yeni("BufferGeometry")
cm(g, "setAttribute", "position", yeni("BufferAttribute", p, 3.0))
cm(g, "setAttribute", "e", yeni("BufferAttribute", e, 1.0))
rainMesh = yeni("LineSegments", g, yeni("ShaderMaterial", nes("transparent", true, "depthWrite", false, "uniforms", nes("uT", uT, "uA", nes("value", 0.0)), "vertexShader", "attribute float e; uniform float uT; void main(){ vec3 p=position; p.y=mod(p.y-uT*24.,26.)+e*.9; p.x+=e*.12; gl_Position=projectionMatrix*modelViewMatrix*vec4(p,1.); }", "fragmentShader", "uniform float uA; void main(){ gl_FragColor=vec4(.82,.9,1.,uA); }")))
ata(rainMesh, "frustumCulled", false)
ata(rainMesh, "visible", false)
cm(scene, "add", rainMesh)
var sn: Any? = 1400.0
var sp: Any? = yeni("Float32Array", (say(sn) * 3.0))
run {
var i: Any? = 0.0
d574@ while (kiyas("<", i, sn)) {
cm(sp, "set", diz(rr((-34.0), 34.0), rr(0.0, 24.0), rr((-34.0), 34.0)), (say(i) * 3.0))
i = say(i) + 1.0
}
}
var sg: Any? = yeni("BufferGeometry")
cm(sg, "setAttribute", "position", yeni("BufferAttribute", sp, 3.0))
snowMesh = yeni("Points", sg, yeni("ShaderMaterial", nes("transparent", true, "depthWrite", false, "uniforms", nes("uT", uT, "uA", nes("value", 0.0), "uP", nes("value", 1.0)), "vertexShader", "uniform float uT,uP; void main(){ vec3 p=position; p.y=mod(p.y-uT*(1.6+fract(p.x*7.)),24.); p.x+=sin(uT*.8+p.z)*.7; p.z+=cos(uT*.6+p.x)*.5; vec4 v=modelViewMatrix*vec4(p,1.); gl_Position=projectionMatrix*v; gl_PointSize=clamp(uP*(70.+60.*fract(p.z*3.))/-v.z,1.5,9.*uP); }", "fragmentShader", "uniform float uA; void main(){ float d=length(gl_PointCoord-.5); gl_FragColor=vec4(1.,1.,1.,uA*smoothstep(.5,.15,d)); }")))
ata(snowMesh, "frustumCulled", false)
ata(snowMesh, "visible", false)
cm(scene, "add", snowMesh)
drift = inst(paintGeo(leafBlade(0.26, 0.09, 0.15, 3.0, 2.0, 0.05), 16777215.0), yeni("MeshStandardMaterial", nes("side", ob(T, "DoubleSide"), "roughness", 0.8)), 46.0, false)
ata(drift, "visible", false)
flies = inst(paintGeo(cm(G, "sph", 0.045, 6.0), 16777215.0), yeni("MeshBasicMaterial", nes("color", 15269770.0, "transparent", true, "opacity", 0.0)), 50.0, false)
ata(flies, "visible", false)
return Yok
}
val makeWeather_f = Fn { a_ -> makeWeather() }

fun stepSeason(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var dt: Any? = a0_
var jump: Any? = a1_
var cur: Any? = seasonIdx()
var k: Any? = (if (dogru(jump)) 1.0 else enk(1.0, (say(dt) * 0.5)))
run {
var i: Any? = 0.0
d575@ while ((say(i) < 4.0)) {
ata(seaK, i, art(ob(seaK, i), (((if (es(i, cur)) 1.0 else 0.0) - say(ob(seaK, i))) * say(k))))
i = say(i) + 1.0
}
}
val p576: Any? = seaK
var sp: Any? = sira(p576, 0)
var su: Any? = sira(p576, 1)
var au: Any? = sira(p576, 2)
var wi: Any? = sira(p576, 3)
ata(ob(SEA, "snow"), "value", wi)
ata(ob(ob(SEA, "grass"), "m"), "value", ((say(su) * 0.3) + (say(au) * 0.72)))
cm(ob(ob(ob(SEA, "grass"), "c"), "value"), "set", lerp(1.9, 2.15, au), lerp(1.6, 1.3, au), 0.3)
ata(ob(ob(SEA, "leafy"), "m"), "value", ((say(au) * 0.95) + (say(wi) * 0.35)))
cm(ob(ob(ob(SEA, "leafy"), "c"), "value"), "set", lerp(3.1, 0.9, wi), lerp(1.05, 1.0, wi), lerp(0.12, 0.8, wi))
ata(ob(ob(SEA, "bloom"), "m"), "value", (((say(su) * 0.85) + (say(au) * 0.85)) + (say(wi) * 0.4)))
cm(ob(ob(ob(SEA, "bloom"), "c"), "value"), "set", art((((say(su) * 0.32) + (say(au) * 1.35)) + (say(wi) * 1.1)), sp), art((((say(su) * 0.72) + (say(au) * 0.5)) + (say(wi) * 1.1)), sp), art((((say(su) * 0.14) + (say(au) * 0.1)) + (say(wi) * 1.2)), sp))
ata(flowers, "visible", (say(wi) < 0.5))
var fc: Any? = yuvarla((500.0 * say(clamp(((1.0 - (say(au) * 0.75)) - say(wi)), 0.0, 1.0))))
ata(flowers, "count", fc)
ata(snowMesh, "visible", (say(wi) > 0.05))
if (dogru(ob(snowMesh, "visible"))) {
ata(ob(ob(ob(snowMesh, "material"), "uniforms"), "uA"), "value", (say(wi) * (0.35 + (say(wet) * 0.55))))
ata(ob(ob(ob(snowMesh, "material"), "uniforms"), "uP"), "value", ((say(cm(renderer, "getPixelRatio")) * say(H)) / 900.0))
cm(ob(snowMesh, "position"), "set", ob(cam, "x"), 0.0, ob(cam, "z"))
}
var dr: Any? = enb(say(sp), say(au))
ata(drift, "visible", ((say(dr) > 0.4) && (say(wet) < 0.5)))
if (dogru(ob(drift, "visible"))) {
cm(ob(ob(drift, "material"), "color"), "set", (if (kiyas(">", sp, au)) 16759250.0 else 14248222.0))
var T0: Any? = ob(uT, "value")
run {
var i: Any? = 0.0
d577@ while ((say(i) < 46.0)) {
var a: Any? = (say(i) * 2.4)
var r: Any? = (3.0 + ((say(i) * 11.0) % 24.0))
var f: Any? = (((say(T0) * 0.09) + (say(i) * 0.137)) % 1.0)
setM(drift, i, art(art(art(ob(cam, "x"), (kotlin.math.cos(say(a)) * say(r))), (kotlin.math.sin(say(art((say(T0) * 0.7), i))) * 1.6)), (say(f) * 4.0)), (((1.0 - say(f)) * 8.0) + 0.05), art(art(ob(cam, "z"), (kotlin.math.sin(say(a)) * say(r))), (kotlin.math.cos(say(art((say(T0) * 0.5), i))) * 1.2)), art(T0, i), (if (kiyas(">", sp, au)) 0.6 else 1.0), Yok, art((say(T0) * 1.3), i), kotlin.math.sin(say(art(T0, i))))
i = say(i) + 1.0
}
}
ata(ob(drift, "instanceMatrix"), "needsUpdate", true)
}
return Yok
}
val stepSeason_f = Fn { a_ -> stepSeason(a_.al(0), a_.al(1)) }

fun stepWeather(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
stepSeason(dt)
var wi: Any? = ob(seaK, 3.0)
var au: Any? = ob(seaK, 2.0)
var t: Any? = ((simdi() % say(DAY_MS)) / say(DAY_MS))
var on: Any? = !es(ob(ob(GAME, "settings"), "night"), false)
var tn: Any? = (if (dogru(on)) (say(smooth(0.6, 0.7, t)) * (1.0 - say(smooth(0.92, 1.0, t)))) else 0.0)
var dusk: Any? = (if (dogru(on)) (enb(0.0, (1.0 - (kotlin.math.abs((say(t) - 0.62)) / 0.07))) + enb(0.0, (1.0 - (kotlin.math.abs((say(t) - 0.97)) / 0.05)))) else 0.0)
night = (if (dogru(fin)) 1.0 else tn)
wet = art(wet, (((if ((dogru(ob(GAME, "weather")) && dogru(ob(ob(GAME, "weather"), "rain")))) 1.0 else 0.0) - say(wet)) * enk(1.0, (say(dt) * 0.8))))
ata(sun, "intensity", (say(lerp(3.3, 1.3, night)) * (1.0 - (say(wet) * 0.4))))
cm(cm(cm(cm(cm(ob(sun, "color"), "copy", cm(cA, "set", 16770749.0)), "lerp", cm(cB, "set", 16751189.0), (enk(1.0, say(dusk)) * 0.75)), "lerp", cm(cB, "set", 16765856.0), (say(au) * 0.4)), "lerp", cm(cB, "set", 16774114.0), (say(wi) * 0.7)), "lerp", cm(cB, "set", 10468607.0), night)
ata(sun, "intensity", say(ob(sun, "intensity")) * ((1.0 + (say(wi) * 0.12))))
ata(hemi, "intensity", lerp(0.55, 1.05, night))
cm(cm(ob(hemi, "color"), "set", 13625087.0), "lerp", cm(cB, "set", 7311320.0), night)
ata(scene, "environmentIntensity", (say(lerp(0.62, 0.3, night)) * (1.0 - (say(wet) * 0.15))))
cm(cm(cm(cm(ob(ob(scene, "fog"), "color"), "set", 12572902.0), "lerp", cm(cB, "set", 15774860.0), (enk(1.0, say(dusk)) * 0.5)), "lerp", cm(cB, "set", 2373470.0), night), "lerp", cm(cB, "set", 9214886.0), (say(wet) * 0.5))
ata(ob(ob(skyMat, "uniforms"), "uN"), "value", night)
ata(ob(ob(skyMat, "uniforms"), "uD"), "value", enk(1.0, say(dusk)))
ata(ob(ob(skyMat, "uniforms"), "uW"), "value", wet)
ata(ob(M, "lamp"), "emissiveIntensity", lerp(0.7, 2.2, night))
ata(ob(M, "pool"), "opacity", (say(night) * 0.62))
ata(rainMesh, "visible", ((say(wet) > 0.03) && (say(wi) < 0.5)))
if (dogru(ob(rainMesh, "visible"))) {
ata(ob(ob(ob(rainMesh, "material"), "uniforms"), "uA"), "value", (say(wet) * 0.6))
cm(ob(rainMesh, "position"), "set", ob(cam, "x"), 0.0, ob(cam, "z"))
}
ata(flies, "visible", (say(night) > 0.05))
if (dogru(ob(flies, "visible"))) {
ata(ob(flies, "material"), "opacity", night)
var T0: Any? = ob(uT, "value")
run {
var i: Any? = 0.0
d578@ while ((say(i) < 50.0)) {
var a: Any? = (say(i) * 2.4)
var r: Any? = (3.0 + ((say(i) * 7.0) % 23.0))
setM(flies, i, art(art(ob(cam, "x"), (kotlin.math.cos(say(a)) * say(r))), (kotlin.math.sin(say(art((say(T0) * 0.5), i))) * 1.4)), (0.8 + (kotlin.math.sin(((say(T0) * 0.9) + (say(i) * 1.7))) * 0.55)), art(art(ob(cam, "z"), (kotlin.math.sin(say(a)) * say(r))), (kotlin.math.cos(((say(T0) * 0.4) + (say(i) * 2.0))) * 1.4)), 0.0, (0.4 + (enb(0.0, kotlin.math.sin(((say(T0) * 2.0) + (say(i) * 3.0)))) * 0.9)))
i = say(i) + 1.0
}
}
ata(ob(flies, "instanceMatrix"), "needsUpdate", true)
}
return Yok
}
val stepWeather_f = Fn { a_ -> stepWeather(a_.al(0)) }

fun folkExtra(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var o: Any? = a1_
var H: Any? = veya(ob(o, "hair")) { 4861727.0 }
if (dogru(ob(o, "bun"))) {
if (dogru(ob(o, "under"))) {
cm(k, "add", cm(G, "sph", 0.095, 18.0), ob(M, "matte"), H, 0.0, 1.33, (-0.215))
} else {
cm(k, "add", cm(G, "sph", 0.1, 18.0), ob(M, "matte"), H, 0.0, 1.62, (-0.12))
}
}
if (dogru(ob(o, "long"))) {
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.11, 0.012), diz(0.175, 0.1), diz(0.203, 0.24), diz(0.2, 0.35), diz(0.13, 0.46)), 56.0), ob(M, "matte"), H, 0.0, 1.06, (-0.072), 0.0, 0.0, 0.0, 1.0, 1.0, 0.78)
}
if (dogru(ob(o, "tails"))) {
d579@ for (e579 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e579
cm(k, "add", cm(G, "sph", 0.045, 12.0), ob(M, "paint"), 15022416.0, (say(s) * 0.2), 1.42, (-0.05))
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.04, 0.05), diz(0.07, 0.16), diz(0.03, 0.26)), 16.0), ob(M, "matte"), H, (say(s) * 0.245), 1.15, (-0.06), 0.0, 0.0, (say(s) * 0.22))
}
}
if (dogru(ob(o, "beard"))) {
cm(k, "add", cm(G, "sph", 0.13, 20.0), ob(M, "matte"), ob(o, "beard"), 0.0, 1.315, 0.085, 0.0, 0.0, 0.0, 1.1, 0.75, 0.9)
d580@ for (e580 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e580
cm(k, "add", cm(G, "cap", 0.018, 0.06, 8.0), ob(M, "matte"), ob(o, "beard"), (say(s) * 0.04), 1.372, 0.2, 0.0, 0.0, ((say(s) * 1.2) + ((Math.PI / 2.0) * 0.0)))
}
}
if (dogru(ob(o, "glass"))) {
d581@ for (e581 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e581
cm(k, "add", cm(G, "tor", 0.046, 0.008, 22.0), ob(M, "metal"), 4864560.0, (say(s) * 0.07), 1.43, 0.197)
}
cm(k, "add", cm(G, "cyl", 0.006, 0.006, 0.05, 6.0), ob(M, "metal"), 4864560.0, 0.0, 1.435, 0.2, 0.0, 0.0, (Math.PI / 2.0))
}
if (dogru(ob(o, "tie"))) {
var w: Any? = Yok
w = Fn f582@{ a_ -> 
var a: Any? = a_.al(0)
var y0: Any? = a_.al(1)
var y1: Any? = a_.al(2)
var c: Any? = a_.al(3)
var off: Any? = a_.al(4)
return@f582 cm(k, "add", bodyShell(y0, y1, a, off), ob(M, "cloth"), c)
Yok }
cal(w, Fn f583@{ a_ -> 
var t: Any? = a_.al(0)
return@f583 diz(((-0.03) - (say(t) * 0.5)), (0.03 + (say(t) * 0.5)))
Yok }, 0.84, 1.15, 16250868.0, 0.008)
cal(w, Fn f584@{ a_ -> 
var t: Any? = a_.al(0)
return@f584 diz(((-0.1) + (say(t) * 0.05)), (0.1 - (say(t) * 0.05)))
Yok }, 0.86, 1.1, 11739180.0, 0.016)
cm(k, "add", cm(G, "sph", 0.026, 12.0), ob(M, "cloth"), 11739180.0, Yay(onBody(0.0, 1.112, 0.006)), 0.0, 0.0, 0.0, 1.0, 0.9, 0.6)
d585@ for (e585 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e585
cm(k, "add", cm(G, "tube", cm(diz(0.0, 0.3, 0.6, 1.0), "map", Fn f586@{ a_ -> 
var t: Any? = a_.al(0)
return@f586 onBody((say(s) * (0.05 + (say(t) * 0.52))), (0.83 + (say(t) * 0.31)), 0.012)
Yok }), 0.012, 14.0, 7.0), ob(M, "cloth"), cm(C(ob(o, "shirt")), "multiplyScalar", 0.75))
}
}
if (dogru(ob(o, "toque"))) {
cm(k, "add", cm(G, "lathe0", diz(diz(0.196, 0.0), diz(0.2, 0.12), diz(0.19, 0.12), diz(0.185, 0.0)), 30.0), ob(M, "cloth"), 16777215.0, 0.0, 1.53, (-0.02))
cm(k, "add", cm(G, "sph", 0.225, 26.0), ob(M, "cloth"), 16777215.0, 0.0, 1.71, (-0.02), 0.0, 0.0, 0.0, 1.0, 0.55, 1.0)
run {
var i: Any? = 0.0
d587@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "sph", 0.085, 14.0), ob(M, "cloth"), 16777215.0, (kotlin.math.cos((say(i) * 0.698)) * 0.155), 1.72, ((-0.02) + (kotlin.math.sin((say(i) * 0.698)) * 0.155)))
i = say(i) + 1.0
}
}
}
return Yok
}
val folkExtra_f = Fn { a_ -> folkExtra(a_.al(0), a_.al(1)) }

fun folkModel(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var k: Any? = yeni("Kit")
var o: Any? = ob(FOLK, id)
person(k, o)
var g: Any? = cm(k, "build")
if (es(id, "defne")) {
cm(ob(g, "scale"), "setScalar", 0.8)
}
return g
}
val folkModel_f = Fn { a_ -> folkModel(a_.al(0)) }

fun VZ(a0_: Any? = Yok): Any? {
var x: Any? = a0_
return (say(roadZ(x)) - 1.95)
}
val VZ_f = Fn { a_ -> VZ(a_.al(0)) }

fun getFolk(a0_: Any? = Yok): Any? {
var id: Any? = a0_
if (!dogru(ob(folk, id))) {
ata(folk, id, nes("id", id, "g", folkModel(id), "ph", 0.0, "ry", 0.0, "joy", 0.0))
ata(ob(ob(folk, id), "g"), "visible", false)
cm(scene, "add", ob(ob(folk, id), "g"))
}
return ob(folk, id)
}
val getFolk_f = Fn { a_ -> getFolk(a_.al(0)) }

fun stepVisit(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var v: Any? = ob(GAME, "visit")
var who: Any? = ve(v) { ob(v, "who") }
if (dogru(fin)) {
return Yok
}
if (((dogru(who) && (!dogru(vis) || (!es(ob(vis, "id"), who)))) && !dogru(ob(life, who)))) {
if (dogru(vis)) {
ata(ob(vis, "g"), "visible", false)
}
vis = getFolk(who)
ata(vis, "x", 34.0)
ata(vis, "z", VZ(34.0))
ata(vis, "ph", 0.0)
ata(vis, "st", "in")
}
if (!dogru(vis)) {
return Yok
}
ata(ob(vis, "g"), "visible", true)
var y: Any? = 0.0
if ((es(who, ob(vis, "id")) && (!es(ob(vis, "st"), "out")))) {
if (dogru(walkTo(vis, VX, art(VZ(VX), 0.0), 3.6, dt))) {
ata(vis, "st", "here")
var q: Any? = (say(ob(cam, "yaw")) - say(ob(vis, "ry")))
q = kotlin.math.atan2(kotlin.math.sin(say(q)), kotlin.math.cos(say(q)))
ata(vis, "ry", art(ob(vis, "ry"), (say(q) * enk(1.0, (say(dt) * 4.0)))))
} else {
ata(vis, "z", VZ(ob(vis, "x")))
y = (kotlin.math.abs(kotlin.math.sin((say(ob(vis, "ph")) * 2.6))) * 0.1)
}
} else {
ata(vis, "st", "out")
if ((say(ob(vis, "joy")) > 0.0)) {
ata(vis, "joy", say(ob(vis, "joy")) - (say(dt)))
y = (kotlin.math.abs(kotlin.math.sin((say(ob(vis, "joy")) * 9.0))) * 0.35)
} else {
if (!dogru(dlgOpen())) {
if (dogru(walkTo(vis, 40.0, VZ(40.0), 3.6, dt))) {
ata(ob(vis, "g"), "visible", false)
vis = null
return Yok
}
ata(vis, "z", VZ(ob(vis, "x")))
y = (kotlin.math.abs(kotlin.math.sin((say(ob(vis, "ph")) * 2.6))) * 0.1)
}
}
}
cm(ob(ob(vis, "g"), "position"), "set", ob(vis, "x"), art(art(hillH(ob(vis, "x"), ob(vis, "z")), 0.03), y), ob(vis, "z"))
cm(ob(ob(vis, "g"), "rotation"), "set", 0.0, ob(vis, "ry"), (if (dogru(y)) (kotlin.math.sin((say(ob(vis, "ph")) * 2.6)) * 0.06) else 0.0))
return Yok
}
val stepVisit_f = Fn { a_ -> stepVisit(a_.al(0)) }

fun sideCell(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var p: Any? = posOf(id)
if (!dogru(p)) {
return null
}
val p608: Any? = rot(id, bit("|", say(ob(p, "r")), 0.0))
var w: Any? = sira(p608, 0)
var d: Any? = sira(p608, 1)
var L: Any? = diz()
run {
var x: Any? = (say(ob(p, "cx")) - 1.0)
d609@ while (kiyas("<=", x, art(ob(p, "cx"), w))) {
run gd609@{
run {
var z: Any? = (say(ob(p, "cz")) - 1.0)
d610@ while (kiyas("<=", z, art(ob(p, "cz"), d))) {
run gd610@{
if ((((kiyas(">=", x, ob(p, "cx")) && kiyas("<", x, art(ob(p, "cx"), w))) && kiyas(">=", z, ob(p, "cz"))) && kiyas("<", z, art(ob(p, "cz"), d)))) {
return@gd610
}
if (((dogru(inArea(x, z)) && es(cm(occ, "get", key(x, z)), Yok)) && !dogru(cm(blocked, "has", key(x, z))))) {
cm(L, "push", diz(x, z))
}
}
z = say(z) + 1.0
}
}
}
x = say(x) + 1.0
}
}
if (!dogru(say(ob(L, "length")))) {
return null
}
var f: Any? = Yok
f = cm(L, "filter", Fn f611@{ a_ -> 
var q: Any? = a_.al(0)
return@f611 kiyas(">=", ob(q, 1.0), art(ob(p, "cz"), d))
Yok })
var M2: Any? = (if ((dogru(say(ob(f, "length"))) && (rastgele() < 0.92))) f else L)
var q: Any? = ob(M2, bit("|", (rastgele() * say(ob(M2, "length"))), 0.0))
var c: Any? = center(ob(q, 0.0), ob(q, 1.0), 1.0, 1.0)
var o: Any? = center(ob(p, "cx"), ob(p, "cz"), w, d)
return nes("x", art(ob(c, 0.0), rr((-0.4), 0.4)), "z", art(ob(c, 1.0), rr((-0.3), 0.3)), "ox", ob(o, 0.0), "oz", ob(o, 1.0))
}
val sideCell_f = Fn { a_ -> sideCell(a_.al(0)) }

fun lifeOK(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return ve(ve(ve(ve(isMet(id)) { !dogru(fin) }) { !dogru(inTutorial()) }) { !(dogru(vis) && es(ob(vis, "id"), id)) }) { ready }
}
val lifeOK_f = Fn { a_ -> lifeOK(a_.al(0)) }

fun roadIn(): Any? {
return cm(diz(34.0, 26.0, 18.0, 11.0, VX), "map", Fn f612@{ a_ -> 
var x: Any? = a_.al(0)
return@f612 diz(x, VZ(x))
Yok })
}
val roadIn_f = Fn { a_ -> roadIn() }

fun lifePick(a0_: Any? = Yok): Any? {
var a: Any? = a0_
run {
var i: Any? = 0.0
d613@ while ((say(i) < 4.0)) {
run gd613@{
val p614: Any? = cm(LIFE_OF, ob(a, "id"))
var act: Any? = sira(p614, 0)
var o: Any? = sira(p614, 1)
var s: Any? = sideCell(o)
if (!dogru(s)) {
return@gd613
}
ata(a, "act", act)
ata(a, "o", o)
ata(a, "to", s)
return s
}
i = say(i) + 1.0
}
}
return null
}
val lifePick_f = Fn { a_ -> lifePick(a_.al(0)) }

fun stepLife(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var v: Any? = ob(GAME, "visit")
var lim: Any? = (if (es(qn, "low")) 2.0 else 5.0)
var n: Any? = 0.0
d615@ for (e615 in yinele(genel("Object.keys", FRIENDS_DB))) {
var id: Any? = e615
var a: Any? = ob(life, id)
if ((!dogru(lifeOK(id)) || kiyas(">=", n, lim))) {
if (dogru(a)) {
if (!(dogru(vis) && es(ob(vis, "id"), id))) {
ata(ob(ob(a, "f"), "g"), "visible", false)
}
if (dogru(ob(a, "prop"))) {
ata(ob(a, "prop"), "visible", false)
}
sil(life, id)
}
continue@d615
}
n = say(n) + 1.0
var f: Any? = getFolk(id)
var call: Any? = ve(v) { es(ob(v, "who"), id) }
var sleep: Any? = (say(night) > 0.55)
if (!dogru(a)) {
if ((dogru(call) || dogru(sleep))) {
continue@d615
}
a = ata(life, id, nes("id", id, "f", f, "x", 0.0, "z", 0.0, "ry", 0.0, "ph", (rastgele() * 6.0), "st", "do", "t", rr(8.0, 45.0), "path", diz(), "say", rr(8.0, 30.0)))
ata(ob(f, "g"), "visible", true)
var s: Any? = lifePick(a)
if (!dogru(s)) {
sil(life, id)
ata(ob(f, "g"), "visible", false)
continue@d615
}
if ((dogru(ob(stepLife_f, "seen")) && dogru(ob(ob(stepLife_f, "seen"), id)))) {
ata(a, "x", 34.0)
ata(a, "z", VZ(34.0))
ata(a, "path", diz(Yay(roadIn()), Yay(findPath(VX, VZ(VX), ob(s, "x"), ob(s, "z")))))
ata(a, "st", "walk")
} else {
ata(a, "x", ob(s, "x"))
ata(a, "z", ob(s, "z"))
}
ata(ata(stepLife_f, "seen", veya(ob(stepLife_f, "seen")) { nes() }), id, 1.0)
if ((!dogru(ob(ob(a, "f"), "prop")) && dogru(ob(PROP, id)))) {
var k: Any? = yeni("Kit")
cm(PROP, id, k)
ata(ob(a, "f"), "prop", cm(k, "build"))
cm(ob(ob(a, "f"), "g"), "add", ob(ob(a, "f"), "prop"))
}
}
var pr: Any? = ob(f, "prop")
var y: Any? = 0.0
var lean: Any? = 0.0
var tw: Any? = 0.0
ata(a, "t", say(ob(a, "t")) - (say(dt)))
if (((dogru(call) || dogru(sleep)) && (!es(ob(a, "st"), "go")))) {
ata(a, "st", "go")
ata(a, "path", diz(Yay(findPath(ob(a, "x"), ob(a, "z"), VX, VZ(VX))), Yay((if (dogru(call)) diz() else cm(roadIn(), "reverse")))))
}
if (((es(ob(a, "st"), "go") && !dogru(call)) && !dogru(sleep))) {
ata(a, "st", "do")
ata(a, "t", 0.0)
}
if ((es(ob(a, "st"), "walk") || es(ob(a, "st"), "go"))) {
if (dogru(say(ob(ob(a, "path"), "length")))) {
val p616: Any? = ob(ob(a, "path"), 0.0)
var x: Any? = sira(p616, 0)
var z: Any? = sira(p616, 1)
if (dogru(walkTo(a, x, z, (if ((es(ob(a, "st"), "go") && dogru(call))) 4.0 else (if (es(id, "defne")) 2.7 else 2.0)), dt))) {
cm(ob(a, "path"), "shift")
}
y = (kotlin.math.abs(kotlin.math.sin((say(ob(a, "ph")) * 2.6))) * 0.085)
tw = (kotlin.math.sin((say(ob(a, "ph")) * 2.6)) * 0.05)
} else {
if (es(ob(a, "st"), "go")) {
if (dogru(call)) {
vis = f
ata(f, "x", ob(a, "x"))
ata(f, "z", ob(a, "z"))
ata(f, "ry", ob(a, "ry"))
ata(f, "ph", ob(a, "ph"))
ata(f, "st", "in")
if (dogru(pr)) {
ata(pr, "visible", false)
}
sil(life, id)
continue@d615
}
ata(ob(f, "g"), "visible", false)
if (dogru(pr)) {
ata(pr, "visible", false)
}
sil(life, id)
continue@d615
} else {
ata(a, "st", "do")
ata(a, "t", rr(35.0, 85.0))
}
}
} else {
var q: Any? = (kotlin.math.atan2((say(ob(ob(a, "to"), "ox")) - say(ob(a, "x"))), (say(ob(ob(a, "to"), "oz")) - say(ob(a, "z")))) - say(ob(a, "ry")))
q = kotlin.math.atan2(kotlin.math.sin(say(q)), kotlin.math.cos(say(q)))
ata(a, "ry", art(ob(a, "ry"), (say(q) * enk(1.0, (say(dt) * 4.0)))))
var T0: Any? = art(ob(uT, "value"), ob(a, "ph"))
if (es(ob(a, "act"), "tamir")) {
lean = (enb(0.0, kotlin.math.sin((say(T0) * 6.0))) * 0.16)
if (((kotlin.math.sin((say(T0) * 6.0)) > 0.97) && !dogru(ob(a, "hit")))) {
ata(a, "hit", 1.0)
burst(art(ob(a, "x"), (kotlin.math.sin(say(ob(a, "ry"))) * 0.7)), art(ob(a, "z"), (kotlin.math.cos(say(ob(a, "ry"))) * 0.7)), diz(16769184.0, 14200960.0), 3.0, 0.05)
}
if ((kotlin.math.sin((say(T0) * 6.0)) < 0.0)) {
ata(a, "hit", 0.0)
}
} else {
if (es(ob(a, "act"), "oyun")) {
var j: Any? = (say(T0) % 5.0)
y = (if ((say(j) < 2.4)) (kotlin.math.abs(kotlin.math.sin((say(j) * 5.2))) * 0.28) else 0.0)
tw = (if ((say(j) < 2.4)) (kotlin.math.sin((say(j) * 5.2)) * 0.09) else 0.0)
} else {
if (es(ob(a, "act"), "olta")) {
lean = ((-0.04) + (kotlin.math.sin((say(T0) * 0.7)) * 0.03))
} else {
if (es(ob(a, "act"), "tat")) {
lean = (enb(0.0, kotlin.math.sin((say(T0) * 0.9))) * 0.12)
tw = (kotlin.math.sin((say(T0) * 1.3)) * 0.025)
} else {
lean = (0.05 + (kotlin.math.sin((say(T0) * 0.5)) * 0.02))
}
}
}
}
if (((say(ob(a, "t")) <= 0.0) || !dogru(posOf(ob(a, "o"))))) {
var s: Any? = lifePick(a)
if (dogru(s)) {
ata(a, "path", findPath(ob(a, "x"), ob(a, "z"), ob(s, "x"), ob(s, "z")))
ata(a, "st", "walk")
}
ata(a, "t", 20.0)
}
}
if (dogru(pr)) {
ata(pr, "visible", (((es(ob(a, "st"), "do") && !(es(id, "nuri") && (!es(ob(a, "act"), "olta")))) && !(es(id, "riza") && (!es(ob(a, "act"), "tamir")))) || es(id, "cemile")))
}
ata(a, "lean", (if (es(ob(a, "lean"), Yok)) lean else lerp(ob(a, "lean"), lean, enk(1.0, (say(dt) * 10.0)))))
ata(ob(f, "g"), "visible", true)
cm(ob(ob(f, "g"), "position"), "set", ob(a, "x"), art(art(hillH(ob(a, "x"), ob(a, "z")), 0.05), y), ob(a, "z"))
cm(ob(ob(f, "g"), "rotation"), "set", ob(a, "lean"), ob(a, "ry"), tw, "YXZ")
if ((say(ob(a, "until")) > simdi())) {
continue@d615
}
ata(a, "say", say(ob(a, "say")) - (say(dt)))
if ((say(ob(a, "say")) <= 0.0)) {
ata(a, "say", rr(28.0, 60.0))
if ((((((say(ob(cam, "dist")) < 62.0) && !dogru(place)) && !dogru(ob(G_document, "hidden"))) && !dogru(sheetOpenC())) && !dogru(cm(genel("Object.values", life), "some", Fn f617@{ a_ -> 
var q: Any? = a_.al(0)
return@f617 (say(ob(q, "until")) > simdi())
Yok })))) {
lifeSay(id, lifeLine(id, ob(a, "act")))
}
}
}
return Yok
}
val stepLife_f = Fn { a_ -> stepLife(a_.al(0)) }

fun lifeSay(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var t: Any? = a1_
var a: Any? = ob(life, id)
if (!dogru(a)) {
return Yok
}
ata(a, "txt", t)
ata(a, "until", ((simdi() + 2600.0) + (say(ob(t, "length")) * 45.0)))
return Yok
}
val lifeSay_f = Fn { a_ -> lifeSay(a_.al(0), a_.al(1)) }

fun lifeLabels(a0_: Any? = Yok): Any? {
var s: Any? = a0_
var now: Any? = simdi()
d618@ for (e618 in yinele(genel("Object.keys", FRIENDS_DB))) {
var id: Any? = e618
var a: Any? = ob(life, id)
var f: Any? = ob(folk, id)
if (!dogru(f)) {
continue@d618
}
var e: Any? = ob(f, "say")
var on: Any? = ve(ve(ve(ve(a) { kiyas(">", ob(a, "until"), now) }) { !dogru(place) }) { !dogru(fin) }) { (say(ob(cam, "dist")) < 64.0) }
if (!dogru(on)) {
if (dogru(e)) {
ata(ob(e, "style"), "display", "none")
}
continue@d618
}
if (!dogru(e)) {
e = ata(f, "say", cm(G_document, "createElement", "div"))
ata(e, "className", "w-talk")
cm(S_("labels"), "appendChild", e)
}
if ((!es(ob(e, "textContent"), ob(a, "txt")))) {
ata(e, "textContent", ob(a, "txt"))
}
put(e, ob(a, "x"), (if (es(id, "defne")) 1.65 else 1.95), ob(a, "z"), enb(0.92, say(s)))
}
return Yok
}
val lifeLabels_f = Fn { a_ -> lifeLabels(a_.al(0)) }

fun lifeHit(): Any? {
d619@ for (e619 in anahtarlar(life)) {
var id: Any? = e619
var a: Any? = ob(life, id)
if ((dogru(ob(ob(ob(a, "f"), "g"), "visible")) && (say(cm(ob(ray, "ray"), "distanceSqToPoint", cm(_v, "set", ob(a, "x"), 0.9, ob(a, "z")))) < 0.3))) {
return id
}
}
return ""
}
val lifeHit_f = Fn { a_ -> lifeHit() }

fun tintOf(a0_: Any? = Yok): Any? {
var c: Any? = a0_
return (if (((dogru(TINT) && es(turu(c), "number")) && dogru(cm(TINT, "has", c)))) cm(TINT, "get", c) else c)
}
val tintOf_f = Fn { a_ -> tintOf(a_.al(0)) }

fun painted(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var part: Any? = a0_
var i: Any? = a1_
var fn: Any? = a2_
var force: Any? = a3_
var t: Any? = ob(PAINTS, veya(force) { ve(ob(GAME, "paint")) { ob(ob(ob(GAME, "paint"), "on"), part) } })
if ((!dogru(t) || !dogru(ob(t, "r")))) {
return cal(fn)
}
TINT = Harita()
d620@ for (e620 in yinele(ROOFS)) {
var c: Any? = e620
cm(TINT, "set", c, ob(ob(t, "r"), (say(i) % say(ob(ob(t, "r"), "length")))))
}
cm(AWN, "forEach", Fn f621@{ a_ -> 
var c: Any? = a_.al(0)
var j: Any? = a_.al(1)
return@f621 cm(TINT, "set", c, ob(ob(t, "a"), (say(art(i, (if (es(part, "pazar")) j else 0.0))) % say(ob(ob(t, "a"), "length")))))
Yok })
cm(TINT, "set", 4886362.0, ob(t, "d"))
cm(TINT, "set", 9056060.0, ob(t, "d"))
if (es(part, "ev")) {
cm(TINT, "set", 16774368.0, ob(t, "w"))
}
if (es(part, "cit")) {
cm(TINT, "set", 16050904.0, ob(t, "f"))
}
try {
return cal(fn)
} finally {
TINT = null
}
return Yok
}
val painted_f = Fn { a_ -> painted(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun repaint(a0_: Any? = Yok): Any? {
var part: Any? = a0_
var L: Any? = Yok
L = (if (es(part, "ev")) diz("house") else (if (es(part, "pazar")) diz("market") else (if (es(part, "tesis")) cm(cm(BUILDINGS_DB, "map", Fn f622@{ a_ -> 
var b: Any? = a_.al(0)
return@f622 ob(b, "id")
Yok }), "filter", Fn f623@{ a_ -> 
var i: Any? = a_.al(0)
return@f623 ob(objs, i)
Yok }) else cm(cm(ob(GAME, "items"), "filter", Fn f624@{ a_ -> 
var i: Any? = a_.al(0)
return@f624 es(ob(i, "t"), "cit")
Yok }), "map", Fn f625@{ a_ -> 
var i: Any? = a_.al(0)
return@f625 ("it:" + yaz(ob(i, "id")))
Yok }))))
if (es(part, "cit")) {
sil(protos, "cit")
}
var one: Any? = Yok
one = Fn f626@{ a_ -> 
var id: Any? = cm(L, "shift")
if (!dogru(id)) {
return@f626 Yok
}
var o: Any? = ob(objs, id)
if (dogru(o)) {
cm(scene, "remove", ob(o, "g"))
if (!dogru(isItem(id))) {
cm(ob(o, "g"), "traverse", Fn f627@{ a_ -> 
var m: Any? = a_.al(0)
return@f627 ve(ob(m, "geometry")) { cm(ob(m, "geometry"), "dispose") }
Yok })
}
sil(objs, id)
placeObj(id)
if ((!es(part, "cit"))) {
burst(ob(ob(objs, id), "x"), art(ob(ob(objs, id), "z"), 2.0), diz(16777215.0, 16769162.0, 16751285.0), 16.0)
}
}
sonra(one, (if (es(part, "cit")) 0.0 else 60.0))
Yok }
cal(one)
return Yok
}
val repaint_f = Fn { a_ -> repaint(a_.al(0)) }

fun crowModel(): Any? {
if (!dogru(crowP)) {
var B: Any? = 2763830.0
var k: Any? = yeni("Kit")
cm(k, "add", cm(G, "sph", 0.17, 18.0), ob(M, "paint"), B, 0.0, 0.0, 0.0, 0.25, 0.0, 0.0, 0.85, 0.85, 1.5)
cm(k, "add", cm(G, "sph", 0.115, 18.0), ob(M, "paint"), B, 0.0, 0.15, 0.23)
cm(k, "add", yeni("ConeGeometry", 0.036, 0.17, 12.0), ob(M, "paint"), 5593183.0, 0.0, 0.135, 0.39, (Math.PI / 2.0))
d628@ for (e628 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e628
cm(k, "add", cm(G, "sph", 0.021, 8.0), ob(M, "paint"), 16777215.0, (say(s) * 0.075), 0.18, 0.3)
cm(k, "add", cm(G, "sph", 0.012, 6.0), ob(M, "paint"), 0.0, (say(s) * 0.083), 0.18, 0.315)
cm(k, "add", cm(G, "cyl", 0.01, 0.01, 0.16, 6.0), ob(M, "matte"), 5593183.0, (say(s) * 0.06), (-0.2), 0.02)
}
run {
var i: Any? = (-1.0)
d629@ while ((say(i) <= 1.0)) {
cm(k, "add", leafBlade(0.34, 0.06, 0.05, 3.0, 2.0, 0.02), ob(M, "cloth"), B, 0.0, (-0.03), (-0.18), 0.0, (Math.PI + (say(i) * 0.25)))
i = say(i) + 1.0
}
}
var w: Any? = yeni("Kit")
run {
var i: Any? = 0.0
d630@ while ((say(i) < 5.0)) {
cm(w, "add", leafBlade((0.5 - (say(i) * 0.055)), 0.075, 0.08, 4.0, 2.0, 0.05), ob(M, "cloth"), (if (dogru((say(i) % 2.0))) 3422019.0 else B), 0.0, 0.0, (0.1 - (say(i) * 0.075)), 0.0, ((Math.PI / 2.0) + (say(i) * 0.16)))
i = say(i) + 1.0
}
}
crowP = diz(cm(k, "build"), cm(w, "build"))
}
var g: Any? = yeni("Group")
var a: Any? = cm(ob(crowP, 0.0), "clone")
var l: Any? = cm(ob(crowP, 1.0), "clone")
var r: Any? = cm(ob(crowP, 1.0), "clone")
cm(ob(l, "position"), "set", 0.1, 0.06, 0.0)
cm(ob(r, "position"), "set", (-0.1), 0.06, 0.0)
ata(ob(r, "scale"), "x", (-1.0))
cm(g, "add", a, l, r)
cm(ob(g, "scale"), "setScalar", 1.35)
cm(scene, "add", g)
return nes("g", g, "l", l, "r", r)
}
val crowModel_f = Fn { a_ -> crowModel() }

fun korkOK(a0_: Any? = Yok): Any? {
var i: Any? = a0_
return !dogru(nearItem("korkuluk", i))
}
val korkOK_f = Fn { a_ -> korkOK(a_.al(0)) }

fun crowTile(): Any? {
var c: Any? = diz()
cm(ob(GAME, "farm"), "forEach", Fn f631@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (((es(ob(t, "state"), 4.0) && dogru(korkOK(i))) && !dogru(cm(crowsA, "some", Fn f632@{ a_ -> 
var q: Any? = a_.al(0)
return@f632 es(ob(q, "tile"), i)
Yok })))) {
cm(c, "push", i)
}
Yok })
return (if (dogru(say(ob(c, "length")))) ob(c, kotlin.math.floor((rastgele() * say(ob(c, "length"))))) else (-1.0))
}
val crowTile_f = Fn { a_ -> crowTile() }

fun sendCrows(a0_: Any? = Yok): Any? {
var n: Any? = a0_
var k: Any? = 0.0
run {
var i: Any? = 0.0
d633@ while (kiyas("<", i, n)) {
val i_d633: Any? = i
var t: Any? = crowTile()
if (((say(t) < 0.0) || (es(i_d633, 0.0) && (say(ob(cm(ob(GAME, "farm"), "filter", Fn f634@{ a_ -> 
var q: Any? = a_.al(0)
return@f634 es(ob(q, "state"), 4.0)
Yok }), "length")) < 3.0)))) {
break@d633
}
var a: Any? = (rastgele() * 6.28)
cm(crowsA, "push", nes(Yay(crowModel()), null, "tile", t, "st", "in", "x", art(ob(cam, "x"), (kotlin.math.cos(say(a)) * 34.0)), "z", art(ob(cam, "z"), (kotlin.math.sin(say(a)) * 34.0)), "y", art(13.0, i_d633), "t", 0.0, "eaten", 0.0, "ry", 0.0))
k = say(k) + 1.0
i = say(i) + 1.0
}
}
return k
}
val sendCrows_f = Fn { a_ -> sendCrows(a_.al(0)) }

fun shoo(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var by: Any? = a1_
if (es(ob(c, "st"), "out")) {
return Yok
}
ata(c, "st", "out")
ata(c, "tile", (-1.0))
var a: Any? = (rastgele() * 6.28)
ata(c, "vx", (kotlin.math.cos(say(a)) * 8.0))
ata(c, "vz", (kotlin.math.sin(say(a)) * 8.0))
burst(ob(c, "x"), ob(c, "z"), diz(2763830.0, 5264222.0), 6.0, 0.15)
if (dogru(by)) {
crowGone(by, cellRect(ob(c, "x"), ob(c, "z")))
}
return Yok
}
val shoo_f = Fn { a_ -> shoo(a_.al(0), a_.al(1)) }

fun cellRect(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
return nes("getBoundingClientRect", Fn f635@{ a_ -> 
var a: Any? = project(x, 1.2, z)
return@f635 nes("left", (say(ob(a, "x")) - 26.0), "top", ob(a, "y"))
Yok })
}
val cellRect_f = Fn { a_ -> cellRect(a_.al(0), a_.al(1)) }

fun stepCrows(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
run {
var i: Any? = (say(ob(crowsA, "length")) - 1.0)
d636@ while ((say(i) >= 0.0)) {
run gd636@{
var c: Any? = ob(crowsA, i)
var flap: Any? = 13.0
var bob: Any? = 0.0
if ((!es(ob(c, "st"), "out"))) {
var t: Any? = ob(ob(GAME, "farm"), ob(c, "tile"))
if (((!dogru(t) || (!es(ob(t, "state"), 4.0))) || !dogru(korkOK(ob(c, "tile"))))) {
ata(c, "tile", (-1.0))
var n: Any? = (if ((say(ob(c, "eaten")) < 2.0)) crowTile() else (-1.0))
if ((say(n) < 0.0)) {
shoo(c)
} else {
ata(c, "tile", n)
ata(c, "st", "in")
}
}
}
if (es(ob(c, "st"), "in")) {
var t: Any? = ob(ob(GAME, "farm"), ob(c, "tile"))
val p637: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p637, 0)
var z: Any? = sira(p637, 1)
var dx: Any? = (say(x) - say(ob(c, "x")))
var dz: Any? = (say(z) - say(ob(c, "z")))
var d: Any? = kotlin.math.hypot(say(dx), say(dz))
var v: Any? = enk(11.0, (2.0 + (say(d) * 1.4)))
var s: Any? = enk(say(d), (say(v) * say(dt)))
if ((say(d) > 0.02)) {
ata(c, "x", art(ob(c, "x"), ((say(dx) / say(d)) * say(s))))
ata(c, "z", art(ob(c, "z"), ((say(dz) / say(d)) * say(s))))
ata(c, "ry", kotlin.math.atan2(say(dx), say(dz)))
}
ata(c, "y", art(ob(c, "y"), (((0.62 + (say(d) * 0.38)) - say(ob(c, "y"))) * enk(1.0, (say(dt) * 3.5)))))
if (((say(d) < 0.06) && (say(ob(c, "y")) < 0.75))) {
ata(c, "st", "eat")
ata(c, "t", 0.0)
}
} else {
if (es(ob(c, "st"), "eat")) {
ata(c, "t", art(ob(c, "t"), dt))
flap = 0.0
bob = (enb(0.0, kotlin.math.sin((say(ob(c, "t")) * 6.0))) * 0.7)
if ((say(ob(c, "t")) > 11.0)) {
arttir(c, "eaten", 1.0, false)
var t: Any? = ob(c, "tile")
ata(c, "tile", (-1.0))
crowAte(t)
}
} else {
ata(c, "x", art(ob(c, "x"), (say(ob(c, "vx")) * say(dt))))
ata(c, "z", art(ob(c, "z"), (say(ob(c, "vz")) * say(dt))))
ata(c, "y", art(ob(c, "y"), (5.5 * say(dt))))
ata(c, "ry", kotlin.math.atan2(say(ob(c, "vx")), say(ob(c, "vz"))))
if ((say(ob(c, "y")) > 24.0)) {
cm(scene, "remove", ob(c, "g"))
cm(crowsA, "splice", i, 1.0)
return@gd636
}
}
}
cm(ob(ob(c, "g"), "position"), "set", ob(c, "x"), ob(c, "y"), ob(c, "z"))
cm(ob(ob(c, "g"), "rotation"), "set", bob, ob(c, "ry"), 0.0, "YXZ")
var w: Any? = (if (dogru(flap)) ((kotlin.math.sin(say(art((say(ob(uT, "value")) * say(flap)), i))) * 0.85) + 0.15) else (-1.15))
ata(ob(ob(c, "l"), "rotation"), "z", w)
ata(ob(ob(c, "r"), "rotation"), "z", (-say(w)))
}
i = say(i) + -1.0
}
}
d638@ for (e638 in yinele(actors)) {
var a: Any? = e638
if ((es(cm(ob(a, "t"), "slice", 0.0, 3.0), "cat") && (dogru(isFed(ob(a, "it"))) || (say(catHeart(ob(a, "it"))) >= 5.0)))) {
var b: Any? = null
var bd: Any? = (if ((say(catHeart(ob(a, "it"))) >= 4.0)) 24.0 else 13.0)
d639@ for (e639 in yinele(crowsA)) {
var c: Any? = e639
if (es(ob(c, "st"), "eat")) {
var d: Any? = kotlin.math.hypot((say(ob(c, "x")) - say(ob(a, "x"))), (say(ob(c, "z")) - say(ob(a, "z"))))
if (kiyas("<", d, bd)) {
bd = d
b = c
}
}
}
if (dogru(b)) {
ata(a, "wait", 0.0)
ata(a, "tx", ob(b, "x"))
ata(a, "tz", ob(b, "z"))
ata(a, "run", 1.0)
if ((say(bd) < 0.8)) {
shoo(b, "kedi")
ata(a, "wait", 1.5)
}
} else {
ata(a, "run", 0.0)
}
}
}
return Yok
}
val stepCrows_f = Fn { a_ -> stepCrows(a_.al(0)) }

fun makeFest(): Any? {
var k: Any? = yeni("Kit")
var C5: Any? = diz(15022416.0, 16763196.0, 5219296.0, 9159498.0, 16748469.0)
d640@ for (e640 in yinele(diz(diz((-5.1), 2.9), diz(5.1, 2.9), diz((-5.1), (-2.9)), diz(5.1, (-2.9))))) {
val p641: Any? = e640
var x: Any? = sira(p641, 0)
var z: Any? = sira(p641, 1)
run {
var i: Any? = 0.0
d642@ while ((say(i) < 5.0)) {
var a: Any? = (say(i) * 1.257)
var dx: Any? = (kotlin.math.cos(say(a)) * 0.42)
var dz: Any? = (kotlin.math.sin(say(a)) * 0.42)
var y: Any? = (3.1 + ((say(i) % 3.0) * 0.42))
cm(k, "add", cm(G, "tube", diz(diz(x, 0.1, z), diz(art(x, (say(dx) * 0.5)), (say(y) * 0.5), art(z, (say(dz) * 0.5))), diz(art(x, dx), (say(y) - 0.34), art(z, dz))), 0.009, 8.0, 4.0), ob(M, "matte"), 16777215.0)
cm(k, "add", cm(G, "lathe", diz(diz(0.001, (-0.38)), diz(0.1, (-0.3)), diz(0.27, 0.0), diz(0.24, 0.2), diz(0.001, 0.34)), 24.0), ob(M, "paint"), ob(C5, i), art(x, dx), y, art(z, dz))
i = say(i) + 1.0
}
}
}
run {
var i: Any? = 0.0
d643@ while ((say(i) < 18.0)) {
var t: Any? = (say(i) / 17.0)
var x: Any? = ((-5.0) + (say(t) * 10.0))
d644@ for (e644 in yinele(diz(3.1, (-3.1)))) {
var z: Any? = e644
cm(k, "add", cm(G, "sph", 0.13, 14.0), ob(M, "lamp"), ob(C5, (say(i) % 5.0)), x, (3.5 - (kotlin.math.sin((say(t) * Math.PI)) * 0.7)), z)
}
i = say(i) + 1.0
}
}
d645@ for (e645 in yinele(diz(3.1, (-3.1)))) {
var z: Any? = e645
var p: Any? = diz()
run {
var i: Any? = 0.0
d646@ while ((say(i) <= 12.0)) {
var t: Any? = (say(i) / 12.0)
cm(p, "push", diz(((-5.0) + (say(t) * 10.0)), (3.62 - (kotlin.math.sin((say(t) * Math.PI)) * 0.7)), z))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "tube", p, 0.014, 40.0, 5.0), ob(M, "matte"), 5916210.0)
}
festG = cm(k, "build")
ata(festG, "visible", false)
cm(scene, "add", festG)
sparks = inst(paintGeo(cm(G, "sph", 0.12, 6.0), 16777215.0), yeni("MeshBasicMaterial", nes("fog", false)), 320.0, false)
ata(sparks, "visible", false)
run {
var i: Any? = 0.0
d647@ while ((say(i) < 320.0)) {
cm(spD, "push", nes("l", 0.0))
i = say(i) + 1.0
}
}
return Yok
}
val makeFest_f = Fn { a_ -> makeFest() }

fun firework(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var z: Any? = a2_
var n: Any? = (if (a3_ === Yok) 46.0 else a3_)
var sp: Any? = (if (a4_ === Yok) 7.0 else a4_)
var c: Any? = ob(diz(16734830.0, 16766287.0, 7259903.0, 10870890.0, 16751312.0, 16777215.0), kotlin.math.floor((rastgele() * 6.0)))
var k: Any? = 0.0
run {
var i: Any? = 0.0
d648@ while (((say(i) < 320.0) && kiyas("<", k, n))) {
run gd648@{
var p: Any? = ob(spD, i)
if ((say(ob(p, "l")) > 0.0)) {
return@gd648
}
k = say(k) + 1.0
var u: Any? = ((rastgele() * 2.0) - 1.0)
var a: Any? = (rastgele() * 6.283)
var q: Any? = kotlin.math.sqrt((1.0 - (say(u) * say(u))))
var v: Any? = (say(sp) * (0.75 + (rastgele() * 0.3)))
genel("Object.assign", p, nes("l", 1.7, "x", x, "y", y, "z", z, "vx", ((say(q) * kotlin.math.cos(say(a))) * say(v)), "vy", (say(u) * say(v)), "vz", ((say(q) * kotlin.math.sin(say(a))) * say(v))))
cm(sparks, "setColorAt", i, cm(_c, "set", (if (dogru((say(k) % 5.0))) c else 16777215.0)))
}
i = say(i) + 1.0
}
}
if (dogru(ob(sparks, "instanceColor"))) {
ata(ob(sparks, "instanceColor"), "needsUpdate", true)
}
return Yok
}
val firework_f = Fn { a_ -> firework(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun stepFest(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var m: Any? = ob(objs, "market")
ata(festG, "visible", veya(festOn()) { fin })
if (dogru(ob(festG, "visible"))) {
cm(ob(festG, "position"), "copy", ob(ob(m, "g"), "position"))
ata(ob(festG, "rotation"), "y", ob(ob(ob(m, "g"), "rotation"), "y"))
}
if (dogru(fin)) {
ata(cam, "tyaw", art(ob(ob(ob(m, "g"), "rotation"), "y"), (kotlin.math.sin((say(ob(uT, "value")) * 0.16)) * 0.55)))
fwT = say(fwT) - (say(dt))
if ((say(fwT) <= 0.0)) {
fwT = (0.3 + (rastgele() * 0.35))
run {
var q: Any? = (if (kiyas("<", W, H)) 5.0 else 15.0)
firework(art(ob(m, "x"), rr((-say(q)), q)), rr(8.0, 14.0), art((say(ob(m, "z")) - 5.0), rr((-8.0), 3.0)), 58.0, 6.5)
}
}
var i: Any? = 0.0
d649@ for (e649 in yinele(diz(Yay(genel("Object.keys", FRIENDS_DB)), "kerem"))) {
var id: Any? = e649
var f: Any? = getFolk(id)
ata(ob(f, "g"), "visible", true)
var a: Any? = art(((say(i) - 2.5) * 0.42), ob(ob(ob(m, "g"), "rotation"), "y"))
cm(ob(ob(f, "g"), "position"), "set", art(ob(m, "x"), (kotlin.math.sin(say(a)) * 5.4)), (0.06 + (kotlin.math.abs(kotlin.math.sin(say(art((say(ob(uT, "value")) * 3.0), i)))) * (if (es(id, "kerem")) 0.0 else 0.13))), (say(art(ob(m, "z"), (kotlin.math.cos(say(a)) * 5.4))) - 0.4))
ata(ob(ob(f, "g"), "rotation"), "y", art(a, (if (dogru((say(i) % 2.0))) 0.3 else (-0.3))))
i = say(i) + 1.0
}
}
var any: Any? = false
cm(spD, "forEach", Fn f650@{ a_ -> 
var p: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((say(ob(p, "l")) <= 0.0)) {
return@f650 Yok
}
any = true
ata(p, "l", say(ob(p, "l")) - (say(dt)))
var d: Any? = kotlin.math.exp(((-say(dt)) * 1.3))
ata(p, "vx", say(ob(p, "vx")) * (say(d)))
ata(p, "vz", say(ob(p, "vz")) * (say(d)))
ata(p, "vy", ((say(ob(p, "vy")) * say(d)) - (2.6 * say(dt))))
ata(p, "x", art(ob(p, "x"), (say(ob(p, "vx")) * say(dt))))
ata(p, "y", art(ob(p, "y"), (say(ob(p, "vy")) * say(dt))))
ata(p, "z", art(ob(p, "z"), (say(ob(p, "vz")) * say(dt))))
if ((say(ob(p, "l")) <= 0.0)) {
cm(sparks, "setMatrixAt", i, ZERO)
} else {
setM(sparks, i, ob(p, "x"), ob(p, "y"), ob(p, "z"), 0.0, enk(1.3, (say(ob(p, "l")) * 1.4)))
}
Yok })
ata(sparks, "visible", any)
if (dogru(any)) {
ata(ob(sparks, "instanceMatrix"), "needsUpdate", true)
}
return Yok
}
val stepFest_f = Fn { a_ -> stepFest(a_.al(0)) }
