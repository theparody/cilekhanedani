// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun dayKey(a0_: Any? = Yok): Any? {
var d: Any? = a0_
return ("" + yaz(cm(d, "getFullYear")) + "-" + yaz(art(cm(d, "getMonth"), 1.0)) + "-" + yaz(cm(d, "getDate")))
}
val dayKey_f = Fn { a_ -> dayKey(a_.al(0)) }

fun checkDaily(): Any? {
var now: Any? = Tarih()
var today: Any? = dayKey(now)
if (!dogru(ob(GAME, "daily"))) {
if (((dogru(guiding()) || ((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0))) || (es(ob(GAME, "tutorialStep"), 0.0) && es(ob(GAME, "fixedQuestIndex"), 0.0)))) {
return Yok
}
ata(GAME, "daily", nes("d", "", "s", 0.0))
}
if (es(ob(ob(GAME, "daily"), "d"), today)) {
return Yok
}
var y: Any? = Tarih(now)
cm(y, "setDate", (say(cm(y, "getDate")) - 1.0))
var s: Any? = (if (es(ob(ob(GAME, "daily"), "d"), dayKey(y))) (say(ob(ob(GAME, "daily"), "s")) % 7.0) else 0.0)
var amt: Any? = Yok
amt = Fn f235@{ a_ -> 
var r: Any? = a_.al(0)
return@f235 (yuvarla(((say(marketBase()) * say(ob(r, "m"))) / 10.0)) * 10.0)
Yok }
whenFree(Fn f236@{ a_ -> 
return@f236 showModal("Günlük Ödül", ("<p>Her gün gel, ödül büyüsün.</p><div class=\"daily\">" + yaz(cm(cm(DAILY, "map", Fn f237@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f237 ("<div class=\"" + (if (kiyas("<", i, s)) "got" else (if (es(i, s)) "now" else "")) + "\"><small>" + yaz(art(i, 1.0)) + ". gün</small>" + yaz(COIN) + "<b>" + yaz(fmtN(cal(amt, r))) + "</b>" + (if (dogru(ob(r, "seed"))) ("<small>+" + yaz(ob(r, "seed")) + " tohum</small>") else "") + "</div>")
Yok }), "join", "")) + "</div>"), diz(nes("text", "Ödülü Al", "bg", "#3d9142", "fn", Fn f238@{ a_ -> 
if (es(ob(ob(GAME, "daily"), "d"), today)) {
return@f238 Yok
}
var r: Any? = ob(DAILY, s)
ata(GAME, "daily", nes("d", today, "s", art(s, 1.0)))
addMoney(cal(amt, r))
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), veya(ob(r, "seed")) { 0.0 }))
playSystemBeep("high")
updateUI()
saveGame()
Yok })))
Yok })
return Yok
}
val checkDaily_f = Fn { a_ -> checkDaily() }

fun whenFree(a0_: Any? = Yok): Any? {
var fn: Any? = a0_
if ((dogru(cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "contains", "open")) || dogru(cm(ob(cm(G_document, "getElementById", "endgame-screen"), "classList"), "contains", "open")))) {
return sonra(Fn f239@{ a_ -> 
return@f239 whenFree(fn)
Yok }, 700.0)
}
cal(fn)
return Yok
}
val whenFree_f = Fn { a_ -> whenFree(a_.al(0)) }

fun guiding(): Any? {
return kiyas("<", ob(GAME, "guide"), G_END)
}
val guiding_f = Fn { a_ -> guiding() }

fun sheetOn(): Any? {
return cm(ob(ob(G_document, "body"), "classList"), "contains", "sheet-open")
}
val sheetOn_f = Fn { a_ -> sheetOn() }

fun S_id(a0_: Any? = Yok): Any? {
var i: Any? = a0_
return cm(G_document, "getElementById", i)
}
val S_id_f = Fn { a_ -> S_id(a_.al(0)) }

fun lblEl(a0_: Any? = Yok): Any? {
var i: Any? = a0_
return cm(G_World, "labelEl", i)
}
val lblEl_f = Fn { a_ -> lblEl(a_.al(0)) }

fun guideInit(): Any? {
ata(GAME, "hints", veya(ob(GAME, "hints")) { nes() })
if (es(ob(GAME, "guide"), Yok)) {
var eski: Any? = (((say(ob(GAME, "harvestCount")) > 0.0) || (say(ob(ob(GAME, "farm"), "length")) > 1.0)) || (say(ob(GAME, "totalCells")) > 1.0))
ata(GAME, "guide", (if (dogru(eski)) (if (((say(ob(GAME, "fixedQuestIndex")) >= 6.0) || (say(ob(GAME, "harvestCount")) > 30.0))) G_END else G_JOBS) else 0.0))
if ((say(ob(GAME, "harvestCount")) > 100.0)) {
d307@ for (e307 in yinele(HINTS)) {
var h: Any? = e307
if (!dogru(cm(diz("yaris", "mutfak", "fidanlik", "sefer", "tezgahtar"), "includes", ob(h, 0.0)))) {
ata(ob(GAME, "hints"), ob(h, 0.0), 1.0)
}
}
}
}
if (((say(ob(GAME, "fixedQuestIndex")) < 6.0) || (say(ob(GAME, "tutorialStep")) < 10.0))) {
ata(GAME, "tutorialStep", 10.0)
ata(GAME, "fixedQuestIndex", enb(6.0, say(ob(GAME, "fixedQuestIndex"))))
ata(GAME, "activeQuest", null)
}
if (dogru(guiding())) {
ata(ob(GAME, "flags"), "tips3d", true)
ata(ob(GAME, "flags"), "tipsOb", true)
}
return Yok
}
val guideInit_f = Fn { a_ -> guideInit() }

fun guideGo(a0_: Any? = Yok): Any? {
var n: Any? = a0_
ata(GAME, "guide", n)
ata(CO, "st", 0.0)
saveGame()
if ((say(n) >= say(ob(GUIDE, "length")))) {
guideEnd()
} else {
var s: Any? = ob(GUIDE, n)
if (dogru(ob(s, "on"))) {
cm(s, "on")
}
guideTick()
}
return Yok
}
val guideGo_f = Fn { a_ -> guideGo(a_.al(0)) }

fun guideEnd(a0_: Any? = Yok): Any? {
var skip: Any? = a0_
ata(GAME, "guide", G_END)
coachHide()
var m: Any? = 150.0
addMoney(m)
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), 10.0))
if (dogru(skip)) {
ata(ob(GAME, "flags"), "storyIntro", veya(ob(ob(GAME, "flags"), "storyIntro")) { false })
if (!dogru(ob(ob(GAME, "flags"), "gGift"))) {
ata(ob(GAME, "flags"), "gGift", 1.0)
ata(ob(GAME, "inventory"), "strawberry", art(ob(ob(GAME, "inventory"), "strawberry"), 9.0))
}
}
ata(CO, "last", (simdi() + (if (dogru(skip)) 4000.0 else (-15000.0))))
toast(("<b>" + (if (dogru(skip)) "Öğretici geçildi" else "İşi öğrendin") + "</b>+" + yaz(m) + " altın, +10 tohum. Sıradaki hedefin solda yazıyor"))
playSystemBeep("high")
updateUI()
saveGame()
return Yok
}
val guideEnd_f = Fn { a_ -> guideEnd(a_.al(0)) }

fun guideSkip(): Any? {
playSystemBeep("click")
cm(G_World, "cancelPlace")
cm(G_World, "closeSheet")
guideEnd(true)
return Yok
}
val guideSkip_f = Fn { a_ -> guideSkip() }

fun hintDone(): Any? {
if (!dogru(ob(CO, "h"))) {
return Yok
}
ata(ob(GAME, "hints"), ob(ob(CO, "h"), 0.0), 1.0)
ata(CO, "h", null)
ata(CO, "last", simdi())
playSystemBeep("click")
coachHide()
saveGame()
return Yok
}
val hintDone_f = Fn { a_ -> hintDone() }

fun coachHide(): Any? = Ekran.cagir("coachHide")
val coachHide_f = Fn { a_ -> coachHide() }

