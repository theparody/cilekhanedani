// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

fun bump(a0_: Any? = Yok): Any? {
var id: Any? = a0_
if (dogru(ob(objs, id))) {
ata(bumps, id, 0.42)
}
return Yok
}
val bump_f = Fn { a_ -> bump(a_.al(0)) }

fun celebrate(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var o: Any? = ob(objs, id)
if (!dogru(o)) {
return Yok
}
bump(id)
burst(ob(o, "x"), ob(o, "z"), diz(16766287.0, 16734830.0, 7259903.0, 10870890.0), 34.0, 2.0)
run {
var i: Any? = 0.0
d321@ while ((say(i) < 3.0)) {
val i_d321: Any? = i
sonra(Fn f322@{ a_ -> 
return@f322 firework(art(ob(o, "x"), rr((-2.0), 2.0)), rr(6.0, 9.0), art(ob(o, "z"), rr((-1.0), 1.0)), 30.0, 4.5)
Yok }, (say(i_d321) * 260.0))
i = say(i) + 1.0
}
}
return Yok
}
val celebrate_f = Fn { a_ -> celebrate(a_.al(0)) }

fun stepBump(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
d323@ for (e323 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e323
var o: Any? = ob(objs, id)
var d: Any? = ob(ob(GAME, "producers"), id)
if ((!dogru(o) || !dogru(ob(o, "g")))) {
continue@d323
}
if (es(ob(o, "sc0"), Yok)) {
ata(o, "sc0", ob(ob(ob(o, "g"), "scale"), "y"))
}
var b: Any? = (if ((say(ob(bumps, id)) > 0.0)) ob(bumps, id) else 0.0)
var w: Any? = (if ((!dogru(ob(d, "upgrading")) && (say(ob(d, "produceEnd")) > 0.0))) (kotlin.math.sin((say(ob(uT, "value")) * 9.0)) * 0.008) else 0.0)
var q: Any? = (if (dogru(b)) ((kotlin.math.sin((((1.0 - (say(b) / 0.42)) * Math.PI) * 2.5)) * (say(b) / 0.42)) * 0.13) else 0.0)
cm(ob(ob(o, "g"), "scale"), "set", (say(ob(o, "sc0")) * (1.0 + (say(q) * 0.6))), (say(ob(o, "sc0")) * say(art((1.0 - say(q)), w))), (say(ob(o, "sc0")) * (1.0 + (say(q) * 0.6))))
if (dogru(b)) {
ata(bumps, id, say(ob(bumps, id)) - (say(dt)))
}
}
var m: Any? = ob(objs, "market")
if ((dogru(m) && (say(ob(bumps, "market")) > 0.0))) {
ata(bumps, "market", say(ob(bumps, "market")) - (say(dt)))
var b: Any? = enb(0.0, say(ob(bumps, "market")))
var q: Any? = ((kotlin.math.sin((((1.0 - (say(b) / 0.42)) * Math.PI) * 2.5)) * (say(b) / 0.42)) * 0.08)
cm(ob(ob(m, "g"), "scale"), "set", (1.0 + (say(q) * 0.5)), (1.0 - say(q)), (1.0 + (say(q) * 0.5)))
}
return Yok
}
val stepBump_f = Fn { a_ -> stepBump(a_.al(0)) }

fun intro(): Any? {
if ((dogru(inTutorial()) || dogru(ob(cal(G_matchMedia, "(prefers-reduced-motion: reduce)"), "matches")))) {
return Yok
}
introT = 2.6
introA = diz(ob(cam, "tdist"), ob(cam, "tyaw"))
return Yok
}
val intro_f = Fn { a_ -> intro() }

fun stepFx(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var any: Any? = false
cm(partData, "forEach", Fn f324@{ a_ -> 
var p: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((say(ob(p, "l")) <= 0.0)) {
return@f324 Yok
}
any = true
ata(p, "l", say(ob(p, "l")) - (say(dt)))
ata(p, "vy", say(ob(p, "vy")) - ((9.0 * say(dt))))
ata(p, "x", art(ob(p, "x"), (say(ob(p, "vx")) * say(dt))))
ata(p, "y", enb(0.04, say(art(ob(p, "y"), (say(ob(p, "vy")) * say(dt))))))
ata(p, "z", art(ob(p, "z"), (say(ob(p, "vz")) * say(dt))))
if ((say(ob(p, "l")) <= 0.0)) {
cm(parts, "setMatrixAt", i, ZERO)
} else {
setM(parts, i, ob(p, "x"), ob(p, "y"), ob(p, "z"), 0.0, (say(ob(p, "s")) * enk(1.0, (say(ob(p, "l")) * 4.0))))
}
Yok })
if (dogru(any)) {
ata(ob(parts, "instanceMatrix"), "needsUpdate", true)
}
smokeT = art(smokeT, dt)
if ((say(smokeT) > 0.32)) {
smokeT = 0.0
var now: Any? = simdi()
d325@ for (e325 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e325
var o: Any? = ob(objs, id)
var d: Any? = ob(ob(GAME, "producers"), id)
if (((!dogru(o) || !dogru(ob(o, "smoke"))) || !kiyas(">", ob(d, "produceEnd"), now))) {
continue@d325
}
var f: Any? = Yok
f = cm(smokeS, "find", Fn f326@{ a_ -> 
var q: Any? = a_.al(0)
return@f326 (say(ob(q, "l")) <= 0.0)
Yok })
if (!dogru(f)) {
break@d325
}
cm(cm(_v, "set", Yay(ob(o, "smoke"))), "applyMatrix4", ob(ob(o, "g"), "matrixWorld"))
cm(ob(ob(f, "s"), "position"), "copy", _v)
ata(f, "l", ata(f, "L", 2.4))
ata(f, "vx", (0.25 + (rastgele() * 0.2)))
}
}
d327@ for (e327 in yinele(smokeS)) {
var f: Any? = e327
if ((say(ob(f, "l")) > 0.0)) {
ata(f, "l", say(ob(f, "l")) - (say(dt)))
var t: Any? = (1.0 - (say(ob(f, "l")) / say(ob(f, "L"))))
ata(ob(f, "s"), "visible", (say(ob(f, "l")) > 0.0))
ata(ob(ob(f, "s"), "position"), "y", art(ob(ob(ob(f, "s"), "position"), "y"), (say(dt) * (0.9 - (say(t) * 0.3)))))
ata(ob(ob(f, "s"), "position"), "x", art(ob(ob(ob(f, "s"), "position"), "x"), (say(dt) * say(ob(f, "vx")))))
cm(ob(ob(f, "s"), "scale"), "setScalar", (0.35 + (say(t) * 1.5)))
ata(ob(ob(f, "s"), "material"), "opacity", (0.55 * kotlin.math.sin((enk(1.0, (say(t) * 1.15)) * Math.PI))))
}
}
return Yok
}
val stepFx_f = Fn { a_ -> stepFx(a_.al(0)) }

fun cell(a0_: Any? = Yok): Any? {
var i: Any? = a0_
return veya(ob(proxies, i)) { ata(proxies, i, nes("dataset", nes("index", i), "classList", noCls, "isTile", true, "getBoundingClientRect", Fn f331@{ a_ -> 
var t: Any? = ob(ob(GAME, "farm"), i)
val p332: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p332, 0)
var z: Any? = sira(p332, 1)
var a: Any? = project(x, 0.5, z)
var s: Any? = 26.0
return@f331 nes("left", (say(ob(a, "x")) - say(s)), "right", art(ob(a, "x"), s), "top", (say(ob(a, "y")) - say(s)), "bottom", art(ob(a, "y"), s), "width", (say(s) * 2.0), "height", (say(s) * 2.0))
Yok })) }
}
val cell_f = Fn { a_ -> cell(a_.al(0)) }

