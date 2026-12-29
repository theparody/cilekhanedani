// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

fun makeGrass(): Any? {
var list: Any? = diz()
run {
var b: Any? = 0.0
d205@ while ((say(b) < 6.0)) {
var g: Any? = yeni("PlaneGeometry", 1.0, 1.0, 1.0, 2.0)
var p: Any? = ob(ob(g, "attributes"), "position")
var a: Any? = (say(rnd()) * 6.28)
var h: Any? = rr(0.2, 0.42)
var bend: Any? = rr(0.05, 0.2)
var w: Any? = rr(0.02, 0.035)
var ox: Any? = rr((-0.2), 0.2)
var oz: Any? = rr((-0.2), 0.2)
var col: Any? = yeni("Float32Array", (say(ob(p, "count")) * 3.0))
run {
var i: Any? = 0.0
d206@ while (kiyas("<", i, ob(p, "count"))) {
var t: Any? = art(cm(p, "getY", i), 0.5)
var s: Any? = (((say(cm(p, "getX", i)) * 2.0) * say(w)) * (1.0 - (say(t) * 0.92)))
var k: Any? = ((say(t) * say(t)) * say(bend))
cm(p, "setXYZ", i, (say(art(ox, (kotlin.math.cos(say(a)) * say(s)))) - (kotlin.math.sin(say(a)) * say(k))), (say(t) * say(h)), art(art(oz, (kotlin.math.sin(say(a)) * say(s))), (kotlin.math.cos(say(a)) * say(k))))
cm(ob(ob(g, "attributes"), "normal"), "setXYZ", i, 0.0, 1.0, 0.0)
var c: Any? = (0.55 + (say(t) * 0.75))
cm(col, "set", diz(c, c, c), (say(i) * 3.0))
i = say(i) + 1.0
}
}
cm(g, "setAttribute", "color", yeni("BufferAttribute", col, 3.0))
cm(list, "push", g)
b = say(b) + 1.0
}
}
var n: Any? = 12000.0
tufts = inst(mergeVC(list), ob(M, "blade"), n, false)
run {
var i: Any? = 0.0
d207@ while (kiyas("<", i, n)) {
var x: Any? = rr((-39.0), 39.0)
var z: Any? = rr((-39.0), 39.0)
cm(tuftData, "push", diz(x, z, (say(rnd()) * 6.3), rr(0.6, 1.25), hillH(x, z)))
cm(tufts, "setColorAt", i, cm(C(0.0), "setRGB", rr(0.13, 0.24), rr(0.25, 0.36), rr(0.03, 0.07)))
i = say(i) + 1.0
}
}
var fk: Any? = yeni("Kit")
cm(fk, "add", cm(G, "cyl", 0.012, 0.015, 0.34, 5.0), ob(M, "weed"), 6068796.0, 0.0, 0.17, 0.0)
run {
var p: Any? = 0.0
d208@ while ((say(p) < 6.0)) {
cm(fk, "add", leafBlade(0.12, 0.04, 0.2, 2.0, 2.0, 0.03), ob(M, "weed"), 16777215.0, 0.0, 0.34, 0.0, 0.0, (say(p) * 1.047))
p = say(p) + 1.0
}
}
cm(fk, "add", cm(G, "sph", 0.035, 8.0), ob(M, "weed"), 16762928.0, 0.0, 0.355, 0.0)
var fg: Any? = cm(fk, "geo", ob(M, "weed"))
run {
var i: Any? = 0.0
d209@ while (kiyas("<", i, ob(ob(ob(fg, "attributes"), "normal"), "count"))) {
cm(ob(ob(fg, "attributes"), "normal"), "setXYZ", i, 0.0, 1.0, 0.0)
i = say(i) + 1.0
}
}
flowers = inst(fg, ob(M, "blade2"), 500.0, false)
run {
var i: Any? = 0.0
d210@ while ((say(i) < 500.0)) {
var cx: Any? = rr((-37.0), 37.0)
var cz: Any? = rr((-37.0), 37.0)
cm(flowerData, "push", diz(cx, cz, (say(rnd()) * 6.0), rr(0.8, 1.4), hillH(cx, cz)))
cm(flowers, "setColorAt", i, C(ob(diz(16777215.0, 16769658.0, 16757708.0, 16777215.0, 13219583.0), (say(i) % 5.0))))
i = say(i) + 1.0
}
}
return Yok
}
val makeGrass_f = Fn { a_ -> makeGrass() }

fun plantGeo(): Any? {
var leaves: Any? = diz()
var stems: Any? = diz()
run {
var i: Any? = 0.0
d211@ while ((say(i) < 9.0)) {
var a: Any? = art((say(i) * 2.4), rr((-0.2), 0.2))
var t: Any? = (say(i) / 9.0)
var R: Any? = lerp(0.13, 0.36, t)
var h: Any? = art(lerp(0.42, 0.2, t), rr((-0.03), 0.03))
var c: Any? = kotlin.math.cos(say(a))
var s: Any? = kotlin.math.sin(say(a))
cm(stems, "push", paintGeo(yeni("TubeGeometry", yeni("QuadraticBezierCurve3", yeni("Vector3", 0.0, 0.0, 0.0), yeni("Vector3", ((say(c) * say(R)) * 0.35), (say(h) * 0.95), ((say(s) * say(R)) * 0.35)), yeni("Vector3", (say(c) * say(R)), h, (say(s) * say(R)))), 3.0, 0.01, 3.0), 8038474.0))
d212@ for (e212 in yinele(diz((-1.15), 0.0, 1.15))) {
var f: Any? = e212
var g: Any? = leafBlade((if (dogru(f)) 0.19 else 0.22), 0.1, (-0.45), 4.0, 2.0, 0.05)
cm(g, "rotateY", art(((Math.PI / 2.0) - say(a)), f))
cm(g, "translate", (say(c) * say(R)), h, (say(s) * say(R)))
cm(leaves, "push", paintGeo(g, cm(C(16777215.0), "multiplyScalar", (say(lerp(1.12, 0.72, t)) * say(rr(0.92, 1.08))))))
}
i = say(i) + 1.0
}
}
var L: Any? = mergeVC(leaves)
var p: Any? = ob(ob(L, "attributes"), "position")
var n: Any? = ob(ob(L, "attributes"), "normal")
run {
var i: Any? = 0.0
d213@ while (kiyas("<", i, ob(p, "count"))) {
cm(cm(cm(_v, "set", (say(cm(p, "getX", i)) * 1.4), 0.5, (say(cm(p, "getZ", i)) * 1.4)), "normalize"), "multiplyScalar", 0.6)
ata(_v, "x", art(ob(_v, "x"), ((say(cm(n, "getX", i)) * 0.4) * isaret(say(veya(cm(n, "getY", i)) { 1.0 })))))
ata(_v, "y", art(ob(_v, "y"), (kotlin.math.abs(say(cm(n, "getY", i))) * 0.4)))
ata(_v, "z", art(ob(_v, "z"), ((say(cm(n, "getZ", i)) * 0.4) * isaret(say(veya(cm(n, "getY", i)) { 1.0 })))))
cm(_v, "normalize")
cm(n, "setXYZ", i, ob(_v, "x"), ob(_v, "y"), ob(_v, "z"))
i = say(i) + 1.0
}
}
return nes("L", L, "S", mergeVC(stems))
}
val plantGeo_f = Fn { a_ -> plantGeo() }