fun coachShow(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? = Ekran.cagir("coachShow", a0_, a1_, a2_, a3_, a4_)
val coachShow_f = Fn { a_ -> coachShow(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun guideTick(): Any? {
run {
var c: Any? = ob(ob(G_document, "body"), "classList")
cm(c, "toggle", "guiding", guiding())
cm(c, "toggle", "g-shop", es(ob(GAME, "guide"), 7.0))
}
if ((dogru(S_id("splash-screen")) && (!es(ob(ob(S_id("splash-screen"), "style"), "display"), "none")))) {
return Yok
}
var modal: Any? = cm(ob(S_id("custom-modal"), "classList"), "contains", "open")
if (dogru(guiding())) {
if (((dogru(dlgOpen()) || dogru(modal)) || dogru(ob(MK, "on")))) {
return coachHide()
}
var s: Any? = ob(GUIDE, ob(GAME, "guide"))
if (!dogru(s)) {
return Yok
}
if (!dogru(ob(CO, "st"))) {
ata(CO, "st", 1.0)
if (dogru(ob(s, "on"))) {
cm(s, "on")
}
if (es(ob(GAME, "guide"), 0.0)) {
return Yok
}
}
if (dogru(cm(s, "ok"))) {
return guideGo(art(ob(GAME, "guide"), 1.0))
}
var t: Any? = (if (es(turu(ob(s, "t")), "function")) cm(s, "t") else ob(s, "t"))
if (dogru(t)) {
coachShow("cemile", t, ve(ob(s, "at")) { cm(s, "at") }, "<button class=\"co-x\" onclick=\"guideSkip()\">Atla</button>", ob(GAME, "guide"))
}
return Yok
}
if (dogru(ob(CO, "h"))) {
if ((((((dogru(cm(ob(CO, "h"), 4.0)) && !dogru(modal)) && !dogru(dlgOpen())) && !dogru(ob(G_World, "placing"))) && !dogru(ob(CT, "on"))) && !dogru(fish))) {
if (dogru(sheetOn())) {
ata(ob(GAME, "hints"), ob(ob(CO, "h"), 0.0), 1.0)
ata(CO, "h", null)
ata(CO, "last", simdi())
return coachHide()
}
return coachShow(ob(ob(CO, "h"), 1.0), ob(ob(CO, "h"), 2.0), ve(ob(ob(CO, "h"), 3.0)) { cm(ob(CO, "h"), 3.0) }, "<button class=\"co-k\" onclick=\"hintDone()\">Tamam</button>")
}
if (!dogru(cm(ob(CO, "h"), 4.0))) {
ata(ob(GAME, "hints"), ob(ob(CO, "h"), 0.0), 1.0)
ata(CO, "h", null)
ata(CO, "last", simdi())
}
return coachHide()
}
if (((((simdi() - say(ob(CO, "last"))) < 20000.0) || !dogru(isFree())) || dogru(modal))) {
return Yok
}
var h: Any? = Yok
h = cm(HINTS, "find", Fn f308@{ a_ -> 
var q: Any? = a_.al(0)
return@f308 ve(!dogru(ob(ob(GAME, "hints"), ob(q, 0.0)))) { cm(q, 4.0) }
Yok })
if (dogru(h)) {
ata(CO, "h", h)
playSystemBeep("normal")
if (((es(ob(h, 0.0), "uret") || es(ob(h, 0.0), "topla")) || es(ob(h, 0.0), "yukselt"))) {
cm(G_World, "flyObj", "jam_factory")
} else {
if ((es(ob(h, 0.0), "recel") || es(ob(h, 0.0), "tezgahtar"))) {
cm(G_World, "flyObj", "market")
} else {
if (es(ob(h, 0.0), "beceri")) {
cm(G_World, "flyObj", "tree")
}
}
}
}
return Yok
}
val guideTick_f = Fn { a_ -> guideTick() }

fun obNeed(a0_: Any? = Yok): Any? {
var o: Any? = a0_
return enb(2.0, yuvarla(((say(ob(OB_HIT, ob(o, "t"))) * say(digMs(o))) / (say(ob(ob(OBSTACLES_DB, ob(o, "t")), "sn")) * 1000.0))))
}
val obNeed_f = Fn { a_ -> obNeed(a_.al(0)) }

fun obDone(a0_: Any? = Yok): Any? {
var o: Any? = a0_
var d: Any? = ob(OBSTACLES_DB, ob(o, "t"))
var at: Any? = cm(G_World, "obRect", o)
cm(G_World, "removeOb", o)
addXP(ob(d, "xp"))
if (es(ob(o, "t"), "hazine")) {
openChest(at, ob(o, "cx"), ob(o, "cz"))
} else {
var txt: Any? = ("+" + yaz(ob(d, "xp")) + " XP")
var luck: Any? = rastgele()
arttir(ob(GAME, "stats"), "obstacles", 1.0, false)
digFind(at)
if (((say(luck) < 0.35) || dogru(getSkillLevel("dig2")))) {
var m: Any? = enb(say(obstacleCost(o)), (say(marketBase()) * 2.0))
addMoney(m)
txt = art(txt, (", +" + yaz(m) + " altın"))
}
floatAt(at, txt)
playSystemBeep("high")
}
updateUI()
saveGame()
return Yok
}
val obDone_f = Fn { a_ -> obDone(a_.al(0)) }

fun chop(a0_: Any? = Yok): Any? = Ekran.cagir("chop", a0_)
val chop_f = Fn { a_ -> chop(a_.al(0)) }

fun catVoice(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var k: Any? = a1_
try {
if (((((!dogru(it) || dogru(ob(CT, "on"))) || !dogru(ob(VOICE, k))) || (say(ob(ob(GAME, "settings"), "sfxVol")) <= 0.0)) || (!es(ob(audioCtx, "state"), "running")))) {
return Yok
}
var g: Any? = cm(audioCtx, "createGain")
ata(ob(g, "gain"), "value", ((say(ob(ob(GAME, "settings"), "sfxVol")) / 100.0) * 0.26))
cm(g, "connect", ob(audioCtx, "destination"))
cm(VOICE, k, audioCtx, g, art(ob(audioCtx, "currentTime"), 0.01), catTone(it))
} catch (h309: Exception) {
val alt1: Any? = hata(h309)
}
return Yok
}
val catVoice_f = Fn { a_ -> catVoice(a_.al(0), a_.al(1)) }

fun catMet(a0_: Any? = Yok): Any? {
var it: Any? = a0_
if (((simdi() - say(veya(ob(it, "met")) { 0.0 })) < 300000.0)) {
return Yok
}
ata(it, "met", simdi())
catLove(it, 1.0)
saveGame()
return Yok
}
val catMet_f = Fn { a_ -> catMet(a_.al(0)) }

fun hexC(a0_: Any? = Yok): Any? {
var v: Any? = a0_
return ("#" + yaz(cm(cm(v, "toString", 16.0), "padStart", 6.0, "0")))
}
val hexC_f = Fn { a_ -> hexC(a_.al(0)) }

fun swRow(a0_: Any? = Yok): Any? {
var c: Any? = a0_
return ("<div class=\"mk-r\"><b>" + yaz(ob(ob(COLORS, c), 0.0)) + "</b><div class=\"sw\">" + yaz(cm(cm(ob(ob(COLORS, c), 1.0), "map", Fn f310@{ a_ -> 
var v: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f310 ("<button aria-label=\"" + yaz(ob(ob(COLORS, c), 0.0)) + " " + yaz(art(i, 1.0)) + "\" class=\"" + (if (es(ob(ob(GAME, "look"), c), i)) "on" else "") + "\" style=\"--c:" + yaz(hexC(v)) + "\" onclick=\"mkSet('" + yaz(c) + "'," + yaz(i) + ")\"></button>")
Yok }), "join", "")) + "</div></div>")
}
val swRow_f = Fn { a_ -> swRow(a_.al(0)) }

fun chRow(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var n: Any? = a0_
var c: Any? = a1_
var L: Any? = a2_
return ("<div class=\"mk-r\"><b>" + yaz(n) + "</b><div class=\"mk-c\">" + yaz(cm(cm(L, "map", Fn f311@{ a_ -> 
val p312: Any? = a_.al(0)
var k: Any? = sira(p312, 0)
var t: Any? = sira(p312, 1)
return@f311 ("<button aria-pressed=\"" + yaz(es(ob(ob(GAME, "look"), c), k)) + "\" onclick=\"mkSet('" + yaz(c) + "'," + yaz((if (es(turu(k), "number")) k else ("'" + yaz(k) + "'"))) + ")\">" + yaz(t) + "</button>")
Yok }), "join", "")) + "</div></div>")
}
val chRow_f = Fn { a_ -> chRow(a_.al(0), a_.al(1), a_.al(2)) }

fun lookFix(): Any? {
var L: Any? = ob(GAME, "look")
if (es(ob(L, "yuz"), Yok)) {
ata(L, "yuz", "sade")
}
if (es(ob(L, "boy"), Yok)) {
ata(L, "boy", 1.0)
}
if (es(ob(L, "yapi"), Yok)) {
ata(L, "yapi", 1.0)
}
if (es(ob(L, "ad"), Yok)) {
ata(L, "ad", "")
}
return Yok
}
val lookFix_f = Fn { a_ -> lookFix() }

fun openMaker(a0_: Any? = Yok): Any? {
var cb: Any? = a0_
lookFix()
genel("Object.assign", MK, nes("on", true, "tab", "yuz", "yaw", 0.0, "cb", cb, "key", ""))
cm(G_World, "closeSheet")
cm(ob(ob(G_document, "body"), "classList"), "add", "making")
cm(ob(cm(G_document, "getElementById", "maker"), "classList"), "add", "open")
renderMaker()
return Yok
}
val openMaker_f = Fn { a_ -> openMaker(a_.al(0)) }

fun mkSet(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var v: Any? = a1_
ata(ob(GAME, "look"), c, v)
playSystemBeep("click")
if ((!es(c, "ad"))) {
renderMaker()
}
return Yok
}
val mkSet_f = Fn { a_ -> mkSet(a_.al(0), a_.al(1)) }

fun mkTab(a0_: Any? = Yok): Any? {
var t: Any? = a0_
ata(MK, "tab", t)
playSystemBeep("click")
renderMaker()
return Yok
}
val mkTab_f = Fn { a_ -> mkTab(a_.al(0)) }

fun mkTurn(a0_: Any? = Yok): Any? {
var d: Any? = a0_
ata(MK, "yaw", (say(art(art(ob(MK, "yaw"), d), 8.0)) % 8.0))
renderMaker()
return Yok
}
val mkTurn_f = Fn { a_ -> mkTurn(a_.al(0)) }

fun mkRandom(): Any? {
var r: Any? = Yok
r = Fn f313@{ a_ -> 
var n: Any? = a_.al(0)
return@f313 kotlin.math.floor((rastgele() * say(n)))
Yok }
var L: Any? = ob(GAME, "look")
var p: Any? = Yok
p = Fn f314@{ a_ -> 
var a: Any? = a_.al(0)
return@f314 ob(a, cal(r, say(ob(a, "length"))))
Yok }
genel("Object.assign", L, nes("yuz", cal(p, genel("Object.keys", YUZ)), "sac", cal(p, diz("kisa", "uzun", "topuz", "orgu")), "boy", cal(r, 3.0), "yapi", cal(r, 3.0), "sapka", cal(p, diz("hasir", "hasir", "yok"))))
d315@ for (e315 in anahtarlar(COLORS)) {
var c: Any? = e315
ata(L, c, cal(r, say(ob(ob(ob(COLORS, c), 1.0), "length"))))
}
playSystemBeep("normal")
renderMaker()
return Yok
}
val mkRandom_f = Fn { a_ -> mkRandom() }

fun renderMaker(): Any? = Ekran.cagir("renderMaker")
val renderMaker_f = Fn { a_ -> renderMaker() }

fun mkDone(): Any? {
if (!dogru(ob(MK, "on"))) {
return Yok
}
ata(ob(GAME, "look"), "ad", cm(cm(yaz(ob(cm(G_document, "getElementById", "mk-ad"), "value")), "trim"), "slice", 0.0, 14.0))
ata(MK, "on", false)
ata(ob(GAME, "flags"), "made", true)
cm(ob(ob(G_document, "body"), "classList"), "remove", "making")
cm(ob(cm(G_document, "getElementById", "maker"), "classList"), "remove", "open")
playSystemBeep("high")
sil(FACES, "ben")
cm(G_World, "dressFarmer")
mePic()
saveGame()
var c: Any? = ob(MK, "cb")
ata(MK, "cb", null)
if (dogru(c)) {
cal(c)
} else {
if (dogru(viewOpen("wear"))) {
renderWear()
}
}
return Yok
}
val mkDone_f = Fn { a_ -> mkDone() }

fun mePic(): Any? = Ekran.cagir("mePic")
val mePic_f = Fn { a_ -> mePic() }

fun layoutMode(): Any? = Ekran.cagir("layoutMode")
val layoutMode_f = Fn { a_ -> layoutMode() }

fun goWide(): Any? = Ekran.cagir("goWide")
val goWide_f = Fn { a_ -> goWide() }

fun stayTall(): Any? = Ekran.cagir("stayTall")
val stayTall_f = Fn { a_ -> stayTall() }

fun canBuildList(): Any? {
return cm(BUILDINGS_DB, "filter", Fn f316@{ a_ -> 
var b: Any? = a_.al(0)
return@f316 ((((!dogru(ob(ob(GAME, "producers"), ob(b, "id"))) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp"))) && (!dogru(ob(b, "buildItem")) || kiyas(">=", veya(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) { 0.0 }, ob(b, "buildAmt"))))
Yok })
}
val canBuildList_f = Fn { a_ -> canBuildList() }

fun canItemList(): Any? {
return cm(diz("mutfak", "fidanlik"), "filter", Fn f317@{ a_ -> 
var t: Any? = a_.al(0)
return@f317 ((!dogru(countItem(t)) && !dogru(itemBlock(t))) && kiyas(">=", ob(GAME, "money"), itemCost(t)))
Yok })
}
val canItemList_f = Fn { a_ -> canItemList() }

fun canLandN(): Any? {
var n: Any? = 0.0
var c: Any? = landCost
var m: Any? = ob(GAME, "money")
var left: Any? = (say(getMaxLand()) - say(ob(GAME, "totalCells")))
d318@ while (((kiyas("<", n, left) && kiyas(">=", m, c)) && (say(n) < 99.0))) {
m = say(m) - (say(c))
c = kotlin.math.floor((say(c) * 1.08))
n = say(n) + 1.0
}
return n
}
val canLandN_f = Fn { a_ -> canLandN() }

fun badge(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var n: Any? = a1_
var e: Any? = cm(G_document, "getElementById", id)
if (!dogru(e)) {
return Yok
}
if ((say(n) > 0.0)) {
ata(ob(e, "dataset"), "n", (if ((say(n) > 9.0)) "9+" else n))
} else {
sil(ob(e, "dataset"), "n")
}
return Yok
}
val badge_f = Fn { a_ -> badge(a_.al(0), a_.al(1)) }

fun notifyTick(): Any? {
if ((dogru(guiding()) || !dogru(ob(GAME, "world")))) {
badge("btn-build", 0.0)
badge("btn-shop", 0.0)
return Yok
}
var B: Any? = canBuildList()
var I: Any? = canItemList()
var n: Any? = canLandN()
badge("btn-build", (say(ob(B, "length")) + say(ob(I, "length"))))
badge("btn-shop", n)
setGoal()
var T: Any? = ata(GAME, "told", veya(ob(GAME, "told")) { nes() })
if (!dogru(isFree())) {
return Yok
}
var b: Any? = Yok
b = cm(B, "find", Fn f319@{ a_ -> 
var b: Any? = a_.al(0)
return@f319 !dogru(ob(T, ob(b, "id")))
Yok })
var i: Any? = Yok
i = cm(I, "find", Fn f320@{ a_ -> 
var t: Any? = a_.al(0)
return@f320 !dogru(ob(T, t))
Yok })
if ((dogru(b) || dogru(i))) {
var N: Any? = Yok
N = diz(Yay(cm(cm(B, "filter", Fn f321@{ a_ -> 
var b: Any? = a_.al(0)
return@f321 !dogru(ob(T, ob(b, "id")))
Yok }), "map", Fn f322@{ a_ -> 
var b: Any? = a_.al(0)
return@f322 ob(b, "name")
Yok })), Yay(cm(cm(I, "filter", Fn f323@{ a_ -> 
var t: Any? = a_.al(0)
return@f323 !dogru(ob(T, t))
Yok }), "map", Fn f324@{ a_ -> 
var t: Any? = a_.al(0)
return@f324 ob(ob(ITEMS_DB, t), "name")
Yok })))
d325@ for (e325 in yinele(B)) {
var b: Any? = e325
ata(T, ob(b, "id"), 1.0)
}
d326@ for (e326 in yinele(I)) {
var t: Any? = e326
ata(T, t, 1.0)
}
playSystemBeep("high")
return toast(("<b>" + yaz((if ((say(ob(N, "length")) > 1.0)) ("" + yaz(say(ob(N, "length"))) + " yeni yapı") else ob(N, 0.0))) + " kurabilirsin</b>Tesis düğmesine dokun"))
}
if ((say(n) > 0.0)) {
if ((!dogru(ob(T, "land")) || (((say(ob(GAME, "totalCells")) >= 5.0) && (!es(ob(T, "landAt"), getMaxLand()))) && ((simdi() - say(ob(T, "land"))) > 120000.0)))) {
ata(T, "land", simdi())
ata(T, "landAt", getMaxLand())
playSystemBeep("high")
toast(("<b>" + (if ((say(n) > 1.0)) ("" + yaz(n) + " yeni arazi alabilirsin") else "Yeni arazi alabilirsin") + "</b>Malzeme düğmesine dokun"))
}
}
return Yok
}
val notifyTick_f = Fn { a_ -> notifyTick() }

fun goalNow(): Any? {
var jam: Any? = ob(ob(GAME, "producers"), "jam_factory")
var F: Any? = ob(GAME, "flags")
if ((!dogru(jam) && (say(ob(GAME, "totalCells")) < 3.0))) {
return diz("land", "Üç tarlan olsun", ("" + yaz(ob(GAME, "totalCells")) + "/3 tarla"), "openShop('shop')", (say(ob(GAME, "totalCells")) / 3.0))
}
if ((dogru(jam) && !dogru(ob(F, "gJam")))) {
if ((say(veya(ob(ob(GAME, "inventory"), "jam")) { 0.0 }) > 0.0)) {
ata(F, "gJam", 1.0)
} else {
return diz("jam", "İlk reçelini yap", (if (es(makeState("jam_factory"), "busy")) "Kaynıyor" else (if ((say(ob(jam, "storage")) > 0.0)) "Hazır, topla" else "Turuncu oka dokun")), "World.openObj('jam_factory')", (if (es(makeState("jam_factory"), "busy")) 0.6 else 0.0))
}
}
if ((dogru(jam) && !dogru(ob(F, "gSold")))) {
if ((dogru(cm(ob(ob(GAME, "stall"), "s"), "some", Fn f327@{ a_ -> 
var s: Any? = a_.al(0)
return@f327 (es(ob(s, "k"), "jam") && (say(ob(s, "n")) > 0.0))
Yok })) || (say(ob(GAME, "xp")) > 4000.0))) {
ata(F, "gSold", 1.0)
} else {
return diz("jam", "Reçeli tezgâha koy", "Pazara dokun", "World.openObj('market')", 0.5)
}
}
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f328@{ a_ -> 
var b: Any? = a_.al(0)
return@f328 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
if (!dogru(b)) {
return null
}
var go: Any? = "openShop('build')"
var f: Any? = Yok
f = Fn f329@{ a_ -> 
var a: Any? = a_.al(0)
var n: Any? = a_.al(1)
var t: Any? = a_.al(2)
return@f329 ("" + yaz(fmtN(enk(say(a), say(n)))) + "/" + yaz(fmtN(n)) + " " + yaz(t))
Yok }
if (kiyas("<", ob(GAME, "rank"), ob(b, "rank"))) {
return diz("rank", (yaz(ob(b, "name")) + " için"), ("Önce " + yaz(ob(ob(RANKS_DB, ob(b, "rank")), "name")) + " ol"), "document.getElementById('money-container').click()", enkL(1.0, (say(ob(GAME, "money")) / say(ob(ob(RANKS_DB, ob(b, "rank")), "cost"))), (say(ob(GAME, "xp")) / enb(1.0, say(ob(ob(RANKS_DB, ob(b, "rank")), "xp"))))))
}
var L: Any? = Yok
L = cm(diz(diz(ob(GAME, "xp"), ob(b, "xp"), "XP"), diz((if (dogru(ob(b, "buildItem"))) veya(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) { 0.0 } else 1.0), (if (dogru(ob(b, "buildItem"))) ob(b, "buildAmt") else 1.0), (if (dogru(ob(b, "buildItem"))) ob(ob(ITEMS_INFO, ob(b, "buildItem")), "name") else "")), diz(ob(GAME, "money"), ob(b, "cost"), "altın")), "filter", Fn f330@{ a_ -> 
var q: Any? = a_.al(0)
return@f330 (say(ob(q, 1.0)) > 0.0)
Yok })
var w: Any? = Yok
w = cm(L, "reduce", Fn f331@{ a_ -> 
var a: Any? = a_.al(0)
var q: Any? = a_.al(1)
return@f331 (if (((say(ob(q, 0.0)) / say(ob(q, 1.0))) < (say(ob(a, 0.0)) / say(ob(a, 1.0))))) q else a)
Yok })
var ok: Any? = kiyas(">=", ob(w, 0.0), ob(w, 1.0))
return diz("build", ob(b, "name"), (if (dogru(ok)) "Hazır, kur" else cal(f, ob(w, 0.0), ob(w, 1.0), ob(w, 2.0))), go, enk(1.0, (say(ob(w, 0.0)) / say(ob(w, 1.0)))))
}
val goalNow_f = Fn { a_ -> goalNow() }

fun setGoal(): Any? = Ekran.cagir("setGoal")
val setGoal_f = Fn { a_ -> setGoal() }

fun setRange(a0_: Any? = Yok): Any? {
var e: Any? = a0_
cm(ob(e, "style"), "setProperty", "--v", (yaz((((say(ob(e, "value")) - say(ob(e, "min"))) / (say(ob(e, "max")) - say(ob(e, "min")))) * 100.0)) + "%"))
return Yok
}
val setRange_f = Fn { a_ -> setRange(a_.al(0)) }

fun setMute(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var e: Any? = cm(G_document, "getElementById", ("range-" + yaz(t)))
var v: Any? = say(ob(e, "value"))
if ((say(v) > 0.0)) {
ata(ob(e, "dataset"), "old", v)
ata(e, "value", 0.0)
} else {
ata(e, "value", veya(ob(ob(e, "dataset"), "old")) { 50.0 })
}
updateSetting(t, ob(e, "value"))
setRange(e)
playSystemBeep("click")
renderSet()
return Yok
}
val setMute_f = Fn { a_ -> setMute(a_.al(0)) }

fun setGfx(a0_: Any? = Yok): Any? {
var v: Any? = a0_
ata(cm(G_document, "getElementById", "sel-gfx"), "value", v)
updateSetting("gfx", v)
playSystemBeep("click")
renderSet()
saveGame()
return Yok
}
val setGfx_f = Fn { a_ -> setGfx(a_.al(0)) }

fun setFull(): Any? = Ekran.cagir("setFull")
val setFull_f = Fn { a_ -> setFull() }

fun renderSet(): Any? = Ekran.cagir("renderSet")
val renderSet_f = Fn { a_ -> renderSet() }

fun bInv(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (es(k, "cilek")) "strawberry" else k)
}
val bInv_f = Fn { a_ -> bInv(a_.al(0)) }

fun bName(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (es(k, "cilek")) "Çilek" else ob(ob(KINDS, k), "name"))
}
val bName_f = Fn { a_ -> bName(a_.al(0)) }

fun pairKey(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
return cm(cm(diz(a, b), "sort"), "join", "+")
}
val pairKey_f = Fn { a_ -> pairKey(a_.al(0), a_.al(1)) }

fun melOf(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
return veya(cm(MEL_ALL, "find", Fn f334@{ a_ -> 
var k: Any? = a_.al(0)
return@f334 es(pairKey_f.cagir(Yay(ob(ob(KINDS, k), "mel"))), pairKey(a, b))
Yok })) { "" }
}
val melOf_f = Fn { a_ -> melOf(a_.al(0), a_.al(1)) }

fun melTier(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (dogru(k)) ob(ob(KINDS, k), "kat") else 1.0)
}
val melTier_f = Fn { a_ -> melTier(a_.al(0)) }

fun melFound(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return !!dogru(ob(ob(ob(GAME, "mel"), "found"), k))
}
val melFound_f = Fn { a_ -> melFound(a_.al(0)) }

fun melChance(a0_: Any? = Yok): Any? {
var p: Any? = a0_
return enk(1.0, (0.5 + (0.25 * say(veya(ob(ob(ob(GAME, "mel"), "tr"), p)) { 0.0 }))))
}
val melChance_f = Fn { a_ -> melChance(a_.al(0)) }

fun melCost(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = enb(say((if (es(a, "cilek")) 1.0 else veya(ob(ob(KINDS, a), "kat")) { 1.0 })), say((if (es(b, "cilek")) 1.0 else veya(ob(ob(KINDS, b), "kat")) { 1.0 })))
return (yuvarla((((say(marketBase()) * 25.0) * us(3.0, (say(t) - 1.0))) / 10.0)) * 10.0)
}
val melCost_f = Fn { a_ -> melCost(a_.al(0), a_.al(1)) }

fun melMs(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = enb(say((if (es(a, "cilek")) 1.0 else veya(ob(ob(KINDS, a), "kat")) { 1.0 })), say((if (es(b, "cilek")) 1.0 else veya(ob(ob(KINDS, b), "kat")) { 1.0 })))
return (say(ob(diz(0.0, 90.0, 240.0, 480.0), t)) * 1000.0)
}
val melMs_f = Fn { a_ -> melMs(a_.al(0), a_.al(1)) }

fun melPool(): Any? {
return diz("cilek", Yay(cm(genel("Object.keys", KINDS), "filter", kindOpen_f)))
}
val melPool_f = Fn { a_ -> melPool() }

fun melInit(): Any? {
ata(GAME, "mel", genel("Object.assign", nes("found", nes(), "tr", nes(), "no", nes(), "on", null, "tot", 0.0), ob(GAME, "mel")))
ata(GAME, "seeds", veya(ob(GAME, "seeds")) { nes() })
ata(GAME, "stats", veya(ob(GAME, "stats")) { nes() })
d335@ for (e335 in yinele(MEL_ALL)) {
var k: Any? = e335
ata(ob(GAME, "inventory"), k, veya(ob(ob(GAME, "inventory"), k)) { 0.0 })
ata(ob(GAME, "seeds"), k, veya(ob(ob(GAME, "seeds"), k)) { 0.0 })
ata(ob(GAME, "stats"), ("k_" + yaz(k)), veya(ob(ob(GAME, "stats"), ("k_" + yaz(k)))) { 0.0 })
}
return Yok
}
val melInit_f = Fn { a_ -> melInit() }

fun fidReady(): Any? {
return ve(ve(ob(GAME, "mel")) { ob(ob(GAME, "mel"), "on") }) { (simdi() >= say(ob(ob(ob(GAME, "mel"), "on"), "e"))) }
}
val fidReady_f = Fn { a_ -> fidReady() }

fun openFid(): Any? {
ata(G_World, "focus", null)
switchView("fid")
return Yok
}
val openFid_f = Fn { a_ -> openFid() }

fun fidSlot(a0_: Any? = Yok): Any? {
var i: Any? = a0_
ata(FD, "slot", i)
ata(FD, (if (dogru(i)) "b" else "a"), "")
playSystemBeep("click")
renderFid()
return Yok
}
val fidSlot_f = Fn { a_ -> fidSlot(a_.al(0)) }

fun fidPick(a0_: Any? = Yok): Any? {
var k: Any? = a0_
if (kiyas("<", veya(ob(ob(GAME, "inventory"), bInv(k))) { 0.0 }, MEL_N)) {
playSystemBeep("error")
return toast(("<b>" + yaz(bName(k)) + " yetmiyor</b>Çaprazlamak için " + yaz(MEL_N) + " tane lazım"))
}
var o: Any? = (if (dogru(ob(FD, "slot"))) "a" else "b")
if (es(ob(FD, o), k)) {
playSystemBeep("error")
return toast("<b>Aynı çilek olmaz</b>İki farklı tür seç")
}
ata(FD, (if (dogru(ob(FD, "slot"))) "b" else "a"), k)
ata(FD, "slot", (if (!dogru(ob(FD, "a"))) 0.0 else (if (!dogru(ob(FD, "b"))) 1.0 else ob(FD, "slot"))))
playSystemBeep("plop")
renderFid()
return Yok
}
val fidPick_f = Fn { a_ -> fidPick(a_.al(0)) }

fun fidGo(): Any? {
var M: Any? = ob(GAME, "mel")
val p336: Any? = FD
var a: Any? = ob(p336, "a")
var b: Any? = ob(p336, "b")
if (((!dogru(a) || !dogru(b)) || dogru(ob(M, "on")))) {
return playSystemBeep("error")
}
var c: Any? = melCost(a, b)
if ((kiyas("<", ob(GAME, "money"), c) || dogru(cm(diz(a, b), "some", Fn f337@{ a_ -> 
var k: Any? = a_.al(0)
return@f337 kiyas("<", veya(ob(ob(GAME, "inventory"), bInv(k))) { 0.0 }, MEL_N)
Yok })))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
d338@ for (e338 in yinele(diz(a, b))) {
var k: Any? = e338
run { val o339 = ob(GAME, "inventory"); val o339k: Any? = bInv(k); ata(o339, o339k, say(ob(o339, o339k)) - (say(MEL_N))) }
}
var ms: Any? = melMs(a, b)
ata(M, "on", nes("a", a, "b", b, "ms", ms, "e", art(simdi(), ms), "r", rastgele()))
ata(FD, "a", ata(FD, "b", ""))
ata(FD, "slot", 0.0)
playSystemBeep("high")
jobHit("melez")
updateUI()
saveGame()
renderFid()
return Yok
}
val fidGo_f = Fn { a_ -> fidGo() }

fun fidOpen(): Any? {
var M: Any? = ob(GAME, "mel")
if (!dogru(fidReady())) {
return playSystemBeep("error")
}
val p340: Any? = ob(M, "on")
var a: Any? = ob(p340, "a")
var b: Any? = ob(p340, "b")
var r: Any? = ob(p340, "r")
var p: Any? = pairKey(a, b)
var k: Any? = melOf(a, b)
ata(M, "on", null)
arttir(M, "tot", 1.0, false)
var t: Any? = Yok
var h: Any? = Yok
var ic: Any? = Yok
var ok: Any? = false
var back: Any? = Yok
back = Fn f341@{ a_ -> 
var q: Any? = (if ((rastgele() < 0.5)) a else b)
if (es(q, "cilek")) {
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), 10.0))
return@f341 "10 çilek tohumu"
}
ata(ob(GAME, "seeds"), q, art(ob(ob(GAME, "seeds"), q), 3.0))
return@f341 ("3 " + yaz(ob(ob(KINDS, q), "name")) + " tohumu")
Yok }
if ((dogru(k) && (dogru(melFound(k)) || kiyas("<", r, melChance(p))))) {
var ilk: Any? = !dogru(melFound(k))
var n: Any? = (if (dogru(ilk)) 6.0 else 8.0)
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), n))
ata(ob(M, "found"), k, 1.0)
sil(ob(M, "tr"), p)
ok = true
ic = ob(ob(ITEMS_INFO, k), "icon")
t = (if (dogru(ilk)) "Yeni bir tür buldun" else "Filizler tuttu")
h = ("<b>" + yaz(ob(ob(KINDS, k), "name")) + "</b><p>" + yaz(ob(ob(KINDS, k), "desc")) + "</p><small>" + yaz(n) + " tohum kazandın" + (if (dogru(ilk)) ". Artık mağazadan da alabilirsin" else "") + "</small>")
if (dogru(ilk)) {
cm(G_World, "confetti")
addXP(yuvarla((500.0 * us(4.0, say(ob(ob(KINDS, k), "kat"))))))
var m: Any? = (yuvarla((((say(jobVal(2.0)) * say(ob(ob(KINDS, k), "kat"))) / 2.0) / 10.0)) * 10.0)
addMoney(m)
h = art(h, ("<div class=\"rk-g\">" + yaz(COIN) + "<div><small>Keşif ödülü</small><b>+" + yaz(fmtN(m)) + " altın</b></div></div>"))
if (dogru(cm(MEL_ALL, "every", melFound_f))) {
h = art(h, "<p><b>Bütün melezleri buldun. Zehra Nine görse gurur duyardı.</b></p>")
}
}
} else {
if (dogru(k)) {
ata(ob(M, "tr"), p, art(veya(ob(ob(M, "tr"), p)) { 0.0 }, 1.0))
ic = svgI("seed")
t = "Çok yaklaştın"
h = ("<b>Bu ikisi uyuşuyor!</b><p>Filiz bu kez tutmadı. Bir daha dene, şansın artık %" + yaz(yuvarla((say(melChance(p)) * 100.0))) + ".</p><small>" + yaz(cal(back)) + " geri geldi</small>")
} else {
ata(ob(M, "no"), p, 1.0)
ic = svgI("weed")
t = "Uyuşmadılar"
h = ("<b>" + yaz(bName(a)) + " ile " + yaz(bName(b)) + "</b><p>Bu ikisinden yeni tür çıkmıyor. Deftere not ettik.</p><small>" + yaz(cal(back)) + " geri geldi</small>")
}
}
playSystemBeep((if (dogru(ok)) "high" else "normal"))
updateUI()
saveGame()
showModal(t, ("<div class=\"fd-m " + (if (dogru(ok)) "ok" else "") + "\">" + yaz(ic) + yaz(h) + "</div>"), diz(nes("text", (if (dogru(ok)) "Harika" else "Tamam"), "bg", "#35a04c", "fn", Fn f342@{ a_ -> 
return@f342 renderFid()
Yok })))
return Yok
}
val fidOpen_f = Fn { a_ -> fidOpen() }

