// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun festWeigh(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var kind: Any? = a0_
var el: Any? = a1_
var g: Any? = yuvarla(((17.0 + (40.0 * us(rastgele(), 2.4))) + (if (dogru(kind)) (3.0 + (rastgele() * 4.0)) else 0.0)))
var b: Any? = veya(ob(ob(ob(GAME, "book"), "berry"), veya(kind) { "cilek" })) { ata(ob(ob(GAME, "book"), "berry"), veya(kind) { "cilek" }, nes("n", 0.0, "g", 0.0)) }
var f: Any? = ob(GAME, "fest")
arttir(b, "n", 1.0, false)
if (kiyas(">", g, ob(b, "g"))) {
ata(b, "g", g)
}
if (((dogru(festOn()) && es(ob(ob(FESTS, ob(f, "kind")), "act"), "iri")) && kiyas(">", g, ob(f, "score")))) {
ata(f, "score", g)
floatAt(el, (yaz(g) + " gram"))
}
return Yok
}
val festWeigh_f = Fn { a_ -> festWeigh(a_.al(0), a_.al(1)) }

fun festRows(a0_: Any? = Yok): Any? {
var now: Any? = (if (a0_ === Yok) simdi() else a0_)
var f: Any? = ob(GAME, "fest")
var p: Any? = enk(1.0, ((say(now) - say(ob(f, "start"))) / (say(ob(f, "end")) - say(ob(f, "start")))))
return cm(diz(diz("Sen", ob(f, "score"), 1.0), Yay(cm(ob(f, "riv"), "map", Fn f371@{ a_ -> 
val p372: Any? = a_.al(0)
var n: Any? = sira(p372, 0)
var g: Any? = sira(p372, 1)
var i: Any? = a_.al(1)
return@f371 diz(n, yuvarla((if (es(ob(ob(FESTS, ob(f, "kind")), "act"), "iri")) (say(g) * enk(1.0, (0.55 + (say(p) * 0.6)))) else (say(g) * say(p)))), 0.0)
Yok }))), "sort", Fn f373@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f373 veya((say(ob(b, 1.0)) - say(ob(a, 1.0)))) { (say(ob(b, 2.0)) - say(ob(a, 2.0))) }
Yok })
}
val festRows_f = Fn { a_ -> festRows(a_.al(0)) }

fun festTable(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var rows: Any? = a0_
var unit: Any? = a1_
return ("<div class=\"rank\">" + yaz(cm(cm(rows, "map", Fn f374@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f374 ("<div class=\"" + (if (dogru(ob(r, 2.0))) "me" else "") + "\"><b>" + yaz(art(i, 1.0)) + "</b><span>" + yaz(ob(r, 0.0)) + "</span><em>" + yaz(cm(ob(r, 1.0), "toLocaleString", "tr-TR")) + " " + yaz(unit) + "</em></div>")
Yok }), "join", "")) + "</div>")
}
val festTable_f = Fn { a_ -> festTable(a_.al(0), a_.al(1)) }

fun showFest(): Any? {
playSystemBeep("click")
var f: Any? = ob(GAME, "fest")
if (!dogru(festOn())) {
return Yok
}
var D: Any? = ob(FESTS, ob(f, "kind"))
showModal(ob(D, "name"), ("<p>" + yaz(ob(D, "txt")) + "</p>" + yaz(festTable(festRows(), ob(D, "unit"))) + "<p>Kalan süre: <b>" + yaz(sureYaz((say(ob(f, "end")) - simdi()))) + "</b></p>"))
return Yok
}
val showFest_f = Fn { a_ -> showFest() }

fun festEnd(): Any? {
var f: Any? = ob(GAME, "fest")
ata(f, "done", true)
var D: Any? = ob(FESTS, ob(f, "kind"))
if (!dogru(ob(f, "score"))) {
toast(("<b>" + yaz(ob(D, "name")) + " bitti</b>Bu sefer katılmadın"))
return saveGame()
}
var rows: Any? = festRows(ob(f, "end"))
var r: Any? = Yok
r = cm(rows, "findIndex", Fn f375@{ a_ -> 
var x: Any? = a_.al(0)
return@f375 ob(x, 2.0)
Yok })
var gold: Any? = (yuvarla(((say(marketBase()) * say(ob(diz(40.0, 20.0, 10.0, 4.0), r))) / 10.0)) * 10.0)
var ex: Any? = ""
run {
var b: Any? = veya(ob(ob(ob(GAME, "book"), "fest"), ob(f, "kind"))) { ata(ob(ob(GAME, "book"), "fest"), ob(f, "kind"), nes("w", 0.0, "best", 0.0)) }
if (es(r, 0.0)) {
arttir(b, "w", 1.0, false)
}
if (kiyas(">", ob(f, "score"), ob(b, "best"))) {
ata(b, "best", ob(f, "score"))
}
}
if (es(r, 0.0)) {
arttir(ob(GAME, "stats"), "fests", 1.0, false)
var k: Any? = (if (dogru(kindOpen("beyaz"))) "beyaz" else "dag")
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), 10.0))
ex = (" ve 10 " + yaz(ob(ob(KINDS, k), "name")) + " tohumu")
}
addMoney(gold)
addXP(yuvarla((say(gold) / 4.0)))
saveGame()
whenFree(Fn f376@{ a_ -> 
playSystemBeep("high")
if (es(r, 0.0)) {
cm(G_World, "confetti")
}
showModal((if (es(r, 0.0)) "Şenliği Kazandın" else ("Şenlikte " + yaz(art(r, 1.0)) + ". oldun")), (yaz(festTable(rows, ob(D, "unit"))) + ("<p>Ödülün: <b>" + yaz(cm(gold, "toLocaleString", "tr-TR")) + " altın</b>" + yaz(ex) + "</p>")))
Yok })
return Yok
}
val festEnd_f = Fn { a_ -> festEnd() }

fun crowTick(): Any? {
var now: Any? = simdi()
if ((((dogru(busyTutorial()) || (say(ob(GAME, "areaLvl")) < 3.0)) || es(seasonIdx(), 3.0)) || dogru(ob(G_World, "placing")))) {
return Yok
}
if (!dogru(ob(GAME, "crowNext"))) {
ata(GAME, "crowNext", art(now, 120000.0))
}
if (kiyas("<", now, ob(GAME, "crowNext"))) {
return Yok
}
var n: Any? = cm(G_World, "crows", enk(6.0, (2.0 + kotlin.math.floor((say(ob(GAME, "totalCells")) / 12.0)))))
ata(GAME, "crowNext", art(now, (if (dogru(n)) (200000.0 + (rastgele() * 140000.0)) else 20000.0)))
if (dogru(n)) {
toast("<b>Kargalar geldi</b>Dokunup kovala, yoksa olgun çilekleri yerler")
caw()
}
return Yok
}
val crowTick_f = Fn { a_ -> crowTick() }

