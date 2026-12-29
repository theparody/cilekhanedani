// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

fun undoPlace(): Any? {
var p: Any? = place
var u: Any? = ve(ve(p) { ob(p, "done") }) { cm(ob(p, "done"), "pop") }
if (!dogru(u)) {
return playSystemBeep("error")
}
var k: Any? = cm(ob(GAME, "items"), "indexOf", ob(u, 0.0))
if ((say(k) >= 0.0)) {
cm(ob(GAME, "items"), "splice", k, 1.0)
dropItem(("it:" + yaz(ob(ob(u, 0.0), "id"))))
ata(GAME, "money", art(ob(GAME, "money"), ob(u, 1.0)))
toast(("<b>Geri alındı</b>+" + yaz(fmtN(ob(u, 1.0))) + " altın iade"))
}
playSystemBeep("click")
updateUI()
saveGame()
syncGhost()
placeUI()
return Yok
}
val undoPlace_f = Fn { a_ -> undoPlace() }

fun cancelPlace(): Any? {
if (!dogru(place)) {
return Yok
}
if (dogru(ob(place, "drag"))) {
dragEnd(true)
}
if (dogru(ob(place, "model"))) {
cm(scene, "remove", ob(ob(place, "model"), "g"))
}
endPlace()
return Yok
}
val cancelPlace_f = Fn { a_ -> cancelPlace() }

fun endPlace(): Any? {
place = null
ata(undo, "length", 0.0)
showSel()
ata(grid, "visible", ata(pad, "visible", ata(ghostTile, "visible", false)))
cm(ob(ob(G_document, "body"), "classList"), "remove", "placing")
return Yok
}
val endPlace_f = Fn { a_ -> endPlace() }

fun placeUI(): Any? {
var p: Any? = place
if (!dogru(p)) {
return Yok
}
var nameOf: Any? = Yok
nameOf = Fn f392@{ a_ -> 
var id: Any? = a_.al(0)
return@f392 veya(veya(ob(NAMES, id)) { ve(isItem(id)) { ob(ob(ITEMS_DB, typeOf(id)), "name") } }) { ob(cm(BUILDINGS_DB, "find", Fn f393@{ a_ -> 
var b: Any? = a_.al(0)
return@f393 es(ob(b, "id"), id)
Yok }), "name") }
Yok }
var B: Any? = Yok
B = Fn f394@{ a_ -> 
var t: Any? = a_.al(0)
var f: Any? = a_.al(1)
var c: Any? = (if (a_.al(2) === Yok) "" else a_.al(2))
var x: Any? = (if (a_.al(3) === Yok) "" else a_.al(3))
return@f394 ("<button class=\"pb " + yaz(c) + "\" " + yaz(x) + " onclick=\"World." + yaz(f) + "()\">" + yaz(t) + "</button>")
Yok }
if (es(ob(p, "kind"), "edit")) {
var s: Any? = ob(p, "sel")
ata(S_("place-msg"), "innerHTML", ("<b>Düzenleme modu</b><br>" + (if (!dogru(s)) "Arazi veya yapıyı sürükleyip taşı" else (if (dogru(ob(ob(s, 0.0), "id"))) (yaz(cal(nameOf, ob(ob(s, 0.0), "id"))) + " seçili") else (if ((say(ob(s, "length")) > 1.0)) (yaz(say(ob(s, "length"))) + " arazi seçili") else "Arazi seçili")))))
ata(S_("place-btns"), "innerHTML", art(art(art((if ((dogru(s) && dogru(ob(ob(s, 0.0), "id")))) cal(B, "Çevir", "rotatePlace") else cal(B, (if (dogru(ob(p, "group"))) "Grup taşı" else "Tek tek taşı"), "toggleGroup", (if (dogru(ob(p, "group"))) "on" else ""))), (if (((dogru(s) && dogru(ob(ob(s, 0.0), "id"))) && dogru(isItem(ob(ob(s, 0.0), "id"))))) cal(B, "Kaldır", "removeSel", "no") else "")), cal(B, "Geri al", "undoMove", "", (if (dogru(say(ob(undo, "length")))) "" else "disabled"))), cal(B, "Bitti", "cancelPlace", "ok")))
return Yok
}
ata(S_("place-msg"), "innerHTML", (if (es(ob(p, "kind"), "land")) ("Araziyi kurmak istediğin yere dokun <b>" + yaz(fmtN(landCost)) + yaz(COIN) + "</b>") else (if (dogru(ob(p, "chain"))) ((if ((dogru(itemBlock(typeOf(ob(p, "id")))) || kiyas("<", ob(GAME, "money"), itemCost(typeOf(ob(p, "id")))))) ("<b>" + yaz(cal(nameOf, ob(p, "id"))) + "</b>: " + (if (dogru(itemBlock(typeOf(ob(p, "id"))))) "daha fazla koyamazsın" else "altının yetmiyor")) else ("<b>" + yaz(cal(nameOf, ob(p, "id"))) + "</b>: koymak istediğin yerlere dokun <b>" + yaz(fmtN(itemCost(typeOf(ob(p, "id"))))) + yaz(COIN) + "</b>")) + ("<small class=\"pm\">" + (if ((dogru(ob(p, "done")) && dogru(say(ob(ob(p, "done"), "length"))))) ("" + yaz(say(ob(ob(p, "done"), "length"))) + " tane koydun. Yanlış olduysa geri al, parası döner.") else "Dokunmadan altın harcanmaz") + "</small>")) else ("<b>" + yaz(cal(nameOf, ob(p, "id"))) + "</b>: yerini seç, sonra onayla"))))
ata(S_("place-btns"), "innerHTML", (if (es(ob(p, "kind"), "land")) (if (dogru(ob(p, "n"))) cal(B, "Bitti", "cancelPlace", "ok") else cal(B, "Vazgeç", "cancelPlace", "no")) else (if (dogru(ob(p, "chain"))) art(cal(B, "Çevir", "rotatePlace"), (if ((dogru(ob(p, "done")) && dogru(say(ob(ob(p, "done"), "length"))))) art(cal(B, "Geri al", "undoPlace"), cal(B, "Bitti", "cancelPlace", "ok")) else cal(B, "Vazgeç", "cancelPlace", "no"))) else art(art(cal(B, "Çevir", "rotatePlace"), cal(B, "Buraya Kur", "confirmPlace", "ok", ("id=\"place-ok\"" + (if (dogru(ob(p, "ok"))) "" else " disabled")))), cal(B, "Vazgeç", "cancelPlace", "no")))))
return Yok
}
val placeUI_f = Fn { a_ -> placeUI() }

fun startLand(): Any? {
if (kiyas(">=", ob(GAME, "totalCells"), getMaxLand())) {
playSystemBeep("error")
return showLandLimitInfo()
}
if (kiyas("<", ob(GAME, "money"), landCost)) {
return playSystemBeep("error")
}
playSystemBeep("click")
setPlace(nes("kind", "land"))
return Yok
}
val startLand_f = Fn { a_ -> startLand() }

fun startBuild(a0_: Any? = Yok): Any? {
var id: Any? = a0_
playSystemBeep("click")
setPlace(nes("kind", "build", "id", id, "r", 0.0, "chain", ve(isItem(id)) { !!dogru(ob(ob(ITEMS_DB, typeOf(id)), "chain")) }))
return Yok
}
val startBuild_f = Fn { a_ -> startBuild(a_.al(0)) }

fun startEdit(): Any? {
playSystemBeep("click")
ata(undo, "length", 0.0)
setPlace(nes("kind", "edit", "group", false, "sel", null))
return Yok
}
val startEdit_f = Fn { a_ -> startEdit() }

fun startMove(a0_: Any? = Yok): Any? {
var id: Any? = a0_
startEdit()
ata(place, "sel", diz(nes("id", id)))
showSel()
placeUI()
flyTo(ob(ob(objs, id), "x"), ob(ob(objs, id), "z"))
return Yok
}
val startMove_f = Fn { a_ -> startMove(a_.al(0)) }

