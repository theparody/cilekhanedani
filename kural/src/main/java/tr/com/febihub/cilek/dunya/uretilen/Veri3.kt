// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

internal fun veri3() {
ready = false
W = 1.0
H = 1.0
DMIN = 11.0
ray = yeni("Raycaster")
nd = yeni("Vector2")
plane = yeni("Plane", yeni("Vector3", 0.0, 1.0, 0.0), (-0.12))
hitV = yeni("Vector3")
ptrs = Harita()
obBox = yeni("Box3")
g0 = null
paint = null
holdT = 0.0
moved = false
pinch = null
VIEW = nes("market", "orders", "tree", "skills", "house", "settings", "merchant", "merchant", "truck", "truck")
focus = null
place = null
undo = diz()
STOP = (-4.0)
cartBox = yeni("Box3")
cartX = (-95.0)
cartPhase = "gone"
cartV = 0.0
labels = nes()
notif = nes()
NOTE = nes("market", "nav-orders", "tree", "nav-skills", "merchant", "nav-merchant")
hdrH = 20.0
labT = 0.0
tutTile = false
ITM = nes("yol", Fn f422@{ a_ -> 
var k: Any? = a_.al(0)
var q: Any? = 5.0
var r: Any? = Yok
r = Fn f423@{ a_ -> 
return@f423 (say((((say(q) * 16807.0) % 2147483647.0)).also { q424 -> q = q424 }) / 2147483647.0)
Yok }
run {
var i: Any? = 0.0
d425@ while ((say(i) < 4.0)) {
run {
var j: Any? = 0.0
d426@ while ((say(j) < 4.0)) {
cm(k, "add", cm(G, "box", (0.46 + (say(cal(r)) * 0.05)), 0.09, (0.46 + (say(cal(r)) * 0.05)), 0.045), ob(M, "rock"), ob(diz(13221289.0, 12102551.0, 14076856.0), bit("|", (say(cal(r)) * 3.0), 0.0)), ((-0.75) + (say(i) * 0.5)), (0.035 + (say(cal(r)) * 0.015)), ((-0.75) + (say(j) * 0.5)), 0.0, ((say(cal(r)) * 0.12) - 0.06))
j = say(j) + 1.0
}
}
i = say(i) + 1.0
}
}
Yok }, "cit", Fn f427@{ a_ -> 
var k: Any? = a_.al(0)
railing(k, 2.0)
Yok }, "ciceklik", Fn f428@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 1.7, 0.4, 0.95, 0.06), ob(M, "wood"), 10118712.0, 0.0, 0.2, 0.0)
cm(k, "add", cm(G, "box", 1.55, 0.06, 0.8, 0.02), ob(M, "soil"), 7029798.0, 0.0, 0.4, 0.0)
run {
var i: Any? = 0.0
d429@ while ((say(i) < 22.0)) {
var x: Any? = art(((((say(i) % 6.0) / 5.0) - 0.5) * 1.35), rr((-0.08), 0.08))
var z: Any? = art((((bit("|", (say(i) / 6.0), 0.0) / 3.0) - 0.5) * 0.6), rr((-0.06), 0.06))
var h: Any? = rr(0.18, 0.4)
var c: Any? = ob(diz(15022416.0, 16763196.0, 16777215.0, 16744366.0, 10185727.0), (say(i) % 5.0))
cm(k, "add", cm(G, "cyl", 0.012, 0.014, h, 5.0), ob(M, "cloth"), 6068796.0, x, (0.42 + (say(h) / 2.0)), z)
run {
var p: Any? = 0.0
d430@ while ((say(p) < 6.0)) {
cm(k, "add", leafBlade(0.12, 0.042, 0.15, 2.0, 2.0, 0.02), ob(M, "cloth"), c, x, art(0.42, h), z, 0.0, (say(p) * 1.047))
p = say(p) + 1.0
}
}
cm(k, "add", cm(G, "sph", 0.032, 7.0), ob(M, "cloth"), 16766287.0, x, art(0.435, h), z)
cm(k, "add", leafBlade(0.22, 0.04, 0.1, 3.0, 2.0, 0.08), ob(M, "cloth"), 5147188.0, x, 0.42, z, (-0.5), (say(i) * 2.1))
i = say(i) + 1.0
}
}
Yok }, "lamba", Fn f431@{ a_ -> 
var k: Any? = a_.al(0)
lampPost(k, 0.0, 0.0)
Yok }, "bank", Fn f432@{ a_ -> 
var k: Any? = a_.al(0)
d433@ for (e433 in yinele(diz(0.0, 0.16, 0.32))) {
var y: Any? = e433
cm(k, "add", cm(G, "box", 1.6, 0.11, 0.06, 0.02), ob(M, "wood"), 12157000.0, 0.0, art(0.72, y), ((-0.26) - (say(y) * 0.25)), (-0.2))
}
d434@ for (e434 in yinele(diz((-0.12), 0.06, 0.24))) {
var z: Any? = e434
cm(k, "add", cm(G, "box", 1.6, 0.06, 0.15, 0.02), ob(M, "wood"), 13144150.0, 0.0, 0.5, z)
}
d435@ for (e435 in yinele(diz((-0.65), 0.65))) {
var x: Any? = e435
cm(k, "add", cm(G, "box", 0.09, 0.5, 0.09, 0.02), ob(M, "metal"), 4147792.0, x, 0.25, 0.24)
cm(k, "add", cm(G, "box", 0.09, 1.05, 0.09, 0.02), ob(M, "metal"), 4147792.0, x, 0.52, (-0.26), (-0.12))
cm(k, "add", cm(G, "box", 0.09, 0.06, 0.56, 0.02), ob(M, "metal"), 4147792.0, x, 0.74, 0.0)
}
Yok }, "kupa", Fn f436@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 1.2, 0.22, 1.2, 0.05), ob(M, "stone"), 15129803.0, 0.0, 0.11, 0.0)
cm(k, "add", cm(G, "box", 0.82, 0.62, 0.82, 0.05), ob(M, "wood"), 7027234.0, 0.0, 0.5, 0.0)
cm(k, "add", cm(G, "box", 0.5, 0.24, 0.03, 0.01), ob(M, "gold"), 16765514.0, 0.0, 0.5, 0.42)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.82), diz(0.3, 0.82), diz(0.3, 0.9), diz(0.1, 0.98), diz(0.075, 1.2), diz(0.13, 1.27), diz(0.34, 1.45), diz(0.44, 1.75), diz(0.46, 2.05), diz(0.49, 2.08), diz(0.44, 2.1), diz(0.4, 1.78), diz(0.001, 1.5)), 36.0), ob(M, "gold"), 16763194.0)
d437@ for (e437 in yinele(diz((-1.0), 1.0))) {
var q: Any? = e437
cm(k, "add", cm(G, "tor", 0.2, 0.04, 22.0), ob(M, "gold"), 16763194.0, (say(q) * 0.5), 1.78, 0.0, 0.0, 0.0, 0.0, 0.8, 1.1, 1.0)
}
cm(k, "add", berryGeo(18.0), ob(M, "berry"), 16777215.0, 0.0, 2.2, 0.0, 0.0, 0.0, 0.0, 0.24)
Yok }, "heykel", Fn f438@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 1.25, 0.3, 1.25, 0.06), ob(M, "stone"), 15129803.0, 0.0, 0.15, 0.0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.45, 0.3), diz(0.36, 0.42), diz(0.34, 1.0), diz(0.46, 1.12), diz(0.46, 1.22), diz(0.001, 1.24)), 32.0), ob(M, "plaster"), 15985887.0)
cm(k, "add", berryGeo(32.0), ob(M, "gold"), 16763210.0, 0.0, 1.92, 0.0, 0.0, 0.0, 0.0, 0.72)
run {
var i: Any? = 0.0
d439@ while ((say(i) < 7.0)) {
cm(k, "add", leafBlade(0.45, 0.15, 0.5), ob(M, "gold"), 16768906.0, 0.0, 2.46, 0.0, 0.0, (say(i) * 0.9))
i = say(i) + 1.0
}
}
Yok }, "cesme", Fn f440@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "lathe0", diz(diz(1.75, 0.0), diz(1.75, 0.5), diz(1.68, 0.58), diz(1.52, 0.58), diz(1.48, 0.5), diz(1.48, 0.2)), 48.0), ob(M, "plaster"), 15393233.0)
cm(k, "add", cm(G, "cyl", 1.5, 1.5, 0.04, 40.0), ob(M, "glass"), 5945304.0, 0.0, 0.42, 0.0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.4, 0.2), diz(0.24, 0.5), diz(0.2, 1.15), diz(0.32, 1.3), diz(0.85, 1.5), diz(0.9, 1.62), diz(0.8, 1.6), diz(0.2, 1.45)), 36.0), ob(M, "plaster"), 15393233.0)
cm(k, "add", cm(G, "cyl", 0.8, 0.8, 0.03, 32.0), ob(M, "glass"), 7128290.0, 0.0, 1.55, 0.0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.14, 1.5), diz(0.1, 2.05), diz(0.36, 2.2), diz(0.3, 2.22), diz(0.001, 2.16)), 28.0), ob(M, "plaster"), 15393233.0)
run {
var i: Any? = 0.0
d441@ while ((say(i) < 10.0)) {
var a: Any? = (say(i) * 0.628)
var c: Any? = kotlin.math.cos(say(a))
var s: Any? = kotlin.math.sin(say(a))
cm(k, "add", cm(G, "tube", diz(diz((say(c) * 0.1), 2.2, (say(s) * 0.1)), diz((say(c) * 0.3), 2.5, (say(s) * 0.3)), diz((say(c) * 0.55), 2.2, (say(s) * 0.55)), diz((say(c) * 0.66), 1.58, (say(s) * 0.66))), 0.022, 12.0, 5.0), ob(M, "clear"), 14677503.0)
cm(k, "add", cm(G, "tube", diz(diz((say(c) * 0.88), 1.6, (say(s) * 0.88)), diz((say(c) * 1.05), 1.5, (say(s) * 1.05)), diz((say(c) * 1.2), 0.45, (say(s) * 1.2))), 0.024, 10.0, 5.0), ob(M, "clear"), 14677503.0)
i = say(i) + 1.0
}
}
Yok }, "kedievi", Fn f442@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 1.5, 1.05, 1.3, 0.1), ob(M, "plaster"), 16177091.0, (-0.95), 0.55, 0.0)
cm(k, "at", (-0.95), 0.0, 0.0, 0.0, Fn f443@{ a_ -> 
var k: Any? = a_.al(0)
gable(k, 1.5, 1.3, 1.05, 0.62, 8018598.0, ob(M, "plaster"), 16177091.0, 0.14)
d444@ for (e444 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e444
cm(k, "add", cm(G, "lathe", diz(diz(0.2, 0.0), diz(0.17, 0.12), diz(0.1, 0.28), diz(0.03, 0.39), diz(0.001, 0.41)), 28.0), ob(M, "paint"), 8018598.0, (say(s) * 0.5), 1.72, 0.0, 0.0, 0.0, ((-say(s)) * 0.16), 1.0, 1.0, 0.6)
cm(k, "add", cm(G, "lathe", diz(diz(0.12, 0.0), diz(0.1, 0.09), diz(0.05, 0.2), diz(0.001, 0.28)), 24.0), ob(M, "paint"), 15968704.0, (say(s) * 0.5), 1.76, 0.07, 0.0, 0.0, ((-say(s)) * 0.16), 1.0, 1.0, 0.5)
}
Yok })
cm(k, "add", cm(G, "cyl", 0.34, 0.34, 0.05, 30.0), ob(M, "matte"), 3088922.0, (-0.95), 0.5, 0.65, (Math.PI / 2.0))
cm(k, "add", cm(G, "tor", 0.35, 0.05, 30.0), ob(M, "paint"), 16775920.0, (-0.95), 0.5, 0.67)
cm(k, "add", cm(G, "box", 1.0, 0.1, 1.0, 0.05), ob(M, "wood"), 13144150.0, 0.85, 0.06, (-0.15))
cm(k, "add", cm(G, "cyl", 0.13, 0.13, 1.25, 20.0), ob(M, "matte"), 14271642.0, 0.85, 0.7, (-0.15))
run {
var i: Any? = 0.0
d445@ while ((say(i) < 11.0)) {
cm(k, "add", cm(G, "tor", 0.132, 0.016, 18.0), ob(M, "matte"), 12164198.0, 0.85, (0.15 + (say(i) * 0.11)), (-0.15), (Math.PI / 2.0))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.0), diz(0.42, 0.0), diz(0.48, 0.08), diz(0.42, 0.16), diz(0.001, 0.13)), 26.0), ob(M, "cloth"), 15043240.0, 0.85, 1.32, (-0.15))
cm(k, "add", cm(G, "cyl", 0.006, 0.006, 0.4, 5.0), ob(M, "matte"), 16777215.0, 1.2, 1.15, 0.05)
cm(k, "add", cm(G, "sph", 0.08, 14.0), ob(M, "cloth"), 16763196.0, 1.2, 0.93, 0.05)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.19, 0.0), diz(0.23, 0.1), diz(0.18, 0.1), diz(0.16, 0.04), diz(0.001, 0.04)), 24.0), ob(M, "paint"), 4891591.0, 0.1, 0.02, 0.62)
cm(k, "add", cm(G, "sph", 0.14, 18.0), ob(M, "cloth"), 14235198.0, 1.35, 0.14, 0.6)
Yok }, "sera", Fn f446@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 3.6, 0.3, 3.5, 0.05), ob(M, "brick"), 12873818.0, 0.0, 0.15, 0.0)
cm(k, "add", cm(G, "box", 3.3, 0.08, 3.2, 0.02), ob(M, "soil"), 7029798.0, 0.0, 0.31, 0.0)
var W2: Any? = 1.7
var L: Any? = 3.3
var H0: Any? = 1.35
run {
var i: Any? = 0.0
d447@ while ((say(i) <= 4.0)) {
var z: Any? = (((say(i) / 4.0) - 0.5) * say(L))
d448@ for (e448 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e448
cm(k, "add", cm(G, "box", 0.08, H0, 0.08, 0.02), ob(M, "paint"), 16777215.0, (say(s) * say(W2)), (0.3 + (say(H0) / 2.0)), z)
}
var p: Any? = diz()
run {
var j: Any? = 0.0
d449@ while ((say(j) <= 10.0)) {
var a: Any? = ((say(j) / 10.0) * Math.PI)
cm(p, "push", diz((kotlin.math.cos(say(a)) * say(W2)), art(art(0.3, H0), (kotlin.math.sin(say(a)) * 0.95)), z))
j = say(j) + 1.0
}
}
cm(k, "add", cm(G, "tube", p, 0.042, 26.0, 8.0), ob(M, "paint"), 16777215.0)
i = say(i) + 1.0
}
}
d450@ for (e450 in yinele(diz(0.0, 0.5, 1.0, 1.57, 2.14, 2.64, 3.14))) {
var a: Any? = e450
cm(k, "add", cm(G, "box", 0.06, 0.06, L, 0.015), ob(M, "paint"), 16777215.0, (kotlin.math.cos(say(a)) * say(W2)), art(art(0.3, H0), (kotlin.math.sin(say(a)) * 0.95)), 0.0)
}
var v: Any? = yeni("CylinderGeometry", 1.0, 1.0, L, 30.0, 1.0, true, 0.0, Math.PI)
cm(v, "rotateZ", (Math.PI / 2.0))
cm(v, "rotateY", (Math.PI / 2.0))
cm(v, "computeBoundingBox")
if ((say(ob(ob(ob(v, "boundingBox"), "min"), "y")) < (-0.5))) {
cm(v, "rotateX", Math.PI)
}
cm(v, "scale", (say(W2) - 0.02), 0.93, 1.0)
cm(k, "add", v, ob(M, "clear2"), 15006719.0, 0.0, art(0.3, H0), 0.0)
d451@ for (e451 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e451
cm(k, "add", cm(G, "box", 0.03, H0, L, 0.005), ob(M, "clear2"), 15006719.0, (say(s) * say(W2)), (0.3 + (say(H0) / 2.0)), 0.0)
var sh: Any? = yeni("Shape")
cm(sh, "moveTo", (-say(W2)), 0.0)
cm(sh, "lineTo", W2, 0.0)
cm(sh, "lineTo", W2, H0)
run {
var j: Any? = 0.0
d452@ while ((say(j) <= 14.0)) {
var a: Any? = ((say(j) / 14.0) * Math.PI)
cm(sh, "lineTo", (kotlin.math.cos(say(a)) * say(W2)), art(H0, (kotlin.math.sin(say(a)) * 0.95)))
j = say(j) + 1.0
}
}
cm(sh, "closePath")
cm(k, "add", yeni("ShapeGeometry", sh), ob(M, "clear2"), 15006719.0, 0.0, 0.3, ((say(s) * say(L)) / 2.0))
}
cm(k, "add", cm(G, "box", 0.9, 1.7, 0.06, 0.02), ob(M, "clear2"), 12577525.0, 0.0, 1.15, ((say(L) / 2.0) + 0.04))
d453@ for (e453 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e453
cm(k, "add", cm(G, "box", 0.08, 1.75, 0.1, 0.02), ob(M, "paint"), 4165450.0, (say(s) * 0.47), 1.17, ((say(L) / 2.0) + 0.04))
}
cm(k, "add", cm(G, "box", 1.02, 0.08, 0.1, 0.02), ob(M, "paint"), 4165450.0, 0.0, 2.05, ((say(L) / 2.0) + 0.04))
run {
var i: Any? = 0.0
d454@ while ((say(i) < 9.0)) {
var x: Any? = (((say(i) % 3.0) - 1.0) * 1.0)
var z: Any? = ((bit("|", (say(i) / 3.0), 0.0) - 1.0) * 1.0)
run {
var q: Any? = 0.0
d455@ while ((say(q) < 8.0)) {
cm(k, "add", leafBlade(0.42, 0.13, 0.3, 4.0, 2.0, 0.28), ob(M, "cloth"), (if (dogru((say(q) % 2.0))) 5020207.0 else 4031782.0), x, 0.36, z, (-0.25), art((say(q) * 0.785), i))
q = say(q) + 1.0
}
}
run {
var q: Any? = 0.0
d456@ while ((say(q) < 4.0)) {
cm(k, "add", berryGeo(12.0), ob(M, "berry"), 16777215.0, art(x, (kotlin.math.cos(say(art((say(q) * 1.6), i))) * 0.3)), 0.5, art(z, (kotlin.math.sin(say(art((say(q) * 1.6), i))) * 0.3)), 0.0, 0.0, 0.0, 0.1)
q = say(q) + 1.0
}
}
i = say(i) + 1.0
}
}
Yok }, "fidanlik", Fn f457@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 3.7, 0.14, 3.6, 0.05), ob(M, "wood"), 12157000.0, 0.0, 0.07, 0.0)
run {
var i: Any? = 0.0
d458@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "box", 0.37, 0.04, 3.5, 0.015), ob(M, "wood"), ob(diz(13144150.0, 12157000.0, 13803624.0), (say(i) % 3.0)), ((-1.64) + (say(i) * 0.41)), 0.155, 0.0)
i = say(i) + 1.0
}
}
d459@ for (e459 in yinele(diz(0.0, 1.0))) {
var s: Any? = e459
var y: Any? = (0.75 + (say(s) * 0.62))
var z: Any? = ((-1.35) - (say(s) * 0.22))
cm(k, "add", cm(G, "box", 3.4, 0.08, 0.5, 0.02), ob(M, "wood"), 10118712.0, 0.0, y, z)
run {
var i: Any? = 0.0
d460@ while ((say(i) < 6.0)) {
var x: Any? = ((-1.4) + (say(i) * 0.56))
var c: Any? = ob(diz(15022143.0, 9310776.0, 16773612.0, 16761902.0, 16748464.0, 8015797.0), (say(art(i, (say(s) * 2.0))) % 6.0))
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.13, 0.0), diz(0.18, 0.22), diz(0.2, 0.22), diz(0.2, 0.27), diz(0.15, 0.27), diz(0.001, 0.24)), 18.0), ob(M, "roof"), 13199423.0, x, art(y, 0.04), z)
run {
var q: Any? = 0.0
d461@ while ((say(q) < 6.0)) {
cm(k, "add", leafBlade(0.24, 0.075, 0.3, 4.0, 2.0, 0.2), ob(M, "cloth"), (if (dogru((say(q) % 2.0))) 5020207.0 else 4031782.0), x, art(y, 0.28), z, (-0.4), art((say(q) * 1.047), i))
q = say(q) + 1.0
}
}
run {
var q: Any? = 0.0
d462@ while ((say(q) < 2.0)) {
cm(k, "add", berryGeo(10.0), ob(M, "paint"), c, art(x, (if (dogru(q)) 0.12 else (-0.1))), art(y, 0.3), art(z, 0.14), 0.0, 0.0, 0.0, 0.075)
q = say(q) + 1.0
}
}
i = say(i) + 1.0
}
}
}
d463@ for (e463 in yinele(diz((-1.6), 1.6))) {
var x: Any? = e463
cm(k, "add", cm(G, "box", 0.1, 1.75, 0.9, 0.02), ob(M, "wood"), 9067056.0, x, 0.95, (-1.42))
}
cm(k, "add", cm(G, "cyl", 0.62, 0.7, 0.12, 34.0), ob(M, "wood"), 9395252.0, 0.0, 0.78, 0.45)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.16), diz(0.34, 0.16), diz(0.2, 0.3), diz(0.14, 0.72), diz(0.001, 0.74)), 28.0), ob(M, "wood"), 10118712.0, 0.0, 0.0, 0.45)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.84), diz(0.2, 0.84), diz(0.29, 1.08), diz(0.31, 1.1), diz(0.24, 1.12), diz(0.001, 1.08)), 28.0), ob(M, "plaster"), 15985887.0, 0.0, 0.0, 0.45)
cm(k, "add", cm(G, "cyl", 0.23, 0.23, 0.03, 24.0), ob(M, "soil"), 5912608.0, 0.0, 1.1, 0.45)
cm(k, "add", cm(G, "cyl", 0.02, 0.03, 0.3, 8.0), ob(M, "cloth"), 5020207.0, 0.0, 1.24, 0.45)
run {
var q: Any? = 0.0
d464@ while ((say(q) < 7.0)) {
cm(k, "add", leafBlade(0.34, 0.12, 0.25, 4.0, 2.0, 0.25), ob(M, "cloth"), (if (dogru((say(q) % 2.0))) 6074426.0 else 4165418.0), 0.0, 1.32, 0.45, (-0.5), (say(q) * 0.9))
q = say(q) + 1.0
}
}
run {
var q: Any? = 0.0
d465@ while ((say(q) < 3.0)) {
cm(k, "add", berryGeo(14.0), ob(M, "paint"), ob(diz(16744366.0, 16761902.0, 9068496.0), q), (kotlin.math.cos((say(q) * 2.1)) * 0.2), 1.33, (0.45 + (kotlin.math.sin((say(q) * 2.1)) * 0.2)), 0.0, 0.0, 0.0, 0.09)
q = say(q) + 1.0
}
}
cm(k, "add", cm(G, "lathe0", diz(diz(0.5, 0.85), diz(0.52, 1.2), diz(0.46, 1.55), diz(0.28, 1.8), diz(0.001, 1.88)), 34.0), ob(M, "clear2"), 15006719.0, 0.0, 0.0, 0.45)
cm(k, "add", cm(G, "tor", 0.51, 0.03, 34.0), ob(M, "gold"), 14725184.0, 0.0, 0.86, 0.45, (Math.PI / 2.0))
cm(k, "add", cm(G, "sph", 0.06, 14.0), ob(M, "gold"), 14725184.0, 0.0, 1.92, 0.45)
d466@ for (e466 in yinele(diz((-1.62), 1.62))) {
var x: Any? = e466
cm(k, "add", cm(G, "cyl", 0.055, 0.065, 2.7, 10.0), ob(M, "wood"), 10118712.0, x, 1.45, 1.5)
}
d467@ for (e467 in yinele(diz((-1.62), 1.62))) {
var x: Any? = e467
cm(k, "add", cm(G, "cyl", 0.055, 0.065, 2.9, 10.0), ob(M, "wood"), 10118712.0, x, 1.55, (-1.7))
}
d468@ for (e468 in yinele(diz((-1.62), 1.62))) {
var x: Any? = e468
cm(k, "add", cm(G, "box", 0.1, 0.1, 3.4, 0.02), ob(M, "wood"), 9395252.0, x, 2.85, (-0.1), 0.06)
}
run {
var i: Any? = 0.0
d469@ while ((say(i) < 8.0)) {
cm(k, "add", cm(G, "box", 3.6, 0.06, 0.1, 0.02), ob(M, "wood"), 12157000.0, 0.0, (2.8 + ((7.0 - say(i)) * 0.028)), (1.5 - (say(i) * 0.46)))
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d470@ while ((say(i) < 34.0)) {
var x: Any? = rr((-1.75), 1.75)
var z: Any? = rr((-1.75), 1.6)
cm(k, "add", leafBlade(rr(0.25, 0.4), 0.1, 0.4, 3.0, 2.0, 0.1), ob(M, "cloth"), (if (dogru((say(i) % 2.0))) 5937720.0 else 4554540.0), x, 2.93, z, rr((-0.2), 0.5), rr(0.0, 6.3))
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d471@ while ((say(i) < 12.0)) {
cm(k, "add", cm(G, "sph", 0.055, 8.0), ob(M, "cloth"), ob(diz(16752322.0, 16777215.0), (say(i) % 2.0)), rr((-1.7), 1.7), rr(2.72, 2.95), rr((-0.2), 1.65))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.16), diz(0.2, 0.16), diz(0.24, 0.2), diz(0.22, 0.5), diz(0.18, 0.52)), 20.0), ob(M, "metal"), 9416893.0, 1.15, 0.0, 1.1)
cm(k, "add", cm(G, "tube", diz(diz(1.36, 0.3, 1.1), diz(1.55, 0.42, 1.1), diz(1.64, 0.58, 1.1)), 0.028, 10.0, 8.0), ob(M, "metal"), 9416893.0)
cm(k, "add", cm(G, "tor", 0.14, 0.02, 18.0, Math.PI), ob(M, "metal"), 8034984.0, 1.15, 0.52, 1.1)
Yok }, "mutfak", Fn f472@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 3.7, 0.16, 3.6, 0.05), ob(M, "stone"), 14273976.0, 0.0, 0.08, 0.0)
run {
var i: Any? = 0.0
d473@ while ((say(i) < 4.0)) {
run {
var j: Any? = 0.0
d474@ while ((say(j) < 4.0)) {
cm(k, "add", cm(G, "box", 0.86, 0.05, 0.84, 0.03), ob(M, "stone"), ob(diz(13615270.0, 14866112.0, 13088925.0), (say(art((say(i) * 3.0), j)) % 3.0)), ((-1.35) + (say(i) * 0.9)), 0.175, ((-1.32) + (say(j) * 0.88)))
j = say(j) + 1.0
}
}
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "box", 3.5, 1.9, 0.32, 0.04), ob(M, "brick"), 12873818.0, 0.0, 1.1, (-1.55))
cm(k, "add", cm(G, "box", 3.66, 0.16, 0.5, 0.04), ob(M, "stone"), 15326406.0, 0.0, 2.1, (-1.55))
cm(k, "add", cm(G, "box", 1.5, 1.15, 1.1, 0.06), ob(M, "stone"), 13812907.0, (-0.95), 0.76, (-0.95))
cm(k, "add", cm(G, "cyl", 0.4, 0.4, 0.12, 28.0), ob(M, "matte"), 2759188.0, (-0.95), 0.72, (-0.38), (Math.PI / 2.0))
cm(k, "add", cm(G, "cyl", 0.3, 0.3, 0.1, 24.0), ob(M, "lamp"), 16747068.0, (-0.95), 0.68, (-0.355), (Math.PI / 2.0))
cm(k, "add", cm(G, "tor", 0.42, 0.07, 26.0, Math.PI), ob(M, "brick"), 11884090.0, (-0.95), 0.72, (-0.36))
cm(k, "add", cm(G, "lathe0", diz(diz(0.72, 1.95), diz(0.6, 2.2), diz(0.34, 2.7), diz(0.27, 3.3), diz(0.001, 3.32)), 4.0), ob(M, "metal"), 12153916.0, (-0.95), 0.0, (-1.15), 0.0, (Math.PI / 4.0))
cm(k, "add", cm(G, "cyl", 0.2, 0.22, 0.5, 16.0), ob(M, "brick"), 11030068.0, (-0.95), 3.45, (-1.15))
cm(k, "add", cm(G, "cyl", 0.3, 0.3, 0.08, 16.0), ob(M, "stone"), 14865855.0, (-0.95), 3.72, (-1.15))
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 1.34), diz(0.36, 1.34), diz(0.43, 1.5), diz(0.43, 1.78), diz(0.47, 1.8), diz(0.47, 1.84), diz(0.39, 1.84), diz(0.38, 1.7), diz(0.001, 1.7)), 30.0), ob(M, "metal"), 13137466.0, (-0.95), 0.0, (-0.85))
cm(k, "add", cm(G, "cyl", 0.37, 0.37, 0.03, 26.0), ob(M, "paint"), 13770815.0, (-0.95), 1.73, (-0.85))
d475@ for (e475 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e475
cm(k, "add", cm(G, "tor", 0.1, 0.025, 14.0), ob(M, "metal"), 9063714.0, ((-0.95) + (say(s) * 0.5)), 1.66, (-0.85), 0.0, (Math.PI / 2.0))
}
cm(k, "add", cm(G, "cyl", 0.025, 0.03, 0.8, 8.0), ob(M, "wood"), 13144150.0, (-0.78), 2.05, (-0.78), 0.3, 0.0, (-0.4))
cm(k, "add", cm(G, "box", 1.65, 0.95, 0.95, 0.05), ob(M, "wood"), 9395252.0, 0.85, 0.64, (-0.98))
cm(k, "add", cm(G, "box", 1.8, 0.1, 1.08, 0.03), ob(M, "stone"), 15788250.0, 0.85, 1.16, (-0.98))
d476@ for (e476 in yinele(diz(0.45, 1.25))) {
var x: Any? = e476
cm(k, "add", cm(G, "box", 0.68, 0.7, 0.04, 0.02), ob(M, "wood"), 12157000.0, x, 0.64, (-0.49))
cm(k, "add", cm(G, "sph", 0.04, 10.0), ob(M, "gold"), 14725184.0, art(x, (if ((say(x) < 1.0)) 0.24 else (-0.24))), 0.7, (-0.455))
}
cm(k, "add", cm(G, "cyl", 0.4, 0.4, 0.2, 30.0), ob(M, "cloth"), 16177576.0, 0.55, 1.31, (-0.95))
cm(k, "add", cm(G, "cyl", 0.41, 0.41, 0.07, 30.0), ob(M, "paint"), 16774382.0, 0.55, 1.42, (-0.95))
cm(k, "add", cm(G, "cyl", 0.27, 0.27, 0.16, 28.0), ob(M, "cloth"), 15901880.0, 0.55, 1.52, (-0.95))
cm(k, "add", berryGeo(16.0), ob(M, "berry"), 16777215.0, 0.55, 1.72, (-0.95), 0.0, 0.0, 0.0, 0.15)
run {
var i: Any? = 0.0
d477@ while ((say(i) < 6.0)) {
cm(k, "add", berryGeo(10.0), ob(M, "berry"), 16777215.0, (0.55 + (kotlin.math.cos((say(i) * 1.047)) * 0.32)), 1.49, ((-0.95) + (kotlin.math.sin((say(i) * 1.047)) * 0.32)), 0.0, 0.0, 0.0, 0.075)
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d478@ while ((say(i) < 3.0)) {
cm(k, "add", cm(G, "cyl", 0.1, 0.1, 0.22, 16.0), ob(M, "clear2"), 15006719.0, (1.2 + (say(i) * 0.23)), 1.33, (-1.2))
cm(k, "add", cm(G, "cyl", 0.085, 0.085, 0.15, 16.0), ob(M, "paint"), ob(diz(12720219.0, 15769648.0, 15022416.0), i), (1.2 + (say(i) * 0.23)), 1.3, (-1.2))
cm(k, "add", cm(G, "cyl", 0.11, 0.11, 0.05, 16.0), ob(M, "cloth"), 16773328.0, (1.2 + (say(i) * 0.23)), 1.45, (-1.2))
i = say(i) + 1.0
}
}
d479@ for (e479 in yinele(diz((-1.62), 1.62))) {
var x: Any? = e479
cm(k, "add", cm(G, "cyl", 0.07, 0.08, 2.35, 12.0), ob(M, "wood"), 10118712.0, x, 1.3, 1.3)
}
cm(k, "add", cm(G, "box", 3.5, 0.13, 0.13, 0.03), ob(M, "wood"), 9395252.0, 0.0, 2.45, 1.3)
run {
var i: Any? = 0.0
d480@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "box", 0.405, 0.05, 1.9, 0.02), ob(M, "cloth"), (if (dogru((say(i) % 2.0))) 16775920.0 else 14235214.0), ((-1.62) + (say(i) * 0.405)), 2.62, 0.72, 0.13)
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d481@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "cyl", 0.2, 0.2, 0.05, 18.0), ob(M, "cloth"), (if (dogru((say(i) % 2.0))) 16775920.0 else 14235214.0), ((-1.62) + (say(i) * 0.405)), 2.44, 1.67, (Math.PI / 2.0))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "cyl", 0.55, 0.55, 0.09, 30.0), ob(M, "wood"), 13144150.0, 0.7, 0.85, 0.75)
cm(k, "add", cm(G, "cyl", 0.08, 0.14, 0.7, 14.0), ob(M, "wood"), 9395252.0, 0.7, 0.5, 0.75)
cm(k, "add", cm(G, "cyl", 0.3, 0.3, 0.03, 26.0), ob(M, "paint"), 16777215.0, 0.7, 0.91, 0.75)
cm(k, "add", cm(G, "blob", 0.2, 0.02, 18.0), ob(M, "cloth"), 16103624.0, 0.7, 1.03, 0.75)
cm(k, "add", berryGeo(12.0), ob(M, "berry"), 16777215.0, 0.7, 1.24, 0.75, 0.0, 0.0, 0.0, 0.09)
barrel(k, (-1.35), 0.16, 1.0, 0.7)
cm(k, "add", cm(G, "box", 0.62, 0.5, 0.05, 0.02), ob(M, "wood"), 7029798.0, (-0.35), 1.1, 1.36)
cm(k, "add", cm(G, "box", 0.52, 0.4, 0.02, 0.01), ob(M, "matte"), 2373420.0, (-0.35), 1.1, 1.395)
cm(k, "add", cm(G, "cyl", 0.03, 0.03, 0.9, 8.0), ob(M, "wood"), 9395252.0, (-0.35), 0.5, 1.34)
Yok }, "korkuluk", Fn f482@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "cyl", 0.06, 0.075, 2.1, 12.0), ob(M, "wood"), 10118712.0, 0.0, 1.05, 0.0)
cm(k, "add", cm(G, "cyl", 0.045, 0.045, 1.7, 12.0), ob(M, "wood"), 10118712.0, 0.0, 1.42, 0.0, 0.0, 0.0, (Math.PI / 2.0))
cm(k, "add", cm(G, "lathe", diz(diz(0.001, 0.75), diz(0.36, 0.78), diz(0.3, 1.15), diz(0.2, 1.52), diz(0.001, 1.6)), 24.0), ob(M, "cloth"), 4161461.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.7)
d483@ for (e483 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e483
cm(k, "add", cm(G, "lathe", diz(diz(0.17, 0.0), diz(0.15, 0.3), diz(0.12, 0.52)), 18.0), ob(M, "cloth"), 4161461.0, (say(s) * 0.72), 1.42, 0.0, 0.0, 0.0, ((say(s) * Math.PI) / 2.0))
run {
var i: Any? = 0.0
d484@ while ((say(i) < 7.0)) {
cm(k, "add", leafBlade(0.26, 0.02, 0.15, 3.0, 2.0, 0.0), ob(M, "cloth"), 15057500.0, (say(s) * 0.74), 1.42, 0.0, ((say(i) * 0.2) - 0.6), (((say(s) * Math.PI) / 2.0) + ((say(i) - 3.0) * 0.16)))
i = say(i) + 1.0
}
}
}
cm(k, "add", cm(G, "box", 0.2, 0.2, 0.02, 0.005), ob(M, "cloth"), 15022416.0, 0.1, 1.1, 0.235, (-0.1), 0.0, 0.2)
cm(k, "add", cm(G, "blob", 0.23, 0.03, 22.0), ob(M, "cloth"), 15323808.0, 0.0, 1.8, 0.0)
d485@ for (e485 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e485
cm(k, "add", cm(G, "sph", 0.028, 10.0), ob(M, "paint"), 2759960.0, (say(s) * 0.08), 1.84, 0.205)
}
cm(k, "add", cm(G, "tor", 0.08, 0.012, 14.0, Math.PI), ob(M, "matte"), 8010530.0, 0.0, 1.76, 0.205, 0.0, 0.0, Math.PI)
cm(k, "add", yeni("ConeGeometry", 0.03, 0.14, 12.0), ob(M, "paint"), 15895084.0, 0.0, 1.8, 0.27, (Math.PI / 2.0))
cm(k, "add", cm(G, "lathe", diz(diz(0.44, 0.0), diz(0.32, 0.02), diz(0.21, 0.06), diz(0.17, 0.26), diz(0.001, 0.4)), 26.0), ob(M, "cloth"), 12092988.0, 0.0, 1.93, 0.0)
cm(k, "add", cm(G, "tor", 0.2, 0.022, 24.0), ob(M, "cloth"), 11879215.0, 0.0, 2.0, 0.0, (Math.PI / 2.0))
Yok }, "golet", Fn f486@{ a_ -> 
var k: Any? = a_.al(0)
var R0: Any? = Yok
R0 = Fn f487@{ a_ -> 
var a: Any? = a_.al(0)
return@f487 ((2.45 + (kotlin.math.sin(((say(a) * 3.0) + 1.0)) * 0.16)) + (kotlin.math.cos((say(a) * 2.0)) * 0.14))
Yok }
var sh: Any? = yeni("Shape")
run {
var i: Any? = 0.0
d488@ while ((say(i) <= 60.0)) {
var a: Any? = ((say(i) / 60.0) * 6.2832)
cm(sh, (if (dogru(i)) "lineTo" else "moveTo"), (kotlin.math.cos(say(a)) * say(cal(R0, a))), (kotlin.math.sin(say(a)) * say(cal(R0, a))))
i = say(i) + 1.0
}
}
cm(k, "add", cm(yeni("ShapeGeometry", sh), "rotateX", ((-Math.PI) / 2.0)), ob(M, "water"), 3116976.0, 0.0, 0.07, 0.0)
run {
var i: Any? = 0.0
d489@ while ((say(i) < 30.0)) {
run gd489@{
var a: Any? = ((say(i) / 30.0) * 6.2832)
if (((say(a) > 1.35) && (say(a) < 1.8))) {
return@gd489
}
cm(k, "add", rockGeo(rr(0.2, 0.34), 0.7, 16.0), ob(M, "rock"), ob(diz(11775138.0, 12893358.0, 10327435.0), (say(i) % 3.0)), (kotlin.math.cos(say(a)) * say(art(cal(R0, a), 0.1))), 0.06, (kotlin.math.sin(say(a)) * say(art(cal(R0, a), 0.1))), 0.0, (say(a) * 3.0))
}
i = say(i) + 1.0
}
}
d490@ for (e490 in yinele(diz(diz((-1.1), (-0.7), 0.42), diz((-0.5), (-1.3), 0.34), diz(1.2, (-0.9), 0.38), diz((-1.5), 0.5, 0.3)))) {
val p491: Any? = e490
var x: Any? = sira(p491, 0)
var z: Any? = sira(p491, 1)
var s: Any? = sira(p491, 2)
var c: Any? = cm(yeni("CircleGeometry", s, 26.0, 0.35, 5.6), "rotateX", ((-Math.PI) / 2.0))
cm(k, "add", c, ob(M, "cloth"), 5216828.0, x, 0.1, z, 0.0, (say(x) * 3.0))
}
run {
var p: Any? = 0.0
d492@ while ((say(p) < 9.0)) {
cm(k, "add", leafBlade(0.2, 0.06, (-0.05), 3.0, 2.0, 0.12), ob(M, "cloth"), 16757713.0, (-1.1), 0.12, (-0.7), (-0.35), (say(p) * 0.698))
p = say(p) + 1.0
}
}
cm(k, "add", cm(G, "sph", 0.05, 10.0), ob(M, "cloth"), 16766287.0, (-1.1), 0.17, (-0.7))
run {
var i: Any? = 0.0
d493@ while ((say(i) < 13.0)) {
var a: Any? = ((3.6 + ((say(i) % 7.0) * 0.13)) + (if ((say(i) > 6.0)) 1.7 else 0.0))
var r: Any? = (2.15 + ((say(i) % 3.0) * 0.1))
var h: Any? = rr(0.9, 1.5)
var x: Any? = (kotlin.math.cos(say(a)) * say(r))
var z: Any? = (kotlin.math.sin(say(a)) * say(r))
cm(k, "add", cm(G, "cyl", 0.014, 0.02, h, 6.0), ob(M, "weed"), 7313980.0, x, (say(h) / 2.0), z)
cm(k, "add", cm(G, "cap", 0.045, 0.2, 10.0), ob(M, "matte"), 8014374.0, x, h, z)
cm(k, "add", leafBlade(0.8, 0.035, 0.3, 4.0, 2.0, 0.5), ob(M, "weed"), 6262580.0, x, 0.1, z, (-0.9), i)
i = say(i) + 1.0
}
}
cm(k, "at", 0.0, 0.0, 1.75, 0.0, Fn f494@{ a_ -> 
var k: Any? = a_.al(0)
run {
var i: Any? = 0.0
d495@ while ((say(i) < 7.0)) {
cm(k, "add", cm(G, "box", 1.0, 0.07, 0.23, 0.015), ob(M, "wood"), 12618320.0, 0.0, 0.3, (0.95 - (say(i) * 0.26)))
i = say(i) + 1.0
}
}
d496@ for (e496 in yinele(diz((-0.45), 0.45))) {
var x: Any? = e496
d497@ for (e497 in yinele(diz((-0.6), 0.3, 0.95))) {
var z: Any? = e497
cm(k, "add", cm(G, "cyl", 0.06, 0.06, 0.75, 12.0), ob(M, "wood"), 9067056.0, x, 0.2, z)
}
}
cm(k, "add", cm(G, "tube", diz(diz(0.38, 0.3, (-0.5)), diz(0.4, 1.2, (-0.8)), diz(0.35, 1.75, (-1.5))), 0.018, 14.0, 6.0), ob(M, "wood"), 9067056.0)
cm(k, "add", cm(G, "tube", diz(diz(0.35, 1.75, (-1.5)), diz(0.3, 0.8, (-1.9)), diz(0.28, 0.1, (-2.0))), 0.005, 8.0, 4.0), ob(M, "matte"), 16777215.0)
cm(k, "add", cm(G, "sph", 0.06, 12.0), ob(M, "paint"), 15022416.0, 0.28, 0.1, (-2.0))
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.15, 0.0), diz(0.19, 0.3), diz(0.16, 0.3), diz(0.13, 0.05)), 20.0), ob(M, "metal"), 12174540.0, (-0.28), 0.34, 0.5)
Yok })
Yok }, "kumes", Fn f498@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "at", (-0.5), 0.0, (-0.5), 0.0, Fn f499@{ a_ -> 
var k: Any? = a_.al(0)
d500@ for (e500 in yinele(diz((-0.8), 0.8))) {
var x: Any? = e500
d501@ for (e501 in yinele(diz((-0.6), 0.6))) {
var z: Any? = e501
cm(k, "add", cm(G, "box", 0.12, 0.7, 0.12, 0.02), ob(M, "wood"), 9067056.0, x, 0.35, z)
}
}
cm(k, "add", cm(G, "box", 1.9, 1.2, 1.5, 0.04), ob(M, "wood"), 14922346.0, 0.0, 1.2, 0.0)
gable(k, 1.95, 1.6, 1.8, 0.7, 5210012.0, ob(M, "wood"), 14922346.0, 0.2)
cm(k, "add", cm(G, "box", 0.6, 0.7, 0.05, 0.02), ob(M, "matte"), 3811872.0, 0.4, 1.05, 0.76)
win(k, (-0.45), 1.3, 0.77, 0.0, 0.45, 0.4)
cm(k, "add", cm(G, "box", 0.55, 0.06, 1.35, 0.02), ob(M, "wood"), 11039296.0, 0.4, 0.36, 1.3, 0.55)
run {
var i: Any? = 0.0
d502@ while ((say(i) < 5.0)) {
cm(k, "add", cm(G, "box", 0.55, 0.05, 0.05, 0.01), ob(M, "wood"), 9067056.0, 0.4, (0.64 - (say(i) * 0.15)), (0.9 + (say(i) * 0.24)), 0.55)
i = say(i) + 1.0
}
}
Yok })
cm(k, "add", cm(G, "blob", 0.42, 0.05, 18.0), ob(M, "matte"), 15057500.0, 1.2, 0.1, 0.9, 0.0, 0.0, 0.0, 1.0, 0.4, 1.0)
Yok }, "kovan", Fn f503@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 0.95, 0.3, 0.95, 0.03), ob(M, "wood"), 10118712.0, 0.0, 0.2, 0.0)
run {
var i: Any? = 0.0
d504@ while ((say(i) < 3.0)) {
cm(k, "add", cm(G, "box", (0.86 - (say(i) * 0.02)), 0.34, (0.86 - (say(i) * 0.02)), 0.04), ob(M, "wood"), ob(diz(16765286.0, 16773583.0, 16761418.0), i), 0.0, (0.52 + (say(i) * 0.35)), 0.0)
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "box", 1.05, 0.1, 1.05, 0.04), ob(M, "metal"), 13226710.0, 0.0, 1.44, 0.0)
cm(k, "add", cm(G, "box", 0.42, 0.06, 0.06, 0.01), ob(M, "matte"), 3811872.0, 0.0, 0.44, 0.43)
d505@ for (e505 in yinele(diz((-0.7), 0.7))) {
var x: Any? = e505
run {
var p: Any? = 0.0
d506@ while ((say(p) < 6.0)) {
cm(k, "add", leafBlade(0.16, 0.05, 0.15, 2.0, 2.0, 0.02), ob(M, "cloth"), 12160255.0, x, 0.34, 0.6, 0.0, (say(p) * 1.047))
p = say(p) + 1.0
}
}
}
Yok })
}
