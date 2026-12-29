// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun pnd(): Any? {
return ata(GAME, "pond", genel("Object.assign", nes("net", 0.0, "deep", 0.0, "skip", 0.0, "at", 0.0), ob(GAME, "pond")))
}
val pnd_f = Fn { a_ -> pnd() }

fun clamp(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var v: Any? = a0_
var a: Any? = a1_
var b: Any? = a2_
return (if (kiyas("<", v, a)) a else (if (kiyas(">", v, b)) b else v))
}
val clamp_f = Fn { a_ -> clamp(a_.al(0), a_.al(1), a_.al(2)) }

fun mix(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = a2_
return art(a, ((say(b) - say(a)) * say(t)))
}
val mix_f = Fn { a_ -> mix(a_.al(0), a_.al(1), a_.al(2)) }

fun rnd(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
return art(a, (rastgele() * (say(b) - say(a))))
}
val rnd_f = Fn { a_ -> rnd(a_.al(0), a_.al(1)) }

fun shade(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var h: Any? = a0_
var k: Any? = a1_
var n: Any? = tamSayi(cm(h, "slice", 1.0), 16.0)
var t: Any? = (if ((say(k) < 0.0)) 0.0 else 255.0)
var p: Any? = kotlin.math.abs(say(k))
return (("rgb(" + yaz(cm(cm(diz(bit(">>", say(n), 16.0), bit("&", bit(">>", say(n), 8.0), 255.0), bit("&", say(n), 255.0)), "map", Fn f558@{ a_ -> 
var v: Any? = a_.al(0)
return@f558 yuvarla(say(art(v, ((say(t) - say(v)) * say(p)))))
Yok }), "join"))) + ")")
}
val shade_f = Fn { a_ -> shade(a_.al(0), a_.al(1)) }

fun mixHex(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = a2_
var A: Any? = tamSayi(cm(a, "slice", 1.0), 16.0)
var B: Any? = tamSayi(cm(b, "slice", 1.0), 16.0)
return (("rgb(" + yaz(cm(cm(diz(16.0, 8.0, 0.0), "map", Fn f559@{ a_ -> 
var s: Any? = a_.al(0)
return@f559 yuvarla(say(mix(bit("&", bit(">>", say(A), say(s)), 255.0), bit("&", bit(">>", say(B), say(s)), 255.0), t)))
Yok }), "join"))) + ")")
}
val mixHex_f = Fn { a_ -> mixHex(a_.al(0), a_.al(1), a_.al(2)) }

fun pickFish(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var far: Any? = (if (a0_ === Yok) 0.5 else a0_)
var box: Any? = a1_
if (((((!es(box, false)) && (say(ob(ob(GAME, "stats"), "fish")) >= 5.0)) && !dogru(cm(ob(ob(GAME, "book"), "letters"), "includes", 7.0))) && (rastgele() < 0.3))) {
return nes("n", "Paslı Kutu", "b", 0.0, "v", 1.2, "box", 1.0)
}
var L: Any? = Yok
L = cm(FISH, "filter", Fn f560@{ a_ -> 
var x: Any? = a_.al(0)
return@f560 ve((es(ob(x, "s"), Yok) || es(ob(x, "s"), seasonIdx()))) { veya(!es(box, false)) { ob(x, "kg") } }
Yok })
var W: Any? = Yok
W = Fn f561@{ a_ -> 
var x: Any? = a_.al(0)
return@f561 (say(ob(x, "w")) * (if (((say(ob(x, "w")) <= 10.0) && dogru(ob(x, "kg")))) (0.3 + (1.5 * say(far))) else 1.0))
Yok }
var r: Any? = Yok
r = (rastgele() * say(cm(L, "reduce", Fn f562@{ a_ -> 
var a: Any? = a_.al(0)
var x: Any? = a_.al(1)
return@f562 art(a, cal(W, x))
Yok }, 0.0)))
d563@ for (e563 in yinele(L)) {
var x: Any? = e563
if (kiyas("<", r, cal(W, x))) {
return x
}
r = say(r) - (say(cal(W, x)))
}
return ob(L, 0.0)
}
val pickFish_f = Fn { a_ -> pickFish(a_.al(0), a_.al(1)) }

fun logFish(a0_: Any? = Yok): Any? {
var f: Any? = a0_
var kg: Any? = (yuvarla((say(art(ob(ob(f, "kg"), 0.0), ((say(ob(ob(f, "kg"), 1.0)) - say(ob(ob(f, "kg"), 0.0))) * us(rastgele(), 1.8)))) * 10.0)) / 10.0)
var neu: Any? = !dogru(ob(ob(ob(GAME, "book"), "fish"), ob(f, "n")))
var e: Any? = veya(ob(ob(ob(GAME, "book"), "fish"), ob(f, "n"))) { ata(ob(ob(GAME, "book"), "fish"), ob(f, "n"), nes("n", 0.0, "kg", 0.0)) }
var rec: Any? = (!dogru(neu) && kiyas(">", kg, ob(e, "kg")))
arttir(e, "n", 1.0, false)
if (kiyas(">", kg, ob(e, "kg"))) {
ata(e, "kg", kg)
}
arttir(ob(GAME, "stats"), "fish", 1.0, false)
raceHit("hayvan")
var gold: Any? = 0.0
if (dogru(ob(f, "gold"))) {
gold = (say(marketBase()) * say(ob(f, "gold")))
addMoney(gold)
}
return nes("kg", kg, "neu", neu, "rec", rec, "gold", gold)
}
val logFish_f = Fn { a_ -> logFish(a_.al(0)) }

fun landFish(a0_: Any? = Yok): Any? {
var f: Any? = a0_
var r: Any? = nes("f", f, "t", ob(f, "n"), "s", "")
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), ob(f, "b")))
if (dogru(ob(f, "kg"))) {
genel("Object.assign", r, logFish(f))
ata(r, "s", ("" + yaz(cm(yaz(ob(r, "kg")), "replace", ".", ",")) + " kg, +" + yaz(ob(f, "b")) + " balık" + (if (dogru(ob(r, "gold"))) (", +" + yaz(fmtN(ob(r, "gold"))) + " altın") else "")))
}
if (dogru(ob(f, "tool"))) {
var m: Any? = (say(marketBase()) * 4.0)
addMoney(m)
ata(r, "s", ("İçinden " + yaz(fmtN(m)) + " altın çıktı"))
}
if (dogru(ob(f, "box"))) {
ata(r, "s", "İçinde bir şey var")
}
addXP((10.0 + (say(ob(f, "b")) * 5.0)))
updateUI()
saveGame()
return r
}
val landFish_f = Fn { a_ -> landFish(a_.al(0)) }

fun openFish(): Any? {
playSystemBeep("click")
cm(G_World, "closeSheet")
var e: Any? = cm(G_document, "getElementById", "fish")
cm(ob(e, "classList"), "add", "open")
cm(ob(ob(G_document, "body"), "classList"), "add", "talking")
ata(G_window, "POND_ON", true)
if (!dogru(ob(PD, "c"))) {
ata(e, "innerHTML", "<canvas id=\"pd-c\"></canvas><div class=\"pd-top\"><button class=\"pd-x\" onclick=\"pondBack()\" aria-label=\"Geri\"></button><div><b id=\"pd-title\"></b><small id=\"pd-sub\"></small></div><span class=\"pd-chip\" id=\"pd-chip\"></span></div><div id=\"pd-msg\"></div><div id=\"pd-bot\"></div>")
var cv: Any? = cm(G_document, "getElementById", "pd-c")
ata(PD, "cv", cv)
ata(PD, "c", cm(cv, "getContext", "2d"))
var at: Any? = Yok
at = Fn f564@{ a_ -> 
var ev: Any? = a_.al(0)
ata(ob(PD, "inp"), "x", ob(ev, "clientX"))
ata(ob(PD, "inp"), "y", ob(ev, "clientY"))
Yok }
cm(cv, "addEventListener", "pointerdown", Fn f565@{ a_ -> 
var ev: Any? = a_.al(0)
cm(ev, "preventDefault")
try {
cm(cv, "setPointerCapture", ob(ev, "pointerId"))
} catch (h566: Exception) {
val alt1: Any? = hata(h566)
}
cal(at, ev)
ata(ob(PD, "inp"), "d", true)
pondDown()
Yok })
cm(cv, "addEventListener", "pointermove", at)
d567@ for (e567 in yinele(diz("pointerup", "pointercancel", "lostpointercapture"))) {
var n: Any? = e567
cm(cv, "addEventListener", n, Fn f568@{ a_ -> 
if (dogru(ob(ob(PD, "inp"), "d"))) {
ata(ob(PD, "inp"), "d", false)
pondUp()
}
Yok })
}
cm(cv, "addEventListener", "contextmenu", Fn f569@{ a_ -> 
var ev: Any? = a_.al(0)
return@f569 cm(ev, "preventDefault")
Yok })
cm(G_window, "addEventListener", "resize", Fn f570@{ a_ -> 
if (dogru(fish)) {
pondSize()
}
Yok })
}
ata(PD, "man", null)
var im: Any? = G_Image()
ata(im, "onload", Fn f571@{ a_ -> 
return@f571 ata(PD, "man", im)
Yok })
try {
ata(im, "src", cm(G_World, "farmerShot", ob(GAME, "look"), 1.05))
} catch (h572: Exception) {
val alt1: Any? = hata(h572)
}
pondSize()
pondHub()
ata(PD, "last", cm(G_performance, "now"))
iptal(ob(PD, "raf"))
ata(PD, "raf", kareSonra(pondLoop_f))
return Yok
}
val openFish_f = Fn { a_ -> openFish() }

