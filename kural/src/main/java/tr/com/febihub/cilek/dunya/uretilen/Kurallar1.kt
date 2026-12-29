// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

fun S_(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return cm(G_document, "getElementById", id)
}
val S__f = Fn { a_ -> S_(a_.al(0)) }

fun clamp(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var v: Any? = a0_
var a: Any? = a1_
var b: Any? = a2_
return enk(say(b), enb(say(a), say(v)))
}
val clamp_f = Fn { a_ -> clamp(a_.al(0), a_.al(1), a_.al(2)) }

fun lerp(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = a2_
return art(a, ((say(b) - say(a)) * say(t)))
}
val lerp_f = Fn { a_ -> lerp(a_.al(0), a_.al(1), a_.al(2)) }

fun smooth(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var x: Any? = a2_
var t: Any? = clamp(((say(x) - say(a)) / (say(b) - say(a))), 0.0, 1.0)
return ((say(t) * say(t)) * (3.0 - (2.0 * say(t))))
}
val smooth_f = Fn { a_ -> smooth(a_.al(0), a_.al(1), a_.al(2)) }

fun rnd(): Any? {
seed = ((say(seed) * 16807.0) % 2147483647.0)
return ((say(seed) - 1.0) / 2147483646.0)
}
val rnd_f = Fn { a_ -> rnd() }

fun rr(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
return art(a, ((say(b) - say(a)) * say(rnd())))
}
val rr_f = Fn { a_ -> rr(a_.al(0), a_.al(1)) }

fun roadZ(a0_: Any? = Yok): Any? {
var x: Any? = a0_
return (14.0 + (2.6 * kotlin.math.sin(((say(x) * 0.055) + 0.4))))
}
val roadZ_f = Fn { a_ -> roadZ(a_.al(0)) }

fun gray(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var v: Any? = a0_
var h: Any? = a1_
return diz(v, v, v, h)
}
val gray_f = Fn { a_ -> gray(a_.al(0), a_.al(1)) }

fun V3(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var c: Any? = a2_
return nes("value", yeni("Vector3", a, b, c))
}
val V3_f = Fn { a_ -> V3(a_.al(0), a_.al(1), a_.al(2)) }

fun mergeVC(a0_: Any? = Yok): Any? {
var list: Any? = a0_
return cm(T, "mergeGeometries", cm(list, "map", fixGeo_f))
}
val mergeVC_f = Fn { a_ -> mergeVC(a_.al(0)) }

fun berryGeo(a0_: Any? = Yok): Any? {
var n: Any? = (if (a0_ === Yok) 28.0 else a0_)
return (if ((say(n) > 16.0)) cm(G, "lathe", berryPts, n) else cm(G, "lathe0", berryPts, n))
}
val berryGeo_f = Fn { a_ -> berryGeo(a_.al(0)) }

fun bigBerry(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var s: Any? = a4_
var rz: Any? = (if (a5_ === Yok) 0.0 else a5_)
cm(k, "add", berryGeo(32.0), ob(M, "berry"), 16777215.0, x, y, z, 0.0, 0.0, rz, s)
run {
var i: Any? = 0.0
d20@ while ((say(i) < 7.0)) {
var a: Any? = ((say(i) / 7.0) * 6.283)
cm(k, "add", leafBlade(0.62, 0.2, 0.5), ob(M, "leafPaint"), 5020207.0, (say(x) - ((kotlin.math.sin(say(rz)) * 0.74) * say(s))), art(y, ((kotlin.math.cos(say(rz)) * 0.74) * say(s))), z, 0.0, a, (say(rz) * 0.0), s)
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "tube", diz(diz(0.0, 0.0, 0.0), diz(0.03, 0.2, 0.0), diz(0.14, 0.38, 0.0)), 0.06, 8.0), ob(M, "matte"), 6265402.0, (say(x) - ((kotlin.math.sin(say(rz)) * 0.74) * say(s))), art(y, ((kotlin.math.cos(say(rz)) * 0.74) * say(s))), z, 0.0, 0.0, rz, s)
return Yok
}
val bigBerry_f = Fn { a_ -> bigBerry(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun leafBlade(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? {
var len: Any? = a0_
var wid: Any? = a1_
var droop: Any? = a2_
var segL: Any? = (if (a3_ === Yok) 5.0 else a3_)
var segW: Any? = (if (a4_ === Yok) 2.0 else a4_)
var lift: Any? = (if (a5_ === Yok) 0.12 else a5_)
var g: Any? = yeni("PlaneGeometry", 1.0, 1.0, segW, segL)
var p: Any? = ob(ob(g, "attributes"), "position")
var uv: Any? = ob(ob(g, "attributes"), "uv")
var full: Any? = (say(droop) < 0.0)
run {
var i: Any? = 0.0
d21@ while (kiyas("<", i, ob(p, "count"))) {
var u: Any? = (1.0 - say(art(cm(p, "getY", i), 0.5)))
var v: Any? = (say(cm(p, "getX", i)) * 2.0)
var uu: Any? = (1.0 - say(u))
var w: Any? = (if (dogru(full)) wid else (kotlin.math.sin((Math.PI * us(say(clamp(uu, 0.02, 0.98)), 0.75))) * say(wid)))
var d: Any? = kotlin.math.abs(say(droop))
cm(p, "setXYZ", i, (say(v) * say(w)), (((say(lift) * kotlin.math.sin((say(uu) * 2.2))) - (((say(d) * say(uu)) * say(uu)) * say(len))) + ((kotlin.math.abs(say(v)) * 0.16) * say(w))), (say(uu) * say(len)))
cm(uv, "setXY", i, ((say(v) * 0.5) + 0.5), uu)
i = say(i) + 1.0
}
}
cm(g, "computeVertexNormals")
return g
}
val leafBlade_f = Fn { a_ -> leafBlade(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun gable(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok, a8_: Any? = Yok): Any? {
var k: Any? = a0_
var w: Any? = a1_
var d: Any? = a2_
var y: Any? = a3_
var rise: Any? = a4_
var col: Any? = a5_
var wallMat: Any? = a6_
var wallCol: Any? = a7_
var over: Any? = (if (a8_ === Yok) 0.35 else a8_)
var a: Any? = kotlin.math.atan2(say(rise), (say(d) / 2.0))
var len: Any? = art(kotlin.math.hypot(say(rise), (say(d) / 2.0)), over)
var W: Any? = art(w, (say(over) * 1.6))
d22@ for (e22 in yinele(diz(0.0, Math.PI))) {
var s: Any? = e22
cm(k, "at", 0.0, art(art(y, rise), 0.1), 0.0, s, Fn f23@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "tiles", W, len), ob(M, "roof"), col, 0.0, 0.0, 0.0, a)
cm(k, "add", cm(G, "box", (say(W) - 0.06), 0.1, len, 0.03), ob(M, "wood"), 9067062.0, 0.0, ((((-kotlin.math.sin(say(a))) * say(len)) / 2.0) - 0.02), ((kotlin.math.cos(say(a)) * say(len)) / 2.0), a)
d24@ for (e24 in yinele(diz((-1.0), 1.0))) {
var e: Any? = e24
cm(k, "add", cm(G, "box", 0.12, 0.2, art(len, 0.02), 0.03), ob(M, "paint"), 15984854.0, ((say(e) * say(W)) / 2.0), (((-kotlin.math.sin(say(a))) * say(len)) / 2.0), ((kotlin.math.cos(say(a)) * say(len)) / 2.0), a)
}
Yok })
}
cm(k, "add", cm(G, "cap", 0.11, W, 10.0), ob(M, "roof"), col, 0.0, art(art(y, rise), 0.16), 0.0, 0.0, 0.0, (Math.PI / 2.0))
var sh: Any? = yeni("Shape")
cm(sh, "moveTo", ((-say(d)) / 2.0), 0.0)
cm(sh, "lineTo", (say(d) / 2.0), 0.0)
cm(sh, "lineTo", 0.0, rise)
cm(sh, "closePath")
var eg: Any? = yeni("ExtrudeGeometry", sh, nes("depth", (say(w) - 0.1), "bevelEnabled", false))
cm(eg, "computeVertexNormals")
boxUV(eg, 0.5)
cm(k, "add", eg, wallMat, wallCol, ((-(say(w) - 0.1)) / 2.0), y, 0.0, 0.0, (Math.PI / 2.0), 0.0)
return Yok
}
val gable_f = Fn { a_ -> gable(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7), a_.al(8)) }

fun win(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var ry: Any? = a4_
var w: Any? = a5_
var h: Any? = a6_
var o: Any? = (if (a7_ === Yok) nes() else a7_)
cm(k, "at", x, y, z, ry, Fn f25@{ a_ -> 
var k: Any? = a_.al(0)
var f: Any? = veya(ob(o, "frame")) { 16775404.0 }
cm(k, "add", cm(G, "box", w, h, 0.06, 0.01), ob(M, "glass"), 2837084.0, 0.0, 0.0, 0.01)
cm(k, "add", cm(G, "box", (say(w) * 0.9), (say(h) * 0.4), 0.03, 0.01), ob(M, "lamp"), 16767392.0, 0.0, ((-say(h)) * 0.24), 0.028)
d26@ for (e26 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e26
cm(k, "add", cm(G, "box", 0.09, art(h, 0.16), 0.14), ob(M, "paint"), f, ((say(s) * say(w)) / 2.0), 0.0, 0.04)
cm(k, "add", cm(G, "box", art(w, 0.2), 0.09, 0.14), ob(M, "paint"), f, 0.0, ((say(s) * say(h)) / 2.0), 0.04)
}
cm(k, "add", cm(G, "box", 0.05, h, 0.1), ob(M, "paint"), f, 0.0, 0.0, 0.04)
cm(k, "add", cm(G, "box", w, 0.05, 0.1), ob(M, "paint"), f, 0.0, (say(h) * 0.08), 0.04)
cm(k, "add", cm(G, "box", art(w, 0.34), 0.08, 0.26), ob(M, "stone"), 15261648.0, 0.0, (((-say(h)) / 2.0) - 0.07), 0.1)
if (dogru(ob(o, "shut"))) {
d27@ for (e27 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e27
run {
var i: Any? = 0.0
d28@ while ((say(i) < 6.0)) {
cm(k, "add", cm(G, "box", (say(w) * 0.42), (say(h) / 6.4), 0.05, 0.015), ob(M, "paint"), ob(o, "shut"), (say(s) * ((say(w) / 2.0) + (say(w) * 0.25))), (((-say(h)) / 2.0) + ((say(art(i, 0.5)) * say(h)) / 6.0)), 0.05, 0.3)
i = say(i) + 1.0
}
}
}
}
if (dogru(ob(o, "flowers"))) {
cm(k, "add", cm(G, "box", art(w, 0.1), 0.18, 0.24), ob(M, "wood"), 10118712.0, 0.0, (((-say(h)) / 2.0) - 0.02), 0.22)
run {
var i: Any? = 0.0
d29@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "sph", 0.075, 10.0), ob(M, "matte"), ob(diz(15221567.0, 16777215.0, 16748469.0, 16763196.0), (say(i) % 4.0)), (((say(i) / 8.0) - 0.5) * say(w)), art(((-say(h)) / 2.0), rr(0.1, 0.2)), art(0.22, rr((-0.07), 0.09)))
cm(k, "add", cm(G, "sph", 0.07, 8.0), ob(M, "matte"), 5147188.0, ((((say(i) / 8.0) - 0.5) * say(w)) + 0.04), (((-say(h)) / 2.0) + 0.08), 0.24)
i = say(i) + 1.0
}
}
}
Yok })
return Yok
}
val win_f = Fn { a_ -> win(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7)) }