fun makeStop(): Any? {
var z: Any? = (say(roadZ(STOP)) - 3.1)
var k: Any? = yeni("Kit")
cm(k, "add", cm(G, "cyl", 0.07, 0.09, 2.5, 14.0), ob(M, "wood"), 9067056.0, 0.0, 1.25, 0.0)
signBoard(k, 0.0, 2.2, 0.06, 1.5, 0.8, 11879215.0)
cm(k, "add", cm(G, "tor", 0.2, 0.045, 24.0), ob(M, "wood"), 9067056.0, 0.28, 2.08, 0.16)
cm(k, "add", yeni("CylinderGeometry", 0.3, 0.3, 0.5, 20.0, 1.0, false, 0.0, Math.PI), ob(M, "cloth"), 14498619.0, 0.28, 2.22, 0.14, 0.0, 0.0, (Math.PI / 2.0), 1.0, 1.0, 0.12)
cm(k, "add", cm(G, "box", 1.5, 0.1, 0.5, 0.03), ob(M, "wood"), 12157000.0, 1.7, 0.5, 0.1)
d395@ for (e395 in yinele(diz(1.1, 2.3))) {
var x: Any? = e395
cm(k, "add", cm(G, "box", 0.1, 0.5, 0.45, 0.02), ob(M, "wood"), 9067056.0, x, 0.25, 0.1)
}
pot(k, (-0.9), 0.1, 0.8, diz(15022416.0, 16777215.0))
lampPost(k, 2.9, 0.0)
var g: Any? = cm(k, "build")
cm(ob(g, "position"), "set", art(STOP, 0.5), 0.0, z)
cm(scene, "add", g)
stopBox = yeni("Box3", yeni("Vector3", (say(STOP) - 0.7), 0.0, (say(z) - 0.6)), yeni("Vector3", art(STOP, 3.6), 2.7, art(z, 0.8)))
return Yok
}
val makeStop_f = Fn { a_ -> makeStop() }

fun merchantOpen(): Any? {
return ((say(ob(GAME, "rank")) >= 1.0) && !!dogru(ob(ob(GAME, "producers"), "milk_factory")))
}
val merchantOpen_f = Fn { a_ -> merchantOpen() }

fun stepCart(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var left: Any? = ((say(nextMerchantTime) - simdi()) / 1000.0)
var here: Any? = ve(merchantOpen()) { es(merchantState, "here") }
var A: Any? = (-78.0)
var Bx: Any? = 84.0
var LEAD: Any? = 13.0
var v: Any? = 0.0
if (es(cartPhase, "gone")) {
if (dogru(here)) {
cartPhase = "in"
cartX = art(A, 40.0)
} else {
if ((dogru(merchantOpen()) && kiyas("<", left, LEAD))) {
cartPhase = "in"
cartX = A
}
}
}
if (es(cartPhase, "in")) {
var d: Any? = (say(STOP) - say(cartX))
var t: Any? = (if (dogru(here)) 2.2 else enb(0.6, say(left)))
v = clamp((say(d) / say(t)), 0.0, 26.0)
v = enk(say(v), ((say(d) * 1.6) + 0.4))
cartX = art(cartX, (say(v) * say(dt)))
if ((say(d) < 0.05)) {
cartPhase = "here"
}
}
if (((es(cartPhase, "here") && !dogru(here)) && !(dogru(merchantOpen()) && kiyas("<", left, LEAD)))) {
cartPhase = "out"
cartV = 0.0
}
if (es(cartPhase, "out")) {
cartV = enk(7.0, say(art(cartV, (say(dt) * 2.5))))
v = cartV
cartX = art(cartX, (say(v) * say(dt)))
if ((kiyas(">", cartX, Bx) || dogru(here))) {
if (dogru(here)) {
cartPhase = "in"
cartX = art(A, 40.0)
} else {
cartPhase = "gone"
}
}
}
ata(cart, "visible", !es(cartPhase, "gone"))
if (!dogru(ob(cart, "visible"))) {
return Yok
}
var x: Any? = cartX
var z: Any? = roadZ(x)
var s: Any? = ((2.6 * 0.055) * kotlin.math.cos(((say(x) * 0.055) + 0.4)))
cm(ob(cart, "position"), "set", x, art(art(hillH(x, z), 0.03), ((kotlin.math.abs(kotlin.math.sin((say(x) * 2.0))) * 0.02) * enk(1.0, say(v)))), (say(z) - 0.7))
ata(ob(cart, "rotation"), "y", (-kotlin.math.atan(say(s))))
cm(wheels, "forEach", Fn f396@{ a_ -> 
var w: Any? = a_.al(0)
ata(ob(w, "rotation"), "z", say(ob(ob(w, "rotation"), "z")) - (((say(v) * say(dt)) / 0.57)))
Yok })
var g: Any? = (enk(1.0, (say(v) / 2.0)) * 0.55)
var ph: Any? = (say(x) * 2.1)
cm(legs, "forEach", Fn f397@{ a_ -> 
var l: Any? = a_.al(0)
var i: Any? = a_.al(1)
ata(ob(l, "rotation"), "z", (kotlin.math.sin(say(art(ph, (if ((es(i, 0.0) || es(i, 3.0))) 0.0 else Math.PI)))) * say(g)))
Yok })
cm(ob(cartBox, "min"), "set", (say(x) - 1.8), 0.0, (say(z) - 1.0))
cm(ob(cartBox, "max"), "set", art(x, 4.0), 2.7, art(z, 1.0))
return Yok
}
val stepCart_f = Fn { a_ -> stepCart(a_.al(0)) }

fun label(a0_: Any? = Yok): Any? {
var id: Any? = a0_
if (dogru(ob(labels, id))) {
return ob(labels, id)
}
var e: Any? = cm(G_document, "createElement", "div")
ata(e, "className", "w-label")
ata(e, "innerHTML", "<b></b><small></small><i><s></s></i>")
cm(S_("labels"), "appendChild", e)
return ata(labels, id, nes("e", e, "b", ob(ob(e, "children"), 0.0), "s", ob(ob(e, "children"), 1.0), "bar", ob(ob(e, "children"), 2.0), "fill", ob(ob(ob(e, "children"), 2.0), "firstChild"), "bub", diz()))
}
val label_f = Fn { a_ -> label(a_.al(0)) }