fun renderFid(): Any? = Ekran.cagir("renderFid")
val renderFid_f = Fn { a_ -> renderFid() }

fun fidTick(): Any? {
if (!dogru(ob(GAME, "mel"))) {
return Yok
}
var on: Any? = ob(ob(GAME, "mel"), "on")
var rd: Any? = !!dogru(fidReady())
if ((es(ob(fidTick_f, "r"), false) && dogru(rd))) {
playSystemBeep("high")
if (!dogru(viewOpen("fid"))) {
toast("<b>Filiz hazır</b>Fidanlıkta ne çıktığına bak")
}
ata(fidTick_f, "r", true)
return renderFid()
}
ata(fidTick_f, "r", (if (dogru(on)) rd else Yok))
if ((!dogru(on) || !dogru(viewOpen("fid")))) {
return Yok
}
var v: Any? = cm(G_document, "getElementById", "fd-r")
var t: Any? = cm(G_document, "getElementById", "fd-c")
if (dogru(v)) {
ata(ob(v, "style"), "strokeDashoffset", enb(0.0, (((say(ob(on, "e")) - simdi()) / say(ob(on, "ms"))) * 100.0)))
}
if (dogru(t)) {
ata(t, "textContent", (if (dogru(rd)) "Filiz toprağı deldi!" else ("Filizleniyor, " + yaz(durT(enb(0.0, (say(ob(on, "e")) - simdi())))))))
}
return Yok
}
val fidTick_f = Fn { a_ -> fidTick() }