fun crowAte(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var t: Any? = ob(ob(GAME, "farm"), i)
if ((!dogru(t) || (!es(ob(t, "state"), 4.0)))) {
return Yok
}
helperMode = true
setTileState(i, 2.0)
helperMode = false
floatAt(cm(G_World, "cell", i), "Karga yedi")
updateUI()
return Yok
}
val crowAte_f = Fn { a_ -> crowAte(a_.al(0)) }

fun crowGone(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var by: Any? = a0_
var el: Any? = a1_
arttir(ob(GAME, "stats"), "crows", 1.0, false)
var x: Any? = art(4.0, ob(GAME, "areaLvl"))
if (es(by, "sen")) {
addXP(x)
floatAt(el, ("+" + yaz(x) + " XP"))
} else {
floatAt(el, "Kedi kovaladı")
}
caw()
updateUI()
return Yok
}
val crowGone_f = Fn { a_ -> crowGone(a_.al(0), a_.al(1)) }

fun caw(): Any? = Ekran.cagir("caw")
val caw_f = Fn { a_ -> caw() }

fun isFed(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (say(veya(ob(it, "fed")) { 0.0 }) > simdi())
}
val isFed_f = Fn { a_ -> isFed(a_.al(0)) }

fun coops(): Any? {
return cm(ob(GAME, "items"), "filter", Fn f377@{ a_ -> 
var i: Any? = a_.al(0)
return@f377 es(ob(i, "t"), "kumes")
Yok })
}
val coops_f = Fn { a_ -> coops() }

fun henGrow(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var now: Any? = simdi()
var end: Any? = enk(say(now), say(veya(ob(it, "fed")) { 0.0 }))
var from: Any? = veya(ob(it, "ht")) { now }
ata(it, "ht", now)
if (es(ob(it, "hs"), Yok)) {
ata(it, "hs", 0.0)
ata(it, "hg", 0.0)
}
if (kiyas(">=", ob(it, "hs"), HEN_MAX)) {
ata(it, "hg", 0.0)
return Yok
}
if (kiyas(">", end, from)) {
ata(it, "hg", art(ob(it, "hg"), (say(end) - say(from))))
}
d378@ while ((kiyas(">=", ob(it, "hg"), HEN_MS) && kiyas("<", ob(it, "hs"), HEN_MAX))) {
ata(it, "hg", say(ob(it, "hg")) - (say(HEN_MS)))
arttir(it, "hs", 1.0, false)
}
return Yok
}
val henGrow_f = Fn { a_ -> henGrow(a_.al(0)) }

fun henTake(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var el: Any? = a1_
if ((!dogru(it) || !(say(ob(it, "hs")) > 0.0))) {
return Yok
}
var n: Any? = ob(it, "hs")
ata(it, "hs", 0.0)
ata(ob(GAME, "inventory"), "tavuk", art(veya(ob(ob(GAME, "inventory"), "tavuk")) { 0.0 }, n))
playSystemBeep("coin")
run {
var i: Any? = 0.0
d379@ while (kiyas("<", i, n)) {
val i_d379: Any? = i
sonra(Fn f380@{ a_ -> 
return@f380 flyBerry(el, "tavuk")
Yok }, (say(i_d379) * 80.0))
i = say(i) + 1.0
}
}
floatAt(el, ("+" + yaz(n) + " tavuk"))
updateUI()
saveGame()
renderFarmShop()
return Yok
}
val henTake_f = Fn { a_ -> henTake(a_.al(0), a_.al(1)) }

fun henLeft(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if ((dogru(isFed(it)) && kiyas("<", ob(it, "hs"), HEN_MAX))) (say(HEN_MS) - say(veya(ob(it, "hg")) { 0.0 })) else 0.0)
}
val henLeft_f = Fn { a_ -> henLeft(a_.al(0)) }

fun feedItem(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var at: Any? = a1_
var now: Any? = simdi()
if ((dogru(isFed(it)) && ((say(ob(it, "fed")) - say(now)) > (say(FED_MS) * 2.0)))) {
playSystemBeep("click")
return floatAt(at, "Karnı tok")
}
if (!(say(ob(ob(GAME, "inventory"), "balik")) > 0.0)) {
playSystemBeep("error")
return floatAt(at, (if (dogru(countItem("golet"))) "Balık lazım, gölete git" else "Balık lazım"))
}
if (es(ob(it, "t"), "kumes")) {
henGrow(it)
}
arttir(ob(GAME, "inventory"), "balik", -1.0, false)
ata(it, "fed", art(enb(say(now), say(veya(ob(it, "fed")) { 0.0 })), FED_MS))
arttir(ob(GAME, "stats"), "feeds", 1.0, false)
raceHit("hayvan")
playSystemBeep("coin")
floatAt(at, (if (es(ob(it, "t"), "kedievi")) "Miyav, teşekkürler" else "Gıt gıt, afiyetle"))
updateUI()
saveGame()
return Yok
}
val feedItem_f = Fn { a_ -> feedItem(a_.al(0), a_.al(1)) }

fun henTick(): Any? {
var now: Any? = simdi()
cm(coops(), "forEach", henGrow_f)
if (kiyas("<", now, henT)) {
return Yok
}
henT = art(now, 12000.0)
d381@ for (e381 in yinele(ob(GAME, "items"))) {
var it: Any? = e381
if ((es(ob(it, "t"), "kumes") && dogru(isFed(it)))) {
var i: Any? = Yok
i = cm(ob(GAME, "farm"), "findIndex", Fn f382@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f382 ve(es(ob(t, "state"), 1.0)) { cm(G_World, "inRange", it, i) }
Yok })
if ((say(i) < 0.0)) {
continue@d381
}
cm(G_World, "henTo", it, i)
sonra(Fn f383@{ a_ -> 
if ((dogru(ob(ob(GAME, "farm"), i)) && es(ob(ob(ob(GAME, "farm"), i), "state"), 1.0))) {
helperDo("temizlikci", i)
floatAt(cm(G_World, "cell", i), "Tavuk temizledi")
}
Yok }, 2600.0)
}
}
return Yok
}
val henTick_f = Fn { a_ -> henTick() }

fun baitMs(): Any? {
return (if (dogru(perkOn("nuri"))) 45000.0 else 90000.0)
}
val baitMs_f = Fn { a_ -> baitMs() }