fun put(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var e: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var z: Any? = a3_
var s: Any? = (if (a4_ === Yok) 1.0 else a4_)
var p: Any? = project(x, y, z)
if (((((dogru(ob(p, "behind")) || (say(ob(p, "x")) < (-90.0))) || kiyas(">", ob(p, "x"), art(W, 90.0))) || kiyas("<", ob(p, "y"), hdrH)) || kiyas(">", ob(p, "y"), art(H, 40.0)))) {
ata(ob(e, "style"), "display", "none")
return Yok
}
ata(ob(e, "style"), "display", "")
ata(ob(e, "style"), "transform", ("translate(" + yaz(cm(ob(p, "x"), "toFixed", 1.0)) + "px," + yaz(cm(ob(p, "y"), "toFixed", 1.0)) + "px) translate(-50%,-100%) scale(" + yaz(cm(s, "toFixed", 2.0)) + ")"))
return Yok
}
val put_f = Fn { a_ -> put(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun setTxt(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var n: Any? = a0_
var v: Any? = a1_
if ((!es(ob(n, "textContent"), v))) {
ata(n, "textContent", v)
}
return Yok
}
val setTxt_f = Fn { a_ -> setTxt(a_.al(0), a_.al(1)) }

fun mmss(a0_: Any? = Yok): Any? {
var s: Any? = a0_
s = enb(0.0, kotlin.math.ceil(say(s)))
return ((yaz(kotlin.math.floor((say(s) / 60.0))) + ":") + yaz(cm(("0" + yaz((say(s) % 60.0))), "slice", (-2.0))))
}
val mmss_f = Fn { a_ -> mmss(a_.al(0)) }

fun stepLabels(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var s: Any? = clamp((40.0 / say(ob(cam, "dist"))), 0.84, 1.0)
var now: Any? = simdi()
labT = say(labT) - (say(dt))
cm(ob(S_("labels"), "classList"), "toggle", "far", (say(ob(cam, "dist")) > 60.0))
var slow: Any? = (say(labT) <= 0.0)
if (dogru(slow)) {
labT = 0.2
hdrH = (if (dogru(fin)) 20.0 else art(ob(S_("game-header"), "offsetHeight"), 14.0))
}
d398@ for (e398 in anahtarlar(objs)) {
var id: Any? = e398
var o: Any? = ob(objs, id)
if (dogru(isItem(id))) {
itemLabel(id, o, s, slow)
continue@d398
}
var L: Any? = label(id)
var t: Any? = ob(SIZE, id)
if (!dogru(ob(ob(o, "g"), "parent"))) {
ata(ob(ob(L, "e"), "style"), "display", "none")
continue@d398
}
put(ob(L, "e"), ob(ob(ob(o, "g"), "position"), "x"), (enk(say(ob(o, "h")), 5.4) + 0.4), ob(ob(ob(o, "g"), "position"), "z"), s)
if (dogru(slow)) {
var sub: Any? = ""
var pct: Any? = (-1.0)
var note: Any? = !!dogru(ob(notif, ob(NOTE, id)))
var d: Any? = ob(ob(GAME, "producers"), id)
if (es(id, "market")) {
sub = stallSub()
} else {
if (es(id, "tree")) {
sub = "Beceriler"
} else {
if (es(id, "house")) {
sub = "Ayarlar"
} else {
if (dogru(d)) {
note = false
if (dogru(ob(d, "upgrading"))) {
sub = ("Tadilat " + yaz(mmss(((say(ob(d, "upgradeEnd")) - say(now)) / 1000.0))))
pct = (1.0 - ((say(ob(d, "upgradeEnd")) - say(now)) / say(ob(d, "upgradeTotal"))))
} else {
if (kiyas(">", ob(d, "produceEnd"), now)) {
sub = ("Sv." + yaz(ob(d, "level")) + "  Depo " + yaz(ob(d, "storage")) + "/" + yaz(ob(d, "maxStorage")))
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f399@{ a_ -> 
var q: Any? = a_.al(0)
return@f399 es(ob(q, "id"), id)
Yok })
var tm: Any? = veya(ob(d, "produceMs")) { ob(b, "baseTime") }
pct = (1.0 - ((say(ob(d, "produceEnd")) - say(now)) / say(tm)))
} else {
sub = ("Sv." + yaz(ob(d, "level")) + "  Depo " + yaz(ob(d, "storage")) + "/" + yaz(ob(d, "maxStorage")))
}
}
ata(ob(o, "scaf"), "visible", !!dogru(ob(d, "upgrading")))
ata(ob(o, "lv5"), "visible", (say(ob(d, "level")) >= 5.0))
ata(ob(o, "lv10"), "visible", (say(ob(d, "level")) >= 10.0))
cm(ob(o, "fills"), "forEach", Fn f400@{ a_ -> 
var f: Any? = a_.al(0)
var i: Any? = a_.al(1)
ata(f, "visible", (say(ob(d, "storage")) > ((say(i) * say(ob(d, "maxStorage"))) / 4.0)))
Yok })
}
}
}
}
if ((dogru(d) || es(id, "market"))) {
var off: Any? = veya(veya(place) { inTutorial() }) { fin }
if (!dogru(ob(L, "pops"))) {
ata(L, "pops", cm(G_document, "createElement", "div"))
ata(ob(L, "pops"), "className", "w-pops")
cm(ob(L, "e"), "appendChild", ob(L, "pops"))
d401@ for (e401 in yinele(diz("pop", "mk"))) {
var k: Any? = e401
var b: Any? = ata(L, k, cm(G_document, "createElement", "button"))
ata(b, "className", "w-pop")
ata(ob(b, "style"), "display", "none")
cm(ob(L, "pops"), "appendChild", b)
}
ata(ob(L, "pop"), "onclick", Fn f402@{ a_ -> 
var e: Any? = a_.al(0)
cm(e, "stopPropagation")
if (dogru(d)) {
popTap(id, ob(L, "pop"))
} else {
tillTap(ob(L, "pop"))
}
labT = 0.0
Yok })
ata(ob(L, "mk"), "onclick", Fn f403@{ a_ -> 
var e: Any? = a_.al(0)
cm(e, "stopPropagation")
makeTap(id)
labT = 0.0
Yok })
}
var up: Any? = Yok
up = Fn f404@{ a_ -> 
var b: Any? = a_.al(0)
var st: Any? = a_.al(1)
var key: Any? = a_.al(2)
var html: Any? = a_.al(3)
var aria: Any? = a_.al(4)
var pk: Any? = ve(st) { art(st, cal(key)) }
if ((!es(ob(b, "pk"), pk))) {
ata(b, "pk", pk)
ata(ob(b, "style"), "display", (if (dogru(st)) "" else "none"))
var cn: Any? = ("w-pop " + yaz(st))
if ((!es(ob(b, "className"), cn))) {
ata(b, "className", cn)
}
if (dogru(st)) {
ata(b, "innerHTML", cal(html))
cm(b, "setAttribute", "aria-label", cal(aria))
}
}
Yok }
var st: Any? = (if (dogru(off)) "" else (if (dogru(d)) popState(id) else tillState()))
var mk: Any? = (if ((dogru(off) || !dogru(d))) "" else makeState(id))
cal(up, ob(L, "pop"), st, Fn f405@{ a_ -> 
return@f405 popKey(id, st)
Yok }, Fn f406@{ a_ -> 
return@f406 popHTML(id)
Yok }, Fn f407@{ a_ -> 
return@f407 popAria(ob(cm(st, "split", " "), 0.0))
Yok })
cal(up, ob(L, "mk"), mk, Fn f408@{ a_ -> 
return@f408 makeKey(id, mk)
Yok }, Fn f409@{ a_ -> 
return@f409 makeHTML(id, mk)
Yok }, Fn f410@{ a_ -> 
return@f410 makeAria(mk)
Yok })
if (dogru(mk)) {
cm(ob(ob(L, "mk"), "style"), "setProperty", "--p", cm(popRing(id), "toFixed", 3.0))
}
}
setTxt(ob(L, "b"), (if (dogru(t)) ob(NAMES, id) else ob(cm(BUILDINGS_DB, "find", Fn f411@{ a_ -> 
var q: Any? = a_.al(0)
return@f411 es(ob(q, "id"), id)
Yok }), "name")))
setTxt(ob(L, "s"), sub)
cm(ob(ob(L, "e"), "classList"), "toggle", "note", note)
ata(ob(ob(L, "bar"), "style"), "display", (if ((say(pct) >= 0.0)) "" else "none"))
if ((say(pct) >= 0.0)) {
ata(ob(ob(L, "fill"), "style"), "width", (yaz(clamp((say(pct) * 100.0), 0.0, 100.0)) + "%"))
}
}
}
lifeLabels(s)
truckLabel(s, slow)
run {
var L: Any? = label("visit")
if ((((dogru(vis) && (!es(ob(vis, "st"), "out"))) && !dogru(fin)) && !dogru(dlgOpen()))) {
put(ob(L, "e"), ob(vis, "x"), 2.05, ob(vis, "z"), s)
if (dogru(slow)) {
setTxt(ob(L, "b"), ob(ob(FRIENDS_DB, ob(vis, "id")), "name"))
setTxt(ob(L, "s"), (if (es(ob(vis, "st"), "here")) "Seninle konuşmak istiyor" else "Geliyor"))
ata(ob(ob(L, "bar"), "style"), "display", "none")
run {
var v: Any? = ob(GAME, "visit")
cm(ob(ob(L, "e"), "classList"), "toggle", "note", (((es(ob(vis, "st"), "here") && !!dogru(v)) && !!dogru(ob(v, "who"))) && kiyas(">=", ob(ob(GAME, "inventory"), ob(v, "k")), ob(v, "n"))))
}
}
} else {
ata(ob(ob(L, "e"), "style"), "display", "none")
}
}
run {
var L: Any? = label("merchant")
put(ob(L, "e"), art(STOP, 0.5), 3.1, (say(roadZ(STOP)) - 3.1), s)
if (dogru(slow)) {
var op: Any? = merchantOpen()
setTxt(ob(L, "b"), "Tüccar Durağı")
setTxt(ob(L, "s"), (if (!dogru(op)) "Kilitli" else ((if (es(merchantState, "here")) "Tüccar burada " else "Geliyor ") + yaz(mmss(((say(nextMerchantTime) - say(now)) / 1000.0))))))
cm(ob(ob(L, "e"), "classList"), "toggle", "note", ve(es(merchantState, "here")) { cm(veya(ob(GAME, "activeMerchantItems")) { diz() }, "some", Fn f412@{ a_ -> 
var it: Any? = a_.al(0)
return@f412 (kiyas("<", veya(ob(ob(GAME, "inventory"), ob(it, "id"))) { 0.0 }, merchPer(ob(it, "id"))) && kiyas(">=", ob(GAME, "money"), ob(it, "unitPrice")))
Yok }) })
ata(ob(ob(L, "bar"), "style"), "display", "none")
}
}
var mk: Any? = ob(objs, "market")
var L: Any? = label("market")
var O: Any? = stallView()
cm(ob(mk, "people"), "forEach", Fn f413@{ a_ -> 
var p: Any? = a_.al(0)
var i: Any? = a_.al(1)
var o: Any? = ob(O, i)
ata(p, "visible", !!dogru(o))
var b: Any? = ob(ob(L, "bub"), i)
if (!dogru(o)) {
if (dogru(b)) {
ata(ob(b, "style"), "display", "none")
}
return@f413 Yok
}
ata(ob(p, "position"), "y", (0.06 + (kotlin.math.abs(kotlin.math.sin(((say(ob(uT, "value")) * 1.8) + (say(i) * 1.3)))) * 0.03)))
ata(ob(p, "rotation"), "z", (kotlin.math.sin(say(art((say(ob(uT, "value")) * 1.1), i))) * 0.025))
if ((say(ob(cam, "dist")) > 64.0)) {
if (dogru(b)) {
ata(ob(b, "style"), "display", "none")
}
return@f413 Yok
}
if (!dogru(b)) {
b = ata(ob(L, "bub"), i, cm(G_document, "createElement", "div"))
ata(b, "className", "w-bubble")
cm(S_("labels"), "appendChild", b)
}
var ok: Any? = ob(o, "ok")
var k: Any? = art(ob(o, "type"), ok)
if ((!es(ob(ob(b, "dataset"), "k"), k))) {
ata(ob(b, "dataset"), "k", k)
ata(b, "innerHTML", ob(ob(ITEMS_INFO, ob(o, "type")), "icon"))
cm(ob(b, "classList"), "toggle", "ok", ok)
}
cm(cm(_v, "set", 0.0, 1.95, 0.0), "applyMatrix4", ob(p, "matrixWorld"))
put(b, ob(_v, "x"), ob(_v, "y"), ob(_v, "z"), (say(s) * 0.95))
Yok })
d414@ for (e414 in yinele(ob(GAME, "obstacles"))) {
var o: Any? = e414
if ((es(o, dig) || ((!es(ob(o, "hp"), Yok)) && dogru(ob(labels, ("ob" + yaz(ob(o, "id")))))))) {
var L: Any? = label(("ob" + yaz(ob(o, "id"))))
val p415: Any? = obCenter(o)
var x: Any? = sira(p415, 0)
var z: Any? = sira(p415, 1)
ata(ob(ob(L, "e"), "style"), "display", (if (es(o, dig)) "" else "none"))
if ((!es(o, dig))) {
continue@d414
}
put(ob(L, "e"), x, art(ob(ob(OBSTACLES_DB, ob(o, "t")), "h"), 0.5), z, s)
setTxt(ob(L, "b"), ob(ob(OBSTACLES_DB, ob(o, "t")), "name"))
setTxt(ob(L, "s"), "Dokun, hızlan")
ata(ob(ob(L, "fill"), "style"), "width", (yaz(clamp((100.0 - ((say(ob(o, "hp")) / say(obNeed(o))) * 100.0)), 0.0, 100.0)) + "%"))
}
}
if ((dogru(slow) && dogru(obSel))) {
renderObBar(obSel)
}
d416@ for (e416 in anahtarlar(timers)) {
var i: Any? = e416
var t: Any? = ob(ob(GAME, "farm"), i)
val p417: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p417, 0)
var z: Any? = sira(p417, 1)
put(ob(timers, i), x, 2.15, z, s)
}
if ((dogru(inTutorial()) && dogru(tutTile))) {
var r: Any? = cm(cell(0.0), "getBoundingClientRect")
var q: Any? = S_("tutorial-pointer")
if ((!es(ob(ob(q, "style"), "display"), "none"))) {
ata(ob(q, "style"), "left", (yaz(art(ob(r, "left"), (say(ob(r, "width")) / 2.0))) + "px"))
ata(ob(q, "style"), "top", (yaz(((say(ob(r, "top")) - say(ob(q, "offsetHeight"))) - 2.0)) + "px"))
}
}
return Yok
}
val stepLabels_f = Fn { a_ -> stepLabels(a_.al(0)) }