fun kindOpen(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var d: Any? = ob(KINDS, k)
if (dogru(ob(d, "mel"))) {
return !!(dogru(ob(GAME, "mel")) && dogru(ob(ob(ob(GAME, "mel"), "found"), k)))
}
if (((say(ob(ob(GAME, "seeds"), k)) > 0.0) || (say(ob(ob(GAME, "stats"), ("k_" + yaz(k)))) > 0.0))) {
return true
}
return (if (dogru(ob(d, "dost"))) (bit("|", say(ob(ob(GAME, "hearts"), ob(ob(d, "dost"), 0.0))), 0.0) >= say(ob(ob(d, "dost"), 1.0))) else kiyas(">=", ob(GAME, "areaLvl"), ob(d, "lvl")))
}
val kindOpen_f = Fn { a_ -> kindOpen(a_.al(0)) }

fun kindLock(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var d: Any? = ob(KINDS, k)
if (dogru(ob(d, "mel"))) {
return "Fidanlıkta bulunur"
}
return (if (dogru(ob(d, "dost"))) ("" + yaz(ob(ob(FRIENDS_DB, ob(ob(d, "dost"), 0.0)), "name")) + " ile " + yaz(ob(ob(d, "dost"), 1.0)) + " kalp") else ("Seviye " + yaz(ob(d, "lvl")) + " gerekli"))
}
val kindLock_f = Fn { a_ -> kindLock(a_.al(0)) }