fun closeFish(): Any? {
iptal(ob(PD, "raf"))
fish = null
ata(G_window, "POND_ON", false)
cm(ob(cm(G_document, "getElementById", "fish"), "classList"), "remove", "open")
cm(ob(ob(G_document, "body"), "classList"), "remove", "talking")
saveGame()
return Yok
}
val closeFish_f = Fn { a_ -> closeFish() }

fun pondBack(): Any? {
playSystemBeep("click")
if ((!dogru(fish) || es(ob(fish, "k"), "hub"))) {
return closeFish()
}
pondHub()
return Yok
}
val pondBack_f = Fn { a_ -> pondBack() }

fun pondSize(): Any? {
var r: Any? = cm(ob(PD, "cv"), "getBoundingClientRect")
var q: Any? = enk(2.0, say(veya(ob(G_window, "devicePixelRatio")) { 1.0 }))
ata(PD, "W", veya(ob(r, "width")) { 400.0 })
ata(PD, "H", veya(ob(r, "height")) { 800.0 })
ata(PD, "q", q)
ata(ob(PD, "cv"), "width", (say(ob(PD, "W")) * say(q)))
ata(ob(PD, "cv"), "height", (say(ob(PD, "H")) * say(q)))
ata(PD, "bg", nes())
return Yok
}
val pondSize_f = Fn { a_ -> pondSize() }

fun pondLoop(a0_: Any? = Yok): Any? {
var t: Any? = a0_
if (!dogru(fish)) {
return Yok
}
ata(PD, "raf", kareSonra(pondLoop_f))
var dt: Any? = clamp(((say(t) - say(ob(PD, "last"))) / 1000.0), 0.0, 0.05)
ata(PD, "last", t)
pondStep(dt)
pondDraw()
return Yok
}
val pondLoop_f = Fn { a_ -> pondLoop(a_.al(0)) }

fun pondMsg(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var m: Any? = a0_
var cls: Any? = (if (a1_ === Yok) "" else a1_)
var e: Any? = cm(G_document, "getElementById", "pd-msg")
ata(e, "className", cls)
setHTML("pd-msg", (if (dogru(m)) ("<span>" + yaz(m) + "</span>") else ""))
return Yok
}
val pondMsg_f = Fn { a_ -> pondMsg(a_.al(0), a_.al(1)) }

fun pondHead(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var t: Any? = a0_
var s: Any? = a1_
setHTML("pd-title", t)
setHTML("pd-sub", veya(s) { "" })
return Yok
}
val pondHead_f = Fn { a_ -> pondHead(a_.al(0), a_.al(1)) }

fun pondHub(): Any? {
ata(PD, "P", diz())
ata(PD, "tx", diz())
fish = nes("k", "hub", "t", 0.0, "fs", cm(diz(0.0, 1.0, 2.0, 3.0, 4.0), "map", Fn f573@{ a_ -> 
var i: Any? = a_.al(0)
return@f573 nes("f", pickFish(0.5, false), "x", rastgele(), "y", rastgele(), "v", (say(rnd(0.03, 0.07)) * (if (dogru((say(i) % 2.0))) 1.0 else (-1.0))), "p", (rastgele() * 6.0))
Yok }))
pondMsg("")
hubCards()
return Yok
}
val pondHub_f = Fn { a_ -> pondHub() }

fun hubCards(): Any? {
var n: Any? = baits()
var R: Any? = pnd()
var done: Any? = ob(ob(GAME, "stats"), "fish")
var rec: Any? = Yok
rec = nes("olta", ("" + yaz(say(ob(cm(FISH, "filter", Fn f574@{ a_ -> 
var f: Any? = a_.al(0)
return@f574 ve(ob(f, "kg")) { ob(ob(ob(GAME, "book"), "fish"), ob(f, "n")) }
Yok }), "length"))) + "/" + yaz(say(ob(cm(FISH, "filter", Fn f575@{ a_ -> 
var f: Any? = a_.al(0)
return@f575 ob(f, "kg")
Yok }), "length"))) + " tür"), "tas", (if (dogru(ob(R, "skip"))) ("Rekor " + yaz(ob(R, "skip"))) else ""), "kepce", (if (dogru(ob(R, "net"))) ("Rekor " + yaz(ob(R, "net"))) else ""), "derin", (if (dogru(ob(R, "deep"))) ("Rekor " + yaz(ob(R, "deep")) + " m") else ""))
pondHead("Balık Göleti", (if (kiyas("<", n, BAIT_MAX)) ("Yeni yem " + yaz(sureYaz((say(baitMs()) - (simdi() - say(ob(ob(GAME, "bait"), "t"))))))) else "Yem kutusu dolu"))
setHTML("pd-chip", ("" + yaz(svgI("fish")) + yaz(fmtN(ob(ob(GAME, "inventory"), "balik"))) + "<i></i>Yem " + yaz(n) + "/" + yaz(BAIT_MAX)))
setHTML("pd-bot", ("<div class=\"pd-g\">" + yaz(cm(cm(genel("Object.keys", PGAMES), "map", Fn f576@{ a_ -> 
var k: Any? = a_.al(0)
var g: Any? = ob(PGAMES, k)
var lock: Any? = kiyas("<", done, ob(g, "need"))
var no: Any? = kiyas("<", n, ob(g, "bait"))
return@f576 ("<button class=\"pd-card " + yaz(k) + "\" onclick=\"pondPlay('" + yaz(k) + "')\" " + (if ((dogru(lock) || dogru(no))) "disabled" else "") + "><svg viewBox=\"0 0 64 50\">" + yaz(ob(PICO, k)) + "</svg><b>" + yaz(ob(g, "n")) + "</b><small>" + yaz((if (dogru(lock)) ("" + yaz((say(ob(g, "need")) - say(done))) + " balık daha tut, açılsın") else ob(g, "d"))) + "</small><em>" + (if (dogru(lock)) "Kilitli" else (if (dogru(no)) ("" + yaz(ob(g, "bait")) + " yem lazım") else (if (dogru(ob(g, "bait"))) (yaz(ob(g, "bait")) + " yem") else "Yemsiz"))) + (if ((dogru(ob(rec, k)) && !dogru(lock))) ("<u>" + yaz(ob(rec, k)) + "</u>") else "") + "</em></button>")
Yok }), "join", "")) + "</div>"))
return Yok
}
val hubCards_f = Fn { a_ -> hubCards() }

fun pondPlay(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var g: Any? = ob(PGAMES, k)
if ((kiyas("<", baits(), ob(g, "bait")) || kiyas("<", ob(ob(GAME, "stats"), "fish"), ob(g, "need")))) {
return playSystemBeep("error")
}
playSystemBeep("click")
ata(PD, "P", diz())
ata(PD, "tx", diz())
ata(ob(PD, "inp"), "d", false)
setHTML("pd-bot", "")
if ((!es(k, "olta"))) {
ata(ob(GAME, "bait"), "n", say(ob(ob(GAME, "bait"), "n")) - (say(ob(g, "bait"))))
if (dogru(ob(g, "bait"))) {
saveGame()
}
}
ata(ob(cm(G_document, "getElementById", "fish"), "dataset"), "g", k)
cm(ob(PGO, k), "start")
setHTML("pd-chip", ("Yem " + yaz(ob(ob(GAME, "bait"), "n")) + "/" + yaz(BAIT_MAX)))
return Yok
}
val pondPlay_f = Fn { a_ -> pondPlay(a_.al(0)) }

