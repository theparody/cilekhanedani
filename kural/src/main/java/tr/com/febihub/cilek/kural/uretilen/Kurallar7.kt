// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun countItem(a0_: Any? = Yok): Any? {
var t: Any? = a0_
return say(ob(cm(ob(GAME, "items"), "filter", Fn f343@{ a_ -> 
var i: Any? = a_.al(0)
return@f343 es(ob(i, "t"), t)
Yok }), "length"))
}
val countItem_f = Fn { a_ -> countItem(a_.al(0)) }

fun itemCost(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var d: Any? = ob(ITEMS_DB, t)
return (yuvarla(((say(ob(d, "cost")) * us(say(veya(ob(d, "carp")) { 1.0 }), say((if (dogru(ob(d, "carp"))) countItem(t) else 0.0)))) / 10.0)) * 10.0)
}
val itemCost_f = Fn { a_ -> itemCost(a_.al(0)) }

fun itemBlock(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var d: Any? = ob(ITEMS_DB, t)
if ((es(t, "kupa") && kiyas(">=", countItem(t), ob(d, "max")))) {
return "En fazla"
}
if ((dogru(ob(d, "lvl")) && kiyas("<", ob(GAME, "areaLvl"), ob(d, "lvl")))) {
return ("Seviye " + yaz(ob(d, "lvl")) + " gerekli")
}
if (((dogru(ob(d, "max")) && kiyas(">=", countItem(t), ob(d, "max"))) || (say(ob(ob(GAME, "items"), "length")) >= say(ITEM_LIMIT)))) {
return "En fazla"
}
return ""
}
val itemBlock_f = Fn { a_ -> itemBlock(a_.al(0)) }

fun startItem(a0_: Any? = Yok): Any? {
var t: Any? = a0_
if ((dogru(itemBlock(t)) || kiyas("<", ob(GAME, "money"), itemCost(t)))) {
return playSystemBeep("error")
}
cm(G_World, "startBuild", ("new:" + yaz(t)))
return Yok
}
val startItem_f = Fn { a_ -> startItem(a_.al(0)) }

fun buyItem(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var t: Any? = a0_
var pos: Any? = a1_
var c: Any? = itemCost(t)
if ((dogru(itemBlock(t)) || kiyas("<", ob(GAME, "money"), c))) {
playSystemBeep("error")
return null
}
addMoney((-say(c)))
var it: Any? = nes("id", ata(GAME, "itemSeq", art(veya(ob(GAME, "itemSeq")) { 0.0 }, 1.0)), "t", t, Yay(pos), null)
cm(ob(GAME, "items"), "push", it)
playSystemBeep("coin")
saveGame()
return it
}
val buyItem_f = Fn { a_ -> buyItem(a_.al(0), a_.al(1)) }

fun sellItem(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var back: Any? = kotlin.math.floor((say(ob(ob(ITEMS_DB, ob(it, "t")), "cost")) / 2.0))
cm(ob(GAME, "items"), "splice", cm(ob(GAME, "items"), "indexOf", it), 1.0)
cm(G_World, "dropItem", ("it:" + yaz(ob(it, "id"))))
ata(GAME, "money", art(ob(GAME, "money"), back))
playSystemBeep("coin")
toast(("<b>" + yaz(ob(ob(ITEMS_DB, ob(it, "t")), "name")) + " kaldırıldı</b>+" + yaz(cm(back, "toLocaleString", "tr-TR")) + " altın geri aldın"))
updateUI()
saveGame()
return Yok
}
val sellItem_f = Fn { a_ -> sellItem(a_.al(0)) }

fun tapItem(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var at: Any? = a1_
if (es(ob(it, "t"), "fidanlik")) {
openFid()
if (dogru(fidReady())) {
fidOpen()
}
return Yok
}
if (es(ob(it, "t"), "mutfak")) {
if (dogru(chefReady())) {
chefTakeAll(at)
return Yok
}
return openChef()
}
if (es(ob(it, "t"), "golet")) {
return openFish()
}
if (es(ob(it, "t"), "kedievi")) {
return openCat(ob(it, "id"))
}
if (es(ob(it, "t"), "kumes")) {
henGrow(it)
return (if ((say(ob(it, "hs")) > 0.0)) henTake(it, at) else feedItem(it, at))
}
playSystemBeep("click")
var s: Any? = ob(nes("kovan", "Vızzz", "korkuluk", "Çevresinde çilek %15 çabuk büyür"), ob(it, "t"))
if (dogru(s)) {
floatAt(at, s)
}
return Yok
}
val tapItem_f = Fn { a_ -> tapItem(a_.al(0), a_.al(1)) }

fun beautyPoints(): Any? {
return art((if (dogru(perkOn("defne"))) 10.0 else 0.0), cm(ob(GAME, "items"), "reduce", Fn f344@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f344 art(a, (if (dogru(ob(ITEMS_DB, ob(i, "t")))) ob(ob(ITEMS_DB, ob(i, "t")), "puan") else 0.0))
Yok }, 0.0))
}
val beautyPoints_f = Fn { a_ -> beautyPoints() }

fun beautyBonus(): Any? {
return enk(0.1, (say(beautyPoints()) * 0.001))
}
val beautyBonus_f = Fn { a_ -> beautyBonus() }

fun nearBonus(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return (if (kiyas(">=", cm(G_World, "nearFields", id), NEAR_NEED)) 0.9 else 1.0)
}
val nearBonus_f = Fn { a_ -> nearBonus(a_.al(0)) }