fun kindCost(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return enb(5.0, (yuvarla(((say(marketBase()) * say(ob(ob(KINDS, k), "tohum"))) / 5.0)) * 5.0))
}
val kindCost_f = Fn { a_ -> kindCost(a_.al(0)) }

fun buyKind(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = (if (es(ob(GAME, "buyMode"), "max")) 1.0 else ob(GAME, "buyMode"))
var c: Any? = (say(kindCost(k)) * say(n))
if ((!dogru(kindOpen(k)) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), n))
trackQuest("spend", c)
playSystemBeep("coin")
if (!dogru(ob(GAME, "plantType"))) {
pickKind(k)
}
updateUI()
return Yok
}
val buyKind_f = Fn { a_ -> buyKind(a_.al(0)) }

fun seedPop(): Any? = Ekran.cagir("seedPop")
val seedPop_f = Fn { a_ -> seedPop() }

fun pickKind(a0_: Any? = Yok): Any? {
var k: Any? = a0_
ata(GAME, "plantType", veya(k) { null })
cm(ob(cm(G_document, "getElementById", "seed-pop"), "classList"), "remove", "open")
renderSeedChip()
return Yok
}
val pickKind_f = Fn { a_ -> pickKind(a_.al(0)) }

fun checkKind(): Any? {
var k: Any? = ob(GAME, "plantType")
if ((dogru(k) && !(say(ob(ob(GAME, "seeds"), k)) > 0.0))) {
ata(GAME, "plantType", null)
toast(("<b>" + yaz(ob(ob(KINDS, k), "name")) + " tohumu bitti</b>Normal çilek ekiliyor"))
renderSeedChip()
}
return ob(GAME, "plantType")
}
val checkKind_f = Fn { a_ -> checkKind() }