fun makeFields(): Any? {
var g: Any? = yeni("PlaneGeometry", 1.94, 1.94, 28.0, 14.0)
cm(g, "rotateX", ((-Math.PI) / 2.0))
var p: Any? = ob(ob(g, "attributes"), "position")
run {
var i: Any? = 0.0
d214@ while (kiyas("<", i, ob(p, "count"))) {
var x: Any? = cm(p, "getX", i)
var z: Any? = cm(p, "getZ", i)
var e: Any? = smooth(0.97, 0.84, enb(kotlin.math.abs(say(x)), kotlin.math.abs(say(z))))
var r: Any? = (kotlin.math.exp((-us((say(art(x, 0.48)) / 0.25), 2.0))) + kotlin.math.exp((-us(((say(x) - 0.48) / 0.25), 2.0))))
cm(p, "setXYZ", i, art(x, ((1.0 - say(e)) * say(rr((-0.03), 0.03)))), ((say(e) * say(art((0.05 + (say(r) * 0.17)), rr((-0.012), 0.012)))) - ((1.0 - say(e)) * 0.02)), art(z, ((1.0 - say(e)) * say(rr((-0.03), 0.03)))))
i = say(i) + 1.0
}
}
cm(g, "computeVertexNormals")
boxUV(g, 0.55)
ata(F, "bed", inst(paintGeo(g, 16777215.0), ob(M, "soil"), art(MAX_TILES, 4.0), false))
val p215: Any? = plantGeo()
var L: Any? = ob(p215, "L")
var S: Any? = ob(p215, "S")
ata(F, "leaf", inst(L, ob(M, "leaf"), (say(MAX_TILES) * 4.0), true))
ata(F, "stem", inst(S, ob(M, "weed"), (say(MAX_TILES) * 4.0), false))
var bl: Any? = diz()
var cl: Any? = diz()
run {
var i: Any? = 0.0
d216@ while ((say(i) < 6.0)) {
var a: Any? = ((say(i) * 1.05) + 0.3)
var r: Any? = rr(0.27, 0.36)
var y: Any? = rr(0.09, 0.17)
var s: Any? = rr(0.085, 0.11)
var b: Any? = cm(G, "lathe0", diz(diz(0.001, (-1.0)), diz(0.3, (-0.88)), diz(0.62, (-0.42)), diz(0.8, 0.1), diz(0.74, 0.5), diz(0.4, 0.74), diz(0.001, 0.77)), 8.0)
var e: Any? = yeni("Euler", rr((-0.4), 0.4), a, rr((-0.5), 0.5))
cm(b, "scale", s, s, s)
cm(b, "rotateX", ob(e, "x"))
cm(b, "rotateZ", ob(e, "z"))
cm(b, "translate", (kotlin.math.cos(say(a)) * say(r)), y, (kotlin.math.sin(say(a)) * say(r)))
cm(bl, "push", paintGeo(b, 16777215.0))
run {
var q: Any? = 0.0
d217@ while ((say(q) < 5.0)) {
var l: Any? = leafBlade(0.6, 0.2, 0.35, 2.0, 1.0, 0.1)
cm(l, "rotateY", (say(q) * 1.257))
cm(l, "translate", 0.0, 0.74, 0.0)
cm(l, "scale", s, s, s)
cm(l, "rotateX", ob(e, "x"))
cm(l, "rotateZ", ob(e, "z"))
cm(l, "translate", (kotlin.math.cos(say(a)) * say(r)), y, (kotlin.math.sin(say(a)) * say(r)))
cm(cl, "push", paintGeo(l, 5940022.0))
q = say(q) + 1.0
}
}
i = say(i) + 1.0
}
}
var BG: Any? = mergeVC(bl)
ata(F, "berry", inst(BG, ob(M, "berry"), (say(MAX_TILES) * 4.0), true))
d218@ for (e218 in yinele(KN)) {
var k: Any? = e218
ata(F, ("b_" + yaz(k)), inst(BG, ob(M, ("b_" + yaz(k))), (say(MAX_TILES) * 4.0), true))
}
ata(F, "calyx", inst(mergeVC(cl), ob(M, "weed"), (say(MAX_TILES) * 4.0), false))
var w: Any? = yeni("Kit")
run {
var i: Any? = 0.0
d219@ while ((say(i) < 13.0)) {
var a: Any? = (say(i) * 2.4)
cm(w, "add", leafBlade(rr(0.3, 0.55), rr(0.03, 0.06), rr(0.1, 0.4), 4.0, 2.0, 0.02), ob(M, "weed"), ob(diz(7313972.0, 5735723.0, 8889661.0), (say(i) % 3.0)), 0.0, 0.0, 0.0, (-say(rr(0.5, 1.35))), a)
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d220@ while ((say(i) < 3.0)) {
var x: Any? = rr((-0.14), 0.14)
var z: Any? = rr((-0.14), 0.14)
var h: Any? = rr(0.4, 0.6)
cm(w, "add", cm(G, "cyl", 0.012, 0.016, h, 5.0), ob(M, "weed"), 7309882.0, x, (say(h) / 2.0), z)
cm(w, "add", cm(G, "sph", 0.05, 9.0), ob(M, "weed"), 15124554.0, x, h, z, 0.0, 0.0, 0.0, 1.0, 0.7, 1.0)
i = say(i) + 1.0
}
}
ata(F, "weed", inst(cm(w, "geo", ob(M, "weed")), ob(M, "weed"), (say(MAX_TILES) * 4.0), true))
var sp: Any? = diz()
run {
var i: Any? = 0.0
d221@ while ((say(i) <= 16.0)) {
cm(sp, "push", diz((kotlin.math.sin((say(i) * 0.7)) * 0.16), (0.09 + (if ((say(i) > 13.0)) ((say(i) - 13.0) * 0.08) else 0.0)), ((-0.75) + (say(i) * 0.09))))
i = say(i) + 1.0
}
}
var sg: Any? = Yok
sg = yeni("TubeGeometry", yeni("CatmullRomCurve3", cm(sp, "map", Fn f222@{ a_ -> 
var q: Any? = a_.al(0)
return@f222 yeni("Vector3", Yay(q))
Yok })), 70.0, 0.075, 12.0)
var su: Any? = ob(ob(sg, "attributes"), "uv")
var spp: Any? = ob(ob(sg, "attributes"), "position")
var sc: Any? = yeni("Float32Array", (say(ob(su, "count")) * 3.0))
var cur: Any? = Yok
cur = yeni("CatmullRomCurve3", cm(sp, "map", Fn f223@{ a_ -> 
var q: Any? = a_.al(0)
return@f223 yeni("Vector3", Yay(q))
Yok }))
run {
var i: Any? = 0.0
d224@ while (kiyas("<", i, ob(su, "count"))) {
var u: Any? = cm(su, "getX", i)
var f: Any? = ((enk(1.0, (say(u) * 4.0)) * 0.9) + 0.1)
var c: Any? = cm(cur, "getPointAt", clamp(u, 0.0, 1.0))
cm(spp, "setXYZ", i, art(ob(c, "x"), ((say(cm(spp, "getX", i)) - say(ob(c, "x"))) * say(f))), art(ob(c, "y"), ((say(cm(spp, "getY", i)) - say(ob(c, "y"))) * say(f))), art(ob(c, "z"), ((say(cm(spp, "getZ", i)) - say(ob(c, "z"))) * say(f))))
var q: Any? = (if ((kotlin.math.sin((say(u) * 60.0)) > 0.1)) C(7311148.0) else C(3952412.0))
cm(sc, "set", diz(ob(q, "r"), ob(q, "g"), ob(q, "b")), (say(i) * 3.0))
i = say(i) + 1.0
}
}
cm(sg, "setAttribute", "color", yeni("BufferAttribute", sc, 3.0))
cm(sg, "computeVertexNormals")
var sk: Any? = yeni("Kit")
var h: Any? = ob(sp, 16.0)
cm(sk, "add", sg, ob(M, "snake"), 0.0)
cm(sk, "add", cm(G, "sph", 0.115, 20.0), ob(M, "snake"), 7311148.0, ob(h, 0.0), art(ob(h, 1.0), 0.01), art(ob(h, 2.0), 0.06), 0.0, 0.0, 0.0, 0.9, 0.7, 1.25)
d225@ for (e225 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e225
cm(sk, "add", cm(G, "sph", 0.024, 8.0), ob(M, "snake"), 1118481.0, art(ob(h, 0.0), (say(s) * 0.07)), art(ob(h, 1.0), 0.05), art(ob(h, 2.0), 0.12))
}
cm(sk, "add", cm(G, "box", 0.014, 0.008, 0.16, 0.003), ob(M, "snake"), 13840175.0, ob(h, 0.0), (say(ob(h, 1.0)) - 0.01), art(ob(h, 2.0), 0.26))
ata(F, "snake", inst(cm(sk, "geo", ob(M, "snake")), ob(M, "snake"), MAX_TILES, true))
var lk: Any? = yeni("Kit")
var GR: Any? = 7319092.0
cm(lk, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.05, 0.12), diz(0.13, 0.4), diz(0.11, 0.62), diz(0.14, 0.76), diz(0.09, 0.9), diz(0.001, 0.97)), 18.0), ob(M, "paint"), GR, 0.0, 0.15, (-0.35), (Math.PI / 2.0))
cm(lk, "add", cm(G, "tube", diz(diz(0.0, 0.13, (-0.3)), diz(0.06, 0.1, (-0.55)), diz((-0.05), 0.07, (-0.8)), diz(0.06, 0.05, (-1.0))), 0.04, 16.0), ob(M, "paint"), GR)
d226@ for (e226 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e226
cm(lk, "add", cm(G, "sph", 0.04, 12.0), ob(M, "paint"), 16769154.0, (say(s) * 0.085), 0.24, 0.42)
cm(lk, "add", cm(G, "sph", 0.022, 8.0), ob(M, "paint"), 1118481.0, (say(s) * 0.105), 0.25, 0.445)
d227@ for (e227 in yinele(diz((-0.02), 0.3))) {
var z: Any? = e227
cm(lk, "add", cm(G, "tube", diz(diz((say(s) * 0.08), 0.13, z), diz((say(s) * 0.22), 0.17, art(z, 0.04)), diz((say(s) * 0.27), 0.02, art(z, 0.1))), 0.028, 8.0, 7.0), ob(M, "paint"), 6133289.0)
}
}
run {
var i: Any? = 0.0
d228@ while ((say(i) < 6.0)) {
cm(lk, "add", cm(G, "sph", 0.03, 8.0), ob(M, "paint"), 12048730.0, 0.0, (0.25 + (kotlin.math.sin(((say(i) / 5.0) * 3.0)) * 0.03)), ((-0.15) + (say(i) * 0.1)))
i = say(i) + 1.0
}
}
ata(F, "lizard", inst(cm(lk, "geo", ob(M, "paint")), ob(M, "paint"), MAX_TILES, true))
var mk: Any? = yeni("Kit")
cm(mk, "add", cm(G, "cap", 0.045, 0.3, 12.0), ob(M, "paint"), 4866104.0, 0.0, 0.0, (-0.1), 1.25)
cm(mk, "add", cm(G, "sph", 0.075, 14.0), ob(M, "paint"), 3814446.0, 0.0, 0.05, 0.1)
cm(mk, "add", cm(G, "sph", 0.055, 12.0), ob(M, "paint"), 2827810.0, 0.0, 0.05, 0.2)
d229@ for (e229 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e229
cm(mk, "add", cm(G, "sph", 0.028, 10.0), ob(M, "paint"), 11545130.0, (say(s) * 0.035), 0.07, 0.235)
cm(mk, "add", leafBlade(0.42, 0.075, 0.02, 5.0, 2.0, 0.06), ob(M, "paint"), 14674414.0, (say(s) * 0.03), 0.11, 0.06, 0.0, (say(s) * 1.9))
run {
var i: Any? = 0.0
d230@ while ((say(i) < 3.0)) {
cm(mk, "add", cm(G, "tube", diz(diz((say(s) * 0.03), 0.02, (0.06 + (say(i) * 0.03))), diz((say(s) * 0.16), 0.06, ((0.03 + (say(i) * 0.1)) - 0.1)), diz((say(s) * 0.2), (-0.2), ((say(i) * 0.14) - 0.14))), 0.008, 7.0, 4.0), ob(M, "paint"), 2827810.0)
i = say(i) + 1.0
}
}
}
cm(mk, "add", cm(G, "cyl", 0.004, 0.008, 0.2, 6.0), ob(M, "paint"), 2827810.0, 0.0, (-0.02), 0.3, (-0.95))
ata(F, "mosquito", inst(cm(mk, "geo", ob(M, "paint")), ob(M, "paint"), MAX_TILES, true))
return Yok
}
val makeFields_f = Fn { a_ -> makeFields() }

