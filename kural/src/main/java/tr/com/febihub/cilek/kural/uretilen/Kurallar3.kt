// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun lifeTap(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = dayKey(Tarih())
ata(GAME, "lifeGift", veya(ob(GAME, "lifeGift")) { nes() })
playSystemBeep("normal")
if (es(ob(ob(GAME, "lifeGift"), id), d)) {
return cm(G_World, "lifeSay", id, lifeLine(id))
}
ata(ob(GAME, "lifeGift"), id, d)
var kd: Any? = cm(genel("Object.keys", KINDS), "filter", kindOpen_f)
var at: Any? = cm(G_document, "getElementById", "money-container")
var t: Any? = Yok
if ((dogru(say(ob(kd, "length"))) && (rastgele() < 0.5))) {
var k: Any? = pickR(kd)
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), 2.0))
t = ("2 " + yaz(ob(ob(KINDS, k), "name")) + " tohumu")
} else {
var m: Any? = (yuvarla(((say(jobVal(0.0)) * 0.5) / 10.0)) * 10.0)
addMoney(m)
t = ("" + yaz(fmtN(m)) + " altın")
coinFly(at, 5.0)
}
cm(G_World, "lifeSay", id, pickR(diz("Tam da seni arıyordum. Al, bu senin.", "Elim boş gelmedim, buyur.", "Bugünlük payın hazır.")))
toast(("<b>" + yaz(ob(ob(FRIENDS_DB, id), "name")) + " sana hediye verdi</b>+" + yaz(t) + ". Her gün bir kez verir"))
updateUI()
saveGame()
return Yok
}
val lifeTap_f = Fn { a_ -> lifeTap(a_.al(0)) }

fun paintInit(): Any? {
ata(GAME, "paint", genel("Object.assign", nes("own", nes("klasik", 1.0), "on", nes()), ob(GAME, "paint")))
return Yok
}
val paintInit_f = Fn { a_ -> paintInit() }

fun paintParts(): Any? {
return (if (es(ob(PT, "part"), "hepsi")) diz("ev", "tesis", "pazar", "cit") else diz(ob(PT, "part")))
}
val paintParts_f = Fn { a_ -> paintParts() }

fun paintOn(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return cm(paintParts(), "every", Fn f113@{ a_ -> 
var p: Any? = a_.al(0)
return@f113 es(veya(ob(ob(ob(GAME, "paint"), "on"), p)) { "klasik" }, k)
Yok })
}
val paintOn_f = Fn { a_ -> paintOn(a_.al(0)) }

fun paintPart(a0_: Any? = Yok): Any? {
var p: Any? = a0_
ata(PT, "part", p)
playSystemBeep("click")
renderFarmShop()
return Yok
}
val paintPart_f = Fn { a_ -> paintPart(a_.al(0)) }

fun paintUse(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var P: Any? = ob(GAME, "paint")
var D: Any? = ob(PAINTS, k)
if (!dogru(ob(ob(P, "own"), k))) {
if (kiyas("<", ob(GAME, "money"), ob(D, "c"))) {
return playSystemBeep("error")
}
addMoney((-say(ob(D, "c"))))
ata(ob(P, "own"), k, 1.0)
playSystemBeep("high")
toast(("<b>" + yaz(ob(D, "name")) + " senin oldu</b>İstediğin yere, istediğin kadar boyayabilirsin"))
} else {
playSystemBeep("normal")
}
d114@ for (e114 in yinele(paintParts())) {
var p: Any? = e114
if ((!es(veya(ob(ob(P, "on"), p)) { "klasik" }, k))) {
ata(ob(P, "on"), p, k)
cm(G_World, "repaint", p)
}
}
d115@ for (e115 in anahtarlar(BIMG)) {
var i: Any? = e115
sil(BIMG, i)
}
sil(SHOTS, "cit")
updateUI()
saveGame()
renderFarmShop()
return Yok
}
val paintUse_f = Fn { a_ -> paintUse(a_.al(0)) }

fun paintHTML(): Any? = Ekran.cagir("paintHTML")
val paintHTML_f = Fn { a_ -> paintHTML() }

fun weekStart(a0_: Any? = Yok): Any? {
var t: Any? = (if (a0_ === Yok) simdi() else a0_)
var d: Any? = Tarih(t)
cm(d, "setHours", 0.0, 0.0, 0.0, 0.0)
cm(d, "setDate", (say(cm(d, "getDate")) - (say(art(cm(d, "getDay"), 6.0)) % 7.0)))
return cm(d, "getTime")
}
val weekStart_f = Fn { a_ -> weekStart(a_.al(0)) }

fun weekEnd(a0_: Any? = Yok): Any? {
var s: Any? = a0_
var d: Any? = Tarih(s)
cm(d, "setDate", art(cm(d, "getDate"), 7.0))
return cm(d, "getTime")
}
val weekEnd_f = Fn { a_ -> weekEnd(a_.al(0)) }

fun raceOpen(): Any? {
return ve((say(ob(GAME, "areaLvl")) >= 3.0)) { jobsOn() }
}
val raceOpen_f = Fn { a_ -> raceOpen() }

fun raceDay(): Any? {
return ob(RACE_DAY, cm(Tarih(), "getDay"))
}
val raceDay_f = Fn { a_ -> raceDay() }

fun raceNew(a0_: Any? = Yok): Any? {
var S: Any? = a0_
var w: Any? = weekStart()
var t0: Any? = simdi()
var e: Any? = weekEnd(w)
var f: Any? = enb(0.12, enk(1.0, ((say(e) - say(t0)) / 604800000.0)))
return nes("w", w, "t0", t0, "e", e, "s", 0.0, "S", (yuvarla(((say(S) * say(f)) / 10.0)) * 10.0), "got", diz(), "sd", (rastgele() * 100.0))
}
val raceNew_f = Fn { a_ -> raceNew(a_.al(0)) }

fun raceInit(): Any? {
ata(GAME, "cups", veya(ob(GAME, "cups")) { 0.0 })
return Yok
}
val raceInit_f = Fn { a_ -> raceInit() }

fun raceHit(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var n: Any? = (if (a1_ === Yok) 1.0 else a1_)
var R: Any? = ob(GAME, "race")
if (((!dogru(R) || !dogru(raceOpen())) || !(say(n) > 0.0))) {
return Yok
}
var d: Any? = raceDay()
ata(R, "s", art(ob(R, "s"), ((say(ob(ob(RACE_CAT, c), 1.0)) * say(n)) * (if ((es(d, c) || es(d, "hepsi"))) 2.0 else 1.0))))
return Yok
}
val raceHit_f = Fn { a_ -> raceHit(a_.al(0), a_.al(1)) }

fun rivalPts(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var R: Any? = a0_
var i: Any? = a1_
var now: Any? = (if (a2_ === Yok) simdi() else a2_)
var p: Any? = enb(0.0, enk(1.0, ((say(now) - say(ob(R, "t0"))) / (say(ob(R, "e")) - say(ob(R, "t0"))))))
var q: Any? = art(p, ((((kotlin.math.sin(say(art(((say(p) * 21.0) + (say(i) * 2.3)), ob(R, "sd")))) * 0.025) * (1.0 - say(p))) * say(p)) * 4.0))
return kotlin.math.floor((((say(ob(R, "S")) * say(ob(ob(RACERS, i), 2.0))) * (1.0 + (kotlin.math.sin((say(ob(R, "sd")) * say(art(i, 1.0)))) * 0.1))) * enb(0.0, say(q))))
}
val rivalPts_f = Fn { a_ -> rivalPts(a_.al(0), a_.al(1), a_.al(2)) }

fun raceRows(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var R: Any? = (if (a0_ === Yok) ob(GAME, "race") else a0_)
var now: Any? = a1_
return cm(diz(diz("ben", "Sen", kotlin.math.floor(say(ob(R, "s"))), 1.0), Yay(cm(RACERS, "map", Fn f116@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f116 diz(ob(r, 0.0), ob(r, 1.0), rivalPts(R, i, now))
Yok }))), "sort", Fn f117@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f117 veya((say(ob(b, 2.0)) - say(ob(a, 2.0)))) { (if (dogru(ob(b, 3.0))) 1.0 else (-1.0)) }
Yok })
}
val raceRows_f = Fn { a_ -> raceRows(a_.al(0), a_.al(1)) }

fun raceRank(a0_: Any? = Yok): Any? {
var R: Any? = a0_
return art(cm(raceRows(veya(R) { ob(GAME, "race") }), "findIndex", Fn f118@{ a_ -> 
var r: Any? = a_.al(0)
return@f118 ob(r, 3.0)
Yok }), 1.0)
}
val raceRank_f = Fn { a_ -> raceRank(a_.al(0)) }