fun tile(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var t: Any? = ob(ob(GAME, "farm"), i)
if ((!dogru(t) || es(ob(t, "cx"), Yok))) {
return Yok
}
var now: Any? = simdi()
var st: Any? = ob(t, "state")
var old: Any? = ob(lastState, i)
val p333: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p333, 0)
var z: Any? = sira(p333, 1)
if (((!es(old, Yok)) && (!es(old, st)))) {
if ((es(st, 4.0) || es(st, 3.0))) {
cm(pop, "set", i, now)
}
if ((es(old, 4.0) && es(st, 2.0))) {
var c: Any? = veya(ob(nes("dag", 9048112.0, "beyaz", 16773354.0, "altin", 16763196.0, "yaban", 12062005.0, "inci", 16748464.0, "ayaz", 9425141.0, "mercan", 16738885.0, "bal", 15766042.0, "gece", 5910432.0, "hanedan", 14686296.0), ob(t, "kind"))) { 15022389.0 }
burst(x, z, diz(c, c, 6727738.0), 12.0)
} else {
if ((es(old, 1.0) && es(st, 2.0))) {
if (dogru(hush)) {
burst(x, z, diz(8172354.0, 9067060.0), 7.0)
} else {
cm(cleaning, "set", i, now)
}
} else {
if ((es(old, 5.0) && es(st, 2.0))) {
burst(x, z, diz(8172354.0, 9067060.0, 6130220.0), 12.0)
} else {
if (es(st, 3.0)) {
burst(x, z, diz(8015404.0, 6175264.0), 7.0)
}
}
}
}
}
if ((((es(old, 1.0) && (es(st, 2.0) || es(st, 5.0))) && (!es(ob(t, "hazard"), "weed"))) && dogru(ob(t, "hazard")))) {
cm(flee, "push", nes("h", ob(t, "hazard"), "x", x, "z", z, "a", (rastgele() * 6.28), "t", 0.0))
}
if ((!es(st, 2.0))) {
cm(cleaning, "delete", i)
}
if ((!es(old, st))) {
cm(swings, "delete", i)
}
if (((!es(old, Yok)) && (!es(old, st)))) {
farmerTile(i, st, old)
}
ata(lastState, i, st)
writeTile(i, now)
dirtyInst()
if ((es(st, 5.0) && !dogru(ob(timers, i)))) {
var e: Any? = ata(timers, i, cm(G_document, "createElement", "div"))
ata(e, "className", "w-timer")
ata(e, "innerHTML", ("<span id=\"timer-" + yaz(i) + "\">...</span>"))
cm(S_("labels"), "appendChild", e)
} else {
if (((!es(st, 5.0)) && dogru(ob(timers, i)))) {
cm(ob(timers, i), "remove")
sil(timers, i)
}
}
return Yok
}
val tile_f = Fn { a_ -> tile(a_.al(0)) }