fun door(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var z: Any? = a2_
var ry: Any? = a3_
var w: Any? = a4_
var h: Any? = a5_
var col: Any? = a6_
var y: Any? = (if (a7_ === Yok) 0.0 else a7_)
cm(k, "at", x, y, z, ry, Fn f30@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", w, h, 0.1), ob(M, "wood"), col, 0.0, (say(h) / 2.0), 0.03)
d31@ for (e31 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e31
cm(k, "add", cm(G, "box", 0.13, art(h, 0.13), 0.2), ob(M, "paint"), 15787216.0, (say(s) * ((say(w) / 2.0) + 0.05)), (say(h) / 2.0), 0.04)
}
cm(k, "add", cm(G, "box", art(w, 0.36), 0.14, 0.24), ob(M, "paint"), 15787216.0, 0.0, art(h, 0.06), 0.05)
cm(k, "add", cm(G, "sph", 0.05, 12.0), ob(M, "gold"), 16765040.0, (say(w) * 0.34), (say(h) * 0.48), 0.12)
cm(k, "add", cm(G, "box", (say(w) * 0.5), (say(h) * 0.26), 0.04, 0.02), ob(M, "glass"), 3495530.0, 0.0, (say(h) * 0.74), 0.08)
cm(k, "add", cm(G, "box", art(w, 0.5), 0.12, 0.6), ob(M, "stone"), 13616306.0, 0.0, 0.06, 0.34)
Yok })
return Yok
}
val door_f = Fn { a_ -> door(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7)) }

fun awning(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok, a8_: Any? = Yok, a9_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var ry: Any? = a4_
var w: Any? = a5_
var d: Any? = a6_
var c1: Any? = a7_
var c2: Any? = a8_
var drop: Any? = (if (a9_ === Yok) 0.5 else a9_)
var n: Any? = yuvarla((say(w) / 0.34))
var nx: Any? = (say(n) * 4.0)
var nz: Any? = 7.0
var g: Any? = cm(yeni("PlaneGeometry", 1.0, 1.0, nx, nz), "toNonIndexed")
var p: Any? = ob(ob(g, "attributes"), "position")
var col: Any? = yeni("Float32Array", (say(ob(p, "count")) * 3.0))
var A: Any? = yeni("Color", tintOf(c1))
var B: Any? = yeni("Color", c2)
run {
var t: Any? = 0.0
d32@ while (kiyas("<", t, ob(p, "count"))) {
var cx: Any? = ((say(art(art(cm(p, "getX", t), cm(p, "getX", art(t, 1.0))), cm(p, "getX", art(t, 2.0)))) / 3.0) + 0.5)
var c: Any? = (if (dogru((kotlin.math.floor((say(cx) * say(n))) % 2.0))) A else B)
run {
var q: Any? = 0.0
d33@ while ((say(q) < 3.0)) {
ata(col, (say(art(t, q)) * 3.0), ob(c, "r"))
ata(col, ((say(art(t, q)) * 3.0) + 1.0), ob(c, "g"))
ata(col, ((say(art(t, q)) * 3.0) + 2.0), ob(c, "b"))
q = say(q) + 1.0
}
}
t = art(t, 3.0)
}
}
run {
var i: Any? = 0.0
d34@ while (kiyas("<", i, ob(p, "count"))) {
var u: Any? = art(cm(p, "getX", i), 0.5)
var v: Any? = (0.5 - say(cm(p, "getY", i)))
var s: Any? = enk(1.0, (say(v) / 0.84))
var e: Any? = (if ((say(v) > 0.84)) ((say(v) - 0.84) / 0.16) else 0.0)
cm(p, "setXYZ", i, ((say(u) - 0.5) * say(w)), (((-say(drop)) * us(say(s), 1.25)) - (say(e) * (0.1 + (0.14 * kotlin.math.abs(kotlin.math.sin(((say(u) * say(n)) * Math.PI))))))), (say(s) * say(d)))
i = say(i) + 1.0
}
}
cm(g, "deleteAttribute", "normal")
var gi: Any? = cm(T, "mergeVertices", g, 0.0001)
cm(gi, "computeVertexNormals")
var gg: Any? = cm(gi, "toNonIndexed")
cm(gg, "setAttribute", "color", yeni("BufferAttribute", col, 3.0))
cm(k, "at", x, y, z, ry, Fn f35@{ a_ -> 
var k: Any? = a_.al(0)
return@f35 cm(k, "add", gg, ob(M, "cloth"), 0.0)
Yok })
return Yok
}
val awning_f = Fn { a_ -> awning(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7), a_.al(8), a_.al(9)) }