fun baits(): Any? {
var b: Any? = veya(ob(GAME, "bait")) { ata(GAME, "bait", nes("n", BAIT_MAX, "t", simdi())) }
var now: Any? = simdi()
var g: Any? = kotlin.math.floor(((say(now) - say(ob(b, "t"))) / say(baitMs())))
if ((say(g) > 0.0)) {
ata(b, "n", enk(say(BAIT_MAX), say(art(ob(b, "n"), g))))
ata(b, "t", art(ob(b, "t"), (say(g) * say(baitMs()))))
}
if (kiyas(">=", ob(b, "n"), BAIT_MAX)) {
ata(b, "t", now)
}
return ob(b, "n")
}
val baits_f = Fn { a_ -> baits() }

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
var n: Any? = tamSayi(cm(h, "slice", 1.0))
var t: Any? = (if ((say(k) < 0.0)) 0.0 else 255.0)
var p: Any? = kotlin.math.abs(say(k))
return (("rgb(" + yaz(cm(cm(diz(bit(">>", say(n), 16.0), bit("&", bit(">>", say(n), 8.0), 255.0), bit("&", say(n), 255.0)), "map", Fn f384@{ a_ -> 
var v: Any? = a_.al(0)
return@f384 yuvarla(say(art(v, ((say(t) - say(v)) * say(p)))))
Yok }), "join"))) + ")")
}
val shade_f = Fn { a_ -> shade(a_.al(0), a_.al(1)) }