fun addTile(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var t: Any? = ob(ob(GAME, "farm"), i)
mark(i, ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
ata(lastState, i, 0.0)
cm(pop, "set", i, simdi())
refreshGrass()
tile(i)
return Yok
}
val addTile_f = Fn { a_ -> addTile(a_.al(0)) }

fun project(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var z: Any? = a2_
cm(cm(_v, "set", x, y, z), "project", camera)
return nes("x", (((say(ob(_v, "x")) * 0.5) + 0.5) * say(W)), "y", ((((-say(ob(_v, "y"))) * 0.5) + 0.5) * say(H)), "behind", (say(ob(_v, "z")) > 1.0))
}
val project_f = Fn { a_ -> project(a_.al(0), a_.al(1), a_.al(2)) }

fun updateCam(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
if ((say(introT) > 0.0)) {
if ((dogru(ob(ptrs, "size")) || dogru(sheetOpenC()))) {
introT = 0.0
} else {
introT = enb(0.0, (say(introT) - say(dt)))
var q: Any? = us((say(introT) / 2.6), 3.0)
ata(cam, "dist", ata(cam, "tdist", art(ob(introA, 0.0), (say(q) * 62.0))))
ata(cam, "yaw", ata(cam, "tyaw", (say(ob(introA, 1.0)) - (say(q) * 1.1))))
}
if ((say(introT) <= 0.0)) {
ata(cam, "tdist", ob(introA, 0.0))
ata(cam, "tyaw", ob(introA, 1.0))
}
}
var k: Any? = (1.0 - kotlin.math.exp(((-say(dt)) * 9.0)))
if (!dogru(ob(ptrs, "size"))) {
ata(cam, "tx", art(ob(cam, "tx"), (say(ob(cam, "vx")) * say(dt))))
ata(cam, "tz", art(ob(cam, "tz"), (say(ob(cam, "vz")) * say(dt))))
var f: Any? = kotlin.math.exp(((-say(dt)) * 5.0))
ata(cam, "vx", say(ob(cam, "vx")) * (say(f)))
ata(cam, "vz", say(ob(cam, "vz")) * (say(f)))
}
ata(cam, "tx", clamp(ob(cam, "tx"), (((say(ob(area, 0.0)) * say(CELL)) - say(HALF)) - 2.0), (((say(ob(area, 2.0)) * say(CELL)) - say(HALF)) + 2.0)))
ata(cam, "tz", clamp(ob(cam, "tz"), (((say(ob(area, 1.0)) * say(CELL)) - say(HALF)) - 2.0), (((say(ob(area, 3.0)) * say(CELL)) - say(HALF)) + 2.0)))
ata(cam, "x", art(ob(cam, "x"), ((say(ob(cam, "tx")) - say(ob(cam, "x"))) * say(k))))
ata(cam, "z", art(ob(cam, "z"), ((say(ob(cam, "tz")) - say(ob(cam, "z"))) * say(k))))
ata(cam, "dist", art(ob(cam, "dist"), ((say(ob(cam, "tdist")) - say(ob(cam, "dist"))) * say(k))))
ata(cam, "yaw", art(ob(cam, "yaw"), ((say(ob(cam, "tyaw")) - say(ob(cam, "yaw"))) * say(k))))
finK = art(finK, ((((if (dogru(fin)) 1.0 else 0.0) - say(finK)) * say(k)) * 0.5))
var pitch: Any? = lerp(lerp(0.62, 1.0, smooth(DMIN, 70.0, ob(cam, "dist"))), 0.24, finK)
var c: Any? = (kotlin.math.cos(say(pitch)) * say(ob(cam, "dist")))
cm(ob(camera, "position"), "set", art(ob(cam, "x"), (kotlin.math.sin(say(ob(cam, "yaw"))) * say(c))), (kotlin.math.sin(say(pitch)) * say(ob(cam, "dist"))), art(ob(cam, "z"), (kotlin.math.cos(say(ob(cam, "yaw"))) * say(c))))
cm(camera, "lookAt", ob(cam, "x"), (0.4 + (say(finK) * 4.2)), ob(cam, "z"))
var sh: Any? = S_("sheet")
var op: Any? = cm(ob(sh, "classList"), "contains", "open")
var wide: Any? = ((say(W) >= 900.0) || (say(W) > (say(H) * 1.05)))
var ox: Any? = (if ((dogru(op) && dogru(wide))) (say(ob(sh, "offsetWidth")) / 2.0) else 0.0)
var oy: Any? = (if ((dogru(op) && !dogru(wide))) (((say(ob(sh, "offsetHeight")) - say(ob(S_("game-header"), "offsetHeight"))) + 14.0) / 2.0) else 0.0)
ata(cam, "offX", art(ob(cam, "offX"), ((say(ox) - say(ob(cam, "offX"))) * say(k))))
ata(cam, "offY", art(ob(cam, "offY"), ((say(oy) - say(ob(cam, "offY"))) * say(k))))
cm(camera, "setViewOffset", W, H, ob(cam, "offX"), ob(cam, "offY"), W, H)
cm(camera, "updateMatrixWorld")
ata(ob(scene, "fog"), "near", art(ob(cam, "dist"), 38.0))
ata(ob(scene, "fog"), "far", art(ob(cam, "dist"), 190.0))
var s: Any? = clamp((say(ob(cam, "dist")) * 0.62), 14.0, 52.0)
var sc: Any? = ob(ob(sun, "shadow"), "camera")
if ((kotlin.math.abs((say(ob(sc, "right")) - say(s))) > 0.5)) {
ata(sc, "left", ata(sc, "bottom", (-say(s))))
ata(sc, "right", ata(sc, "top", s))
cm(sc, "updateProjectionMatrix")
}
var q: Any? = (((say(s) * 2.0) / say(ob(ob(ob(sun, "shadow"), "mapSize"), "x"))) * 8.0)
var sx: Any? = (yuvarla((say(ob(cam, "x")) / say(q))) * say(q))
var sz: Any? = (yuvarla((say(ob(cam, "z")) / say(q))) * say(q))
cm(ob(ob(sun, "target"), "position"), "set", sx, 0.0, sz)
cm(ob(sun, "position"), "set", (say(sx) - 34.0), 58.0, art(sz, 26.0))
cm(ob(sun, "target"), "updateMatrixWorld")
return Yok
}
val updateCam_f = Fn { a_ -> updateCam(a_.al(0)) }

fun sheetOpenC(): Any? {
return cm(ob(ob(G_document, "body"), "classList"), "contains", "sheet-open")
}
val sheetOpenC_f = Fn { a_ -> sheetOpenC() }

fun flyTo(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var z: Any? = a1_
var d: Any? = a2_
ata(cam, "tx", x)
ata(cam, "tz", z)
ata(cam, "vx", ata(cam, "vz", 0.0))
if (dogru(d)) {
ata(cam, "tdist", d)
}
return Yok
}
val flyTo_f = Fn { a_ -> flyTo(a_.al(0), a_.al(1), a_.al(2)) }

fun setRay(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
cm(nd, "set", (((say(x) / say(W)) * 2.0) - 1.0), (((-(say(y) / say(H))) * 2.0) + 1.0))
cm(ray, "setFromCamera", nd, camera)
return Yok
}
val setRay_f = Fn { a_ -> setRay(a_.al(0), a_.al(1)) }

fun groundAt(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
setRay(x, y)
return (if (dogru(cm(ob(ray, "ray"), "intersectPlane", plane, hitV))) cm(hitV, "clone") else null)
}
val groundAt_f = Fn { a_ -> groundAt(a_.al(0), a_.al(1)) }

fun pick(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var g: Any? = groundAt(x, y)
var best: Any? = (if (dogru(g)) cm(g, "distanceTo", ob(camera, "position")) else 1000000000.0)
var res: Any? = null
if (dogru(g)) {
val p334: Any? = cellOf(ob(g, "x"), ob(g, "z"))
var cx: Any? = sira(p334, 0)
var cz: Any? = sira(p334, 1)
var o: Any? = cm(occ, "get", key(cx, cz))
if (es(turu(o), "number")) {
res = nes("tile", o)
} else {
if (dogru(isOb(o))) {
res = nes("ob", obFind(o))
} else {
if (dogru(o)) {
res = nes("obj", o)
}
}
}
}
d335@ for (e335 in anahtarlar(objs)) {
var id: Any? = e335
var p: Any? = cm(ob(ray, "ray"), "intersectBox", ob(ob(objs, id), "box"), _s)
if (dogru(p)) {
var d: Any? = cm(p, "distanceTo", ob(camera, "position"))
if ((say(d) < (say(best) - 0.01))) {
best = d
res = nes("obj", id)
}
}
}
d336@ for (e336 in yinele(ob(GAME, "obstacles"))) {
var o: Any? = e336
val p337: Any? = obSize(o)
var w: Any? = sira(p337, 0)
var d: Any? = sira(p337, 1)
val p338: Any? = obCenter(o)
var x: Any? = sira(p338, 0)
var z: Any? = sira(p338, 1)
var e: Any? = (if (es(ob(o, "t"), "agac")) 0.5 else 0.9)
cm(ob(obBox, "min"), "set", (say(x) - (say(w) * say(e))), 0.0, (say(z) - (say(d) * say(e))))
cm(ob(obBox, "max"), "set", art(x, (say(w) * say(e))), ob(ob(OBSTACLES_DB, ob(o, "t")), "h"), art(z, (say(d) * say(e))))
var p: Any? = cm(ob(ray, "ray"), "intersectBox", obBox, _s)
if (dogru(p)) {
var q: Any? = cm(p, "distanceTo", ob(camera, "position"))
if ((say(q) < (say(best) - 0.01))) {
best = q
res = nes("ob", o)
}
}
}
if (dogru(ob(truck, "visible"))) {
var p: Any? = cm(ob(ray, "ray"), "intersectBox", truckBox, _s)
if ((dogru(p) && kiyas("<", cm(p, "distanceTo", ob(camera, "position")), best))) {
best = cm(p, "distanceTo", ob(camera, "position"))
res = nes("obj", "truck")
}
}
d339@ for (e339 in yinele(diz(stopBox, (if (dogru(ob(cart, "visible"))) cartBox else null)))) {
var b: Any? = e339
if (dogru(b)) {
var p: Any? = cm(ob(ray, "ray"), "intersectBox", b, _s)
if ((dogru(p) && kiyas("<", cm(p, "distanceTo", ob(camera, "position")), best))) {
best = cm(p, "distanceTo", ob(camera, "position"))
res = nes("obj", "merchant")
}
}
}
return res
}
val pick_f = Fn { a_ -> pick(a_.al(0), a_.al(1)) }

fun inTutorial(): Any? {
return (say(ob(GAME, "guide")) < 4.0)
}
val inTutorial_f = Fn { a_ -> inTutorial() }

fun act(a0_: Any? = Yok): Any? {
var i: Any? = a0_
if ((!dogru(paint) || dogru(cm(ob(paint, "seen"), "has", i)))) {
return Yok
}
cm(ob(paint, "seen"), "add", i)
handleCellClick(i, cell(i))
if (dogru(cm(ob(S_("custom-modal"), "classList"), "contains", "open"))) {
paint = null
}
return Yok
}
val act_f = Fn { a_ -> act(a_.al(0)) }

fun bindInput(a0_: Any? = Yok): Any? {
var cv: Any? = a0_
var two: Any? = Yok
two = Fn f340@{ a_ -> 
val p341: Any? = diz(Yay(cm(ptrs, "values")))
var a: Any? = sira(p341, 0)
var b: Any? = sira(p341, 1)
return@f340 nes("d", kotlin.math.hypot((say(ob(a, "x")) - say(ob(b, "x"))), (say(ob(a, "y")) - say(ob(b, "y")))), "a", kotlin.math.atan2((say(ob(b, "y")) - say(ob(a, "y"))), (say(ob(b, "x")) - say(ob(a, "x")))), "x", (say(art(ob(a, "x"), ob(b, "x"))) / 2.0), "y", (say(art(ob(a, "y"), ob(b, "y"))) / 2.0))
Yok }
cm(cv, "addEventListener", "pointerdown", Fn f342@{ a_ -> 
var e: Any? = a_.al(0)
if (!dogru(ready)) {
return@f342 Yok
}
try {
cm(cv, "setPointerCapture", ob(e, "pointerId"))
} catch (h343: Exception) {
val alt1: Any? = hata(h343)
}
cm(ptrs, "set", ob(e, "pointerId"), nes("x", ob(e, "clientX"), "y", ob(e, "clientY"), "x0", ob(e, "clientX"), "y0", ob(e, "clientY"), "btn", ob(e, "button"), "t", cm(G_performance, "now")))
ata(cam, "vx", ata(cam, "vz", 0.0))
iptal(holdT)
if (es(ob(ptrs, "size"), 1.0)) {
moved = false
paint = null
g0 = groundAt(ob(e, "clientX"), ob(e, "clientY"))
var h: Any? = pick(ob(e, "clientX"), ob(e, "clientY"))
if (((dogru(place) && es(ob(place, "kind"), "edit")) && !dogru(ob(e, "button")))) {
dragStart(ob(e, "clientX"), ob(e, "clientY"), h)
}
if ((((!dogru(place) && !dogru(ob(e, "button"))) && dogru(h)) && (!es(ob(h, "tile"), Yok)))) {
holdT = sonra(Fn f344@{ a_ -> 
if ((es(ob(ptrs, "size"), 1.0) && !dogru(moved))) {
paint = nes("seen", Kume())
haptic("hold")
act(ob(h, "tile"))
}
Yok }, 260.0)
}
} else {
moved = true
paint = null
if ((dogru(place) && dogru(ob(place, "drag")))) {
dragEnd(true)
}
pinch = cal(two)
}
Yok })
cm(cv, "addEventListener", "pointermove", Fn f345@{ a_ -> 
var e: Any? = a_.al(0)
var p: Any? = cm(ptrs, "get", ob(e, "pointerId"))
if (!dogru(p)) {
if (((dogru(place) && es(ob(e, "pointerType"), "mouse")) && !dogru(ob(place, "fixed")))) {
hoverGhost(ob(e, "clientX"), ob(e, "clientY"))
}
return@f345 Yok
}
var dx: Any? = (say(ob(e, "clientX")) - say(ob(p, "x")))
var dy: Any? = (say(ob(e, "clientY")) - say(ob(p, "y")))
ata(p, "x", ob(e, "clientX"))
ata(p, "y", ob(e, "clientY"))
if (es(ob(ptrs, "size"), 1.0)) {
if (dogru(paint)) {
var h: Any? = pick(ob(p, "x"), ob(p, "y"))
if ((dogru(h) && (!es(ob(h, "tile"), Yok)))) {
act(ob(h, "tile"))
}
return@f345 Yok
}
if ((!dogru(moved) && (kotlin.math.hypot((say(ob(p, "x")) - say(ob(p, "x0"))), (say(ob(p, "y")) - say(ob(p, "y0")))) < 9.0))) {
return@f345 Yok
}
if (!dogru(moved)) {
moved = true
iptal(holdT)
g0 = groundAt(ob(p, "x"), ob(p, "y"))
if (dogru(inTutorial())) {
return@f345 Yok
}
}
if ((dogru(place) && dogru(ob(place, "drag")))) {
return@f345 dragMove(ob(p, "x"), ob(p, "y"))
}
if (dogru(inTutorial())) {
return@f345 Yok
}
if ((es(ob(p, "btn"), 2.0) || es(ob(p, "btn"), 1.0))) {
ata(cam, "tyaw", say(ob(cam, "tyaw")) - ((say(dx) * 0.006)))
return@f345 Yok
}
var old: Any? = groundAt((say(ob(p, "x")) - say(dx)), (say(ob(p, "y")) - say(dy)))
var nw: Any? = groundAt(ob(p, "x"), ob(p, "y"))
if ((dogru(old) && dogru(nw))) {
var mx: Any? = (say(ob(old, "x")) - say(ob(nw, "x")))
var mz: Any? = (say(ob(old, "z")) - say(ob(nw, "z")))
var l: Any? = kotlin.math.hypot(say(mx), say(mz))
var m: Any? = (say(ob(cam, "dist")) * 0.2)
if (kiyas(">", l, m)) {
mx = say(mx) * ((say(m) / say(l)))
mz = say(mz) * ((say(m) / say(l)))
}
ata(cam, "tx", art(ob(cam, "tx"), mx))
ata(cam, "tz", art(ob(cam, "tz"), mz))
ata(cam, "x", art(ob(cam, "x"), (say(mx) * 0.75)))
ata(cam, "z", art(ob(cam, "z"), (say(mz) * 0.75)))
var t: Any? = cm(G_performance, "now")
var q: Any? = enb(8.0, (say(t) - say(ob(p, "t"))))
ata(p, "t", t)
ata(cam, "vx", lerp(ob(cam, "vx"), ((say(mx) / say(q)) * 1000.0), 0.4))
ata(cam, "vz", lerp(ob(cam, "vz"), ((say(mz) / say(q)) * 1000.0), 0.4))
}
} else {
if ((es(ob(ptrs, "size"), 2.0) && dogru(pinch))) {
if (dogru(inTutorial())) {
return@f345 Yok
}
var n: Any? = cal(two)
ata(cam, "tdist", clamp(((say(ob(cam, "tdist")) * say(ob(pinch, "d"))) / enb(20.0, say(ob(n, "d")))), DMIN, DMAX))
var da: Any? = (say(ob(n, "a")) - say(ob(pinch, "a")))
if ((say(da) > Math.PI)) {
da = say(da) - (6.283)
}
if ((say(da) < (-Math.PI))) {
da = art(da, 6.283)
}
ata(cam, "tyaw", art(ob(cam, "tyaw"), da))
var s: Any? = (say(ob(cam, "dist")) * 0.0011)
var cx: Any? = kotlin.math.cos(say(ob(cam, "yaw")))
var sx: Any? = kotlin.math.sin(say(ob(cam, "yaw")))
var mx: Any? = (say(ob(pinch, "x")) - say(ob(n, "x")))
var my: Any? = (say(ob(pinch, "y")) - say(ob(n, "y")))
ata(cam, "tx", art(ob(cam, "tx"), (((say(mx) * say(cx)) + (say(my) * say(sx))) * say(s))))
ata(cam, "tz", art(ob(cam, "tz"), ((((-say(mx)) * say(sx)) + (say(my) * say(cx))) * say(s))))
pinch = n
}
}
Yok })
var up: Any? = Yok
up = Fn f346@{ a_ -> 
var e: Any? = a_.al(0)
var p: Any? = cm(ptrs, "get", ob(e, "pointerId"))
if (!dogru(p)) {
return@f346 Yok
}
cm(ptrs, "delete", ob(e, "pointerId"))
iptal(holdT)
if (es(ob(ptrs, "size"), 1.0)) {
pinch = null
var q: Any? = ob(diz(Yay(cm(ptrs, "values"))), 0.0)
ata(q, "x0", ob(q, "x"))
ata(q, "y0", ob(q, "y"))
}
if (((dogru(place) && dogru(ob(place, "drag"))) && !dogru(ob(ptrs, "size")))) {
var cancel: Any? = es(ob(e, "type"), "pointercancel")
if ((dogru(moved) || dogru(cancel))) {
return@f346 dragEnd(cancel)
}
ata(place, "drag", null)
}
if (es(ob(e, "type"), "pointercancel")) {
paint = null
return@f346 Yok
}
if (((say(cm(G_performance, "now")) - say(ob(p, "t"))) > 90.0)) {
ata(cam, "vx", ata(cam, "vz", 0.0))
}
if (dogru(paint)) {
paint = null
return@f346 Yok
}
if (((!dogru(moved) && !dogru(ob(ptrs, "size"))) && es(ob(p, "btn"), 0.0))) {
tap(ob(p, "x"), ob(p, "y"))
}
Yok }
cm(cv, "addEventListener", "pointerup", up)
cm(cv, "addEventListener", "pointercancel", up)
cm(cv, "addEventListener", "contextmenu", Fn f347@{ a_ -> 
var e: Any? = a_.al(0)
return@f347 cm(e, "preventDefault")
Yok })
cm(cv, "addEventListener", "wheel", Fn f348@{ a_ -> 
var e: Any? = a_.al(0)
cm(e, "preventDefault")
if (dogru(inTutorial())) {
return@f348 Yok
}
if (dogru(ob(e, "shiftKey"))) {
ata(cam, "tyaw", art(ob(cam, "tyaw"), (say(veya(ob(e, "deltaY")) { ob(e, "deltaX") }) * 0.0015)))
} else {
ata(cam, "tdist", clamp((say(ob(cam, "tdist")) * kotlin.math.exp((say(ob(e, "deltaY")) * 0.0011))), DMIN, DMAX))
}
Yok }, nes("passive", false))
var keys: Any? = nes("ArrowLeft", diz((-1.0), 0.0), "a", diz((-1.0), 0.0), "ArrowRight", diz(1.0, 0.0), "d", diz(1.0, 0.0), "ArrowUp", diz(0.0, (-1.0)), "w", diz(0.0, (-1.0)), "ArrowDown", diz(0.0, 1.0), "s", diz(0.0, 1.0))
cm(G_window, "addEventListener", "keydown", Fn f349@{ a_ -> 
var e: Any? = a_.al(0)
if (es(ob(e, "key"), "Escape")) {
if (dogru(place)) {
cancelPlace()
} else {
closeOb()
closeSheet()
}
return@f349 Yok
}
if ((es(ob(ob(e, "target"), "tagName"), "INPUT") || dogru(inTutorial()))) {
return@f349 Yok
}
if (es(ob(e, "key"), "q")) {
ata(cam, "tyaw", art(ob(cam, "tyaw"), 0.15))
}
if (es(ob(e, "key"), "e")) {
ata(cam, "tyaw", say(ob(cam, "tyaw")) - (0.15))
}
var k: Any? = ob(keys, ob(e, "key"))
if (dogru(k)) {
var s: Any? = (say(ob(cam, "dist")) * 0.07)
var c: Any? = kotlin.math.cos(say(ob(cam, "yaw")))
var n: Any? = kotlin.math.sin(say(ob(cam, "yaw")))
ata(cam, "tx", art(ob(cam, "tx"), (((say(ob(k, 0.0)) * say(c)) + (say(ob(k, 1.0)) * say(n))) * say(s))))
ata(cam, "tz", art(ob(cam, "tz"), ((((-say(ob(k, 0.0))) * say(n)) + (say(ob(k, 1.0)) * say(c))) * say(s))))
}
if (es(ob(e, "key"), "r")) {
rotatePlace()
}
Yok })
return Yok
}
val bindInput_f = Fn { a_ -> bindInput(a_.al(0)) }

fun tap(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
if ((dogru(fin) || dogru(dlgOpen()))) {
return Yok
}
if ((!dogru(place) && !dogru(inTutorial()))) {
setRay(x, y)
d350@ for (e350 in yinele(crowsA)) {
var c: Any? = e350
if ((!es(ob(c, "st"), "out"))) {
var b: Any? = cm(_v, "set", ob(c, "x"), ob(c, "y"), ob(c, "z"))
if ((say(cm(ob(ray, "ray"), "distanceSqToPoint", b)) < 0.85)) {
shoo(c, "sen")
return haptic("hold")
}
}
}
if (((dogru(vis) && (!es(ob(vis, "st"), "out"))) && (say(cm(ob(ray, "ray"), "distanceSqToPoint", cm(_v, "set", ob(vis, "x"), 0.9, ob(vis, "z")))) < 1.0))) {
return openVisit()
}
run {
var q: Any? = lifeHit()
if (dogru(q)) {
closeOb()
return lifeTap(q)
}
}
if (((dogru(me) && !dogru(farmerOnTile())) && (say(cm(ob(ray, "ray"), "distanceSqToPoint", cm(_v, "set", ob(me, "x"), 0.95, ob(me, "z")))) < 0.42))) {
closeOb()
return openWear()
}
d351@ for (e351 in yinele(actors)) {
var a: Any? = e351
if ((es(cm(ob(a, "t"), "slice", 0.0, 3.0), "cat") && (say(cm(ob(ray, "ray"), "distanceSqToPoint", cm(_v, "set", ob(a, "x"), 0.4, ob(a, "z")))) < 0.22))) {
closeOb()
return openCat(ob(ob(a, "it"), "id"))
}
}
run {
var bt: Any? = ""
var bd: Any? = 0.5
d352@ for (e352 in anahtarlar(crew)) {
var t: Any? = e352
if (dogru(ob(ob(ob(crew, t), "g"), "visible"))) {
var c: Any? = ob(crew, t)
var d: Any? = enk(say(cm(ob(ray, "ray"), "distanceSqToPoint", cm(_v, "set", ob(c, "x"), 0.6, ob(c, "z")))), say(cm(ob(ray, "ray"), "distanceSqToPoint", cm(_v, "set", ob(c, "x"), 1.3, ob(c, "z")))))
if (kiyas("<", d, bd)) {
bd = d
bt = t
}
}
}
if (dogru(bt)) {
closeOb()
var c: Any? = ob(crew, bt)
flyTo(ob(c, "x"), ob(c, "z"), clamp(ob(cam, "tdist"), 16.0, 26.0))
return openWorker(bt)
}
}
d353@ for (e353 in anahtarlar(staffG)) {
var n: Any? = e353
if ((dogru(ob(ob(ob(staffG, n), "g"), "visible")) && (say(cm(ob(ray, "ray"), "distanceSqToPoint", cm(_v, "set", ob(ob(staffG, n), "x"), 0.95, ob(ob(staffG, n), "z")))) < 0.34))) {
closeOb()
return openWorker(((yaz(cm(n, "slice", 0.0, (-1.0))) + "_") + yaz(cm(n, "slice", (-1.0)))))
}
}
}
var h: Any? = pick(x, y)
if (dogru(place)) {
return tapPlace(x, y, h)
}
if (dogru(cm(G_document, "querySelector", ".header-dropdown.visible"))) {
return Yok
}
var was: Any? = obSel
closeOb()
run {
var c: Any? = Yok
c = ve(ve(h) { !es(ob(h, "tile"), Yok) }) { cm(crowsA, "find", Fn f354@{ a_ -> 
var c: Any? = a_.al(0)
return@f354 (es(ob(c, "tile"), ob(h, "tile")) && es(ob(c, "st"), "eat"))
Yok }) }
if (dogru(c)) {
return shoo(c, "sen")
}
}
if ((dogru(h) && (!es(ob(h, "tile"), Yok)))) {
closeSheet()
return handleCellClick(ob(h, "tile"), cell(ob(h, "tile")))
}
if (dogru(inTutorial())) {
return Yok
}
if ((dogru(h) && dogru(ob(h, "ob")))) {
return digAt(ob(h, "ob"))
}
if (dogru(h)) {
return openObj(ob(h, "obj"))
}
var so: Any? = cm(ob(S_("sheet"), "classList"), "contains", "open")
closeSheet()
if ((!dogru(so) && !dogru(was))) {
var g: Any? = groundAt(x, y)
if ((dogru(g) && dogru(inArea_f.cagir(Yay(cellOf(ob(g, "x"), ob(g, "z"))))))) {
dig = null
farmerTo(ob(g, "x"), ob(g, "z"))
burst(ob(g, "x"), ob(g, "z"), diz(16774084.0, 16777215.0), 5.0, 0.1)
}
}
return Yok
}
val tap_f = Fn { a_ -> tap(a_.al(0), a_.al(1)) }

fun openObj(a0_: Any? = Yok): Any? {
var id: Any? = a0_
closeOb()
if (dogru(isItem(id))) {
closeSheet()
var o: Any? = ob(objs, id)
return tapItem(itemFind(id), nes("getBoundingClientRect", Fn f355@{ a_ -> 
var a: Any? = project(ob(o, "x"), 1.4, ob(o, "z"))
return@f355 nes("left", (say(ob(a, "x")) - 30.0), "top", ob(a, "y"))
Yok }))
}
var o: Any? = (if (es(id, "truck")) nes("x", TRX, "z", roadZ(TRX)) else (if (es(id, "merchant")) nes("x", art(STOP, 1.0), "z", (say(roadZ(STOP)) - 1.0)) else ob(objs, id)))
focus = (if (dogru(ob(VIEW, id))) null else id)
flyTo(ob(o, "x"), ob(o, "z"), (if (kiyas("<", W, H)) clamp(ob(cam, "tdist"), 34.0, 42.0) else clamp(ob(cam, "tdist"), 22.0, 32.0)))
switchView(veya(ob(VIEW, id)) { "production" })
return Yok
}
val openObj_f = Fn { a_ -> openObj(a_.al(0)) }

fun closeSheet(): Any? {
if (dogru(cm(ob(S_("sheet"), "classList"), "contains", "open"))) {
switchView("farm")
}
return Yok
}
val closeSheet_f = Fn { a_ -> closeSheet() }

fun makeGhost(): Any? {
var pts: Any? = diz()
run {
var i: Any? = 0.0
d356@ while (kiyas("<=", i, N)) {
var a: Any? = ((say(i) * say(CELL)) - say(HALF))
cm(pts, "push", a, 0.0, (-say(HALF)), a, 0.0, HALF, (-say(HALF)), 0.0, a, HALF, 0.0, a)
i = say(i) + 1.0
}
}
var g: Any? = yeni("BufferGeometry")
cm(g, "setAttribute", "position", yeni("Float32BufferAttribute", pts, 3.0))
grid = yeni("LineSegments", g, yeni("LineBasicMaterial", nes("color", 16777215.0, "transparent", true, "opacity", 0.38, "depthWrite", false)))
ata(ob(grid, "position"), "y", 0.06)
ata(grid, "visible", false)
cm(scene, "add", grid)
pad = yeni("Mesh", cm(yeni("PlaneGeometry", 1.0, 1.0), "rotateX", ((-Math.PI) / 2.0)), yeni("MeshBasicMaterial", nes("color", 6741333.0, "transparent", true, "opacity", 0.55, "depthWrite", false)))
ata(pad, "renderOrder", 3.0)
ata(ob(pad, "position"), "y", 0.1)
ata(pad, "visible", false)
cm(scene, "add", pad)
pads = yeni("InstancedMesh", ob(pad, "geometry"), cm(ob(pad, "material"), "clone"), MAX_TILES)
ata(pads, "renderOrder", 3.0)
ata(ob(pads, "material"), "depthTest", false)
ata(pads, "frustumCulled", false)
ata(pads, "visible", false)
cm(scene, "add", pads)
rangePad = yeni("Mesh", ob(pad, "geometry"), yeni("MeshBasicMaterial", nes("color", 16769154.0, "transparent", true, "opacity", 0.3, "depthWrite", false, "depthTest", false)))
ata(rangePad, "renderOrder", 2.0)
ata(rangePad, "visible", false)
cm(scene, "add", rangePad)
ghostTile = yeni("Mesh", ob(ob(F, "bed"), "geometry"), ob(M, "soil"))
ata(ghostTile, "visible", false)
cm(scene, "add", ghostTile)
return Yok
}
val makeGhost_f = Fn { a_ -> makeGhost() }

fun setPlace(a0_: Any? = Yok): Any? {
var p: Any? = a0_
closeSheet()
closeOb()
place = p
ata(grid, "visible", true)
cm(ob(ob(G_document, "body"), "classList"), "add", "placing")
ata(cam, "tdist", enb(say(ob(cam, "tdist")), (if (kiyas("<", W, H)) 36.0 else 28.0)))
if (es(ob(p, "kind"), "build")) {
val p357: Any? = rot(ob(p, "id"), ob(p, "r"))
var w: Any? = sira(p357, 0)
var d: Any? = sira(p357, 1)
val p358: Any? = cellOf(ob(cam, "tx"), ob(cam, "tz"))
var cx: Any? = sira(p358, 0)
var cz: Any? = sira(p358, 1)
var f: Any? = nearestFree(clamp((say(cx) - bit(">>", say(w), 1.0)), 0.0, N), clamp((say(cz) - bit(">>", say(d), 1.0)), 0.0, N), w, d)
if (!dogru(f)) {
endPlace()
playSystemBeep("error")
showModal("Yer Yok", "<p>Bu tesis için boş yer kalmadı. Bir engeli kaldır, düzeni değiştir veya seviye atlayıp araziyi genişlet.</p>")
return Yok
}
ata(p, "cx", ob(f, 0.0))
ata(p, "cz", ob(f, 1.0))
val p359: Any? = center(ob(p, "cx"), ob(p, "cz"), w, d)
var x: Any? = sira(p359, 0)
var z: Any? = sira(p359, 1)
flyTo(x, z)
ata(p, "model", makeModel(ob(p, "id")))
cm(scene, "add", ob(ob(p, "model"), "g"))
}
syncGhost()
placeUI()
return Yok
}
val setPlace_f = Fn { a_ -> setPlace(a_.al(0)) }

fun ghostSize(): Any? {
return (if (es(ob(place, "kind"), "land")) diz(1.0, 1.0) else rot(ob(place, "id"), veya(ob(place, "r")) { 0.0 }))
}
val ghostSize_f = Fn { a_ -> ghostSize() }

fun syncGhost(): Any? {
var p: Any? = place
if (((!dogru(p) || es(ob(p, "kind"), "edit")) || es(ob(p, "cx"), Yok))) {
ata(pad, "visible", ata(ghostTile, "visible", false))
return Yok
}
val p360: Any? = ghostSize()
var w: Any? = sira(p360, 0)
var d: Any? = sira(p360, 1)
val p361: Any? = center(ob(p, "cx"), ob(p, "cz"), w, d)
var x: Any? = sira(p361, 0)
var z: Any? = sira(p361, 1)
ata(p, "ok", isFree(ob(p, "cx"), ob(p, "cz"), w, d))
ata(pad, "visible", true)
cm(ob(pad, "position"), "set", x, 0.3, z)
cm(ob(pad, "scale"), "set", ((say(w) * say(CELL)) + 0.1), 1.0, ((say(d) * say(CELL)) + 0.1))
cm(ob(ob(pad, "material"), "color"), "set", (if (dogru(ob(p, "ok"))) 6741333.0 else 15026237.0))
ata(ghostTile, "visible", es(ob(p, "kind"), "land"))
cm(ob(ghostTile, "position"), "set", x, 0.08, z)
if (dogru(ob(p, "model"))) {
cm(ob(ob(ob(p, "model"), "g"), "position"), "set", x, 0.25, z)
ata(ob(ob(ob(p, "model"), "g"), "rotation"), "y", ((say(veya(ob(p, "r")) { 0.0 }) * Math.PI) / 2.0))
}
var b: Any? = S_("place-ok")
if (dogru(b)) {
ata(b, "disabled", !dogru(ob(p, "ok")))
}
return Yok
}
val syncGhost_f = Fn { a_ -> syncGhost() }

fun moveGhost(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var g: Any? = groundAt(x, y)
if (!dogru(g)) {
return Yok
}
val p362: Any? = ghostSize()
var w: Any? = sira(p362, 0)
var d: Any? = sira(p362, 1)
ata(place, "cx", clamp(yuvarla(((say(art(ob(g, "x"), HALF)) / say(CELL)) - (say(w) / 2.0))), 0.0, (say(N) - say(w))))
ata(place, "cz", clamp(yuvarla(((say(art(ob(g, "z"), HALF)) / say(CELL)) - (say(d) / 2.0))), 0.0, (say(N) - say(d))))
syncGhost()
return Yok
}
val moveGhost_f = Fn { a_ -> moveGhost(a_.al(0), a_.al(1)) }

fun hoverGhost(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
if (es(ob(place, "kind"), "land")) {
moveGhost(x, y)
}
return Yok
}
val hoverGhost_f = Fn { a_ -> hoverGhost(a_.al(0), a_.al(1)) }

fun itemPos(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if ((!es(ob(it, "tile"), Yok))) nes("cx", ob(ob(ob(GAME, "farm"), ob(it, "tile")), "cx"), "cz", ob(ob(ob(GAME, "farm"), ob(it, "tile")), "cz"), "r", 0.0) else posOf(ob(it, "id")))
}
val itemPos_f = Fn { a_ -> itemPos(a_.al(0)) }

