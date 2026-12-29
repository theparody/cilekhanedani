// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

internal fun veri2() {
TOWN = nes("market", Fn f96@{ a_ -> 
var k: Any? = a_.al(0)
yard(k, 9.8, 5.7, 13944233.0)
var stall: Any? = Yok
stall = Fn f97@{ a_ -> 
var x: Any? = a_.al(0)
var c: Any? = a_.al(1)
var goods: Any? = a_.al(2)
return@f97 cm(k, "at", x, 0.0, (-1.1), 0.0, Fn f98@{ a_ -> 
var k: Any? = a_.al(0)
d99@ for (e99 in yinele(diz((-1.2), 1.2))) {
var a: Any? = e99
d100@ for (e100 in yinele(diz((-0.8), 0.8))) {
var b: Any? = e100
cm(k, "add", cm(G, "cyl", 0.06, 0.07, (if ((say(b) > 0.0)) 2.2 else 2.65), 12.0), ob(M, "wood"), 10118712.0, a, (if ((say(b) > 0.0)) 1.1 else 1.32), b)
}
}
cm(k, "add", cm(G, "box", 2.6, 0.1, 1.1, 0.03), ob(M, "wood"), 12618320.0, 0.0, 0.95, 0.5)
cm(k, "add", cm(G, "box", 2.5, 0.85, 0.06, 0.02), ob(M, "wood"), 11039296.0, 0.0, 0.5, 1.0)
awning(k, 0.0, 2.72, (-1.0), 0.0, 2.8, 2.35, c, 16774890.0, 0.62)
cm(k, "add", cm(G, "box", 2.5, 1.7, 0.06, 0.02), ob(M, "wood"), 12157000.0, 0.0, 1.2, (-0.85))
cal(goods, k)
Yok })
Yok }
cal(stall, (-3.2), 14235198.0, Fn f101@{ a_ -> 
var k: Any? = a_.al(0)
d102@ for (e102 in yinele(diz((-0.8), 0.0, 0.8))) {
var x: Any? = e102
crate(k, x, 1.0, 0.5, 0.0, "berry", 0.85)
}
Yok })
cal(stall, 0.0, 4165450.0, Fn f103@{ a_ -> 
var k: Any? = a_.al(0)
run {
var i: Any? = 0.0
d104@ while ((say(i) < 5.0)) {
jar(k, ((-1.0) + (say(i) * 0.5)), 1.0, 0.35, 0.34, ob(diz(12720219.0, 13849658.0, 10229328.0), (say(i) % 3.0)))
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d105@ while ((say(i) < 4.0)) {
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.1, 0.0), diz(0.1, 0.28), diz(0.04, 0.4), diz(0.04, 0.5)), 16.0), ob(M, "glass"), 16098239.0, ((-0.75) + (say(i) * 0.5)), 1.0, 0.8)
i = say(i) + 1.0
}
}
Yok })
cal(stall, 3.2, 15047215.0, Fn f106@{ a_ -> 
var k: Any? = a_.al(0)
run {
var i: Any? = 0.0
d107@ while ((say(i) < 4.0)) {
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.2, 0.0), diz(0.28, 0.12), diz(0.24, 0.15), diz(0.001, 0.2)), 22.0), ob(M, "matte"), 13998670.0, ((-0.9) + (say(i) * 0.6)), 1.0, 0.4)
cm(k, "add", cm(G, "sph", 0.12, 14.0), ob(M, "paint"), ob(diz(15753874.0, 5227511.0, 16766287.0, 11225020.0), i), ((-0.7) + (say(i) * 0.45)), 1.1, 0.82)
i = say(i) + 1.0
}
}
Yok })
d108@ for (e108 in yinele(diz((-4.7), 4.7))) {
var x: Any? = e108
cm(k, "add", cm(G, "cyl", 0.05, 0.07, 3.6, 12.0), ob(M, "wood"), 9067056.0, x, 1.8, 1.9)
cm(k, "add", cm(G, "sph", 0.1, 14.0), ob(M, "gold"), 16765040.0, x, 3.65, 1.9)
}
var pts: Any? = diz()
run {
var i: Any? = 0.0
d109@ while ((say(i) <= 14.0)) {
var t: Any? = (say(i) / 14.0)
cm(pts, "push", diz(((-4.7) + (say(t) * 9.4)), (3.5 - (kotlin.math.sin((say(t) * Math.PI)) * 0.75)), 1.9))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "tube", pts, 0.015, 60.0, 5.0), ob(M, "matte"), 16777215.0)
run {
var i: Any? = 0.0
d110@ while ((say(i) < 22.0)) {
var t: Any? = (say(art(i, 0.5)) / 22.0)
var s: Any? = yeni("Shape")
cm(s, "moveTo", (-0.16), 0.0)
cm(s, "lineTo", 0.16, 0.0)
cm(s, "lineTo", 0.0, (-0.36))
cm(s, "closePath")
cm(k, "add", yeni("ShapeGeometry", s), ob(M, "cloth"), ob(diz(15022416.0, 16777215.0, 16037436.0, 4890714.0), (say(i) % 4.0)), ((-4.7) + (say(t) * 9.4)), (3.48 - (kotlin.math.sin((say(t) * Math.PI)) * 0.75)), 1.9)
i = say(i) + 1.0
}
}
cm(k, "at", 4.1, 0.0, 1.75, (-0.45), Fn f111@{ a_ -> 
var k: Any? = a_.al(0)
d112@ for (e112 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e112
cm(k, "add", cm(G, "box", 0.1, 1.9, 0.1, 0.02), ob(M, "wood"), 8014374.0, (say(s) * 0.62), 0.95, 0.0)
}
cm(k, "add", cm(G, "box", 1.4, 1.0, 0.08, 0.03), ob(M, "wood"), 12157000.0, 0.0, 1.4, 0.0)
run {
var i: Any? = 0.0
d113@ while ((say(i) < 5.0)) {
cm(k, "add", cm(G, "box", 0.32, 0.36, 0.01, 0.004), ob(M, "matte"), 16775920.0, ((-0.42) + ((say(i) % 3.0) * 0.42)), (1.63 - (kotlin.math.floor((say(i) / 3.0)) * 0.44)), 0.05, 0.0, 0.0, rr((-0.1), 0.1))
i = say(i) + 1.0
}
}
Yok })
barrel(k, (-4.5), 0.06, 0.4)
pot(k, (-4.4), 2.3, 0.8, diz(16777215.0, 15022416.0))
lampPost(k, (-1.6), 2.5)
lampPost(k, 1.6, 2.5)
Yok }, "house", Fn f114@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "at", 0.0, 0.0, (-0.3), 0.0, Fn f115@{ a_ -> 
var k: Any? = a_.al(0)
plinth(k, 5.6, 3.9)
cm(k, "add", cm(G, "box", 5.2, 2.6, 3.5, 0.06), ob(M, "plaster"), 16774368.0, 0.0, 1.55, 0.0)
gable(k, 5.3, 3.7, 2.85, 2.0, 12143156.0, ob(M, "plaster"), 16774368.0, 0.45)
win(k, (-1.6), 1.7, 1.76, 0.0, 1.0, 1.1, nes("shut", 4886362.0, "flowers", 1.0))
win(k, 1.6, 1.7, 1.76, 0.0, 1.0, 1.1, nes("shut", 4886362.0, "flowers", 1.0))
door(k, 0.0, 1.75, 0.0, 1.0, 1.9, 4886362.0, 0.3)
win(k, 2.61, 1.7, 0.0, (Math.PI / 2.0), 1.0, 1.1, nes("shut", 4886362.0))
win(k, 2.66, 3.6, 0.0, (Math.PI / 2.0), 0.7, 0.8)
win(k, (-2.61), 1.7, 0.0, ((-Math.PI) / 2.0), 1.0, 1.1, nes("shut", 4886362.0))
chimney(k, 1.5, 3.4, (-0.8), 2.1)
cm(k, "add", cm(G, "box", 3.0, 0.16, 1.3, 0.04), ob(M, "wood"), 12157000.0, 0.0, 0.26, 2.35)
d116@ for (e116 in yinele(diz((-1.4), 1.4))) {
var x: Any? = e116
cm(k, "add", cm(G, "cyl", 0.08, 0.08, 2.2, 14.0), ob(M, "paint"), 16777215.0, x, 1.4, 2.85)
}
cm(k, "at", 0.0, 2.75, 1.75, 0.0, Fn f117@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "tiles", 3.4, 1.5), ob(M, "roof"), 12143156.0, 0.0, 0.05, 0.0, 0.25)
cm(k, "add", cm(G, "box", 3.4, 0.08, 1.5, 0.02), ob(M, "wood"), 9067062.0, 0.0, (-0.17), 0.72, 0.25)
Yok })
Yok })
cm(k, "at", (-3.0), 0.0, 2.2, 0.0, Fn f118@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "box", 0.09, 1.0, 0.09, 0.02), ob(M, "wood"), 9067056.0, 0.0, 0.5, 0.0)
cm(k, "add", cm(G, "cap", 0.18, 0.34, 14.0), ob(M, "paint"), 14235198.0, 0.0, 1.12, 0.0, (Math.PI / 2.0))
Yok })
pot(k, (-1.9), 2.4, 0.9, diz(15022416.0, 16763196.0))
pot(k, 1.9, 2.4, 0.9, diz(16777215.0, 16748469.0))
Yok }, "tree", Fn f119@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "lathe0", diz(diz(1.9, 0.0), diz(1.9, 0.3), diz(1.86, 0.34), diz(1.66, 0.34), diz(1.62, 0.2)), 48.0), ob(M, "plaster"), 14471096.0, 0.0, 0.0, 0.0)
run {
var sg: Any? = cm(yeni("CircleGeometry", 1.66, 40.0), "rotateX", ((-Math.PI) / 2.0))
boxUV(sg, 0.55)
cm(k, "add", sg, ob(M, "soil"), 7029798.0, 0.0, 0.25, 0.0)
}
var br: Any? = treeBranches(k, ob(M, "bark"), 9069128.0, 1.35)
foliage(k, ob(M, "blossom"), 16777215.0, br, 1.45, 430.0, 1.35)
run {
var i: Any? = 0.0
d120@ while ((say(i) < 44.0)) {
var a: Any? = (say(i) * 2.4)
var r: Any? = (0.62 + (0.95 * kotlin.math.sqrt((say(i) / 44.0))))
var x: Any? = (kotlin.math.cos(say(a)) * say(r))
var z: Any? = (kotlin.math.sin(say(a)) * say(r))
var h: Any? = rr(0.16, 0.3)
var c: Any? = ob(diz(16763196.0, 16777215.0, 16744366.0, 12160255.0), (say(i) % 4.0))
cm(k, "add", cm(G, "cyl", 0.01, 0.012, h, 5.0), ob(M, "cloth"), 6068796.0, x, (0.25 + (say(h) / 2.0)), z)
run {
var q: Any? = 0.0
d121@ while ((say(q) < 4.0)) {
cm(k, "add", leafBlade(0.2, 0.04, 0.1, 3.0, 2.0, 0.08), ob(M, "cloth"), 5147188.0, x, 0.26, z, (-0.4), art((say(q) * 1.6), i))
q = say(q) + 1.0
}
}
run {
var q: Any? = 0.0
d122@ while ((say(q) < 6.0)) {
cm(k, "add", leafBlade(0.1, 0.035, 0.15, 2.0, 2.0, 0.02), ob(M, "cloth"), c, x, art(0.25, h), z, 0.0, (say(q) * 1.047))
q = say(q) + 1.0
}
}
cm(k, "add", cm(G, "sph", 0.028, 7.0), ob(M, "cloth"), 16766287.0, x, art(0.265, h), z)
i = say(i) + 1.0
}
}
Yok })
OBM = nes("cali", Fn f136@{ a_ -> 
var k: Any? = a_.al(0)
foliage(k, ob(M, "foliage"), 16777215.0, diz(diz(0.0, 0.42, 0.0, 0.55), diz(0.42, 0.32, 0.12, 0.42), diz((-0.38), 0.34, 0.18, 0.44), diz(0.02, 0.36, (-0.38), 0.44)), 0.8, 80.0, 1.0)
run {
var i: Any? = 0.0
d137@ while ((say(i) < 9.0)) {
var a: Any? = (say(i) * 2.4)
cm(k, "add", cm(G, "sph", 0.05, 9.0), ob(M, "paint"), 13184853.0, (kotlin.math.cos(say(a)) * 0.62), (0.3 + ((say(i) % 3.0) * 0.22)), (kotlin.math.sin(say(a)) * 0.62))
i = say(i) + 1.0
}
}
Yok }, "tas", Fn f138@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", rockGeo(0.55), ob(M, "rock"), 11775138.0, (-0.12), 0.26, (-0.08))
cm(k, "add", rockGeo(0.32), ob(M, "rock"), 10656658.0, 0.48, 0.14, 0.3)
cm(k, "add", rockGeo(0.2, 0.8, 20.0), ob(M, "rock"), 12433067.0, 0.02, 0.1, 0.62)
run {
var i: Any? = 0.0
d139@ while ((say(i) < 5.0)) {
cm(k, "add", leafBlade(0.34, 0.025, 0.2, 3.0, 2.0, 0.02), ob(M, "cloth"), 6263602.0, (-0.5), 0.0, 0.4, (-1.1), (say(i) * 1.2))
i = say(i) + 1.0
}
}
Yok }, "kutuk", Fn f140@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.62, (-0.05)), diz(0.5, 0.06), diz(0.42, 0.2), diz(0.4, 0.55)), 26.0), ob(M, "bark"), 9266500.0)
cm(k, "add", cm(G, "cyl", 0.39, 0.39, 0.03, 26.0), ob(M, "matte"), 14463610.0, 0.0, 0.55, 0.0)
d141@ for (e141 in yinele(diz(0.12, 0.22, 0.31))) {
var q: Any? = e141
cm(k, "add", cm(G, "tor", q, 0.01, 26.0), ob(M, "matte"), 11896142.0, 0.0, 0.567, 0.0, (Math.PI / 2.0))
}
run {
var i: Any? = 0.0
d142@ while ((say(i) < 5.0)) {
var a: Any? = ((say(i) * 1.257) + 0.4)
cm(k, "add", cm(G, "tube", diz(diz((kotlin.math.cos(say(a)) * 0.36), 0.16, (kotlin.math.sin(say(a)) * 0.36)), diz((kotlin.math.cos(say(a)) * 0.62), 0.06, (kotlin.math.sin(say(a)) * 0.62)), diz((kotlin.math.cos(say(art(a, 0.2))) * 0.85), (-0.05), (kotlin.math.sin(say(art(a, 0.2))) * 0.85))), 0.085, 8.0, 8.0), ob(M, "bark"), 9266500.0)
i = say(i) + 1.0
}
}
mushroom(k, 0.55, 0.5, 1.25)
mushroom(k, 0.72, 0.28, 0.85)
Yok }, "kalas", Fn f143@{ a_ -> 
var k: Any? = a_.al(0)
log(k, 0.0, 0.27, (-0.34), 0.27, 3.1)
log(k, 0.1, 0.27, 0.24, 0.27, 3.0)
log(k, (-0.05), 0.72, (-0.05), 0.26, 2.9)
cm(k, "add", cm(G, "box", 2.9, 0.09, 0.3, 0.02), ob(M, "wood"), 14263654.0, 0.1, 0.1, 0.68, 0.0, 0.06)
cm(k, "add", cm(G, "box", 2.6, 0.09, 0.3, 0.02), ob(M, "wood"), 13210709.0, (-0.1), 0.19, 0.7, 0.0, (-0.05))
d144@ for (e144 in yinele(diz((-0.9), 0.9))) {
var x: Any? = e144
cm(k, "add", cm(G, "tor", 0.62, 0.025, 28.0), ob(M, "matte"), 13350026.0, x, 0.43, (-0.05), 0.0, (Math.PI / 2.0), 0.0, 1.0, 0.86, 1.0)
}
Yok }, "agac", Fn f145@{ a_ -> 
var k: Any? = a_.al(0)
var br: Any? = treeBranches(k, ob(M, "bark"), 8215102.0, 1.3)
foliage(k, ob(M, "foliage"), 16777215.0, br, 1.55, 260.0, 1.2)
run {
var i: Any? = 0.0
d146@ while ((say(i) < 6.0)) {
var a: Any? = (say(i) * 1.05)
cm(k, "add", cm(G, "tube", diz(diz((kotlin.math.cos(say(a)) * 0.3), 0.22, (kotlin.math.sin(say(a)) * 0.3)), diz((kotlin.math.cos(say(a)) * 0.65), 0.05, (kotlin.math.sin(say(a)) * 0.65)), diz((kotlin.math.cos(say(a)) * 0.95), (-0.08), (kotlin.math.sin(say(a)) * 0.95))), 0.09, 8.0, 8.0), ob(M, "bark"), 8215102.0)
i = say(i) + 1.0
}
}
Yok }, "hazine", Fn f147@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "blob", 0.72, 0.04, 26.0), ob(M, "soil"), 8015404.0, 0.0, 0.02, 0.0, 0.0, 0.0, 0.0, 1.0, 0.3, 1.0)
d148@ for (e148 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e148
cm(k, "add", cm(G, "box", 1.15, 0.07, 0.24, 0.03), ob(M, "wood"), 14235198.0, 0.0, 0.25, 0.0, 0.0, ((say(s) * Math.PI) / 4.0))
}
cm(k, "add", cm(G, "cyl", 0.035, 0.035, 1.1, 10.0), ob(M, "wood"), 12618320.0, 0.55, 0.62, (-0.4), 0.18, 0.0, (-0.22))
cm(k, "add", cm(G, "box", 0.26, 0.34, 0.04, 0.03), ob(M, "metal"), 11845318.0, 0.44, 0.12, (-0.3), 0.18, 0.0, (-0.22))
cm(k, "add", cm(G, "cyl", 0.02, 0.02, 0.22, 8.0), ob(M, "wood"), 12618320.0, 0.67, 1.16, (-0.5), 0.0, 0.0, ((Math.PI / 2.0) - 0.22))
Yok }, "kaya", Fn f149@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", rockGeo(1.25, 0.95, 44.0), ob(M, "rock"), 11051416.0, (-0.15), 0.62, (-0.2))
cm(k, "add", rockGeo(0.8, 0.85, 34.0), ob(M, "rock"), 9998728.0, 0.95, 0.34, 0.55)
cm(k, "add", rockGeo(0.55, 0.8), ob(M, "rock"), 11775138.0, (-0.95), 0.22, 0.95)
cm(k, "add", rockGeo(0.3, 0.8, 20.0), ob(M, "rock"), 12433067.0, 0.1, 0.12, 1.3)
run {
var i: Any? = 0.0
d150@ while ((say(i) < 9.0)) {
cm(k, "add", cm(G, "sph", rr(0.08, 0.17), 12.0), ob(M, "matte"), 7701839.0, art((-0.15), rr((-0.6), 0.6)), art(1.62, rr((-0.1), 0.02)), art((-0.2), rr((-0.5), 0.5)), 0.0, 0.0, 0.0, 1.3, 0.35, 1.3)
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d151@ while ((say(i) < 7.0)) {
cm(k, "add", leafBlade(0.45, 0.03, 0.2, 3.0, 2.0, 0.02), ob(M, "cloth"), 6263602.0, 1.3, 0.0, (-0.5), (-1.1), (say(i) * 0.9))
i = say(i) + 1.0
}
}
Yok })
obI = nes()
OBMAX = 30.0
obSel = null
PEOPLE = diz(nes("shirt", 4161461.0, "pants", 4869980.0, "hair", 4861727.0), nes("shirt", 14711450.0, "pants", 7031418.0, "hair", 9062946.0, "apron", 16777215.0), nes("shirt", 6265418.0, "pants", 5916210.0, "hat", 15323018.0), nes("shirt", 14721072.0, "pants", 3493995.0, "hair", 2038298.0, "skin", 12155472.0), nes("shirt", 15986920.0, "pants", 8010546.0, "hair", 12169898.0), nes("shirt", 9068464.0, "pants", 4144966.0, "hat", 8018490.0, "skin", 13933168.0), nes("shirt", 14235198.0, "pants", 4872762.0, "hair", 2759186.0))
legs = diz()
wheels = diz()
_m = yeni("Matrix4")
_q = yeni("Quaternion")
_e = yeni("Euler", 0.0, 0.0, 0.0, "YXZ")
_v = yeni("Vector3")
_s = yeni("Vector3")
ZERO = cm(yeni("Matrix4"), "makeScale", 0.0, 0.0, 0.0)
tuftData = diz()
flowerData = diz()
KN = diz("dag", "beyaz", "altin", "yaban", "inci", "ayaz", "mercan", "bal", "gece", "hanedan")
F = nes()
PL = diz(diz((-0.48), (-0.5)), diz((-0.48), 0.48), diz(0.48, (-0.48)), diz(0.48, 0.5))
CLEAN_MS = 1300.0
ORDER = diz(0.0, 1.0, 3.0, 2.0)
cleaning = Harita()
swings = Harita()
flee = diz()
worker = diz()
hoe = diz()
axe = diz()
pickx = diz()
bedCol = nes("1", C(7297590.0), "2", C(8015404.0), "3", C(6175264.0), "4", C(6832938.0), "5", C(8019000.0))
pop = Harita()
dyn = Kume()
PESTS = diz("snake", "lizard", "mosquito")
_bc = yeni("Color")
shift = Harita()
area = diz(0.0, 0.0, N, N)
trees = diz()
opening = null
occ = Harita()
SIZE = nes("market", diz(5.0, 3.0), "house", diz(4.0, 3.0), "tree", diz(2.0, 2.0))
START = nes("market", nes("cx", 17.0, "cz", 18.0, "r", 0.0), "tree", nes("cx", 10.0, "cz", 13.0, "r", 0.0), "house", nes("cx", 17.0, "cz", 10.0, "r", 0.0))
NAMES = nes("market", "Pazar", "house", "Çiftlik Evi", "tree", "Bilgi Ağacı")
objs = nes()
partData = diz()
smokeS = diz()
pi = 0.0
smokeT = 0.0
bumps = nes()
cloudP = null
introT = 0.0
introA = null
hush = false
proxies = diz()
lastState = diz()
noCls = nes("add", Fn f328@{ a_ -> Yok }, "remove", Fn f329@{ a_ -> Yok }, "contains", Fn f330@{ a_ -> 
return@f330 false
Yok })
timers = nes()
DMAX = 92.0
finK = 0.0
cam = nes("x", 0.0, "z", 0.0, "tx", 0.0, "tz", 0.0, "dist", 34.0, "tdist", 34.0, "yaw", 0.38, "tyaw", 0.38, "vx", 0.0, "vz", 0.0, "offX", 0.0, "offY", 0.0)
}