fun truckTick(): Any? {
var now: Any? = simdi()
if (kiyas("<", ob(GAME, "areaLvl"), TRUCK_LEVEL)) {
return Yok
}
if (!dogru(ob(GAME, "truck"))) {
ata(GAME, "truck", nes("on", false, "next", art(now, 20000.0)))
}
var q: Any? = ob(GAME, "truck")
if ((dogru(ob(q, "on")) && kiyas(">=", now, ob(q, "until")))) {
return truckLeave(false)
}
if ((!dogru(ob(q, "on")) && kiyas(">=", now, ob(q, "next")))) {
var own: Any? = Yok
own = cm(cm(cm(BUILDINGS_DB, "filter", Fn f345@{ a_ -> 
var b: Any? = a_.al(0)
return@f345 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "sort", Fn f346@{ a_ -> 
return@f346 (rastgele() - 0.5)
Yok }), "slice", 0.0, 2.0)
var items: Any? = Yok
items = cm(diz(nes("k", "strawberry", "n", enk(150.0, enb(15.0, yuvarla((say(ob(GAME, "totalCells")) * 2.5)))), "have", 0.0)), "concat", cm(own, "map", Fn f347@{ a_ -> 
var b: Any? = a_.al(0)
return@f347 nes("k", ob(b, "product"), "n", yuvarla((3.0 + (say(ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")) * 1.5))), "have", 0.0)
Yok }))
var v: Any? = Yok
v = cm(items, "reduce", Fn f348@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f348 art(a, (say(ob(i, "n")) * say(itemValue(ob(i, "k")))))
Yok }, 0.0)
ata(GAME, "truck", nes("on", true, "until", art(now, TRUCK_STAY), "items", items, "reward", (yuvarla(((((say(v) * 0.9) * (if (dogru(getSkillLevel("famous"))) 1.4 else 1.0)) * say(art(1.0, ob(ob(RANKS_DB, ob(GAME, "rank")), "bonus")))) / 10.0)) * 10.0), "xp", kotlin.math.ceil(((say(v) * 0.015) + (kotlin.math.sqrt(say(v)) * 4.0)))))
toast("<b>Kamyon geliyor</b>Büyük siparişi süre bitmeden yükle")
playSystemBeep("high")
saveGame()
}
return Yok
}
val truckTick_f = Fn { a_ -> truckTick() }

fun truckLoad(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var q: Any? = ob(GAME, "truck")
if ((!dogru(q) || !dogru(ob(q, "on")))) {
return Yok
}
var i: Any? = Yok
i = cm(ob(q, "items"), "find", Fn f349@{ a_ -> 
var x: Any? = a_.al(0)
return@f349 es(ob(x, "k"), k)
Yok })
var n: Any? = enk((say(ob(i, "n")) - say(ob(i, "have"))), say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }))
if ((say(n) <= 0.0)) {
return playSystemBeep("error")
}
ata(ob(GAME, "inventory"), k, say(ob(ob(GAME, "inventory"), k)) - (say(n)))
ata(i, "have", art(ob(i, "have"), n))
playSystemBeep("coin")
if (dogru(cm(ob(q, "items"), "every", Fn f350@{ a_ -> 
var x: Any? = a_.al(0)
return@f350 kiyas(">=", ob(x, "have"), ob(x, "n"))
Yok }))) {
truckLeave(true)
}
updateUI()
saveGame()
return Yok
}
val truckLoad_f = Fn { a_ -> truckLoad(a_.al(0)) }

fun truckLeave(a0_: Any? = Yok): Any? {
var full: Any? = a0_
var q: Any? = ob(GAME, "truck")
var next: Any? = art(simdi(), TRUCK_GAP)
if (dogru(full)) {
addMoney(ob(q, "reward"))
addXP(ob(q, "xp"))
arttir(ob(GAME, "stats"), "trucks", 1.0, false)
raceHit("misafir")
trackQuest("sell_order", 15.0)
toast(("<b>Kamyon yola çıktı</b>+" + yaz(cm(ob(q, "reward"), "toLocaleString", "tr-TR")) + " altın, +" + yaz(cm(ob(q, "xp"), "toLocaleString", "tr-TR")) + " XP"))
playSystemBeep("high")
if (dogru(viewOpen("truck"))) {
cm(G_World, "closeSheet")
}
} else {
var v: Any? = Yok
v = yuvarla((say(cm(ob(q, "items"), "reduce", Fn f351@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f351 art(a, (say(ob(i, "have")) * say(itemValue(ob(i, "k")))))
Yok }, 0.0)) * 0.6))
if ((say(v) > 0.0)) {
addMoney(v)
}
toast(("<b>Kamyon gitti</b>" + (if ((say(v) > 0.0)) ("Yüklediklerin için +" + yaz(cm(v, "toLocaleString", "tr-TR")) + " altın") else "Bir dahaki sefere yetiştir")))
}
ata(GAME, "truck", nes("on", false, "next", next))
updateUI()
saveGame()
return Yok
}
val truckLeave_f = Fn { a_ -> truckLeave(a_.al(0)) }

fun seasonIdx(): Any? {
return (kotlin.math.floor((enb(0.0, (simdi() - say(veya(ob(GAME, "yearStart")) { simdi() }))) / say(SEASON_MS))) % 4.0)
}
val seasonIdx_f = Fn { a_ -> seasonIdx() }

fun seasonLeft(): Any? {
return (say(SEASON_MS) - (enb(0.0, (simdi() - say(ob(GAME, "yearStart")))) % say(SEASON_MS)))
}
val seasonLeft_f = Fn { a_ -> seasonLeft() }

fun seasonPay(a0_: Any? = Yok): Any? {
var type: Any? = a0_
var o: Any? = ob(ob(SEASONS, seasonIdx()), "odeme")
return (say(veya(ob(o, "hepsi")) { 1.0 }) * say(veya(ob(o, type)) { 1.0 }))
}
val seasonPay_f = Fn { a_ -> seasonPay(a_.al(0)) }

fun seasonTick(): Any? {
var s: Any? = seasonIdx()
var d: Any? = ob(SEASONS, s)
setHTML("season", ("" + yaz(svgI(ob(d, "icon"))) + "<span>" + yaz(ob(d, "name")) + "</span>"))
if (es(s, ob(GAME, "seasonSeen"))) {
return Yok
}
ata(GAME, "seasonSeen", s)
arttir(ob(GAME, "stats"), "seasons", 1.0, false)
if (es(s, 3.0)) {
rainSound(false)
}
if (!((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0))) {
toast(("<b>" + yaz(ob(d, "name")) + " geldi</b>" + yaz(ob(d, "txt"))))
playSystemBeep("high")
}
saveGame()
return Yok
}
val seasonTick_f = Fn { a_ -> seasonTick() }

fun showSeasons(): Any? {
playSystemBeep("click")
var s: Any? = seasonIdx()
showModal("Mevsimler", (("<p>" + yaz(ob(ob(SEASONS, (say(art(s, 1.0)) % 4.0)), "name")) + " için kalan süre: <b>" + yaz(sureYaz(seasonLeft())) + "</b></p>") + yaz(cm(cm(SEASONS, "map", Fn f352@{ a_ -> 
var d: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f352 ("<div class=\"sea " + (if (es(i, s)) "now" else "") + "\">" + yaz(svgI(ob(d, "icon"))) + "<div><b>" + yaz(ob(d, "name")) + "</b>" + yaz(ob(d, "txt")) + "</div></div>")
Yok }), "join", ""))))
return Yok
}
val showSeasons_f = Fn { a_ -> showSeasons() }

fun weatherTick(): Any? {
var now: Any? = simdi()
if ((!dogru(ob(GAME, "weather")) || (say(ob(ob(GAME, "weather"), "until")) < (say(now) - 600000.0)))) {
ata(GAME, "weather", nes("rain", false, "until", art(now, 240000.0)))
}
if (kiyas("<", now, ob(ob(GAME, "weather"), "until"))) {
return Yok
}
var rain: Any? = !dogru(ob(ob(GAME, "weather"), "rain"))
ata(GAME, "weather", nes("rain", rain, "until", art(now, (if (dogru(rain)) RAIN_MS else ((if (es(seasonIdx(), 0.0)) 150000.0 else 300000.0) + (rastgele() * 180000.0))))))
var kar: Any? = es(seasonIdx(), 3.0)
if (!dogru(kar)) {
rainSound(rain)
}
if ((dogru(rain) && !((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0)))) {
toast((if (dogru(kar)) "<b>Kar yağıyor</b>Çiftlik bembeyaz" else "<b>Yağmur başladı</b>Ektiğin çilekler %30 hızlı büyür"))
}
return Yok
}
val weatherTick_f = Fn { a_ -> weatherTick() }

fun growMs(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var kd: Any? = ve(ob(ob(GAME, "farm"), i)) { ob(KINDS, ob(ob(ob(GAME, "farm"), i), "kind")) }
var s: Any? = seasonIdx()
var kis: Any? = (es(s, 3.0) && !(dogru(kd) && es(ob(kd, "mevsim"), 3.0)))
return ((((((((if (dogru(buffOn("tarla"))) 0.5 else 1.0) * (if (dogru(cm(G_World, "nearItem", "korkuluk", i))) 0.85 else 1.0)) * (if (dogru(seferOn("antalya"))) 0.92 else 1.0)) * 8000.0) * say((if (dogru(kd)) ob(kd, "sure") else 1.0))) * us(0.95, say(getSkillLevel("grow")))) * say((if ((es(s, 3.0) && (!dogru(kis) || dogru(cm(G_World, "nearItem", "sera", i))))) 1.0 else ob(ob(SEASONS, s), "buyume")))) * say((if (((!dogru(kis) && dogru(ob(GAME, "weather"))) && dogru(ob(ob(GAME, "weather"), "rain")))) RAIN_GROW else 1.0)))
}
val growMs_f = Fn { a_ -> growMs(a_.al(0)) }

fun rainSound(a0_: Any? = Yok): Any? {
var on: Any? = a0_
try {
if (!dogru(on)) {
if (dogru(rainNode)) {
cm(ob(ob(rainNode, "g"), "gain"), "linearRampToValueAtTime", 0.0, art(ob(audioCtx, "currentTime"), 1.5))
var n: Any? = rainNode
sonra(Fn f353@{ a_ -> 
return@f353 cm(ob(n, "s"), "stop")
Yok }, 1700.0)
rainNode = null
}
return Yok
}
if (((dogru(rainNode) || (say(ob(ob(GAME, "settings"), "sfxVol")) <= 0.0)) || (!es(ob(audioCtx, "state"), "running")))) {
return Yok
}
var b: Any? = cm(audioCtx, "createBuffer", 1.0, (say(ob(audioCtx, "sampleRate")) * 2.0), ob(audioCtx, "sampleRate"))
var d: Any? = cm(b, "getChannelData", 0.0)
run {
var i: Any? = 0.0
d354@ while ((say(i) < say(ob(d, "length")))) {
ata(d, i, ((rastgele() * 2.0) - 1.0))
i = say(i) + 1.0
}
}
var s: Any? = cm(audioCtx, "createBufferSource")
var f: Any? = cm(audioCtx, "createBiquadFilter")
var g: Any? = cm(audioCtx, "createGain")
ata(s, "buffer", b)
ata(s, "loop", true)
ata(f, "type", "lowpass")
ata(ob(f, "frequency"), "value", 1400.0)
cm(ob(g, "gain"), "setValueAtTime", 0.0, ob(audioCtx, "currentTime"))
cm(ob(g, "gain"), "linearRampToValueAtTime", ((0.035 * say(ob(ob(GAME, "settings"), "sfxVol"))) / 100.0), art(ob(audioCtx, "currentTime"), 2.0))
cm(s, "connect", f)
cm(f, "connect", g)
cm(g, "connect", ob(audioCtx, "destination"))
cm(s, "start")
rainNode = nes("s", s, "g", g)
} catch (h355: Exception) {
val alt1: Any? = hata(h355)
}
return Yok
}
val rainSound_f = Fn { a_ -> rainSound(a_.al(0)) }

fun achReady(a0_: Any? = Yok): Any? {
var a: Any? = a0_
var s: Any? = bit("|", say(ob(ob(GAME, "ach"), ob(a, "id"))), 0.0)
return ((say(s) < 3.0) && kiyas(">=", cm(a, "val"), ob(ob(a, "n"), s)))
}
val achReady_f = Fn { a_ -> achReady(a_.al(0)) }

fun claimAch(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var a: Any? = Yok
a = cm(ACH_DB, "find", Fn f375@{ a_ -> 
var x: Any? = a_.al(0)
return@f375 es(ob(x, "id"), id)
Yok })
var s: Any? = bit("|", say(ob(ob(GAME, "ach"), id)), 0.0)
if (!dogru(achReady(a))) {
return Yok
}
ata(ob(GAME, "ach"), id, art(s, 1.0))
addMoney(ob(ACH_GOLD, s))
addXP(ob(ACH_XP, s))
playSystemBeep("high")
toast(("<b>" + yaz(ob(a, "name")) + "</b>+" + yaz(cm(ob(ACH_GOLD, s), "toLocaleString", "tr-TR")) + " altın, +" + yaz(cm(ob(ACH_XP, s), "toLocaleString", "tr-TR")) + " XP"))
renderPanels()
saveGame()
return Yok
}
val claimAch_f = Fn { a_ -> claimAch(a_.al(0)) }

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
amt = Fn f376@{ a_ -> 
var r: Any? = a_.al(0)
return@f376 (yuvarla(((say(marketBase()) * say(ob(r, "m"))) / 10.0)) * 10.0)
Yok }
whenFree(Fn f377@{ a_ -> 
return@f377 showModal("Günlük Ödül", ("<p>Her gün gel, ödül büyüsün.</p><div class=\"daily\">" + yaz(cm(cm(DAILY, "map", Fn f378@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f378 ("<div class=\"" + (if (kiyas("<", i, s)) "got" else (if (es(i, s)) "now" else "")) + "\"><small>" + yaz(art(i, 1.0)) + ". gün</small>" + yaz(COIN) + "<b>" + yaz(fmtN(cal(amt, r))) + "</b>" + (if (dogru(ob(r, "seed"))) ("<small>+" + yaz(ob(r, "seed")) + " tohum</small>") else "") + "</div>")
Yok }), "join", "")) + "</div>"), diz(nes("text", "Ödülü Al", "bg", "#3d9142", "fn", Fn f379@{ a_ -> 
if (es(ob(ob(GAME, "daily"), "d"), today)) {
return@f379 Yok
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
return sonra(Fn f380@{ a_ -> 
return@f380 whenFree(fn)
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
d448@ for (e448 in yinele(HINTS)) {
var h: Any? = e448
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

fun coachHide(): Any? {
ata(S_id("coach"), "className", "")
ata(ob(S_id("coach-p"), "style"), "display", "none")
if (dogru(ob(CO, "el"))) {
if (dogru(ob(ob(CO, "el"), "classList"))) {
cm(ob(ob(CO, "el"), "classList"), "remove", "co-f")
}
ata(CO, "el", null)
}
return Yok
}
val coachHide_f = Fn { a_ -> coachHide() }

fun coachShow(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var who: Any? = a0_
var t: Any? = a1_
var el: Any? = a2_
var btn: Any? = a3_
var gi: Any? = a4_
var c: Any? = S_id("coach")
setHTML("coach", ("<img alt=\"\" src=\"" + yaz(face(who)) + "\"><div><b>" + yaz(ob(ob(FRIENDS_DB, who), "name")) + "</b><p>" + yaz(t) + "</p>" + (if (dogru(gi)) ("<div class=\"co-d\">" + yaz(cm(cm(diz(0.0, 1.0, 2.0, 3.0, 4.0, 5.0, 6.0), "map", Fn f449@{ a_ -> 
var i: Any? = a_.al(0)
return@f449 ("<i class=\"" + (if (kiyas("<", i, ob(G_DOT, gi))) "d" else (if (es(i, ob(G_DOT, gi))) "n" else "")) + "\"></i>")
Yok }), "join", "")) + "</div>") else "") + "</div>" + yaz(btn)))
if (((dogru(ob(CO, "el")) && (!es(ob(CO, "el"), el))) && dogru(ob(ob(CO, "el"), "classList")))) {
cm(ob(ob(CO, "el"), "classList"), "remove", "co-f")
}
ata(CO, "el", veya(el) { null })
var up: Any? = false
var p: Any? = S_id("coach-p")
if (dogru(el)) {
var r: Any? = cm(el, "getBoundingClientRect")
if (((dogru(ob(el, "closest")) && dogru(cm(el, "closest", "#sheet-body"))) && ((say(ob(r, "bottom")) > (say(G_innerHeight) - 20.0)) || (say(ob(r, "top")) < 130.0)))) {
cm(el, "scrollIntoView", nes("block", "center"))
r = cm(el, "getBoundingClientRect")
}
var vis: Any? = (((((say(ob(r, "width")) > 0.0) && (say(ob(r, "bottom")) > 0.0)) && kiyas("<", ob(r, "top"), G_innerHeight)) && (say(ob(r, "right")) > 0.0)) && kiyas("<", ob(r, "left"), G_innerWidth))
if (dogru(vis)) {
if ((dogru(ob(el, "classList")) && !dogru(ob(el, "isTile")))) {
cm(ob(el, "classList"), "add", "co-f")
}
var x: Any? = enb(26.0, enk((say(G_innerWidth) - 26.0), say(art(ob(r, "left"), (say(ob(r, "width")) / 2.0)))))
var dn: Any? = (!dogru(ob(el, "isTile")) && (say(ob(r, "top")) < (if (dogru(cm(ob(ob(G_document, "body"), "classList"), "contains", "yt"))) 96.0 else 170.0)))
ata(ob(p, "style"), "display", "block")
ata(p, "className", (if (dogru(dn)) "dn" else ""))
ata(ob(p, "style"), "transform", ("translate(" + yaz(x) + "px," + yaz((if (dogru(ob(el, "isTile"))) art(ob(r, "top"), (say(ob(r, "height")) * 0.62)) else (if (dogru(dn)) art(ob(r, "bottom"), 4.0) else (say(ob(r, "top")) - 4.0)))) + "px)"))
up = (say(art(ob(r, "top"), (say(ob(r, "height")) / 2.0))) > (say(G_innerHeight) * 0.5))
} else {
ata(ob(p, "style"), "display", "none")
}
} else {
ata(ob(p, "style"), "display", "none")
}
ata(c, "className", (("on " + (if (dogru(up)) "up" else "lo")) + (if (dogru(sheetOn())) " sh" else "")))
return Yok
}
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
h = cm(HINTS, "find", Fn f450@{ a_ -> 
var q: Any? = a_.al(0)
return@f450 ve(!dogru(ob(ob(GAME, "hints"), ob(q, 0.0)))) { cm(q, 4.0) }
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

fun chop(a0_: Any? = Yok): Any? {
var rock: Any? = a0_
try {
if (((say(ob(ob(GAME, "settings"), "sfxVol")) <= 0.0) || (!es(ob(audioCtx, "state"), "running")))) {
return Yok
}
var g: Any? = cm(audioCtx, "createGain")
var t: Any? = art(ob(audioCtx, "currentTime"), 0.005)
ata(ob(g, "gain"), "value", ((say(ob(ob(GAME, "settings"), "sfxVol")) / 100.0) * 0.5))
cm(g, "connect", ob(audioCtx, "destination"))
if (dogru(rock)) {
vNoise(audioCtx, g, t, 0.05, 4200.0, 2600.0, 3.0, 1.6)
var s: Any? = cm(audioCtx, "createOscillator")
var e: Any? = cm(audioCtx, "createGain")
ata(ob(s, "frequency"), "value", (1750.0 + (rastgele() * 300.0)))
cm(ob(e, "gain"), "setValueAtTime", 0.16, t)
cm(ob(e, "gain"), "exponentialRampToValueAtTime", 0.001, art(t, 0.16))
cm(s, "connect", e)
cm(e, "connect", g)
cm(s, "start", t)
cm(s, "stop", art(t, 0.18))
} else {
vNoise(audioCtx, g, t, 0.09, 620.0, 260.0, 1.2, 3.0)
vNoise(audioCtx, g, t, 0.03, 2200.0, 1500.0, 1.5, 1.2)
}
} catch (h451: Exception) {
val alt1: Any? = hata(h451)
}
return Yok
}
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
} catch (h452: Exception) {
val alt1: Any? = hata(h452)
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
return ("<div class=\"mk-r\"><b>" + yaz(ob(ob(COLORS, c), 0.0)) + "</b><div class=\"sw\">" + yaz(cm(cm(ob(ob(COLORS, c), 1.0), "map", Fn f453@{ a_ -> 
var v: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f453 ("<button aria-label=\"" + yaz(ob(ob(COLORS, c), 0.0)) + " " + yaz(art(i, 1.0)) + "\" class=\"" + (if (es(ob(ob(GAME, "look"), c), i)) "on" else "") + "\" style=\"--c:" + yaz(hexC(v)) + "\" onclick=\"mkSet('" + yaz(c) + "'," + yaz(i) + ")\"></button>")
Yok }), "join", "")) + "</div></div>")
}
val swRow_f = Fn { a_ -> swRow(a_.al(0)) }

fun chRow(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var n: Any? = a0_
var c: Any? = a1_
var L: Any? = a2_
return ("<div class=\"mk-r\"><b>" + yaz(n) + "</b><div class=\"mk-c\">" + yaz(cm(cm(L, "map", Fn f454@{ a_ -> 
val p455: Any? = a_.al(0)
var k: Any? = sira(p455, 0)
var t: Any? = sira(p455, 1)
return@f454 ("<button aria-pressed=\"" + yaz(es(ob(ob(GAME, "look"), c), k)) + "\" onclick=\"mkSet('" + yaz(c) + "'," + yaz((if (es(turu(k), "number")) k else ("'" + yaz(k) + "'"))) + ")\">" + yaz(t) + "</button>")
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
r = Fn f456@{ a_ -> 
var n: Any? = a_.al(0)
return@f456 kotlin.math.floor((rastgele() * say(n)))
Yok }
var L: Any? = ob(GAME, "look")
var p: Any? = Yok
p = Fn f457@{ a_ -> 
var a: Any? = a_.al(0)
return@f457 ob(a, cal(r, say(ob(a, "length"))))
Yok }
genel("Object.assign", L, nes("yuz", cal(p, genel("Object.keys", YUZ)), "sac", cal(p, diz("kisa", "uzun", "topuz", "orgu")), "boy", cal(r, 3.0), "yapi", cal(r, 3.0), "sapka", cal(p, diz("hasir", "hasir", "yok"))))
d458@ for (e458 in anahtarlar(COLORS)) {
var c: Any? = e458
ata(L, c, cal(r, say(ob(ob(ob(COLORS, c), 1.0), "length"))))
}
playSystemBeep("normal")
renderMaker()
return Yok
}
val mkRandom_f = Fn { a_ -> mkRandom() }

fun renderMaker(): Any? {
if (!dogru(ob(MK, "on"))) {
return Yok
}
var L: Any? = ob(GAME, "look")
var key: Any? = art(genel("JSON.stringify", L), ob(MK, "yaw"))
if ((!es(ob(MK, "key"), key))) {
ata(MK, "key", key)
ata(MK, "img", cm(G_World, "farmerShot", L, (((say(ob(MK, "yaw")) * Math.PI) / 4.0) - 0.3)))
}
var T: Any? = diz(diz("yuz", "Yüz"), diz("sac", "Saç"), diz("vucut", "Vücut"), diz("giysi", "Giysi"))
var hats: Any? = Yok
hats = cm(cm(genel("Object.keys", ob(ob(WEAR, "sapka"), "l")), "filter", Fn f459@{ a_ -> 
var k: Any? = a_.al(0)
return@f459 wearOpen("sapka", k)
Yok }), "map", Fn f460@{ a_ -> 
var k: Any? = a_.al(0)
return@f460 diz(k, ob(ob(ob(ob(WEAR, "sapka"), "l"), k), 0.0))
Yok })
var body: Any? = Yok
body = (if (es(ob(MK, "tab"), "yuz")) art(chRow("Yüz", "yuz", genel("Object.entries", YUZ)), swRow("ten")) else (if (es(ob(MK, "tab"), "sac")) art(chRow("Saç", "sac", cm(genel("Object.keys", ob(ob(WEAR, "sac"), "l")), "map", Fn f461@{ a_ -> 
var k: Any? = a_.al(0)
return@f461 diz(k, ob(ob(ob(ob(WEAR, "sac"), "l"), k), 0.0))
Yok })), swRow("sacR")) else (if (es(ob(MK, "tab"), "vucut")) art(chRow("Boy", "boy", cm(BOY, "map", Fn f462@{ a_ -> 
var n: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f462 diz(i, n)
Yok })), chRow("Yapı", "yapi", cm(YAPI, "map", Fn f463@{ a_ -> 
var n: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f463 diz(i, n)
Yok }))) else art(art(chRow("Şapka", "sapka", hats), swRow("ust")), swRow("alt")))))
setHTML("mk-pic", ("<img alt=\"Çiftçin\" src=\"" + yaz(ob(MK, "img")) + "\">"))
setHTML("mk-tabs", cm(cm(T, "map", Fn f464@{ a_ -> 
val p465: Any? = a_.al(0)
var k: Any? = sira(p465, 0)
var n: Any? = sira(p465, 1)
return@f464 ("<button aria-pressed=\"" + yaz(es(ob(MK, "tab"), k)) + "\" onclick=\"mkTab('" + yaz(k) + "')\">" + yaz(n) + "</button>")
Yok }), "join", ""))
setHTML("mk-body", body)
var i: Any? = cm(G_document, "getElementById", "mk-ad")
if ((!es(ob(G_document, "activeElement"), i))) {
ata(i, "value", veya(ob(L, "ad")) { "" })
}
ata(cm(G_document, "getElementById", "mk-ok"), "textContent", (if (dogru(ob(MK, "cb"))) "Çiftliğe başla" else "Tamam"))
return Yok
}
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

fun mePic(): Any? {
var e: Any? = cm(G_document, "getElementById", "me-pic")
if ((!dogru(e) || !dogru(ob(GAME, "world")))) {
return Yok
}
lookFix()
setHTML("me-pic", ("<img alt=\"Çiftçin\" src=\"" + yaz(face("ben")) + "\"><b>" + yaz(esc(veya(ob(ob(GAME, "look"), "ad")) { "Çiftçi" })) + "</b>"))
return Yok
}
val mePic_f = Fn { a_ -> mePic() }

fun layoutMode(): Any? {
cm(ob(ob(G_document, "body"), "classList"), "toggle", "yt", (say(G_innerWidth) > (say(G_innerHeight) * 1.05)))
cm(ob(ob(G_document, "body"), "classList"), "toggle", "dik", ve(ve((say(G_innerWidth) <= (say(G_innerHeight) * 1.05))) { ob(cal(G_matchMedia, "(pointer: coarse)"), "matches") }) { !dogru(ob(layoutMode_f, "skip")) })
return Yok
}
val layoutMode_f = Fn { a_ -> layoutMode() }

fun goWide(): Any? {
playSystemBeep("click")
var d: Any? = ob(G_document, "documentElement")
try {
if ((!dogru(ob(G_document, "fullscreenElement")) && dogru(ob(d, "requestFullscreen")))) {
cm(d, "requestFullscreen", nes("navigationUI", "hide"))
}
} catch (h466: Exception) {
val alt1: Any? = hata(h466)
}
try {
cm(ob(G_screen, "orientation"), "lock", "landscape")
} catch (h467: Exception) {
val alt1: Any? = hata(h467)
if (kiyas("<=", G_innerWidth, G_innerHeight)) {
ata(cm(G_document, "getElementById", "rot-m"), "textContent", "Bu telefon kendisi çevirmiyor. Ekran döndürme kilidini kapatıp telefonu yan tut.")
}
}
sonra(layoutMode_f, 300.0)
return Yok
}
val goWide_f = Fn { a_ -> goWide() }

fun stayTall(): Any? {
ata(layoutMode_f, "skip", 1.0)
playSystemBeep("click")
layoutMode()
return Yok
}
val stayTall_f = Fn { a_ -> stayTall() }

fun canBuildList(): Any? {
return cm(BUILDINGS_DB, "filter", Fn f468@{ a_ -> 
var b: Any? = a_.al(0)
return@f468 ((((!dogru(ob(ob(GAME, "producers"), ob(b, "id"))) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp"))) && (!dogru(ob(b, "buildItem")) || kiyas(">=", veya(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) { 0.0 }, ob(b, "buildAmt"))))
Yok })
}
val canBuildList_f = Fn { a_ -> canBuildList() }

fun canItemList(): Any? {
return cm(diz("mutfak", "fidanlik"), "filter", Fn f469@{ a_ -> 
var t: Any? = a_.al(0)
return@f469 ((!dogru(countItem(t)) && !dogru(itemBlock(t))) && kiyas(">=", ob(GAME, "money"), itemCost(t)))
Yok })
}
val canItemList_f = Fn { a_ -> canItemList() }

fun canLandN(): Any? {
var n: Any? = 0.0
var c: Any? = landCost
var m: Any? = ob(GAME, "money")
var left: Any? = (say(getMaxLand()) - say(ob(GAME, "totalCells")))
d470@ while (((kiyas("<", n, left) && kiyas(">=", m, c)) && (say(n) < 99.0))) {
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
b = cm(B, "find", Fn f471@{ a_ -> 
var b: Any? = a_.al(0)
return@f471 !dogru(ob(T, ob(b, "id")))
Yok })
var i: Any? = Yok
i = cm(I, "find", Fn f472@{ a_ -> 
var t: Any? = a_.al(0)
return@f472 !dogru(ob(T, t))
Yok })
if ((dogru(b) || dogru(i))) {
var N: Any? = Yok
N = diz(Yay(cm(cm(B, "filter", Fn f473@{ a_ -> 
var b: Any? = a_.al(0)
return@f473 !dogru(ob(T, ob(b, "id")))
Yok }), "map", Fn f474@{ a_ -> 
var b: Any? = a_.al(0)
return@f474 ob(b, "name")
Yok })), Yay(cm(cm(I, "filter", Fn f475@{ a_ -> 
var t: Any? = a_.al(0)
return@f475 !dogru(ob(T, t))
Yok }), "map", Fn f476@{ a_ -> 
var t: Any? = a_.al(0)
return@f476 ob(ob(ITEMS_DB, t), "name")
Yok })))
d477@ for (e477 in yinele(B)) {
var b: Any? = e477
ata(T, ob(b, "id"), 1.0)
}
d478@ for (e478 in yinele(I)) {
var t: Any? = e478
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
if ((dogru(cm(ob(ob(GAME, "stall"), "s"), "some", Fn f479@{ a_ -> 
var s: Any? = a_.al(0)
return@f479 (es(ob(s, "k"), "jam") && (say(ob(s, "n")) > 0.0))
Yok })) || (say(ob(GAME, "xp")) > 4000.0))) {
ata(F, "gSold", 1.0)
} else {
return diz("jam", "Reçeli tezgâha koy", "Pazara dokun", "World.openObj('market')", 0.5)
}
}
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f480@{ a_ -> 
var b: Any? = a_.al(0)
return@f480 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
if (!dogru(b)) {
return null
}
var go: Any? = "openShop('build')"
var f: Any? = Yok
f = Fn f481@{ a_ -> 
var a: Any? = a_.al(0)
var n: Any? = a_.al(1)
var t: Any? = a_.al(2)
return@f481 ("" + yaz(fmtN(enk(say(a), say(n)))) + "/" + yaz(fmtN(n)) + " " + yaz(t))
Yok }
if (kiyas("<", ob(GAME, "rank"), ob(b, "rank"))) {
return diz("rank", (yaz(ob(b, "name")) + " için"), ("Önce " + yaz(ob(ob(RANKS_DB, ob(b, "rank")), "name")) + " ol"), "document.getElementById('money-container').click()", enkL(1.0, (say(ob(GAME, "money")) / say(ob(ob(RANKS_DB, ob(b, "rank")), "cost"))), (say(ob(GAME, "xp")) / enb(1.0, say(ob(ob(RANKS_DB, ob(b, "rank")), "xp"))))))
}
var L: Any? = Yok
L = cm(diz(diz(ob(GAME, "xp"), ob(b, "xp"), "XP"), diz((if (dogru(ob(b, "buildItem"))) veya(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) { 0.0 } else 1.0), (if (dogru(ob(b, "buildItem"))) ob(b, "buildAmt") else 1.0), (if (dogru(ob(b, "buildItem"))) ob(ob(ITEMS_INFO, ob(b, "buildItem")), "name") else "")), diz(ob(GAME, "money"), ob(b, "cost"), "altın")), "filter", Fn f482@{ a_ -> 
var q: Any? = a_.al(0)
return@f482 (say(ob(q, 1.0)) > 0.0)
Yok })
var w: Any? = Yok
w = cm(L, "reduce", Fn f483@{ a_ -> 
var a: Any? = a_.al(0)
var q: Any? = a_.al(1)
return@f483 (if (((say(ob(q, 0.0)) / say(ob(q, 1.0))) < (say(ob(a, 0.0)) / say(ob(a, 1.0))))) q else a)
Yok })
var ok: Any? = kiyas(">=", ob(w, 0.0), ob(w, 1.0))
return diz("build", ob(b, "name"), (if (dogru(ok)) "Hazır, kur" else cal(f, ob(w, 0.0), ob(w, 1.0), ob(w, 2.0))), go, enk(1.0, (say(ob(w, 0.0)) / say(ob(w, 1.0)))))
}
val goalNow_f = Fn { a_ -> goalNow() }

fun setGoal(): Any? {
var g: Any? = goalNow()
var e: Any? = cm(G_document, "getElementById", "goal")
if ((!dogru(e) || dogru(uiPressed))) {
return Yok
}
ata(ob(e, "style"), "display", (if (dogru(g)) "" else "none"))
if (!dogru(g)) {
return Yok
}
cm(ob(e, "classList"), "toggle", "ok", (say(ob(g, 4.0)) >= 1.0))
cm(e, "setAttribute", "onclick", ("playSystemBeep('click');" + yaz(ob(g, 3.0))))
setHTML("goal", ("" + yaz(svgI(ob(nes("land", "land", "jam", "jam", "rank", "crown", "build", "factory"), ob(g, 0.0)))) + "<span><em>Hedef</em><b>" + yaz(ob(g, 1.0)) + "</b><small>" + yaz(ob(g, 2.0)) + "</small><i><s style=\"width:" + yaz(yuvarla((say(ob(g, 4.0)) * 100.0))) + "%\"></s></i></span>"))
return Yok
}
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

fun setFull(): Any? {
playSystemBeep("click")
try {
if (dogru(ob(G_document, "fullscreenElement"))) {
cm(G_document, "exitFullscreen")
} else {
cm(ob(G_document, "documentElement"), "requestFullscreen", nes("navigationUI", "hide"))
}
} catch (h484: Exception) {
val alt1: Any? = hata(h484)
toast("<b>Tam ekran açılamadı</b>Bu tarayıcı izin vermiyor")
}
sonra(renderSet_f, 250.0)
return Yok
}
val setFull_f = Fn { a_ -> setFull() }

fun renderSet(): Any? {
if (!dogru(viewOpen("settings"))) {
return Yok
}
d485@ for (e485 in yinele(diz("music", "amb", "sfx"))) {
var t: Any? = e485
var e: Any? = cm(G_document, "getElementById", ("range-" + yaz(t)))
setRange(e)
cm(ob(cm(G_document, "getElementById", ("mu-" + yaz(t))), "classList"), "toggle", "off", es(say(ob(e, "value")), 0.0))
}
var n: Any? = ob(FARM_AREAS, ob(GAME, "areaLvl"))
setHTML("set-me", ("<img alt=\"\" src=\"" + yaz(face("ben")) + "\"><div><b>" + yaz(esc(veya(ob(ob(GAME, "look"), "ad")) { "Çiftçi" })) + "</b><small>" + yaz(ob(ob(RANKS_DB, ob(GAME, "rank")), "name")) + ", çiftlik seviyesi " + yaz(ob(GAME, "areaLvl")) + "</small></div><button class=\"pc-b\" onclick=\"openWear()\">Giydir</button>"))
setHTML("set-gfx", cm(cm(diz(diz("auto", "Otomatik"), diz("low", "Düşük"), diz("mid", "Orta"), diz("high", "Yüksek")), "map", Fn f486@{ a_ -> 
val p487: Any? = a_.al(0)
var k: Any? = sira(p487, 0)
var t: Any? = sira(p487, 1)
return@f486 ("<button aria-pressed=\"" + yaz(es(veya(ob(ob(GAME, "settings"), "gfx")) { "auto" }, k)) + "\" onclick=\"setGfx('" + yaz(k) + "')\">" + yaz(t) + "</button>")
Yok }), "join", ""))
ata(cm(G_document, "getElementById", "chk-full"), "checked", !!dogru(ob(G_document, "fullscreenElement")))
return Yok
}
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
return veya(cm(MEL_ALL, "find", Fn f490@{ a_ -> 
var k: Any? = a_.al(0)
return@f490 es(pairKey_f.cagir(Yay(ob(ob(KINDS, k), "mel"))), pairKey(a, b))
Yok })) { "" }
}
val melOf_f = Fn { a_ -> melOf(a_.al(0), a_.al(1)) }