fun pondEnd(a0_: Any? = Yok): Any? {
var o: Any? = a0_
var k: Any? = ob(fish, "k")
var g: Any? = ob(PGAMES, k)
var can: Any? = kiyas(">=", baits(), ob(g, "bait"))
ata(fish, "st", "end")
pondMsg("")
playSystemBeep((if (dogru(ob(o, "win"))) "high" else "error"))
updateUI()
saveGame()
setHTML("pd-chip", ("" + yaz(svgI("fish")) + yaz(fmtN(ob(ob(GAME, "inventory"), "balik"))) + "<i></i>Yem " + yaz(ob(ob(GAME, "bait"), "n")) + "/" + yaz(BAIT_MAX)))
var e: Any? = cm(G_document, "getElementById", "pd-bot")
ata(e, "_h", null)
setHTML("pd-bot", ("<div class=\"pd-res " + (if (dogru(ob(o, "win"))) "win" else "") + "\">" + (if (dogru(ob(o, "pic"))) ("<div class=\"pd-pic\">" + yaz(ob(o, "pic")) + (if (dogru(ob(o, "tag"))) ("<i>" + yaz(ob(o, "tag")) + "</i>") else "") + "</div>") else "") + "<b>" + yaz(ob(o, "t")) + "</b><p>" + yaz(ob(o, "s")) + "</p><div class=\"pd-b\">" + (if (dogru(ob(o, "box"))) ("<button class=\"pc-b\" onclick=\"closeFish();findLetter(7)\">Kutuyu aç</button>") else ("<button class=\"pc-b soft\" onclick=\"pondHub()\">Oyunlar</button><button class=\"pc-b\" onclick=\"pondPlay('" + yaz(k) + "')\" " + (if (dogru(can)) "" else "disabled") + ">" + (if (dogru(can)) "Tekrar oyna" else ("" + yaz(ob(g, "bait")) + " yem lazım")) + "</button>")) + "</div></div>"))
return Yok
}
val pondEnd_f = Fn { a_ -> pondEnd(a_.al(0)) }

fun fishPic(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var f: Any? = a0_
var off: Any? = a1_
var k: Any? = art(ob(f, "n"), (if (dogru(off)) 1.0 else 0.0))
if (dogru(ob(FPIC, k))) {
return ob(FPIC, k)
}
var cv: Any? = cm(G_document, "createElement", "canvas")
ata(cv, "width", 300.0)
ata(cv, "height", 170.0)
var c: Any? = cm(cv, "getContext", "2d")
if (!dogru(c)) {
return ""
}
cm(c, "translate", 158.0, 86.0)
fishArt(c, f, (if (dogru(ob(f, "kg"))) 232.0 else 165.0), 0.6, (if (dogru(off)) "#b9ab95" else 0.0))
return ata(FPIC, k, ("<img alt=\"\" src=\"" + yaz(cm(cv, "toDataURL")) + "\">"))
}
val fishPic_f = Fn { a_ -> fishPic(a_.al(0), a_.al(1)) }

