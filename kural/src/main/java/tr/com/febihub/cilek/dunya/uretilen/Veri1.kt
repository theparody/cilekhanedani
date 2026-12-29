// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

internal fun veri1() {
T = G_THREE
CELL = 2.0
N = 32.0
HALF = ((say(N) * say(CELL)) / 2.0)
MAX_TILES = 100.0
seed = 7.0
M = nes()
uT = nes("value", 0.0)
SEA = nes("snow", nes("value", 0.0), "grass", nes("c", V3(1.0, 1.0, 1.0), "m", nes("value", 0.0)), "leafy", nes("c", V3(1.0, 1.0, 1.0), "m", nes("value", 0.0)), "bloom", nes("c", V3(1.0, 1.0, 1.0), "m", nes("value", 0.0)))
G = nes("box", Fn f1@{ a_ -> 
var w: Any? = a_.al(0)
var h: Any? = a_.al(1)
var d: Any? = a_.al(2)
var r: Any? = (if (a_.al(3) === Yok) 0.04 else a_.al(3))
var s: Any? = (if (a_.al(4) === Yok) 0.5 else a_.al(4))
return@f1 boxUV(yeni("RoundedBoxGeometry", w, h, d, 1.0, enkL(r, (say(w) * 0.45), (say(h) * 0.45), (say(d) * 0.45))), s)
Yok }, "cyl", Fn f2@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
var h: Any? = a_.al(2)
var n: Any? = (if (a_.al(3) === Yok) 24.0 else a_.al(3))
return@f2 yeni("CylinderGeometry", a, b, h, n)
Yok }, "sph", Fn f3@{ a_ -> 
var r: Any? = a_.al(0)
var n: Any? = (if (a_.al(1) === Yok) 24.0 else a_.al(1))
return@f3 yeni("SphereGeometry", r, n, yuvarla((say(n) * 0.7)))
Yok }, "cap", Fn f4@{ a_ -> 
var r: Any? = a_.al(0)
var l: Any? = a_.al(1)
var n: Any? = (if (a_.al(2) === Yok) 12.0 else a_.al(2))
return@f4 yeni("CapsuleGeometry", r, l, 6.0, n)
Yok }, "tor", Fn f5@{ a_ -> 
var R: Any? = a_.al(0)
var r: Any? = a_.al(1)
var n: Any? = (if (a_.al(2) === Yok) 32.0 else a_.al(2))
var arc: Any? = (if (a_.al(3) === Yok) (Math.PI * 2.0) else a_.al(3))
return@f5 yeni("TorusGeometry", R, r, 10.0, n, arc)
Yok }, "lathe", Fn f6@{ a_ -> 
var pts: Any? = a_.al(0)
var n: Any? = (if (a_.al(1) === Yok) 32.0 else a_.al(1))
return@f6 yeni("LatheGeometry", cm(yeni("SplineCurve", cm(pts, "map", Fn f7@{ a_ -> 
var p: Any? = a_.al(0)
return@f7 yeni("Vector2", ob(p, 0.0), ob(p, 1.0))
Yok })), "getPoints", (say(ob(pts, "length")) * (if ((say(n) > 24.0)) 4.0 else 2.0))), n)
Yok }, "lathe0", Fn f8@{ a_ -> 
var pts: Any? = a_.al(0)
var n: Any? = (if (a_.al(1) === Yok) 32.0 else a_.al(1))
return@f8 yeni("LatheGeometry", cm(pts, "map", Fn f9@{ a_ -> 
var p: Any? = a_.al(0)
return@f9 yeni("Vector2", ob(p, 0.0), ob(p, 1.0))
Yok }), n)
Yok }, "tube", Fn f10@{ a_ -> 
var pts: Any? = a_.al(0)
var r: Any? = a_.al(1)
var seg: Any? = (if (a_.al(2) === Yok) 24.0 else a_.al(2))
var n: Any? = (if (a_.al(3) === Yok) 8.0 else a_.al(3))
return@f10 yeni("TubeGeometry", yeni("CatmullRomCurve3", cm(pts, "map", Fn f11@{ a_ -> 
var p: Any? = a_.al(0)
return@f11 yeni("Vector3", Yay(p))
Yok })), seg, r, n)
Yok }, "blob", Fn f12@{ a_ -> 
var r: Any? = a_.al(0)
var k: Any? = a_.al(1)
var n: Any? = (if (a_.al(2) === Yok) 20.0 else a_.al(2))
var g: Any? = yeni("SphereGeometry", r, n, n)
var p: Any? = ob(ob(g, "attributes"), "position")
run {
var i: Any? = 0.0
d13@ while (kiyas("<", i, ob(p, "count"))) {
var x: Any? = cm(p, "getX", i)
var y: Any? = cm(p, "getY", i)
var z: Any? = cm(p, "getZ", i)
var f: Any? = (1.0 + (say(k) * ((kotlin.math.sin((((say(x) * 5.0) / say(r)) + 1.0)) * kotlin.math.cos(((say(y) * 4.0) / say(r)))) + (kotlin.math.sin((((say(z) * 6.0) / say(r)) + ((say(y) * 3.0) / say(r)))) * 0.6))))
cm(p, "setXYZ", i, (say(x) * say(f)), (say(y) * say(f)), (say(z) * say(f)))
i = say(i) + 1.0
}
}
cm(g, "computeVertexNormals")
return@f12 g
Yok }, "tiles", Fn f14@{ a_ -> 
var w: Any? = a_.al(0)
var len: Any? = a_.al(1)
var nx: Any? = yuvarla((say(w) / 0.3))
var ny: Any? = enb(3.0, yuvarla((say(len) / 0.42)))
var sx: Any? = (say(nx) * 6.0)
var sy: Any? = (say(ny) * 3.0)
var g: Any? = yeni("PlaneGeometry", 1.0, 1.0, sx, sy)
var p: Any? = ob(ob(g, "attributes"), "position")
run {
var j: Any? = 0.0
d15@ while (kiyas("<=", j, sy)) {
run {
var i: Any? = 0.0
d16@ while (kiyas("<=", i, sx)) {
var u: Any? = (say(i) / say(sx))
var row: Any? = enk((say(ny) - 1.0), kotlin.math.floor(((say(j) - 0.01) / 3.0)))
var f: Any? = clamp(((say(j) / 3.0) - say(row)), 0.0, 1.0)
var ph: Any? = ((say(u) * say(nx)) * Math.PI)
var v: Any? = (if (es(j, 0.0)) 0.0 else (say(art(row, (if (es((say(j) % 3.0), 1.0)) 0.04 else (if (es((say(j) % 3.0), 2.0)) 0.5 else 1.0)))) / say(ny)))
cm(p, "setXYZ", art((say(j) * say(art(sx, 1.0))), i), ((say(u) - 0.5) * say(w)), ((0.03 + (kotlin.math.abs(kotlin.math.sin(say(ph))) * 0.085)) + (if (es((say(j) % 3.0), 1.0)) 0.0 else (say(f) * 0.07))), (say(v) * say(len)))
i = say(i) + 1.0
}
}
j = say(j) + 1.0
}
}
var ix: Any? = ob(g, "index")
run {
var i: Any? = 0.0
d17@ while (kiyas("<", i, ob(ix, "count"))) {
var a: Any? = cm(ix, "getX", i)
cm(ix, "setX", i, cm(ix, "getX", art(i, 2.0)))
cm(ix, "setX", art(i, 2.0), a)
i = art(i, 3.0)
}
}
var pa: Any? = ob(ob(g, "attributes"), "uv")
run {
var i: Any? = 0.0
d18@ while (kiyas("<", i, ob(p, "count"))) {
cm(pa, "setXY", i, (say(cm(p, "getX", i)) * 0.5), (say(cm(p, "getZ", i)) * 0.5))
i = say(i) + 1.0
}
}
cm(g, "computeVertexNormals")
var nn: Any? = ob(ob(g, "attributes"), "normal")
if ((say(cm(nn, "getY", 10.0)) < 0.0)) {
run {
var i: Any? = 0.0
d19@ while (kiyas("<", i, ob(ix, "count"))) {
var a: Any? = cm(ix, "getX", i)
cm(ix, "setX", i, cm(ix, "getX", art(i, 2.0)))
cm(ix, "setX", art(i, 2.0), a)
i = art(i, 3.0)
}
}
cm(g, "computeVertexNormals")
}
return@f14 g
Yok })
_c = yeni("Color")
berryPts = diz(diz(0.001, (-1.0)), diz(0.22, (-0.93)), diz(0.5, (-0.62)), diz(0.74, (-0.15)), diz(0.82, 0.25), diz(0.7, 0.58), diz(0.38, 0.74), diz(0.001, 0.76))
FACT = nes("jam_factory", Fn f42@{ a_ -> 
var k: Any? = a_.al(0)
yard(k, 5.7, 5.7)
plinth(k, 4.7, 3.5, 11050120.0)
cm(k, "at", 0.0, 0.0, (-0.7), 0.0, Fn f43@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 4.4, 2.5, 3.1, 0.05), ob(M, "brick"), 12867388.0, 0.0, 1.5, 0.0)
d44@ for (e44 in yinele(diz((-2.15), 2.15))) {
var x: Any? = e44
cm(k, "add", cm(G, "box", 0.32, 2.5, 3.24, 0.04), ob(M, "stone"), 14865855.0, x, 1.5, 0.0)
}
cm(k, "add", cm(G, "box", 4.7, 0.2, 3.4, 0.06), ob(M, "stone"), 15326406.0, 0.0, 2.8, 0.0)
gable(k, 4.5, 3.3, 2.85, 1.25, 9386796.0, ob(M, "brick"), 12867388.0)
win(k, (-1.2), 1.65, 1.56, 0.0, 0.95, 1.1, nes("flowers", 1.0))
win(k, 1.35, 1.65, 1.56, 0.0, 0.95, 1.1, nes("flowers", 1.0))
door(k, 0.08, 1.55, 0.0, 0.95, 1.75, 9056060.0, 0.2)
d45@ for (e45 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e45
win(k, (say(s) * 2.33), 1.65, 0.0, ((say(s) * Math.PI) / 2.0), 1.0, 1.0)
}
chimney(k, (-1.4), 2.9, (-0.7), 2.1)
Yok })
jar(k, 1.75, 0.06, 1.75, 1.05)
jar(k, 0.85, 0.06, 2.15, 0.55, 11539525.0, 16777215.0)
awning(k, 0.08, 2.45, 0.92, 0.0, 1.6, 0.8, 13840197.0, 16774890.0, 0.35)
crate(k, (-1.9), 0.06, 1.75, 0.3, "berry")
crate(k, (-1.2), 0.06, 2.2, (-0.2), "berry")
barrel(k, (-2.35), 0.06, 1.0, 0.9)
return@f42 nes("smoke", diz((-1.4), 5.5, (-1.4)), "fill", 12720219.0)
Yok }, "milk_factory", Fn f46@{ a_ -> 
var k: Any? = a_.al(0)
yard(k, 5.7, 5.7, 13681578.0)
cm(k, "at", (-0.55), 0.0, (-0.6), 0.0, Fn f47@{ a_ -> 
var k: Any? = a_.al(0)
plinth(k, 3.9, 3.5)
cm(k, "add", cm(G, "box", 3.6, 2.3, 3.2, 0.05), ob(M, "stone"), 15194818.0, 0.0, 1.4, 0.0)
gable(k, 3.7, 3.4, 2.55, 1.5, 5210012.0, ob(M, "stone"), 15194818.0)
var arch: Any? = Yok
arch = Fn f48@{ a_ -> 
var x: Any? = a_.al(0)
cm(k, "add", cm(G, "tor", 0.42, 0.09, 20.0, Math.PI), ob(M, "stone"), 16777215.0, x, 1.75, 1.64)
win(k, x, 1.42, 1.6, 0.0, 0.74, 0.85, nes("frame", 4157068.0))
Yok }
cal(arch, (-1.05))
cal(arch, 1.05)
door(k, 0.0, 1.62, 0.0, 0.85, 1.7, 4157068.0, 0.2)
cm(k, "add", cm(G, "tor", 0.5, 0.1, 24.0, Math.PI), ob(M, "stone"), 16777215.0, 0.0, 2.02, 1.66)
win(k, 0.0, 3.05, 1.72, 0.0, 0.5, 0.5, nes("frame", 4157068.0))
win(k, (-1.86), 1.5, 0.0, ((-Math.PI) / 2.0), 0.9, 0.9, nes("shut", 4157068.0))
Yok })
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.95, 0.0), diz(0.95, 3.3), diz(0.93, 3.45), diz(0.8, 3.8), diz(0.5, 4.08), diz(0.001, 4.18)), 40.0), ob(M, "metal"), 15331058.0, 1.9, 0.05, (-1.3))
d49@ for (e49 in yinele(diz(0.5, 1.3, 2.1, 2.9))) {
var y: Any? = e49
cm(k, "add", cm(G, "tor", 0.96, 0.035, 40.0), ob(M, "metal"), 12174540.0, 1.9, y, (-1.3), (Math.PI / 2.0))
}
cm(k, "add", cm(G, "cyl", 0.965, 0.965, 0.7, 40.0), ob(M, "paint"), 16027569.0, 1.9, 1.7, (-1.3))
cm(k, "add", cm(G, "tube", diz(diz(1.9, 3.9, (-1.3)), diz(1.2, 4.3, (-1.2)), diz(0.4, 3.7, (-1.0)), diz(0.2, 3.2, (-0.9))), 0.09, 24.0), ob(M, "metal"), 13095126.0)
cm(k, "at", 1.75, 0.06, 1.45, 0.0, Fn f50@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.36, 0.0), diz(0.4, 0.06), diz(0.52, 1.15), diz(0.55, 1.2)), 32.0), ob(M, "glass"), 16093108.0)
cm(k, "add", cm(G, "lathe", diz(diz(0.55, 1.18), diz(0.6, 1.32), diz(0.44, 1.5), diz(0.3, 1.62), diz(0.1, 1.82), diz(0.001, 1.86)), 32.0), ob(M, "matte"), 16777215.0)
cm(k, "add", cm(G, "cyl", 0.05, 0.05, 1.1, 12.0), ob(M, "paint"), 15022389.0, 0.26, 1.8, 0.0, 0.0, 0.0, (-0.3))
bigBerry(k, (-0.12), 1.98, 0.1, 0.2, 0.2)
Yok })
d51@ for (e51 in yinele(diz(diz((-2.0), 1.8, 1.0), diz((-1.45), 2.15, 0.85), diz((-2.35), 2.35, 0.8)))) {
val p52: Any? = e51
var x: Any? = sira(p52, 0)
var z: Any? = sira(p52, 1)
var s: Any? = sira(p52, 2)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.25, 0.0), diz(0.27, 0.05), diz(0.27, 0.5), diz(0.15, 0.68), diz(0.15, 0.78), diz(0.21, 0.8), diz(0.21, 0.88), diz(0.001, 0.9)), 24.0), ob(M, "metal"), 14278627.0, x, 0.06, z, 0.0, 0.0, 0.0, s)
}
pot(k, 0.3, 2.3, 0.8, diz(16777215.0, 16027569.0))
return@f46 nes("smoke", diz(1.9, 4.4, (-1.3)), "fill", 16027569.0)
Yok }, "juice_bar", Fn f53@{ a_ -> 
var k: Any? = a_.al(0)
yard(k, 5.7, 5.7, 14072206.0)
cm(k, "at", (-0.5), 0.0, (-0.8), 0.0, Fn f54@{ a_ -> 
var k: Any? = a_.al(0)
plinth(k, 4.2, 3.1, 11569754.0)
cm(k, "add", cm(G, "box", 3.9, 2.3, 2.8, 0.06), ob(M, "wood"), 15901771.0, 0.0, 1.4, 0.0)
d55@ for (e55 in yinele(diz((-1.9), 1.9))) {
var x: Any? = e55
d56@ for (e56 in yinele(diz((-1.35), 1.35))) {
var z: Any? = e56
cm(k, "add", cm(G, "cyl", 0.12, 0.12, 2.5, 16.0), ob(M, "paint"), 16773334.0, x, 1.45, z)
}
}
cm(k, "add", cm(G, "box", 4.4, 0.22, 3.3, 0.08), ob(M, "wood"), 16773334.0, 0.0, 2.65, 0.0)
cm(k, "add", cm(G, "box", 4.0, 0.5, 2.9, 0.1), ob(M, "wood"), 14506810.0, 0.0, 2.98, 0.0)
cm(k, "add", cm(G, "box", 2.3, 1.05, 0.1, 0.02), ob(M, "glass"), 2374724.0, (-0.45), 1.75, 1.4)
cm(k, "add", cm(G, "box", 2.6, 0.12, 0.6, 0.04), ob(M, "wood"), 16773334.0, (-0.45), 1.18, 1.6)
door(k, 1.35, 1.42, 0.0, 0.8, 1.7, 13977391.0, 0.2)
run {
var i: Any? = 0.0
d57@ while ((say(i) < 4.0)) {
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.09, 0.0), diz(0.13, 0.3)), 16.0), ob(M, "glass"), ob(diz(15022389.0, 16747068.0, 15753874.0, 16761404.0), i), ((-1.3) + (say(i) * 0.5)), 1.25, 1.65)
cm(k, "add", cm(G, "cyl", 0.012, 0.012, 0.36, 6.0), ob(M, "paint"), 16777215.0, ((-1.26) + (say(i) * 0.5)), 1.5, 1.65, 0.0, 0.0, (-0.2))
i = say(i) + 1.0
}
}
Yok })
awning(k, (-0.95), 2.55, 0.65, 0.0, 2.9, 1.15, 15024943.0, 16774890.0, 0.45)
cm(k, "at", (-0.6), 3.2, (-0.8), 0.0, Fn f58@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.5, 0.0), diz(0.55, 0.08), diz(0.72, 1.45)), 36.0), ob(M, "glass"), 15678265.0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.735, 1.45), diz(0.76, 1.75), diz(0.72, 1.78)), 36.0), ob(M, "clear"), 16777215.0)
cm(k, "add", cm(G, "cyl", 0.71, 0.71, 0.04, 32.0), ob(M, "glass"), 16738910.0, 0.0, 1.44, 0.0)
cm(k, "add", cm(G, "tube", diz(diz(0.1, 1.2, 0.0), diz(0.35, 2.2, 0.0), diz(0.45, 2.45, 0.0), diz(0.95, 2.6, 0.0)), 0.07, 20.0), ob(M, "paint"), 16777215.0)
bigBerry(k, (-0.62), 1.85, 0.15, 0.32, 0.5)
Yok })
cm(k, "at", 1.95, 0.0, (-0.7), 0.0, Fn f59@{ a_ -> 
var k: Any? = a_.al(0)
run {
var i: Any? = 0.0
d60@ while ((say(i) < 3.0)) {
cm(k, "add", cm(G, "cyl", 0.05, 0.05, 0.7, 10.0), ob(M, "metal"), 9211020.0, (kotlin.math.cos((say(i) * 2.1)) * 0.5), 0.35, (kotlin.math.sin((say(i) * 2.1)) * 0.5))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.5), diz(0.5, 0.6), diz(0.7, 1.0), diz(0.7, 1.8), diz(0.5, 2.2), diz(0.001, 2.3)), 32.0), ob(M, "metal"), 14256718.0)
cm(k, "add", cm(G, "tor", 0.7, 0.04), ob(M, "gold"), 16763002.0, 0.0, 1.4, 0.0, (Math.PI / 2.0))
cm(k, "add", cm(G, "tube", diz(diz(0.0, 0.6, 0.3), diz(0.0, 0.4, 0.7), diz(0.0, 0.3, 0.95)), 0.06, 12.0), ob(M, "metal"), 11581114.0)
cm(k, "add", cm(G, "tube", diz(diz(0.0, 2.25, 0.0), diz((-0.1), 2.8, 0.0), diz((-0.9), 2.9, 0.0)), 0.07, 16.0), ob(M, "metal"), 11581114.0)
Yok })
crate(k, 1.7, 0.06, 1.6, (-0.3), "berry")
crate(k, 1.75, 0.5, 1.62, 0.1, "berry", 0.9)
barrel(k, 0.75, 0.06, 2.1, 0.85)
barrel(k, (-2.3), 0.06, 1.9, 0.9)
return@f53 nes("smoke", diz(1.95, 2.9, (-0.7)), "fill", 15684432.0)
Yok }, "bakery", Fn f61@{ a_ -> 
var k: Any? = a_.al(0)
yard(k, 5.7, 5.7)
cm(k, "at", (-0.3), 0.0, (-0.7), 0.0, Fn f62@{ a_ -> 
var k: Any? = a_.al(0)
plinth(k, 4.5, 3.4)
cm(k, "add", cm(G, "box", 4.2, 2.3, 3.1, 0.06), ob(M, "plaster"), 16508607.0, 0.0, 1.4, 0.0)
d63@ for (e63 in yinele(diz((-2.05), (-0.72), 0.72, 2.05))) {
var x: Any? = e63
cm(k, "add", cm(G, "box", 0.16, 2.3, 0.12, 0.03), ob(M, "wood"), 8014378.0, x, 1.4, 1.55)
}
d64@ for (e64 in yinele(diz(0.35, 2.5))) {
var y: Any? = e64
cm(k, "add", cm(G, "box", 4.3, 0.17, 0.13, 0.03), ob(M, "wood"), 8014378.0, 0.0, y, 1.55)
}
gable(k, 4.3, 3.3, 2.55, 1.75, 13331002.0, ob(M, "plaster"), 16508607.0)
win(k, (-1.38), 1.55, 1.56, 0.0, 0.85, 0.95, nes("flowers", 1.0))
win(k, 1.38, 1.55, 1.56, 0.0, 0.85, 0.95, nes("flowers", 1.0))
door(k, 0.0, 1.55, 0.0, 0.9, 1.7, 10115628.0, 0.2)
win(k, 2.12, 1.5, 0.0, (Math.PI / 2.0), 1.0, 0.95, nes("shut", 7180106.0))
Yok })
awning(k, (-0.3), 2.4, 0.85, 0.0, 4.2, 0.75, 15311419.0, 16774890.0, 0.3)
cm(k, "at", 1.95, 0.0, 1.45, (-0.35), Fn f65@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 1.4, 0.75, 1.3, 0.06), ob(M, "stone"), 13221288.0, 0.0, 0.38, 0.0)
cm(k, "add", yeni("SphereGeometry", 0.72, 32.0, 16.0, 0.0, 6.3, 0.0, (Math.PI / 2.0)), ob(M, "plaster"), 14858637.0, 0.0, 0.74, 0.0, 0.0, 0.0, 0.0, 1.0, 1.05, 0.95)
cm(k, "add", cm(G, "tor", 0.3, 0.09, 20.0, Math.PI), ob(M, "brick"), 11884090.0, 0.0, 0.78, 0.6)
cm(k, "add", cm(G, "cyl", 0.27, 0.27, 0.1, 20.0), ob(M, "lamp"), 16742954.0, 0.0, 0.84, 0.62, (Math.PI / 2.0))
cm(k, "add", cm(G, "cyl", 0.12, 0.15, 0.7, 16.0), ob(M, "brick"), 11884090.0, (-0.1), 1.6, (-0.2))
Yok })
var pie: Any? = Yok
pie = Fn f66@{ a_ -> 
var x: Any? = a_.al(0)
var y: Any? = a_.al(1)
var z: Any? = a_.al(2)
var s: Any? = a_.al(3)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.38, 0.0), diz(0.5, 0.2), diz(0.54, 0.22), diz(0.5, 0.27), diz(0.44, 0.24)), 30.0), ob(M, "matte"), 13998670.0, x, y, z, 0.0, 0.0, 0.0, s)
cm(k, "add", cm(G, "lathe", diz(diz(0.45, 0.22), diz(0.3, 0.3), diz(0.001, 0.33)), 30.0), ob(M, "glass"), 12984373.0, x, y, z, 0.0, 0.0, 0.0, s)
run {
var i: Any? = (-2.0)
d67@ while ((say(i) <= 2.0)) {
var L: Any? = (kotlin.math.sqrt((0.2 - us((say(i) * 0.15), 2.0))) * 2.0)
cm(k, "add", cm(G, "box", L, 0.05, 0.07, 0.02), ob(M, "matte"), 15250536.0, x, art(y, (0.33 * say(s))), art(z, ((say(i) * 0.15) * say(s))), 0.0, 0.0, 0.0, s)
cm(k, "add", cm(G, "box", 0.07, 0.05, L, 0.02), ob(M, "matte"), 15250536.0, art(x, ((say(i) * 0.15) * say(s))), art(y, (0.35 * say(s))), z, 0.0, 0.0, 0.0, s)
i = say(i) + 1.0
}
}
Yok }
cm(k, "add", cm(G, "box", 1.7, 0.1, 0.7, 0.03), ob(M, "wood"), 12157000.0, (-1.7), 0.85, 1.75)
d68@ for (e68 in yinele(diz((-2.4), (-1.0)))) {
var x: Any? = e68
cm(k, "add", cm(G, "box", 0.1, 0.85, 0.6, 0.02), ob(M, "wood"), 9067056.0, x, 0.42, 1.75)
}
cal(pie, (-2.15), 0.9, 1.75, 0.7)
cal(pie, (-1.4), 0.9, 1.78, 0.8)
cm(k, "add", cm(G, "box", 1.9, 0.5, 1.0, 0.05), ob(M, "wood"), 9067056.0, (-0.1), 4.25, (-0.7))
cal(pie, (-0.1), 4.48, (-0.7), 1.75)
chimney(k, (-1.6), 3.0, (-1.4), 2.0)
return@f61 nes("smoke", diz(1.85, 2.1, 1.3), "fill", 13998670.0)
Yok }, "icecream_shop", Fn f69@{ a_ -> 
var k: Any? = a_.al(0)
yard(k, 5.7, 5.7, 15193808.0)
cm(k, "at", 0.0, 0.0, (-0.8), 0.0, Fn f70@{ a_ -> 
var k: Any? = a_.al(0)
plinth(k, 4.6, 3.2, 15984351.0)
cm(k, "add", cm(G, "box", 4.3, 2.4, 2.9, 0.25), ob(M, "plaster"), 12577248.0, 0.0, 1.45, 0.0)
cm(k, "add", cm(G, "box", 4.6, 0.24, 3.2, 0.1), ob(M, "paint"), 16777215.0, 0.0, 2.72, 0.0)
cm(k, "add", cm(G, "box", 4.2, 0.55, 2.8, 0.2), ob(M, "paint"), 16296388.0, 0.0, 3.05, 0.0)
d71@ for (e71 in yinele(diz((-1.25), 1.25))) {
var x: Any? = e71
cm(k, "add", cm(G, "box", 1.35, 1.2, 0.1, 0.05), ob(M, "glass"), 3102048.0, x, 1.6, 1.45)
d72@ for (e72 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e72
cm(k, "add", cm(G, "box", 0.1, 1.4, 0.16), ob(M, "paint"), 16777215.0, art(x, (say(s) * 0.7)), 1.6, 1.46)
}
d73@ for (e73 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e73
cm(k, "add", cm(G, "box", 1.5, 0.1, 0.16), ob(M, "paint"), 16777215.0, x, (1.6 + (say(s) * 0.65)), 1.46)
}
}
door(k, 0.0, 1.45, 0.0, 0.8, 1.8, 15891366.0, 0.2)
win(k, 2.16, 1.6, 0.0, (Math.PI / 2.0), 1.0, 1.0, nes("frame", 16777215.0))
win(k, (-2.16), 1.6, 0.0, ((-Math.PI) / 2.0), 1.0, 1.0, nes("frame", 16777215.0))
Yok })
awning(k, 0.0, 2.65, 0.68, 0.0, 4.3, 0.95, 15891366.0, 16777215.0, 0.38)
cm(k, "at", 0.0, 3.3, (-0.8), 0.0, Fn f74@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.08, 0.02), diz(0.72, 1.75), diz(0.78, 1.8), diz(0.74, 1.86), diz(0.001, 1.86)), 36.0), ob(M, "matte"), 14260818.0)
run {
var i: Any? = 0.0
d75@ while ((say(i) < 9.0)) {
d76@ for (e76 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e76
var pts: Any? = diz()
run {
var j: Any? = 0.0
d77@ while ((say(j) <= 8.0)) {
var t: Any? = (say(j) / 8.0)
var a: Any? = ((say(i) * 0.698) + ((say(s) * say(t)) * 1.1))
var r: Any? = (0.1 + (say(t) * 0.63))
cm(pts, "push", diz((kotlin.math.cos(say(a)) * say(r)), (0.06 + (say(t) * 1.68)), (kotlin.math.sin(say(a)) * say(r))))
j = say(j) + 1.0
}
}
cm(k, "add", cm(G, "tube", pts, 0.025, 12.0, 5.0), ob(M, "matte"), 12089140.0)
}
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "blob", 0.72, 0.025, 32.0), ob(M, "matte"), 16299212.0, (-0.32), 2.15, 0.1)
cm(k, "add", cm(G, "blob", 0.72, 0.025, 32.0), ob(M, "matte"), 16774108.0, 0.36, 2.18, (-0.05))
cm(k, "add", cm(G, "blob", 0.7, 0.025, 32.0), ob(M, "matte"), 14704767.0, 0.02, 2.95, 0.05)
bigBerry(k, 0.05, 3.95, 0.05, 0.34, (-0.15))
run {
var i: Any? = 0.0
d78@ while ((say(i) < 40.0)) {
var a: Any? = (say(rnd()) * 6.28)
var b: Any? = rr(0.2, 1.3)
cm(k, "add", cm(G, "cap", 0.022, 0.09, 6.0), ob(M, "paint"), ob(diz(16766287.0, 5227511.0, 16777215.0, 8505220.0), (say(i) % 4.0)), (0.02 + ((kotlin.math.sin(say(b)) * kotlin.math.cos(say(a))) * 0.71)), (2.95 + (kotlin.math.cos(say(b)) * 0.71)), (0.05 + ((kotlin.math.sin(say(b)) * kotlin.math.sin(say(a))) * 0.71)), (say(rnd()) * 3.0), (say(rnd()) * 3.0))
i = say(i) + 1.0
}
}
Yok })
d79@ for (e79 in yinele(diz((-1.7), 1.7))) {
var x: Any? = e79
cm(k, "add", cm(G, "cyl", 0.5, 0.5, 0.06, 28.0), ob(M, "paint"), 16777215.0, x, 0.8, 1.9)
cm(k, "add", cm(G, "cyl", 0.05, 0.05, 0.8, 12.0), ob(M, "metal"), 12174540.0, x, 0.4, 1.9)
d80@ for (e80 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e80
cm(k, "add", cm(G, "cyl", 0.2, 0.2, 0.07, 20.0), ob(M, "paint"), 15891366.0, art(x, (say(s) * 0.72)), 0.5, 1.95)
cm(k, "add", cm(G, "cyl", 0.03, 0.1, 0.5, 10.0), ob(M, "metal"), 12174540.0, art(x, (say(s) * 0.72)), 0.25, 1.95)
}
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.1, 0.02), diz(0.05, 0.12), diz(0.15, 0.25)), 16.0), ob(M, "clear"), 16777215.0, x, 0.83, 1.9)
cm(k, "add", cm(G, "sph", 0.12, 14.0), ob(M, "matte"), 16299212.0, x, 1.12, 1.9)
}
pot(k, 0.0, 2.4, 0.75, diz(16777215.0, 9425908.0))
return@f69 nes("smoke", diz(1.8, 3.6, (-1.6)), "fill", 16299212.0)
Yok }, "candy_factory", Fn f81@{ a_ -> 
var k: Any? = a_.al(0)
yard(k, 5.7, 5.7, 14470630.0)
cm(k, "at", (-0.2), 0.0, (-0.8), 0.0, Fn f82@{ a_ -> 
var k: Any? = a_.al(0)
plinth(k, 4.6, 3.3, 15326704.0)
cm(k, "add", cm(G, "box", 4.3, 2.7, 3.0, 0.12), ob(M, "plaster"), 14268654.0, 0.0, 1.6, 0.0)
run {
var i: Any? = 0.0
d83@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "box", 0.24, 2.72, 0.06, 0.03), ob(M, "paint"), 16774395.0, ((-2.0) + (say(i) * 0.5)), 1.6, 1.5)
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d84@ while ((say(i) < 16.0)) {
cm(k, "add", cm(G, "sph", 0.17, 16.0), ob(M, "paint"), ob(diz(15753874.0, 16766287.0, 5227511.0, 8505220.0), (say(i) % 4.0)), ((-2.2) + (say(i) * 0.293)), 2.5, 1.62)
i = say(i) + 1.0
}
}
gable(k, 4.4, 3.1, 2.95, 1.3, 15228819.0, ob(M, "plaster"), 14268654.0)
win(k, (-1.25), 1.75, 1.54, 0.0, 0.95, 1.1, nes("frame", 15753874.0))
win(k, 1.25, 1.75, 1.54, 0.0, 0.95, 1.1, nes("frame", 15753874.0))
door(k, 0.0, 1.55, 0.0, 0.95, 1.8, 9325752.0, 0.2)
Yok })
var swirl: Any? = Yok
swirl = Fn f85@{ a_ -> 
var x: Any? = a_.al(0)
var z: Any? = a_.al(1)
var h: Any? = a_.al(2)
var r: Any? = a_.al(3)
var a: Any? = a_.al(4)
var b: Any? = a_.al(5)
cm(k, "add", cm(G, "cyl", 0.05, 0.05, h, 12.0), ob(M, "paint"), 16777215.0, x, (say(h) / 2.0), z)
cm(k, "add", cm(G, "sph", r, 32.0), ob(M, "glass"), a, x, art(h, (say(r) * 0.85)), z, 0.0, 0.0, 0.0, 1.0, 1.0, 0.3)
d86@ for (e86 in yinele(diz(1.0, (-1.0)))) {
var f: Any? = e86
var p: Any? = diz()
run {
var i: Any? = 0.0
d87@ while ((say(i) <= 40.0)) {
var t: Any? = (say(i) / 40.0)
var q: Any? = (say(t) * 15.0)
var rad: Any? = ((say(r) * 0.93) * say(t))
cm(p, "push", diz(((kotlin.math.cos(say(q)) * say(rad)) * say(f)), (kotlin.math.sin(say(q)) * say(rad)), (((kotlin.math.sqrt(enb(0.0, (1.0 - us((say(rad) / say(r)), 2.0)))) * say(r)) * 0.3) * say(f))))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "tube", p, 0.045, 90.0, 6.0), ob(M, "paint"), b, x, art(h, (say(r) * 0.85)), z)
}
Yok }
cal(swirl, 2.15, 1.5, 1.5, 0.62, 15753874.0, 16777215.0)
cal(swirl, (-2.3), 1.4, 1.2, 0.5, 5227511.0, 16777215.0)
cal(swirl, 1.45, 2.2, 0.85, 0.36, 16766287.0, 16740419.0)
var cane: Any? = Yok
cane = Fn f88@{ a_ -> 
var x: Any? = a_.al(0)
var z: Any? = a_.al(1)
var f: Any? = a_.al(2)
var c: Any? = diz()
run {
var i: Any? = 0.0
d89@ while ((say(i) <= 14.0)) {
cm(c, "push", (if ((say(i) < 9.0)) diz(0.0, (say(i) * 0.2), 0.0) else diz((say(f) * (0.28 - (0.28 * kotlin.math.cos((((say(i) - 8.0) / 6.0) * Math.PI))))), (1.6 + (0.28 * kotlin.math.sin((((say(i) - 8.0) / 6.0) * Math.PI)))), 0.0)))
i = say(i) + 1.0
}
}
var g: Any? = Yok
g = cm(yeni("TubeGeometry", yeni("CatmullRomCurve3", cm(c, "map", Fn f90@{ a_ -> 
var p: Any? = a_.al(0)
return@f90 yeni("Vector3", Yay(p))
Yok })), 60.0, 0.1, 12.0), "toNonIndexed")
var uv: Any? = ob(ob(g, "attributes"), "uv")
var n: Any? = ob(uv, "count")
var col: Any? = yeni("Float32Array", (say(n) * 3.0))
var A: Any? = C(15022416.0)
var B: Any? = C(16777215.0)
run {
var i: Any? = 0.0
d91@ while (kiyas("<", i, n)) {
var u: Any? = (say(art(art(cm(uv, "getX", i), cm(uv, "getX", art(i, 1.0))), cm(uv, "getX", art(i, 2.0)))) / 3.0)
var v: Any? = (say(art(art(cm(uv, "getY", i), cm(uv, "getY", art(i, 1.0))), cm(uv, "getY", art(i, 2.0)))) / 3.0)
var q: Any? = (if (((say(art((say(u) * 7.0), v)) % 1.0) < 0.5)) A else B)
run {
var j: Any? = 0.0
d92@ while ((say(j) < 3.0)) {
cm(col, "set", diz(ob(q, "r"), ob(q, "g"), ob(q, "b")), (say(art(i, j)) * 3.0))
j = say(j) + 1.0
}
}
i = art(i, 3.0)
}
}
cm(g, "setAttribute", "color", yeni("BufferAttribute", col, 3.0))
cm(k, "add", g, ob(M, "paint"), 0.0, x, 0.0, z)
Yok }
cal(cane, (-1.05), 1.25, 1.0)
cal(cane, 0.75, 1.25, (-1.0))
cm(k, "add", cm(G, "cyl", 0.42, 0.5, 2.3, 28.0), ob(M, "paint"), 16774395.0, 1.4, 4.2, (-1.5))
d93@ for (e93 in yinele(diz(3.6, 4.2, 4.8))) {
var y: Any? = e93
cm(k, "add", cm(G, "cyl", 0.475, 0.485, 0.26, 28.0), ob(M, "paint"), 15753874.0, 1.4, y, (-1.5))
}
run {
var i: Any? = 0.0
d94@ while ((say(i) < 5.0)) {
var x: Any? = ((-1.8) + (say(i) * 0.55))
var c: Any? = ob(diz(15753874.0, 16766287.0, 5227511.0, 8505220.0, 11225020.0), i)
cm(k, "add", cm(G, "sph", 0.17, 18.0), ob(M, "glass"), c, x, 0.22, 2.4)
d95@ for (e95 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e95
cm(k, "add", yeni("ConeGeometry", 0.13, 0.2, 14.0), ob(M, "paint"), c, art(x, (say(s) * 0.24)), 0.22, 2.4, 0.0, 0.0, ((say(s) * Math.PI) / 2.0))
}
i = say(i) + 1.0
}
}
return@f81 nes("smoke", diz(1.4, 5.5, (-1.5)), "fill", 11225020.0)
Yok })
}