fun raceGoals(a0_: Any? = Yok): Any? {
var R: Any? = a0_
return cm(diz(0.12, 0.35, 0.7, 1.1), "map", Fn f119@{ a_ -> 
var k: Any? = a_.al(0)
return@f119 enb(20.0, (yuvarla(((say(ob(R, "S")) * say(k)) / 10.0)) * 10.0))
Yok })
}
val raceGoals_f = Fn { a_ -> raceGoals(a_.al(0)) }

fun raceTick(): Any? {
if (!dogru(raceOpen())) {
return Yok
}
if (!dogru(ob(GAME, "race"))) {
ata(GAME, "race", raceNew(12000.0))
saveGame()
}
var R: Any? = ob(GAME, "race")
if ((simdi() >= say(ob(R, "e")))) {
var L: Any? = raceRows(R, ob(R, "e"))
var k: Any? = Yok
k = art(cm(L, "findIndex", Fn f120@{ a_ -> 
var r: Any? = a_.al(0)
return@f120 ob(r, 3.0)
Yok }), 1.0)
var s: Any? = kotlin.math.floor(say(ob(R, "s")))
ata(GAME, "race", raceNew(enb(3000.0, enk(60000.0, (if (dogru(s)) (say(s) * 1.05) else (say(ob(R, "S")) * 0.6))))))
ata(raceTick_f, "r", 0.0)
saveGame()
if ((say(s) > 0.0)) {
raceEnd(k, s, L)
}
return Yok
}
var r: Any? = raceRank()
if ((((dogru(ob(raceTick_f, "r")) && kiyas("<", r, ob(raceTick_f, "r"))) && (say(ob(R, "s")) > 20.0)) && !dogru(viewOpen("race")))) {
var L: Any? = raceRows()
var p: Any? = ob(L, r)
toast(("<b>" + yaz(r) + ". sıraya çıktın</b>" + (if (dogru(p)) (yaz(ob(p, 1.0)) + " arkanda kaldı") else "")))
playSystemBeep("high")
}
ata(raceTick_f, "r", r)
if ((dogru(viewOpen("race")) && !dogru(uiPressed))) {
renderRace()
}
return Yok
}
val raceTick_f = Fn { a_ -> raceTick() }

fun raceEnd(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var k: Any? = a0_
var s: Any? = a1_
var L: Any? = a2_
var m: Any? = (yuvarla(((say(jobVal(2.0)) * say(ob(RACE_PRIZE, (say(k) - 1.0)))) / 10.0)) * 10.0)
if (es(k, 1.0)) {
arttir(GAME, "cups", 1.0, false)
}
addMoney(m)
saveGame()
var pod: Any? = cm(L, "slice", 0.0, 3.0)
var face2: Any? = Yok
face2 = Fn f121@{ a_ -> 
var r: Any? = a_.al(0)
return@f121 (if (dogru(ob(r, 0.0))) ("<img alt=\"\" src=\"" + yaz(face(ob(r, 0.0))) + "\">") else ("<span class=\"rc-a\">" + yaz(ob(ob(r, 1.0), 0.0)) + "</span>"))
Yok }
whenFree(Fn f122@{ a_ -> 
if ((say(k) <= 3.0)) {
cm(G_World, "confetti")
}
showModal((if (es(k, 1.0)) "Yarışı sen kazandın" else ("Haftayı " + yaz(k) + ". bitirdin")), ("<div class=\"rc-e\"><div class=\"rc-p\">" + yaz(cm(cm(diz(1.0, 0.0, 2.0), "map", Fn f123@{ a_ -> 
var i: Any? = a_.al(0)
return@f123 ("<div class=\"p" + yaz(i) + " " + (if (dogru(ob(ob(pod, i), 3.0))) "me" else "") + "\">" + yaz(cal(face2, ob(pod, i))) + "<b>" + yaz(ob(ob(pod, i), 1.0)) + "</b><small>" + yaz(fmtN(ob(ob(pod, i), 2.0))) + " puan</small><i>" + yaz(art(i, 1.0)) + "</i></div>")
Yok }), "join", "")) + "</div><div class=\"rk-g\">" + yaz(COIN) + "<div><small>" + yaz(fmtN(s)) + " puan topladın</small><b>+" + yaz(fmtN(m)) + " altın</b></div></div>" + (if (es(k, 1.0)) ("<p>" + yaz(svgI("trophy")) + " Altın Kupa kazandın. Süs düğmesinden çiftliğine koyabilirsin.</p>") else "<p>Yeni yarış başladı. Bu hafta kupayı sen al.</p>") + "</div>"), diz(nes("text", "Yeni haftaya başla", "bg", "#35a04c")))
Yok })
return Yok
}
val raceEnd_f = Fn { a_ -> raceEnd(a_.al(0), a_.al(1), a_.al(2)) }

fun raceTake(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var R: Any? = ob(GAME, "race")
var g: Any? = ob(raceGoals(R), i)
var q: Any? = ob(RACE_GIFT, i)
if ((dogru(cm(ob(R, "got"), "includes", i)) || kiyas("<", ob(R, "s"), g))) {
return playSystemBeep("error")
}
cm(ob(R, "got"), "push", i)
if (es(ob(q, 0.0), "altin")) {
var m: Any? = (yuvarla((say(jobVal((if (dogru(ob(q, 1.0))) 2.0 else 1.0))) / 10.0)) * 10.0)
addMoney(m)
toast(("<b>Yarış ödülü</b>+" + yaz(fmtN(m)) + " altın"))
} else {
ata(GAME, "buff", genel("Object.assign", nes(), ob(GAME, "buff"), nes(yaz(ob(q, 0.0)), art(enb(simdi(), say(veya(ob(veya(ob(GAME, "buff")) { nes() }, ob(q, 0.0))) { 0.0 })), BUFF_MS))))
toast(("<b>" + yaz(ob(ob(BUFFS, ob(q, 0.0)), 1.0)) + "</b>" + yaz(ob(ob(BUFFS, ob(q, 0.0)), 2.0))))
}
playSystemBeep("coin")
updateUI()
saveGame()
renderRace()
return Yok
}
val raceTake_f = Fn { a_ -> raceTake(a_.al(0)) }

fun raceNote(): Any? {
return ve(ve(!!dogru(ob(GAME, "race"))) { raceOpen() }) { cm(raceGoals(ob(GAME, "race")), "some", Fn f124@{ a_ -> 
var g: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f124 (kiyas(">=", ob(ob(GAME, "race"), "s"), g) && !dogru(cm(ob(ob(GAME, "race"), "got"), "includes", i)))
Yok }) }
}
val raceNote_f = Fn { a_ -> raceNote() }

fun renderRace(): Any? = Ekran.cagir("renderRace")
val renderRace_f = Fn { a_ -> renderRace() }

fun seferOn(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (!!dogru(ob(GAME, "sefer")) && !!dogru(ob(ob(ob(GAME, "sefer"), "done"), k)))
}
val seferOn_f = Fn { a_ -> seferOn(a_.al(0)) }

fun seferAll(): Any? {
return cm(CIDS, "every", seferOn_f)
}
val seferAll_f = Fn { a_ -> seferAll() }

fun seferOpen(): Any? {
return (say(ob(GAME, "areaLvl")) >= 8.0)
}
val seferOpen_f = Fn { a_ -> seferOpen() }

fun unAdd(): Any? {
return (0.05 * say((if (dogru(ob(GAME, "sefer"))) ob(ob(GAME, "sefer"), "un") else 0.0)))
}
val unAdd_f = Fn { a_ -> unAdd() }

fun seferCost(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (dogru(seferOn(k))) (yuvarla(((20000000.0 * us(1.12, say(ob(ob(GAME, "sefer"), "un")))) / 1000000.0)) * 1000000.0) else ob(ob(CITY, k), "c"))
}
val seferCost_f = Fn { a_ -> seferCost(a_.al(0)) }

fun seferNext(): Any? {
return veya(cm(CIDS, "find", Fn f125@{ a_ -> 
var k: Any? = a_.al(0)
return@f125 !dogru(seferOn(k))
Yok })) { ob(CIDS, (say(ob(ob(GAME, "sefer"), "un")) % say(ob(CIDS, "length")))) }
}
val seferNext_f = Fn { a_ -> seferNext() }

fun seferInit(): Any? {
ata(GAME, "sefer", genel("Object.assign", nes("done", nes(), "on", null, "un", 0.0, "tot", 0.0, "pin", "", "ld", nes()), ob(GAME, "sefer")))
return Yok
}
val seferInit_f = Fn { a_ -> seferInit() }

fun seferReady(): Any? {
return ve(ob(ob(GAME, "sefer"), "on")) { (simdi() >= say(ob(ob(ob(GAME, "sefer"), "on"), "e"))) }
}
val seferReady_f = Fn { a_ -> seferReady() }