fun renderSeedChip(): Any? = Ekran.cagir("renderSeedChip")
val renderSeedChip_f = Fn { a_ -> renderSeedChip() }

fun toggleSeedPop(): Any? {
playSystemBeep("click")
var e: Any? = cm(G_document, "getElementById", "seed-pop")
if (dogru(cm(ob(e, "classList"), "toggle", "open"))) {
setHTML("seed-pop", seedPop())
}
return Yok
}
val toggleSeedPop_f = Fn { a_ -> toggleSeedPop() }

fun kindRows(): Any? = Ekran.cagir("kindRows")
val kindRows_f = Fn { a_ -> kindRows() }

fun heartSum(): Any? {
return cm(genel("Object.keys", FRIENDS_DB), "reduce", Fn f348@{ a_ -> 
var a: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f348 art(a, bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0))
Yok }, 0.0)
}
val heartSum_f = Fn { a_ -> heartSum() }

fun perkOn(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0) >= 5.0)
}
val perkOn_f = Fn { a_ -> perkOn(a_.al(0)) }

fun visitTick(): Any? {
var now: Any? = simdi()
if ((dogru(busyTutorial()) || (say(ob(GAME, "harvestCount")) < 5.0))) {
return Yok
}
if (!dogru(ob(GAME, "visit"))) {
ata(GAME, "visit", nes("next", art(now, 15000.0)))
}
var v: Any? = ob(GAME, "visit")
if (dogru(ob(v, "who"))) {
if ((kiyas(">", now, ob(v, "until")) && !dogru(dlgOpen()))) {
ata(GAME, "visit", nes("next", art(now, VISIT_GAP), "last", ob(v, "who")))
}
return Yok
}
if (kiyas("<", now, ob(v, "next"))) {
return Yok
}
var met: Any? = cm(genel("Object.keys", FRIENDS_DB), "filter", isMet_f)
var rest: Any? = Yok
rest = cm(met, "filter", Fn f349@{ a_ -> 
var k: Any? = a_.al(0)
return@f349 !es(k, ob(v, "last"))
Yok })
var ids: Any? = (if (dogru(say(ob(rest, "length")))) rest else met)
var low: Any? = Yok
low = cm(ids, "filter", Fn f350@{ a_ -> 
var k: Any? = a_.al(0)
return@f350 ve((bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0) < 5.0)) { reqDone(k) }
Yok })
var from: Any? = (if (dogru(say(ob(low, "length")))) low else ids)
var min: Any? = Yok
min = enkL(Yay(cm(from, "map", Fn f351@{ a_ -> 
var k: Any? = a_.al(0)
return@f351 bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0)
Yok })))
var near: Any? = Yok
near = cm(from, "filter", Fn f352@{ a_ -> 
var k: Any? = a_.al(0)
return@f352 (bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0) <= say(art(min, 1.0)))
Yok })
var who: Any? = (if (es(heartSum(), 0.0)) "cemile" else ob(near, kotlin.math.floor((rastgele() * say(ob(near, "length"))))))
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), who)), 0.0)
var own: Any? = Yok
own = cm(cm(BUILDINGS_DB, "filter", Fn f353@{ a_ -> 
var b: Any? = a_.al(0)
return@f353 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f354@{ a_ -> 
var b: Any? = a_.al(0)
return@f354 ob(b, "product")
Yok })
var kinds: Any? = Yok
kinds = cm(genel("Object.keys", KINDS), "filter", Fn f355@{ a_ -> 
var k: Any? = a_.al(0)
return@f355 ve(kindOpen(k)) { ob(ob(GAME, "stats"), ("k_" + yaz(k))) }
Yok })
var pool: Any? = diz("strawberry", Yay(own), Yay(kinds))
if ((es(who, "nuri") || es(who, "defne"))) {
if (dogru(countItem("golet"))) {
cm(pool, "push", "balik")
}
}
var k: Any? = (if ((say(heartSum()) < 2.0)) "strawberry" else ob(pool, kotlin.math.floor((rastgele() * say(ob(pool, "length"))))))
var n: Any? = (if (es(k, "strawberry")) enk(120.0, yuvarla(((4.0 + (say(h) * 3.0)) + (say(ob(GAME, "totalCells")) * 0.4)))) else (if (es(k, "altin")) (1.0 + bit(">>", say(h), 1.0)) else art(2.0, h)))
var val_: Any? = (say((if (es(k, "balik")) (say(marketBase()) * 2.0) else itemValue(k))) * say(n))
ata(GAME, "visit", nes("who", who, "until", art(now, VISIT_STAY), "k", k, "n", n, "money", (yuvarla((((say(val_) * 1.1) * (if (dogru(getSkillLevel("famous"))) 1.4 else 1.0)) / 5.0)) * 5.0), "xp", kotlin.math.ceil((((say(val_) * 0.015) + kotlin.math.sqrt(say(val_))) + 8.0))))
playSystemBeep("normal")
saveGame()
return Yok
}
val visitTick_f = Fn { a_ -> visitTick() }

fun openVisit(): Any? {
var v: Any? = ob(GAME, "visit")
if ((!dogru(v) || !dogru(ob(v, "who")))) {
return Yok
}
playSystemBeep("click")
var ask: Any? = Yok
ask = Fn f356@{ a_ -> 
var have: Any? = veya(ob(ob(GAME, "inventory"), ob(v, "k"))) { 0.0 }
dialog(diz(diz(ob(v, "who"), ("" + yaz(ob(ASK, ob(v, "who"))) + "<div class=\"ask\">" + yaz(ob(ob(ITEMS_INFO, ob(v, "k")), "icon")) + "<b>" + yaz(ob(v, "n")) + " " + yaz(ob(ob(ITEMS_INFO, ob(v, "k")), "name")) + "</b><small><span id=\"ask-have\"></span> Karşılığı " + yaz(fmtN(ob(v, "money"))) + " altın, " + yaz(fmtN(ob(v, "xp"))) + " XP</small></div>"))), diz(nes("t", "Teslim et", "off", kiyas("<", have, ob(v, "n")), "fn", giveVisit_f), nes("t", "Sonra", "soft", true)))
ata(dlg, "ask", v)
askTick()
Yok }
if (!dogru(ob(ob(GAME, "flags"), "storyIntro"))) {
dialog(STORY_INTRO, null, Fn f357@{ a_ -> 
ata(ob(GAME, "flags"), "storyIntro", true)
cal(ask)
Yok })
} else {
cal(ask)
}
return Yok
}
val openVisit_f = Fn { a_ -> openVisit() }

fun askTick(): Any? {
var v: Any? = ve(dlg) { ob(dlg, "ask") }
var e: Any? = cm(G_document, "getElementById", "ask-have")
if ((!dogru(v) || !dogru(e))) {
return Yok
}
var have: Any? = veya(ob(ob(GAME, "inventory"), ob(v, "k"))) { 0.0 }
var ok: Any? = kiyas(">=", have, ob(v, "n"))
var t: Any? = (if (dogru(ok)) ("Elinde " + yaz(fmtN(have)) + ", yeterli.") else ("Elinde " + yaz(fmtN(have)) + ", " + yaz(fmtN((say(ob(v, "n")) - say(have)))) + " eksik."))
var b: Any? = cm(G_document, "querySelector", "#dlg .dbtn button")
if ((!es(ob(e, "textContent"), t))) {
ata(e, "textContent", t)
}
cm(ob(ob(ob(e, "parentElement"), "parentElement"), "classList"), "toggle", "ok", ok)
if (es(ob(b, "disabled"), ok)) {
ata(b, "disabled", !dogru(ok))
ata(ob(ob(dlg, "choices"), 0.0), "off", !dogru(ok))
if (dogru(ok)) {
playSystemBeep("high")
}
}
return Yok
}
val askTick_f = Fn { a_ -> askTick() }

fun giveVisit(): Any? {
var v: Any? = ob(GAME, "visit")
if (((!dogru(v) || !dogru(ob(v, "who"))) || kiyas("<", veya(ob(ob(GAME, "inventory"), ob(v, "k"))) { 0.0 }, ob(v, "n")))) {
return playSystemBeep("error")
}
var who: Any? = ob(v, "who")
var d: Any? = ob(FRIENDS_DB, who)
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), who)), 0.0)
ata(ob(GAME, "inventory"), ob(v, "k"), say(ob(ob(GAME, "inventory"), ob(v, "k"))) - (say(ob(v, "n"))))
addMoney(ob(v, "money"))
addXP(ob(v, "xp"))
ata(GAME, "visit", nes("next", art(simdi(), VISIT_GAP), "last", who))
arttir(ob(GAME, "stats"), "visits", 1.0, false)
raceHit("misafir")
trackQuest("sell_order", 8.0)
playSystemBeep("coin")
cm(G_World, "friendJoy", who)
if (((say(h) < 5.0) && !dogru(reqDone(who)))) {
var q: Any? = Yok
q = cm(heartReqs(who), "find", Fn f358@{ a_ -> 
var q: Any? = a_.al(0)
return@f358 kiyas("<", ob(q, "v"), ob(q, "n"))
Yok })
toast(("<b>" + yaz(ob(d, "name")) + " memnun kaldı</b>Sıradaki kalp için: " + yaz(ob(q, "t"))))
} else {
if ((say(h) < 5.0)) {
ata(ob(GAME, "hearts"), who, art(h, 1.0))
dialog(ob(ob(SCENES, who), h), null, Fn f359@{ a_ -> 
var t: Any? = ("<b>" + yaz(ob(d, "name")) + ": " + yaz(art(h, 1.0)) + " kalp</b>")
if (es(art(h, 1.0), 3.0)) {
t = art(t, ("Hediye: " + yaz(cm(d, "gift"))))
} else {
if (es(art(h, 1.0), 5.0)) {
t = art(t, ob(d, "perk"))
} else {
if ((es(who, "cemile") && es(art(h, 1.0), 4.0))) {
ata(ob(GAME, "seeds"), "altin", art(ob(ob(GAME, "seeds"), "altin"), 5.0))
t = art(t, "5 altın çilek tohumu verdi")
} else {
t = art(t, "Dostluğunuz ilerledi")
}
}
}
toast(t)
playSystemBeep("high")
updateUI()
saveGame()
if (es(heartSum(), 25.0)) {
toast("<b>Bütün köy yanında</b>Büyük Şenlik için Dostlar sayfasına bak")
}
Yok })
} else {
var g: Any? = ob(diz("dag", "beyaz", "altin"), kotlin.math.floor((rastgele() * 3.0)))
if (dogru(kindOpen(g))) {
ata(ob(GAME, "seeds"), g, art(ob(ob(GAME, "seeds"), g), 2.0))
toast(("<b>" + yaz(ob(d, "name")) + "</b>2 " + yaz(ob(ob(KINDS, g), "name")) + " tohumu hediye etti"))
}
}
}
updateUI()
saveGame()
return Yok
}
val giveVisit_f = Fn { a_ -> giveVisit() }

fun finaleReady(): Any? {
return ((say(heartSum()) >= 25.0) && kiyas(">=", veya(ob(ob(GAME, "inventory"), "altin")) { 0.0 }, GOLD_NEED))
}
val finaleReady_f = Fn { a_ -> finaleReady() }

fun startFinale(): Any? {
if (!dogru(finaleReady())) {
return playSystemBeep("error")
}
ata(ob(GAME, "inventory"), "altin", say(ob(ob(GAME, "inventory"), "altin")) - (say(GOLD_NEED)))
cm(G_World, "closeSheet")
cm(G_World, "finale", true)
playSystemBeep("high")
updateUI()
sonra(Fn f360@{ a_ -> 
return@f360 dialog(FINALE, cm(genel("Object.keys", ENDINGS), "map", Fn f361@{ a_ -> 
var e: Any? = a_.al(0)
return@f361 nes("t", ob(ob(ENDINGS, e), "btn"), "fn", Fn f362@{ a_ -> 
return@f362 dialog(ob(ob(ENDINGS, e), "scene"), null, Fn f363@{ a_ -> 
return@f363 showFinale(e)
Yok })
Yok })
Yok }))
Yok }, 1800.0)
return Yok
}
val startFinale_f = Fn { a_ -> startFinale() }

fun showFinale(a0_: Any? = Yok): Any? = Ekran.cagir("showFinale", a0_)
val showFinale_f = Fn { a_ -> showFinale(a_.al(0)) }