fun fishArt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var c: Any? = a0_
var f: Any? = a1_
var L: Any? = a2_
var ph: Any? = a3_
var sil: Any? = a4_
cm(c, "save")
ata(c, "lineJoin", ata(c, "lineCap", "round"))
if (dogru(ob(f, "tool"))) {
cm(c, "scale", (say(L) / 60.0), (say(L) / 60.0))
ata(c, "fillStyle", veya(sil) { "#6b4a30" })
cm(c, "beginPath")
cm(c, "moveTo", (-14.0), (-26.0))
cm(c, "lineTo", 8.0, (-26.0))
cm(c, "lineTo", 8.0, 2.0)
cm(c, "quadraticCurveTo", 26.0, 4.0, 27.0, 18.0)
cm(c, "lineTo", (-15.0), 18.0)
cm(c, "closePath")
cm(c, "fill")
if (!dogru(sil)) {
ata(c, "fillStyle", "#3f2a1b")
cm(c, "fillRect", (-16.0), 17.0, 44.0, 6.0)
ata(c, "fillStyle", "#8a6242")
cm(c, "fillRect", (-16.0), (-29.0), 26.0, 7.0)
}
return cm(c, "restore")
}
if ((dogru(ob(f, "box")) || dogru(ob(f, "chest")))) {
cm(c, "scale", (say(L) / 60.0), (say(L) / 60.0))
ata(c, "fillStyle", veya(sil) { "#8a5a30" })
cm(c, "fillRect", (-24.0), (-10.0), 48.0, 26.0)
ata(c, "fillStyle", veya(sil) { "#a8713f" })
cm(c, "beginPath")
cm(c, "moveTo", (-24.0), (-10.0))
cm(c, "quadraticCurveTo", (-22.0), (-26.0), 0.0, (-26.0))
cm(c, "quadraticCurveTo", 22.0, (-26.0), 24.0, (-10.0))
cm(c, "fill")
if (!dogru(sil)) {
ata(c, "fillStyle", "#f2c14a")
cm(c, "fillRect", (-26.0), (-12.0), 52.0, 4.0)
cm(c, "fillRect", (-5.0), (-13.0), 10.0, 12.0)
ata(c, "fillStyle", "#5a3a1c")
cm(c, "fillRect", (-1.5), (-9.0), 3.0, 5.0)
}
return cm(c, "restore")
}
var H: Any? = (say(L) * say(ob(f, "h")))
var w: Any? = ((kotlin.math.sin(say(ph)) * say(L)) * 0.07)
var dk: Any? = veya(sil) { shade(ob(f, "c"), (-0.3)) }
var fin: Any? = veya(veya(sil) { ob(f, "fin") }) { shade(ob(f, "c"), (-0.18)) }
var tl: Any? = (if (dogru(ob(f, "big"))) 1.5 else 1.0)
ata(c, "fillStyle", fin)
cm(c, "beginPath")
cm(c, "moveTo", ((-say(L)) * 0.3), (say(w) * 0.4))
cm(c, "quadraticCurveTo", ((-say(L)) * 0.42), art(((-say(H)) * 0.1), w), (((-say(L)) * 0.5) * (if (dogru(ob(f, "big"))) 1.12 else 1.0)), ((((-say(H)) * 0.5) * say(tl)) + (say(w) * 1.6)))
cm(c, "quadraticCurveTo", ((-say(L)) * 0.43), (say(w) * 1.4), (((-say(L)) * 0.5) * (if (dogru(ob(f, "big"))) 1.12 else 1.0)), (((say(H) * 0.5) * say(tl)) + (say(w) * 1.6)))
cm(c, "quadraticCurveTo", ((-say(L)) * 0.42), art((say(H) * 0.1), w), ((-say(L)) * 0.3), (say(w) * 0.4))
cm(c, "fill")
var back: Any? = (if ((say(ob(f, "h")) < 0.3)) (-0.22) else 0.04)
cm(c, "beginPath")
cm(c, "moveTo", (say(L) * say(art(back, 0.12))), ((-say(H)) * 0.42))
cm(c, "quadraticCurveTo", (say(L) * (say(back) - 0.04)), ((-say(H)) * 0.86), (say(L) * (say(back) - 0.2)), ((-say(H)) * 0.72))
cm(c, "lineTo", (say(L) * (say(back) - 0.18)), ((-say(H)) * 0.3))
cm(c, "fill")
cm(c, "beginPath")
cm(c, "moveTo", ((-say(L)) * 0.08), (say(H) * 0.36))
cm(c, "lineTo", ((-say(L)) * 0.2), (say(H) * 0.68))
cm(c, "lineTo", ((-say(L)) * 0.22), (say(H) * 0.22))
cm(c, "fill")
var body: Any? = Yok
body = Fn f577@{ a_ -> 
cm(c, "beginPath")
cm(c, "moveTo", (say(L) * 0.5), (say(H) * 0.04))
cm(c, "bezierCurveTo", (say(L) * 0.38), ((-say(H)) * 0.5), (say(L) * 0.1), ((-say(H)) * 0.62), ((-say(L)) * 0.1), ((-say(H)) * 0.4))
cm(c, "quadraticCurveTo", ((-say(L)) * 0.24), ((-say(H)) * 0.2), ((-say(L)) * 0.36), (((-say(H)) * 0.12) + (say(w) * 0.6)))
cm(c, "lineTo", ((-say(L)) * 0.36), ((say(H) * 0.12) + (say(w) * 0.6)))
cm(c, "quadraticCurveTo", ((-say(L)) * 0.22), (say(H) * 0.24), ((-say(L)) * 0.08), (say(H) * 0.38))
cm(c, "bezierCurveTo", (say(L) * 0.12), (say(H) * 0.6), (say(L) * 0.4), (say(H) * 0.46), (say(L) * 0.5), (say(H) * 0.04))
cm(c, "closePath")
Yok }
cal(body)
if (dogru(sil)) {
ata(c, "fillStyle", sil)
cm(c, "fill")
return cm(c, "restore")
}
var g: Any? = cm(c, "createLinearGradient", 0.0, ((-say(H)) * 0.55), 0.0, (say(H) * 0.55))
cm(g, "addColorStop", 0.0, shade(ob(f, "c"), (-0.3)))
cm(g, "addColorStop", 0.4, ob(f, "c"))
cm(g, "addColorStop", 0.72, shade(ob(f, "c"), 0.45))
cm(g, "addColorStop", 1.0, shade(ob(f, "c"), 0.7))
ata(c, "fillStyle", g)
cm(c, "fill")
cm(c, "save")
cal(body)
cm(c, "clip")
if (dogru(ob(f, "bars"))) {
ata(c, "strokeStyle", "rgba(40,60,25,.5)")
ata(c, "lineWidth", (say(L) * 0.035))
run {
var i: Any? = 0.0
d578@ while ((say(i) < 5.0)) {
cm(c, "beginPath")
cm(c, "moveTo", (say(L) * (0.2 - (say(i) * 0.1))), ((-say(H)) * 0.6))
cm(c, "lineTo", (say(L) * (0.18 - (say(i) * 0.1))), (say(H) * 0.12))
cm(c, "stroke")
i = say(i) + 1.0
}
}
}
if (dogru(ob(f, "dots"))) {
ata(c, "fillStyle", ob(f, "dots"))
run {
var i: Any? = 0.0
d579@ while ((say(i) < 15.0)) {
cm(c, "beginPath")
cm(c, "arc", (say(L) * (0.2 - ((((say(i) * 37.0) % 100.0) / 100.0) * 0.5))), (say(H) * ((-0.3) + ((((say(i) * 53.0) % 100.0) / 100.0) * 0.42))), ((say(L) * 0.012) + (((say(i) % 3.0) * say(L)) * 0.004)), 0.0, 7.0)
cm(c, "fill")
i = say(i) + 1.0
}
}
}
if ((!dogru(ob(f, "bars")) && !dogru(ob(f, "dots")))) {
ata(c, "strokeStyle", "rgba(0,0,0,.13)")
ata(c, "lineWidth", (say(L) * 0.008))
run {
var x: Any? = 0.0
d580@ while ((say(x) < 6.0)) {
run {
var y: Any? = 0.0
d581@ while ((say(y) < 4.0)) {
cm(c, "beginPath")
cm(c, "arc", (say(L) * (0.14 - (say(x) * 0.075))), (say(H) * (((-0.3) + (say(y) * 0.2)) + ((say(x) % 2.0) * 0.1))), (say(L) * 0.04), (-1.2), 1.2)
cm(c, "stroke")
y = say(y) + 1.0
}
}
x = say(x) + 1.0
}
}
}
cm(c, "restore")
ata(c, "strokeStyle", dk)
ata(c, "lineWidth", (say(L) * 0.012))
cm(c, "beginPath")
cm(c, "arc", (say(L) * 0.2), 0.0, (say(H) * 0.36), (-1.0), 1.0)
cm(c, "stroke")
ata(c, "fillStyle", fin)
cm(c, "save")
cm(c, "translate", (say(L) * 0.13), (say(H) * 0.14))
cm(c, "rotate", (0.5 + (kotlin.math.sin((say(ph) * 0.7)) * 0.25)))
cm(c, "beginPath")
cm(c, "ellipse", ((-say(L)) * 0.07), 0.0, (say(L) * 0.08), (say(H) * 0.13), 0.0, 0.0, 7.0)
cm(c, "fill")
cm(c, "restore")
if (dogru(ob(f, "whisk"))) {
ata(c, "strokeStyle", dk)
ata(c, "lineWidth", (say(L) * 0.012))
d582@ for (e582 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e582
cm(c, "beginPath")
cm(c, "moveTo", (say(L) * 0.46), (say(H) * 0.12))
cm(c, "quadraticCurveTo", (say(L) * 0.56), (say(H) * (0.25 + (say(s) * 0.2))), (say(L) * 0.6), (say(H) * (0.5 + (say(s) * 0.3))))
cm(c, "stroke")
}
}
var er: Any? = enb(1.6, enk((say(H) * 0.1), (say(L) * 0.04)))
ata(c, "fillStyle", "#fff")
cm(c, "beginPath")
cm(c, "arc", (say(L) * 0.33), ((-say(H)) * 0.1), (say(er) * 1.35), 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "#1b1b1b")
cm(c, "beginPath")
cm(c, "arc", (say(L) * 0.34), ((-say(H)) * 0.1), (say(er) * 0.85), 0.0, 7.0)
cm(c, "fill")
cm(c, "restore")
return Yok
}
val fishArt_f = Fn { a_ -> fishArt(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun sideFish(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok, a8_: Any? = Yok): Any? {
var c: Any? = a0_
var f: Any? = a1_
var x: Any? = a2_
var y: Any? = a3_
var L: Any? = a4_
var dir: Any? = a5_
var ph: Any? = a6_
var a: Any? = (if (a7_ === Yok) 1.0 else a7_)
var sil: Any? = a8_
cm(c, "save")
ata(c, "globalAlpha", a)
cm(c, "translate", x, y)
cm(c, "scale", dir, 1.0)
fishArt(c, f, L, ph, sil)
cm(c, "restore")
return Yok
}
val sideFish_f = Fn { a_ -> sideFish(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7), a_.al(8)) }

fun layer(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var name: Any? = a0_
var w: Any? = a1_
var h: Any? = a2_
var fn: Any? = a3_
if (dogru(ob(ob(PD, "bg"), name))) {
return ob(ob(PD, "bg"), name)
}
var cv: Any? = cm(G_document, "createElement", "canvas")
ata(cv, "width", kotlin.math.ceil((say(w) * say(ob(PD, "q")))))
ata(cv, "height", kotlin.math.ceil((say(h) * say(ob(PD, "q")))))
var c: Any? = cm(cv, "getContext", "2d")
cm(c, "scale", ob(PD, "q"), ob(PD, "q"))
cal(fn, c, w, h)
return ata(ob(PD, "bg"), name, cv)
}
val layer_f = Fn { a_ -> layer(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun skyArt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var c: Any? = a0_
var W: Any? = a1_
var S: Any? = a2_
var p: Any? = ob(SKY, seasonIdx())
var g: Any? = cm(c, "createLinearGradient", 0.0, 0.0, 0.0, S)
cm(g, "addColorStop", 0.0, ob(p, 0.0))
cm(g, "addColorStop", 1.0, ob(p, 1.0))
ata(c, "fillStyle", g)
cm(c, "fillRect", 0.0, 0.0, W, S)
ata(c, "fillStyle", "rgba(255,255,255,.85)")
d583@ for (e583 in yinele(diz(diz(0.2, 0.42, 17.0), diz(0.72, 0.3, 22.0)))) {
val p584: Any? = e583
var x: Any? = sira(p584, 0)
var y: Any? = sira(p584, 1)
var r: Any? = sira(p584, 2)
d585@ for (e585 in yinele(diz(diz((-1.2), 0.25, 0.7), diz(0.0, 0.0, 1.0), diz(1.1, 0.2, 0.75), diz(2.0, 0.35, 0.5)))) {
val p586: Any? = e585
var a: Any? = sira(p586, 0)
var b: Any? = sira(p586, 1)
var k: Any? = sira(p586, 2)
cm(c, "beginPath")
cm(c, "arc", ((say(W) * say(x)) + (say(a) * say(r))), ((say(S) * say(y)) + (say(b) * say(r))), (say(r) * say(k)), 0.0, 7.0)
cm(c, "fill")
}
}
var hill: Any? = Yok
hill = Fn f587@{ a_ -> 
var y: Any? = a_.al(0)
var a: Any? = a_.al(1)
var n: Any? = a_.al(2)
var o: Any? = a_.al(3)
var col: Any? = a_.al(4)
ata(c, "fillStyle", col)
cm(c, "beginPath")
cm(c, "moveTo", 0.0, S)
run {
var x: Any? = 0.0
d588@ while (kiyas("<=", x, W)) {
cm(c, "lineTo", x, art(y, (kotlin.math.sin(say(art((((say(x) / say(W)) * 6.2832) * say(n)), o))) * say(a))))
x = art(x, 4.0)
}
}
cm(c, "lineTo", W, S)
cm(c, "fill")
Yok }
cal(hill, (say(S) * 0.72), (say(S) * 0.07), 1.0, 1.0, shadeRgb(ob(p, 2.0), 0.45))
cal(hill, (say(S) * 0.83), (say(S) * 0.05), 2.0, 3.0, shadeRgb(ob(p, 2.0), 0.2))
run {
var i: Any? = 0.0
d589@ while ((say(i) < 17.0)) {
var x: Any? = ((say(art(i, 0.5)) / 17.0) * say(W))
var r: Any? = (12.0 + ((say(i) * 7.0) % 9.0))
ata(c, "fillStyle", shade((if (dogru((say(i) % 3.0))) ob(p, 2.0) else ob(p, 3.0)), (if (dogru((say(i) % 2.0))) (-0.12) else 0.0)))
if (es((say(i) % 4.0), 1.0)) {
cm(c, "beginPath")
cm(c, "moveTo", x, (say(S) - (say(r) * 3.6)))
cm(c, "lineTo", art(x, (say(r) * 0.85)), (say(S) - 6.0))
cm(c, "lineTo", (say(x) - (say(r) * 0.85)), (say(S) - 6.0))
cm(c, "fill")
} else {
cm(c, "fillRect", (say(x) - 1.5), (say(S) - say(r)), 3.0, r)
d590@ for (e590 in yinele(diz(diz((-0.5), (-1.1), 0.75), diz(0.5, (-1.05), 0.75), diz(0.0, (-1.6), 0.8)))) {
val p591: Any? = e590
var a: Any? = sira(p591, 0)
var b: Any? = sira(p591, 1)
var k: Any? = sira(p591, 2)
cm(c, "beginPath")
cm(c, "arc", art(x, (say(a) * say(r))), art(S, (say(b) * say(r))), (say(r) * say(k)), 0.0, 7.0)
cm(c, "fill")
}
}
i = say(i) + 1.0
}
}
ata(c, "fillStyle", ob(p, 3.0))
cm(c, "fillRect", 0.0, (say(S) - 9.0), W, 9.0)
ata(c, "fillStyle", "rgba(70,50,20,.35)")
cm(c, "fillRect", 0.0, (say(S) - 2.0), W, 2.0)
return Yok
}
val skyArt_f = Fn { a_ -> skyArt(a_.al(0), a_.al(1), a_.al(2)) }

fun shadeRgb(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var h: Any? = a0_
var k: Any? = a1_
return shade(h, k)
}
val shadeRgb_f = Fn { a_ -> shadeRgb(a_.al(0), a_.al(1)) }

fun waterArt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var c: Any? = a0_
var W: Any? = a1_
var h: Any? = a2_
var g: Any? = cm(c, "createLinearGradient", 0.0, 0.0, 0.0, h)
cm(g, "addColorStop", 0.0, "#54b8cf")
cm(g, "addColorStop", 0.35, "#2b8fb0")
cm(g, "addColorStop", 1.0, "#0f4a6b")
ata(c, "fillStyle", g)
cm(c, "fillRect", 0.0, 0.0, W, h)
ata(c, "fillStyle", "#0c3b52")
cm(c, "beginPath")
cm(c, "moveTo", 0.0, h)
run {
var x: Any? = 0.0
d592@ while (kiyas("<=", x, W)) {
cm(c, "lineTo", x, (((say(h) - 26.0) - (kotlin.math.sin((say(x) * 0.02)) * 10.0)) - (kotlin.math.sin((say(x) * 0.051)) * 6.0)))
x = art(x, 6.0)
}
}
cm(c, "lineTo", W, h)
cm(c, "fill")
run {
var i: Any? = 0.0
d593@ while ((say(i) < 12.0)) {
ata(c, "fillStyle", (if (dogru((say(i) % 2.0))) "#1c5670" else "#174a60"))
cm(c, "beginPath")
cm(c, "ellipse", ((say(i) * 83.0) % say(W)), ((say(h) - 20.0) - ((say(i) % 3.0) * 5.0)), (14.0 + ((say(i) % 4.0) * 6.0)), (9.0 + ((say(i) % 3.0) * 4.0)), 0.0, 0.0, 7.0)
cm(c, "fill")
i = say(i) + 1.0
}
}
return Yok
}
val waterArt_f = Fn { a_ -> waterArt(a_.al(0), a_.al(1), a_.al(2)) }

fun rays(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var c: Any? = a0_
var S: Any? = a1_
var h: Any? = a2_
cm(c, "save")
ata(c, "globalCompositeOperation", "lighter")
run {
var i: Any? = 0.0
d594@ while ((say(i) < 5.0)) {
var x: Any? = ((say(ob(PD, "W")) * (0.1 + (say(i) * 0.22))) + (kotlin.math.sin(say(art((say(ob(fish, "t")) * 0.3), i))) * 18.0))
var g: Any? = cm(c, "createLinearGradient", 0.0, S, 0.0, art(S, (say(h) * 0.7)))
cm(g, "addColorStop", 0.0, "rgba(190,240,255,.11)")
cm(g, "addColorStop", 1.0, "rgba(190,240,255,0)")
ata(c, "fillStyle", g)
cm(c, "beginPath")
cm(c, "moveTo", x, S)
cm(c, "lineTo", art(x, 26.0), S)
cm(c, "lineTo", (say(x) - 20.0), art(S, (say(h) * 0.7)))
cm(c, "lineTo", (say(x) - 90.0), art(S, (say(h) * 0.7)))
cm(c, "fill")
i = say(i) + 1.0
}
}
cm(c, "restore")
return Yok
}
val rays_f = Fn { a_ -> rays(a_.al(0), a_.al(1), a_.al(2)) }

fun weeds(a0_: Any? = Yok): Any? {
var c: Any? = a0_
val p595: Any? = PD
var W: Any? = ob(p595, "W")
var H: Any? = ob(p595, "H")
ata(c, "lineCap", "round")
run {
var i: Any? = 0.0
d596@ while ((say(i) < 11.0)) {
var x: Any? = (((say(i) * 97.0) + 20.0) % say(W))
var h: Any? = (40.0 + ((say(i) * 31.0) % 50.0))
ata(c, "strokeStyle", (if (dogru((say(i) % 2.0))) "#2f7d5c" else "#256a55"))
ata(c, "lineWidth", 5.0)
cm(c, "beginPath")
cm(c, "moveTo", x, (say(H) - 14.0))
cm(c, "bezierCurveTo", art(x, (kotlin.math.sin(say(art(ob(fish, "t"), i))) * 6.0)), ((say(H) - 14.0) - (say(h) * 0.4)), (say(x) - (kotlin.math.sin(say(art(ob(fish, "t"), i))) * 10.0)), ((say(H) - 14.0) - (say(h) * 0.7)), art(x, (kotlin.math.sin(say(art((say(ob(fish, "t")) * 1.1), i))) * 14.0)), ((say(H) - 14.0) - say(h)))
cm(c, "stroke")
i = say(i) + 1.0
}
}
return Yok
}
val weeds_f = Fn { a_ -> weeds(a_.al(0)) }

fun surf(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var S: Any? = a1_
val p597: Any? = PD
var W: Any? = ob(p597, "W")
var t: Any? = ob(fish, "t")
d598@ for (e598 in yinele(diz(diz(4.0, 0.022, "rgba(255,255,255,.35)", 0.0), diz(3.0, 0.035, "rgba(255,255,255,.18)", 9.0)))) {
val p599: Any? = e598
var a: Any? = sira(p599, 0)
var s: Any? = sira(p599, 1)
var col: Any? = sira(p599, 2)
var dy: Any? = sira(p599, 3)
ata(c, "strokeStyle", col)
ata(c, "lineWidth", (if (dogru(dy)) 2.0 else 3.0))
cm(c, "beginPath")
run {
var x: Any? = 0.0
d600@ while (kiyas("<=", x, W)) {
cm(c, "lineTo", x, art(art(S, dy), ((kotlin.math.sin(say(art(((say(x) * say(s)) + (say(t) * 1.7)), dy))) * say(a)) * 0.6)))
x = art(x, 8.0)
}
}
cm(c, "stroke")
}
return Yok
}
val surf_f = Fn { a_ -> surf(a_.al(0), a_.al(1)) }

fun sideScene(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var c: Any? = a0_
var S: Any? = a1_
var hud: Any? = a2_
val p601: Any? = PD
var W: Any? = ob(p601, "W")
var H: Any? = ob(p601, "H")
cm(c, "drawImage", layer(("sky" + yaz(S)), W, S, skyArt_f), 0.0, 0.0, W, S)
cm(c, "drawImage", layer(("wat" + yaz(S)), W, (say(H) - say(S)), waterArt_f), 0.0, S, W, (say(H) - say(S)))
rays(c, S, (say(H) - say(S)))
weeds(c)
return Yok
}
val sideScene_f = Fn { a_ -> sideScene(a_.al(0), a_.al(1), a_.al(2)) }

fun jetty(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var S: Any? = a1_
var w: Any? = (say(ob(PD, "W")) * 0.33)
var y: Any? = (say(S) - 24.0)
ata(c, "fillStyle", "#6e4a2b")
d602@ for (e602 in yinele(diz(16.0, (say(w) - 24.0)))) {
var x: Any? = e602
cm(c, "fillRect", x, y, 11.0, 90.0)
}
var m: Any? = ob(PD, "man")
var h: Any? = 176.0
if (dogru(m)) {
cm(c, "drawImage", m, ((say(w) * 0.52) - (say(h) / 2.0)), (say(y) - (say(h) * 0.955)), h, h)
}
ata(c, "fillStyle", "#b27c48")
cm(c, "fillRect", (-4.0), y, art(w, 4.0), 13.0)
ata(c, "fillStyle", "#8f5f34")
cm(c, "fillRect", (-4.0), art(y, 10.0), art(w, 4.0), 6.0)
ata(c, "strokeStyle", "rgba(70,40,15,.45)")
ata(c, "lineWidth", 1.5)
run {
var x: Any? = 18.0
d603@ while (kiyas("<", x, w)) {
cm(c, "beginPath")
cm(c, "moveTo", x, y)
cm(c, "lineTo", x, art(y, 11.0))
cm(c, "stroke")
x = art(x, 22.0)
}
}
return nes("x", ((say(w) * 0.52) + 26.0), "y", (say(y) - 72.0), "w", w)
}
val jetty_f = Fn { a_ -> jetty(a_.al(0), a_.al(1)) }

fun rod(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var c: Any? = a0_
var S: Any? = a1_
var bend: Any? = a2_
var tx: Any? = a3_
var ty: Any? = a4_
var j: Any? = jetty(c, S)
var ax: Any? = ob(j, "x")
var ay: Any? = ob(j, "y")
var ex: Any? = art(art(ax, 74.0), (say(bend) * 8.0))
var ey: Any? = ((say(ay) - 82.0) + (say(bend) * 46.0))
ata(c, "lineCap", "round")
ata(c, "strokeStyle", "#7a4a22")
ata(c, "lineWidth", 4.0)
cm(c, "beginPath")
cm(c, "moveTo", (say(ax) - 12.0), art(ay, 14.0))
cm(c, "quadraticCurveTo", art(ax, 28.0), (say(ay) - 50.0), ex, ey)
cm(c, "stroke")
ata(c, "strokeStyle", "#d9a25c")
ata(c, "lineWidth", 1.5)
cm(c, "stroke")
if ((!es(tx, Yok))) {
ata(c, "strokeStyle", "rgba(255,255,255,.9)")
ata(c, "lineWidth", 1.4)
cm(c, "beginPath")
cm(c, "moveTo", ex, ey)
cm(c, "quadraticCurveTo", (say(art(ex, tx)) / 2.0), ((say(art(ey, ty)) / 2.0) + ((1.0 - say(bend)) * 34.0)), tx, ty)
cm(c, "stroke")
}
return nes("x", ex, "y", ey)
}
val rod_f = Fn { a_ -> rod(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun bobber(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var c: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var r: Any? = (if (a3_ === Yok) 9.0 else a3_)
ata(c, "fillStyle", "#fff")
cm(c, "beginPath")
cm(c, "arc", x, y, r, 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "#e53935")
cm(c, "beginPath")
cm(c, "arc", x, y, r, Math.PI, 0.0)
cm(c, "fill")
ata(c, "strokeStyle", "rgba(0,0,0,.25)")
ata(c, "lineWidth", 1.0)
cm(c, "beginPath")
cm(c, "arc", x, y, r, 0.0, 7.0)
cm(c, "stroke")
ata(c, "fillStyle", "#e53935")
cm(c, "fillRect", (say(x) - 1.5), ((say(y) - say(r)) - 6.0), 3.0, 7.0)
return Yok
}
val bobber_f = Fn { a_ -> bobber(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun big(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? {
var c: Any? = a0_
var s: Any? = a1_
var x: Any? = a2_
var y: Any? = a3_
var sz: Any? = (if (a4_ === Yok) 26.0 else a4_)
var col: Any? = (if (a5_ === Yok) "#fff" else a5_)
var a: Any? = (if (a6_ === Yok) 1.0 else a6_)
cm(c, "save")
ata(c, "globalAlpha", a)
ata(c, "font", ("900 " + yaz(sz) + "px Nunito, sans-serif"))
ata(c, "textAlign", "center")
ata(c, "textBaseline", "middle")
ata(c, "lineJoin", "round")
ata(c, "lineWidth", (say(sz) * 0.24))
ata(c, "strokeStyle", "rgba(16,52,72,.85)")
cm(c, "strokeText", s, x, y)
ata(c, "fillStyle", col)
cm(c, "fillText", s, x, y)
cm(c, "restore")
return Yok
}
val big_f = Fn { a_ -> big(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun pop(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var s: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var col: Any? = a3_
var sz: Any? = a4_
cm(ob(PD, "tx"), "push", nes("s", s, "x", clamp(x, 60.0, (say(ob(PD, "W")) - 60.0)), "y", y, "t", 0.0, "col", col, "sz", sz))
return Yok
}
val pop_f = Fn { a_ -> pop(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun splash(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var n: Any? = (if (a2_ === Yok) 12.0 else a2_)
var v: Any? = (if (a3_ === Yok) 150.0 else a3_)
run {
var i: Any? = 0.0
d604@ while (kiyas("<", i, n)) {
cm(ob(PD, "P"), "push", nes("x", x, "y", y, "vx", (say(rnd((-0.6), 0.6)) * say(v)), "vy", ((-say(rnd(0.4, 1.2))) * say(v)), "r", rnd(1.5, 4.0), "t", 0.0, "g", 420.0, "l", 0.7))
i = say(i) + 1.0
}
}
cm(ob(PD, "P"), "push", nes("x", x, "y", y, "ring", 1.0, "t", 0.0, "l", 0.8))
return Yok
}
val splash_f = Fn { a_ -> splash(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun bubbles(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var n: Any? = (if (a2_ === Yok) 3.0 else a2_)
run {
var i: Any? = 0.0
d605@ while (kiyas("<", i, n)) {
cm(ob(PD, "P"), "push", nes("x", art(x, rnd((-8.0), 8.0)), "y", y, "vx", rnd((-8.0), 8.0), "vy", (-say(rnd(30.0, 70.0))), "r", rnd(1.5, 4.0), "t", 0.0, "g", 0.0, "l", 1.0, "b", 1.0))
i = say(i) + 1.0
}
}
return Yok
}
val bubbles_f = Fn { a_ -> bubbles(a_.al(0), a_.al(1), a_.al(2)) }

fun fxStep(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
d606@ for (e606 in yinele(ob(PD, "P"))) {
var p: Any? = e606
ata(p, "t", art(ob(p, "t"), dt))
if (!dogru(ob(p, "ring"))) {
ata(p, "x", art(ob(p, "x"), (say(ob(p, "vx")) * say(dt))))
ata(p, "y", art(ob(p, "y"), (say(ob(p, "vy")) * say(dt))))
ata(p, "vy", art(ob(p, "vy"), (say(ob(p, "g")) * say(dt))))
}
}
ata(PD, "P", cm(cm(ob(PD, "P"), "filter", Fn f607@{ a_ -> 
var p: Any? = a_.al(0)
return@f607 kiyas("<", ob(p, "t"), ob(p, "l"))
Yok }), "slice", (-140.0)))
d608@ for (e608 in yinele(ob(PD, "tx"))) {
var t: Any? = e608
ata(t, "t", art(ob(t, "t"), dt))
ata(t, "y", say(ob(t, "y")) - ((say(dt) * 34.0)))
}
ata(PD, "tx", cm(ob(PD, "tx"), "filter", Fn f609@{ a_ -> 
var t: Any? = a_.al(0)
return@f609 (say(ob(t, "t")) < 1.1)
Yok }))
return Yok
}
val fxStep_f = Fn { a_ -> fxStep(a_.al(0)) }

fun fxDraw(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var flat: Any? = (if (a1_ === Yok) 0.32 else a1_)
d610@ for (e610 in yinele(ob(PD, "P"))) {
var p: Any? = e610
var a: Any? = (1.0 - (say(ob(p, "t")) / say(ob(p, "l"))))
if (dogru(ob(p, "ring"))) {
ata(c, "strokeStyle", ("rgba(255,255,255," + yaz((say(a) * 0.8)) + ")"))
ata(c, "lineWidth", 2.5)
cm(c, "beginPath")
cm(c, "ellipse", ob(p, "x"), ob(p, "y"), (8.0 + (say(ob(p, "t")) * 60.0)), ((8.0 + (say(ob(p, "t")) * 60.0)) * say(flat)), 0.0, 0.0, 7.0)
cm(c, "stroke")
} else {
ata(c, "globalAlpha", a)
cm(c, "beginPath")
cm(c, "arc", ob(p, "x"), ob(p, "y"), ob(p, "r"), 0.0, 7.0)
if (dogru(ob(p, "b"))) {
ata(c, "strokeStyle", "#d8f5ff")
ata(c, "lineWidth", 1.3)
cm(c, "stroke")
} else {
ata(c, "fillStyle", "#e6f8ff")
cm(c, "fill")
}
ata(c, "globalAlpha", 1.0)
}
}
d611@ for (e611 in yinele(ob(PD, "tx"))) {
var t: Any? = e611
big(c, ob(t, "s"), ob(t, "x"), ob(t, "y"), veya(ob(t, "sz")) { 24.0 }, veya(ob(t, "col")) { "#fff" }, clamp(((1.1 - say(ob(t, "t"))) * 3.0), 0.0, 1.0))
}
return Yok
}
val fxDraw_f = Fn { a_ -> fxDraw(a_.al(0), a_.al(1)) }

fun gauge(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok): Any? {
var c: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
var w: Any? = a3_
var h: Any? = a4_
var v: Any? = a5_
var col: Any? = a6_
var label: Any? = a7_
ata(c, "fillStyle", "rgba(10,40,58,.72)")
cm(c, "beginPath")
cm(c, "roundRect", (say(x) - 5.0), (say(y) - 5.0), art(w, 10.0), art(h, 10.0), ((say(h) / 2.0) + 5.0))
cm(c, "fill")
ata(c, "fillStyle", "rgba(255,255,255,.2)")
cm(c, "beginPath")
cm(c, "roundRect", x, y, w, h, (say(h) / 2.0))
cm(c, "fill")
if ((say(v) > 0.01)) {
ata(c, "fillStyle", col)
cm(c, "beginPath")
cm(c, "roundRect", x, y, enb(say(h), (say(w) * say(clamp(v, 0.0, 1.0)))), h, (say(h) / 2.0))
cm(c, "fill")
}
if (dogru(label)) {
big(c, label, art(x, (say(w) / 2.0)), (say(y) - 19.0), 15.0)
}
return Yok
}
val gauge_f = Fn { a_ -> gauge(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7)) }

fun pondStep(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
if (!dogru(fish)) {
return Yok
}
ata(fish, "t", art(ob(fish, "t"), dt))
fxStep(dt)
cm(veya(ob(PGO, ob(fish, "k"))) { ob(PGO, "hub") }, "step", dt)
return Yok
}
val pondStep_f = Fn { a_ -> pondStep(a_.al(0)) }

fun pondDraw(): Any? {
if (!dogru(fish)) {
return Yok
}
var c: Any? = ob(PD, "c")
cm(c, "setTransform", ob(PD, "q"), 0.0, 0.0, ob(PD, "q"), 0.0, 0.0)
cm(ob(PGO, ob(fish, "k")), "draw", c)
return Yok
}
val pondDraw_f = Fn { a_ -> pondDraw() }

fun pondDown(): Any? {
if ((dogru(fish) && dogru(ob(ob(PGO, ob(fish, "k")), "down")))) {
cm(ob(PGO, ob(fish, "k")), "down", ob(ob(PD, "inp"), "x"), ob(ob(PD, "inp"), "y"))
}
return Yok
}
val pondDown_f = Fn { a_ -> pondDown() }

fun pondUp(): Any? {
if ((dogru(fish) && dogru(ob(ob(PGO, ob(fish, "k")), "up")))) {
cm(ob(PGO, ob(fish, "k")), "up")
}
return Yok
}
val pondUp_f = Fn { a_ -> pondUp() }

fun busyTutorial(): Any? {
return ((kiyas("<", ob(GAME, "guide"), G_JOBS) || ((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0))) || (es(ob(GAME, "tutorialStep"), 0.0) && es(ob(GAME, "fixedQuestIndex"), 0.0)))
}
val busyTutorial_f = Fn { a_ -> busyTutorial() }

fun renderEvents(): Any? {
var now: Any? = simdi()
var L: Any? = diz()
var v: Any? = ob(GAME, "visit")
var m: Any? = Yok
m = Fn f727@{ a_ -> 
var ms: Any? = a_.al(0)
return@f727 mmssT(ms)
Yok }
if ((dogru(v) && dogru(ob(v, "who")))) {
cm(L, "push", ("<button onclick=\"World.look('visit');openVisit()\"><img alt=\"\" src=\"" + yaz(face(ob(v, "who"))) + "\"><span>" + yaz(ob(ob(FRIENDS_DB, ob(v, "who")), "name")) + "<small>" + yaz(cal(m, (say(ob(v, "until")) - say(now)))) + "</small></span></button>"))
}
if (dogru(festOn())) {
var r: Any? = Yok
r = art(cm(festRows(), "findIndex", Fn f728@{ a_ -> 
var x: Any? = a_.al(0)
return@f728 ob(x, 2.0)
Yok }), 1.0)
cm(L, "push", ("<button class=\"fe\" onclick=\"showFest()\">" + yaz(svgI("trophy")) + "<span>" + yaz(ob(ob(FESTS, ob(ob(GAME, "fest"), "kind")), "name")) + "<small>" + yaz(r) + ". sıra, " + yaz(cal(m, (say(ob(ob(GAME, "fest"), "end")) - say(now)))) + "</small></span></button>"))
}
var c: Any? = cm(G_World, "crowCount")
if (dogru(c)) {
cm(L, "push", ("<button class=\"cr\" onclick=\"World.look('crow')\">" + yaz(svgI("crow")) + "<span>" + yaz(c) + " karga<small>Kovala</small></span></button>"))
}
if (dogru(cm(ob(GAME, "obstacles"), "some", Fn f729@{ a_ -> 
var o: Any? = a_.al(0)
return@f729 (es(ob(o, "t"), "hazine") && !dogru(ob(o, "end")))
Yok }))) {
cm(L, "push", ("<button onclick=\"World.look('hazine')\">" + yaz(svgI("chest")) + "<span>Hazine<small>Kazmaya git</small></span></button>"))
}
var q: Any? = ob(GAME, "truck")
if ((dogru(q) && dogru(ob(q, "on")))) {
cm(L, "push", ("<button onclick=\"World.openObj('truck')\">" + yaz(svgI("truck")) + "<span>Kamyon<small>" + yaz(cal(m, (say(ob(q, "until")) - say(now)))) + "</small></span></button>"))
}
if ((dogru(finaleReady()) && !dogru(ob(ob(GAME, "flags"), "storyDone")))) {
cm(L, "push", ("<button class=\"fe\" onclick=\"switchView('dost')\">" + yaz(svgI("crown")) + "<span>Büyük Şenlik<small>Hazır</small></span></button>"))
}
if (!dogru(uiPressed)) {
setHTML("events", cm(L, "join", ""))
}
return Yok
}
val renderEvents_f = Fn { a_ -> renderEvents() }

fun mmssT(a0_: Any? = Yok): Any? {
var ms: Any? = a0_
var s: Any? = enb(0.0, kotlin.math.ceil((say(ms) / 1000.0)))
return ((yaz(kotlin.math.floor((say(s) / 60.0))) + ":") + yaz(cm(("0" + yaz((say(s) % 60.0))), "slice", (-2.0))))
}
val mmssT_f = Fn { a_ -> mmssT(a_.al(0)) }

fun v8Init(): Any? {
ata(GAME, "seeds", genel("Object.assign", nes("dag", 0.0, "beyaz", 0.0, "altin", 0.0), ob(GAME, "seeds")))
ata(GAME, "hearts", veya(ob(GAME, "hearts")) { nes() })
d730@ for (e730 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e730
sil(ob(ob(GAME, "producers"), id), "left")
sil(ob(ob(GAME, "producers"), id), "hold")
}
d731@ for (e731 in yinele(diz("dag", "beyaz", "altin", "balik", "tavuk"))) {
var k: Any? = e731
ata(ob(GAME, "inventory"), k, veya(ob(ob(GAME, "inventory"), k)) { 0.0 })
}
ata(GAME, "stats", genel("Object.assign", nes("visits", 0.0, "fests", 0.0, "crows", 0.0, "fish", 0.0, "feeds", 0.0, "k_dag", 0.0, "k_beyaz", 0.0, "k_altin", 0.0), ob(GAME, "stats")))
return Yok
}
val v8Init_f = Fn { a_ -> v8Init() }

fun v8Tick(): Any? {
visitTick()
festTick()
crowTick()
henTick()
renderEvents()
renderSeedChip()
if ((dogru(viewOpen("dost")) && !dogru(uiPressed))) {
renderFriends()
}
return Yok
}
val v8Tick_f = Fn { a_ -> v8Tick() }

fun isMet(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return ((kiyas(">=", ob(GAME, "areaLvl"), ob(FRIEND_LVL, k)) && (es(k, "cemile") || kiyas(">=", ob(GAME, "introLvl"), ob(FRIEND_LVL, k)))) || (bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0) > 0.0))
}
val isMet_f = Fn { a_ -> isMet(a_.al(0)) }

fun heartReqs(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0)
return (if (((say(h) < 1.0) || (say(h) > 4.0))) diz() else cm(ob(HEART_REQ, k), (say(h) - 1.0)))
}
val heartReqs_f = Fn { a_ -> heartReqs(a_.al(0)) }

fun reqDone(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return cm(heartReqs(k), "every", Fn f766@{ a_ -> 
var q: Any? = a_.al(0)
return@f766 kiyas(">=", ob(q, "v"), ob(q, "n"))
Yok })
}
val reqDone_f = Fn { a_ -> reqDone(a_.al(0)) }

fun landNeed(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return kotlin.math.floor((420000.0 * us(((say(n) - 5.0) / 95.0), 2.0)))
}
val landNeed_f = Fn { a_ -> landNeed(a_.al(0)) }

fun newsHTML(a0_: Any? = Yok): Any? {
var l: Any? = a0_
var t: Any? = ob(UNLOCKS, l)
if (!dogru(t)) {
return ""
}
return cm(cm(cm(t, "split", Duzen(", | ve ", "")), "map", Fn f776@{ a_ -> 
var p: Any? = a_.al(0)
var k: Any? = Yok
k = ob(veya(cm(NEWS_IC, "find", Fn f777@{ a_ -> 
var q: Any? = a_.al(0)
return@f777 cm(cm(p, "toLocaleLowerCase", "tr-TR"), "includes", cm(ob(q, 0.0), "toLocaleLowerCase", "tr-TR"))
Yok })) { diz(0.0, "star") }, 1.0)
var im: Any? = (if (es(ob(k, 0.0), "@")) ("<img alt=\"\" src=\"" + yaz(veya(ob(NFACE, k)) { ata(NFACE, k, cm(G_World, "face", cm(k, "slice", 1.0))) }) + "\">") else (if (es(ob(k, 0.0), "#")) thumb(cm(k, "slice", 1.0)) else svgI(k)))
return@f776 ("<div><span>" + yaz(im) + "</span><b>" + yaz(art(cm(ob(p, 0.0), "toLocaleUpperCase", "tr-TR"), cm(p, "slice", 1.0))) + "</b></div>")
Yok }), "join", "")
}
val newsHTML_f = Fn { a_ -> newsHTML(a_.al(0)) }

fun xpBar(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
return ("<div class=\"lv-x\"><i><s style=\"width:" + yaz(cm(enb(3.0, enk(100.0, (((say(ob(GAME, "xp")) - say(a)) / (say(b) - say(a))) * 100.0))), "toFixed", 1.0)) + "%\"></s></i><div><span>" + yaz(svgI("star")) + "<b>" + yaz(cm(ob(GAME, "xp"), "toLocaleString", "tr-TR")) + "</b> / " + yaz(cm(b, "toLocaleString", "tr-TR")) + "</span><em>" + yaz(cm(enb(0.0, (say(b) - say(ob(GAME, "xp")))), "toLocaleString", "tr-TR")) + " XP kaldı</em></div></div>")
}
val xpBar_f = Fn { a_ -> xpBar(a_.al(0), a_.al(1)) }

fun miniMap(a0_: Any? = Yok): Any? {
var l: Any? = a0_
var r: Any? = Yok
r = Fn f778@{ a_ -> 
var a: Any? = a_.al(0)
var c: Any? = a_.al(1)
return@f778 ("<rect x=\"" + yaz(ob(a, 0.0)) + "\" y=\"" + yaz(ob(a, 1.0)) + "\" width=\"" + yaz((say(ob(a, 2.0)) - say(ob(a, 0.0)))) + "\" height=\"" + yaz((say(ob(a, 3.0)) - say(ob(a, 1.0)))) + "\" rx=\"1.500\" " + yaz(c) + "/>")
Yok }
var n: Any? = ob(FARM_AREAS, l)
var h: Any? = "<rect width=\"32\" height=\"32\" rx=\"3\" fill=\"#3f7d3a\"/>"
run {
var i: Any? = 0.0
d779@ while ((say(i) < 46.0)) {
h = art(h, ("<circle cx=\"" + yaz((((say(i) * 7.3) + (say(i) % 5.0)) % 32.0)) + "\" cy=\"" + yaz(((say(i) * 11.7) % 32.0)) + "\" r=\"" + yaz((1.0 + ((say(i) % 3.0) * 0.3))) + "\" fill=\"" + (if (dogru((say(i) % 2.0))) "#35702f" else "#4c8d43") + "\"/>"))
i = say(i) + 1.0
}
}
if (dogru(n)) {
h = art(h, cal(r, ob(n, "alan"), "fill=\"#a9d977\" fill-opacity=\".55\" stroke=\"#fff3b0\" stroke-width=\".5\" stroke-dasharray=\"1.300 1\""))
}
h = art(h, cal(r, ob(ob(FARM_AREAS, (say(l) - 1.0)), "alan"), "fill=\"#9fd069\" stroke=\"#fff\" stroke-width=\".5\""))
d780@ for (e780 in yinele(ob(GAME, "farm"))) {
var t: Any? = e780
if ((!es(ob(t, "cx"), Yok))) {
h = art(h, ("<rect x=\"" + yaz(art(ob(t, "cx"), 0.08)) + "\" y=\"" + yaz(art(ob(t, "cz"), 0.08)) + "\" width=\".84\" height=\".84\" rx=\".15\" fill=\"#7a4a2a\"/>"))
}
}
d781@ for (e781 in yinele(cm(G_World, "spots"))) {
val p782: Any? = e781
var x: Any? = sira(p782, 0)
var z: Any? = sira(p782, 1)
var c: Any? = sira(p782, 2)
h = art(h, ("<rect x=\"" + yaz((say(x) - 1.3)) + "\" y=\"" + yaz((say(z) - 1.2)) + "\" width=\"2.600\" height=\"2.400\" rx=\".5\" fill=\"" + yaz(c) + "\" stroke=\"#fff\" stroke-width=\".25\"/>"))
}
return ("<svg class=\"lv-map\" viewBox=\"0 0 32 32\" role=\"img\" aria-label=\"Çiftliğin haritası\">" + yaz(h) + "</svg>")
}
val miniMap_f = Fn { a_ -> miniMap(a_.al(0)) }