fun itemKey(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if ((!es(ob(it, "tile"), Yok))) ob(it, "tile") else ob(it, "id"))
}
val itemKey_f = Fn { a_ -> itemKey(a_.al(0)) }

fun itemSize(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var r: Any? = a1_
return (if ((!es(ob(it, "tile"), Yok))) diz(1.0, 1.0) else rot(ob(it, "id"), (if (es(r, Yok)) ob(itemPos(it), "r") else r)))
}
val itemSize_f = Fn { a_ -> itemSize(a_.al(0), a_.al(1)) }

fun selectAt(a0_: Any? = Yok): Any? {
var h: Any? = a0_
if ((((!dogru(h) || dogru(ob(h, "ob"))) || es(ob(h, "obj"), "merchant")) || es(ob(h, "obj"), "truck"))) {
return null
}
if (dogru(ob(h, "obj"))) {
return diz(nes("id", ob(h, "obj")))
}
if (!dogru(ob(place, "group"))) {
return diz(nes("tile", ob(h, "tile")))
}
var seen: Any? = Kume(diz(ob(h, "tile")))
var q: Any? = diz(ob(h, "tile"))
d363@ while (dogru(say(ob(q, "length")))) {
var t: Any? = ob(ob(GAME, "farm"), cm(q, "pop"))
d364@ for (e364 in yinele(diz(diz(1.0, 0.0), diz((-1.0), 0.0), diz(0.0, 1.0), diz(0.0, (-1.0))))) {
val p365: Any? = e364
var a: Any? = sira(p365, 0)
var b: Any? = sira(p365, 1)
var o: Any? = cm(occ, "get", key(art(ob(t, "cx"), a), art(ob(t, "cz"), b)))
if ((es(turu(o), "number") && !dogru(cm(seen, "has", o)))) {
cm(seen, "add", o)
cm(q, "push", o)
}
}
}
return cm(diz(Yay(seen)), "map", Fn f366@{ a_ -> 
var tile: Any? = a_.al(0)
return@f366 nes("tile", tile)
Yok })
}
val selectAt_f = Fn { a_ -> selectAt(a_.al(0)) }