fun closeFinale(): Any? {
cm(ob(cm(G_document, "getElementById", "fin"), "classList"), "remove", "open")
cm(G_World, "finale", false)
playSystemBeep("click")
toast("<b>Hikâye tamamlandı</b>Çiftlik senin, istediğin kadar oyna")
return Yok
}
val closeFinale_f = Fn { a_ -> closeFinale() }

fun face(a0_: Any? = Yok): Any? = Ekran.cagir("face", a0_)
val face_f = Fn { a_ -> face(a_.al(0)) }

fun dlgOpen(): Any? = Ekran.cagir("dlgOpen")
val dlgOpen_f = Fn { a_ -> dlgOpen() }

fun dialog(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("dialog", a0_, a1_, a2_)
val dialog_f = Fn { a_ -> dialog(a_.al(0), a_.al(1), a_.al(2)) }

fun showLine(): Any? = Ekran.cagir("showLine")
val showLine_f = Fn { a_ -> showLine() }

fun dlgNext(): Any? = Ekran.cagir("dlgNext")
val dlgNext_f = Fn { a_ -> dlgNext() }

fun dlgPick(a0_: Any? = Yok): Any? = Ekran.cagir("dlgPick", a0_)
val dlgPick_f = Fn { a_ -> dlgPick(a_.al(0)) }

fun closeDlg(a0_: Any? = Yok): Any? = Ekran.cagir("closeDlg", a0_)
val closeDlg_f = Fn { a_ -> closeDlg(a_.al(0)) }

fun readStory(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0)
dialog(cm((if (es(k, "cemile")) STORY_INTRO else diz()), "concat", Yay(cm(ob(SCENES, k), "slice", 0.0, h))), null, Fn f364@{ a_ -> 
switchView("dost")
Yok })
return Yok
}
val readStory_f = Fn { a_ -> readStory(a_.al(0)) }

fun heartsHtml(a0_: Any? = Yok): Any? = Ekran.cagir("heartsHtml", a0_)
val heartsHtml_f = Fn { a_ -> heartsHtml(a_.al(0)) }

fun renderFriends(): Any? = Ekran.cagir("renderFriends")
val renderFriends_f = Fn { a_ -> renderFriends() }

fun festCycle(): Any? {
return kotlin.math.floor((enb(0.0, (simdi() - say(ob(GAME, "yearStart")))) / say(SEASON_MS)))
}
val festCycle_f = Fn { a_ -> festCycle() }

fun festOn(): Any? {
return ((!!dogru(ob(GAME, "fest")) && !dogru(ob(ob(GAME, "fest"), "done"))) && (simdi() < say(ob(ob(GAME, "fest"), "end"))))
}
val festOn_f = Fn { a_ -> festOn() }

fun festTick(): Any? {
var now: Any? = simdi()
var f: Any? = ob(GAME, "fest")
if (((dogru(f) && !dogru(ob(f, "done"))) && kiyas(">=", now, ob(f, "end")))) {
return festEnd()
}
if (((dogru(busyTutorial()) || (say(ob(GAME, "areaLvl")) < 5.0)) || (dogru(f) && !dogru(ob(f, "done"))))) {
return Yok
}
var c: Any? = festCycle()
var left: Any? = seasonLeft()
if (((kiyas(">", left, FEST_MS) || (say(left) < 40000.0)) || (dogru(f) && es(ob(f, "cyc"), c)))) {
return Yok
}
var kind: Any? = seasonIdx()
var D: Any? = ob(FESTS, kind)
ata(GAME, "fest", nes("cyc", c, "kind", kind, "end", (say(art(now, left)) - 1500.0), "start", now, "score", 0.0, "riv", cm(RIVALS, "map", Fn f370@{ a_ -> 
var n: Any? = a_.al(0)
return@f370 diz(n, enb(1.0, yuvarla(say(cm(D, "goal", ob(GAME, "totalCells"))))))
Yok })))
toast(("<b>Şenlik: " + yaz(ob(D, "name")) + "</b>" + yaz(ob(D, "txt"))))
playSystemBeep("high")
saveGame()
return Yok
}
val festTick_f = Fn { a_ -> festTick() }

fun festTrack(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var act: Any? = a0_
var n: Any? = a1_
var f: Any? = ob(GAME, "fest")
if (!dogru(festOn())) {
return Yok
}
var a: Any? = ob(ob(FESTS, ob(f, "kind")), "act")
if ((es(a, "produce") && !dogru(say(ob(genel("Object.keys", ob(GAME, "producers")), "length"))))) {
a = "harvest_strawberry"
}
if (es(a, act)) {
ata(f, "score", art(ob(f, "score"), n))
}
return Yok
}
val festTrack_f = Fn { a_ -> festTrack(a_.al(0), a_.al(1)) }