fun seferPick(a0_: Any? = Yok): Any? {
var k: Any? = a0_
ata(SF, "id", k)
playSystemBeep("click")
renderSefer()
return Yok
}
val seferPick_f = Fn { a_ -> seferPick(a_.al(0)) }

fun ldOf(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var q: Any? = a1_
return veya(ob(veya(ob(ob(ob(GAME, "sefer"), "ld"), k)) { nes() }, q)) { 0.0 }
}
val ldOf_f = Fn { a_ -> ldOf(a_.al(0), a_.al(1)) }

fun ldLeft(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var q: Any? = a1_
return (say(ob(ob(ob(CITY, k), "g"), q)) - say(ldOf(k, q)))
}
val ldLeft_f = Fn { a_ -> ldLeft(a_.al(0), a_.al(1)) }

fun seferLoad(a0_: Any? = Yok): Any? {
var el: Any? = a0_
var S: Any? = ob(GAME, "sefer")
var k: Any? = ob(SF, "id")
var C: Any? = ob(CITY, k)
var t: Any? = 0.0
d126@ for (e126 in anahtarlar(ob(C, "g"))) {
var q: Any? = e126
var n: Any? = enk(say(ldLeft(k, q)), say(veya(ob(ob(GAME, "inventory"), q)) { 0.0 }))
if ((say(n) > 0.0)) {
ata(ob(GAME, "inventory"), q, say(ob(ob(GAME, "inventory"), q)) - (say(n)))
ata(ata(ob(S, "ld"), k, veya(ob(ob(S, "ld"), k)) { nes() }), q, art(ldOf(k, q), n))
t = art(t, n)
}
}
ata(S, "pin", k)
if (!dogru(t)) {
return playSystemBeep("error")
}
playSystemBeep("plop")
floatAt(el, ("" + yaz(fmtN(t)) + " mal yüklendi"))
updateUI()
saveGame()
renderSefer()
return Yok
}
val seferLoad_f = Fn { a_ -> seferLoad(a_.al(0)) }

fun seferGo(): Any? {
var S: Any? = ob(GAME, "sefer")
var C: Any? = ob(CITY, ob(SF, "id"))
var c: Any? = seferCost(ob(SF, "id"))
if (((dogru(ob(S, "on")) || kiyas("<", ob(GAME, "money"), c)) || dogru(cm(genel("Object.keys", ob(C, "g")), "some", Fn f127@{ a_ -> 
var q: Any? = a_.al(0)
return@f127 (say(ldLeft(ob(SF, "id"), q)) > 0.0)
Yok })))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
sil(ob(S, "ld"), ob(SF, "id"))
var ms: Any? = (say(ob(C, "dk")) * 60000.0)
ata(S, "on", nes("k", ob(SF, "id"), "ms", ms, "e", art(simdi(), ms)))
ata(S, "pin", "")
playSystemBeep("high")
toast(("<b>Kervan " + yaz(ob(C, "n")) + " yolunda</b>" + yaz(ob(C, "dk")) + " dakika sonra döner, sen yokken de yol alır"))
updateUI()
saveGame()
renderSefer()
return Yok
}
val seferGo_f = Fn { a_ -> seferGo() }

fun seferTake(): Any? {
var S: Any? = ob(GAME, "sefer")
if (!dogru(seferReady())) {
return playSystemBeep("error")
}
var k: Any? = ob(ob(S, "on"), "k")
var C: Any? = ob(CITY, k)
var ilk: Any? = !dogru(ob(ob(S, "done"), k))
ata(S, "on", null)
arttir(S, "tot", 1.0, false)
ata(ob(S, "done"), k, art(veya(ob(ob(S, "done"), k)) { 0.0 }, 1.0))
if (!dogru(ilk)) {
arttir(S, "un", 1.0, false)
}
var x: Any? = yuvarla(((say(jobVal(2.0)) * 0.05) + 4000.0))
addXP(x)
cm(G_World, "confetti")
playSystemBeep("high")
ata(SF, "id", "")
saveGame()
updateUI()
showModal((if (dogru(ilk)) ("" + yaz(ob(C, "n")) + " seferi tamam") else "Ünün büyüdü"), ("<div class=\"sf-m\">" + yaz(svgI((if (dogru(ilk)) "chest" else "crown"))) + "<b>" + yaz((if (dogru(ilk)) ob(C, "s") else ("Ün " + yaz(ob(S, "un"))))) + "</b><p>" + yaz((if (dogru(ilk)) ob(C, "b") else ("Tezgâhta her şey kalıcı olarak toplam %" + yaz((say(ob(S, "un")) * 5.0)) + " daha pahalı"))) + "</p><small>+" + yaz(fmtN(x)) + " XP</small></div>" + (if ((dogru(ilk) && dogru(seferAll()))) "<p>Bütün şehirler senin çileğini tanıyor. Artık her sefer ününü bir artırır.</p>" else "")), diz(nes("text", "Devam et", "bg", "#35a04c", "fn", Fn f128@{ a_ -> 
return@f128 renderSefer()
Yok })))
return Yok
}
val seferTake_f = Fn { a_ -> seferTake() }

fun renderSefer(): Any? = Ekran.cagir("renderSefer")
val renderSefer_f = Fn { a_ -> renderSefer() }

fun seferTick(): Any? {
if (!dogru(ob(GAME, "sefer"))) {
return Yok
}
var on: Any? = ob(ob(GAME, "sefer"), "on")
var rd: Any? = seferReady()
if ((es(ob(seferTick_f, "r"), false) && dogru(rd))) {
playSystemBeep("high")
if (!dogru(viewOpen("sefer"))) {
toast("<b>Kervan döndü</b>Sefer düğmesinden karşıla")
}
ata(seferTick_f, "r", true)
return renderSefer()
}
ata(seferTick_f, "r", !!dogru(rd))
if ((!dogru(on) || !dogru(viewOpen("sefer")))) {
return Yok
}
var p: Any? = enk(1.0, (1.0 - ((say(ob(on, "e")) - simdi()) / say(ob(on, "ms")))))
var q: Any? = (if ((say(p) < 0.5)) (say(p) * 2.0) else (2.0 - (say(p) * 2.0)))
var C: Any? = ob(CITY, ob(on, "k"))
var c: Any? = cm(G_document, "getElementById", "sf-c")
var t: Any? = cm(G_document, "getElementById", "sf-t")
if (dogru(c)) {
cm(c, "setAttribute", "transform", ("translate(" + yaz(art(ob(HOME, 0.0), ((say(ob(C, "x")) - say(ob(HOME, 0.0))) * say(q)))) + " " + yaz(art(ob(HOME, 1.0), ((say(ob(C, "y")) - say(ob(HOME, 1.0))) * say(q)))) + ")"))
}
if (dogru(t)) {
ata(t, "textContent", (if (dogru(rd)) "Hediyeler seni bekliyor" else ("" + (if ((say(p) < 0.5)) "Gidiyor" else "Dönüyor") + ", " + yaz(durT(enb(0.0, (say(ob(on, "e")) - simdi())))) + " kaldı")))
}
return Yok
}
val seferTick_f = Fn { a_ -> seferTick() }

fun dishLv(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return veya(ve(ob(GAME, "chef")) { ob(ob(ob(GAME, "chef"), "lv"), k) }) { 1.0 }
}
val dishLv_f = Fn { a_ -> dishLv(a_.al(0)) }

fun dishMs(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (((say(ob(ob(DISH, k), "sn")) * 1000.0) * (if (dogru(seferOn("trabzon"))) 0.8 else 1.0)) * us(0.92, (say(dishLv(k)) - 1.0)))
}
val dishMs_f = Fn { a_ -> dishMs(a_.al(0)) }

fun ustaCost(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (enb(40000.0, (say(ob(ob(DISH, k), "learn")) * 0.6)) * us(2.0, (say(dishLv(k)) - 1.0)))
}
val ustaCost_f = Fn { a_ -> ustaCost(a_.al(0)) }

fun ustaNeed(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (say(dishLv(k)) * 4.0)
}
val ustaNeed_f = Fn { a_ -> ustaNeed(a_.al(0)) }

fun dishMiss(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return cm(genel("Object.keys", ob(ob(DISH, k), "ing")), "filter", Fn f130@{ a_ -> 
var q: Any? = a_.al(0)
return@f130 kiyas("<", veya(ob(ob(GAME, "inventory"), q)) { 0.0 }, ob(ob(ob(DISH, k), "ing"), q))
Yok })
}
val dishMiss_f = Fn { a_ -> dishMiss(a_.al(0)) }

fun dishLock(a0_: Any? = Yok): Any? {
var k: Any? = a0_
d131@ for (e131 in anahtarlar(ob(ob(DISH, k), "ing"))) {
var q: Any? = e131
if (dogru(ob(KINDS, q))) {
if (!dogru(kindOpen(q))) {
return ob(ob(KINDS, q), "name")
}
} else {
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f132@{ a_ -> 
var b: Any? = a_.al(0)
return@f132 es(ob(b, "product"), q)
Yok })
if (!dogru(ob(ob(GAME, "producers"), ob(b, "id")))) {
return ob(b, "name")
}
}
}
return ""
}
val dishLock_f = Fn { a_ -> dishLock(a_.al(0)) }