fun mixHex(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = a2_
var A: Any? = tamSayi(cm(a, "slice", 1.0))
var B: Any? = tamSayi(cm(b, "slice", 1.0))
return (("rgb(" + yaz(cm(cm(diz(16.0, 8.0, 0.0), "map", Fn f385@{ a_ -> 
var s: Any? = a_.al(0)
return@f385 yuvarla(say(mix(bit("&", bit(">>", say(A), say(s)), 255.0), bit("&", bit(">>", say(B), say(s)), 255.0), t)))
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
L = cm(FISH, "filter", Fn f386@{ a_ -> 
var x: Any? = a_.al(0)
return@f386 ve((es(ob(x, "s"), Yok) || es(ob(x, "s"), seasonIdx()))) { veya(!es(box, false)) { ob(x, "kg") } }
Yok })
var W: Any? = Yok
W = Fn f387@{ a_ -> 
var x: Any? = a_.al(0)
return@f387 (say(ob(x, "w")) * (if (((say(ob(x, "w")) <= 10.0) && dogru(ob(x, "kg")))) (0.3 + (1.5 * say(far))) else 1.0))
Yok }
var r: Any? = Yok
r = (rastgele() * say(cm(L, "reduce", Fn f388@{ a_ -> 
var a: Any? = a_.al(0)
var x: Any? = a_.al(1)
return@f388 art(a, cal(W, x))
Yok }, 0.0)))
d389@ for (e389 in yinele(L)) {
var x: Any? = e389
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

fun openFish(): Any? = Ekran.cagir("openFish")
val openFish_f = Fn { a_ -> openFish() }

fun closeFish(): Any? = Ekran.cagir("closeFish")
val closeFish_f = Fn { a_ -> closeFish() }

fun pondBack(): Any? = Ekran.cagir("pondBack")
val pondBack_f = Fn { a_ -> pondBack() }

fun pondSize(): Any? = Ekran.cagir("pondSize")
val pondSize_f = Fn { a_ -> pondSize() }

fun pondLoop(a0_: Any? = Yok): Any? = Ekran.cagir("pondLoop", a0_)
val pondLoop_f = Fn { a_ -> pondLoop(a_.al(0)) }

fun pondMsg(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("pondMsg", a0_, a1_)
val pondMsg_f = Fn { a_ -> pondMsg(a_.al(0), a_.al(1)) }

fun pondHead(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("pondHead", a0_, a1_)
val pondHead_f = Fn { a_ -> pondHead(a_.al(0), a_.al(1)) }

fun pondHub(): Any? = Ekran.cagir("pondHub")
val pondHub_f = Fn { a_ -> pondHub() }

fun hubCards(): Any? = Ekran.cagir("hubCards")
val hubCards_f = Fn { a_ -> hubCards() }

fun pondPlay(a0_: Any? = Yok): Any? = Ekran.cagir("pondPlay", a0_)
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

fun fishArt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? = Ekran.cagir("fishArt", a0_, a1_, a2_, a3_, a4_)
val fishArt_f = Fn { a_ -> fishArt(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun sideFish(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok, a8_: Any? = Yok): Any? = Ekran.cagir("sideFish", a0_, a1_, a2_, a3_, a4_, a5_, a6_, a7_, a8_)
val sideFish_f = Fn { a_ -> sideFish(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7), a_.al(8)) }

fun layer(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? = Ekran.cagir("layer", a0_, a1_, a2_, a3_)
val layer_f = Fn { a_ -> layer(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun skyArt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("skyArt", a0_, a1_, a2_)
val skyArt_f = Fn { a_ -> skyArt(a_.al(0), a_.al(1), a_.al(2)) }

fun shadeRgb(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var h: Any? = a0_
var k: Any? = a1_
return shade(h, k)
}
val shadeRgb_f = Fn { a_ -> shadeRgb(a_.al(0), a_.al(1)) }

fun waterArt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("waterArt", a0_, a1_, a2_)
val waterArt_f = Fn { a_ -> waterArt(a_.al(0), a_.al(1), a_.al(2)) }

fun rays(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("rays", a0_, a1_, a2_)
val rays_f = Fn { a_ -> rays(a_.al(0), a_.al(1), a_.al(2)) }

fun weeds(a0_: Any? = Yok): Any? = Ekran.cagir("weeds", a0_)
val weeds_f = Fn { a_ -> weeds(a_.al(0)) }

fun surf(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("surf", a0_, a1_)
val surf_f = Fn { a_ -> surf(a_.al(0), a_.al(1)) }

fun sideScene(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("sideScene", a0_, a1_, a2_)
val sideScene_f = Fn { a_ -> sideScene(a_.al(0), a_.al(1), a_.al(2)) }

fun jetty(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("jetty", a0_, a1_)
val jetty_f = Fn { a_ -> jetty(a_.al(0), a_.al(1)) }

fun rod(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? = Ekran.cagir("rod", a0_, a1_, a2_, a3_, a4_)
val rod_f = Fn { a_ -> rod(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun bobber(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? = Ekran.cagir("bobber", a0_, a1_, a2_, a3_)
val bobber_f = Fn { a_ -> bobber(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun big(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? = Ekran.cagir("big", a0_, a1_, a2_, a3_, a4_, a5_, a6_)
val big_f = Fn { a_ -> big(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun pop(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? = Ekran.cagir("pop", a0_, a1_, a2_, a3_, a4_)
val pop_f = Fn { a_ -> pop(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun splash(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? = Ekran.cagir("splash", a0_, a1_, a2_, a3_)
val splash_f = Fn { a_ -> splash(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun bubbles(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("bubbles", a0_, a1_, a2_)
val bubbles_f = Fn { a_ -> bubbles(a_.al(0), a_.al(1), a_.al(2)) }

fun fxStep(a0_: Any? = Yok): Any? = Ekran.cagir("fxStep", a0_)
val fxStep_f = Fn { a_ -> fxStep(a_.al(0)) }

fun fxDraw(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("fxDraw", a0_, a1_)
val fxDraw_f = Fn { a_ -> fxDraw(a_.al(0), a_.al(1)) }

fun gauge(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok): Any? = Ekran.cagir("gauge", a0_, a1_, a2_, a3_, a4_, a5_, a6_, a7_)
val gauge_f = Fn { a_ -> gauge(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7)) }

fun pondStep(a0_: Any? = Yok): Any? = Ekran.cagir("pondStep", a0_)
val pondStep_f = Fn { a_ -> pondStep(a_.al(0)) }

fun pondDraw(): Any? = Ekran.cagir("pondDraw")
val pondDraw_f = Fn { a_ -> pondDraw() }

fun pondDown(): Any? = Ekran.cagir("pondDown")
val pondDown_f = Fn { a_ -> pondDown() }

fun pondUp(): Any? = Ekran.cagir("pondUp")
val pondUp_f = Fn { a_ -> pondUp() }

fun busyTutorial(): Any? {
return ((kiyas("<", ob(GAME, "guide"), G_JOBS) || ((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0))) || (es(ob(GAME, "tutorialStep"), 0.0) && es(ob(GAME, "fixedQuestIndex"), 0.0)))
}
val busyTutorial_f = Fn { a_ -> busyTutorial() }

fun renderEvents(): Any? = Ekran.cagir("renderEvents")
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
d390@ for (e390 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e390
sil(ob(ob(GAME, "producers"), id), "left")
sil(ob(ob(GAME, "producers"), id), "hold")
}
d391@ for (e391 in yinele(diz("dag", "beyaz", "altin", "balik", "tavuk"))) {
var k: Any? = e391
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
return cm(heartReqs(k), "every", Fn f426@{ a_ -> 
var q: Any? = a_.al(0)
return@f426 kiyas(">=", ob(q, "v"), ob(q, "n"))
Yok })
}
val reqDone_f = Fn { a_ -> reqDone(a_.al(0)) }

fun landNeed(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return kotlin.math.floor((420000.0 * us(((say(n) - 5.0) / 95.0), 2.0)))
}
val landNeed_f = Fn { a_ -> landNeed(a_.al(0)) }

fun newsHTML(a0_: Any? = Yok): Any? = Ekran.cagir("newsHTML", a0_)
val newsHTML_f = Fn { a_ -> newsHTML(a_.al(0)) }

fun xpBar(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
return ("<div class=\"lv-x\"><i><s style=\"width:" + yaz(cm(enb(3.0, enk(100.0, (((say(ob(GAME, "xp")) - say(a)) / (say(b) - say(a))) * 100.0))), "toFixed", 1.0)) + "%\"></s></i><div><span>" + yaz(svgI("star")) + "<b>" + yaz(cm(ob(GAME, "xp"), "toLocaleString", "tr-TR")) + "</b> / " + yaz(cm(b, "toLocaleString", "tr-TR")) + "</span><em>" + yaz(cm(enb(0.0, (say(b) - say(ob(GAME, "xp")))), "toLocaleString", "tr-TR")) + " XP kaldı</em></div></div>")
}
val xpBar_f = Fn { a_ -> xpBar(a_.al(0), a_.al(1)) }

fun miniMap(a0_: Any? = Yok): Any? = Ekran.cagir("miniMap", a0_)
val miniMap_f = Fn { a_ -> miniMap(a_.al(0)) }

fun showFarmLevel(): Any? = Ekran.cagir("showFarmLevel")
val showFarmLevel_f = Fn { a_ -> showFarmLevel() }

fun showLandLimitInfo(): Any? {
playSystemBeep("click")
var m: Any? = getMaxLand()
var c: Any? = ob(GAME, "totalCells")
var free: Any? = enb(0.0, (say(m) - say(c)))
var nx: Any? = art(m, 5.0)
var can: Any? = ((say(free) > 0.0) && kiyas(">=", ob(GAME, "money"), landCost))
showModal("Arazilerin", ("<div class=\"lv\"><div class=\"ld-g\">" + yaz(cm(genel("Array.from", nes("length", 100.0), Fn f436@{ a_ -> 
var alt1: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f436 ("<i class=\"" + (if (kiyas("<", i, c)) "own" else (if (kiyas("<", i, m)) "free" else (if (kiyas("<", i, nx)) "next" else ""))) + "\"></i>")
Yok }), "join", "")) + "</div><div class=\"ld-c\"><div class=\"own\"><b>" + yaz(c) + "</b><small>Senin</small></div><div class=\"free\"><b>" + yaz(free) + "</b><small>Alabilirsin</small></div><div class=\"lock\"><b>" + yaz((100.0 - say(m))) + "</b><small>Kilitli</small></div></div>" + (if ((say(m) < 100.0)) ("<h4>Sıradaki 5 arazi hakkı</h4>" + yaz(xpBar((if ((say(m) <= 5.0)) 0.0 else landNeed(m)), landNeed(nx)))) else "<p class=\"lv-max\">Bütün arazi haklarını kazandın.</p>") + "</div>"), diz(nes("text", (if (dogru(free)) "Kapat" else "Tamam"), "bg", (if (dogru(free)) "#7c8a83" else "#35a04c")), Yay((if (dogru(free)) diz(nes("text", ("Arazi al " + yaz(fmtN(landCost))), "bg", (if (dogru(can)) "#35a04c" else "#a9b5ae"), "fn", Fn f437@{ a_ -> 
if (kiyas("<", ob(GAME, "money"), landCost)) {
playSystemBeep("error")
return@f437 toast("<b>Altın yetmiyor</b>Tezgâhta satış yapıp biriktir")
}
cm(G_World, "closeSheet")
cm(G_World, "startLand")
Yok })) else diz()))))
return Yok
}
val showLandLimitInfo_f = Fn { a_ -> showLandLimitInfo() }

fun isFree(): Any? {
return (((((((((!dogru(dlgOpen()) && !dogru(fish)) && !dogru(ob(CT, "on"))) && !dogru(ob(G_World, "placing"))) && !dogru(ob(G_World, "obSel"))) && !dogru(cm(ob(ob(G_document, "body"), "classList"), "contains", "sheet-open"))) && !dogru(cm(ob(ob(G_document, "body"), "classList"), "contains", "finale"))) && !dogru(cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "contains", "open"))) && !dogru(cm(G_document, "querySelector", ".header-dropdown.visible"))) && !dogru(busyTutorial()))
}
val isFree_f = Fn { a_ -> isFree() }

fun later(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("later", a0_, a1_)
val later_f = Fn { a_ -> later(a_.al(0), a_.al(1)) }

fun introTick(): Any? {
if (kiyas(">=", ob(GAME, "introLvl"), ob(GAME, "areaLvl"))) {
introT = 0.0
return Yok
}
var n: Any? = art(ob(GAME, "introLvl"), 1.0)
if (!dogru(ob(INTROS, n))) {
ata(GAME, "introLvl", n)
return Yok
}
if ((!dogru(isFree()) || dogru(guiding()))) {
return Yok
}
if (!dogru(introT)) {
introT = simdi()
return Yok
}
if (((simdi() - say(introT)) < 2600.0)) {
return Yok
}
introT = 0.0
ata(GAME, "introLvl", n)
dialog(ob(ob(INTROS, n), "s"), null, Fn f438@{ a_ -> 
var g: Any? = cm(ob(INTROS, n), "g")
toast(("<b>Yeni: " + yaz(ob(UNLOCKS, n)) + "</b>Hediye: " + yaz(g)))
updateUI()
saveGame()
Yok })
return Yok
}
val introTick_f = Fn { a_ -> introTick() }

fun findLetter(a0_: Any? = Yok): Any? {
var n: Any? = a0_
if (dogru(cm(ob(ob(GAME, "book"), "letters"), "includes", n))) {
return Yok
}
cm(ob(ob(GAME, "book"), "letters"), "push", n)
cm(ob(ob(GAME, "book"), "letters"), "sort", Fn f439@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f439 (say(a) - say(b))
Yok })
saveGame()
later(Fn f440@{ a_ -> 
playSystemBeep("high")
dialog(diz(ob(LETTERS, n)), null, Fn f441@{ a_ -> 
return@f441 toast(("<b>Kayıp mektup " + yaz(say(ob(ob(ob(GAME, "book"), "letters"), "length"))) + "/8</b>Koleksiyon defterine eklendi"))
Yok })
Yok }, 500.0)
return Yok
}
val findLetter_f = Fn { a_ -> findLetter(a_.al(0)) }

fun digFind(a0_: Any? = Yok): Any? {
var at: Any? = a0_
if ((say(ob(GAME, "areaLvl")) < 3.0)) {
return Yok
}
ata(ob(GAME, "book"), "luck", (bit("|", say(ob(ob(GAME, "book"), "luck")), 0.0) + 1.0))
var i: Any? = bit("|", say(ob(ob(GAME, "book"), "seq")), 0.0)
var more: Any? = (say(i) < say(ob(FIND_SEQ, "length")))
if ((rastgele() > (if (dogru(more)) (0.25 + (0.25 * say(ob(ob(GAME, "book"), "luck")))) else 0.3))) {
return Yok
}
if ((!dogru(more) && dogru(cm(ob(GAME, "obstacles"), "some", Fn f442@{ a_ -> 
var o: Any? = a_.al(0)
return@f442 es(ob(o, "t"), "hazine")
Yok })))) {
return Yok
}
ata(ob(GAME, "book"), "luck", 0.0)
var f: Any? = (if (dogru(more)) ob(FIND_SEQ, i) else "M")
if ((es(f, "M") && (say(ob(ob(GAME, "book"), "map")) >= 4.0))) {
return Yok
}
if (dogru(more)) {
ata(ob(GAME, "book"), "seq", art(i, 1.0))
}
if (es(ob(f, 0.0), "L")) {
return findLetter(say(cm(f, "slice", 1.0)))
}
arttir(ob(GAME, "book"), "map", 1.0, false)
floatAt(at, "Harita parçası")
toast(("<b>Harita parçası " + yaz(ob(ob(GAME, "book"), "map")) + "/4</b>" + (if ((say(ob(ob(GAME, "book"), "map")) < 4.0)) "Engellerin altına bakmaya devam et" else "Harita tamam, hazinenin yeri işaretlendi")))
if ((say(ob(ob(GAME, "book"), "map")) >= 4.0)) {
arttir(ob(GAME, "stats"), "maps", 1.0, false)
}
saveGame()
return Yok
}
val digFind_f = Fn { a_ -> digFind(a_.al(0)) }

fun treasureTick(): Any? {
if ((((say(ob(ob(GAME, "book"), "map")) >= 4.0) && !dogru(cm(ob(GAME, "obstacles"), "some", Fn f443@{ a_ -> 
var o: Any? = a_.al(0)
return@f443 es(ob(o, "t"), "hazine")
Yok }))) && dogru(cm(G_World, "addOb", "hazine")))) {
saveGame()
}
return Yok
}
val treasureTick_f = Fn { a_ -> treasureTick() }

fun openChest(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var at: Any? = a0_
var cx: Any? = a1_
var cz: Any? = a2_
var first: Any? = !dogru(ob(ob(GAME, "stats"), "treasure"))
var gold: Any? = (yuvarla(((say(marketBase()) * (if (dogru(first)) 150.0 else 60.0)) / 10.0)) * 10.0)
arttir(ob(GAME, "stats"), "treasure", 1.0, false)
ata(ob(GAME, "book"), "map", 0.0)
addMoney(gold)
ata(ob(GAME, "seeds"), "beyaz", art(ob(ob(GAME, "seeds"), "beyaz"), 5.0))
ata(ob(GAME, "seeds"), "dag", art(ob(ob(GAME, "seeds"), "dag"), 5.0))
cm(G_World, "confetti")
cm(G_World, "chest", cx, cz)
playSystemBeep("high")
saveGame()
var fin: Any? = Yok
fin = Fn f444@{ a_ -> 
return@f444 toast(("<b>Hazine bulundu</b>+" + yaz(cm(gold, "toLocaleString", "tr-TR")) + " altın, 5 dağ ve 5 beyaz çilek tohumu"))
Yok }
if (dogru(first)) {
cm(ob(ob(GAME, "book"), "letters"), "push", 8.0)
later(Fn f445@{ a_ -> 
return@f445 dialog(diz(diz("ben", "Sandığın içinde altınların üstünde bir kâğıt var."), ob(LETTERS, 8.0)), null, fin)
Yok }, 900.0)
} else {
cal(fin)
}
return Yok
}
val openChest_f = Fn { a_ -> openChest(a_.al(0), a_.al(1), a_.al(2)) }

fun renderBook(): Any? = Ekran.cagir("renderBook")
val renderBook_f = Fn { a_ -> renderBook() }

fun claimBook(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var S: Any? = ob(BOOK_SETS, id)
if ((dogru(ob(ob(ob(GAME, "book"), "got"), id)) || kiyas("<", cm(S, "have"), cm(S, "all")))) {
return Yok
}
ata(ob(ob(GAME, "book"), "got"), id, 1.0)
addMoney(ob(S, "gold"))
playSystemBeep("high")
toast(("<b>" + yaz(ob(S, "name")) + " tamamlandı</b>" + yaz(ob(S, "rw")) + " ve " + yaz(cm(ob(S, "gold"), "toLocaleString", "tr-TR")) + " altın"))
renderBook()
saveGame()
return Yok
}
val claimBook_f = Fn { a_ -> claimBook(a_.al(0)) }

fun auInit(): Any? {
if (dogru(ob(AU, "bus"))) {
return Yok
}
var A: Any? = audioCtx
ata(AU, "bus", cm(A, "createGain"))
ata(ob(ob(AU, "bus"), "gain"), "value", 0.0)
ata(AU, "comp", cm(A, "createDynamicsCompressor"))
ata(ob(ob(AU, "comp"), "threshold"), "value", (-16.0))
cm(ob(AU, "bus"), "connect", ob(AU, "comp"))
cm(ob(AU, "comp"), "connect", ob(A, "destination"))
var n: Any? = kotlin.math.floor((say(ob(A, "sampleRate")) * 1.7))
var ir: Any? = cm(A, "createBuffer", 2.0, n, ob(A, "sampleRate"))
run {
var c: Any? = 0.0
d465@ while ((say(c) < 2.0)) {
var d: Any? = cm(ir, "getChannelData", c)
run {
var i: Any? = 0.0
d466@ while (kiyas("<", i, n)) {
ata(d, i, (((rastgele() * 2.0) - 1.0) * us((1.0 - (say(i) / say(n))), 2.8)))
i = say(i) + 1.0
}
}
c = say(c) + 1.0
}
}
ata(AU, "rev", cm(A, "createConvolver"))
ata(ob(AU, "rev"), "buffer", ir)
ata(AU, "wet", cm(A, "createGain"))
ata(ob(ob(AU, "wet"), "gain"), "value", 0.22)
cm(ob(AU, "rev"), "connect", ob(AU, "wet"))
cm(ob(AU, "wet"), "connect", ob(AU, "bus"))
ata(AU, "amb", cm(A, "createGain"))
cm(ob(AU, "amb"), "connect", ob(A, "destination"))
return Yok
}
val auInit_f = Fn { a_ -> auInit() }

fun hz(a0_: Any? = Yok): Any? {
var m: Any? = a0_
return (440.0 * us(2.0, ((say(m) - 69.0) / 12.0)))
}
val hz_f = Fn { a_ -> hz(a_.al(0)) }

fun voice(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? = Ekran.cagir("voice", a0_, a1_, a2_, a3_, a4_, a5_)
val voice_f = Fn { a_ -> voice(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun drum(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("drum", a0_, a1_)
val drum_f = Fn { a_ -> drum(a_.al(0), a_.al(1)) }

fun wantSong(): Any? = Ekran.cagir("wantSong")
val wantSong_f = Fn { a_ -> wantSong() }

fun songStep(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? = Ekran.cagir("songStep", a0_, a1_, a2_, a3_, a4_, a5_)
val songStep_f = Fn { a_ -> songStep(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun musicTick(): Any? = Ekran.cagir("musicTick")
val musicTick_f = Fn { a_ -> musicTick() }

fun startMusicLoop(): Any? = Ekran.cagir("startMusicLoop")
val startMusicLoop_f = Fn { a_ -> startMusicLoop() }

fun stopMusicLoop(): Any? = Ekran.cagir("stopMusicLoop")
val stopMusicLoop_f = Fn { a_ -> stopMusicLoop() }

fun chirp(): Any? = Ekran.cagir("chirp")
val chirp_f = Fn { a_ -> chirp() }

fun cricket(): Any? = Ekran.cagir("cricket")
val cricket_f = Fn { a_ -> cricket() }

fun owl(): Any? = Ekran.cagir("owl")
val owl_f = Fn { a_ -> owl() }

fun windOn(a0_: Any? = Yok): Any? = Ekran.cagir("windOn", a0_)
val windOn_f = Fn { a_ -> windOn(a_.al(0)) }

fun ambTick(): Any? = Ekran.cagir("ambTick")
val ambTick_f = Fn { a_ -> ambTick() }

fun v9Init(): Any? {
ata(GAME, "book", genel("Object.assign", nes("fish", nes(), "berry", nes(), "fest", nes(), "letters", diz(), "map", 0.0, "seq", 0.0, "luck", 0.0, "got", nes()), ob(GAME, "book")))
ata(GAME, "stats", genel("Object.assign", nes("treasure", 0.0, "maps", 0.0), ob(GAME, "stats")))
ata(GAME, "look", genel("Object.assign", nes("sapka", "hasir", "sac", "kisa", "aks", "yok", "kesim", "duz", "ust", 0.0, "alt", 0.0, "sacR", 0.0, "ten", 1.0), ob(GAME, "look")))
ata(GAME, "owned", veya(ob(GAME, "owned")) { diz() })
if (es(ob(ob(GAME, "settings"), "ambVol"), Yok)) {
ata(ob(GAME, "settings"), "ambVol", 50.0)
}
if (es(ob(GAME, "introLvl"), Yok)) {
ata(GAME, "introLvl", enbL(1.0, bit("|", say(ob(GAME, "areaLvl")), 0.0), farmLevelFor(ob(GAME, "xp"))))
d467@ for (e467 in yinele(diz("dag", "beyaz", "altin"))) {
var k: Any? = e467
if (dogru(ob(ob(GAME, "stats"), ("k_" + yaz(k))))) {
ata(ob(ob(GAME, "book"), "berry"), k, nes("n", ob(ob(GAME, "stats"), ("k_" + yaz(k))), "g", 0.0))
}
}
if (dogru(ob(GAME, "harvestCount"))) {
ata(ob(ob(GAME, "book"), "berry"), "cilek", nes("n", ob(GAME, "harvestCount"), "g", 0.0))
}
}
return Yok
}
val v9Init_f = Fn { a_ -> v9Init() }

fun v9Tick(): Any? {
introTick()
treasureTick()
if ((dogru(viewOpen("book")) && !dogru(uiPressed))) {
renderBook()
}
return Yok
}
val v9Tick_f = Fn { a_ -> v9Tick() }

fun staffFace(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
return veya(ob(SFACE, art(id, r))) { ata(SFACE, art(id, r), cm(G_World, "staffShot", id, r)) }
}
val staffFace_f = Fn { a_ -> staffFace(a_.al(0), a_.al(1)) }

fun staffLock(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var d: Any? = ob(ob(GAME, "producers"), id)
if (es(r, "p")) {
return (if ((say(ob(d, "level")) < 10.0)) ("Tesis Sv. 10 olmalı (şimdi " + yaz(ob(d, "level")) + ")") else "")
}
return (if ((say(ob(d, "level")) < 5.0)) ("Tesis Sv. 5 olmalı (şimdi " + yaz(ob(d, "level")) + ")") else "")
}
val staffLock_f = Fn { a_ -> staffLock(a_.al(0), a_.al(1)) }

fun hireStaff(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var d: Any? = ob(ob(GAME, "producers"), id)
var s: Any? = ob(ob(STAFF, id), r)
if ((((!dogru(d) || dogru(ob(ob(d, "staff"), r))) || dogru(staffLock(id, r))) || kiyas("<", ob(GAME, "money"), ob(s, "cost")))) {
return playSystemBeep("error")
}
addMoney((-say(ob(s, "cost"))))
ata(ob(d, "staff"), r, 1.0)
ata(d, ob(ob(ROLE, r), "key"), true)
if ((es(r, "t") && (say(ob(d, "storage")) > 0.0))) {
collectProduct(id)
}
playSystemBeep("high")
toast(("<b>" + yaz(ob(s, "name")) + " işe başladı</b>" + yaz(ob(cm(BUILDINGS_DB, "find", Fn f468@{ a_ -> 
var b: Any? = a_.al(0)
return@f468 es(ob(b, "id"), id)
Yok }), "name")) + ": " + yaz(ob(ob(ROLE, r), "name"))))
updateUI()
saveGame()
return Yok
}
val hireStaff_f = Fn { a_ -> hireStaff(a_.al(0), a_.al(1)) }

fun restStaff(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var d: Any? = ob(ob(GAME, "producers"), id)
var k: Any? = ob(ob(ROLE, r), "key")
if ((!dogru(d) || !dogru(ob(ob(d, "staff"), r)))) {
return Yok
}
ata(d, k, !dogru(ob(d, k)))
if (((es(r, "t") && dogru(ob(d, k))) && (say(ob(d, "storage")) > 0.0))) {
collectProduct(id)
}
playSystemBeep("click")
updateUI()
saveGame()
return Yok
}
val restStaff_f = Fn { a_ -> restStaff(a_.al(0), a_.al(1)) }

fun staffRows(a0_: Any? = Yok): Any? = Ekran.cagir("staffRows", a0_)
val staffRows_f = Fn { a_ -> staffRows(a_.al(0)) }

fun staffShop(): Any? {
var L: Any? = Yok
L = cm(BUILDINGS_DB, "filter", Fn f469@{ a_ -> 
var b: Any? = a_.al(0)
return@f469 ob(ob(GAME, "producers"), ob(b, "id"))
Yok })
return ("<h3>Fabrika çalışanları</h3>" + yaz((if (dogru(say(ob(L, "length")))) cm(cm(L, "map", Fn f470@{ a_ -> 
var b: Any? = a_.al(0)
return@f470 ("<div class=\"stb\"><h4>" + yaz(ob(b, "icon")) + " " + yaz(ob(b, "name")) + "</h4>" + yaz(staffRows(ob(b, "id"))) + "</div>")
Yok }), "join", "") else "<p class=\"empty\">Tesis kurunca çalışanları burada görünür.</p>")))
}
val staffShop_f = Fn { a_ -> staffShop() }

fun helperOn(a0_: Any? = Yok): Any? {
var t: Any? = a0_
return ((bit("|", say(ob(ob(GAME, "helpers"), t)), 0.0) > 0.0) && !dogru(ob(ob(GAME, "rest"), t)))
}
val helperOn_f = Fn { a_ -> helperOn(a_.al(0)) }

fun restHelper(a0_: Any? = Yok): Any? {
var t: Any? = a0_
ata(ob(GAME, "rest"), t, !dogru(ob(ob(GAME, "rest"), t)))
playSystemBeep("click")
renderFarmShop()
saveGame()
return Yok
}
val restHelper_f = Fn { a_ -> restHelper(a_.al(0)) }

fun crewCount(): Any? {
var on: Any? = 0.0
var all: Any? = 0.0
d471@ for (e471 in anahtarlar(HELPERS_DB)) {
var t: Any? = e471
if ((say(ob(ob(GAME, "helpers"), t)) > 0.0)) {
all = say(all) + 1.0
if (dogru(helperOn(t))) {
on = say(on) + 1.0
}
}
}
d472@ for (e472 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e472
d473@ for (e473 in anahtarlar(ROLE)) {
var r: Any? = e473
if ((dogru(ob(ob(ob(GAME, "producers"), id), "staff")) && dogru(ob(ob(ob(ob(GAME, "producers"), id), "staff"), r)))) {
all = say(all) + 1.0
if (dogru(ob(ob(ob(GAME, "producers"), id), ob(ob(ROLE, r), "key")))) {
on = say(on) + 1.0
}
}
}
}
return diz(on, all)
}
val crewCount_f = Fn { a_ -> crewCount() }

fun restAll(): Any? {
var go: Any? = es(ob(crewCount(), 0.0), 0.0)
d474@ for (e474 in anahtarlar(HELPERS_DB)) {
var t: Any? = e474
ata(ob(GAME, "rest"), t, !dogru(go))
}
d475@ for (e475 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e475
d476@ for (e476 in anahtarlar(ROLE)) {
var r: Any? = e476
var d: Any? = ob(ob(GAME, "producers"), id)
if ((dogru(ob(d, "staff")) && dogru(ob(ob(d, "staff"), r)))) {
ata(d, ob(ob(ROLE, r), "key"), go)
if (((dogru(go) && es(r, "t")) && (say(ob(d, "storage")) > 0.0))) {
collectProduct(id)
}
}
}
}
playSystemBeep((if (dogru(go)) "high" else "click"))
toast((if (dogru(go)) "<b>Herkes işbaşında</b>Çalışanlar işe döndü" else "<b>Mola</b>Bütün çalışanlar durdu"))
updateUI()
renderFarmShop()
saveGame()
return Yok
}
val restAll_f = Fn { a_ -> restAll() }

fun crewBar(): Any? {
val p477: Any? = crewCount()
var on: Any? = sira(p477, 0)
var all: Any? = sira(p477, 1)
return (if (dogru(all)) ("<div class=\"crewbar\"><div><b>" + (if (dogru(on)) ("" + yaz(on) + " çalışan işbaşında") else "Herkes molada") + "</b><small>Toplam " + yaz(all) + " çalışan</small></div><button class=\"buy " + (if (dogru(on)) "stop" else "") + "\" onclick=\"restAll()\">" + (if (dogru(on)) "Hepsini durdur" else "Hepsini çalıştır") + "</button></div>") else "")
}
val crewBar_f = Fn { a_ -> crewBar() }

fun esc(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return cm(yaz(s), "replace", Duzen("[&<>\"']", "g"), Fn f478@{ a_ -> 
var c: Any? = a_.al(0)
return@f478 (("&#" + yaz(cm(c, "charCodeAt", 0.0))) + ";")
Yok })
}
val esc_f = Fn { a_ -> esc(a_.al(0)) }

fun cats(): Any? {
return cm(ob(GAME, "items"), "filter", Fn f479@{ a_ -> 
var i: Any? = a_.al(0)
return@f479 es(ob(i, "t"), "kedievi")
Yok })
}
val cats_f = Fn { a_ -> cats() }

fun catOf(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return cm(ob(GAME, "items"), "find", Fn f480@{ a_ -> 
var i: Any? = a_.al(0)
return@f480 es(ob(i, "id"), id)
Yok })
}
val catOf_f = Fn { a_ -> catOf(a_.al(0)) }

fun catHeart(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return say(ob(cm(CAT_HEART, "filter", Fn f481@{ a_ -> 
var n: Any? = a_.al(0)
return@f481 kiyas(">=", veya(ob(it, "love")) { 0.0 }, n)
Yok }), "length"))
}
val catHeart_f = Fn { a_ -> catHeart(a_.al(0)) }

fun catName(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return veya(ob(it, "name")) { ob(CAT_NAMES, (if (es(ob(it, "coat"), Yok)) (say(ob(it, "id")) % 3.0) else ob(it, "coat"))) }
}
val catName_f = Fn { a_ -> catName(a_.al(0)) }

fun catFav(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return ob(diz("balik", "tavuk", "sut"), (say(ob(it, "id")) % 3.0))
}
val catFav_f = Fn { a_ -> catFav(a_.al(0)) }

fun catCoat(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if (es(ob(it, "coat"), Yok)) (say(ob(it, "id")) % 3.0) else ob(it, "coat"))
}
val catCoat_f = Fn { a_ -> catCoat(a_.al(0)) }

fun catEye(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if (es(ob(it, "eye"), Yok)) ob(diz(0.0, 0.0, 1.0, 2.0, 0.0, 0.0), catCoat(it)) else ob(it, "eye"))
}
val catEye_f = Fn { a_ -> catEye(a_.al(0)) }

fun catKey(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (("cat" + yaz(catCoat(it))) + yaz(catEye(it)))
}
val catKey_f = Fn { a_ -> catKey(a_.al(0)) }

fun foodCost(a0_: Any? = Yok): Any? {
var f: Any? = a0_
return (if ((!es(f, "sut"))) 0.0 else enb(5.0, (yuvarla(((say(marketBase()) * (if (es(f, "sut")) 0.8 else 1.8)) / 5.0)) * 5.0)))
}
val foodCost_f = Fn { a_ -> foodCost(a_.al(0)) }

fun catLove(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var n: Any? = a1_
var a: Any? = catHeart(it)
ata(it, "love", enk(150.0, say(art(veya(ob(it, "love")) { 0.0 }, n))))
var b: Any? = catHeart(it)
if (kiyas(">", b, a)) {
playSystemBeep("high")
toast(("<b>" + yaz(esc(catName(it))) + ": " + yaz(b) + ". kalp</b>" + yaz(ob(CAT_PERK, (say(b) - 1.0)))))
}
return Yok
}
val catLove_f = Fn { a_ -> catLove(a_.al(0), a_.al(1)) }

fun catSpot(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return ob(diz("cene", "bas", "govde"), (((say(ob(it, "id")) * 7.0) + 1.0) % 3.0))
}
val catSpot_f = Fn { a_ -> catSpot(a_.al(0)) }

fun openCat(a0_: Any? = Yok): Any? = Ekran.cagir("openCat", a0_)
val openCat_f = Fn { a_ -> openCat(a_.al(0)) }

fun closeCat(): Any? = Ekran.cagir("closeCat")
val closeCat_f = Fn { a_ -> closeCat() }

fun catLayout(): Any? = Ekran.cagir("catLayout")
val catLayout_f = Fn { a_ -> catLayout() }

fun bindCat(): Any? = Ekran.cagir("bindCat")
val bindCat_f = Fn { a_ -> bindCat() }

fun it0(): Any? {
return veya(catOf(ob(CT, "id"))) { nes() }
}
val it0_f = Fn { a_ -> it0() }

fun rubCat(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var dx: Any? = a2_
var dy: Any? = a3_
var it: Any? = catOf(ob(CT, "id"))
var m: Any? = enk(140.0, kotlin.math.hypot(say(dx), say(dy)))
if (((!dogru(it) || (say(m) < 0.5)) || (say(ob(ob(ob(G_World, "catRoom"), "st"), "eat")) > 0.0))) {
return Yok
}
var z: Any? = cm(ob(G_World, "catRoom"), "touch", x, y, dx, dy)
if ((!dogru(z) || dogru(catCross()))) {
return Yok
}
if (dogru(catNo(z))) {
ata(CT, "bad", art(veya(ob(CT, "bad")) { 0.0 }, m))
if ((say(ob(CT, "bad")) > 34.0)) {
ata(CT, "bad", 0.0)
catMad(z, x, y)
}
return Yok
}
ata(CT, "pokes", diz())
if (dogru(ob(CT, "tool"))) {
brushRub(it, z, x, y, m)
}
var fav: Any? = ((es(z, catSpot(it)) || es(z, "sirt")) || es(z, "gobek"))
var k: Any? = (say(m) / enk(430.0, say(ob(G_window, "innerWidth"))))
ata(CT, "last", simdi())
purrSet(1.0)
if (!dogru(ob(CT, "full"))) {
ata(CT, "joy", enk(1.0, say(art(ob(CT, "joy"), (say(k) / (if (dogru(fav)) 2.8 else 4.5))))))
}
if (dogru(fav)) {
ata(CT, "fav", art(ob(CT, "fav"), k))
if (((((!es(z, "sirt")) && (!es(z, "gobek"))) && (say(ob(CT, "fav")) > 1.0)) && !dogru(ob(it, "spot")))) {
ata(it, "spot", 1.0)
toast(("<b>" + yaz(esc(catName(it))) + " " + yaz(ob(CSPOT, z)) + " okşatmayı çok sever</b>Keyfi daha hızlı yerine gelir"))
renderCat()
saveGame()
}
}
ata(CT, "dist", art(ob(CT, "dist"), m))
if ((say(ob(CT, "dist")) > (if (dogru(fav)) 55.0 else 85.0))) {
ata(CT, "dist", 0.0)
heartAt(x, y, fav)
haptic("reel")
if ((rastgele() < 0.07)) {
catSay("mrrp")
}
}
if (((say(ob(CT, "joy")) >= 1.0) && !dogru(ob(CT, "full")))) {
catFull(it, x, y)
}
catJoy()
return Yok
}
val rubCat_f = Fn { a_ -> rubCat(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }
