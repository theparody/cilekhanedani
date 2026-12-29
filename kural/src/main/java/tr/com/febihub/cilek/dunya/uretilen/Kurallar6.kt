// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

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
d650@ for (e650 in yinele(diz(Yay(genel("Object.keys", FRIENDS_DB)), "kerem"))) {
var id: Any? = e650
var f: Any? = getFolk(id)
ata(ob(f, "g"), "visible", true)
var a: Any? = art(((say(i) - 2.5) * 0.42), ob(ob(ob(m, "g"), "rotation"), "y"))
cm(ob(ob(f, "g"), "position"), "set", art(ob(m, "x"), (kotlin.math.sin(say(a)) * 5.4)), (0.06 + (kotlin.math.abs(kotlin.math.sin(say(art((say(ob(uT, "value")) * 3.0), i)))) * (if (es(id, "kerem")) 0.0 else 0.13))), (say(art(ob(m, "z"), (kotlin.math.cos(say(a)) * 5.4))) - 0.4))
ata(ob(ob(f, "g"), "rotation"), "y", art(a, (if (dogru((say(i) % 2.0))) 0.3 else (-0.3))))
i = say(i) + 1.0
}
}
var any: Any? = false
cm(spD, "forEach", Fn f651@{ a_ -> 
var p: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((say(ob(p, "l")) <= 0.0)) {
return@f651 Yok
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

fun setFinale(a0_: Any? = Yok): Any? {
var on: Any? = a0_
fin = on
drawTrees(1.0)
cm(ob(ob(G_document, "body"), "classList"), "toggle", "finale", on)
if (dogru(on)) {
var m: Any? = ob(objs, "market")
flyTo(ob(m, "x"), art(ob(m, "z"), 1.0), (if (kiyas("<", W, H)) 28.0 else 22.0))
if (dogru(vis)) {
ata(ob(vis, "g"), "visible", false)
vis = null
}
} else {
d652@ for (e652 in anahtarlar(folk)) {
var id: Any? = e652
ata(ob(ob(folk, id), "g"), "visible", false)
}
}
return Yok
}
val setFinale_f = Fn { a_ -> setFinale(a_.al(0)) }

fun look(a0_: Any? = Yok): Any? {
var w: Any? = a0_
if (es(w, "hazine")) {
var o: Any? = Yok
o = cm(ob(GAME, "obstacles"), "find", Fn f653@{ a_ -> 
var o: Any? = a_.al(0)
return@f653 es(ob(o, "t"), "hazine")
Yok })
if (dogru(o)) {
val p654: Any? = obCenter(o)
var x: Any? = sira(p654, 0)
var z: Any? = sira(p654, 1)
flyTo(x, z, (if (kiyas("<", W, H)) 28.0 else 22.0))
openOb(o)
}
return Yok
}
if (es(w, "visit")) {
flyTo(VX, (say(VZ(VX)) - 1.0), (if (kiyas("<", W, H)) 26.0 else 22.0))
} else {
var c: Any? = Yok
c = cm(crowsA, "find", Fn f655@{ a_ -> 
var c: Any? = a_.al(0)
return@f655 !es(ob(c, "st"), "out")
Yok })
if (dogru(c)) {
var t: Any? = ob(ob(GAME, "farm"), ob(c, "tile"))
val p656: Any? = (if (dogru(t)) center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0) else diz(ob(c, "x"), ob(c, "z")))
var x: Any? = sira(p656, 0)
var z: Any? = sira(p656, 1)
flyTo(x, z, (if (kiyas("<", W, H)) 28.0 else 22.0))
}
}
return Yok
}
val look_f = Fn { a_ -> look(a_.al(0)) }

fun LOOK(a0_: Any? = Yok): Any? {
var L: Any? = a0_
var C2: Any? = Yok
C2 = Fn f657@{ a_ -> 
var k: Any? = a_.al(0)
return@f657 ob(ob(ob(COLORS, k), 1.0), ob(L, k))
Yok }
return nes("shirt", cal(C2, "ust"), "pants", cal(C2, "alt"), "hair", cal(C2, "sacR"), "skin", cal(C2, "ten"), "hat", (if (es(ob(L, "sapka"), "hasir")) 15323018.0 else 0.0), "bun", es(ob(L, "sac"), "topuz"), "long", es(ob(L, "sac"), "uzun"), "tails", es(ob(L, "sac"), "orgu"), "glass", es(ob(L, "aks"), "gozluk"), "split", 1.0, "beard", (if (es(ob(L, "yuz"), "sakal")) cal(C2, "sacR") else 0.0), "under", !dogru(cm(diz("yok", "cicek", "tac"), "includes", ob(L, "sapka"))))
}
val LOOK_f = Fn { a_ -> LOOK(a_.al(0)) }

fun torso(a0_: Any? = Yok): Any? {
var y: Any? = a0_
if (!dogru(bodyR)) {
var p: Any? = ob(ob(cm(G, "lathe", diz(diz(0.001, 0.5), diz(0.22, 0.53), diz(0.23, 0.75), diz(0.21, 1.0), diz(0.13, 1.16), diz(0.001, 1.2)), 24.0), "attributes"), "position")
var m: Any? = Harita()
run {
var i: Any? = 0.0
d658@ while (kiyas("<", i, ob(p, "count"))) {
var Y: Any? = say(cm(cm(p, "getY", i), "toFixed", 4.0))
var r: Any? = kotlin.math.hypot(say(cm(p, "getX", i)), say(cm(p, "getZ", i)))
cm(m, "set", Y, enb(say(r), say(veya(cm(m, "get", Y)) { 0.0 })))
i = say(i) + 1.0
}
}
bodyR = cm(diz(Yay(m)), "sort", Fn f659@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f659 (say(ob(a, 0.0)) - say(ob(b, 0.0)))
Yok })
}
var i: Any? = 1.0
d660@ while (((say(i) < (say(ob(bodyR, "length")) - 1.0)) && kiyas("<", ob(ob(bodyR, i), 0.0), y))) {
i = say(i) + 1.0
}
val p661: Any? = diz(ob(bodyR, (say(i) - 1.0)), ob(bodyR, i))
var a: Any? = sira(p661, 0)
var b: Any? = sira(p661, 1)
var t: Any? = clamp(((say(y) - say(ob(a, 0.0))) / say(veya((say(ob(b, 0.0)) - say(ob(a, 0.0)))) { 1.0 })), 0.0, 1.0)
return art(ob(a, 1.0), ((say(ob(b, 1.0)) - say(ob(a, 1.0))) * say(t)))
}
val torso_f = Fn { a_ -> torso(a_.al(0)) }

fun onBody(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var a: Any? = a0_
var y: Any? = a1_
var off: Any? = a2_
var r: Any? = torso(y)
return diz((kotlin.math.sin(say(a)) * say(art(r, off))), y, (kotlin.math.cos(say(a)) * say(art((say(r) * 0.8), off))))
}
val onBody_f = Fn { a_ -> onBody(a_.al(0), a_.al(1), a_.al(2)) }

fun bodyShell(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? {
var y0: Any? = a0_
var y1: Any? = a1_
var fa: Any? = a2_
var off: Any? = a3_
var R: Any? = (if (a4_ === Yok) 22.0 else a4_)
var S: Any? = (if (a5_ === Yok) 48.0 else a5_)
var pos: Any? = diz()
var idx: Any? = diz()
var uv: Any? = diz()
run {
var j: Any? = 0.0
d662@ while (kiyas("<=", j, R)) {
run {
var i: Any? = 0.0
d663@ while (kiyas("<=", i, S)) {
var jj: Any? = clamp(((say(j) - 1.0) / (say(R) - 2.0)), 0.0, 1.0)
var ii: Any? = clamp(((say(i) - 1.0) / (say(S) - 2.0)), 0.0, 1.0)
val p664: Any? = cal(fa, jj)
var a0: Any? = sira(p664, 0)
var a1: Any? = sira(p664, 1)
var full: Any? = ((say(a1) - say(a0)) > 6.28)
var e: Any? = ((es(j, 0.0) || es(j, R)) || (!dogru(full) && (es(i, 0.0) || es(i, S))))
cm(pos, "push", Yay(onBody(art(a0, ((say(a1) - say(a0)) * say((if (dogru(full)) (say(i) / say(S)) else ii)))), art(y0, ((say(y1) - say(y0)) * say(jj))), (if (dogru(e)) (-0.004) else off))))
cm(uv, "push", (say(i) / say(S)), (say(j) / say(R)))
i = say(i) + 1.0
}
}
j = say(j) + 1.0
}
}
run {
var j: Any? = 0.0
d665@ while (kiyas("<", j, R)) {
run {
var i: Any? = 0.0
d666@ while (kiyas("<", i, S)) {
var a: Any? = art((say(j) * say(art(S, 1.0))), i)
var b: Any? = art(a, 1.0)
var c: Any? = art(art(a, S), 1.0)
var d: Any? = art(c, 1.0)
cm(idx, "push", a, b, c, b, d, c)
i = say(i) + 1.0
}
}
j = say(j) + 1.0
}
}
var g: Any? = yeni("BufferGeometry")
cm(g, "setAttribute", "position", yeni("Float32BufferAttribute", pos, 3.0))
cm(g, "setAttribute", "uv", yeni("Float32BufferAttribute", uv, 2.0))
cm(g, "setIndex", idx)
cm(g, "computeVertexNormals")
return g
}
val bodyShell_f = Fn { a_ -> bodyShell(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun apronOn(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var k: Any? = a0_
var c: Any? = a1_
var d: Any? = a2_
var wrap: Any? = Yok
wrap = Fn f667@{ a_ -> 
var a: Any? = a_.al(0)
var y0: Any? = a_.al(1)
var y1: Any? = a_.al(2)
var c: Any? = a_.al(3)
var off: Any? = a_.al(4)
return@f667 cm(k, "add", bodyShell(y0, y1, a, off), ob(M, "cloth"), c)
Yok }
var cl: Any? = Yok
cl = Fn f668@{ a_ -> 
var pts: Any? = a_.al(0)
var r: Any? = a_.al(1)
var off: Any? = a_.al(2)
return@f668 cm(k, "add", cm(G, "tube", cm(pts, "map", Fn f669@{ a_ -> 
val p670: Any? = a_.al(0)
var a: Any? = sira(p670, 0)
var y: Any? = sira(p670, 1)
return@f669 onBody(a, y, off)
Yok }), r, 26.0, 7.0), ob(M, "cloth"), d)
Yok }
cal(wrap, Fn f671@{ a_ -> 
var t: Any? = a_.al(0)
return@f671 diz(((-1.12) + (say(t) * 0.5)), (1.12 - (say(t) * 0.5)))
Yok }, 0.5, 0.98, c, 0.03)
cal(wrap, Fn f672@{ a_ -> 
return@f672 diz(0.0, 6.2832)
Yok }, 0.735, 0.775, d, 0.035)
cal(wrap, Fn f673@{ a_ -> 
return@f673 diz((-0.42), 0.42)
Yok }, 0.58, 0.69, cm(C(c), "multiplyScalar", 0.9), 0.038)
d674@ for (e674 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e674
cal(cl, diz(diz((say(s) * 0.55), 0.97), diz((say(s) * 0.68), 1.07), diz((say(s) * 1.2), 1.135), diz((say(s) * 2.2), 1.15), diz((say(s) * 3.1416), 1.155)), 0.013, 0.03)
cm(k, "add", cm(G, "sph", 0.05, 14.0), ob(M, "cloth"), d, (say(s) * 0.055), 0.757, (-0.235), 0.0, 0.0, (say(s) * 0.35), 1.15, 0.7, 0.5)
cal(cl, diz(diz((Math.PI - (say(s) * 0.05)), 0.75), diz((Math.PI - (say(s) * 0.16)), 0.69), diz((Math.PI - (say(s) * 0.2)), 0.61)), 0.013, 0.045)
}
return Yok
}
val apronOn_f = Fn { a_ -> apronOn(a_.al(0), a_.al(1), a_.al(2)) }

fun farmerModel(a0_: Any? = Yok): Any? {
var L: Any? = (if (a0_ === Yok) ob(GAME, "look") else a0_)
var o: Any? = LOOK(L)
var k: Any? = yeni("Kit")
var g: Any? = yeni("Group")
person(k, o)
var S: Any? = ob(o, "skin")
run {
var H: Any? = ob(o, "hair")
var Y: Any? = ob(L, "yuz")
var hs: Any? = Yok
hs = Fn f675@{ a_ -> 
var pts: Any? = a_.al(0)
var r: Any? = a_.al(1)
return@f675 cm(k, "add", cm(G, "tube", pts, r, 14.0, 8.0), ob(M, "matte"), H)
Yok }
if (es(Y, "biyik")) {
d676@ for (e676 in yinele(diz((-1.0), 1.0))) {
var q: Any? = e676
cal(hs, diz(diz(0.0, 1.366, 0.196), diz((say(q) * 0.03), 1.369, 0.195), diz((say(q) * 0.062), 1.355, 0.184)), 0.0125)
}
}
if (es(Y, "pala")) {
d677@ for (e677 in yinele(diz((-1.0), 1.0))) {
var q: Any? = e677
cal(hs, diz(diz(0.0, 1.366, 0.197), diz((say(q) * 0.045), 1.368, 0.194), diz((say(q) * 0.088), 1.35, 0.176), diz((say(q) * 0.118), 1.366, 0.16), diz((say(q) * 0.124), 1.388, 0.155)), 0.0155)
}
}
if (es(Y, "cil")) {
d678@ for (e678 in yinele(diz((-1.0), 1.0))) {
var q: Any? = e678
d679@ for (e679 in yinele(diz(diz(0.085, 1.385), diz(0.11, 1.375), diz(0.098, 1.36), diz(0.125, 1.39), diz(0.075, 1.365)))) {
val p680: Any? = e679
var x: Any? = sira(p680, 0)
var y: Any? = sira(p680, 1)
cm(k, "add", cm(G, "sph", 0.0062, 8.0), ob(M, "skin"), cm(C(S), "multiplyScalar", 0.62), (say(q) * say(x)), y, kotlin.math.sqrt(enb(0.0, ((0.0365 - (say(x) * say(x))) - (us((say(y) - 1.4), 2.0) * 0.86)))))
}
}
}
if (es(Y, "kirpik")) {
d681@ for (e681 in yinele(diz((-1.0), 1.0))) {
var q: Any? = e681
run {
var i: Any? = 0.0
d682@ while ((say(i) < 3.0)) {
cm(k, "add", cm(G, "cap", 0.0045, 0.022, 6.0), ob(M, "paint"), 2759960.0, (say(q) * (0.078 + (say(i) * 0.013))), (1.455 - (say(i) * 0.006)), (0.182 - (say(i) * 0.008)), 0.4, 0.0, ((-say(q)) * (0.35 + (say(i) * 0.4))))
i = say(i) + 1.0
}
}
}
}
}
if (es(ob(L, "sapka"), "kasket")) {
cm(k, "add", yeni("SphereGeometry", 0.232, 30.0, 16.0, 0.0, 6.3, 0.0, 1.52), ob(M, "cloth"), 5925490.0, 0.0, 1.462, (-0.022), (-0.16), 0.0, 0.0, 1.02, 1.03, 1.04)
cm(k, "add", cm(G, "tor", 0.232, 0.013, 32.0), ob(M, "cloth"), 4608858.0, 0.0, 1.474, (-0.022), ((Math.PI / 2.0) - 0.16), 0.0, 0.0, 1.02, 1.04, 1.0)
cm(k, "add", cm(G, "sph", 0.02, 10.0), ob(M, "cloth"), 4608858.0, 0.0, 1.7, (-0.06))
cm(k, "add", cm(G, "sph", 0.17, 24.0), ob(M, "cloth"), 4608858.0, 0.0, 1.532, 0.235, 0.03, 0.0, 0.0, 1.0, 0.1, 0.74)
}
if (es(ob(L, "sapka"), "bere")) {
cm(k, "add", yeni("SphereGeometry", 0.226, 26.0, 14.0, 0.0, 6.3, 0.0, 1.6), ob(M, "cloth"), 3116938.0, 0.0, 1.455, (-0.015), (-0.18), 0.0, 0.0, 1.02, 1.12, 1.03)
cm(k, "add", cm(G, "tor", 0.224, 0.036, 32.0), ob(M, "cloth"), 15986920.0, 0.0, 1.468, (-0.015), ((Math.PI / 2.0) - 0.18))
cm(k, "add", cm(G, "blob", 0.075, 0.08, 16.0), ob(M, "cloth"), 15986920.0, 0.0, 1.74, (-0.06))
}
if (es(ob(L, "sapka"), "kovboy")) {
cm(k, "add", cm(G, "lathe", diz(diz(0.44, 0.05), diz(0.34, 0.0), diz(0.21, 0.01), diz(0.2, 0.15), diz(0.15, 0.25), diz(0.001, 0.22)), 30.0), ob(M, "cloth"), 9067060.0, 0.0, 1.52, (-0.01), 0.0, 0.0, 0.0, 1.05, 1.0, 1.0)
cm(k, "add", cm(G, "tor", 0.212, 0.018, 28.0), ob(M, "cloth"), 3810328.0, 0.0, 1.56, (-0.01), (Math.PI / 2.0))
}
if (es(ob(L, "sapka"), "kova")) {
cm(k, "add", cm(G, "lathe", diz(diz(0.36, (-0.06)), diz(0.24, 0.03), diz(0.2, 0.05), diz(0.19, 0.2), diz(0.001, 0.21)), 28.0), ob(M, "cloth"), 10135672.0, 0.0, 1.52, 0.0)
cm(k, "add", cm(G, "tube", diz(diz(0.2, 1.58, 0.04), diz(0.27, 1.56, 0.09), diz(0.24, 1.52, 0.14)), 0.008, 8.0, 5.0), ob(M, "metal"), 14540253.0)
cm(k, "add", cm(G, "sph", 0.03, 10.0), ob(M, "paint"), 15022416.0, 0.24, 1.52, 0.15)
}
if (es(ob(L, "sapka"), "cicek")) {
cm(k, "add", cm(G, "tor", 0.205, 0.018, 28.0), ob(M, "cloth"), 6265402.0, 0.0, 1.55, (-0.02), ((Math.PI / 2.0) - 0.12))
run {
var i: Any? = 0.0
d683@ while ((say(i) < 11.0)) {
var a: Any? = ((say(i) / 11.0) * 6.283)
var x: Any? = (kotlin.math.sin(say(a)) * 0.21)
var z: Any? = ((kotlin.math.cos(say(a)) * 0.21) - 0.02)
run {
var q: Any? = 0.0
d684@ while ((say(q) < 5.0)) {
cm(k, "add", cm(G, "sph", 0.026, 8.0), ob(M, "cloth"), ob(diz(16748469.0, 16777215.0, 16763196.0, 13214463.0), (say(i) % 4.0)), art(x, (kotlin.math.cos((say(q) * 1.257)) * 0.03)), (1.56 + (kotlin.math.sin((say(q) * 1.257)) * 0.03)), art(z, 0.012))
q = say(q) + 1.0
}
}
cm(k, "add", cm(G, "sph", 0.018, 8.0), ob(M, "cloth"), 16766287.0, (say(x) * 1.09), 1.56, (say(z) * 1.09))
i = say(i) + 1.0
}
}
}
if (es(ob(L, "sapka"), "cilek")) {
var b: Any? = yeni("SphereGeometry", 0.235, 28.0, 16.0, 0.0, 6.3, 0.0, 1.55)
cm(k, "add", b, ob(M, "berry"), 16777215.0, 0.0, 1.45, (-0.015), (-0.16), 0.0, 0.0, 1.02, 1.18, 1.03)
run {
var i: Any? = 0.0
d685@ while ((say(i) < 7.0)) {
cm(k, "add", leafBlade(0.2, 0.06, 0.5, 4.0, 2.0), ob(M, "cloth"), 5020207.0, 0.0, 1.72, (-0.05), (-0.1), (say(i) * 0.9))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "tube", diz(diz(0.0, 1.72, (-0.05)), diz(0.01, 1.8, (-0.06)), diz(0.05, 1.86, (-0.05))), 0.018, 8.0), ob(M, "cloth"), 6265402.0)
}
if (es(ob(L, "sapka"), "tac")) {
cm(k, "add", cm(G, "lathe0", diz(diz(0.19, 0.0), diz(0.2, 0.1), diz(0.185, 0.1), diz(0.178, 0.0)), 32.0), ob(M, "gold"), 16764746.0, 0.0, 1.56, (-0.02))
run {
var i: Any? = 0.0
d686@ while ((say(i) < 7.0)) {
var a: Any? = ((say(i) / 7.0) * 6.283)
cm(k, "add", yeni("ConeGeometry", 0.045, 0.13, 14.0), ob(M, "gold"), 16764746.0, (kotlin.math.sin(say(a)) * 0.19), 1.71, ((kotlin.math.cos(say(a)) * 0.19) - 0.02))
cm(k, "add", cm(G, "sph", 0.022, 10.0), ob(M, "glass"), (if (dogru((say(i) % 2.0))) 15022416.0 else 4170720.0), (kotlin.math.sin(say(a)) * 0.205), 1.61, ((kotlin.math.cos(say(a)) * 0.205) - 0.02))
i = say(i) + 1.0
}
}
}
var cl: Any? = Yok
cl = Fn f687@{ a_ -> 
var pts: Any? = a_.al(0)
var r: Any? = a_.al(1)
var c: Any? = a_.al(2)
var off: Any? = a_.al(3)
var mat: Any? = (if (a_.al(4) === Yok) ob(M, "cloth") else a_.al(4))
return@f687 cm(k, "add", cm(G, "tube", cm(pts, "map", Fn f688@{ a_ -> 
val p689: Any? = a_.al(0)
var a: Any? = sira(p689, 0)
var y: Any? = sira(p689, 1)
return@f688 onBody(a, y, off)
Yok }), r, 34.0, 8.0), mat, c)
Yok }
var wrap: Any? = Yok
wrap = Fn f690@{ a_ -> 
var a: Any? = a_.al(0)
var y0: Any? = a_.al(1)
var y1: Any? = a_.al(2)
var c: Any? = a_.al(3)
var off: Any? = a_.al(4)
return@f690 cm(k, "add", bodyShell(y0, y1, a, off), ob(M, "cloth"), c)
Yok }
if (es(ob(L, "kesim"), "tulum")) {
var c: Any? = ob(o, "pants")
var dk: Any? = cm(C(c), "multiplyScalar", 0.78)
cal(wrap, Fn f691@{ a_ -> 
return@f691 diz(0.0, 6.2832)
Yok }, 0.5, 0.8, c, 0.014)
cal(wrap, Fn f692@{ a_ -> 
var t: Any? = a_.al(0)
return@f692 diz(((-0.82) + (say(t) * 0.14)), (0.82 - (say(t) * 0.14)))
Yok }, 0.77, 1.02, c, 0.014)
cal(wrap, Fn f693@{ a_ -> 
var t: Any? = a_.al(0)
return@f693 diz(((Math.PI - 0.7) + (say(t) * 0.22)), ((Math.PI + 0.7) - (say(t) * 0.22)))
Yok }, 0.77, 0.96, c, 0.014)
cal(wrap, Fn f694@{ a_ -> 
return@f694 diz((-0.32), 0.32)
Yok }, 0.84, 0.94, dk, 0.021)
cal(cl, diz(diz((-0.32), 0.942), diz(0.0, 0.942), diz(0.32, 0.942)), 0.006, cm(C(c), "multiplyScalar", 1.35), 0.019)
d695@ for (e695 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e695
cal(cl, diz(diz((say(s) * 0.56), 1.0), diz((say(s) * 0.66), 1.07), diz((say(s) * 1.1), 1.125), diz((say(s) * 1.9), 1.125), diz((say(s) * 2.5), 1.06), diz((say(s) * 2.72), 0.945)), 0.019, c, 0.018)
var q: Any? = onBody((say(s) * 0.56), 0.99, 0.036)
cm(k, "add", cm(G, "sph", 0.021, 12.0), ob(M, "gold"), 16765040.0, Yay(q), 0.0, 0.0, 0.0, 1.0, 1.0, 0.6)
}
}
if (es(ob(L, "kesim"), "yelek")) {
var v: Any? = 7031342.0
var e: Any? = Yok
e = Fn f696@{ a_ -> 
var t: Any? = a_.al(0)
return@f696 (0.13 + (us((enb(0.0, (say(t) - 0.45)) / 0.55), 1.3) * 0.75))
Yok }
cal(wrap, Fn f697@{ a_ -> 
var t: Any? = a_.al(0)
return@f697 diz(cal(e, t), (6.2832 - say(cal(e, t))))
Yok }, 0.52, 1.115, v, 0.014)
d698@ for (e698 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e698
cal(cl, cm(diz(0.0, 0.2, 0.4, 0.6, 0.8, 0.96), "map", Fn f699@{ a_ -> 
var t: Any? = a_.al(0)
return@f699 diz((say(s) * say(cal(e, t))), (0.525 + (say(t) * 0.58)))
Yok }), 0.008, 4993565.0, 0.015)
}
d700@ for (e700 in yinele(diz(0.6, 0.7, 0.8))) {
var y: Any? = e700
cm(k, "add", cm(G, "sph", 0.014, 10.0), ob(M, "gold"), 14266970.0, Yay(onBody(0.2, y, 0.02)), 0.0, 0.0, 0.0, 1.0, 1.0, 0.6)
}
}
if (es(ob(L, "aks"), "onluk")) {
apronOn(k, 16774108.0, 14263434.0)
}
if (es(ob(L, "aks"), "atki")) {
var c: Any? = 15047215.0
var d: Any? = 16177568.0
cm(k, "add", cm(G, "tor", 0.128, 0.05, 30.0), ob(M, "cloth"), c, 0.0, 1.175, 0.0, (Math.PI / 2.0), 0.0, 0.0, 1.08, 1.0, 1.05)
cm(k, "add", cm(G, "sph", 0.06, 16.0), ob(M, "cloth"), c, 0.075, 1.13, 0.145, 0.0, 0.0, 0.0, 1.0, 0.9, 0.7)
cal(wrap, Fn f701@{ a_ -> 
return@f701 diz(0.12, 0.55)
Yok }, 0.82, 1.12, c, 0.046)
d702@ for (e702 in yinele(diz(0.84, 0.88))) {
var y: Any? = e702
cal(wrap, Fn f703@{ a_ -> 
return@f703 diz(0.12, 0.55)
Yok }, y, art(y, 0.018), d, 0.05)
}
run {
var i: Any? = 0.0
d704@ while ((say(i) < 5.0)) {
cal(cl, diz(diz((0.16 + (say(i) * 0.087)), 0.825), diz((0.155 + (say(i) * 0.09)), 0.785)), 0.009, c, 0.042)
i = say(i) + 1.0
}
}
}
if (es(ob(L, "aks"), "sal")) {
var c: Any? = 11552106.0
cm(k, "add", cm(G, "lathe", diz(diz(0.365, 0.79), diz(0.345, 0.9), diz(0.315, 1.03), diz(0.235, 1.12), diz(0.12, 1.19)), 40.0), ob(M, "cloth"), c, 0.0, 0.0, (-0.005), 0.0, 0.0, 0.0, 1.0, 1.0, 0.84)
cm(k, "add", cm(G, "tor", 0.118, 0.036, 28.0), ob(M, "cloth"), 12737152.0, 0.0, 1.18, 0.0, (Math.PI / 2.0), 0.0, 0.0, 1.08, 1.02, 1.0)
cm(k, "add", cm(G, "sph", 0.034, 14.0), ob(M, "gold"), 16765040.0, 0.0, 1.135, 0.15, 0.0, 0.0, 0.0, 1.0, 1.0, 0.5)
run {
var i: Any? = 0.0
d705@ while ((say(i) < 26.0)) {
var a: Any? = ((say(i) / 26.0) * 6.2832)
cm(k, "add", cm(G, "cap", 0.011, 0.05, 6.0), ob(M, "cloth"), 16771524.0, (kotlin.math.sin(say(a)) * 0.363), 0.765, ((kotlin.math.cos(say(a)) * 0.305) - 0.005))
i = say(i) + 1.0
}
}
}
if (es(ob(L, "aks"), "sepet")) {
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.14, 0.0), diz(0.19, 0.36), diz(0.165, 0.36), diz(0.13, 0.04)), 22.0), ob(M, "wood"), 12618320.0, 0.0, 0.72, (-0.345))
run {
var i: Any? = 0.0
d706@ while ((say(i) < 8.0)) {
cm(k, "add", berryGeo(9.0), ob(M, "berry"), 16777215.0, (kotlin.math.cos((say(i) * 2.4)) * 0.09), (1.08 + ((say(i) % 3.0) * 0.025)), ((-0.345) + (kotlin.math.sin((say(i) * 2.4)) * 0.09)), i, i, 0.0, 0.07)
i = say(i) + 1.0
}
}
d707@ for (e707 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e707
cal(cl, diz(diz((say(s) * 2.75), 0.8), diz((say(s) * 2.1), 0.74), diz((say(s) * 1.35), 0.745), diz((say(s) * 0.85), 0.8), diz((say(s) * 0.62), 0.93), diz((say(s) * 0.7), 1.06), diz((say(s) * 1.2), 1.13), diz((say(s) * 2.0), 1.13), diz((say(s) * 2.75), 1.04)), 0.019, 7031342.0, 0.036)
}
}
cm(g, "add", cm(k, "build"))
var limb: Any? = Yok
limb = Fn f708@{ a_ -> 
var f: Any? = a_.al(0)
var x: Any? = a_.al(1)
var y: Any? = a_.al(2)
var q: Any? = yeni("Kit")
cal(f, q)
var m: Any? = cm(q, "build")
cm(ob(m, "position"), "set", x, y, 0.0)
cm(g, "add", m)
return@f708 m
Yok }
var leg: Any? = Yok
leg = Fn f709@{ a_ -> 
var s: Any? = a_.al(0)
return@f709 cal(limb, Fn f710@{ a_ -> 
var q: Any? = a_.al(0)
cm(q, "add", cm(G, "cap", 0.085, 0.36, 12.0), ob(M, "cloth"), ob(o, "pants"), 0.0, (-0.2), 0.0)
cm(q, "add", cm(G, "box", 0.15, 0.13, 0.28, 0.05), ob(M, "matte"), 4863270.0, 0.0, (-0.48), 0.045)
Yok }, (say(s) * 0.11), 0.55)
Yok }
var arm: Any? = Yok
arm = Fn f711@{ a_ -> 
var s: Any? = a_.al(0)
return@f711 cal(limb, Fn f712@{ a_ -> 
var q: Any? = a_.al(0)
cm(q, "add", cm(G, "cap", 0.062, 0.3, 12.0), ob(M, "cloth"), ob(o, "shirt"), (say(s) * 0.035), (-0.17), 0.0, 0.0, 0.0, (say(s) * 0.16))
cm(q, "add", cm(G, "sph", 0.066, 12.0), ob(M, "skin"), S, (say(s) * 0.07), (-0.38), 0.0)
Yok }, (say(s) * 0.216), 1.055)
Yok }
var bs: Any? = ob(diz(0.93, 1.0, 1.07), (if (es(ob(L, "boy"), Yok)) 1.0 else ob(L, "boy")))
var ws: Any? = ob(diz(0.9, 1.0, 1.14), (if (es(ob(L, "yapi"), Yok)) 1.0 else ob(L, "yapi")))
cm(ob(g, "scale"), "set", (say(bs) * say(ws)), bs, (say(bs) * say(ws)))
return nes("g", g, "L", cal(leg, (-1.0)), "R", cal(leg, 1.0), "A", cal(arm, (-1.0)), "B", cal(arm, 1.0))
}
val farmerModel_f = Fn { a_ -> farmerModel(a_.al(0)) }