fun barrel(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var s: Any? = (if (a4_ === Yok) 1.0 else a4_)
var col: Any? = (if (a5_ === Yok) 10117684.0 else a5_)
cm(k, "add", cm(G, "lathe", diz(diz(0.24, 0.0), diz(0.31, 0.2), diz(0.33, 0.36), diz(0.31, 0.54), diz(0.24, 0.72)), 20.0), ob(M, "wood"), col, x, y, z, 0.0, 0.0, 0.0, s)
cm(k, "add", cm(G, "cyl", 0.24, 0.24, 0.03, 20.0), ob(M, "wood"), 8014374.0, x, art(y, (0.69 * say(s))), z, 0.0, 0.0, 0.0, s)
d36@ for (e36 in yinele(diz(0.14, 0.56))) {
var h: Any? = e36
cm(k, "add", cm(G, "tor", 0.31, 0.02, 24.0), ob(M, "metal"), 7171440.0, x, art(y, (say(h) * say(s))), z, (Math.PI / 2.0), 0.0, 0.0, s)
}
return Yok
}
val barrel_f = Fn { a_ -> barrel(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun crate(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var ry: Any? = a4_
var fill: Any? = a5_
var s: Any? = (if (a6_ === Yok) 1.0 else a6_)
cm(k, "at", x, y, z, ry, Fn f37@{ a_ -> 
var k: Any? = a_.al(0)
d38@ for (e38 in yinele(diz(0.09, 0.23, 0.37))) {
var h: Any? = e38
d39@ for (e39 in yinele(diz((-1.0), 1.0))) {
var e: Any? = e39
cm(k, "add", cm(G, "box", (0.8 * say(s)), (0.11 * say(s)), 0.04, 0.012), ob(M, "wood"), 13212254.0, 0.0, (say(h) * say(s)), ((say(e) * 0.27) * say(s)))
cm(k, "add", cm(G, "box", 0.04, (0.11 * say(s)), (0.54 * say(s)), 0.012), ob(M, "wood"), 12422482.0, ((say(e) * 0.4) * say(s)), (say(h) * say(s)), 0.0)
}
}
cm(k, "add", cm(G, "box", (0.8 * say(s)), 0.04, (0.54 * say(s)), 0.01), ob(M, "wood"), 11041349.0, 0.0, 0.03, 0.0)
if (dogru(fill)) {
run {
var i: Any? = 0.0
d40@ while ((say(i) < 15.0)) {
var px: Any? = (((((say(i) % 5.0) / 4.0) - 0.5) * 0.6) * say(s))
var pz: Any? = ((((kotlin.math.floor((say(i) / 5.0)) / 2.0) - 0.5) * 0.36) * say(s))
var py: Any? = ((0.36 + (say(rnd()) * 0.08)) * say(s))
if (es(fill, "berry")) {
cm(k, "add", berryGeo(9.0), ob(M, "berry"), 16777215.0, px, py, pz, rr((-1.0), 1.0), rr(0.0, 6.0), rr((-1.0), 1.0), (0.1 * say(s)))
} else {
cm(k, "add", cm(G, "sph", (0.085 * say(s)), 12.0), ob(M, "paint"), fill, px, py, pz)
}
i = say(i) + 1.0
}
}
}
Yok })
return Yok
}
val crate_f = Fn { a_ -> crate(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun pot(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var z: Any? = a2_
var s: Any? = a3_
var cols: Any? = a4_
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.2, 0.0), diz(0.27, 0.3), diz(0.32, 0.36), diz(0.27, 0.36)), 20.0), ob(M, "roof"), 13199423.0, x, 0.0, z, 0.0, 0.0, 0.0, s)
run {
var i: Any? = 0.0
d41@ while ((say(i) < 16.0)) {
var a: Any? = (say(rnd()) * 6.3)
var r: Any? = (say(rnd()) * 0.3)
cm(k, "add", cm(G, "sph", rr(0.07, 0.12), 9.0), ob(M, "matte"), (if (dogru((say(i) % 3.0))) 5213239.0 else ob(cols, (say(i) % say(ob(cols, "length"))))), art(x, ((kotlin.math.cos(say(a)) * say(r)) * say(s))), ((0.42 + (say(rnd()) * 0.25)) * say(s)), art(z, ((kotlin.math.sin(say(a)) * say(r)) * say(s))), 0.0, 0.0, 0.0, s)
i = say(i) + 1.0
}
}
return Yok
}
val pot_f = Fn { a_ -> pot(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun jar(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var s: Any? = a4_
var col: Any? = (if (a5_ === Yok) 12720219.0 else a5_)
var lid: Any? = (if (a6_ === Yok) 16763432.0 else a6_)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.42, 0.0), diz(0.5, 0.07), diz(0.52, 0.2), diz(0.52, 0.8), diz(0.46, 0.95), diz(0.38, 1.02), diz(0.38, 1.08)), 32.0), ob(M, "glass"), col, x, y, z, 0.0, 0.0, 0.0, s)
cm(k, "add", cm(G, "lathe0", diz(diz(0.42, 1.06), diz(0.45, 1.08), diz(0.45, 1.26), diz(0.4, 1.31), diz(0.001, 1.33)), 32.0), ob(M, "metal"), lid, x, y, z, 0.0, 0.0, 0.0, s)
var lb: Any? = yeni("CylinderGeometry", 0.535, 0.535, 0.44, 24.0, 1.0, true, (-0.9), 1.8)
cm(k, "add", lb, ob(M, "cloth"), 16774370.0, x, art(y, (0.5 * say(s))), z, 0.0, 0.0, 0.0, s)
bigBerry(k, x, art(y, (0.5 * say(s))), art(z, (0.53 * say(s))), (0.17 * say(s)))
return Yok
}
val jar_f = Fn { a_ -> jar(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun chimney(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var h: Any? = a4_
cm(k, "add", cm(G, "box", 0.55, h, 0.55, 0.03), ob(M, "brick"), 11884090.0, x, art(y, (say(h) / 2.0)), z)
cm(k, "add", cm(G, "box", 0.72, 0.16, 0.72, 0.04), ob(M, "stone"), 14208443.0, x, art(y, h), z)
cm(k, "add", cm(G, "cyl", 0.16, 0.2, 0.3, 16.0), ob(M, "roof"), 11097391.0, x, art(art(y, h), 0.2), z)
return Yok
}
val chimney_f = Fn { a_ -> chimney(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun plinth(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var k: Any? = a0_
var w: Any? = a1_
var d: Any? = a2_
var col: Any? = (if (a3_ === Yok) 12168600.0 else a3_)
cm(k, "add", cm(G, "box", w, 0.36, d, 0.05), ob(M, "stone"), col, 0.0, 0.12, 0.0)
return Yok
}
val plinth_f = Fn { a_ -> plinth(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun yard(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var k: Any? = a0_
var w: Any? = a1_
var d: Any? = a2_
var col: Any? = (if (a3_ === Yok) 13220252.0 else a3_)
cm(k, "add", cm(G, "box", w, 0.12, d, 0.06), ob(M, "stone"), col, 0.0, 0.0, 0.0)
return Yok
}
val yard_f = Fn { a_ -> yard(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun lampPost(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var z: Any? = a2_
cm(k, "add", cm(yeni("CircleGeometry", 3.0, 32.0), "rotateX", ((-Math.PI) / 2.0)), ob(M, "pool"), 16777215.0, x, 0.13, z)
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.13, 0.0), diz(0.12, 0.14), diz(0.05, 0.24), diz(0.04, 1.2), diz(0.045, 2.1)), 14.0), ob(M, "paint"), 3103302.0, x, 0.0, z)
cm(k, "add", cm(G, "sph", 0.17, 18.0), ob(M, "lamp"), 16769708.0, x, 2.24, z)
cm(k, "add", cm(G, "lathe", diz(diz(0.24, 0.0), diz(0.12, 0.14), diz(0.001, 0.2)), 20.0), ob(M, "paint"), 3103302.0, x, 2.32, z)
return Yok
}
val lampPost_f = Fn { a_ -> lampPost(a_.al(0), a_.al(1), a_.al(2)) }

fun signBoard(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var w: Any? = a4_
var h: Any? = a5_
var col: Any? = a6_
cm(k, "add", cm(G, "box", w, h, 0.12, 0.08), ob(M, "wood"), col, x, y, z)
cm(k, "add", cm(G, "box", (say(w) - 0.16), (say(h) - 0.16), 0.06, 0.05), ob(M, "paint"), 16774108.0, x, y, art(z, 0.05))
return Yok
}
val signBoard_f = Fn { a_ -> signBoard(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun C(a0_: Any? = Yok): Any? {
var h: Any? = a0_
return yeni("Color", h)
}
val C_f = Fn { a_ -> C(a_.al(0)) }

fun treeBranches(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var k: Any? = a0_
var mat: Any? = a1_
var col: Any? = a2_
var s: Any? = a3_
cm(k, "add", cm(G, "lathe0", diz(diz(0.42, (-0.2)), diz(0.3, 0.25), diz(0.22, 0.9), diz(0.19, 1.7), diz(0.13, 2.3)), 14.0), mat, col, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, s)
var tips: Any? = diz(diz(0.0, 3.1, 0.0, 1.05))
run {
var i: Any? = 0.0
d123@ while ((say(i) < 6.0)) {
var a: Any? = art((say(i) * 1.05), rr((-0.2), 0.2))
var r: Any? = rr(0.95, 1.35)
var h: Any? = rr(2.2, 3.1)
var y0: Any? = rr(1.1, 1.9)
cm(k, "add", cm(G, "tube", diz(diz(0.0, y0, 0.0), diz(((kotlin.math.cos(say(a)) * say(r)) * 0.5), art(y0, ((say(h) - say(y0)) * 0.4)), ((kotlin.math.sin(say(a)) * say(r)) * 0.5)), diz((kotlin.math.cos(say(a)) * say(r)), h, (kotlin.math.sin(say(a)) * say(r)))), 0.07, 8.0, 7.0), mat, col, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, s)
cm(tips, "push", diz((kotlin.math.cos(say(a)) * say(r)), h, (kotlin.math.sin(say(a)) * say(r)), rr(0.72, 0.95)))
i = say(i) + 1.0
}
}
return cm(tips, "map", Fn f124@{ a_ -> 
var t: Any? = a_.al(0)
return@f124 cm(t, "map", Fn f125@{ a_ -> 
var v: Any? = a_.al(0)
return@f125 (say(v) * say(s))
Yok })
Yok })
}
val treeBranches_f = Fn { a_ -> treeBranches(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun foliage(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? {
var k: Any? = a0_
var mat: Any? = a1_
var col: Any? = a2_
var tips: Any? = a3_
var size: Any? = a4_
var n: Any? = a5_
var spread: Any? = (if (a6_ === Yok) 1.0 else a6_)
var cy: Any? = Yok
cy = (say(cm(tips, "reduce", Fn f126@{ a_ -> 
var a: Any? = a_.al(0)
var t: Any? = a_.al(1)
return@f126 art(a, ob(t, 1.0))
Yok }, 0.0)) / say(ob(tips, "length")))
var dir: Any? = yeni("Vector3")
run {
var i: Any? = 0.0
d127@ while (kiyas("<", i, n)) {
var t: Any? = ob(tips, (say(i) % say(ob(tips, "length"))))
var u: Any? = ((say(rnd()) * 2.0) - 1.0)
var a: Any? = (say(rnd()) * 6.283)
var q: Any? = kotlin.math.sqrt((1.0 - (say(u) * say(u))))
var r: Any? = (((say(ob(t, 3.0)) * say(spread)) * 0.82) * kotlin.math.cbrt(say(rr(0.45, 1.0))))
var x: Any? = art(ob(t, 0.0), ((say(q) * kotlin.math.cos(say(a))) * say(r)))
var y: Any? = art(ob(t, 1.0), ((say(u) * say(r)) * 0.85))
var z: Any? = art(ob(t, 2.0), ((say(q) * kotlin.math.sin(say(a))) * say(r)))
var g: Any? = yeni("PlaneGeometry", (say(size) * say(rr(0.55, 0.8))), (say(size) * say(rr(0.55, 0.8))))
cm(g, "rotateX", rr((-1.2), 1.2))
cm(g, "rotateY", (say(rnd()) * 6.28))
cm(cm(dir, "set", x, (((say(y) - say(cy)) * 1.1) + 0.7), z), "normalize")
var N0: Any? = ob(ob(g, "attributes"), "normal")
run {
var j: Any? = 0.0
d128@ while ((say(j) < 4.0)) {
cm(N0, "setXYZ", j, ob(dir, "x"), ob(dir, "y"), ob(dir, "z"))
j = say(j) + 1.0
}
}
var sh: Any? = (say(lerp(0.62, 1.1, clamp((((say(y) - say(cy)) / 2.0) + 0.5), 0.0, 1.0))) * say(rr(0.9, 1.08)))
var c: Any? = cm(yeni("Color", col), "multiplyScalar", sh)
cm(k, "add", g, mat, c, x, y, z)
i = say(i) + 1.0
}
}
return Yok
}
val foliage_f = Fn { a_ -> foliage(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun rockGeo(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var r: Any? = a0_
var flat: Any? = (if (a1_ === Yok) 0.8 else a1_)
var n: Any? = (if (a2_ === Yok) 30.0 else a2_)
var P: Any? = diz()
run {
var i: Any? = 0.0
d129@ while ((say(i) < 13.0)) {
var u: Any? = ((say(rnd()) * 2.0) - 1.0)
var a: Any? = (say(rnd()) * 6.283)
var q: Any? = kotlin.math.sqrt((1.0 - (say(u) * say(u))))
cm(P, "push", diz((say(q) * kotlin.math.cos(say(a))), u, (say(q) * kotlin.math.sin(say(a))), rr(0.7, 0.92)))
i = say(i) + 1.0
}
}
var g: Any? = yeni("SphereGeometry", 1.0, n, yuvarla((say(n) * 0.7)))
var p: Any? = ob(ob(g, "attributes"), "position")
run {
var i: Any? = 0.0
d130@ while (kiyas("<", i, ob(p, "count"))) {
var x: Any? = cm(p, "getX", i)
var y: Any? = cm(p, "getY", i)
var z: Any? = cm(p, "getZ", i)
var d: Any? = 1.0
d131@ for (e131 in yinele(P)) {
var q: Any? = e131
var c: Any? = (((say(x) * say(ob(q, 0.0))) + (say(y) * say(ob(q, 1.0)))) + (say(z) * say(ob(q, 2.0))))
if ((say(c) > 0.05)) {
var e: Any? = (say(ob(q, 3.0)) / say(c))
if (kiyas("<", e, art(d, 0.12))) {
d = (enk(say(d), say(e)) - (0.02 * say(smooth(0.12, 0.0, kotlin.math.abs((say(d) - say(e)))))))
}
}
}
d = say(d) * ((1.0 + ((0.025 * kotlin.math.sin(((say(x) * 9.0) + 1.0))) * kotlin.math.cos(((say(z) * 8.0) + (say(y) * 7.0))))))
cm(p, "setXYZ", i, ((say(x) * say(d)) * say(r)), (((say(y) * say(d)) * say(r)) * say(flat)), ((say(z) * say(d)) * say(r)))
i = say(i) + 1.0
}
}
cm(g, "computeVertexNormals")
return boxUV(g, 0.6)
}
val rockGeo_f = Fn { a_ -> rockGeo(a_.al(0), a_.al(1), a_.al(2)) }

fun log(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var r: Any? = a4_
var L: Any? = a5_
var ry: Any? = (if (a6_ === Yok) 0.0 else a6_)
cm(k, "at", x, y, z, ry, Fn f132@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "cyl", r, (say(r) * 1.04), L, 22.0), ob(M, "bark"), 9266500.0, 0.0, 0.0, 0.0, 0.0, 0.0, (Math.PI / 2.0))
d133@ for (e133 in yinele(diz((-1.0), 1.0))) {
var e: Any? = e133
cm(k, "add", cm(G, "cyl", (say(r) * 0.93), (say(r) * 0.93), 0.02, 22.0), ob(M, "matte"), 14463610.0, (say(e) * ((say(L) / 2.0) + 0.006)), 0.0, 0.0, 0.0, 0.0, (Math.PI / 2.0))
d134@ for (e134 in yinele(diz(0.35, 0.65))) {
var q: Any? = e134
cm(k, "add", cm(G, "tor", (say(r) * say(q)), 0.008, 20.0), ob(M, "matte"), 11896142.0, (say(e) * ((say(L) / 2.0) + 0.016)), 0.0, 0.0, 0.0, (Math.PI / 2.0))
}
}
Yok })
return Yok
}
val log_f = Fn { a_ -> log(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun mushroom(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var k: Any? = a0_
var x: Any? = a1_
var z: Any? = a2_
var s: Any? = a3_
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.05, 0.0), diz(0.035, 0.1), diz(0.04, 0.16)), 14.0), ob(M, "matte"), 16774111.0, x, 0.0, z, 0.0, 0.0, 0.0, s)
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.12), diz(0.13, 0.13), diz(0.11, 0.2), diz(0.001, 0.25)), 18.0), ob(M, "paint"), 14169900.0, x, 0.0, z, 0.0, 0.0, 0.0, s)
run {
var i: Any? = 0.0
d135@ while ((say(i) < 5.0)) {
cm(k, "add", cm(G, "sph", 0.017, 7.0), ob(M, "matte"), 16777215.0, art(x, ((kotlin.math.cos((say(i) * 1.3)) * 0.075) * say(s))), (0.215 * say(s)), art(z, ((kotlin.math.sin((say(i) * 1.3)) * 0.075) * say(s))))
i = say(i) + 1.0
}
}
return Yok
}
val mushroom_f = Fn { a_ -> mushroom(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun isOb(a0_: Any? = Yok): Any? {
var v: Any? = a0_
return (es(turu(v), "string") && es(cm(v, "slice", 0.0, 3.0), "ob:"))
}
val isOb_f = Fn { a_ -> isOb(a_.al(0)) }

fun makeObstacles(): Any? {
d152@ for (e152 in anahtarlar(OBM)) {
var t: Any? = e152
var k: Any? = yeni("Kit")
cm(OBM, t, k)
ata(obI, t, cm(diz(Yay(cm(ob(k, "parts"), "keys"))), "map", Fn f153@{ a_ -> 
var m: Any? = a_.al(0)
return@f153 inst(cm(k, "geo", m), m, OBMAX, true)
Yok }))
}
return Yok
}
val makeObstacles_f = Fn { a_ -> makeObstacles() }

fun obSize(a0_: Any? = Yok): Any? {
var o: Any? = a0_
var q: Any? = ob(ob(OBSTACLES_DB, ob(o, "t")), "size")
return (if (dogru((say(ob(o, "r")) % 2.0))) diz(ob(q, 1.0), ob(q, 0.0)) else q)
}
val obSize_f = Fn { a_ -> obSize(a_.al(0)) }

fun obCenter(a0_: Any? = Yok): Any? {
var o: Any? = a0_
return center_f.cagir(ob(o, "cx"), ob(o, "cz"), Yay(obSize(o)))
}
val obCenter_f = Fn { a_ -> obCenter(a_.al(0)) }

fun obFind(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return cm(ob(GAME, "obstacles"), "find", Fn f154@{ a_ -> 
var o: Any? = a_.al(0)
return@f154 es(("ob:" + yaz(ob(o, "id"))), id)
Yok })
}
val obFind_f = Fn { a_ -> obFind(a_.al(0)) }

fun drawObs(a0_: Any? = Yok): Any? {
var now: Any? = a0_
var n: Any? = nes()
d155@ for (e155 in anahtarlar(obI)) {
var t: Any? = e155
ata(n, t, 0.0)
}
d156@ for (e156 in yinele(ob(GAME, "obstacles"))) {
var o: Any? = e156
if (((es(ob(n, ob(o, "t")), Yok) || kiyas(">=", ob(n, ob(o, "t")), OBMAX)) || (dogru(fin) && kiyas(">", ob(obCenter(o), 1.0), roadZ(0.0))))) {
continue@d156
}
val p157: Any? = obCenter(o)
var x: Any? = sira(p157, 0)
var z: Any? = sira(p157, 1)
var v: Any? = (0.92 + ((say(ob(o, "id")) % 5.0) * 0.04))
var s: Any? = v
var rx: Any? = 0.0
var rz: Any? = 0.0
var dy: Any? = 0.0
if ((!es(ob(o, "hp"), Yok))) {
var p: Any? = clamp((1.0 - (say(ob(o, "hp")) / say(obNeed(o)))), 0.0, 1.0)
var q: Any? = (say(cm(G_performance, "now")) - say(veya(ob(o, "hitT")) { (-10000.0) }))
var sh: Any? = (if ((say(q) < 320.0)) ((kotlin.math.sin((say(q) * 0.045)) * (1.0 - (say(q) / 320.0))) * 0.07) else 0.0)
rz = art(sh, (if (es(ob(o, "t"), "agac")) ((say(p) * say(p)) * 0.3) else 0.0))
if ((!es(ob(o, "t"), "agac"))) {
s = say(s) * ((1.0 - (say(p) * 0.42)))
}
}
var i: Any? = arttir(n, ob(o, "t"), 1.0, false)
d158@ for (e158 in yinele(ob(obI, ob(o, "t")))) {
var m: Any? = e158
setM(m, i, x, dy, z, (((say(ob(o, "r")) * Math.PI) / 2.0) + (if (es(ob(o, "t"), "kalas")) 0.0 else ((say(ob(o, "id")) * 1.7) % 6.28))), s, s, rx, rz)
}
}
d159@ for (e159 in anahtarlar(obI)) {
var t: Any? = e159
d160@ for (e160 in yinele(ob(obI, t))) {
var m: Any? = e160
ata(m, "count", ob(n, t))
ata(m, "visible", (say(ob(n, t)) > 0.0))
ata(ob(m, "instanceMatrix"), "needsUpdate", true)
}
}
return Yok
}
val drawObs_f = Fn { a_ -> drawObs(a_.al(0)) }

fun addOb(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var t: Any? = a0_
var free: Any? = a1_
var pred: Any? = a2_
var q: Any? = ob(ob(OBSTACLES_DB, t), "size")
var r: Any? = (if ((rastgele() < 0.5)) 0.0 else 1.0)
val p161: Any? = (if (dogru(r)) diz(ob(q, 1.0), ob(q, 0.0)) else q)
var w: Any? = sira(p161, 0)
var d: Any? = sira(p161, 1)
run {
var i: Any? = 0.0
d162@ while ((say(i) < 90.0)) {
run gd162@{
var cx: Any? = art(ob(area, 0.0), kotlin.math.floor((rastgele() * (((say(ob(area, 2.0)) - say(ob(area, 0.0))) - say(w)) + 1.0))))
var cz: Any? = art(ob(area, 1.0), kotlin.math.floor((rastgele() * (((say(ob(area, 3.0)) - say(ob(area, 1.0))) - say(d)) + 1.0))))
if (((dogru(free) && (kotlin.math.abs((say(cx) - 15.0)) < 4.0)) && (kotlin.math.abs((say(cz) - 14.0)) < 4.0))) {
return@gd162
}
if ((!dogru(isFree(cx, cz, w, d)) || (dogru(pred) && !dogru(cal(pred, cx, cz))))) {
return@gd162
}
var o: Any? = nes("id", ata(GAME, "obsId", art(veya(ob(GAME, "obsId")) { 0.0 }, 1.0)), "t", t, "cx", cx, "cz", cz, "r", r)
cm(ob(GAME, "obstacles"), "push", o)
mark(("ob:" + yaz(ob(o, "id"))), cx, cz, w, d)
return o
}
i = say(i) + 1.0
}
}
return null
}
val addOb_f = Fn { a_ -> addOb(a_.al(0), a_.al(1), a_.al(2)) }

fun loadObs(): Any? {
var L: Any? = ob(GAME, "obstacles")
ata(GAME, "obstacles", diz())
if (!dogru(genel("Array.isArray", L))) {
var n: Any? = 0.0
run {
var x: Any? = ob(area, 0.0)
d163@ while (kiyas("<", x, ob(area, 2.0))) {
run {
var z: Any? = ob(area, 1.0)
d164@ while (kiyas("<", z, ob(area, 3.0))) {
if (!dogru(cm(blocked, "has", key(x, z)))) {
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
d165@ while ((say(i) > 0.0)) {
addOb(pickOb(), true)
i = say(i) + -1.0
}
}
return Yok
}
d166@ for (e166 in yinele(L)) {
var o: Any? = e166
if (!dogru(ob(OBSTACLES_DB, ob(o, "t")))) {
continue@d166
}
val p167: Any? = obSize(o)
var w: Any? = sira(p167, 0)
var d: Any? = sira(p167, 1)
if (dogru(isFree(ob(o, "cx"), ob(o, "cz"), w, d))) {
cm(ob(GAME, "obstacles"), "push", o)
mark(("ob:" + yaz(ob(o, "id"))), ob(o, "cx"), ob(o, "cz"), w, d)
}
}
return Yok
}
val loadObs_f = Fn { a_ -> loadObs() }

fun removeOb(a0_: Any? = Yok): Any? {
var o: Any? = a0_
val p168: Any? = obCenter(o)
var x: Any? = sira(p168, 0)
var z: Any? = sira(p168, 1)
var rock: Any? = ((es(ob(o, "t"), "tas") || es(ob(o, "t"), "kaya")) || es(ob(o, "t"), "hazine"))
unmark(("ob:" + yaz(ob(o, "id"))))
cm(ob(GAME, "obstacles"), "splice", cm(ob(GAME, "obstacles"), "indexOf", o), 1.0)
var c: Any? = (if (dogru(rock)) diz(11775138.0, 9406592.0, 13617600.0) else diz(9266500.0, 14463610.0, 7319106.0))
burst(x, z, c, 26.0, 0.7)
if (es(obSel, o)) {
closeOb()
}
if (dogru(ob(labels, ("ob" + yaz(ob(o, "id")))))) {
cm(ob(ob(labels, ("ob" + yaz(ob(o, "id")))), "e"), "remove")
sil(labels, ("ob" + yaz(ob(o, "id"))))
}
return Yok
}
val removeOb_f = Fn { a_ -> removeOb(a_.al(0)) }

fun openOb(a0_: Any? = Yok): Any? {
var o: Any? = a0_
return digAt(o)
}
val openOb_f = Fn { a_ -> openOb(a_.al(0)) }

fun openObOld(a0_: Any? = Yok): Any? {
var o: Any? = a0_
closeSheet()
obSel = o
playSystemBeep("click")
val p169: Any? = obSize(o)
var w: Any? = sira(p169, 0)
var d: Any? = sira(p169, 1)
val p170: Any? = obCenter(o)
var x: Any? = sira(p170, 0)
var z: Any? = sira(p170, 1)
ata(pad, "visible", true)
cm(ob(pad, "position"), "set", x, 0.12, z)
cm(ob(pad, "scale"), "set", (say(w) * say(CELL)), 1.0, (say(d) * say(CELL)))
cm(ob(ob(pad, "material"), "color"), "set", 16766287.0)
ata(ob(pad, "material"), "opacity", 0.5)
cm(ob(ob(G_document, "body"), "classList"), "add", "ob-open")
renderObBar(o)
return Yok
}
val openObOld_f = Fn { a_ -> openObOld(a_.al(0)) }

fun closeOb(): Any? {
if (!dogru(obSel)) {
return Yok
}
obSel = null
ata(pad, "visible", false)
cm(ob(ob(G_document, "body"), "classList"), "remove", "ob-open")
return Yok
}
val closeOb_f = Fn { a_ -> closeOb() }

fun person(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var o: Any? = a1_
var S: Any? = veya(ob(o, "skin")) { 15316108.0 }
if (dogru(ob(o, "sit"))) {
d171@ for (e171 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e171
cm(k, "add", cm(G, "tube", diz(diz((say(s) * 0.1), 0.6, (-0.02)), diz((say(s) * 0.11), 0.61, 0.2), diz((say(s) * 0.115), 0.57, 0.33), diz((say(s) * 0.115), 0.42, 0.37), diz((say(s) * 0.115), 0.2, 0.37)), 0.083, 18.0, 12.0), ob(M, "cloth"), ob(o, "pants"))
cm(k, "add", cm(G, "box", 0.15, 0.11, 0.27, 0.05), ob(M, "matte"), 4863270.0, (say(s) * 0.115), 0.155, 0.42)
}
} else {
if (!dogru(ob(o, "split"))) {
d172@ for (e172 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e172
cm(k, "add", cm(G, "cap", 0.085, 0.38, 12.0), ob(M, "cloth"), ob(o, "pants"), (say(s) * 0.11), 0.36, 0.0)
cm(k, "add", cm(G, "box", 0.15, 0.11, 0.27, 0.05), ob(M, "matte"), 4863270.0, (say(s) * 0.11), 0.06, 0.05)
}
}
}
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.5), diz(0.22, 0.53), diz(0.23, 0.75), diz(0.21, 1.0), diz(0.13, 1.16), diz(0.001, 1.2)), 24.0), ob(M, "cloth"), ob(o, "shirt"), 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.8)
if (dogru(ob(o, "apron"))) {
apronOn(k, ob(o, "apron"), cm(C(ob(o, "apron")), "multiplyScalar", 0.72))
}
if (!dogru(ob(o, "split"))) {
d173@ for (e173 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e173
if (dogru(ob(o, "hold"))) {
cm(k, "add", cm(G, "sph", 0.062, 14.0), ob(M, "cloth"), ob(o, "shirt"), (say(s) * 0.2), 1.03, 0.0)
cm(k, "add", cm(G, "tube", diz(diz((say(s) * 0.2), 1.03, 0.0), diz((say(s) * 0.285), 0.88, 0.08), diz((say(s) * 0.27), 0.8, 0.27)), 0.058, 10.0, 10.0), ob(M, "cloth"), ob(o, "shirt"))
cm(k, "add", cm(G, "sph", 0.066, 12.0), ob(M, "skin"), S, (say(s) * 0.262), 0.785, 0.33)
} else {
if (dogru(ob(o, "work"))) {
cm(k, "add", cm(G, "sph", 0.059, 14.0), ob(M, "cloth"), ob(o, "shirt"), (say(s) * 0.2), 1.04, 0.0)
cm(k, "add", cm(G, "tube", diz(diz((say(s) * 0.2), 1.04, 0.0), diz((say(s) * 0.27), 0.86, 0.14), diz((say(s) * 0.07), 0.79, (0.32 + (say(s) * 0.06)))), 0.058, 10.0, 10.0), ob(M, "cloth"), ob(o, "shirt"))
cm(k, "add", cm(G, "sph", 0.066, 12.0), ob(M, "skin"), S, (say(s) * 0.05), 0.79, (0.36 + (say(s) * 0.07)))
} else {
cm(k, "add", cm(G, "cap", 0.062, 0.34, 12.0), ob(M, "cloth"), ob(o, "shirt"), (say(s) * 0.27), 0.9, 0.06, (-0.35), 0.0, (say(s) * 0.22))
cm(k, "add", cm(G, "sph", 0.066, 12.0), ob(M, "skin"), S, (say(s) * 0.32), 0.69, 0.16)
}
}
}
}
cm(k, "add", cm(G, "cyl", 0.065, 0.075, 0.12, 14.0), ob(M, "skin"), S, 0.0, 1.2, 0.0)
cm(k, "add", cm(G, "sph", 0.19, 28.0), ob(M, "skin"), S, 0.0, 1.4, 0.0, 0.0, 0.0, 0.0, 1.0, 1.08, 1.0)
cm(k, "add", cm(G, "sph", 0.03, 10.0), ob(M, "skin"), S, 0.0, 1.38, 0.195)
d174@ for (e174 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e174
cm(k, "add", cm(G, "sph", 0.024, 10.0), ob(M, "paint"), 2759960.0, (say(s) * 0.07), 1.43, 0.172)
cm(k, "add", cm(G, "sph", 0.035, 10.0), ob(M, "skin"), 15241084.0, (say(s) * 0.11), 1.355, 0.145, 0.0, 0.0, 0.0, 1.0, 0.8, 0.5)
}
cm(k, "add", cm(G, "tor", 0.05, 0.01, 12.0, Math.PI), ob(M, "skin"), 10699324.0, 0.0, 1.345, 0.175, 0.0, 0.0, Math.PI)
if (dogru(ob(o, "hat"))) {
cm(k, "add", cm(G, "lathe", diz(diz(0.4, 0.0), diz(0.3, 0.02), diz(0.2, 0.05), diz(0.19, 0.15), diz(0.12, 0.22), diz(0.001, 0.23)), 28.0), ob(M, "cloth"), ob(o, "hat"), 0.0, 1.51, 0.0)
cm(k, "add", cm(G, "tor", 0.195, 0.02, 24.0), ob(M, "cloth"), 12597547.0, 0.0, 1.57, 0.0, (Math.PI / 2.0))
}
if ((dogru(ob(o, "under")) || (dogru(ob(o, "hat")) && !dogru(ob(o, "split"))))) {
cm(k, "add", yeni("SphereGeometry", 0.207, 28.0, 10.0, 0.0, 6.3, 1.22, 0.5), ob(M, "matte"), veya(veya(ob(o, "hair")) { ob(o, "beard") }) { 4861727.0 }, 0.0, 1.43, (-0.02), (-0.35), 0.0, 0.0, 1.0, 1.05, 1.02)
} else {
if (!dogru(ob(o, "hat"))) {
cm(k, "add", yeni("SphereGeometry", 0.21, (if (dogru(ob(o, "long"))) 56.0 else 24.0), (if (dogru(ob(o, "long"))) 28.0 else 14.0), 0.0, 6.3, 0.0, 1.7), ob(M, "matte"), veya(veya(ob(o, "hair")) { ob(o, "beard") }) { 4861727.0 }, 0.0, 1.43, (-0.025), (-0.35), 0.0, 0.0, 1.0, 1.05, 1.02)
}
}
folkExtra(k, o)
return Yok
}
val person_f = Fn { a_ -> person(a_.al(0), a_.al(1)) }

fun makeCart(): Any? {
var g: Any? = yeni("Group")
var k: Any? = yeni("Kit")
cm(k, "add", cm(G, "box", 2.7, 0.12, 1.5, 0.03), ob(M, "wood"), 10118712.0, (-0.2), 0.82, 0.0)
d175@ for (e175 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e175
cm(k, "add", cm(G, "box", 2.7, 0.5, 0.08, 0.03), ob(M, "wood"), 11879215.0, (-0.2), 1.12, (say(s) * 0.74))
cm(k, "add", cm(G, "box", 2.7, 0.08, 0.11, 0.02), ob(M, "wood"), 15777888.0, (-0.2), 1.38, (say(s) * 0.74))
}
cm(k, "add", cm(G, "box", 0.08, 0.5, 1.5, 0.03), ob(M, "wood"), 11879215.0, (-1.53), 1.12, 0.0)
var cv: Any? = cm(yeni("CylinderGeometry", 0.92, 0.92, 2.3, 28.0, 16.0, true, 0.0, Math.PI), "toNonIndexed")
var p: Any? = ob(ob(cv, "attributes"), "position")
var col: Any? = yeni("Float32Array", (say(ob(p, "count")) * 3.0))
var A: Any? = C(14498619.0)
var B: Any? = C(16774890.0)
run {
var i: Any? = 0.0
d176@ while (kiyas("<", i, ob(p, "count"))) {
var y: Any? = (say(art(art(cm(p, "getY", i), cm(p, "getY", art(i, 1.0))), cm(p, "getY", art(i, 2.0)))) / 3.0)
var q: Any? = (if (dogru((kotlin.math.floor(((say(art(y, 1.15)) / 2.3) * 8.0)) % 2.0))) A else B)
run {
var j: Any? = 0.0
d177@ while ((say(j) < 3.0)) {
cm(col, "set", diz(ob(q, "r"), ob(q, "g"), ob(q, "b")), (say(art(i, j)) * 3.0))
j = say(j) + 1.0
}
}
i = art(i, 3.0)
}
}
cm(cv, "setAttribute", "color", yeni("BufferAttribute", col, 3.0))
cm(cv, "rotateY", ((-Math.PI) / 2.0))
cm(cv, "rotateX", 0.0)
cm(cv, "rotateZ", (Math.PI / 2.0))
cm(cv, "computeBoundingBox")
if ((say(ob(ob(ob(cv, "boundingBox"), "max"), "y")) < 0.5)) {
cm(cv, "rotateX", Math.PI)
}
cm(k, "add", cv, ob(M, "cloth"), 0.0, (-0.4), 1.45, 0.0, 0.0, 0.0, 0.0, 1.0, 1.1, 0.86)
barrel(k, (-0.95), 0.88, 0.28, 0.8)
barrel(k, (-0.95), 0.88, (-0.32), 0.8)
crate(k, (-0.2), 0.88, 0.25, 0.0, 15786176.0, 0.8)
d178@ for (e178 in yinele(diz((-0.3), 0.1))) {
var z: Any? = e178
cm(k, "add", cm(G, "blob", 0.3, 0.03, 18.0), ob(M, "cloth"), 15127464.0, 0.15, 1.15, z, 0.0, 0.0, 0.0, 0.8, 1.0, 0.8)
}
cm(k, "add", cm(G, "box", 0.5, 0.1, 1.2, 0.03), ob(M, "wood"), 9067056.0, 0.95, 1.25, 0.0)
cm(k, "at", 1.0, 0.78, 0.0, (Math.PI / 2.0), Fn f179@{ a_ -> 
var k: Any? = a_.al(0)
return@f179 person(k, nes("shirt", 3111531.0, "pants", 5916210.0, "hat", 9067056.0, "sit", 1.0, "work", 1.0))
Yok })
d180@ for (e180 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e180
cm(k, "add", cm(G, "tube", diz(diz(1.1, 0.8, (say(s) * 0.5)), diz(2.0, 0.85, (say(s) * 0.42)), diz(3.1, 0.95, (say(s) * 0.4))), 0.045, 16.0), ob(M, "wood"), 9067056.0)
}
var D: Any? = 9273720.0
var L: Any? = 14998224.0
cm(k, "at", 2.75, 0.0, 0.0, 0.0, Fn f181@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "cap", 0.36, 0.85, 20.0), ob(M, "matte"), D, 0.0, 1.12, 0.0, 0.0, 0.0, (Math.PI / 2.0))
cm(k, "add", cm(G, "sph", 0.33, 20.0), ob(M, "matte"), L, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.6, 0.85, 0.9)
cm(k, "add", cm(G, "cap", 0.2, 0.5, 16.0), ob(M, "matte"), D, 0.68, 1.48, 0.0, 0.0, 0.0, (-0.6))
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.18, 0.06), diz(0.2, 0.22), diz(0.15, 0.42), diz(0.13, 0.55), diz(0.001, 0.62)), 20.0), ob(M, "matte"), D, 0.78, 1.84, 0.0, 0.0, 0.0, (-1.95))
cm(k, "add", cm(G, "sph", 0.14, 18.0), ob(M, "matte"), L, 1.27, 1.66, 0.0, 0.0, 0.0, 0.0, 1.1, 0.95, 0.95)
d182@ for (e182 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e182
cm(k, "add", cm(G, "sph", 0.033, 12.0), ob(M, "paint"), 1840402.0, 1.0, 1.86, (say(s) * 0.155))
cm(k, "add", cm(G, "sph", 0.1, 14.0), ob(M, "matte"), D, 0.74, 2.12, (say(s) * 0.11), (say(s) * 0.25), 0.0, 0.25, 0.55, 2.3, 0.8)
cm(k, "add", cm(G, "sph", 0.02, 8.0), ob(M, "matte"), 4864564.0, 1.39, 1.7, (say(s) * 0.06))
}
run {
var i: Any? = 0.0
d183@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "sph", 0.085, 10.0), ob(M, "matte"), 4865850.0, (0.8 - (say(i) * 0.08)), (1.98 - (say(i) * 0.085)), 0.0, 0.0, 0.0, 0.0, 0.8, 1.3, 0.55)
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "tube", diz(diz((-0.75), 1.25, 0.0), diz((-0.92), 1.05, 0.0), diz((-0.93), 0.7, 0.0)), 0.04, 10.0), ob(M, "matte"), D)
cm(k, "add", cm(G, "sph", 0.09, 10.0), ob(M, "matte"), 4865850.0, (-0.93), 0.65, 0.0, 0.0, 0.0, 0.0, 0.8, 1.6, 0.8)
cm(k, "add", cm(G, "tor", 0.32, 0.05, 24.0), ob(M, "matte"), 11879215.0, 0.5, 1.28, 0.0, 0.0, (Math.PI / 2.0), 0.3)
run {
var by: Any? = Yok
by = Fn f184@{ a_ -> 
var r: Any? = a_.al(0)
var l: Any? = a_.al(1)
var x: Any? = a_.al(2)
var c: Any? = a_.al(3)
var a: Any? = a_.al(4)
return@f184 cm(k, "add", yeni("CylinderGeometry", r, r, l, 40.0, 1.0, true, ((Math.PI / 2.0) - say(a)), (say(a) * 2.0)), ob(M, "cloth"), c, x, 1.12, 0.0, 0.0, 0.0, (Math.PI / 2.0))
Yok }
cal(by, 0.376, 0.58, (-0.06), 11879215.0, 1.42)
d185@ for (e185 in yinele(diz((-0.31), 0.19))) {
var x: Any? = e185
cal(by, 0.381, 0.05, x, 15784352.0, 1.42)
cal(by, 0.381, 0.02, art(x, (if ((say(x) < 0.0)) 0.05 else (-0.05))), 15784352.0, 1.42)
}
d186@ for (e186 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e186
run {
var i: Any? = 0.0
d187@ while ((say(i) < 8.0)) {
cm(k, "add", cm(G, "cap", 0.013, 0.05, 6.0), ob(M, "cloth"), 15784352.0, ((-0.32) + (say(i) * 0.0745)), 1.145, (say(s) * 0.378))
i = say(i) + 1.0
}
}
}
}
Yok })
cm(g, "add", cm(k, "build"))
d188@ for (e188 in yinele(diz(diz(0.33, 0.19), diz(0.33, (-0.19)), diz((-0.4), 0.19), diz((-0.4), (-0.19))))) {
val p189: Any? = e188
var x: Any? = sira(p189, 0)
var z: Any? = sira(p189, 1)
var l: Any? = yeni("Kit")
cm(l, "add", cm(G, "cap", 0.09, 0.6, 12.0), ob(M, "matte"), D, 0.0, (-0.38), 0.0)
cm(l, "add", cm(G, "cyl", 0.08, 0.1, 0.12, 14.0), ob(M, "matte"), 3813418.0, 0.0, (-0.79), 0.0)
var m: Any? = cm(l, "build")
cm(ob(m, "position"), "set", art(2.75, x), 0.86, z)
cm(g, "add", m)
cm(legs, "push", m)
}
d190@ for (e190 in yinele(diz(diz((-1.0), 0.9), diz((-1.0), (-0.9)), diz(0.7, 0.9), diz(0.7, (-0.9))))) {
val p191: Any? = e190
var x: Any? = sira(p191, 0)
var z: Any? = sira(p191, 1)
var w: Any? = yeni("Kit")
cm(w, "add", cm(G, "tor", 0.52, 0.06, 36.0), ob(M, "wood"), 7028768.0)
cm(w, "add", cm(G, "tor", 0.575, 0.022, 36.0), ob(M, "metal"), 7829372.0)
cm(w, "add", cm(G, "cyl", 0.11, 0.11, 0.18, 16.0), ob(M, "wood"), 15777888.0, 0.0, 0.0, 0.0, (Math.PI / 2.0))
run {
var i: Any? = 0.0
d192@ while ((say(i) < 5.0)) {
cm(w, "add", cm(G, "cyl", 0.03, 0.03, 1.02, 8.0), ob(M, "wood"), 10118712.0, 0.0, 0.0, 0.0, 0.0, 0.0, ((say(i) * Math.PI) / 5.0))
i = say(i) + 1.0
}
}
var m: Any? = cm(w, "build")
cm(ob(m, "position"), "set", x, 0.6, z)
cm(g, "add", m)
cm(wheels, "push", m)
}
cm(ob(g, "scale"), "setScalar", 0.95)
ata(g, "visible", false)
cm(scene, "add", g)
return g
}
val makeCart_f = Fn { a_ -> makeCart() }

fun inst(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var geo: Any? = a0_
var mat: Any? = a1_
var n: Any? = a2_
var cast: Any? = a3_
var im: Any? = yeni("InstancedMesh", geo, mat, n)
ata(im, "castShadow", cast)
ata(im, "receiveShadow", true)
ata(im, "frustumCulled", false)
run {
var i: Any? = 0.0
d193@ while (kiyas("<", i, n)) {
cm(im, "setMatrixAt", i, ZERO)
i = say(i) + 1.0
}
}
cm(scene, "add", im)
return im
}
val inst_f = Fn { a_ -> inst(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun makeForest(): Any? {
var spots: Any? = diz()
run {
var i: Any? = 0.0
d194@ while (((say(i) < 900.0) && (say(ob(spots, "length")) < 96.0))) {
run gd194@{
val i_d194: Any? = i
var a: Any? = (say(rnd()) * 6.283)
var d: Any? = rr(35.0, 76.0)
var x: Any? = ((kotlin.math.cos(say(a)) * say(d)) * 1.12)
var z: Any? = ((kotlin.math.sin(say(a)) * say(d)) * 1.05)
if ((((enb(kotlin.math.abs(say(x)), kotlin.math.abs(say(z))) < 35.4) || (kotlin.math.abs((say(z) - say(roadZ(x)))) < 5.5)) || dogru(cm(spots, "some", Fn f195@{ a_ -> 
var s: Any? = a_.al(0)
return@f195 (kotlin.math.hypot((say(ob(s, 0.0)) - say(x)), (say(ob(s, 1.0)) - say(z))) < 4.6)
Yok })))) {
return@gd194
}
cm(spots, "push", diz(x, z))
}
i = say(i) + 1.0
}
}
run {
var gx: Any? = (-32.0)
d196@ while ((say(gx) <= 32.0)) {
run {
var gz: Any? = (-32.0)
d197@ while ((say(gz) <= 32.0)) {
var x: Any? = art(gx, rr((-1.3), 1.3))
var z: Any? = art(gz, rr((-1.3), 1.3))
if (((kotlin.math.abs((say(z) - say(roadZ(x)))) > 5.2) && !dogru(inRect(ob(ob(FARM_AREAS, 0.0), "alan"), x, z, 2.4)))) {
cm(spots, "push", diz(x, z))
}
gz = art(gz, 4.4)
}
}
gx = art(gx, 4.4)
}
}
run {
var v: Any? = 0.0
d198@ while ((say(v) < 2.0)) {
val v_d198: Any? = v
var k: Any? = yeni("Kit")
var br: Any? = treeBranches(k, ob(M, "bark"), (if (dogru(v_d198)) 10126440.0 else 8215102.0), 1.25)
foliage(k, ob(M, "foliage"), 16777215.0, br, 1.55, (if (dogru(v_d198)) 190.0 else 240.0), (if (dogru(v_d198)) 1.0 else 1.2))
var list: Any? = Yok
list = cm(spots, "filter", Fn f199@{ a_ -> 
var alt1: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f199 es((say(i) % 2.0), v_d198)
Yok })
var a: Any? = inst(cm(k, "geo", ob(M, "bark")), ob(M, "bark"), say(ob(list, "length")), true)
var b: Any? = inst(cm(k, "geo", ob(M, "foliage")), ob(M, "foliage"), say(ob(list, "length")), true)
cm(list, "forEach", Fn f200@{ a_ -> 
val p201: Any? = a_.al(0)
var x: Any? = sira(p201, 0)
var z: Any? = sira(p201, 1)
var i: Any? = a_.al(1)
var s: Any? = (say(rr(1.25, 2.1)) * (if ((kiyas(">", z, roadZ(x)) && (enb(kotlin.math.abs(say(x)), kotlin.math.abs(say(z))) < 36.0))) 0.42 else 1.0))
var sy: Any? = (if (dogru(v_d198)) (say(s) * say(rr(1.15, 1.4))) else s)
var r: Any? = (say(rnd()) * 6.3)
var y: Any? = (say(hillH(x, z)) - 0.1)
d202@ for (e202 in yinele(diz(a, b))) {
var m: Any? = e202
setM(m, i, x, y, z, r, s, sy)
}
if ((enb(kotlin.math.abs(say(x)), kotlin.math.abs(say(z))) < 36.0)) {
cm(trees, "push", nes("x", x, "z", z, "y", y, "r", r, "s", s, "sy", sy, "i", i, "m", diz(a, b), "on", 1.0))
}
cm(b, "setColorAt", i, cm(C(16777215.0), "setRGB", rr(0.8, 1.15), rr(0.85, 1.05), rr(0.7, 0.95)))
Yok })
v = say(v) + 1.0
}
}
var rock: Any? = inst(paintGeo(cm(G, "blob", 0.6, 0.07, 18.0), 16777215.0), ob(M, "stone"), 40.0, true)
run {
var i: Any? = 0.0
d203@ while ((say(i) < 40.0)) {
run gd203@{
var a: Any? = (say(rnd()) * 6.28)
var d: Any? = rr(34.0, 52.0)
var x: Any? = ((kotlin.math.cos(say(a)) * say(d)) * 1.1)
var z: Any? = (kotlin.math.sin(say(a)) * say(d))
if (((kotlin.math.abs((say(z) - say(roadZ(x)))) < 3.6) || (enb(kotlin.math.abs(say(x)), kotlin.math.abs(say(z))) < 34.5))) {
return@gd203
}
setM(rock, i, x, hillH(x, z), z, (say(rnd()) * 6.0), rr(0.5, 1.6), rr(0.4, 1.0))
cm(rock, "setColorAt", i, C(11840672.0))
}
i = say(i) + 1.0
}
}
var fk: Any? = yeni("Kit")
cm(fk, "add", cm(G, "box", 0.16, 1.15, 0.16, 0.03), ob(M, "wood"), 16777215.0, 0.0, 0.5, 0.0)
d204@ for (e204 in yinele(diz(0.4, 0.82))) {
var y: Any? = e204
cm(fk, "add", cm(G, "box", 3.34, 0.13, 0.07, 0.02), ob(M, "wood"), 16777215.0, 1.67, y, 0.04, 0.0, 0.0, 0.0)
}
fence = inst(cm(fk, "geo", ob(M, "wood")), ob(M, "wood"), 90.0, true)
return Yok
}
val makeForest_f = Fn { a_ -> makeForest() }