fun chefInit(): Any? {
ata(GAME, "chef", genel("Object.assign", nes("p", diz(), "pots", 1.0, "known", nes("tatli", 1.0), "lv", nes(), "made", nes(), "tot", 0.0, "tam", 0.0), ob(GAME, "chef")))
d133@ for (e133 in anahtarlar(DISH)) {
var k: Any? = e133
ata(ob(GAME, "inventory"), k, veya(ob(ob(GAME, "inventory"), k)) { 0.0 })
}
return Yok
}
val chefInit_f = Fn { a_ -> chefInit() }

fun openChef(): Any? {
ata(CK, "g", null)
ata(G_World, "focus", null)
switchView("chef")
return Yok
}
val openChef_f = Fn { a_ -> openChef() }

fun potReady(a0_: Any? = Yok): Any? {
var p: Any? = a0_
return ve(p) { (simdi() >= say(ob(p, "end"))) }
}
val potReady_f = Fn { a_ -> potReady(a_.al(0)) }

fun chefReady(): Any? {
return cm(cm(ob(ob(GAME, "chef"), "p"), "filter", potReady_f), "reduce", Fn f134@{ a_ -> 
var a: Any? = a_.al(0)
var p: Any? = a_.al(1)
return@f134 art(a, ob(p, "n"))
Yok }, 0.0)
}
val chefReady_f = Fn { a_ -> chefReady() }

fun cookAsk(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var C: Any? = ob(GAME, "chef")
if ((!dogru(ob(ob(C, "known"), k)) || dogru(say(ob(dishMiss(k), "length"))))) {
return playSystemBeep("error")
}
if ((say(ob(ob(C, "p"), "length")) >= say(ob(C, "pots")))) {
playSystemBeep("error")
return toast("<b>Ocak boş değil</b>Pişenin bitmesini bekle ya da yeni ocak al")
}
var i: Any? = cm(genel("Object.keys", DISH), "indexOf", k)
ata(CK, "g", nes("k", k, "z", (0.22 + (rastgele() * 0.56)), "w", 0.075, "v", (1.55 + (say(i) * 0.16)), "t0", cm(G_performance, "now"), "x", 0.0))
playSystemBeep("click")
renderChef()
ata(cm(G_document, "getElementById", "sheet-body"), "scrollTop", 0.0)
iptal(ob(CK, "raf"))
var f: Any? = Yok
f = Fn f135@{ a_ -> 
var g: Any? = ob(CK, "g")
var n: Any? = cm(G_document, "getElementById", "kv-n")
if (((!dogru(g) || dogru(ob(g, "done"))) || !dogru(viewOpen("chef")))) {
return@f135 Yok
}
ata(g, "x", (0.5 - (0.5 * kotlin.math.cos((((say(cm(G_performance, "now")) - say(ob(g, "t0"))) / 1000.0) * say(ob(g, "v")))))))
if (dogru(n)) {
ata(ob(n, "style"), "left", (yaz((say(ob(g, "x")) * 100.0)) + "%"))
}
ata(CK, "raf", sonra(f, 16.0))
Yok }
cal(f)
return Yok
}
val cookAsk_f = Fn { a_ -> cookAsk(a_.al(0)) }

fun cookStop(): Any? {
var g: Any? = ob(CK, "g")
if ((!dogru(g) || dogru(ob(g, "done")))) {
return Yok
}
var C: Any? = ob(GAME, "chef")
var D: Any? = ob(DISH, ob(g, "k"))
if ((dogru(say(ob(dishMiss(ob(g, "k")), "length"))) || (say(ob(ob(C, "p"), "length")) >= say(ob(C, "pots"))))) {
ata(CK, "g", null)
return renderChef()
}
var d: Any? = kotlin.math.abs((say(ob(g, "x")) - say(ob(g, "z"))))
var r: Any? = (if (kiyas("<=", d, ob(g, "w"))) 2.0 else (if ((say(d) <= (say(ob(g, "w")) * 2.6))) 1.0 else 0.0))
ata(g, "done", 1.0)
ata(g, "r", r)
d136@ for (e136 in anahtarlar(ob(D, "ing"))) {
var q: Any? = e136
ata(ob(GAME, "inventory"), q, say(ob(ob(GAME, "inventory"), q)) - (say(ob(ob(D, "ing"), q))))
}
var ms: Any? = (say(dishMs(ob(g, "k"))) * (if (dogru(r)) 1.0 else 1.4))
cm(ob(C, "p"), "push", nes("r", ob(g, "k"), "ms", ms, "end", art(simdi(), ms), "n", (if (es(r, 2.0)) 3.0 else 2.0), "q", r))
if (es(r, 2.0)) {
arttir(C, "tam", 1.0, false)
jobHit("tam")
}
playSystemBeep((if (dogru(r)) "high" else "normal"))
haptic((if (es(r, 2.0)) "success" else "click"))
updateUI()
saveGame()
renderChef()
sonra(Fn f137@{ a_ -> 
ata(CK, "g", null)
renderChef()
Yok }, 1500.0)
return Yok
}
val cookStop_f = Fn { a_ -> cookStop() }

fun cookBack(): Any? {
ata(CK, "g", null)
playSystemBeep("click")
renderChef()
return Yok
}
val cookBack_f = Fn { a_ -> cookBack() }

fun potTake(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var i: Any? = a0_
var el: Any? = a1_
var C: Any? = ob(GAME, "chef")
var p: Any? = ob(ob(C, "p"), i)
if (!dogru(potReady(p))) {
return Yok
}
cm(ob(C, "p"), "splice", i, 1.0)
ata(ob(GAME, "inventory"), ob(p, "r"), art(veya(ob(ob(GAME, "inventory"), ob(p, "r"))) { 0.0 }, ob(p, "n")))
ata(ob(C, "made"), ob(p, "r"), art(veya(ob(ob(C, "made"), ob(p, "r"))) { 0.0 }, 1.0))
ata(C, "tot", art(ob(C, "tot"), ob(p, "n")))
var v: Any? = (say(itemValue(ob(p, "r"))) * say(ob(p, "n")))
addXP(kotlin.math.ceil(((say(v) * 0.01) + kotlin.math.sqrt(say(v)))))
jobHit("pis", ob(p, "n"))
raceHit("pis", ob(p, "n"))
trackQuest("produce", ob(p, "n"))
playSystemBeep("coin")
floatAt(el, ("+" + yaz(ob(p, "n")) + " " + yaz(ob(ob(DISH, ob(p, "r")), "name"))))
cm(G_World, "bump", chefId())
updateUI()
saveGame()
renderChef()
return Yok
}
val potTake_f = Fn { a_ -> potTake(a_.al(0), a_.al(1)) }

fun chefTakeAll(a0_: Any? = Yok): Any? {
var el: Any? = a0_
run {
var i: Any? = (say(ob(ob(ob(GAME, "chef"), "p"), "length")) - 1.0)
d138@ while ((say(i) >= 0.0)) {
potTake(i, el)
i = say(i) + -1.0
}
}
return Yok
}
val chefTakeAll_f = Fn { a_ -> chefTakeAll(a_.al(0)) }

fun chefId(): Any? {
var it: Any? = Yok
it = cm(ob(GAME, "items"), "find", Fn f139@{ a_ -> 
var q: Any? = a_.al(0)
return@f139 es(ob(q, "t"), "mutfak")
Yok })
return (if (dogru(it)) ("it:" + yaz(ob(it, "id"))) else "")
}
val chefId_f = Fn { a_ -> chefId() }