fun canBuildAny(): Any? {
return cm(BUILDINGS_DB, "some", Fn f418@{ a_ -> 
var b: Any? = a_.al(0)
return@f418 ((((!dogru(ob(ob(GAME, "producers"), ob(b, "id"))) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp"))) && (!dogru(ob(b, "buildItem")) || kiyas(">=", veya(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) { 0.0 }, ob(b, "buildAmt"))))
Yok })
}
val canBuildAny_f = Fn { a_ -> canBuildAny() }

fun itemFind(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return cm(ob(GAME, "items"), "find", Fn f419@{ a_ -> 
var q: Any? = a_.al(0)
return@f419 es(("it:" + yaz(ob(q, "id"))), id)
Yok })
}
val itemFind_f = Fn { a_ -> itemFind(a_.al(0)) }

fun typeOf(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return (if (dogru(cm(id, "startsWith", "new:"))) cm(id, "slice", 4.0) else (if (dogru(isItem(id))) ob(veya(itemFind(id)) { nes() }, "t") else id))
}
val typeOf_f = Fn { a_ -> typeOf(a_.al(0)) }

fun railing(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var k: Any? = a0_
var L: Any? = a1_
var y: Any? = (if (a2_ === Yok) 0.0 else a2_)
d420@ for (e420 in yinele(diz(0.32, 0.66))) {
var h: Any? = e420
cm(k, "add", cm(G, "box", L, 0.1, 0.06, 0.02), ob(M, "wood"), 16050904.0, 0.0, art(y, h), 0.0)
}
var n: Any? = yuvarla((say(L) / 0.95))
run {
var i: Any? = 0.0
d421@ while (kiyas("<=", i, n)) {
cm(k, "add", cm(G, "box", 0.11, 0.92, 0.11, 0.03), ob(M, "wood"), 16050904.0, (((say(i) / say(n)) - 0.5) * (say(L) - 0.11)), art(y, 0.44), 0.0)
i = say(i) + 1.0
}
}
return Yok
}
val railing_f = Fn { a_ -> railing(a_.al(0), a_.al(1), a_.al(2)) }

fun itemModel(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var t: Any? = typeOf(id)
if (!dogru(ob(protos, t))) {
var k: Any? = yeni("Kit")
painted((if (es(t, "cit")) "cit" else ""), 0.0, Fn f507@{ a_ -> 
return@f507 cm(ITM, t, k)
Yok })
ata(protos, t, cm(k, "build"))
ata(ob(ob(protos, t), "userData"), "h", ob(ob(cm(yeni("Box3"), "setFromObject", ob(protos, t)), "max"), "y"))
}
var g: Any? = cm(ob(protos, t), "clone")
return nes("id", id, "g", g, "h", ob(ob(ob(protos, t), "userData"), "h"))
}
val itemModel_f = Fn { a_ -> itemModel(a_.al(0)) }

fun loadItems(): Any? {
var L: Any? = veya(ob(GAME, "items")) { diz() }
ata(GAME, "items", diz())
d508@ for (e508 in yinele(L)) {
var it: Any? = e508
var D: Any? = ob(ITEMS_DB, ob(it, "t"))
if (!dogru(D)) {
continue@d508
}
cm(ob(GAME, "items"), "push", it)
val p509: Any? = rot(("it:" + yaz(ob(it, "id"))), bit("|", say(ob(it, "r")), 0.0))
var w: Any? = sira(p509, 0)
var d: Any? = sira(p509, 1)
if ((!dogru(genel("Number.isInteger", ob(it, "cx"))) || !dogru(isFree(ob(it, "cx"), ob(it, "cz"), w, d)))) {
var f: Any? = nearestFree(bit("|", say(ob(it, "cx")), 0.0), bit("|", say(ob(it, "cz")), 0.0), w, d)
if (!dogru(f)) {
cm(ob(GAME, "items"), "pop")
ata(GAME, "money", art(ob(GAME, "money"), ob(D, "cost")))
continue@d508
}
ata(it, "cx", ob(f, 0.0))
ata(it, "cz", ob(f, 1.0))
}
placeObj(("it:" + yaz(ob(it, "id"))))
}
syncActors()
return Yok
}
val loadItems_f = Fn { a_ -> loadItems() }

fun dropItem(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var o: Any? = ob(objs, id)
if (dogru(o)) {
cm(scene, "remove", ob(o, "g"))
sil(objs, id)
}
unmark(id)
if (dogru(ob(labels, id))) {
cm(ob(ob(labels, id), "e"), "remove")
sil(labels, id)
}
syncActors()
refreshGrass()
return Yok
}
val dropItem_f = Fn { a_ -> dropItem(a_.al(0)) }

fun removeSel(): Any? {
var s: Any? = ve(place) { ob(place, "sel") }
if (((!dogru(s) || !dogru(ob(ob(s, 0.0), "id"))) || !dogru(isItem(ob(ob(s, 0.0), "id"))))) {
return Yok
}
ata(place, "sel", null)
showSel()
ata(undo, "length", 0.0)
sellItem(itemFind(ob(ob(s, 0.0), "id")))
placeUI()
return Yok
}
val removeSel_f = Fn { a_ -> removeSel() }

fun nearFields(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var R: Any? = (if (a1_ === Yok) 2.0 else a1_)
var p: Any? = posOf(id)
if (!dogru(p)) {
return 0.0
}
val p510: Any? = rot(id, bit("|", say(ob(p, "r")), 0.0))
var w: Any? = sira(p510, 0)
var d: Any? = sira(p510, 1)
var n: Any? = 0.0
run {
var x: Any? = (say(ob(p, "cx")) - say(R))
d511@ while (kiyas("<", x, art(art(ob(p, "cx"), w), R))) {
run {
var z: Any? = (say(ob(p, "cz")) - say(R))
d512@ while (kiyas("<", z, art(art(ob(p, "cz"), d), R))) {
if (es(turu(cm(occ, "get", key(x, z))), "number")) {
n = say(n) + 1.0
}
z = say(z) + 1.0
}
}
x = say(x) + 1.0
}
}
return n
}
val nearFields_f = Fn { a_ -> nearFields(a_.al(0), a_.al(1)) }

fun inRange(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var q: Any? = a0_
var i: Any? = a1_
var t: Any? = ob(ob(GAME, "farm"), i)
val p513: Any? = rot(("it:" + yaz(ob(q, "id"))), bit("|", say(ob(q, "r")), 0.0))
var w: Any? = sira(p513, 0)
var d: Any? = sira(p513, 1)
var R: Any? = ob(ob(ITEMS_DB, ob(q, "t")), "alan")
return ((((say(ob(t, "cx")) >= (say(ob(q, "cx")) - say(R))) && kiyas("<", ob(t, "cx"), art(art(ob(q, "cx"), w), R))) && (say(ob(t, "cz")) >= (say(ob(q, "cz")) - say(R)))) && kiyas("<", ob(t, "cz"), art(art(ob(q, "cz"), d), R)))
}
val inRange_f = Fn { a_ -> inRange(a_.al(0), a_.al(1)) }

fun henTo(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var i: Any? = a1_
var t: Any? = ob(ob(GAME, "farm"), i)
val p514: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p514, 0)
var z: Any? = sira(p514, 1)
d515@ for (e515 in yinele(actors)) {
var a: Any? = e515
if (es(ob(a, "it"), it)) {
ata(a, "tx", art(x, rr((-0.5), 0.5)))
ata(a, "tz", art(z, rr((-0.5), 0.5)))
ata(a, "wait", 0.0)
ata(a, "run", 1.0)
}
}
return Yok
}
val henTo_f = Fn { a_ -> henTo(a_.al(0), a_.al(1)) }

fun nearItem(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var type: Any? = a0_
var i: Any? = a1_
var t: Any? = ob(ob(GAME, "farm"), i)
var D: Any? = ob(ITEMS_DB, type)
return cm(ob(GAME, "items"), "some", Fn f516@{ a_ -> 
var q: Any? = a_.al(0)
if ((!es(ob(q, "t"), type))) {
return@f516 false
}
val p517: Any? = rot(("it:" + yaz(ob(q, "id"))), bit("|", say(ob(q, "r")), 0.0))
var w: Any? = sira(p517, 0)
var d: Any? = sira(p517, 1)
var R: Any? = ob(D, "alan")
return@f516 ((((say(ob(t, "cx")) >= (say(ob(q, "cx")) - say(R))) && kiyas("<", ob(t, "cx"), art(art(ob(q, "cx"), w), R))) && (say(ob(t, "cz")) >= (say(ob(q, "cz")) - say(R)))) && kiyas("<", ob(t, "cz"), art(art(ob(q, "cz"), d), R)))
Yok })
}
val nearItem_f = Fn { a_ -> nearItem(a_.al(0), a_.al(1)) }

fun showRange(): Any? {
var p: Any? = place
var id: Any? = null
var cx: Any? = Yok
var cz: Any? = Yok
var r: Any? = 0.0
if (((dogru(p) && es(ob(p, "kind"), "build")) && dogru(isItem(ob(p, "id"))))) {
id = ob(p, "id")
cx = ob(p, "cx")
cz = ob(p, "cz")
r = ob(p, "r")
} else {
if (((((dogru(p) && es(ob(p, "kind"), "edit")) && dogru(ob(p, "sel"))) && dogru(ob(ob(ob(p, "sel"), 0.0), "id"))) && dogru(isItem(ob(ob(ob(p, "sel"), 0.0), "id"))))) {
id = ob(ob(ob(p, "sel"), 0.0), "id")
var q: Any? = itemPos(ob(ob(p, "sel"), 0.0))
var D: Any? = ob(p, "drag")
cx = art(ob(q, "cx"), (if (dogru(D)) ob(D, "dx") else 0.0))
cz = art(ob(q, "cz"), (if (dogru(D)) ob(D, "dz") else 0.0))
r = ob(q, "r")
}
}
var R: Any? = ve(id) { ob(ob(ITEMS_DB, typeOf(id)), "alan") }
ata(rangePad, "visible", !!dogru(R))
if (!dogru(R)) {
return Yok
}
val p518: Any? = rot(id, bit("|", say(r), 0.0))
var w: Any? = sira(p518, 0)
var d: Any? = sira(p518, 1)
val p519: Any? = center(cx, cz, w, d)
var x: Any? = sira(p519, 0)
var z: Any? = sira(p519, 1)
cm(ob(rangePad, "position"), "set", x, 0.32, z)
cm(ob(rangePad, "scale"), "set", (say(art(w, (2.0 * say(R)))) * say(CELL)), 1.0, (say(art(d, (2.0 * say(R)))) * say(CELL)))
return Yok
}
val showRange_f = Fn { a_ -> showRange() }

fun actorModel(a0_: Any? = Yok): Any? {
var t: Any? = a0_
if (!dogru(ob(actProto, t))) {
var k: Any? = yeni("Kit")
if (es(cm(t, "slice", 0.0, 3.0), "cat")) {
val p520: Any? = ob(diz(diz(15242559.0, 12083740.0, 16773596.0), diz(9409948.0, 6054763.0, 15921904.0), diz(3025968.0, 1841950.0, 16777215.0), diz(16184042.0, 15129803.0, 16777215.0), diz(15257766.0, 13215860.0, 16775402.0), diz(16052198.0, 14254650.0, 16777215.0)), veya(say(ob(t, 3.0))) { 0.0 })
var c: Any? = sira(p520, 0)
var D: Any? = sira(p520, 1)
var L: Any? = sira(p520, 2)
cm(k, "add", cm(G, "cap", 0.125, 0.36, 18.0), ob(M, "matte"), c, 0.0, 0.32, 0.0, (Math.PI / 2.0))
cm(k, "add", cm(G, "sph", 0.115, 14.0), ob(M, "matte"), L, 0.0, 0.28, 0.14, 0.0, 0.0, 0.0, 0.9, 0.9, 1.3)
run {
var i: Any? = 0.0
d521@ while ((say(i) < 4.0)) {
cm(k, "add", cm(G, "tor", 0.122, 0.017, 18.0, 2.4), ob(M, "matte"), D, 0.0, 0.325, ((-0.2) + (say(i) * 0.11)), 0.0, 0.0, 0.37)
i = say(i) + 1.0
}
}
if (es(ob(t, 3.0), "5")) {
cm(k, "add", cm(G, "sph", 0.1, 16.0), ob(M, "matte"), 14254650.0, 0.06, 0.37, (-0.1), 0.0, 0.0, 0.0, 0.9, 0.7, 1.1)
cm(k, "add", cm(G, "sph", 0.09, 16.0), ob(M, "matte"), 3813936.0, (-0.06), 0.38, 0.08, 0.0, 0.0, 0.0, 0.8, 0.7, 1.0)
cm(k, "add", cm(G, "sph", 0.1, 16.0), ob(M, "matte"), 3813936.0, 0.075, 0.6, 0.3, 0.0, 0.0, 0.0, 0.9, 0.75, 0.9)
cm(k, "add", cm(G, "sph", 0.09, 16.0), ob(M, "matte"), 14254650.0, (-0.085), 0.6, 0.3, 0.0, 0.0, 0.0, 0.9, 0.75, 0.9)
}
cm(k, "add", cm(G, "sph", 0.155, 22.0), ob(M, "matte"), c, 0.0, 0.53, 0.32, 0.0, 0.0, 0.0, 1.08, 0.95, 0.95)
cm(k, "add", cm(G, "sph", 0.07, 14.0), ob(M, "matte"), L, 0.0, 0.49, 0.44, 0.0, 0.0, 0.0, 1.25, 0.8, 0.8)
cm(k, "add", cm(G, "sph", 0.02, 8.0), ob(M, "paint"), 15239828.0, 0.0, 0.515, 0.497)
d522@ for (e522 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e522
cm(k, "add", yeni("ConeGeometry", 0.066, 0.14, 14.0), ob(M, "matte"), c, (say(s) * 0.1), 0.69, 0.3, 0.0, 0.0, ((-say(s)) * 0.25))
cm(k, "add", yeni("ConeGeometry", 0.038, 0.09, 12.0), ob(M, "matte"), 15968686.0, (say(s) * 0.099), 0.685, 0.325, 0.0, 0.0, ((-say(s)) * 0.25))
cm(k, "add", cm(G, "sph", 0.031, 12.0), ob(M, "paint"), ob(diz(8175938.0, 15775022.0, 5222624.0, 13597232.0, 3523758.0, 11188162.0, (if ((say(s) < 0.0)) 5222624.0 else 15775022.0)), veya(say(ob(t, 4.0))) { 0.0 }), (say(s) * 0.068), 0.56, 0.447)
cm(k, "add", cm(G, "sph", 0.017, 8.0), ob(M, "paint"), 1118481.0, (say(s) * 0.069), 0.56, 0.472, 0.0, 0.0, 0.0, 0.6, 1.2, 0.6)
d523@ for (e523 in yinele(diz((-1.0), 0.0, 1.0))) {
var q: Any? = e523
cm(k, "add", cm(G, "tube", diz(diz((say(s) * 0.06), 0.5, 0.47), diz((say(s) * 0.22), (0.5 + (say(q) * 0.035)), 0.46)), 0.0035, 3.0, 4.0), ob(M, "matte"), 16777215.0)
}
d524@ for (e524 in yinele(diz((-0.17), 0.16))) {
var z: Any? = e524
cm(k, "add", cm(G, "cap", 0.038, 0.2, 9.0), ob(M, "matte"), c, (say(s) * 0.07), 0.14, z)
cm(k, "add", cm(G, "sph", 0.045, 10.0), ob(M, "matte"), L, (say(s) * 0.07), 0.035, art(z, 0.015))
}
}
cm(k, "add", cm(G, "tube", diz(diz(0.0, 0.36, (-0.28)), diz(0.0, 0.46, (-0.44)), diz(0.02, 0.68, (-0.48)), diz(0.07, 0.82, (-0.41))), 0.034, 18.0), ob(M, "matte"), c)
cm(k, "add", cm(G, "sph", 0.04, 10.0), ob(M, "matte"), L, 0.07, 0.83, (-0.4))
} else {
if (es(t, "hen")) {
var c: Any? = 16775920.0
cm(k, "add", cm(G, "sph", 0.2, 18.0), ob(M, "matte"), c, 0.0, 0.28, 0.0, 0.0, 0.0, 0.0, 0.85, 0.85, 1.15)
cm(k, "add", cm(G, "cap", 0.085, 0.16, 12.0), ob(M, "matte"), c, 0.0, 0.47, 0.17, 0.25)
cm(k, "add", cm(G, "sph", 0.095, 14.0), ob(M, "matte"), c, 0.0, 0.6, 0.21)
cm(k, "add", yeni("ConeGeometry", 0.035, 0.1, 10.0), ob(M, "paint"), 15900716.0, 0.0, 0.59, 0.33, (Math.PI / 2.0))
run {
var i: Any? = 0.0
d525@ while ((say(i) < 3.0)) {
cm(k, "add", cm(G, "sph", 0.034, 8.0), ob(M, "matte"), 14233644.0, 0.0, (0.7 - (kotlin.math.abs((say(i) - 1.0)) * 0.015)), (0.15 + (say(i) * 0.05)))
i = say(i) + 1.0
}
}
cm(k, "add", cm(G, "sph", 0.03, 8.0), ob(M, "matte"), 14233644.0, 0.0, 0.53, 0.29)
d526@ for (e526 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e526
cm(k, "add", cm(G, "sph", 0.014, 6.0), ob(M, "paint"), 1840402.0, (say(s) * 0.07), 0.62, 0.26)
cm(k, "add", cm(G, "sph", 0.13, 12.0), ob(M, "matte"), 15787215.0, (say(s) * 0.14), 0.3, (-0.02), 0.0, 0.0, 0.0, 0.35, 0.75, 1.1)
cm(k, "add", cm(G, "cyl", 0.012, 0.012, 0.14, 6.0), ob(M, "paint"), 15900716.0, (say(s) * 0.06), 0.07, 0.0)
}
run {
var i: Any? = 0.0
d527@ while ((say(i) < 4.0)) {
cm(k, "add", leafBlade(0.24, 0.06, (-0.1), 3.0, 2.0, 0.1), ob(M, "cloth"), c, 0.0, 0.34, (-0.16), (-0.7), (Math.PI + ((say(i) - 1.5) * 0.3)))
i = say(i) + 1.0
}
}
} else {
run {
var i: Any? = 0.0
d528@ while ((say(i) < 1.0)) {
cm(k, "add", cm(G, "sph", 0.05, 10.0), ob(M, "paint"), 16762414.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.9, 0.9, 1.4)
cm(k, "add", cm(G, "tor", 0.045, 0.012, 12.0), ob(M, "paint"), 2826520.0, 0.0, 0.0, (-0.01))
d529@ for (e529 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e529
cm(k, "add", leafBlade(0.1, 0.035, 0.02, 2.0, 2.0, 0.02), ob(M, "cloth"), 15660794.0, (say(s) * 0.02), 0.04, 0.0, 0.0, (say(s) * 1.5))
}
i = say(i) + 1.0
}
}
}
}
ata(actProto, t, cm(k, "build"))
}
return cm(ob(actProto, t), "clone")
}
val actorModel_f = Fn { a_ -> actorModel(a_.al(0)) }

fun syncActors(): Any? {
var want: Any? = diz()
d530@ for (e530 in yinele(ob(GAME, "items"))) {
var it: Any? = e530
var n: Any? = (if (es(ob(it, "t"), "kedievi")) diz(catKey(it)) else (if (es(ob(it, "t"), "kumes")) diz("hen", "hen", "hen") else (if (es(ob(it, "t"), "kovan")) diz("bee", "bee", "bee") else diz())))
cm(n, "forEach", Fn f531@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f531 cm(want, "push", nes("k", art(art(ob(it, "id"), t), i), "t", t, "it", it))
Yok })
}
actors = cm(actors, "filter", Fn f532@{ a_ -> 
var a: Any? = a_.al(0)
if (dogru(cm(want, "some", Fn f533@{ a_ -> 
var w: Any? = a_.al(0)
return@f533 es(ob(w, "k"), ob(a, "k"))
Yok }))) {
return@f532 true
}
cm(scene, "remove", ob(a, "g"))
return@f532 false
Yok })
d534@ for (e534 in yinele(want)) {
var w: Any? = e534
if (!dogru(cm(actors, "some", Fn f535@{ a_ -> 
var a: Any? = a_.al(0)
return@f535 es(ob(a, "k"), ob(w, "k"))
Yok }))) {
val p536: Any? = center_f.cagir(ob(ob(w, "it"), "cx"), ob(ob(w, "it"), "cz"), Yay(rot(("it:" + yaz(ob(ob(w, "it"), "id"))), bit("|", say(ob(ob(w, "it"), "r")), 0.0))))
var x: Any? = sira(p536, 0)
var z: Any? = sira(p536, 1)
var g: Any? = actorModel(ob(w, "t"))
cm(scene, "add", g)
cm(actors, "push", nes(Yay(w), null, "g", g, "x", x, "z", z, "tx", x, "tz", z, "wait", (rastgele() * 3.0), "ry", 0.0))
}
}
return Yok
}
val syncActors_f = Fn { a_ -> syncActors() }

fun walkTo(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var a: Any? = a0_
var tx: Any? = a1_
var tz: Any? = a2_
var v: Any? = a3_
var dt: Any? = a4_
var dx: Any? = (say(tx) - say(ob(a, "x")))
var dz: Any? = (say(tz) - say(ob(a, "z")))
var d: Any? = kotlin.math.hypot(say(dx), say(dz))
if ((say(d) < 0.06)) {
return true
}
var s: Any? = enk(say(d), (say(v) * say(dt)))
ata(a, "x", art(ob(a, "x"), ((say(dx) / say(d)) * say(s))))
ata(a, "z", art(ob(a, "z"), ((say(dz) / say(d)) * say(s))))
var q: Any? = (kotlin.math.atan2(say(dx), say(dz)) - say(ob(a, "ry")))
q = kotlin.math.atan2(kotlin.math.sin(say(q)), kotlin.math.cos(say(q)))
ata(a, "ry", art(ob(a, "ry"), (say(q) * enk(1.0, (say(dt) * 9.0)))))
ata(a, "ph", art(veya(ob(a, "ph")) { 0.0 }, s))
return false
}
val walkTo_f = Fn { a_ -> walkTo(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun stepActors(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var T0: Any? = ob(uT, "value")
d537@ for (e537 in yinele(actors)) {
var a: Any? = e537
var home: Any? = ob(a, "it")
if (es(ob(a, "t"), "bee")) {
val p538: Any? = center(ob(home, "cx"), ob(home, "cz"), 1.0, 1.0)
var hx: Any? = sira(p538, 0)
var hz: Any? = sira(p538, 1)
var q: Any? = (((say(T0) * 0.7) + say(ob(ob(a, "k"), "length"))) + (say(cm(ob(a, "k"), "charCodeAt", (say(ob(ob(a, "k"), "length")) - 1.0))) * 2.1))
cm(ob(ob(a, "g"), "position"), "set", art(hx, ((kotlin.math.sin(say(q)) * 2.4) * kotlin.math.sin(((say(q) * 0.37) + 1.0)))), (1.1 + (kotlin.math.sin((say(q) * 2.3)) * 0.35)), art(hz, ((kotlin.math.cos((say(q) * 1.2)) * 2.4) * kotlin.math.cos((say(q) * 0.31)))))
ata(ob(ob(a, "g"), "rotation"), "y", (say(q) * 1.7))
ata(ob(a, "g"), "visible", (say(night) < 0.5))
continue@d537
}
if (((((!es(ob(a, "t"), "hen")) && es(cm(ob(a, "t"), "slice", 0.0, 3.0), "cat")) && !dogru(ob(a, "run"))) && dogru(catGreet(a, dt)))) {
continue@d537
}
if ((say(ob(a, "wait")) > 0.0)) {
ata(a, "wait", say(ob(a, "wait")) - (say(dt)))
ata(ob(ob(a, "g"), "rotation"), "x", (if (es(ob(a, "t"), "hen")) (enb(0.0, kotlin.math.sin(say(art((say(T0) * 7.0), ob(a, "x"))))) * 0.55) else 0.0))
} else {
if (dogru(walkTo(a, ob(a, "tx"), ob(a, "tz"), (if (dogru(ob(a, "run"))) (if ((!es(ob(a, "t"), "hen"))) 5.5 else 3.2) else (if ((!es(ob(a, "t"), "hen"))) 2.3 else 1.1)), dt))) {
ata(a, "run", 0.0)
ata(a, "wait", ((if (es(ob(a, "t"), "hen")) 1.0 else 2.5) + (rastgele() * 5.0)))
var R: Any? = (if ((!es(ob(a, "t"), "hen"))) 7.0 else 4.0)
run {
var i: Any? = 0.0
d539@ while ((say(i) < 8.0)) {
var cx: Any? = art(ob(home, "cx"), yuvarla((((rastgele() * 2.0) - 1.0) * say(R))))
var cz: Any? = art(ob(home, "cz"), yuvarla((((rastgele() * 2.0) - 1.0) * say(R))))
var o: Any? = cm(occ, "get", key(cx, cz))
if ((dogru(inArea(cx, cz)) && (es(o, Yok) || (es(turu(o), "number") && (!es(ob(a, "t"), "hen")))))) {
val p540: Any? = center(cx, cz, 1.0, 1.0)
var x: Any? = sira(p540, 0)
var z: Any? = sira(p540, 1)
ata(a, "tx", art(x, rr((-0.6), 0.6)))
ata(a, "tz", art(z, rr((-0.6), 0.6)))
break@d539
}
i = say(i) + 1.0
}
}
}
}
cm(ob(ob(a, "g"), "position"), "set", ob(a, "x"), (if ((say(ob(a, "wait")) > 0.0)) 0.0 else (kotlin.math.abs(kotlin.math.sin((say(veya(ob(a, "ph")) { 0.0 }) * (if ((!es(ob(a, "t"), "hen"))) 3.6 else 8.0)))) * (if ((!es(ob(a, "t"), "hen"))) 0.13 else 0.05))), ob(a, "z"))
ata(ob(ob(a, "g"), "rotation"), "y", ob(a, "ry"))
if ((say(ob(a, "wait")) <= 0.0)) {
ata(ob(ob(a, "g"), "rotation"), "x", 0.0)
}
}
return Yok
}
val stepActors_f = Fn { a_ -> stepActors(a_.al(0)) }

fun crewModel(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var k: Any? = yeni("Kit")
var o: Any? = ob(nes("ekici", nes("shirt", 5216850.0, "pants", 5916210.0, "hat", 15323018.0, "apron", 15983549.0), "toplayici", nes("shirt", 14235198.0, "pants", 3493995.0, "hat", 16773848.0, "apron", 16777215.0, "hold", 1.0), "temizlikci", nes("shirt", 14715434.0, "pants", 4869980.0, "hat", 13214298.0, "work", true)), t)
person(k, o)
if (es(t, "toplayici")) {
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.2, 0.0), diz(0.27, 0.22), diz(0.24, 0.22), diz(0.18, 0.04)), 20.0), ob(M, "wood"), 12618320.0, 0.0, 0.62, 0.36)
run {
var i: Any? = 0.0
d544@ while ((say(i) < 17.0)) {
var r: Any? = (kotlin.math.sqrt((say(art(i, 0.3)) / 17.0)) * 0.19)
cm(k, "add", berryGeo(9.0), ob(M, "berry"), 16777215.0, (kotlin.math.cos((say(i) * 2.4)) * say(r)), (0.85 - (say(r) * 0.22)), (0.36 + (kotlin.math.sin((say(i) * 2.4)) * say(r))), i, i, 0.0, 0.08)
i = say(i) + 1.0
}
}
}
if (es(t, "ekici")) {
cm(k, "add", cm(G, "blob", 0.17, 0.05, 14.0), ob(M, "cloth"), 14204294.0, 0.3, 0.62, 0.06)
cm(k, "add", cm(G, "tube", cm(diz(diz(2.2, 0.74), diz(2.7, 0.9), diz(3.6, 1.06), diz(4.5, 1.12), diz(5.3, 1.1), diz(6.05, 0.98), diz(6.9, 0.82), diz(7.55, 0.72)), "map", Fn f545@{ a_ -> 
val p546: Any? = a_.al(0)
var a: Any? = sira(p546, 0)
var y: Any? = sira(p546, 1)
return@f545 onBody(a, y, 0.05)
Yok }), 0.02, 40.0, 8.0), ob(M, "cloth"), 11044174.0)
}
if (es(t, "temizlikci")) {
cm(k, "at", 0.0, 0.8, 0.3, 0.0, Fn f547@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "cyl", 0.024, 0.028, 1.05, 10.0), ob(M, "wood"), 12618320.0, 0.0, (-0.09), 0.5, ((Math.PI / 2.0) + 0.2))
cm(k, "add", cm(G, "box", 0.26, 0.24, 0.03, 0.01), ob(M, "metal"), 11845318.0, 0.0, (-0.29), 1.0, 0.1)
Yok })
}
return cm(k, "build")
}
val crewModel_f = Fn { a_ -> crewModel(a_.al(0)) }