fun dressFarmer(): Any? {
var old: Any? = me
var m: Any? = farmerModel()
toolFor(m)
cm(ob(ob(m, "g"), "scale"), "multiplyScalar", 1.12)
me = genel("Object.assign", veya(old) { nes("x", 0.0, "z", 0.0, "ry", 0.3, "ph", 0.0, "path", diz(), "act", 0.0, "idle", 0.0, "wave", 0.0) }, m)
if ((dogru(old) && dogru(ob(old, "root")))) {
cm(scene, "remove", ob(old, "root"))
}
ata(me, "root", ob(m, "g"))
cm(scene, "add", ob(m, "g"))
return Yok
}
val dressFarmer_f = Fn { a_ -> dressFarmer() }

fun walkOK(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
if (!dogru(inArea(x, z))) {
return false
}
var o: Any? = cm(occ, "get", key(x, z))
return veya((es(o, Yok) || es(turu(o), "number"))) { ve(isItem(o)) { es(typeOf(o), "yol") } }
}
val walkOK_f = Fn { a_ -> walkOK(a_.al(0), a_.al(1)) }

fun findPath(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var x0: Any? = a0_
var z0: Any? = a1_
var x1: Any? = a2_
var z1: Any? = a3_
val p713: Any? = cellOf(x0, z0)
var ax: Any? = sira(p713, 0)
var az: Any? = sira(p713, 1)
val p714: Any? = cellOf(x1, z1)
var bx: Any? = sira(p714, 0)
var bz: Any? = sira(p714, 1)
var D: Any? = diz(diz(1.0, 0.0), diz((-1.0), 0.0), diz(0.0, 1.0), diz(0.0, (-1.0)), diz(1.0, 1.0), diz(1.0, (-1.0)), diz((-1.0), 1.0), diz((-1.0), (-1.0)))
if ((es(ax, bx) && es(az, bz))) {
return diz(diz(x1, z1))
}
var prev: Any? = Harita(diz(diz(key(ax, az), null)))
var q: Any? = diz(diz(ax, az))
var best: Any? = diz(ax, az)
var bd: Any? = kotlin.math.hypot((say(ax) - say(bx)), (say(az) - say(bz)))
run {
var i: Any? = 0.0
d715@ while ((say(i) < say(ob(q, "length")))) {
run gd715@{
val p716: Any? = ob(q, i)
var x: Any? = sira(p716, 0)
var z: Any? = sira(p716, 1)
var d: Any? = kotlin.math.hypot((say(x) - say(bx)), (say(z) - say(bz)))
if (kiyas("<", d, bd)) {
bd = d
best = diz(x, z)
}
if (es(d, 0.0)) {
break@d715
}
d717@ for (e717 in yinele(D)) {
val p718: Any? = e717
var a: Any? = sira(p718, 0)
var b: Any? = sira(p718, 1)
var X: Any? = art(x, a)
var Z: Any? = art(z, b)
var k: Any? = key(X, Z)
if (((dogru(cm(prev, "has", k)) || !dogru(walkOK(X, Z))) || ((dogru(a) && dogru(b)) && (!dogru(walkOK(X, z)) || !dogru(walkOK(x, Z)))))) {
continue@d717
}
cm(prev, "set", k, diz(x, z))
cm(q, "push", diz(X, Z))
}
}
i = say(i) + 1.0
}
}
var out: Any? = diz()
var c: Any? = best
d719@ while ((dogru(c) && !(es(ob(c, 0.0), ax) && es(ob(c, 1.0), az)))) {
cm(out, "unshift", center(ob(c, 0.0), ob(c, 1.0), 1.0, 1.0))
c = cm(prev, "get", key(ob(c, 0.0), ob(c, 1.0)))
}
if ((es(bd, 0.0) && dogru(say(ob(out, "length"))))) {
ata(out, (say(ob(out, "length")) - 1.0), diz(x1, z1))
}
return out
}
val findPath_f = Fn { a_ -> findPath(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun farmerTo(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
var act: Any? = a2_
if (!dogru(me)) {
return Yok
}
ata(me, "path", findPath(ob(me, "x"), ob(me, "z"), x, z))
ata(me, "next", veya(act) { 0.0 })
ata(me, "act", 0.0)
ata(me, "idle", 0.0)
return Yok
}
val farmerTo_f = Fn { a_ -> farmerTo(a_.al(0), a_.al(1), a_.al(2)) }

fun farmerTile(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var i: Any? = a0_
var st: Any? = a1_
var old: Any? = a2_
if (((((dogru(dig) || dogru(helperMode)) || dogru(hush)) || !dogru(me)) || dogru(fin))) {
return Yok
}
var a: Any? = (if ((es(old, 4.0) && es(st, 2.0))) 1.0 else (if ((es(old, 2.0) && es(st, 3.0))) 2.0 else (if ((es(old, 1.0) && (es(st, 2.0) || es(st, 5.0)))) 3.0 else 0.0)))
if (!dogru(a)) {
return Yok
}
var t: Any? = ob(ob(GAME, "farm"), i)
val p720: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p720, 0)
var z: Any? = sira(p720, 1)
var near: Any? = (kotlin.math.hypot((say(x) - say(ob(me, "x"))), (say(z) - say(ob(me, "z")))) < 0.9)
farmerTo(x, z, a)
if (dogru(near)) {
ata(me, "path", diz())
ata(me, "act", 0.55)
ata(me, "next", 0.0)
}
return Yok
}
val farmerTile_f = Fn { a_ -> farmerTile(a_.al(0), a_.al(1), a_.al(2)) }

fun stepFarmer(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
if (!dogru(me)) {
return Yok
}
var T0: Any? = ob(uT, "value")
var sw: Any? = 0.0
var y: Any? = 0.0
var lean: Any? = 0.0
var ar: Any? = 0.0
if (dogru(fin)) {
var m: Any? = ob(objs, "market")
var a: Any? = ob(ob(ob(m, "g"), "rotation"), "y")
ata(me, "x", art(ob(m, "x"), (kotlin.math.sin(say(a)) * 7.2)))
ata(me, "z", art(ob(m, "z"), (kotlin.math.cos(say(a)) * 7.2)))
ata(me, "ry", art(a, Math.PI))
ata(me, "path", diz())
ar = ((-2.3) + (kotlin.math.sin((say(T0) * 6.0)) * 0.3))
} else {
if ((dogru(dig) && !dogru(say(ob(ob(me, "path"), "length"))))) {
var q: Any? = stepDig(dt)
if (dogru(q)) {
ar = ob(q, "ar")
lean = ob(q, "lean")
}
} else {
if ((say(ob(me, "act")) > 0.0)) {
ata(me, "act", say(ob(me, "act")) - (say(dt)))
lean = (kotlin.math.sin((enk(1.0, ((0.55 - say(ob(me, "act"))) / 0.55)) * Math.PI)) * 0.85)
ar = ((-say(lean)) * 1.1)
} else {
if (dogru(say(ob(ob(me, "path"), "length")))) {
var far: Any? = (if ((say(ob(ob(me, "path"), "length")) > 5.0)) 7.6 else 4.6)
val p721: Any? = ob(ob(me, "path"), 0.0)
var x: Any? = sira(p721, 0)
var z: Any? = sira(p721, 1)
if (dogru(walkTo(me, x, z, far, dt))) {
cm(ob(me, "path"), "shift")
}
sw = (kotlin.math.sin((say(ob(me, "ph")) * 3.1)) * (if ((say(far) > 5.0)) 0.95 else 0.7))
y = (kotlin.math.abs(kotlin.math.cos((say(ob(me, "ph")) * 3.1))) * 0.05)
if ((!dogru(say(ob(ob(me, "path"), "length"))) && dogru(ob(me, "next")))) {
ata(me, "act", 0.55)
ata(me, "next", 0.0)
}
ata(me, "idle", 0.0)
} else {
ata(me, "idle", art(ob(me, "idle"), dt))
val p722: Any? = cellOf(ob(me, "x"), ob(me, "z"))
var cx: Any? = sira(p722, 0)
var cz: Any? = sira(p722, 1)
var o: Any? = cm(occ, "get", key(cx, cz))
if (((!es(o, Yok)) && !dogru(walkOK(cx, cz)))) {
var f: Any? = nearestFree(cx, cz, 1.0, 1.0)
if (dogru(f)) {
val p723: Any? = center(ob(f, 0.0), ob(f, 1.0), 1.0, 1.0)
ata(me, "x", sira(p723, 0))
ata(me, "z", sira(p723, 1))
}
} else {
if (((es(turu(o), "number") && (say(ob(me, "idle")) > 1.6)) && !dogru(place))) {
var f: Any? = nearestFree(cx, cz, 1.0, 1.0)
if (dogru(f)) {
val p724: Any? = center(ob(f, 0.0), ob(f, 1.0), 1.0, 1.0)
var x: Any? = sira(p724, 0)
var z: Any? = sira(p724, 1)
farmerTo(x, z)
}
} else {
if ((say(ob(me, "idle")) > 1.0)) {
var q: Any? = (say(ob(cam, "yaw")) - say(ob(me, "ry")))
q = kotlin.math.atan2(kotlin.math.sin(say(q)), kotlin.math.cos(say(q)))
ata(me, "ry", art(ob(me, "ry"), (say(q) * enk(1.0, (say(dt) * 2.5)))))
if (((say(ob(me, "idle")) % 14.0) > 11.6)) {
ata(ob(ob(me, "B"), "rotation"), "z", (2.6 + (kotlin.math.sin((say(T0) * 9.0)) * 0.28)))
ata(me, "wave", 1.0)
} else {
ata(me, "wave", 0.0)
}
}
}
}
y = (kotlin.math.sin((say(T0) * 2.0)) * 0.008)
}
}
}
}
if ((((!dogru(ob(me, "wave")) || dogru(say(ob(ob(me, "path"), "length")))) || (say(ob(me, "act")) > 0.0)) || dogru(fin))) {
ata(ob(ob(me, "B"), "rotation"), "z", 0.0)
}
var g: Any? = ob(me, "g")
cm(ob(g, "position"), "set", ob(me, "x"), art(0.04, y), ob(me, "z"))
cm(ob(g, "rotation"), "set", lean, ob(me, "ry"), 0.0, "YXZ")
ata(ob(ob(me, "L"), "rotation"), "x", (say(sw) - say(lean)))
ata(ob(ob(me, "R"), "rotation"), "x", ((-say(sw)) - say(lean)))
ata(ob(ob(me, "A"), "rotation"), "x", art(((-say(sw)) * 0.8), ar))
ata(ob(ob(me, "B"), "rotation"), "x", (if ((dogru(ob(me, "wave")) && !dogru(sw))) 0.0 else art((say(sw) * 0.8), ar)))
if (dogru(ob(me, "axe"))) {
ata(ob(me, "axe"), "visible", (!!dogru(dig) && !dogru(isRock(dig))))
ata(ob(me, "pickx"), "visible", ve(!!dogru(dig)) { isRock(dig) })
if ((dogru(dig) && dogru(say(ob(ob(me, "path"), "length"))))) {
ata(ob(ob(me, "B"), "rotation"), "x", (-0.5))
}
}
return Yok
}
val stepFarmer_f = Fn { a_ -> stepFarmer(a_.al(0)) }

fun farmerOnTile(): Any? {
return es(turu(cm(occ, "get", key_f.cagir(Yay(cellOf(ob(me, "x"), ob(me, "z")))))), "number")
}
val farmerOnTile_f = Fn { a_ -> farmerOnTile() }

fun farmerShot(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var L: Any? = a0_
var yaw: Any? = (if (a1_ === Yok) 0.42 else a1_)
return snapshot(ob(farmerModel(L), "g"), yeni("Vector3", 0.0, 0.93, 0.0), 1.95, yaw, 640.0)
}
val farmerShot_f = Fn { a_ -> farmerShot(a_.al(0), a_.al(1)) }

fun isRock(a0_: Any? = Yok): Any? {
var o: Any? = a0_
return ((es(ob(o, "t"), "tas") || es(ob(o, "t"), "kaya")) || es(ob(o, "t"), "hazine"))
}
val isRock_f = Fn { a_ -> isRock(a_.al(0)) }

fun toolFor(a0_: Any? = Yok): Any? {
var m: Any? = a0_
var mk: Any? = Yok
mk = Fn f725@{ a_ -> 
var f: Any? = a_.al(0)
var k: Any? = yeni("Kit")
cal(f, k)
var g: Any? = cm(k, "build")
cm(ob(g, "position"), "set", 0.07, (-0.38), 0.0)
ata(ob(g, "rotation"), "x", 0.75)
ata(g, "visible", false)
cm(ob(m, "B"), "add", g)
return@f725 g
Yok }
ata(m, "axe", cal(mk, Fn f726@{ a_ -> 
var a: Any? = a_.al(0)
cm(a, "add", cm(G, "cyl", 0.024, 0.028, 0.86, 10.0), ob(M, "wood"), 12618320.0, 0.0, 0.0, 0.28, (Math.PI / 2.0))
cm(a, "add", cm(G, "box", 0.05, 0.28, 0.17, 0.02), ob(M, "metal"), 12831955.0, 0.0, (-0.1), 0.64)
cm(a, "add", cm(G, "box", 0.07, 0.11, 0.13, 0.02), ob(M, "metal"), 11549230.0, 0.0, 0.06, 0.64)
Yok }))
ata(m, "pickx", cal(mk, Fn f727@{ a_ -> 
var p: Any? = a_.al(0)
cm(p, "add", cm(G, "cyl", 0.024, 0.028, 0.84, 10.0), ob(M, "wood"), 12618320.0, 0.0, 0.0, 0.28, (Math.PI / 2.0))
cm(p, "add", cm(G, "tube", diz(diz(0.0, 0.34, 0.52), diz(0.0, 0.16, 0.65), diz(0.0, 0.0, 0.68), diz(0.0, (-0.18), 0.65), diz(0.0, (-0.38), 0.5)), 0.038, 16.0, 8.0), ob(M, "metal"), 11450560.0)
Yok }))
return Yok
}
val toolFor_f = Fn { a_ -> toolFor(a_.al(0)) }

fun obGap(a0_: Any? = Yok): Any? {
var o: Any? = a0_
val p728: Any? = obCenter(o)
var x: Any? = sira(p728, 0)
var z: Any? = sira(p728, 1)
val p729: Any? = obSize(o)
var w: Any? = sira(p729, 0)
var d: Any? = sira(p729, 1)
return kotlin.math.hypot(enb(0.0, (kotlin.math.abs((say(ob(me, "x")) - say(x))) - ((say(w) * say(CELL)) / 2.0))), enb(0.0, (kotlin.math.abs((say(ob(me, "z")) - say(z))) - ((say(d) * say(CELL)) / 2.0))))
}
val obGap_f = Fn { a_ -> obGap(a_.al(0)) }

fun digAt(a0_: Any? = Yok): Any? {
var o: Any? = a0_
closeSheet()
if (((!dogru(me) || dogru(fin)) || dogru(place))) {
return Yok
}
if (es(ob(o, "hp"), Yok)) {
ata(o, "hp", obNeed(o))
}
if (es(dig, o)) {
if ((!dogru(say(ob(ob(me, "path"), "length"))) && (say(obGap(o)) < 2.4))) {
if (((say(ob(me, "sw")) > 0.62) || (say(ob(me, "sw")) < 0.2))) {
ata(me, "sw", enb((say(ob(me, "sw")) % 1.0), 0.42))
}
if (((simdi() - say(veya(ob(me, "tapT")) { 0.0 })) > 110.0)) {
ata(me, "tapT", simdi())
strike(true)
}
} else {
ata(me, "hurry", 1.0)
}
return Yok
}
dig = o
ata(me, "sw", 0.1)
ata(me, "hurry", 0.0)
ata(me, "act", 0.0)
ata(me, "next", 0.0)
playSystemBeep("click")
val p730: Any? = obCenter(o)
var x: Any? = sira(p730, 0)
var z: Any? = sira(p730, 1)
if ((say(obGap(o)) > 1.15)) {
ata(me, "path", findPath(ob(me, "x"), ob(me, "z"), x, z))
} else {
ata(me, "path", diz())
}
return Yok
}
val digAt_f = Fn { a_ -> digAt(a_.al(0)) }

fun strike(a0_: Any? = Yok): Any? {
var tapped: Any? = a0_
var o: Any? = dig
if (!dogru(o)) {
return Yok
}
arttir(o, "hp", -1.0, false)
ata(o, "hitT", cm(G_performance, "now"))
val p731: Any? = obCenter(o)
var x: Any? = sira(p731, 0)
var z: Any? = sira(p731, 1)
var fx: Any? = ((say(ob(me, "x")) - say(x)) * 0.35)
var fz: Any? = ((say(ob(me, "z")) - say(z)) * 0.35)
burst(art(x, fx), art(z, fz), (if (dogru(isRock(o))) diz(11775138.0, 14209736.0, 9406592.0) else diz(14463610.0, 9266500.0, 7319106.0)), (if (dogru(tapped)) 7.0 else 5.0), 0.3)
chop(isRock(o))
haptic("nib")
if ((say(ob(o, "hp")) <= 0.0)) {
dig = null
ata(me, "idle", 0.0)
obDone(o)
}
return Yok
}
val strike_f = Fn { a_ -> strike(a_.al(0)) }

fun stepDig(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var o: Any? = dig
if (((say(cm(ob(GAME, "obstacles"), "indexOf", o)) < 0.0) || dogru(place))) {
dig = null
return null
}
val p732: Any? = obCenter(o)
var x: Any? = sira(p732, 0)
var z: Any? = sira(p732, 1)
if ((say(obGap(o)) > 2.6)) {
dig = null
toast("<b>Oraya geçemiyorum</b>Önce yolumdaki engeli kaldıralım")
return null
}
var q: Any? = (kotlin.math.atan2((say(x) - say(ob(me, "x"))), (say(z) - say(ob(me, "z")))) - say(ob(me, "ry")))
q = kotlin.math.atan2(kotlin.math.sin(say(q)), kotlin.math.cos(say(q)))
ata(me, "ry", art(ob(me, "ry"), (say(q) * enk(1.0, (say(dt) * 9.0)))))
var a: Any? = ob(me, "sw")
var b: Any? = art(a, (say(dt) * 1.05))
ata(me, "sw", (say(b) % 1.0))
if ((((say(a) < 0.6) && (say(b) >= 0.6)) && ((simdi() - say(veya(ob(me, "tapT")) { 0.0 })) > 320.0))) {
strike(false)
}
if (!dogru(dig)) {
return null
}
ata(me, "idle", 0.0)
var p: Any? = ob(me, "sw")
var k: Any? = (if ((say(p) < 0.42)) smooth(0.0, 0.42, p) else (1.0 - say(smooth(0.42, 0.6, p))))
return nes("ar", ((-0.75) - (say(k) * 1.95)), "lean", (0.24 * (1.0 - say(k))))
}
val stepDig_f = Fn { a_ -> stepDig(a_.al(0)) }

fun catGreet(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var dt: Any? = a1_
var T0: Any? = ob(uT, "value")
var d: Any? = (if (dogru(me)) kotlin.math.hypot((say(ob(a, "x")) - say(ob(me, "x"))), (say(ob(a, "z")) - say(ob(me, "z")))) else 99.0)
ata(a, "cool", enb(0.0, (say((if (es(ob(a, "cool"), Yok)) 2.0 else ob(a, "cool"))) - say(dt))))
ata(ob(ob(a, "g"), "rotation"), "order", "YXZ")
if (!dogru(ob(a, "gr"))) {
ata(ob(ob(a, "g"), "rotation"), "z", 0.0)
if (((((((((say(d) < 2.7) && (say(ob(a, "cool")) <= 0.0)) && !dogru(say(ob(ob(me, "path"), "length")))) && !dogru(dig)) && !dogru(fin)) && !dogru(place)) && !dogru(inTutorial())) && (say(ob(me, "act")) <= 0.0))) {
ata(a, "gr", "gel")
ata(a, "gt", 0.0)
ata(a, "run", 0.0)
ata(a, "wait", 0.0)
ata(a, "an", kotlin.math.atan2((say(ob(a, "x")) - say(ob(me, "x"))), (say(ob(a, "z")) - say(ob(me, "z")))))
} else {
return false
}
}
if ((((!dogru(me) || (say(ob(ob(me, "path"), "length")) > 1.0)) || dogru(fin)) || dogru(place))) {
ata(a, "gr", "")
ata(a, "cool", 4.0)
ata(a, "tx", ob(a, "x"))
ata(a, "tz", ob(a, "z"))
ata(a, "wait", 1.0)
ata(ob(ob(a, "g"), "rotation"), "z", 0.0)
ata(ob(ob(a, "g"), "rotation"), "x", 0.0)
return false
}
ata(a, "gt", art(ob(a, "gt"), dt))
var y: Any? = 0.0
var rz: Any? = 0.0
var rx: Any? = 0.0
var say: Any? = Yok
say = Fn f733@{ a_ -> 
var k: Any? = a_.al(0)
var t: Any? = a_.al(1)
if ((!dogru(ob(a, "said")) || (!es(ob(a, "said"), art(k, t))))) {
ata(a, "said", art(k, t))
catVoice(ob(a, "it"), k)
}
Yok }
var heart: Any? = Yok
heart = Fn f734@{ a_ -> 
var n: Any? = a_.al(0)
return@f734 burst(ob(a, "x"), ob(a, "z"), diz(16736134.0, 16751280.0, 16765148.0), n, 0.45)
Yok }
if (es(ob(a, "gr"), "gel")) {
var R: Any? = 0.52
var tx: Any? = art(ob(me, "x"), (kotlin.math.sin(say(ob(a, "an"))) * say(R)))
var tz: Any? = art(ob(me, "z"), (kotlin.math.cos(say(ob(a, "an"))) * say(R)))
y = (kotlin.math.abs(kotlin.math.sin((say(veya(ob(a, "ph")) { 0.0 }) * 3.6))) * 0.06)
if (dogru(walkTo(a, tx, tz, 2.4, dt))) {
ata(a, "gr", "surt")
ata(a, "gt", 0.0)
cal(say, "mrrp", bit("|", say(T0), 0.0))
}
} else {
if (es(ob(a, "gr"), "surt")) {
ata(a, "an", art(ob(a, "an"), (say(dt) * 1.55)))
var w: Any? = (0.46 + (kotlin.math.sin((say(ob(a, "gt")) * 3.1)) * 0.05))
ata(a, "x", art(ob(me, "x"), (kotlin.math.sin(say(ob(a, "an"))) * say(w))))
ata(a, "z", art(ob(me, "z"), (kotlin.math.cos(say(ob(a, "an"))) * say(w))))
ata(a, "ry", art(ob(a, "an"), (Math.PI / 2.0)))
ata(a, "ph", art(veya(ob(a, "ph")) { 0.0 }, (say(dt) * 2.0)))
rz = (0.2 + (kotlin.math.sin((say(ob(a, "gt")) * 3.1)) * 0.12))
y = (kotlin.math.abs(kotlin.math.sin((say(ob(a, "gt")) * 7.0))) * 0.02)
if (((say(ob(a, "gt")) > 1.4) && !dogru(ob(a, "h1")))) {
ata(a, "h1", 1.0)
cal(heart, 7.0)
}
if (((say(ob(a, "gt")) > 2.6) && !dogru(ob(a, "h2")))) {
ata(a, "h2", 1.0)
cal(say, "miyav", (1.0 + bit("|", say(T0), 0.0)))
}
if ((say(ob(a, "gt")) > 4.6)) {
ata(a, "gr", "yat")
ata(a, "gt", 0.0)
ata(a, "h1", ata(a, "h2", 0.0))
ata(a, "ry", art(art(kotlin.math.atan2((say(ob(cam, "x")) - say(ob(me, "x"))), 1.0), ob(cam, "yaw")), 1.3))
var q: Any? = art(ob(cam, "yaw"), 0.75)
ata(a, "px", art(ob(me, "x"), (kotlin.math.sin(say(q)) * 1.02)))
ata(a, "pz", art(ob(me, "z"), (kotlin.math.cos(say(q)) * 1.02)))
}
} else {
var p: Any? = ob(a, "gt")
var in1: Any? = smooth(0.0, 0.7, p)
var out: Any? = (1.0 - say(smooth(5.2, 5.8, p)))
var k: Any? = (say(in1) * say(out))
ata(a, "x", lerp(ob(a, "x"), ob(a, "px"), enk(1.0, (say(dt) * 5.0))))
ata(a, "z", lerp(ob(a, "z"), ob(a, "pz"), enk(1.0, (say(dt) * 5.0))))
rz = (say(k) * (Math.PI + (kotlin.math.sin((say(p) * 2.7)) * 0.85)))
y = ((say(k) * 0.47) + ((kotlin.math.abs(kotlin.math.sin((say(p) * 2.7))) * 0.03) * say(k)))
rx = ((say(k) * kotlin.math.sin((say(p) * 5.4))) * 0.06)
if (((say(p) > 0.8) && !dogru(ob(a, "h1")))) {
ata(a, "h1", 1.0)
cal(say, "mrrp", (5.0 + bit("|", say(T0), 0.0)))
cal(heart, 8.0)
}
if (((say(p) > 3.0) && !dogru(ob(a, "h2")))) {
ata(a, "h2", 1.0)
cal(say, "miyav", (9.0 + bit("|", say(T0), 0.0)))
cal(heart, 6.0)
}
if ((say(p) > 5.8)) {
ata(a, "gr", "")
ata(a, "h1", ata(a, "h2", 0.0))
ata(a, "cool", (14.0 + (rastgele() * 12.0)))
ata(a, "tx", ob(a, "x"))
ata(a, "tz", ob(a, "z"))
ata(a, "wait", 1.5)
catMet(ob(a, "it"))
}
}
}
cm(ob(ob(a, "g"), "position"), "set", ob(a, "x"), y, ob(a, "z"))
cm(ob(ob(a, "g"), "rotation"), "set", rx, ob(a, "ry"), rz, "YXZ")
return true
}
val catGreet_f = Fn { a_ -> catGreet(a_.al(0), a_.al(1)) }

fun chest(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var cx: Any? = a0_
var cz: Any? = a1_
if (dogru(box)) {
cm(scene, "remove", ob(box, "g"))
}
val p735: Any? = center(cx, cz, 1.0, 1.0)
var x: Any? = sira(p735, 0)
var z: Any? = sira(p735, 1)
var g: Any? = yeni("Group")
var k: Any? = yeni("Kit")
var l: Any? = yeni("Kit")
var D: Any? = 0.37
var cur: Any? = Yok
cur = Fn f736@{ a_ -> 
var a: Any? = a_.al(0)
var s: Any? = yeni("Shape")
cm(s, "moveTo", (-say(D)), 0.0)
cm(s, "lineTo", D, 0.0)
cm(s, "absarc", 0.0, 0.0, D, 0.0, Math.PI)
return@f736 s
Yok }
cm(k, "add", cm(G, "blob", 0.72, 0.04, 26.0), ob(M, "soil"), 8015404.0, 0.0, 0.02, 0.0, 0.0, 0.0, 0.0, 1.0, 0.3, 1.0)
cm(k, "add", cm(G, "box", 1.1, 0.5, (say(D) * 2.0), 0.05), ob(M, "wood"), 9064998.0, 0.0, 0.33, 0.0)
d737@ for (e737 in yinele(diz((-0.48), 0.0, 0.48))) {
var s: Any? = e737
cm(k, "add", cm(G, "box", 0.1, 0.53, ((say(D) * 2.0) + 0.04), 0.02), ob(M, "metal"), 14262314.0, s, 0.33, 0.0)
}
run {
var i: Any? = 0.0
d738@ while ((say(i) < 46.0)) {
var a: Any? = (say(i) * 2.4)
var r: Any? = kotlin.math.sqrt((say(i) / 46.0))
cm(k, "add", yeni("CylinderGeometry", 0.075, 0.075, 0.022, 16.0), ob(M, "gold"), 16764746.0, ((kotlin.math.cos(say(a)) * say(r)) * 0.44), (0.6 + ((1.0 - say(r)) * 0.12)), ((kotlin.math.sin(say(a)) * say(r)) * 0.27), (kotlin.math.sin((say(i) * 7.0)) * 0.5), 0.0, (kotlin.math.cos((say(i) * 5.0)) * 0.5))
i = say(i) + 1.0
}
}
var lid: Any? = yeni("ExtrudeGeometry", cal(cur), nes("depth", 1.1, "bevelEnabled", false, "curveSegments", 18.0))
cm(lid, "rotateY", (Math.PI / 2.0))
cm(lid, "translate", (-0.55), 0.0, 0.0)
cm(l, "add", lid, ob(M, "wood"), 10116910.0, 0.0, 0.0, D)
d739@ for (e739 in yinele(diz((-0.48), 0.0, 0.48))) {
var s: Any? = e739
var b: Any? = yeni("TorusGeometry", art(D, 0.01), 0.03, 8.0, 20.0, Math.PI)
cm(b, "rotateY", (Math.PI / 2.0))
cm(l, "add", b, ob(M, "metal"), 14262314.0, s, 0.0, D)
}
cm(l, "add", cm(G, "box", 0.18, 0.2, 0.06, 0.02), ob(M, "gold"), 16764746.0, 0.0, (-0.02), ((say(D) * 2.0) + 0.02))
var L: Any? = cm(l, "build")
cm(ob(L, "position"), "set", 0.0, 0.59, (-say(D)))
cm(g, "add", cm(k, "build"), L)
cm(ob(g, "position"), "set", x, 0.0, z)
ata(ob(g, "rotation"), "y", ob(cam, "yaw"))
cm(scene, "add", g)
box = nes("g", g, "L", L, "t", 0.0)
burst(x, z, diz(16766287.0, 16774084.0, 16757504.0), 26.0, 0.5)
return Yok
}
val chest_f = Fn { a_ -> chest(a_.al(0), a_.al(1)) }

fun stepChest(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
if (!dogru(box)) {
return Yok
}
ata(box, "t", art(ob(box, "t"), dt))
var t: Any? = ob(box, "t")
var p: Any? = enk(1.0, (say(t) / 0.5))
var q: Any? = clamp(((say(t) - 0.45) / 0.5), 0.0, 1.0)
cm(ob(ob(box, "g"), "scale"), "setScalar", (if ((say(t) > 13.0)) enb(0.001, (1.0 - ((say(t) - 13.0) * 2.0))) else (say(p) * (1.0 + (0.25 * kotlin.math.sin((say(p) * Math.PI)))))))
ata(ob(ob(box, "L"), "rotation"), "x", ((-1.9) * (1.0 - us((1.0 - say(q)), 3.0))))
if ((say(t) > 13.5)) {
cm(scene, "remove", ob(box, "g"))
box = null
}
return Yok
}
val stepChest_f = Fn { a_ -> stepChest(a_.al(0)) }

fun cartShot(): Any? {
var g: Any? = cm(cart, "clone", true)
cm(ob(g, "position"), "set", 0.0, 0.0, 0.0)
cm(ob(g, "rotation"), "set", 0.0, 0.0, 0.0)
ata(g, "visible", true)
cm(g, "traverse", Fn f740@{ a_ -> 
var o: Any? = a_.al(0)
ata(o, "visible", true)
Yok })
var b: Any? = cm(yeni("Box3"), "setFromObject", g)
var c: Any? = cm(b, "getCenter", yeni("Vector3"))
cm(ob(g, "position"), "set", (-say(ob(c, "x"))), 0.0, (-say(ob(c, "z"))))
return snapshot(g, yeni("Vector3", 0.0, ob(c, "y"), 0.0), (say(cm(cm(b, "getSize", yeni("Vector3")), "length")) * 0.84), 0.5, 560.0)
}
val cartShot_f = Fn { a_ -> cartShot() }

fun catShot(a0_: Any? = Yok): Any? {
var c: Any? = a0_
return snapshot(actorModel(c), yeni("Vector3", 0.0, 0.43, 0.05), 1.02, 0.62, 420.0)
}
val catShot_f = Fn { a_ -> catShot(a_.al(0)) }

fun recoat(): Any? {
d741@ for (e741 in yinele(actors)) {
var a: Any? = e741
if (es(cm(ob(a, "t"), "slice", 0.0, 3.0), "cat")) {
cm(scene, "remove", ob(a, "g"))
var q: Any? = catKey(ob(a, "it"))
ata(a, "k", art(art(ob(ob(a, "it"), "id"), q), 0.0))
ata(a, "t", q)
ata(a, "g", actorModel(q))
cm(scene, "add", ob(a, "g"))
}
}
return Yok
}
val recoat_f = Fn { a_ -> recoat() }

fun catA(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return cm(actors, "find", Fn f742@{ a_ -> 
var a: Any? = a_.al(0)
return@f742 (es(ob(a, "it"), it) && es(cm(ob(a, "t"), "slice", 0.0, 3.0), "cat"))
Yok })
}
val catA_f = Fn { a_ -> catA(a_.al(0)) }

fun catHappy(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var a: Any? = catA(it)
if (dogru(a)) {
ata(a, "wait", 2.5)
burst(ob(a, "x"), ob(a, "z"), diz(16736134.0, 16751280.0, 16765148.0), 12.0, 0.2)
}
return Yok
}
val catHappy_f = Fn { a_ -> catHappy(a_.al(0)) }

fun callCat(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var a: Any? = catA(it)
if ((!dogru(a) || !dogru(me))) {
return Yok
}
ata(a, "tx", art(ob(me, "x"), (kotlin.math.sin(say(art(ob(me, "ry"), 0.5))) * 1.1)))
ata(a, "tz", art(ob(me, "z"), (kotlin.math.cos(say(art(ob(me, "ry"), 0.5))) * 1.1)))
ata(a, "wait", 0.0)
ata(a, "run", 1.0)
if ((kotlin.math.hypot((say(ob(a, "x")) - say(ob(me, "x"))), (say(ob(a, "z")) - say(ob(me, "z")))) > 9.0)) {
ata(a, "x", art(ob(me, "x"), ((say(ob(a, "x")) - say(ob(me, "x"))) * 0.3)))
ata(a, "z", art(ob(me, "z"), ((say(ob(a, "z")) - say(ob(me, "z"))) * 0.3)))
}
flyTo(ob(me, "x"), ob(me, "z"), (if (kiyas("<", W, H)) 15.0 else 12.0))
return Yok
}
val callCat_f = Fn { a_ -> callCat(a_.al(0)) }

fun staffModel(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var k: Any? = yeni("Kit")
person(k, nes(Yay(ob(ob(ob(STAFF, id), r), "o")), null, "work", 1.0))
return cm(k, "build")
}
val staffModel_f = Fn { a_ -> staffModel(a_.al(0), a_.al(1)) }

fun staffShot(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
return snapshot(staffModel(id, r), yeni("Vector3", 0.0, 1.34, 0.0), 0.8, 0.35, 200.0)
}
val staffShot_f = Fn { a_ -> staffShot(a_.al(0), a_.al(1)) }

fun haul(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var s: Any? = ob(staffG, (yaz(id) + "t"))
if (dogru(s)) {
ata(s, "load", 1.0)
}
return Yok
}
val haul_f = Fn { a_ -> haul(a_.al(0)) }

fun stepStaff(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
d743@ for (e743 in anahtarlar(STAFF)) {
var id: Any? = e743
d744@ for (e744 in yinele(diz("t", "p"))) {
var r: Any? = e744
var d: Any? = ob(ob(GAME, "producers"), id)
var o: Any? = ob(objs, id)
var n: Any? = art(id, r)
var s: Any? = ob(staffG, n)
if (((((!dogru(d) || !dogru(ob(d, "staff"))) || !dogru(ob(ob(d, "staff"), r))) || !dogru(o)) || es(ob(o, "x"), Yok))) {
if (dogru(s)) {
ata(ob(s, "g"), "visible", false)
}
continue@d744
}
var p: Any? = posOf(id)
val p745: Any? = rot(id, ob(p, "r"))
var w: Any? = sira(p745, 0)
var h: Any? = sira(p745, 1)
var dep: Any? = (((say((if (dogru((say(ob(p, "r")) % 2.0))) w else h)) * say(CELL)) / 2.0) + 0.75)
var a: Any? = ob(ob(ob(o, "g"), "rotation"), "y")
var sd: Any? = (if (es(r, "t")) 1.35 else (-1.35))
var fx: Any? = art(art(ob(o, "x"), (kotlin.math.sin(say(a)) * say(dep))), (kotlin.math.cos(say(a)) * say(sd)))
var fz: Any? = (say(art(ob(o, "z"), (kotlin.math.cos(say(a)) * say(dep)))) - (kotlin.math.sin(say(a)) * say(sd)))
var sig: Any? = ((((yaz(ob(o, "x")) + ",") + yaz(ob(o, "z"))) + ",") + yaz(ob(p, "r")))
if (!dogru(s)) {
s = ata(staffG, n, nes("g", yeni("Group"), "path", diz(), "ph", 0.0, "ry", a))
cm(ob(s, "g"), "add", staffModel(id, r))
cm(ob(ob(s, "g"), "scale"), "setScalar", 1.05)
if (es(r, "t")) {
var k: Any? = yeni("Kit")
crate(k, 0.0, 0.7, 0.5, 0.0, ob(GOODS_C, id), 0.62)
ata(s, "box", cm(k, "build"))
cm(ob(s, "g"), "add", ob(s, "box"))
}
cm(scene, "add", ob(s, "g"))
}
if ((!es(ob(s, "sig"), sig))) {
ata(s, "sig", sig)
ata(s, "x", fx)
ata(s, "z", fz)
ata(s, "ry", a)
ata(s, "path", diz())
ata(s, "go", 0.0)
}
ata(ob(s, "g"), "visible", true)
var y: Any? = 0.0
var lean: Any? = 0.0
var turn: Any? = Yok
turn = Fn f746@{ a_ -> 
var t: Any? = a_.al(0)
var q: Any? = (say(t) - say(ob(s, "ry")))
q = kotlin.math.atan2(kotlin.math.sin(say(q)), kotlin.math.cos(say(q)))
ata(s, "ry", art(ob(s, "ry"), (say(q) * enk(1.0, (say(dt) * 6.0)))))
Yok }
if (es(r, "p")) {
var busy: Any? = ve(ob(d, "auto")) { (say(ob(d, "produceEnd")) > 0.0) }
cal(turn, (if (dogru(busy)) art(a, Math.PI) else a))
if (dogru(busy)) {
lean = (kotlin.math.abs(kotlin.math.sin(say(art((say(ob(uT, "value")) * 4.0), ob(o, "x"))))) * 0.22)
y = (kotlin.math.abs(kotlin.math.sin(say(art((say(ob(uT, "value")) * 4.0), ob(o, "x"))))) * 0.03)
}
} else {
if (dogru(say(ob(ob(s, "path"), "length")))) {
val p747: Any? = ob(ob(s, "path"), 0.0)
var x: Any? = sira(p747, 0)
var z: Any? = sira(p747, 1)
if (dogru(walkTo(s, x, z, (4.4 * (1.0 + (0.1 * say(getSkillLevel("staff_speed"))))), dt))) {
cm(ob(s, "path"), "shift")
}
y = (kotlin.math.abs(kotlin.math.sin((say(ob(s, "ph")) * 2.6))) * 0.09)
if (!dogru(say(ob(ob(s, "path"), "length")))) {
if (es(ob(s, "go"), 1.0)) {
ata(s, "go", 2.0)
ata(s, "path", findPath(ob(s, "x"), ob(s, "z"), fx, fz))
cm(ob(s, "path"), "push", diz(fx, fz))
} else {
ata(s, "go", 0.0)
}
}
} else {
cal(turn, a)
if (((dogru(ob(s, "load")) && dogru(ob(d, "autoCollect"))) && !dogru(place))) {
ata(s, "load", 0.0)
ata(s, "go", 1.0)
var q: Any? = ob(objs, "house")
ata(s, "path", findPath(ob(s, "x"), ob(s, "z"), ob(q, "x"), art(ob(q, "z"), 3.6)))
if (!dogru(say(ob(ob(s, "path"), "length")))) {
ata(s, "go", 0.0)
}
}
}
}
if (dogru(ob(s, "box"))) {
ata(ob(s, "box"), "visible", veya(es(ob(s, "go"), 1.0)) { ve(!dogru(ob(s, "go"))) { ob(d, "autoCollect") } })
}
cm(ob(ob(s, "g"), "position"), "set", ob(s, "x"), art(0.05, y), ob(s, "z"))
cm(ob(ob(s, "g"), "rotation"), "set", lean, ob(s, "ry"), 0.0, "YXZ")
}
}
return Yok
}
val stepStaff_f = Fn { a_ -> stepStaff(a_.al(0)) }