fun fits(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var sel: Any? = a0_
var dx: Any? = a1_
var dz: Any? = a2_
var r: Any? = a3_
var own: Any? = Kume(cm(sel, "map", itemKey_f))
return cm(sel, "every", Fn f367@{ a_ -> 
var it: Any? = a_.al(0)
var p: Any? = itemPos(it)
val p368: Any? = itemSize(it, r)
var w: Any? = sira(p368, 0)
var d: Any? = sira(p368, 1)
run {
var x: Any? = art(ob(p, "cx"), dx)
d369@ while (kiyas("<", x, art(art(ob(p, "cx"), dx), w))) {
run {
var z: Any? = art(ob(p, "cz"), dz)
d370@ while (kiyas("<", z, art(art(ob(p, "cz"), dz), d))) {
if ((!dogru(inArea(x, z)) || dogru(cm(blocked, "has", key(x, z))))) {
return@f367 false
}
var o: Any? = cm(occ, "get", key(x, z))
if (((!es(o, Yok)) && !dogru(cm(own, "has", o)))) {
return@f367 false
}
z = say(z) + 1.0
}
}
x = say(x) + 1.0
}
}
return@f367 true
Yok })
}
val fits_f = Fn { a_ -> fits(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun showSel(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var dx: Any? = (if (a0_ === Yok) 0.0 else a0_)
var dz: Any? = (if (a1_ === Yok) 0.0 else a1_)
var sel: Any? = ve(ve(place) { es(ob(place, "kind"), "edit") }) { ob(place, "sel") }
cm(shift, "clear")
if (!dogru(sel)) {
ata(pads, "visible", false)
return Yok
}
var ok: Any? = fits(sel, dx, dz)
var now: Any? = simdi()
var n: Any? = 0.0
d371@ for (e371 in yinele(sel)) {
var it: Any? = e371
var p: Any? = itemPos(it)
val p372: Any? = itemSize(it)
var w: Any? = sira(p372, 0)
var d: Any? = sira(p372, 1)
val p373: Any? = center(art(ob(p, "cx"), dx), art(ob(p, "cz"), dz), w, d)
var x: Any? = sira(p373, 0)
var z: Any? = sira(p373, 1)
cm(_m, "compose", cm(_v, "set", x, (if (dogru(ob(it, "id"))) 0.13 else 0.55), z), cm(_q, "identity"), cm(_s, "set", (say(w) * say(CELL)), 1.0, (say(d) * say(CELL))))
cm(pads, "setMatrixAt", say(n).also { q374 -> n = q374 + 1.0 }, _m)
if (dogru(ob(it, "id"))) {
cm(ob(ob(ob(objs, ob(it, "id")), "g"), "position"), "set", x, (if ((dogru(dx) || dogru(dz))) 0.3 else 0.0), z)
} else {
if ((dogru(dx) || dogru(dz))) {
cm(shift, "set", ob(it, "tile"), diz(dx, dz))
}
}
}
ata(pads, "count", n)
ata(pads, "visible", true)
ata(ob(pads, "instanceMatrix"), "needsUpdate", true)
cm(ob(ob(pads, "material"), "color"), "set", (if (dogru(ok)) 6741333.0 else 15026237.0))
d375@ for (e375 in yinele(sel)) {
var it: Any? = e375
if ((!es(ob(it, "tile"), Yok))) {
writeTile(ob(it, "tile"), now)
}
}
dirtyInst()
return ok
}
val showSel_f = Fn { a_ -> showSel(a_.al(0), a_.al(1)) }

fun applyPos(a0_: Any? = Yok): Any? {
var list: Any? = a0_
d376@ for (e376 in yinele(list)) {
var e: Any? = e376
unmark(itemKey(ob(e, "it")))
}
d377@ for (e377 in yinele(list)) {
var e: Any? = e377
if ((!es(ob(ob(e, "it"), "tile"), Yok))) {
var t: Any? = ob(ob(GAME, "farm"), ob(ob(e, "it"), "tile"))
ata(t, "cx", ob(e, "cx"))
ata(t, "cz", ob(e, "cz"))
mark(ob(ob(e, "it"), "tile"), ob(e, "cx"), ob(e, "cz"), 1.0, 1.0)
} else {
genel("Object.assign", posOf(ob(ob(e, "it"), "id")), nes("cx", ob(e, "cx"), "cz", ob(e, "cz"), "r", ob(e, "r")))
placeObj(ob(ob(e, "it"), "id"))
}
}
cm(shift, "clear")
refreshGrass()
showSel()
var now: Any? = simdi()
d378@ for (e378 in yinele(list)) {
var e: Any? = e378
if ((!es(ob(ob(e, "it"), "tile"), Yok))) {
writeTile(ob(ob(e, "it"), "tile"), now)
}
}
dirtyInst()
saveGame()
placeUI()
return Yok
}
val applyPos_f = Fn { a_ -> applyPos(a_.al(0)) }

fun snap(a0_: Any? = Yok): Any? {
var sel: Any? = a0_
return cm(sel, "map", Fn f379@{ a_ -> 
var it: Any? = a_.al(0)
return@f379 nes("it", it, Yay(itemPos(it)), null)
Yok })
}
val snap_f = Fn { a_ -> snap(a_.al(0)) }

fun moveSel(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var dx: Any? = a0_
var dz: Any? = a1_
var p: Any? = place
if (((!dogru(dx) && !dogru(dz)) || !dogru(fits(ob(p, "sel"), dx, dz)))) {
if ((dogru(dx) || dogru(dz))) {
playSystemBeep("error")
}
showSel()
return Yok
}
var old: Any? = snap(ob(p, "sel"))
cm(undo, "push", old)
applyPos(cm(old, "map", Fn f380@{ a_ -> 
var e: Any? = a_.al(0)
return@f380 nes(Yay(e), null, "cx", art(ob(e, "cx"), dx), "cz", art(ob(e, "cz"), dz))
Yok }))
playSystemBeep("normal")
return Yok
}
val moveSel_f = Fn { a_ -> moveSel(a_.al(0), a_.al(1)) }

fun undoMove(): Any? {
if (!dogru(say(ob(undo, "length")))) {
return playSystemBeep("error")
}
var u: Any? = cm(undo, "pop")
ata(place, "sel", cm(u, "map", Fn f381@{ a_ -> 
var e: Any? = a_.al(0)
return@f381 ob(e, "it")
Yok }))
applyPos(u)
playSystemBeep("click")
return Yok
}
val undoMove_f = Fn { a_ -> undoMove() }

fun toggleGroup(): Any? {
ata(place, "group", !dogru(ob(place, "group")))
ata(place, "sel", null)
showSel()
placeUI()
playSystemBeep("click")
return Yok
}
val toggleGroup_f = Fn { a_ -> toggleGroup() }

fun dragStart(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var h: Any? = a2_
var p: Any? = place
var sel: Any? = Yok
sel = (if (((dogru(ob(p, "sel")) && dogru(h)) && dogru(cm(ob(p, "sel"), "some", Fn f382@{ a_ -> 
var it: Any? = a_.al(0)
return@f382 es(itemKey(it), (if ((!es(ob(h, "tile"), Yok))) ob(h, "tile") else ob(h, "obj")))
Yok })))) ob(p, "sel") else selectAt(h))
if (!dogru(sel)) {
return false
}
ata(p, "sel", sel)
ata(p, "drag", nes("g", groundAt(x, y), "dx", 0.0, "dz", 0.0, "x", x, "y", y))
showSel()
placeUI()
return true
}
val dragStart_f = Fn { a_ -> dragStart(a_.al(0), a_.al(1), a_.al(2)) }

fun dragMove(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var D: Any? = ob(place, "drag")
var g: Any? = groundAt(x, y)
ata(D, "x", x)
ata(D, "y", y)
if ((!dogru(g) || !dogru(ob(D, "g")))) {
return Yok
}
var dx: Any? = yuvarla(((say(ob(g, "x")) - say(ob(ob(D, "g"), "x"))) / say(CELL)))
var dz: Any? = yuvarla(((say(ob(g, "z")) - say(ob(ob(D, "g"), "z"))) / say(CELL)))
if (((!es(dx, ob(D, "dx"))) || (!es(dz, ob(D, "dz"))))) {
ata(D, "dx", dx)
ata(D, "dz", dz)
showSel(dx, dz)
}
return Yok
}
val dragMove_f = Fn { a_ -> dragMove(a_.al(0), a_.al(1)) }

fun dragEnd(a0_: Any? = Yok): Any? {
var cancel: Any? = a0_
var D: Any? = ve(place) { ob(place, "drag") }
if (!dogru(D)) {
return Yok
}
ata(place, "drag", null)
if (dogru(cancel)) {
showSel()
} else {
moveSel(ob(D, "dx"), ob(D, "dz"))
}
placeUI()
return Yok
}
val dragEnd_f = Fn { a_ -> dragEnd(a_.al(0)) }

fun edgePan(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var D: Any? = ve(place) { ob(place, "drag") }
if (!dogru(D)) {
return Yok
}
var m: Any? = 56.0
var ex: Any? = (if (kiyas("<", ob(D, "x"), m)) (-1.0) else (if ((say(ob(D, "x")) > (say(W) - say(m)))) 1.0 else 0.0))
var ey: Any? = (if ((say(ob(D, "y")) < 150.0)) (-1.0) else (if ((say(ob(D, "y")) > (say(H) - 150.0))) 1.0 else 0.0))
if ((!dogru(moved) || (!dogru(ex) && !dogru(ey)))) {
return Yok
}
var s: Any? = ((say(ob(cam, "dist")) * 0.45) * say(dt))
var c: Any? = kotlin.math.cos(say(ob(cam, "yaw")))
var n: Any? = kotlin.math.sin(say(ob(cam, "yaw")))
ata(cam, "tx", art(ob(cam, "tx"), (((say(ex) * say(c)) + (say(ey) * say(n))) * say(s))))
ata(cam, "tz", art(ob(cam, "tz"), ((((-say(ex)) * say(n)) + (say(ey) * say(c))) * say(s))))
dragMove(ob(D, "x"), ob(D, "y"))
return Yok
}
val edgePan_f = Fn { a_ -> edgePan(a_.al(0)) }

fun tapPlace(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var h: Any? = a2_
var p: Any? = place
if (es(ob(p, "kind"), "edit")) {
var sel: Any? = selectAt(h)
if (dogru(sel)) {
ata(p, "sel", sel)
showSel()
playSystemBeep("click")
return placeUI()
}
if ((dogru(ob(p, "sel")) && !dogru(h))) {
var g: Any? = groundAt(x, y)
if (!dogru(g)) {
return Yok
}
val p383: Any? = cellOf(ob(g, "x"), ob(g, "z"))
var cx: Any? = sira(p383, 0)
var cz: Any? = sira(p383, 1)
var a: Any? = (if ((say(ob(ob(p, "sel"), "length")) > 1.0)) itemPos(ob(ob(p, "sel"), bit(">>", say(ob(ob(p, "sel"), "length")), 1.0))) else itemPos(ob(ob(p, "sel"), 0.0)))
val p384: Any? = itemSize(ob(ob(p, "sel"), 0.0))
var w: Any? = sira(p384, 0)
var d: Any? = sira(p384, 1)
moveSel(((say(cx) - say(ob(a, "cx"))) - bit(">>", say(w), 1.0)), ((say(cz) - say(ob(a, "cz"))) - bit(">>", say(d), 1.0)))
}
return Yok
}
moveGhost(x, y)
placeUI()
if ((!dogru(ob(p, "ok")) && !dogru(inArea(ob(p, "cx"), ob(p, "cz"))))) {
ata(S_("place-msg"), "innerHTML", "Burası henüz kapalı. Seviye atladıkça arazin genişler.")
} else {
if (!dogru(ob(p, "ok"))) {
val p385: Any? = ghostSize()
var w: Any? = sira(p385, 0)
var d: Any? = sira(p385, 1)
var b: Any? = null
run {
var i: Any? = 0.0
d386@ while (kiyas("<", i, w)) {
run {
var j: Any? = 0.0
d387@ while (kiyas("<", j, d)) {
var v: Any? = cm(occ, "get", key(art(ob(p, "cx"), i), art(ob(p, "cz"), j)))
if (dogru(isOb(v))) {
b = veya(b) { obFind(v) }
}
j = say(j) + 1.0
}
}
i = say(i) + 1.0
}
}
if (dogru(b)) {
ata(S_("place-msg"), "innerHTML", ("Burada bir engel var: <b>" + yaz(ob(ob(OBSTACLES_DB, ob(b, "t")), "name")) + "</b>. Önce onu kaldır."))
}
}
}
if (es(ob(p, "kind"), "land")) {
if (!dogru(ob(p, "ok"))) {
return playSystemBeep("error")
}
var c0: Any? = ob(GAME, "totalCells")
buyLand(ob(p, "cx"), ob(p, "cz"))
if (kiyas(">", ob(GAME, "totalCells"), c0)) {
ata(p, "n", art(veya(ob(p, "n")) { 0.0 }, 1.0))
}
if (dogru(place)) {
ata(pad, "visible", ata(ghostTile, "visible", false))
if ((kiyas(">=", ob(GAME, "totalCells"), getMaxLand()) || kiyas("<", ob(GAME, "money"), landCost))) {
endPlace()
} else {
placeUI()
}
}
} else {
if ((dogru(ob(p, "chain")) && dogru(ob(p, "ok")))) {
confirmPlace()
} else {
playSystemBeep((if (dogru(ob(p, "ok"))) "click" else "error"))
}
}
return Yok
}
val tapPlace_f = Fn { a_ -> tapPlace(a_.al(0), a_.al(1), a_.al(2)) }

fun confirmPlace(): Any? {
var p: Any? = place
if (((!dogru(p) || (!es(ob(p, "kind"), "build"))) || !dogru(ob(p, "ok")))) {
return playSystemBeep("error")
}
var pos: Any? = nes("cx", ob(p, "cx"), "cz", ob(p, "cz"), "r", veya(ob(p, "r")) { 0.0 })
if (dogru(isItem(ob(p, "id")))) {
var cost: Any? = itemCost(typeOf(ob(p, "id")))
var it: Any? = buyItem(typeOf(ob(p, "id")), pos)
if (!dogru(it)) {
return Yok
}
if (dogru(ob(p, "chain"))) {
cm(ata(p, "done", veya(ob(p, "done")) { diz() }), "push", diz(it, cost))
}
var id: Any? = ("it:" + yaz(ob(it, "id")))
if (!dogru(ob(p, "chain"))) {
cm(scene, "remove", ob(ob(p, "model"), "g"))
ata(p, "model", null)
endPlace()
}
placeObj(id)
refreshGrass()
syncActors()
var o: Any? = ob(objs, id)
burst(ob(o, "x"), ob(o, "z"), diz(14206624.0, 16777215.0, 9159498.0), 10.0)
if (dogru(ob(p, "chain"))) {
syncGhost()
placeUI()
}
return Yok
}
ata(objs, ob(p, "id"), ob(p, "model"))
ata(p, "model", null)
endPlace()
buildBuilding(ob(p, "id"), pos)
if (dogru(ob(ob(GAME, "producers"), ob(p, "id")))) {
placeObj(ob(p, "id"))
refreshGrass()
burst(ob(ob(objs, ob(p, "id")), "x"), art(ob(ob(objs, ob(p, "id")), "z"), 2.5), diz(14206624.0, 16777215.0), 30.0)
} else {
cm(scene, "remove", ob(ob(objs, ob(p, "id")), "g"))
sil(objs, ob(p, "id"))
}
return Yok
}
val confirmPlace_f = Fn { a_ -> confirmPlace() }

fun rotatePlace(): Any? {
var p: Any? = place
if (!dogru(p)) {
return Yok
}
if (es(ob(p, "kind"), "build")) {
val p388: Any? = ghostSize()
var a: Any? = sira(p388, 0)
var b: Any? = sira(p388, 1)
ata(p, "r", (say(art(ob(p, "r"), 1.0)) % 4.0))
val p389: Any? = ghostSize()
var w: Any? = sira(p389, 0)
var d: Any? = sira(p389, 1)
ata(p, "cx", clamp(art(ob(p, "cx"), bit(">>", (say(a) - say(w)), 1.0)), 0.0, (say(N) - say(w))))
ata(p, "cz", clamp(art(ob(p, "cz"), bit(">>", (say(b) - say(d)), 1.0)), 0.0, (say(N) - say(d))))
playSystemBeep("click")
return syncGhost()
}
if ((((!es(ob(p, "kind"), "edit")) || !dogru(ob(p, "sel"))) || !dogru(ob(ob(ob(p, "sel"), 0.0), "id")))) {
return Yok
}
var it: Any? = ob(ob(p, "sel"), 0.0)
var q: Any? = itemPos(it)
var r: Any? = (say(art(ob(q, "r"), 1.0)) % 4.0)
d390@ for (e390 in yinele(diz(diz(0.0, 0.0), diz(1.0, 0.0), diz(0.0, 1.0), diz((-1.0), 0.0), diz(0.0, (-1.0)), diz(1.0, 1.0), diz((-1.0), (-1.0)), diz(1.0, (-1.0)), diz((-1.0), 1.0), diz(2.0, 0.0), diz(0.0, 2.0), diz((-2.0), 0.0), diz(0.0, (-2.0))))) {
val p391: Any? = e390
var dx: Any? = sira(p391, 0)
var dz: Any? = sira(p391, 1)
if (dogru(fits(ob(p, "sel"), dx, dz, r))) {
cm(undo, "push", snap(ob(p, "sel")))
applyPos(diz(nes("it", it, "cx", art(ob(q, "cx"), dx), "cz", art(ob(q, "cz"), dz), "r", r)))
return playSystemBeep("click")
}
}
playSystemBeep("error")
return Yok
}
val rotatePlace_f = Fn { a_ -> rotatePlace() }