fun stepCrew(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var home: Any? = ob(objs, "house")
d548@ for (e548 in anahtarlar(HELPERS_DB)) {
var t: Any? = e548
var L: Any? = bit("|", say(ob(veya(ob(GAME, "helpers")) { nes() }, t)), 0.0)
var h: Any? = ob(crew, t)
if (!dogru(L)) {
if (dogru(h)) {
ata(ob(h, "g"), "visible", false)
}
continue@d548
}
if (!dogru(h)) {
h = ata(crew, t, nes("g", crewModel(t), "x", ob(home, "x"), "z", art(ob(home, "z"), 3.4), "ry", 0.0, "tile", (-1.0), "work", 0.0, "scan", 0.0, "tx", 0.0, "tz", 0.0))
cm(ob(ob(h, "g"), "scale"), "setScalar", 1.05)
cm(scene, "add", ob(h, "g"))
}
ata(ob(h, "g"), "visible", true)
var lean: Any? = 0.0
var y: Any? = 0.0
var fast: Any? = art(((1.0 + (0.1 * say(getSkillLevel("crew_speed")))) + (if (dogru(seferOn("ankara"))) 0.15 else 0.0)), eff(t, "hizli"))
var ok: Any? = Yok
ok = Fn f549@{ a_ -> 
var i: Any? = a_.al(0)
var q: Any? = ob(ob(GAME, "farm"), i)
return@f549 ve(ve(q) { !es(ob(q, "cx"), Yok) }) { cm(wants, t, q, i) }
Yok }
if ((dogru(inTutorial()) || dogru(place))) {
ata(h, "work", 0.0)
ata(h, "tile", (-1.0))
} else {
if ((dogru(ob(GAME, "rest")) && dogru(ob(ob(GAME, "rest"), t)))) {
ata(h, "work", 0.0)
ata(h, "tile", (-1.0))
ata(h, "tx", 0.0)
var k: Any? = cm(genel("Object.keys", HELPERS_DB), "indexOf", t)
if (dogru(walkTo(h, ((say(ob(home, "x")) - 1.6) + (say(k) * 1.6)), art(ob(home, "z"), 4.1), (3.0 * say(fast)), dt))) {
var q: Any? = kotlin.math.atan2(kotlin.math.sin((-say(ob(h, "ry")))), kotlin.math.cos((-say(ob(h, "ry")))))
ata(h, "ry", art(ob(h, "ry"), (say(q) * enk(1.0, (say(dt) * 5.0)))))
} else {
y = (kotlin.math.abs(kotlin.math.sin((say(veya(ob(h, "ph")) { 0.0 }) * 2.6))) * 0.09)
}
} else {
if ((say(ob(h, "work")) > 0.0)) {
ata(h, "work", say(ob(h, "work")) - (say(dt)))
lean = (kotlin.math.abs(kotlin.math.sin((say(ob(h, "work")) * 9.0))) * 0.45)
if ((say(ob(h, "work")) <= 0.0)) {
if (dogru(cal(ok, ob(h, "tile")))) {
helperDo(t, ob(h, "tile"), true)
}
ata(h, "tile", (-1.0))
ata(h, "scan", 0.0)
}
} else {
if ((say(ob(h, "tile")) >= 0.0)) {
if (!dogru(cal(ok, ob(h, "tile")))) {
ata(h, "tile", (-1.0))
} else {
var q: Any? = ob(ob(GAME, "farm"), ob(h, "tile"))
val p550: Any? = center(ob(q, "cx"), ob(q, "cz"), 1.0, 1.0)
var x: Any? = sira(p550, 0)
var z: Any? = sira(p550, 1)
if (dogru(walkTo(h, x, art(z, 0.5), ((3.0 + (say(L) * 1.1)) * say(fast)), dt))) {
ata(h, "work", (enb(0.35, (1.15 - (say(L) * 0.16))) / say(fast)))
}
y = (kotlin.math.abs(kotlin.math.sin((say(veya(ob(h, "ph")) { 0.0 }) * 2.6))) * 0.11)
}
} else {
ata(h, "scan", say(ob(h, "scan")) - (say(dt)))
if ((say(ob(h, "scan")) <= 0.0)) {
ata(h, "scan", 0.5)
var bd: Any? = 1000000000.0
cm(ob(GAME, "farm"), "forEach", Fn f551@{ a_ -> 
var q: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(cal(ok, i))) {
return@f551 Yok
}
val p552: Any? = center(ob(q, "cx"), ob(q, "cz"), 1.0, 1.0)
var x: Any? = sira(p552, 0)
var z: Any? = sira(p552, 1)
var d: Any? = kotlin.math.hypot((say(x) - say(ob(h, "x"))), (say(z) - say(ob(h, "z"))))
if (kiyas("<", d, bd)) {
bd = d
ata(h, "tile", i)
}
Yok })
if ((say(ob(h, "tile")) < 0.0)) {
var f: Any? = ob(ob(GAME, "farm"), kotlin.math.floor((rastgele() * say(ob(ob(GAME, "farm"), "length")))))
if (((rastgele() < 0.1) && dogru(f))) {
val p553: Any? = center(ob(f, "cx"), ob(f, "cz"), 1.0, 1.0)
ata(h, "tx", sira(p553, 0))
ata(h, "tz", sira(p553, 1))
}
}
} else {
if ((dogru(ob(h, "tx")) && !dogru(walkTo(h, ob(h, "tx"), ob(h, "tz"), 1.5, dt)))) {
y = (kotlin.math.abs(kotlin.math.sin((say(veya(ob(h, "ph")) { 0.0 }) * 2.6))) * 0.07)
}
}
}
}
}
}
cm(ob(ob(h, "g"), "position"), "set", ob(h, "x"), art(0.06, y), ob(h, "z"))
cm(ob(ob(h, "g"), "rotation"), "set", lean, ob(h, "ry"), (kotlin.math.sin((say(veya(ob(h, "ph")) { 0.0 }) * 2.6)) * (if (dogru(y)) 0.05 else 0.0)), "YXZ")
}
return Yok
}
val stepCrew_f = Fn { a_ -> stepCrew(a_.al(0)) }