fun learnDish(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var c: Any? = ob(ob(DISH, k), "learn")
if (((dogru(ob(ob(ob(GAME, "chef"), "known"), k)) || dogru(dishLock(k))) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
ata(ob(ob(GAME, "chef"), "known"), k, 1.0)
playSystemBeep("high")
toast(("<b>" + yaz(ob(ob(DISH, k), "name")) + "</b>Tarifi artık biliyorsun"))
updateUI()
saveGame()
renderChef()
return Yok
}
val learnDish_f = Fn { a_ -> learnDish(a_.al(0)) }

fun ustaUp(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var c: Any? = ustaCost(k)
if (((kiyas(">=", dishLv(k), USTA_MAX) || kiyas("<", veya(ob(ob(ob(GAME, "chef"), "made"), k)) { 0.0 }, ustaNeed(k))) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
ata(ob(ob(GAME, "chef"), "lv"), k, art(dishLv(k), 1.0))
playSystemBeep("high")
toast(("<b>" + yaz(ob(ob(DISH, k), "name")) + ": ustalık " + yaz(dishLv(k)) + "</b>%15 daha pahalı satılır, daha çabuk pişer"))
updateUI()
saveGame()
renderChef()
return Yok
}
val ustaUp_f = Fn { a_ -> ustaUp(a_.al(0)) }

fun potBuy(): Any? {
var C: Any? = ob(GAME, "chef")
var c: Any? = ob(POT_COST, ob(C, "pots"))
if (((say(ob(C, "pots")) > 1.0) && (say(ob(GAME, "areaLvl")) < 9.0))) {
playSystemBeep("error")
return toast("<b>Üçüncü ocak</b>Çiftlik seviye 9 olunca açılır")
}
if ((!dogru(c) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
arttir(C, "pots", 1.0, false)
playSystemBeep("high")
toast("<b>Yeni ocak kuruldu</b>Aynı anda bir tarif daha pişer")
updateUI()
saveGame()
renderChef()
return Yok
}
val potBuy_f = Fn { a_ -> potBuy() }

fun renderChef(): Any? = Ekran.cagir("renderChef")
val renderChef_f = Fn { a_ -> renderChef() }

fun chefTick(): Any? {
if (!dogru(ob(GAME, "chef"))) {
return Yok
}
var now: Any? = simdi()
var n: Any? = say(ob(cm(ob(ob(GAME, "chef"), "p"), "filter", potReady_f), "length"))
var was: Any? = ob(chefTick_f, "n")
ata(chefTick_f, "n", n)
if (((!es(was, Yok)) && kiyas(">", n, was))) {
playSystemBeep("high")
if (!dogru(viewOpen("chef"))) {
toast("<b>Mutfakta yemek hazır</b>Ocaktan alıp tezgâha koy")
}
if ((!dogru(ob(CK, "g")) || dogru(ob(ob(CK, "g"), "done")))) {
return renderChef()
}
}
if (!dogru(viewOpen("chef"))) {
return Yok
}
cm(ob(ob(GAME, "chef"), "p"), "forEach", Fn f140@{ a_ -> 
var p: Any? = a_.al(0)
var i: Any? = a_.al(1)
var v: Any? = cm(G_document, "getElementById", ("pv" + yaz(i)))
var t: Any? = cm(G_document, "getElementById", ("pt" + yaz(i)))
if (dogru(v)) {
ata(ob(v, "style"), "strokeDashoffset", (100.0 - (enk(1.0, (1.0 - ((say(ob(p, "end")) - say(now)) / say(ob(p, "ms"))))) * 100.0)))
}
if (dogru(t)) {
ata(t, "textContent", durT(enb(0.0, (say(ob(p, "end")) - say(now)))))
}
Yok })
return Yok
}
val chefTick_f = Fn { a_ -> chefTick() }

fun stallLv(): Any? {
return ob(ob(GAME, "till"), "l")
}
val stallLv_f = Fn { a_ -> stallLv() }

fun shelfCount(): Any? {
return art(say(ob(cm(SHELF_LV, "filter", Fn f141@{ a_ -> 
var l: Any? = a_.al(0)
return@f141 kiyas(">=", ob(GAME, "areaLvl"), l)
Yok }), "length")), getSkillLevel("order_slot"))
}
val shelfCount_f = Fn { a_ -> shelfCount() }

fun smallK(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return es(k, "strawberry")
}
val smallK_f = Fn { a_ -> smallK(a_.al(0)) }

fun shelfCap(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var l: Any? = (if (a1_ === Yok) stallLv() else a1_)
return yuvarla(((25.0 + (9.0 * (say(l) - 1.0))) * (if (dogru(smallK(k))) 1.6 else 1.0)))
}
val shelfCap_f = Fn { a_ -> shelfCap(a_.al(0), a_.al(1)) }

fun hotBonus(): Any? {
return (1.4 + (0.05 * say(getSkillLevel("refresh_orders"))))
}
val hotBonus_f = Fn { a_ -> hotBonus() }

fun sellable(): Any? {
return cm(diz("strawberry", Yay(genel("Object.keys", KINDS)), Yay(cm(cm(BUILDINGS_DB, "filter", Fn f142@{ a_ -> 
var b: Any? = a_.al(0)
return@f142 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f143@{ a_ -> 
var b: Any? = a_.al(0)
return@f143 ob(b, "product")
Yok })), Yay(genel("Object.keys", DISH))), "filter", Fn f144@{ a_ -> 
var k: Any? = a_.al(0)
return@f144 veya(((!dogru(ob(KINDS, k)) && !dogru(ob(DISH, k))) || (say(ob(ob(GAME, "inventory"), k)) > 0.0))) { cm(ob(ob(GAME, "stall"), "s"), "some", Fn f145@{ a_ -> 
var s: Any? = a_.al(0)
return@f145 es(ob(s, "k"), k)
Yok }) }
Yok })
}
val sellable_f = Fn { a_ -> sellable() }

fun hotNow(): Any? {
var S: Any? = ob(GAME, "stall")
var i: Any? = kotlin.math.floor((simdi() / say(HOT_MS)))
if ((!dogru(ob(S, "hot")) || (!es(ob(ob(S, "hot"), "i"), i)))) {
var pool: Any? = Yok
pool = diz("strawberry", Yay(cm(cm(BUILDINGS_DB, "filter", Fn f146@{ a_ -> 
var b: Any? = a_.al(0)
return@f146 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f147@{ a_ -> 
var b: Any? = a_.al(0)
return@f147 ob(b, "product")
Yok })), Yay((if (dogru(countItem("mutfak"))) cm(cm(genel("Object.keys", DISH), "filter", Fn f148@{ a_ -> 
var k: Any? = a_.al(0)
return@f148 ob(ob(ob(GAME, "chef"), "known"), k)
Yok }), "slice", (-3.0)) else diz())))
var old: Any? = ve(ob(S, "hot")) { ob(ob(S, "hot"), "k") }
var L: Any? = Yok
L = (if ((say(ob(pool, "length")) > 1.0)) cm(pool, "filter", Fn f149@{ a_ -> 
var k: Any? = a_.al(0)
return@f149 !es(k, old)
Yok }) else pool)
ata(S, "hot", nes("i", i, "k", (if ((dogru(ob(S, "nextHot")) && dogru(cm(pool, "includes", ob(S, "nextHot"))))) ob(S, "nextHot") else ob(L, kotlin.math.floor((rastgele() * say(ob(L, "length"))))))))
ata(S, "nextHot", 0.0)
if ((dogru(old) && dogru(viewOpen("orders")))) {
toast(("<b>Rağbet değişti</b>Köylü şimdi " + yaz(ob(ob(ITEMS_INFO, ob(ob(S, "hot"), "k")), "name")) + " arıyor"))
}
}
return ob(ob(S, "hot"), "k")
}
val hotNow_f = Fn { a_ -> hotNow() }

fun hotLeft(): Any? {
return (say(HOT_MS) - (simdi() % say(HOT_MS)))
}
val hotLeft_f = Fn { a_ -> hotLeft() }

fun unitPrice(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var k: Any? = a0_
var p: Any? = (if (a1_ === Yok) 1.0 else a1_)
var hot: Any? = (if (a2_ === Yok) es(hotNow(), k) else a2_)
return enb(1.0, yuvarla((((((say(itemValue(k)) * 1.08) * say(art(art(art(art(art(art(art(art(1.0, ob(ob(RANKS_DB, ob(GAME, "rank")), "bonus")), (0.01 * say(getSkillLevel("sell_boost")))), (if (dogru(seferOn("izmir"))) 0.05 else 0.0)), (if (dogru(seferOn("istanbul"))) 0.1 else 0.0)), unAdd()), lvBonus(k)), beautyBonus()), (if ((dogru(perkOn("cemile")) && (es(k, "jam") || es(k, "pie")))) 0.05 else 0.0)))) * say(seasonPay(k))) * say(ob(ob(PRICE, p), 1.0))) * say((if (dogru(hot)) hotBonus() else 1.0)))))
}
val unitPrice_f = Fn { a_ -> unitPrice(a_.al(0), a_.al(1), a_.al(2)) }

fun slowV(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var v: Any? = (say(itemValue(k)) / say(marketBase()))
var r: Any? = veya(ob(VALUE_MULT, (if (dogru(ob(DISH, k))) "tatli" else "jam"))) { v }
return (us(say(v), 0.8) * us(say(r), 0.2))
}
val slowV_f = Fn { a_ -> slowV(a_.al(0)) }

fun lvBonus(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f150@{ a_ -> 
var q: Any? = a_.al(0)
return@f150 es(ob(q, "product"), k)
Yok })
var d: Any? = ve(b) { ob(ob(GAME, "producers"), ob(b, "id")) }
return (if (dogru(d)) (0.03 * (say(ob(d, "level")) - 1.0)) else 0.0)
}
val lvBonus_f = Fn { a_ -> lvBonus(a_.al(0)) }

fun unitMs(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var k: Any? = a0_
var p: Any? = (if (a1_ === Yok) 1.0 else a1_)
var hot: Any? = (if (a2_ === Yok) es(hotNow(), k) else a2_)
return (((((((if (dogru(smallK(k))) 6500.0 else ((if (dogru(ob(DISH, k))) 195.0 else 780.0) * say(slowV(k)))) / say((if (dogru(hot)) enb(1.0, say(ob(ob(PRICE, p), 2.0))) else ob(ob(PRICE, p), 2.0)))) / (if (dogru(hot)) 1.8 else 1.0)) / (if (dogru(getSkillLevel("crowd"))) 1.25 else 1.0)) / (if (kiyas("<", ob(GAME, "guide"), G_JOBS)) 4.0 else 1.0)) / (if ((dogru(buffOn("sat")) && !dogru(ob(offlineRun_f, "on")))) 2.0 else 1.0)) / (1.0 + (0.08 * (say(stallLv()) - 1.0))))
}
val unitMs_f = Fn { a_ -> unitMs(a_.al(0), a_.al(1), a_.al(2)) }

fun unitXp(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var u: Any? = a1_
return ((say(u) * 0.015) + (kotlin.math.sqrt(say(u)) * (if (dogru(smallK(k))) 0.5 else 0.7)))
}
val unitXp_f = Fn { a_ -> unitXp(a_.al(0), a_.al(1)) }

fun keepOf(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = art((if (dogru(smallK(k))) 40.0 else (if (dogru(ob(DISH, k))) 0.0 else 6.0)), needOf(k))
if (dogru(countItem("mutfak"))) {
d151@ for (e151 in anahtarlar(DISH)) {
var d: Any? = e151
if ((dogru(ob(ob(ob(GAME, "chef"), "known"), d)) && dogru(ob(ob(ob(DISH, d), "ing"), k)))) {
n = art(n, ob(ob(ob(DISH, d), "ing"), k))
}
}
}
d152@ for (e152 in yinele(BUILDINGS_DB)) {
var b: Any? = e152
var d: Any? = ob(ob(GAME, "producers"), ob(b, "id"))
if (!dogru(d)) {
continue@d152
}
if (dogru(ob(ob(b, "baseRecipe"), k))) {
n = art(n, (say(getRecipeCost(ob(b, "id"), k)) * 3.0))
}
if ((say(ob(d, "level")) < 10.0)) {
if (es(ob(ob(b, "upgrade"), "item"), k)) {
n = art(n, upDisc((say(ob(ob(b, "upgrade"), "itemAmt")) * say(ob(d, "level")))))
}
if (es(ob(ob(b, "upgrade"), "raw"), k)) {
n = art(n, upDisc((say(ob(ob(b, "upgrade"), "rawAmt")) * say(ob(d, "level")))))
}
}
}
return n
}
val keepOf_f = Fn { a_ -> keepOf(a_.al(0)) }

fun stallRun(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var ms: Any? = a0_
var live: Any? = a1_
var S: Any? = ob(GAME, "stall")
var gold: Any? = 0.0
var cnt: Any? = 0.0
ata(S, "t", simdi())
cm(cm(ob(S, "s"), "slice", 0.0, shelfCount()), "forEach", Fn f153@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(ob(s, "k"))) {
return@f153 Yok
}
var cap: Any? = shelfCap(ob(s, "k"))
var inv: Any? = Yok
inv = Fn f154@{ a_ -> 
return@f154 enb(0.0, (say(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }) - say(keepOf(ob(s, "k")))))
Yok }
var tgt: Any? = enk(say(cap), say(veya(ob(s, "m")) { wantOf(s) }))
var half: Any? = Yok
half = Fn f155@{ a_ -> 
return@f155 enk(say(cal(inv)), kotlin.math.floor((say(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }) / 2.0)))
Yok }
if ((((((dogru(live) && dogru(ob(S, "auto"))) && !dogru(ob(S, "rest"))) && !dogru(ob(s, "off"))) && (say(ob(s, "n")) < (say(tgt) * 0.5))) && (say(cal(half)) > 0.0))) {
var q: Any? = enk((say(tgt) - say(ob(s, "n"))), say(cal(half)))
ata(s, "n", art(ob(s, "n"), q))
ata(ob(GAME, "inventory"), ob(s, "k"), say(ob(ob(GAME, "inventory"), ob(s, "k"))) - (say(q)))
updateUI()
}
var hot: Any? = (if (dogru(live)) es(hotNow(), ob(s, "k")) else false)
var iv: Any? = unitMs(ob(s, "k"), ob(s, "p"), hot)
var extra: Any? = (if ((((!dogru(live) && dogru(ob(S, "auto"))) && !dogru(ob(S, "rest"))) && !dogru(ob(s, "off")))) cal(half) else 0.0)
var have: Any? = art(ob(s, "n"), extra)
if ((say(have) <= 0.0)) {
ata(s, "a", 0.0)
return@f153 Yok
}
ata(s, "a", art(veya(ob(s, "a")) { 0.0 }, ms))
var q: Any? = enk(say(have), kotlin.math.floor((say(ob(s, "a")) / say(iv))))
if ((say(q) <= 0.0)) {
return@f153 Yok
}
ata(s, "a", (if (kiyas(">=", q, have)) 0.0 else (say(ob(s, "a")) - (say(q) * say(iv)))))
var fromShelf: Any? = enk(say(ob(s, "n")), say(q))
ata(s, "n", say(ob(s, "n")) - (say(fromShelf)))
if (kiyas(">", q, fromShelf)) {
ata(ob(GAME, "inventory"), ob(s, "k"), say(ob(ob(GAME, "inventory"), ob(s, "k"))) - ((say(q) - say(fromShelf))))
}
if ((!dogru(live) && dogru(extra))) {
var r: Any? = enb(0.0, enk((say(tgt) - say(ob(s, "n"))), say(cal(half))))
ata(s, "n", art(ob(s, "n"), r))
ata(ob(GAME, "inventory"), ob(s, "k"), say(ob(ob(GAME, "inventory"), ob(s, "k"))) - (say(r)))
}
var u: Any? = unitPrice(ob(s, "k"), ob(s, "p"), hot)
ata(S, "cash", art(ob(S, "cash"), (say(u) * say(q))))
ata(S, "xp", art(ob(S, "xp"), (say(unitXp(ob(s, "k"), u)) * say(q))))
gold = art(gold, (say(u) * say(q)))
cnt = art(cnt, q)
if (dogru(live)) {
if (dogru(hot)) {
jobHit("rag", q)
}
if (es(ob(s, "p"), 2.0)) {
jobHit("pah", q)
}
}
if (((say(ob(s, "n")) <= 0.0) && (say(fromShelf) > 0.0))) {
jobHit("bos")
}
raceHit("sat", (if (dogru(smallK(ob(s, "k")))) (say(q) * 0.5) else q))
var w: Any? = 1.0
ata(ob(GAME, "stats"), "sold", art(veya(ob(ob(GAME, "stats"), "sold")) { 0.0 }, (say(q) * say(w))))
ata(S, "w", art(veya(ob(S, "w")) { 0.0 }, (say(q) * say(w))))
if (dogru(live)) {
cm(G_World, "sale", i, (say(u) * say(q)))
}
Yok })
if ((say(ob(S, "w")) >= 1.0)) {
var f: Any? = kotlin.math.floor(say(ob(S, "w")))
ata(S, "w", say(ob(S, "w")) - (say(f)))
trackQuest("sell_order", f)
}
return diz(gold, cnt)
}
val stallRun_f = Fn { a_ -> stallRun(a_.al(0), a_.al(1)) }

fun stallTick(): Any? {
var S: Any? = ob(GAME, "stall")
var d: Any? = (simdi() - say(ob(S, "t")))
if (dogru(inTutorialG())) {
ata(S, "t", simdi())
return Yok
}
if ((say(d) > 45000.0)) {
return Yok
}
d156@ for (e156 in yinele(ob(S, "s"))) {
var s: Any? = e156
if ((dogru(ob(s, "k")) && (say(ob(s, "n")) > 0.0))) {
var q: Any? = enk(say(ob(s, "n")), kotlin.math.ceil((say(needOf(ob(s, "k"))) - say(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }))))
if ((say(q) > 0.0)) {
ata(s, "n", say(ob(s, "n")) - (say(q)))
ata(ob(GAME, "inventory"), ob(s, "k"), art(ob(ob(GAME, "inventory"), ob(s, "k")), q))
toast(("<b>" + yaz(fmtN(q)) + " " + yaz(ob(ob(ITEMS_INFO, ob(s, "k")), "name")) + " raftan alındı</b>Bekleyen iş için ayrıldı"))
updateUI()
}
}
}
stallRun(d, true)
if (dogru(viewOpen("orders"))) {
paintStall()
}
return Yok
}
val stallTick_f = Fn { a_ -> stallTick() }

fun wantOf(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return enb(1.0, enk(kotlin.math.ceil((say(shelfCap(ob(s, "k"))) * 0.7)), kotlin.math.ceil((say(perMin(s)) * (if (dogru(smallK(ob(s, "k")))) 3.0 else 10.0)))))
}
val wantOf_f = Fn { a_ -> wantOf(a_.al(0)) }

fun roomOf(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return enb(0.0, enk((say(shelfCap(ob(s, "k"))) - say(ob(s, "n"))), say(freeOf(ob(s, "k")))))
}
val roomOf_f = Fn { a_ -> roomOf(a_.al(0)) }

fun askOf(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return enb(0.0, enk(say(roomOf(s)), (say(wantOf(s)) - say(ob(s, "n")))))
}
val askOf_f = Fn { a_ -> askOf(a_.al(0)) }

fun pickOf(a0_: Any? = Yok): Any? {
var s: Any? = a0_
var r: Any? = roomOf(s)
return (if ((say(r) <= 0.0)) 0.0 else enb(1.0, enk(say(r), say(veya(veya(ob(s, "q")) { askOf(s) }) { 1.0 }))))
}
val pickOf_f = Fn { a_ -> pickOf(a_.al(0)) }

fun shelfQty(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var i: Any? = a0_
var d: Any? = a1_
var s: Any? = ob(ob(ob(GAME, "stall"), "s"), i)
var r: Any? = roomOf(s)
var k: Any? = (if ((say(r) > 40.0)) 5.0 else 1.0)
var q: Any? = pickOf(s)
q = (if (es(d, "ist")) askOf(s) else (if (es(d, "hep")) r else (if ((say(k) > 1.0)) ((if ((say(d) > 0.0)) (kotlin.math.floor((say(q) / say(k))) + 1.0) else (kotlin.math.ceil((say(q) / say(k))) - 1.0)) * say(k)) else art(q, d))))
ata(s, "q", enb(1.0, enk(say(r), say(q))))
playSystemBeep("click")
renderStall()
return Yok
}
val shelfQty_f = Fn { a_ -> shelfQty(a_.al(0), a_.al(1)) }

fun shelfFill(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var i: Any? = a0_
var n: Any? = a1_
var s: Any? = ob(ob(ob(GAME, "stall"), "s"), i)
if ((!dogru(s) || !dogru(ob(s, "k")))) {
return Yok
}
var q: Any? = enk(say(roomOf(s)), say(veya(n) { pickOf(s) }))
if ((say(q) <= 0.0)) {
return playSystemBeep("error")
}
ata(s, "off", 0.0)
ata(s, "n", art(ob(s, "n"), q))
ata(s, "m", ob(s, "n"))
ata(s, "q", 0.0)
ata(ob(GAME, "inventory"), ob(s, "k"), say(ob(ob(GAME, "inventory"), ob(s, "k"))) - (say(q)))
playSystemBeep("plop")
updateUI()
saveGame()
renderStall()
return Yok
}
val shelfFill_f = Fn { a_ -> shelfFill(a_.al(0), a_.al(1)) }

fun fillAll(): Any? {
var t: Any? = 0.0
cm(cm(ob(ob(GAME, "stall"), "s"), "slice", 0.0, shelfCount()), "forEach", Fn f157@{ a_ -> 
var s: Any? = a_.al(0)
if (!dogru(ob(s, "k"))) {
return@f157 Yok
}
var q: Any? = askOf(s)
if ((say(q) > 0.0)) {
ata(s, "off", 0.0)
ata(s, "n", art(ob(s, "n"), q))
ata(s, "m", ob(s, "n"))
ata(s, "q", 0.0)
ata(ob(GAME, "inventory"), ob(s, "k"), say(ob(ob(GAME, "inventory"), ob(s, "k"))) - (say(q)))
t = art(t, q)
}
Yok })
playSystemBeep((if (dogru(t)) "plop" else "error"))
if (dogru(t)) {
toast(("<b>" + yaz(fmtN(t)) + " ürün rafta</b>Köylünün istediği kadar kondu"))
}
updateUI()
saveGame()
renderStall()
return Yok
}
val fillAll_f = Fn { a_ -> fillAll() }

fun shelfPrice(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var i: Any? = a0_
var p: Any? = a1_
ata(ob(ob(ob(GAME, "stall"), "s"), i), "p", p)
ata(ob(ob(ob(GAME, "stall"), "s"), i), "a", 0.0)
playSystemBeep("click")
saveGame()
renderStall()
return Yok
}
val shelfPrice_f = Fn { a_ -> shelfPrice(a_.al(0), a_.al(1)) }

fun shelfPick(a0_: Any? = Yok): Any? {
var i: Any? = a0_
ata(SV, "pick", (if (es(ob(SV, "pick"), i)) (-1.0) else i))
playSystemBeep("click")
renderStall()
if ((say(ob(SV, "pick")) >= 0.0)) {
ata(cm(G_document, "getElementById", "sheet-body"), "scrollTop", 0.0)
}
return Yok
}
val shelfPick_f = Fn { a_ -> shelfPick(a_.al(0)) }

fun shelfSet(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var s: Any? = ob(ob(ob(GAME, "stall"), "s"), ob(SV, "pick"))
if (!dogru(s)) {
return Yok
}
if ((dogru(ob(s, "k")) && dogru(ob(s, "n")))) {
ata(ob(GAME, "inventory"), ob(s, "k"), art(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }, ob(s, "n")))
}
genel("Object.assign", s, nes("k", k, "n", 0.0, "a", 0.0, "off", 0.0, "q", 0.0, "m", 0.0))
ata(SV, "pick", (-1.0))
playSystemBeep("click")
updateUI()
saveGame()
renderStall()
return Yok
}
val shelfSet_f = Fn { a_ -> shelfSet(a_.al(0)) }

fun hireSeller(): Any? {
var S: Any? = ob(GAME, "stall")
if (dogru(ob(S, "auto"))) {
ata(S, "rest", !dogru(ob(S, "rest")))
playSystemBeep("click")
} else {
if ((kiyas("<", ob(GAME, "money"), AUTO_COST) || (say(ob(GAME, "areaLvl")) < 3.0))) {
return playSystemBeep("error")
}
addMoney((-say(AUTO_COST)))
ata(S, "auto", 1.0)
playSystemBeep("high")
toast("<b>Tezgâhtar işe başladı</b>Boşalan rafları çantandan doldurur")
}
saveGame()
renderStall()
return Yok
}
val hireSeller_f = Fn { a_ -> hireSeller() }

fun stallView(): Any? {
return cm(cm(cm(ob(ob(GAME, "stall"), "s"), "slice", 0.0, shelfCount()), "filter", Fn f158@{ a_ -> 
var s: Any? = a_.al(0)
return@f158 ve(ob(s, "k")) { (say(ob(s, "n")) > 0.0) }
Yok }), "map", Fn f159@{ a_ -> 
var s: Any? = a_.al(0)
return@f159 nes("type", ob(s, "k"), "amount", ob(s, "n"), "ok", es(hotNow(), ob(s, "k")))
Yok })
}
val stallView_f = Fn { a_ -> stallView() }

fun stallSub(): Any? {
var L: Any? = stallView()
return (if (dogru(say(ob(L, "length")))) ("" + yaz(fmtN(cm(L, "reduce", Fn f160@{ a_ -> 
var a: Any? = a_.al(0)
var s: Any? = a_.al(1)
return@f160 art(a, ob(s, "amount"))
Yok }, 0.0))) + " ürün satışta") else "Tezgâh boş")
}
val stallSub_f = Fn { a_ -> stallSub() }

fun stallNote(): Any? {
return ve(ve(tillOn()) { !dogru(say(ob(stallView(), "length"))) }) { cm(cm(ob(ob(GAME, "stall"), "s"), "slice", 0.0, shelfCount()), "some", Fn f161@{ a_ -> 
var s: Any? = a_.al(0)
return@f161 (if (dogru(ob(s, "k"))) ((say(ob(s, "n")) < 1.0) && (say(freeOf(ob(s, "k"))) > 0.0)) else cm(sellable(), "some", Fn f162@{ a_ -> 
var k: Any? = a_.al(0)
return@f162 ((say(freeOf(k)) > 5.0) && !dogru(cm(ob(ob(GAME, "stall"), "s"), "some", Fn f164@{ a_ -> 
var q: Any? = a_.al(0)
return@f164 es(ob(q, "k"), k)
Yok })))
Yok }))
Yok }) }
}
val stallNote_f = Fn { a_ -> stallNote() }

fun perMin(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return (60000.0 / say(unitMs(ob(s, "k"), ob(s, "p"))))
}
val perMin_f = Fn { a_ -> perMin(a_.al(0)) }

fun cutT(a0_: Any? = Yok): Any? {
var m: Any? = a0_
return (if ((say(m) >= 60.0)) ("" + yaz(kotlin.math.floor((say(m) / 60.0))) + " sa " + yaz(yuvarla((say(m) % 60.0))) + " dk") else (if ((say(m) >= 1.0)) ("" + yaz(yuvarla(say(m))) + " dk") else ("" + yaz(enb(1.0, yuvarla((say(m) * 60.0)))) + " sn")))
}
val cutT_f = Fn { a_ -> cutT(a_.al(0)) }

fun renderStall(): Any? = Ekran.cagir("renderStall")
val renderStall_f = Fn { a_ -> renderStall() }

fun paintStall(): Any? = Ekran.cagir("paintStall")
val paintStall_f = Fn { a_ -> paintStall() }

fun stallInit(): Any? {
ata(ob(GAME, "stats"), "sold", (if (es(ob(ob(GAME, "stats"), "sold"), Yok)) (say(veya(ob(ob(GAME, "stats"), "orders")) { 0.0 }) * 10.0) else ob(ob(GAME, "stats"), "sold")))
if ((dogru(ob(GAME, "stall")) && dogru(ob(ob(GAME, "stall"), "s")))) {
ata(GAME, "orders", diz())
return Yok
}
var old: Any? = (if ((dogru(ob(GAME, "till")) && dogru(ob(GAME, "lastSave")))) kotlin.math.floor((enk((120.0 + (40.0 * (say(veya(ob(ob(GAME, "till"), "l")) { 1.0 }) - 1.0))), (enb(0.0, (simdi() - say(ob(ob(GAME, "till"), "t")))) / 60000.0)) * say(oldTill()))) else 0.0)
ata(GAME, "stall", nes("s", diz(), "cash", old, "xp", 0.0, "t", simdi(), "auto", 0.0))
var L: Any? = Yok
L = diz("strawberry", Yay(cm(cm(cm(BUILDINGS_DB, "filter", Fn f165@{ a_ -> 
var b: Any? = a_.al(0)
return@f165 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f166@{ a_ -> 
var b: Any? = a_.al(0)
return@f166 ob(b, "product")
Yok }), "reverse")))
run {
var i: Any? = 0.0
d167@ while ((say(i) < 2.0)) {
cm(ob(ob(GAME, "stall"), "s"), "push", nes("k", veya(ob(L, i)) { "" }, "n", 0.0, "p", 1.0, "a", 0.0))
i = say(i) + 1.0
}
}
ata(GAME, "orders", diz())
if ((say(ob(GAME, "totalCells")) > 5.0)) {
ata(ob(GAME, "stall"), "tell", 1.0)
}
return Yok
}
val stallInit_f = Fn { a_ -> stallInit() }

fun stallTell(): Any? = Ekran.cagir("stallTell")
val stallTell_f = Fn { a_ -> stallTell() }

fun offlineRun(a0_: Any? = Yok): Any? {
var diff: Any? = a0_
ata(offlineRun_f, "last", simdi())
var ms: Any? = enk(say(diff), say(OFF_MAX))
var R: Any? = diz()
if ((say(ms) < 10000.0)) {
return R
}
ata(offlineRun_f, "on", true)
try {
offlineDo(ms, R)
} finally {
ata(offlineRun_f, "on", false)
}
updateUI()
return R
}
val offlineRun_f = Fn { a_ -> offlineRun(a_.al(0)) }

fun offlineDo(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var ms: Any? = a0_
var R: Any? = a1_
if ((dogru(helperOn("ekici")) && dogru(helperOn("toplayici")))) {
var lv: Any? = enk(say(ob(ob(GAME, "helpers"), "ekici")), say(ob(ob(GAME, "helpers"), "toplayici")))
var per: Any? = enb((3.4 / (1.0 + (0.35 * (say(lv) - 1.0)))), (14.0 / enb(1.0, say(ob(GAME, "totalCells")))))
var n: Any? = enk(say(art(ob(ob(GAME, "inventory"), "seed"), kotlin.math.floor(((say(ob(GAME, "money")) * 0.1) / say(getSeedCost(1.0)))))), kotlin.math.floor((((say(ms) / 1000.0) / say(per)) * 0.5)))
if ((say(n) > 0.0)) {
var own: Any? = enk(say(n), say(ob(ob(GAME, "inventory"), "seed")))
ata(ob(GAME, "inventory"), "seed", say(ob(ob(GAME, "inventory"), "seed")) - (say(own)))
ata(GAME, "money", say(ob(GAME, "money")) - (((say(n) - say(own)) * say(getSeedCost(1.0)))))
var got: Any? = (say(n) * say(landYield()))
ata(ob(GAME, "inventory"), "strawberry", art(ob(ob(GAME, "inventory"), "strawberry"), got))
ata(GAME, "harvestCount", art(ob(GAME, "harvestCount"), n))
addXP((say(n) * 5.0))
gainWork("ekici", n)
gainWork("toplayici", n)
cm(R, "push", diz(ob(ob(ITEMS_INFO, "strawberry"), "icon"), "Çilek", got, ("" + yaz(fmtN(n)) + " tohum ekildi")))
}
}
d168@ for (e168 in yinele(BUILDINGS_DB)) {
var def: Any? = e168
var id: Any? = ob(def, "id")
var d: Any? = ob(ob(GAME, "producers"), id)
if (((!dogru(d) || dogru(ob(d, "upgrading"))) || (!dogru(ob(d, "auto")) && !(say(ob(d, "q")) > 0.0)))) {
continue@d168
}
var c: Any? = kotlin.math.floor((say(ms) / say(prodMs(id))))
if (!dogru(ob(d, "auto"))) {
c = enk(say(c), say(ob(d, "q")))
}
d169@ for (e169 in anahtarlar(ob(def, "baseRecipe"))) {
var k: Any? = e169
c = enk(say(c), kotlin.math.floor((say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }) / say(getRecipeCost(id, k)))))
}
if (!dogru(ob(d, "autoCollect"))) {
c = enk(say(c), kotlin.math.floor(((say(ob(d, "maxStorage")) - say(ob(d, "storage"))) / say(ob(def, "output")))))
}
if ((say(c) <= 0.0)) {
continue@d168
}
d170@ for (e170 in anahtarlar(ob(def, "baseRecipe"))) {
var k: Any? = e170
ata(ob(GAME, "inventory"), k, say(ob(ob(GAME, "inventory"), k)) - ((say(getRecipeCost(id, k)) * say(c))))
}
var out: Any? = (say(c) * say(ob(def, "output")))
if (dogru(ob(d, "auto"))) {
gainWork((yaz(id) + "_p"), c)
} else {
ata(d, "q", say(ob(d, "q")) - (say(c)))
}
if (dogru(ob(d, "autoCollect"))) {
gainWork((yaz(id) + "_t"), c)
ata(ob(GAME, "inventory"), ob(def, "product"), art(veya(ob(ob(GAME, "inventory"), ob(def, "product"))) { 0.0 }, out))
addXP((say(c) * (5.0 + (3.0 * say(getSkillLevel("xp_prod"))))))
} else {
ata(d, "storage", art(ob(d, "storage"), out))
}
cm(R, "push", diz(ob(ob(ITEMS_INFO, ob(def, "product")), "icon"), ob(ob(ITEMS_INFO, ob(def, "product")), "name"), out, (if (dogru(ob(d, "autoCollect"))) "Çantanda" else "Depoda bekliyor")))
}
run {
var q: Any? = stallRun((say(ms) * (if (dogru(getSkillLevel("nightw"))) 1.5 else 1.0)))
if (dogru(ob(q, 1.0))) {
cm(R, "push", diz(COIN, "Tezgâh satışı", ob(q, 0.0), ("" + yaz(fmtN(ob(q, 1.0))) + " ürün satıldı, kasada")))
}
}
return Yok
}
val offlineDo_f = Fn { a_ -> offlineDo(a_.al(0), a_.al(1)) }