fun makeWorkers(): Any? {
var k: Any? = yeni("Kit")
person(k, nes("shirt", 4161461.0, "pants", 3493995.0, "hat", 15323018.0, "work", true))
cm(k, "add", bodyShell(0.5, 0.78, Fn f231@{ a_ -> 
return@f231 diz(0.0, 6.2832)
Yok }, 0.014, 8.0, 28.0), ob(M, "cloth"), 3493995.0)
cm(k, "add", bodyShell(0.75, 1.0, Fn f232@{ a_ -> 
var t: Any? = a_.al(0)
return@f232 diz(((-0.82) + (say(t) * 0.14)), (0.82 - (say(t) * 0.14)))
Yok }, 0.014, 8.0, 16.0), ob(M, "cloth"), 3493995.0)
cm(k, "add", bodyShell(0.75, 0.95, Fn f233@{ a_ -> 
var t: Any? = a_.al(0)
return@f233 diz(((Math.PI - 0.7) + (say(t) * 0.22)), ((Math.PI + 0.7) - (say(t) * 0.22)))
Yok }, 0.014, 8.0, 16.0), ob(M, "cloth"), 3493995.0)
d234@ for (e234 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e234
cm(k, "add", cm(G, "tube", cm(diz(diz(0.56, 0.98), diz(0.66, 1.07), diz(1.1, 1.125), diz(1.9, 1.125), diz(2.5, 1.06), diz(2.72, 0.935)), "map", Fn f235@{ a_ -> 
val p236: Any? = a_.al(0)
var a: Any? = sira(p236, 0)
var y: Any? = sira(p236, 1)
return@f235 onBody((say(s) * say(a)), y, 0.018)
Yok }), 0.019, 18.0, 6.0), ob(M, "cloth"), 3493995.0)
}
d237@ for (e237 in yinele(cm(ob(k, "parts"), "keys"))) {
var mat: Any? = e237
cm(worker, "push", inst(cm(k, "geo", mat), mat, MAX_TILES, true))
}
var h: Any? = yeni("Kit")
cm(h, "add", cm(G, "cyl", 0.024, 0.028, 1.1, 10.0), ob(M, "wood"), 12618320.0, 0.0, 0.0, 0.41, (Math.PI / 2.0))
cm(h, "add", cm(G, "box", 0.05, 0.08, 0.09, 0.015), ob(M, "metal"), 9082012.0, 0.0, (-0.02), 0.95)
cm(h, "add", cm(G, "box", 0.26, 0.24, 0.03, 0.01), ob(M, "metal"), 11845318.0, 0.0, (-0.13), 0.97, 0.18)
d238@ for (e238 in yinele(cm(ob(h, "parts"), "keys"))) {
var mat: Any? = e238
cm(hoe, "push", inst(cm(h, "geo", mat), mat, MAX_TILES, true))
}
var a: Any? = yeni("Kit")
cm(a, "add", cm(G, "cyl", 0.026, 0.03, 1.0, 10.0), ob(M, "wood"), 12618320.0, 0.0, 0.0, 0.36, (Math.PI / 2.0))
cm(a, "add", cm(G, "box", 0.05, 0.3, 0.17, 0.02), ob(M, "metal"), 12831955.0, 0.0, (-0.12), 0.8)
cm(a, "add", cm(G, "box", 0.07, 0.12, 0.13, 0.02), ob(M, "metal"), 11549230.0, 0.0, 0.06, 0.8)
d239@ for (e239 in yinele(cm(ob(a, "parts"), "keys"))) {
var mat: Any? = e239
cm(axe, "push", inst(cm(a, "geo", mat), mat, 8.0, true))
}
var p: Any? = yeni("Kit")
cm(p, "add", cm(G, "cyl", 0.026, 0.03, 0.98, 10.0), ob(M, "wood"), 12618320.0, 0.0, 0.0, 0.37, (Math.PI / 2.0))
cm(p, "add", cm(G, "tube", diz(diz(0.0, 0.36, 0.68), diz(0.0, 0.16, 0.82), diz(0.0, 0.0, 0.85), diz(0.0, (-0.18), 0.82), diz(0.0, (-0.4), 0.66)), 0.04, 16.0, 8.0), ob(M, "metal"), 11450560.0)
d240@ for (e240 in yinele(cm(ob(p, "parts"), "keys"))) {
var mat: Any? = e240
cm(pickx, "push", inst(cm(p, "geo", mat), mat, 8.0, true))
}
d241@ for (e241 in yinele(diz(Yay(worker), Yay(hoe), Yay(axe), Yay(pickx)))) {
var m: Any? = e241
ata(m, "count", 0.0)
}
return Yok
}
val makeWorkers_f = Fn { a_ -> makeWorkers() }

fun cleanState(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var i: Any? = a0_
var now: Any? = a1_
var t: Any? = ob(ob(GAME, "farm"), i)
if ((es(ob(t, "state"), 5.0) && dogru(ob(t, "cleanEnd")))) {
var ms: Any? = (enb(2.0, (12.0 - (2.0 * say(getSkillLevel("clean"))))) * 1000.0)
return nes("p", clamp((1.0 - ((say(ob(t, "cleanEnd")) - say(now)) / say(ms))), 0.0, 1.0), "ms", ms)
}
if ((es(ob(t, "state"), 2.0) && dogru(cm(cleaning, "has", i)))) {
var p: Any? = ((say(now) - say(cm(cleaning, "get", i))) / say(CLEAN_MS))
if ((say(p) < 1.0)) {
return nes("p", p, "ms", CLEAN_MS)
}
cm(cleaning, "delete", i)
cm(swings, "delete", i)
}
return null
}
val cleanState_f = Fn { a_ -> cleanState(a_.al(0), a_.al(1)) }

fun stepWorkers(a0_: Any? = Yok): Any? {
var now: Any? = a0_
var n: Any? = 0.0
cm(ob(GAME, "farm"), "forEach", Fn f242@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (((kiyas(">=", n, MAX_TILES) || es(ob(t, "cx"), Yok)) || ((!es(ob(t, "state"), 5.0)) && !dogru(cm(cleaning, "has", i))))) {
return@f242 Yok
}
var c: Any? = cleanState(i, now)
if (!dogru(c)) {
return@f242 Yok
}
val p243: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p243, 0)
var z: Any? = sira(p243, 1)
var q: Any? = enk(3.999, (say(ob(c, "p")) * 4.0))
var j: Any? = bit("|", say(q), 0.0)
var u: Any? = (say(q) - say(j))
var per: Any? = enb(1.0, yuvarla(((say(ob(c, "ms")) / 4.0) / 800.0)))
var sw: Any? = (say(u) * say(per))
var f: Any? = (say(sw) % 1.0)
var A: Any? = Yok
A = Fn f244@{ a_ -> 
var a: Any? = a_.al(0)
return@f244 kotlin.math.atan2(say(ob(ob(PL, ob(ORDER, a)), 0.0)), say(ob(ob(PL, ob(ORDER, a)), 1.0)))
Yok }
var ry: Any? = lerp(cal(A, enb(0.0, (say(j) - 1.0))), cal(A, j), (if (dogru(j)) smooth(0.0, (0.3 / say(per)), u) else 1.0))
var hit: Any? = (if ((say(f) < 0.5)) (1.0 - say(smooth(0.0, 0.42, f))) else smooth(0.5, 0.66, f))
var sc: Any? = (enkL(1.0, ((say(ob(c, "p")) * say(ob(c, "ms"))) / 140.0), (((1.0 - say(ob(c, "p"))) * say(ob(c, "ms"))) / 140.0)) * 1.05)
var fx: Any? = kotlin.math.sin(say(ry))
var fz: Any? = kotlin.math.cos(say(ry))
var wx: Any? = (say(x) - (say(fx) * 0.3))
var wz: Any? = (say(z) - (say(fz) * 0.3))
var y: Any? = 0.12
var lean: Any? = (say(hit) * 0.2)
var hf: Any? = (0.34 + (say(lean) * 0.75))
var id: Any? = ((say(j) * say(per)) + kotlin.math.floor(say(sw)))
var key2: Any? = art(id, (if ((say(f) > 0.62)) 0.5 else 0.0))
if ((!es(cm(swings, "get", i), key2))) {
cm(swings, "set", i, key2)
if ((say(f) > 0.62)) {
var w: Any? = ob(PL, ob(ORDER, j))
burst(art(x, ob(w, 0.0)), art(z, ob(w, 1.0)), diz(8015404.0, 6175264.0, 8172354.0), 6.0, 0.12)
}
}
Yok })
var nh: Any? = n
var c2: Any? = nes("a", 0.0, "p", 0.0)
d245@ for (e245 in yinele(ob(GAME, "obstacles"))) {
var o: Any? = e245
if (dogru(1.0)) {
break@d245
}
val p246: Any? = obCenter(o)
var x: Any? = sira(p246, 0)
var z: Any? = sira(p246, 1)
val p247: Any? = obSize(o)
var w: Any? = sira(p247, 0)
var d: Any? = sira(p247, 1)
var p: Any? = clamp((1.0 - ((say(ob(o, "end")) - say(now)) / say(ob(o, "ms")))), 0.0, 0.999)
var sw: Any? = ((say(now) % 10000000.0) / 900.0)
var f: Any? = (say(sw) % 1.0)
var side: Any? = (kotlin.math.floor((say(p) * 4.0)) % 2.0)
var hit: Any? = (if ((say(f) < 0.5)) (1.0 - say(smooth(0.0, 0.42, f))) else smooth(0.5, 0.66, f))
var rock: Any? = ((es(ob(o, "t"), "tas") || es(ob(o, "t"), "kaya")) || es(ob(o, "t"), "hazine"))
var ax: Any? = (if (kiyas(">=", w, d)) 0.0 else 1.0)
var R0: Any? = ((((enk(say(w), say(d)) * say(CELL)) / 2.0) * (if (es(ob(o, "t"), "agac")) 0.55 else 0.8)) + 0.35)
var sg: Any? = (if (dogru(side)) (-1.0) else 1.0)
var wx: Any? = art(x, (if (dogru(ax)) (say(sg) * say(R0)) else 0.0))
var wz: Any? = art(z, (if (dogru(ax)) 0.0 else (say(sg) * say(R0))))
var ry: Any? = kotlin.math.atan2((say(x) - say(wx)), (say(z) - say(wz)))
var lean: Any? = (say(hit) * 0.2)
var sc: Any? = 1.1
var y: Any? = 0.02
var hf: Any? = (0.34 + (say(lean) * 0.75))
var fx: Any? = kotlin.math.sin(say(ry))
var fz: Any? = kotlin.math.cos(say(ry))
d248@ for (e248 in yinele(worker)) {
var m: Any? = e248
setM(m, n, wx, y, wz, ry, sc, sc, lean)
}
n = say(n) + 1.0
var tl: Any? = (if (dogru(rock)) pickx else axe)
var i: Any? = (if (dogru(rock)) arttir(c2, "p", 1.0, false) else arttir(c2, "a", 1.0, false))
if ((say(i) < 8.0)) {
d249@ for (e249 in yinele(tl)) {
var m: Any? = e249
setM(m, i, art(wx, ((say(fx) * say(hf)) * say(sc))), art(y, ((0.8 - (say(lean) * 0.12)) * say(sc))), art(wz, ((say(fz) * say(hf)) * say(sc))), ry, sc, sc, lerp((-0.95), 0.4, hit))
}
}
var k2: Any? = ("o" + yaz(ob(o, "id")))
var q: Any? = (kotlin.math.floor(say(sw)) + (if ((say(f) > 0.62)) 0.5 else 0.0))
if ((!es(cm(swings, "get", k2), q))) {
cm(swings, "set", k2, q)
if ((say(f) > 0.62)) {
burst(art(wx, (say(fx) * 1.1)), art(wz, (say(fz) * 1.1)), (if (dogru(rock)) diz(11775138.0, 14209736.0) else diz(14463610.0, 9266500.0)), 5.0, 0.15)
}
}
}
d250@ for (e250 in yinele(diz(diz(worker, n), diz(hoe, nh), diz(axe, enk(8.0, say(ob(c2, "a")))), diz(pickx, enk(8.0, say(ob(c2, "p"))))))) {
val p251: Any? = e250
var L: Any? = sira(p251, 0)
var c: Any? = sira(p251, 1)
d252@ for (e252 in yinele(L)) {
var m: Any? = e252
ata(m, "count", c)
ata(m, "visible", (say(c) > 0.0))
ata(ob(m, "instanceMatrix"), "needsUpdate", true)
}
}
return Yok
}
val stepWorkers_f = Fn { a_ -> stepWorkers(a_.al(0)) }

fun dirtyInst(): Any? {
var n: Any? = say(ob(ob(GAME, "farm"), "length"))
var on: Any? = nes()
d253@ for (e253 in yinele(ob(GAME, "farm"))) {
var t: Any? = e253
if ((dogru(ob(t, "kind")) && es(ob(t, "state"), 4.0))) {
ata(on, ("b_" + yaz(ob(t, "kind"))), 1.0)
}
}
d254@ for (e254 in anahtarlar(F)) {
var k: Any? = e254
if (!dogru(cm(PESTS, "includes", k))) {
var bk: Any? = cm(k, "startsWith", "b_")
if (dogru(bk)) {
ata(ob(F, k), "visible", !!dogru(ob(on, k)))
if (!dogru(ob(on, k))) {
continue@d254
}
}
ata(ob(F, k), "count", (if (es(k, "bed")) n else (say(n) * 4.0)))
ata(ob(ob(F, k), "instanceMatrix"), "needsUpdate", true)
}
}
return Yok
}
val dirtyInst_f = Fn { a_ -> dirtyInst() }

fun growTime(a0_: Any? = Yok): Any? {
var t: Any? = a0_
return veya(ob(t, "grow")) { 8000.0 }
}
val growTime_f = Fn { a_ -> growTime(a_.al(0)) }

fun stepPests(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var T0: Any? = ob(uT, "value")
var n: Any? = nes("snake", 0.0, "lizard", 0.0, "mosquito", 0.0)
cm(ob(GAME, "farm"), "forEach", Fn f255@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((((!es(ob(t, "state"), 1.0)) || es(ob(n, ob(t, "hazard")), Yok)) || es(ob(t, "cx"), Yok))) {
return@f255 Yok
}
var sf: Any? = cm(shift, "get", i)
val p256: Any? = center(art(ob(t, "cx"), (if (dogru(sf)) ob(sf, 0.0) else 0.0)), art(ob(t, "cz"), (if (dogru(sf)) ob(sf, 1.0) else 0.0)), 1.0, 1.0)
var x: Any? = sira(p256, 0)
var z: Any? = sira(p256, 1)
var h: Any? = ob(t, "hazard")
var j: Any? = arttir(n, h, 1.0, false)
if (es(h, "mosquito")) {
setM(ob(F, h), j, art(x, (kotlin.math.sin(say(art((say(T0) * 1.7), i))) * 0.45)), (0.85 + (kotlin.math.sin(say(art((say(T0) * 3.1), i))) * 0.12)), art(z, (kotlin.math.cos(say(art((say(T0) * 1.3), i))) * 0.4)), (kotlin.math.sin(say(art((say(T0) * 0.9), i))) * 2.0), 1.25)
} else {
if (es(h, "snake")) {
var q: Any? = art((say(T0) * 0.35), i)
setM(ob(F, h), j, art(x, (kotlin.math.cos(say(q)) * 0.18)), 0.13, art(z, (kotlin.math.sin(say(q)) * 0.18)), (-say(q)), 1.0)
} else {
var q: Any? = kotlin.math.floor(say(art((say(T0) * 0.4), i)))
var f: Any? = smooth(0.75, 1.0, (say(art((say(T0) * 0.4), i)) % 1.0))
setM(ob(F, h), j, x, 0.14, z, art(lerp((say(q) * 1.9), (say(art(q, 1.0)) * 1.9), f), ((kotlin.math.sin((say(T0) * 14.0)) * 0.1) * say(((say(f) > 0.0) && (say(f) < 1.0))))), 0.95)
}
}
Yok })
run {
var q: Any? = (say(ob(flee, "length")) - 1.0)
d257@ while ((say(q) >= 0.0)) {
run gd257@{
var e: Any? = ob(flee, q)
ata(e, "t", art(ob(e, "t"), dt))
if ((say(ob(e, "t")) > 1.1)) {
cm(flee, "splice", q, 1.0)
return@gd257
}
if (kiyas(">=", ob(n, ob(e, "h")), MAX_TILES)) {
return@gd257
}
var d: Any? = art(((say(ob(e, "t")) * say(ob(e, "t"))) * 3.4), ob(e, "t"))
var s: Any? = (1.0 - say(smooth(0.7, 1.1, ob(e, "t"))))
setM(ob(F, ob(e, "h")), arttir(n, ob(e, "h"), 1.0, false), art(ob(e, "x"), (kotlin.math.sin(say(ob(e, "a"))) * say(d))), (if (es(ob(e, "h"), "mosquito")) (0.85 + (say(ob(e, "t")) * 2.2)) else 0.13), art(ob(e, "z"), (kotlin.math.cos(say(ob(e, "a"))) * say(d))), art(ob(e, "a"), (if (es(ob(e, "h"), "lizard")) (kotlin.math.sin((say(ob(e, "t")) * 30.0)) * 0.15) else 0.0)), s)
}
q = say(q) + -1.0
}
}
d258@ for (e258 in anahtarlar(n)) {
var h: Any? = e258
ata(ob(F, h), "count", ob(n, h))
ata(ob(F, h), "visible", (say(ob(n, h)) > 0.0))
ata(ob(ob(F, h), "instanceMatrix"), "needsUpdate", true)
}
return Yok
}
val stepPests_f = Fn { a_ -> stepPests(a_.al(0)) }

fun inArea(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
return (((kiyas(">=", x, ob(area, 0.0)) && kiyas(">=", z, ob(area, 1.0))) && kiyas("<", x, ob(area, 2.0))) && kiyas("<", z, ob(area, 3.0)))
}
val inArea_f = Fn { a_ -> inArea(a_.al(0), a_.al(1)) }