fun makeTruck(): Any? {
var g: Any? = yeni("Group")
var k: Any? = yeni("Kit")
cm(k, "add", cm(G, "box", 5.0, 0.22, 1.7, 0.05), ob(M, "metal"), 4147792.0, 0.0, 0.72, 0.0)
cm(k, "add", cm(G, "box", 1.5, 0.75, 1.75, 0.16), ob(M, "paint"), 2062988.0, (-2.0), 1.12, 0.0)
cm(k, "add", cm(G, "box", 1.35, 1.25, 1.8, 0.2), ob(M, "paint"), 2062988.0, (-0.95), 1.6, 0.0)
cm(k, "add", cm(G, "box", 0.08, 0.62, 1.45, 0.03), ob(M, "glass"), 2837084.0, (-1.62), 1.78, 0.0, 0.0, 0.0, (-0.12))
d554@ for (e554 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e554
cm(k, "add", cm(G, "box", 0.8, 0.55, 0.05, 0.03), ob(M, "glass"), 2837084.0, (-0.95), 1.8, (say(s) * 0.9))
cm(k, "add", cm(G, "sph", 0.16, 16.0), ob(M, "lamp"), 16773832.0, (-2.74), 1.15, (say(s) * 0.58), 0.0, 0.0, 0.0, 0.5, 1.0, 1.0)
cm(k, "add", cm(G, "tor", 0.5, 0.09, 24.0, Math.PI), ob(M, "paint"), 1399400.0, (-1.75), 0.55, (say(s) * 0.86))
cm(k, "add", cm(G, "box", 0.4, 0.1, 0.1, 0.03), ob(M, "metal"), 14278627.0, (-2.7), 0.82, (say(s) * 0.5))
}
cm(k, "add", cm(G, "box", 0.1, 0.45, 0.9, 0.03), ob(M, "metal"), 14278627.0, (-2.76), 1.1, 0.0)
cm(k, "add", cm(G, "box", 0.12, 0.16, 1.85, 0.04), ob(M, "metal"), 14278627.0, (-2.78), 0.72, 0.0)
cm(k, "add", cm(G, "box", 2.9, 0.1, 1.8, 0.02), ob(M, "wood"), 10118712.0, 1.1, 0.9, 0.0)
d555@ for (e555 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e555
d556@ for (e556 in yinele(diz(1.1, 1.36, 1.62))) {
var y: Any? = e556
cm(k, "add", cm(G, "box", 2.9, 0.2, 0.06, 0.02), ob(M, "wood"), 14263654.0, 1.1, y, (say(s) * 0.88))
}
}
d557@ for (e557 in yinele(diz((-0.3), 2.52))) {
var x: Any? = e557
d558@ for (e558 in yinele(diz(1.1, 1.36, 1.62))) {
var y: Any? = e558
cm(k, "add", cm(G, "box", 0.06, 0.2, 1.76, 0.02), ob(M, "wood"), 14263654.0, x, y, 0.0)
}
}
d559@ for (e559 in yinele(diz((-0.3), 1.1, 2.5))) {
var x: Any? = e559
d560@ for (e560 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e560
cm(k, "add", cm(G, "box", 0.09, 0.9, 0.09, 0.02), ob(M, "wood"), 9067056.0, x, 1.3, (say(s) * 0.92))
}
}
crate(k, 0.4, 0.96, 0.3, 0.0, "berry", 0.9)
crate(k, 1.4, 0.96, (-0.3), 0.1, 12720219.0, 0.9)
crate(k, 2.0, 0.96, 0.35, 0.0, 16766287.0, 0.85)
barrel(k, 0.5, 0.96, (-0.42), 0.8)
cm(k, "at", (-0.95), 0.5, (-0.35), ((-Math.PI) / 2.0), Fn f561@{ a_ -> 
var k: Any? = a_.al(0)
return@f561 person(k, nes("shirt", 8014378.0, "pants", 3493995.0, "hair", 2759186.0, "sit", 1.0, "work", 1.0))
Yok })
cm(g, "add", cm(k, "build"))
d562@ for (e562 in yinele(diz(diz((-1.75), 0.82), diz((-1.75), (-0.82)), diz(1.7, 0.82), diz(1.7, (-0.82))))) {
val p563: Any? = e562
var x: Any? = sira(p563, 0)
var z: Any? = sira(p563, 1)
var w: Any? = yeni("Kit")
cm(w, "add", cm(G, "tor", 0.32, 0.15, 30.0), ob(M, "matte"), 2500651.0)
cm(w, "add", cm(G, "cyl", 0.24, 0.24, 0.16, 24.0), ob(M, "metal"), 14278627.0, 0.0, 0.0, 0.0, (Math.PI / 2.0))
run {
var i: Any? = 0.0
d564@ while ((say(i) < 5.0)) {
cm(w, "add", cm(G, "sph", 0.03, 8.0), ob(M, "metal"), 9082012.0, (kotlin.math.cos((say(i) * 1.257)) * 0.13), (kotlin.math.sin((say(i) * 1.257)) * 0.13), (if ((say(z) > 0.0)) 0.09 else (-0.09)))
i = say(i) + 1.0
}
}
var m: Any? = cm(w, "build")
cm(ob(m, "position"), "set", x, 0.47, z)
cm(g, "add", m)
cm(truckW, "push", m)
}
ata(g, "visible", false)
cm(scene, "add", g)
return g
}
val makeTruck_f = Fn { a_ -> makeTruck() }