fun inRect(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var r: Any? = a0_
var x: Any? = a1_
var z: Any? = a2_
var m: Any? = a3_
return ((((say(x) > (((say(ob(r, 0.0)) * say(CELL)) - say(HALF)) - say(m))) && kiyas("<", x, art(((say(ob(r, 2.0)) * say(CELL)) - say(HALF)), m))) && (say(z) > (((say(ob(r, 1.0)) * say(CELL)) - say(HALF)) - say(m)))) && kiyas("<", z, art(((say(ob(r, 3.0)) * say(CELL)) - say(HALF)), m)))
}
val inRect_f = Fn { a_ -> inRect(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun drawArea(): Any? {
var n: Any? = 0.0
val p260: Any? = cm(area, "map", Fn f259@{ a_ -> 
var v: Any? = a_.al(0)
return@f259 ((say(v) * say(CELL)) - say(HALF))
Yok })
var a: Any? = sira(p260, 0)
var b: Any? = sira(p260, 1)
var c: Any? = sira(p260, 2)
var d: Any? = sira(p260, 3)
var side: Any? = Yok
side = Fn f261@{ a_ -> 
var x0: Any? = a_.al(0)
var z0: Any? = a_.al(1)
var L: Any? = a_.al(2)
var r: Any? = a_.al(3)
var q: Any? = enb(1.0, yuvarla((say(L) / 3.34)))
var st: Any? = (say(L) / say(q))
run {
var i: Any? = 0.0
d262@ while (kiyas("<", i, q)) {
run gd262@{
var x: Any? = art(x0, (if (dogru(r)) 0.0 else (say(i) * say(st))))
var z: Any? = art(z0, (if (dogru(r)) (say(i) * say(st)) else 0.0))
if ((dogru(r) && (kotlin.math.abs((say(art(z, (say(st) / 2.0))) - say(roadZ(x)))) < 4.3))) {
return@gd262
}
setM(fence, n, x, 0.0, z, r, (say(st) / 3.34), 1.0)
cm(fence, "setColorAt", say(n).also { q263 -> n = q263 + 1.0 }, cm(C(12159578.0), "multiplyScalar", (0.88 + (((say(i) * 7.0) % 5.0) * 0.05))))
}
i = say(i) + 1.0
}
}
Yok }
var m: Any? = 0.5
cal(side, (say(a) - say(m)), (say(b) - say(m)), ((say(c) - say(a)) + (2.0 * say(m))), 0.0)
cal(side, (say(a) - say(m)), art(d, m), ((say(c) - say(a)) + (2.0 * say(m))), 0.0)
cal(side, (say(a) - say(m)), (say(b) - say(m)), ((say(d) - say(b)) + (2.0 * say(m))), ((-Math.PI) / 2.0))
cal(side, art(c, m), (say(b) - say(m)), ((say(d) - say(b)) + (2.0 * say(m))), ((-Math.PI) / 2.0))
ata(fence, "count", n)
ata(ob(fence, "instanceMatrix"), "needsUpdate", true)
if (dogru(ob(fence, "instanceColor"))) {
ata(ob(fence, "instanceColor"), "needsUpdate", true)
}
var pts: Any? = diz()
run {
var x: Any? = ob(area, 0.0)
d264@ while (kiyas("<=", x, ob(area, 2.0))) {
cm(pts, "push", ((say(x) * say(CELL)) - say(HALF)), 0.0, b, ((say(x) * say(CELL)) - say(HALF)), 0.0, d)
x = say(x) + 1.0
}
}
run {
var z: Any? = ob(area, 1.0)
d265@ while (kiyas("<=", z, ob(area, 3.0))) {
cm(pts, "push", a, 0.0, ((say(z) * say(CELL)) - say(HALF)), c, 0.0, ((say(z) * say(CELL)) - say(HALF)))
z = say(z) + 1.0
}
}
cm(ob(grid, "geometry"), "dispose")
ata(grid, "geometry", yeni("BufferGeometry"))
cm(ob(grid, "geometry"), "setAttribute", "position", yeni("Float32BufferAttribute", pts, 3.0))
ata(grid, "frustumCulled", false)
DMAX = enk(92.0, (50.0 + ((say(ob(area, 2.0)) - say(ob(area, 0.0))) * 1.5)))
drawTrees(1.0)
return Yok
}
val drawArea_f = Fn { a_ -> drawArea() }

fun drawTrees(a0_: Any? = Yok): Any? {
var k: Any? = a0_
d266@ for (e266 in yinele(trees)) {
var t: Any? = e266
var open: Any? = veya(inRect(area, ob(t, "x"), ob(t, "z"), 2.4)) { ve(fin) { kiyas(">", ob(t, "z"), roadZ(ob(t, "x"))) } }
var was: Any? = ve(opening) { !dogru(inRect(ob(opening, "old"), ob(t, "x"), ob(t, "z"), 2.4)) }
if (!dogru(open)) {
if ((!es(ob(t, "on"), 1.0))) {
ata(t, "on", 1.0)
d267@ for (e267 in yinele(ob(t, "m"))) {
var m: Any? = e267
setM(m, ob(t, "i"), ob(t, "x"), ob(t, "y"), ob(t, "z"), ob(t, "r"), ob(t, "s"), ob(t, "sy"))
}
}
} else {
if ((dogru(was) && (say(k) < 1.0))) {
ata(t, "on", 2.0)
var u: Any? = clamp(((say(k) * 1.5) - ((say(ob(t, "i")) % 5.0) * 0.1)), 0.0, 1.0)
var s: Any? = (1.0 - say(smooth(0.6, 1.0, u)))
d268@ for (e268 in yinele(ob(t, "m"))) {
var m: Any? = e268
setM(m, ob(t, "i"), ob(t, "x"), ob(t, "y"), ob(t, "z"), ob(t, "r"), (say(ob(t, "s")) * say(s)), (say(ob(t, "sy")) * say(s)), 0.0, (say(smooth(0.0, 0.7, u)) * 1.45))
}
} else {
if ((!es(ob(t, "on"), 0.0))) {
ata(t, "on", 0.0)
d269@ for (e269 in yinele(ob(t, "m"))) {
var m: Any? = e269
cm(m, "setMatrixAt", ob(t, "i"), ZERO)
}
}
}
}
}
val d270l = yinele(Kume(cm(trees, "flatMap", Fn f271@{ a_ -> 
var t: Any? = a_.al(0)
return@f271 ob(t, "m")
Yok })))
d270@ for (e270 in d270l) {
var m: Any? = e270
ata(ob(m, "instanceMatrix"), "needsUpdate", true)
}
return Yok
}
val drawTrees_f = Fn { a_ -> drawTrees(a_.al(0)) }

fun obCount(a0_: Any? = Yok): Any? {
var cells: Any? = a0_
return yuvarla((say(cells) * 0.055))
}
val obCount_f = Fn { a_ -> obCount(a_.al(0)) }

fun OB_POOL(): Any? {
return cm(genel("Object.entries", OBSTACLES_DB), "flatMap", Fn f272@{ a_ -> 
val p273: Any? = a_.al(0)
var k: Any? = sira(p273, 0)
var v: Any? = sira(p273, 1)
return@f272 cm(cal(G_Array, ob(v, "start")), "fill", k)
Yok })
}
val OB_POOL_f = Fn { a_ -> OB_POOL() }

fun pickOb(): Any? {
var p: Any? = OB_POOL()
return ob(p, kotlin.math.floor((rastgele() * say(ob(p, "length")))))
}
val pickOb_f = Fn { a_ -> pickOb() }

fun expand(a0_: Any? = Yok): Any? {
var r: Any? = a0_
var old: Any? = area
area = cm(r, "slice")
opening = nes("old", old, "t", 0.0)
var n: Any? = 0.0
run {
var x: Any? = ob(area, 0.0)
d274@ while (kiyas("<", x, ob(area, 2.0))) {
run {
var z: Any? = ob(area, 1.0)
d275@ while (kiyas("<", z, ob(area, 3.0))) {
if ((!(((kiyas(">=", x, ob(old, 0.0)) && kiyas(">=", z, ob(old, 1.0))) && kiyas("<", x, ob(old, 2.0))) && kiyas("<", z, ob(old, 3.0))) && !dogru(cm(blocked, "has", key(x, z))))) {
n = say(n) + 1.0
}
z = say(z) + 1.0
}
}
x = say(x) + 1.0
}
}
run {
var i: Any? = obCount(n)
d276@ while ((say(i) > 0.0)) {
val i_d276: Any? = i
addOb(pickOb(), false, Fn f277@{ a_ -> 
var x: Any? = a_.al(0)
var z: Any? = a_.al(1)
return@f277 !(((kiyas(">=", x, ob(old, 0.0)) && kiyas(">=", z, ob(old, 1.0))) && kiyas("<", x, ob(old, 2.0))) && kiyas("<", z, ob(old, 3.0)))
Yok })
i = say(i) + -1.0
}
}
drawArea()
d278@ for (e278 in yinele(trees)) {
var t: Any? = e278
if ((dogru(inRect(area, ob(t, "x"), ob(t, "z"), 2.4)) && !dogru(inRect(old, ob(t, "x"), ob(t, "z"), 2.4)))) {
ata(t, "on", 2.0)
}
}
drawTrees(0.0)
refreshGrass()
if (((!dogru(place) && !dogru(obSel)) && !dogru(cm(ob(S_("sheet"), "classList"), "contains", "open")))) {
ata(cam, "tdist", clamp(ob(cam, "tdist"), (if (kiyas("<", W, H)) 52.0 else 40.0), DMAX))
}
return Yok
}
val expand_f = Fn { a_ -> expand(a_.al(0)) }

fun stepArea(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
if (!dogru(opening)) {
return Yok
}
ata(opening, "t", art(ob(opening, "t"), (say(dt) / 2.0)))
var k: Any? = enk(1.0, say(ob(opening, "t")))
drawTrees(k)
if ((say(k) >= 1.0)) {
opening = null
}
return Yok
}
val stepArea_f = Fn { a_ -> stepArea(a_.al(0)) }

fun key(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
return art((say(x) * 100.0), z)
}
val key_f = Fn { a_ -> key(a_.al(0), a_.al(1)) }

fun center(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var cx: Any? = a0_
var cz: Any? = a1_
var w: Any? = a2_
var d: Any? = a3_
return diz(((say(art(cx, (say(w) / 2.0))) * say(CELL)) - say(HALF)), ((say(art(cz, (say(d) / 2.0))) * say(CELL)) - say(HALF)))
}
val center_f = Fn { a_ -> center(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun cellOf(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
return diz(kotlin.math.floor((say(art(x, HALF)) / say(CELL))), kotlin.math.floor((say(art(z, HALF)) / say(CELL))))
}
val cellOf_f = Fn { a_ -> cellOf(a_.al(0), a_.al(1)) }

fun isItem(a0_: Any? = Yok): Any? {
var v: Any? = a0_
return (es(turu(v), "string") && (es(cm(v, "slice", 0.0, 3.0), "it:") || es(cm(v, "slice", 0.0, 4.0), "new:")))
}
val isItem_f = Fn { a_ -> isItem(a_.al(0)) }

fun sizeOf(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return veya(ob(SIZE, id)) { (if (dogru(isItem(id))) ob(ob(ITEMS_DB, typeOf(id)), "size") else diz(3.0, 3.0)) }
}
val sizeOf_f = Fn { a_ -> sizeOf(a_.al(0)) }

fun rot(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var s: Any? = sizeOf(id)
return (if (dogru((say(r) % 2.0))) diz(ob(s, 1.0), ob(s, 0.0)) else s)
}
val rot_f = Fn { a_ -> rot(a_.al(0), a_.al(1)) }

fun isFree(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var cx: Any? = a0_
var cz: Any? = a1_
var w: Any? = a2_
var d: Any? = a3_
var ignore: Any? = a4_
run {
var x: Any? = cx
d279@ while (kiyas("<", x, art(cx, w))) {
run {
var z: Any? = cz
d280@ while (kiyas("<", z, art(cz, d))) {
if ((!dogru(inArea(x, z)) || dogru(cm(blocked, "has", key(x, z))))) {
return false
}
var o: Any? = cm(occ, "get", key(x, z))
if (((!es(o, Yok)) && (!es(o, ignore)))) {
return false
}
z = say(z) + 1.0
}
}
x = say(x) + 1.0
}
}
return true
}
val isFree_f = Fn { a_ -> isFree(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun mark(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var id: Any? = a0_
var cx: Any? = a1_
var cz: Any? = a2_
var w: Any? = a3_
var d: Any? = a4_
run {
var x: Any? = cx
d281@ while (kiyas("<", x, art(cx, w))) {
run {
var z: Any? = cz
d282@ while (kiyas("<", z, art(cz, d))) {
cm(occ, "set", key(x, z), id)
z = say(z) + 1.0
}
}
x = say(x) + 1.0
}
}
return Yok
}
val mark_f = Fn { a_ -> mark(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun unmark(a0_: Any? = Yok): Any? {
var id: Any? = a0_
d283@ for (e283 in yinele(occ)) {
val p284: Any? = e283
var k: Any? = sira(p284, 0)
var v: Any? = sira(p284, 1)
if (es(v, id)) {
cm(occ, "delete", k)
}
}
return Yok
}
val unmark_f = Fn { a_ -> unmark(a_.al(0)) }

fun nearestFree(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var cx: Any? = a0_
var cz: Any? = a1_
var w: Any? = a2_
var d: Any? = a3_
var best: Any? = null
var bd: Any? = 1000000000.0
run {
var x: Any? = 0.0
d285@ while ((say(x) <= (say(N) - say(w)))) {
run {
var z: Any? = 0.0
d286@ while ((say(z) <= (say(N) - say(d)))) {
var e: Any? = kotlin.math.hypot((say(x) - say(cx)), (say(z) - say(cz)))
if ((kiyas("<", e, bd) && dogru(isFree(x, z, w, d)))) {
bd = e
best = diz(x, z)
}
z = say(z) + 1.0
}
}
x = say(x) + 1.0
}
}
return best
}
val nearestFree_f = Fn { a_ -> nearestFree(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun posOf(a0_: Any? = Yok): Any? {
var id: Any? = a0_
if (dogru(isItem(id))) {
return itemFind(id)
}
return (if (dogru(ob(SIZE, id))) ob(ob(GAME, "world"), id) else ve(ob(ob(GAME, "producers"), id)) { ob(ob(ob(GAME, "producers"), id), "pos") })
}
val posOf_f = Fn { a_ -> posOf(a_.al(0)) }

fun makeModel(a0_: Any? = Yok): Any? {
var id: Any? = a0_
if (dogru(isItem(id))) {
return itemModel(id)
}
var g: Any? = yeni("Group")
var k: Any? = yeni("Kit")
var o: Any? = nes("id", id, "g", g, "h", 4.0)
if (dogru(ob(TOWN, id))) {
painted((if (es(id, "house")) "ev" else (if (es(id, "market")) "pazar" else "")), 0.0, Fn f287@{ a_ -> 
return@f287 cm(TOWN, id, k)
Yok })
} else {
genel("Object.assign", o, painted("tesis", cm(BUILDINGS_DB, "findIndex", Fn f288@{ a_ -> 
var b: Any? = a_.al(0)
return@f288 es(ob(b, "id"), id)
Yok }), Fn f289@{ a_ -> 
return@f289 cm(FACT, id, k)
Yok }))
}
cm(g, "add", cm(k, "build"))
var bb: Any? = cm(yeni("Box3"), "setFromObject", g)
ata(o, "h", ob(ob(bb, "max"), "y"))
if (dogru(ob(FACT, id))) {
ata(o, "fills", diz())
run {
var i: Any? = 0.0
d290@ while ((say(i) < 4.0)) {
var f: Any? = yeni("Kit")
crate(f, 2.45, (0.06 + ((say(i) % 2.0) * 0.42)), (((-0.15) + (bit(">>", say(i), 1.0) * 0.75)) - 0.2), (Math.PI / 2.0), ob(o, "fill"), 0.85)
var m: Any? = cm(f, "build")
ata(m, "visible", false)
cm(g, "add", m)
cm(ob(o, "fills"), "push", m)
i = say(i) + 1.0
}
}
var a: Any? = yeni("Kit")
lampPost(a, (-2.7), 0.3)
lampPost(a, 2.7, 2.7)
ata(o, "lv5", cm(a, "build"))
var b: Any? = yeni("Kit")
cm(b, "add", cm(G, "cyl", 0.34, 0.42, 0.5, 28.0), ob(M, "stone"), 16777215.0, (-2.45), 0.3, ((-2.4) + 5.0))
cm(b, "add", berryGeo(28.0), ob(M, "gold"), 16763210.0, (-2.45), 1.02, 2.6, 0.0, 0.0, 0.0, 0.5)
ata(o, "lv10", cm(b, "build"))
ata(ob(o, "lv5"), "visible", ata(ob(o, "lv10"), "visible", false))
cm(g, "add", ob(o, "lv5"), ob(o, "lv10"))
var s: Any? = yeni("Kit")
d291@ for (e291 in yinele(diz((-2.75), 0.0, 2.75))) {
var x: Any? = e291
d292@ for (e292 in yinele(diz((-2.75), 2.45))) {
var z: Any? = e292
cm(s, "add", cm(G, "cyl", 0.05, 0.05, 4.2, 8.0), ob(M, "wood"), 14067557.0, x, 2.1, z)
}
}
d293@ for (e293 in yinele(diz(1.4, 2.8, 4.0))) {
var y: Any? = e293
d294@ for (e294 in yinele(diz((-2.75), 2.45))) {
var z: Any? = e294
cm(s, "add", cm(G, "cyl", 0.04, 0.04, 5.6, 8.0), ob(M, "wood"), 14067557.0, 0.0, y, z, 0.0, 0.0, (Math.PI / 2.0))
cm(s, "add", cm(G, "box", 5.6, 0.06, 0.55, 0.02), ob(M, "wood"), 13212254.0, 0.0, art(y, 0.05), art(z, (if ((say(z) > 0.0)) (-0.2) else 0.2)))
}
d295@ for (e295 in yinele(diz((-2.75), 2.75))) {
var x: Any? = e295
cm(s, "add", cm(G, "cyl", 0.04, 0.04, 5.3, 8.0), ob(M, "wood"), 14067557.0, x, y, (-0.15), (Math.PI / 2.0))
}
}
ata(o, "scaf", cm(s, "build"))
ata(ob(o, "scaf"), "visible", false)
cm(g, "add", ob(o, "scaf"))
}
if (es(id, "market")) {
ata(o, "people", cm(PEOPLE, "map", Fn f296@{ a_ -> 
var p: Any? = a_.al(0)
var i: Any? = a_.al(1)
var q: Any? = yeni("Kit")
person(q, p)
var m: Any? = cm(q, "build")
cm(ob(m, "position"), "set", (if ((say(i) < 5.0)) ((-3.7) + (say(i) * 1.7)) else ((-2.8) + ((say(i) - 5.0) * 3.4))), 0.06, (if ((say(i) < 5.0)) (1.1 + ((say(i) % 2.0) * 0.6)) else 2.45))
ata(ob(m, "rotation"), "y", (if (dogru((say(i) % 2.0))) (0.5 - ((say(i) % 3.0) * 0.4)) else (Math.PI + 0.5)))
cm(ob(m, "scale"), "setScalar", 1.05)
cm(g, "add", m)
return@f296 m
Yok }))
var s: Any? = yeni("Kit")
person(s, nes("shirt", 15986920.0, "pants", 4869980.0, "apron", 14235198.0, "hat", 15323018.0))
var m: Any? = cm(s, "build")
cm(ob(m, "position"), "set", (-3.2), 0.06, (-1.35))
cm(g, "add", m)
var s2: Any? = yeni("Kit")
person(s2, nes("shirt", 6265418.0, "pants", 4869980.0, "apron", 16774890.0, "hair", 9062946.0))
var m2: Any? = cm(s2, "build")
cm(ob(m2, "position"), "set", 0.2, 0.06, (-1.35))
cm(g, "add", m2)
}
return o
}
val makeModel_f = Fn { a_ -> makeModel(a_.al(0)) }

fun placeObj(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var o: Any? = veya(ob(objs, id)) { ata(objs, id, makeModel(id)) }
var p: Any? = posOf(id)
val p297: Any? = rot(id, ob(p, "r"))
var w: Any? = sira(p297, 0)
var d: Any? = sira(p297, 1)
val p298: Any? = center(ob(p, "cx"), ob(p, "cz"), w, d)
var x: Any? = sira(p298, 0)
var z: Any? = sira(p298, 1)
unmark(id)
mark(id, ob(p, "cx"), ob(p, "cz"), w, d)
cm(ob(ob(o, "g"), "position"), "set", x, 0.0, z)
ata(ob(ob(o, "g"), "rotation"), "y", ((say(ob(p, "r")) * Math.PI) / 2.0))
if (!dogru(ob(ob(o, "g"), "parent"))) {
cm(scene, "add", ob(o, "g"))
}
ata(o, "x", x)
ata(o, "z", z)
ata(o, "box", yeni("Box3", yeni("Vector3", ((say(x) - say(w)) + 0.15), 0.0, ((say(z) - say(d)) + 0.15)), yeni("Vector3", (say(art(x, w)) - 0.15), enk(say(ob(o, "h")), 3.6), (say(art(z, d)) - 0.15))))
return Yok
}
val placeObj_f = Fn { a_ -> placeObj(a_.al(0)) }

fun load(): Any? {
blocked = Kume()
run {
var x: Any? = 0.0
d299@ while (kiyas("<", x, N)) {
run {
var z: Any? = 0.0
d300@ while (kiyas("<", z, N)) {
val p301: Any? = center(x, z, 1.0, 1.0)
var X: Any? = sira(p301, 0)
var Z: Any? = sira(p301, 1)
if (((kotlin.math.abs((say(Z) - say(roadZ(X)))) < 2.9) || ((kotlin.math.abs(((say(X) - say(STOP)) - 1.5)) < 3.2) && (kotlin.math.abs(((say(Z) - say(roadZ(STOP))) + 3.1)) < 1.3)))) {
cm(blocked, "add", key(x, z))
}
z = say(z) + 1.0
}
}
x = say(x) + 1.0
}
}
ata(GAME, "areaLvl", clamp(enb(bit("|", say(ob(GAME, "areaLvl")), 0.0), say(farmLevelFor(ob(GAME, "xp")))), 1.0, say(ob(FARM_AREAS, "length"))))
area = cm(ob(ob(FARM_AREAS, (say(ob(GAME, "areaLvl")) - 1.0)), "alan"), "slice")
var room: Any? = Yok
room = Fn f302@{ a_ -> 
var x: Any? = a_.al(0)
var z: Any? = a_.al(1)
var w: Any? = a_.al(2)
var d: Any? = a_.al(3)
var f: Any? = Yok
d303@ while ((!dogru((nearestFree(x, z, w, d)).also { q304 -> f = q304 }) && (say(ob(GAME, "areaLvl")) < say(ob(FARM_AREAS, "length"))))) {
area = cm(ob(ob(FARM_AREAS, arttir(GAME, "areaLvl", 1.0, false)), "alan"), "slice")
}
return@f302 f
Yok }
ata(GAME, "world", genel("Object.assign", nes(), ob(GAME, "world")))
sil(ob(GAME, "world"), "office")
var okPos: Any? = Yok
okPos = Fn f305@{ a_ -> 
var p: Any? = a_.al(0)
return@f305 ve(ve(p) { genel("Number.isInteger", ob(p, "cx")) }) { genel("Number.isInteger", ob(p, "cz")) }
Yok }
ata(ob(GAME, "farm"), "length", enk(say(ob(ob(GAME, "farm"), "length")), enb(1.0, say(ob(GAME, "totalCells")))))
var all: Any? = Yok
all = cm(genel("Object.keys", SIZE), "concat", cm(cm(BUILDINGS_DB, "map", Fn f306@{ a_ -> 
var b: Any? = a_.al(0)
return@f306 ob(b, "id")
Yok }), "filter", Fn f307@{ a_ -> 
var id: Any? = a_.al(0)
return@f307 ob(ob(GAME, "producers"), id)
Yok }))
var wait: Any? = diz()
d308@ for (e308 in yinele(all)) {
var id: Any? = e308
var p: Any? = posOf(id)
if ((dogru(ob(SIZE, id)) && !dogru(cal(okPos, p)))) {
p = ata(ob(GAME, "world"), id, nes(Yay(ob(START, id)), null))
}
if (dogru(cal(okPos, p))) {
ata(p, "r", bit("|", say(ob(p, "r")), 0.0))
val p309: Any? = rot(id, ob(p, "r"))
var w: Any? = sira(p309, 0)
var d: Any? = sira(p309, 1)
if (dogru(isFree(ob(p, "cx"), ob(p, "cz"), w, d))) {
placeObj(id)
continue@d308
}
}
cm(wait, "push", id)
}
cm(ob(GAME, "farm"), "forEach", Fn f310@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((dogru(cal(okPos, t)) && dogru(isFree(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)))) {
mark(i, ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
} else {
sil(t, "cx")
}
Yok })
var spots: Any? = diz(diz(10.0, 17.0), diz(6.0, 12.0), diz(23.0, 15.0), diz(6.0, 8.0), diz(24.0, 7.0), diz(17.0, 4.0))
cm(wait, "forEach", Fn f311@{ a_ -> 
var id: Any? = a_.al(0)
var n: Any? = a_.al(1)
var s: Any? = ob(spots, (say(n) % 6.0))
var f: Any? = cal(room, ob(s, 0.0), ob(s, 1.0), Yay(sizeOf(id)))
var p: Any? = nes("cx", ob(f, 0.0), "cz", ob(f, 1.0), "r", 0.0)
if (dogru(ob(SIZE, id))) {
ata(ob(GAME, "world"), id, p)
} else {
ata(ob(ob(GAME, "producers"), id), "pos", p)
}
placeObj(id)
Yok })
run {
var i: Any? = 0.0
d312@ while (kiyas("<", i, ob(GAME, "totalCells"))) {
var t: Any? = ob(ob(GAME, "farm"), i)
if ((dogru(t) && es(ob(t, "cx"), Yok))) {
var f: Any? = cal(room, 15.0, 14.0, 1.0, 1.0)
ata(t, "cx", ob(f, 0.0))
ata(t, "cz", ob(f, 1.0))
mark(i, ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
}
i = say(i) + 1.0
}
}
loadItems()
loadObs()
drawArea()
dressFarmer()
run {
var h: Any? = ob(objs, "house")
val p313: Any? = cellOf(ob(h, "x"), art(ob(h, "z"), 5.0))
var cx: Any? = sira(p313, 0)
var cz: Any? = sira(p313, 1)
var f: Any? = nearestFree(cx, cz, 1.0, 1.0)
if (dogru(f)) {
val p314: Any? = center(ob(f, 0.0), ob(f, 1.0), 1.0, 1.0)
ata(me, "x", sira(p314, 0))
ata(me, "z", sira(p314, 1))
}
}
if ((dogru(merchantOpen()) && es(merchantState, "here"))) {
cartX = STOP
cartPhase = "here"
}
refreshGrass()
var t0: Any? = ob(ob(GAME, "farm"), 0.0)
val p315: Any? = center(ob(t0, "cx"), ob(t0, "cz"), 1.0, 1.0)
var x: Any? = sira(p315, 0)
var z: Any? = sira(p315, 1)
genel("Object.assign", cam, nes("x", art(x, 1.0), "z", art(z, 2.0), "tx", art(x, 1.0), "tz", art(z, 2.0)))
ready = true
return Yok
}
val load_f = Fn { a_ -> load() }

fun makeFx(): Any? {
parts = inst(paintGeo(cm(G, "sph", 0.06, 8.0), 16777215.0), ob(M, "matte"), 140.0, false)
run {
var i: Any? = 0.0
d316@ while ((say(i) < 140.0)) {
cm(partData, "push", nes("l", 0.0))
cm(parts, "setColorAt", i, C(16777215.0))
i = say(i) + 1.0
}
}
var tx: Any? = Yok
tx = yeni("CanvasTexture", leafCanvas(64.0, Fn f317@{ a_ -> 
var g: Any? = a_.al(0)
var r: Any? = cm(g, "createRadialGradient", 32.0, 32.0, 2.0, 32.0, 32.0, 31.0)
cm(r, "addColorStop", 0.0, "rgba(255,255,255,.75)")
cm(r, "addColorStop", 1.0, "rgba(255,255,255,0)")
ata(g, "fillStyle", r)
cm(g, "fillRect", 0.0, 0.0, 64.0, 64.0)
Yok }))
run {
var i: Any? = 0.0
d318@ while ((say(i) < 36.0)) {
var s: Any? = yeni("Sprite", yeni("SpriteMaterial", nes("map", tx, "transparent", true, "depthWrite", false, "opacity", 0.0, "color", 16184044.0)))
ata(s, "visible", false)
cm(scene, "add", s)
cm(smokeS, "push", nes("s", s, "l", 0.0))
i = say(i) + 1.0
}
}
return Yok
}
val makeFx_f = Fn { a_ -> makeFx() }

fun burst(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
var cols: Any? = a2_
var n: Any? = a3_
var R: Any? = (if (a4_ === Yok) 0.4 else a4_)
run {
var i: Any? = 0.0
d319@ while (kiyas("<", i, n)) {
var p: Any? = ob(partData, ((say(art(pi, 1.0)) % 140.0)).also { q320 -> pi = q320 })
var a: Any? = (rastgele() * 6.28)
var v: Any? = (0.6 + (rastgele() * 1.6))
genel("Object.assign", p, nes("l", 0.75, "x", art(x, (kotlin.math.cos(say(a)) * say(R))), "y", 0.25, "z", art(z, (kotlin.math.sin(say(a)) * say(R))), "vx", (kotlin.math.cos(say(a)) * say(v)), "vy", (2.2 + (rastgele() * 1.8)), "vz", (kotlin.math.sin(say(a)) * say(v)), "s", (0.7 + rastgele())))
cm(parts, "setColorAt", pi, cm(_c, "set", ob(cols, (say(i) % say(ob(cols, "length"))))))
i = say(i) + 1.0
}
}
ata(ob(parts, "instanceColor"), "needsUpdate", true)
return Yok
}
val burst_f = Fn { a_ -> burst(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }
