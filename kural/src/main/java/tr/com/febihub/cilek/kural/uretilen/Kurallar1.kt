// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun buffOn(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (!!dogru(ob(GAME, "buff")) && (say(ob(ob(GAME, "buff"), k)) > simdi()))
}
val buffOn_f = Fn { a_ -> buffOn(a_.al(0)) }

fun getSkillLevel(a0_: Any? = Yok): Any? {
var id: Any? = a0_
if (es(id, "quick_buy")) {
return 1.0
}
var k: Any? = ob(GAME, "sk")
var s: Any? = 0.0
if (dogru(k)) {
d1@ for (e1 in yinele(SK12)) {
var n: Any? = e1
var c: Any? = ob(k, ob(n, "id"))
if ((!es(c, Yok))) {
s = art(s, veya(ob(ob(ob(ob(n, "o"), c), "fx"), id)) { 0.0 })
}
}
}
return s
}
val getSkillLevel_f = Fn { a_ -> getSkillLevel(a_.al(0)) }

fun qt(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = a1_
var a: Any? = ob(ob(QTXT, k), kotlin.math.floor((rastgele() * say(ob(ob(QTXT, k), "length")))))
return nes("title", ob(a, 0.0), "desc", cm(ob(a, 1.0), "replace", "{n}", n))
}
val qt_f = Fn { a_ -> qt(a_.al(0), a_.al(1)) }

fun usableGoods(): Any? {
var g: Any? = diz("strawberry")
var P: Any? = ob(GAME, "producers")
if ((dogru(ob(P, "milk_factory")) || dogru(ob(P, "bakery")))) {
cm(g, "push", "milk")
}
if (((dogru(ob(P, "juice_bar")) || dogru(ob(P, "icecream_shop"))) || dogru(ob(P, "candy_factory")))) {
cm(g, "push", "sugar")
}
if (dogru(ob(P, "bakery"))) {
cm(g, "push", "flour")
}
if (dogru(ob(P, "icecream_shop"))) {
cm(g, "push", "ice")
}
return g
}
val usableGoods_f = Fn { a_ -> usableGoods() }

fun mkReward(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var v: Any? = a0_
var bias: Any? = a1_
v = enb(20.0, yuvarla(say(v)))
var r: Any? = nes()
var roll: Any? = veya(bias) { ob(diz("gold", "gold", "xp", "goods"), kotlin.math.floor((rastgele() * 4.0))) }
if (es(roll, "xp")) {
ata(r, "money", enb(5.0, (yuvarla(((say(v) * 0.4) / 5.0)) * 5.0)))
ata(r, "xp", enb(5.0, yuvarla((say(v) * 0.35))))
} else {
if (es(roll, "goods")) {
var o: Any? = usableGoods()
var k: Any? = ob(o, kotlin.math.floor((rastgele() * say(ob(o, "length")))))
ata(r, k, enb(1.0, kotlin.math.floor(((say(v) * 0.7) / say(itemValue(k))))))
ata(r, "money", enb(5.0, (yuvarla(((say(v) * 0.3) / 5.0)) * 5.0)))
} else {
ata(r, "money", enb(5.0, (yuvarla((say(v) / 5.0)) * 5.0)))
}
}
return r
}
val mkReward_f = Fn { a_ -> mkReward(a_.al(0), a_.al(1)) }

fun rehydrateQuest(a0_: Any? = Yok): Any? {
var q: Any? = a0_
if (!dogru(q)) {
return Yok
}
if (!dogru(ob(q, "chk"))) {
if (es(ob(q, "type"), "own_land")) {
ata(q, "chk", nes("t", "land"))
} else {
if (dogru(cm(ob(q, "type"), "startsWith", "build_"))) {
ata(q, "chk", nes("t", "build", "id", cm(ob(q, "type"), "slice", 6.0)))
} else {
if (es(ob(q, "type"), "upgrade_jam")) {
ata(q, "chk", nes("t", "level", "id", "jam_factory"))
} else {
if ((es(ob(q, "type"), "hold_check") && dogru(ob(q, "resource")))) {
ata(q, "chk", nes("t", "hold", "id", ob(q, "resource")))
}
}
}
}
}
var c: Any? = ob(q, "chk")
if (!dogru(c)) {
return Yok
}
if (es(ob(c, "t"), "land")) {
ata(q, "checkFn", Fn f2@{ a_ -> 
return@f2 kiyas(">=", ob(GAME, "totalCells"), ob(q, "target"))
Yok })
} else {
if (es(ob(c, "t"), "build")) {
ata(q, "checkFn", Fn f3@{ a_ -> 
return@f3 !!dogru(ob(ob(GAME, "producers"), ob(c, "id")))
Yok })
} else {
if (es(ob(c, "t"), "level")) {
ata(q, "checkFn", Fn f4@{ a_ -> 
return@f4 (!!dogru(ob(ob(GAME, "producers"), ob(c, "id"))) && kiyas(">=", ob(ob(ob(GAME, "producers"), ob(c, "id")), "level"), ob(q, "target")))
Yok })
} else {
if (es(ob(c, "t"), "hold")) {
ata(q, "checkFn", Fn f5@{ a_ -> 
return@f5 kiyas(">=", veya(ob(ob(GAME, "inventory"), ob(c, "id"))) { 0.0 }, ob(q, "target"))
Yok })
}
}
}
}
return Yok
}
val rehydrateQuest_f = Fn { a_ -> rehydrateQuest(a_.al(0)) }

fun syncQuest(a0_: Any? = Yok): Any? {
var q: Any? = a0_
if (!dogru(ob(q, "checkFn"))) {
rehydrateQuest(q)
}
var c: Any? = ob(q, "chk")
if (!dogru(c)) {
return Yok
}
if (es(ob(c, "t"), "land")) {
ata(q, "current", enk(say(ob(q, "target")), say(ob(GAME, "totalCells"))))
} else {
if (es(ob(c, "t"), "level")) {
ata(q, "current", enk(say(ob(q, "target")), say((if (dogru(ob(ob(GAME, "producers"), ob(c, "id")))) ob(ob(ob(GAME, "producers"), ob(c, "id")), "level") else 0.0))))
} else {
if (es(ob(c, "t"), "hold")) {
ata(q, "current", enk(say(ob(q, "target")), say(veya(ob(ob(GAME, "inventory"), ob(c, "id"))) { 0.0 })))
} else {
if ((es(ob(c, "t"), "build") && dogru(cm(q, "checkFn")))) {
ata(q, "current", ob(q, "target"))
}
}
}
}
return Yok
}
val syncQuest_f = Fn { a_ -> syncQuest(a_.al(0)) }

fun rerollHtml(a0_: Any? = Yok): Any? = Ekran.cagir("rerollHtml", a0_)
val rerollHtml_f = Fn { a_ -> rerollHtml(a_.al(0)) }

fun rerollQuest(): Any? {
if ((simdi() < say(veya(ob(GAME, "questRerollAt")) { 0.0 }))) {
return playSystemBeep("error")
}
ata(GAME, "questRerollAt", ((simdi() + 240000.0) - (30000.0 * say(getSkillLevel("quest_master")))))
ata(GAME, "activeQuest", null)
generateNewQuest()
playSystemBeep("click")
updateUI()
return Yok
}
val rerollQuest_f = Fn { a_ -> rerollQuest() }

fun getNextQuest(a0_: Any? = Yok): Any? {
var index: Any? = a0_
if (es(index, 0.0)) {
return nes("title", "Hoşgeldin", "type", "clean_land", "text", "Tarlayı Temizle", "target", 1.0, "reward", nes("seed", 2.0), "desc", "Çiftçiliğe başlamak için önce tarlanı temizle.")
}
if (es(index, 1.0)) {
return nes("title", "İlk Ekim", "type", "plant_seed", "text", "Tohum Ek", "target", 1.0, "reward", nes("money", 15.0), "desc", "Temiz toprağa tohum ek.")
}
if (es(index, 2.0)) {
return nes("title", "Hasat Zamanı", "type", "harvest_strawberry", "text", "İlk Hasat", "target", 1.0, "reward", nes("money", 20.0, "seed", 2.0), "desc", "Çileklerin olgunlaştı, topla.")
}
if (es(index, 3.0)) {
return nes("title", "Ticaret", "type", "money_gained", "text", "Sermaye Yap", "target", 50.0, "reward", nes("seed", 5.0), "desc", "Pazarda tezgâha çilek koy, kasadan 50 altın topla.")
}
if (es(index, 4.0)) {
return nes("title", "Genişleme", "type", "own_land", "text", "Yeni Arazi", "target", 2.0, "chk", nes("t", "land"), "reward", nes("money", 90.0), "desc", "Malzeme bölümünden yeni bir arazi satın al.")
}
if (es(index, 5.0)) {
return nes("title", "Rutin İşler", "type", "harvest_strawberry", "text", "Çiftçilik", "target", 10.0, "reward", nes("money", 50.0, "seed", 5.0), "desc", "10 çilek hasat et.")
}
return null
}
val getNextQuest_f = Fn { a_ -> getNextQuest(a_.al(0)) }

fun startMusicOnInteraction(): Any? = Ekran.cagir("startMusicOnInteraction")
val startMusicOnInteraction_f = Fn { a_ -> startMusicOnInteraction() }

fun init(): Any? = Ekran.cagir("init")
val init_f = Fn { a_ -> init() }

fun updateTutorial(): Any? = Ekran.cagir("updateTutorial")
val updateTutorial_f = Fn { a_ -> updateTutorial() }

fun pointToElement(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("pointToElement", a0_, a1_)
val pointToElement_f = Fn { a_ -> pointToElement(a_.al(0), a_.al(1)) }

fun saveGame(a0_: Any? = Yok): Any? {
var manual: Any? = (if (a0_ === Yok) false else a0_)
if (dogru(resetting)) {
return Yok
}
try {
ata(GAME, "lastSave", simdi())
ata(GAME, "merchantState", merchantState)
ata(GAME, "nextMerchantTime", nextMerchantTime)
cm(store, "setItem", SAVE_KEY, genel("JSON.stringify", GAME))
if (dogru(manual)) {
showModal("Kaydedildi", "Oyun başarıyla kaydedildi.", diz(nes("text", "Tamam", "bg", "#4caf50")))
playSystemBeep("high")
}
} catch (h6: Exception) {
val e: Any? = hata(h6)
if (dogru(manual)) {
showModal("Hata", "Kayıt yapılamadı!", diz(nes("text", "Kapat", "bg", "#f44336")))
}
}
return Yok
}
val saveGame_f = Fn { a_ -> saveGame(a_.al(0)) }

fun loadGame(): Any? {
var saved: Any? = cm(store, "getItem", SAVE_KEY)
if (dogru(saved)) {
try {
var parsed: Any? = genel("JSON.parse", saved)
genel("Object.assign", GAME, parsed)
if (dogru(ob(GAME, "merchantState"))) {
merchantState = ob(GAME, "merchantState")
}
if (dogru(ob(GAME, "nextMerchantTime"))) {
nextMerchantTime = ob(GAME, "nextMerchantTime")
}
var allItems: Any? = diz("seed", "strawberry", "jam", "strawberry_milk", "pie", "juice", "icecream", "candy", "flour", "milk", "sugar", "ice")
if (!dogru(ob(GAME, "inventory"))) {
ata(GAME, "inventory", nes())
}
cm(allItems, "forEach", Fn f7@{ a_ -> 
var item: Any? = a_.al(0)
if (es(turu(ob(ob(GAME, "inventory"), item)), "undefined")) {
ata(ob(GAME, "inventory"), item, 0.0)
}
Yok })
if (es(turu(ob(GAME, "rank")), "undefined")) {
ata(GAME, "rank", 0.0)
}
if (es(turu(ob(GAME, "fixedQuestIndex")), "undefined")) {
ata(GAME, "fixedQuestIndex", 0.0)
}
if (es(turu(ob(GAME, "tutorialStep")), "undefined")) {
ata(GAME, "tutorialStep", 0.0)
}
if (es(turu(ob(GAME, "orderRefreshesLeft")), "undefined")) {
ata(GAME, "orderRefreshesLeft", 0.0)
}
if (es(turu(ob(GAME, "buyMode")), "undefined")) {
ata(GAME, "buyMode", 1.0)
}
if (es(turu(ob(GAME, "landRights")), "undefined")) {
ata(GAME, "landRights", 1.0)
}
if (es(turu(ob(GAME, "activeMerchantItems")), "undefined")) {
ata(GAME, "activeMerchantItems", diz())
}
if (es(turu(ob(GAME, "lastQuestType")), "undefined")) {
ata(GAME, "lastQuestType", null)
}
if (!dogru(ob(GAME, "totalCells"))) {
ata(GAME, "totalCells", 1.0)
}
landCost = (100.0 * us(1.08, enb(0.0, (say(ob(GAME, "totalCells")) - 1.0))))
landCost = kotlin.math.floor(say(landCost))
} catch (h8: Exception) {
val e: Any? = hata(h8)
Yok
}
}
return Yok
}
val loadGame_f = Fn { a_ -> loadGame() }

fun autoSave(): Any? {
saveGame(false)
return Yok
}
val autoSave_f = Fn { a_ -> autoSave() }

fun confirmReset(): Any? {
showModal("Emin misin?", "Tüm ilerlemen silinecek!", diz(nes("text", "Evet, Sıfırla", "bg", "#f44336", "fn", resetGame_f), nes("text", "Vazgeç", "bg", "#9e9e9e")))
return Yok
}
val confirmReset_f = Fn { a_ -> confirmReset() }

fun resetGame(): Any? = Ekran.cagir("resetGame")
val resetGame_f = Fn { a_ -> resetGame() }

fun nativeHaptics(): Any? = Ekran.cagir("nativeHaptics")
val nativeHaptics_f = Fn { a_ -> nativeHaptics() }

fun hapticSupported(): Any? = Ekran.cagir("hapticSupported")
val hapticSupported_f = Fn { a_ -> hapticSupported() }

fun haptic(a0_: Any? = Yok): Any? = Ekran.cagir("haptic", a0_)
val haptic_f = Fn { a_ -> haptic(a_.al(0)) }

fun playSystemBeep(a0_: Any? = Yok): Any? = Ekran.cagir("playSystemBeep", a0_)
val playSystemBeep_f = Fn { a_ -> playSystemBeep(a_.al(0)) }

fun beepNow(a0_: Any? = Yok): Any? = Ekran.cagir("beepNow", a0_)
val beepNow_f = Fn { a_ -> beepNow(a_.al(0)) }

fun updateSetting(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("updateSetting", a0_, a1_)
val updateSetting_f = Fn { a_ -> updateSetting(a_.al(0), a_.al(1)) }

fun generateNewQuest(): Any? {
if (((say(ob(GAME, "tutorialStep")) >= 3.0) && (say(ob(GAME, "tutorialStep")) <= 6.0))) {
return Yok
}
if ((say(ob(GAME, "fixedQuestIndex")) >= 6.0)) {
ata(GAME, "activeQuest", null)
updateQuestUI()
return Yok
}
var newQ: Any? = getNextQuest(ob(GAME, "fixedQuestIndex"))
ata(GAME, "activeQuest", genel("Object.assign", nes(), newQ, nes("current", 0.0, "claimed", false)))
rehydrateQuest(ob(GAME, "activeQuest"))
if (es(ob(ob(GAME, "activeQuest"), "type"), "own_land")) {
ata(ob(GAME, "activeQuest"), "current", ob(GAME, "totalCells"))
}
if ((es(ob(ob(GAME, "activeQuest"), "type"), "hold_check") && dogru(ob(ob(GAME, "activeQuest"), "resource")))) {
ata(ob(GAME, "activeQuest"), "current", veya(ob(ob(GAME, "inventory"), ob(ob(GAME, "activeQuest"), "resource"))) { 0.0 })
}
if (dogru(ob(ob(GAME, "activeQuest"), "checkFn"))) {
if (dogru(cm(ob(GAME, "activeQuest"), "checkFn"))) {
ata(ob(GAME, "activeQuest"), "current", ob(ob(GAME, "activeQuest"), "target"))
}
}
updateQuestUI()
return Yok
}
val generateNewQuest_f = Fn { a_ -> generateNewQuest() }

fun trackQuest(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var action: Any? = a0_
var amount: Any? = a1_
festTrack(action, amount)
jobHit(action, amount)
if ((!dogru(ob(GAME, "activeQuest")) || dogru(ob(ob(GAME, "activeQuest"), "claimed")))) {
return Yok
}
if (es(ob(ob(GAME, "activeQuest"), "type"), action)) {
ata(ob(GAME, "activeQuest"), "current", art(ob(ob(GAME, "activeQuest"), "current"), amount))
} else {
if (dogru(ob(ob(GAME, "activeQuest"), "checkFn"))) {
if (dogru(cm(ob(GAME, "activeQuest"), "checkFn"))) {
ata(ob(GAME, "activeQuest"), "current", ob(ob(GAME, "activeQuest"), "target"))
}
} else {
if ((es(ob(ob(GAME, "activeQuest"), "type"), "produce") && dogru(cm(action, "startsWith", "produce_")))) {
ata(ob(GAME, "activeQuest"), "current", art(ob(ob(GAME, "activeQuest"), "current"), amount))
}
}
}
if (kiyas(">", ob(ob(GAME, "activeQuest"), "current"), ob(ob(GAME, "activeQuest"), "target"))) {
ata(ob(GAME, "activeQuest"), "current", ob(ob(GAME, "activeQuest"), "target"))
}
updateQuestUI()
return Yok
}
val trackQuest_f = Fn { a_ -> trackQuest(a_.al(0), a_.al(1)) }

fun claimQuestReward(): Any? {
if ((!dogru(ob(GAME, "activeQuest")) || kiyas("<", ob(ob(GAME, "activeQuest"), "current"), ob(ob(GAME, "activeQuest"), "target")))) {
return Yok
}
var sq: Any? = ob(ob(GAME, "activeQuest"), "supply")
if (dogru(sq)) {
d9@ for (e9 in anahtarlar(sq)) {
var k: Any? = e9
if (kiyas("<", veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, ob(sq, k))) {
playSystemBeep("error")
return showModal("Eksik Ürün", "Teslim için stoğun yetersiz.", diz(nes("text", "Tamam", "bg", "#f44336")))
}
}
d10@ for (e10 in anahtarlar(sq)) {
var k: Any? = e10
ata(ob(GAME, "inventory"), k, say(ob(ob(GAME, "inventory"), k)) - (say(ob(sq, k))))
}
}
d11@ for (e11 in anahtarlar(ob(ob(GAME, "activeQuest"), "reward"))) {
var key: Any? = e11
if (es(key, "money")) {
addMoney(ob(ob(ob(GAME, "activeQuest"), "reward"), key))
} else {
if (es(key, "xp")) {
addXP(ob(ob(ob(GAME, "activeQuest"), "reward"), key))
} else {
if (!dogru(ob(ob(GAME, "inventory"), key))) {
ata(ob(GAME, "inventory"), key, 0.0)
}
ata(ob(GAME, "inventory"), key, art(ob(ob(GAME, "inventory"), key), ob(ob(ob(GAME, "activeQuest"), "reward"), key)))
}
}
}
playSystemBeep("high")
if (es(ob(ob(GAME, "activeQuest"), "type"), "spend_tool")) {
ata(ob(GAME, "flags"), "tool_quest_done", true)
}
if (es(ob(GAME, "tutorialStep"), 3.0)) {
ata(GAME, "fixedQuestIndex", 1.0)
} else {
arttir(GAME, "fixedQuestIndex", 1.0, false)
}
if (es(ob(GAME, "tutorialStep"), 3.0)) {
ata(GAME, "tutorialStep", 4.0)
cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "remove", "visible")
checkFarmLock()
saveGame()
updateTutorial()
updateQuestUI()
return Yok
}
generateNewQuest()
updateUI()
return Yok
}
val claimQuestReward_f = Fn { a_ -> claimQuestReward() }

fun tapQuestLine(a0_: Any? = Yok): Any? = Ekran.cagir("tapQuestLine", a0_)
val tapQuestLine_f = Fn { a_ -> tapQuestLine(a_.al(0)) }

fun toggleQuestDropdown(a0_: Any? = Yok): Any? = Ekran.cagir("toggleQuestDropdown", a0_)
val toggleQuestDropdown_f = Fn { a_ -> toggleQuestDropdown(a_.al(0)) }

fun toggleMoneyDropdown(a0_: Any? = Yok): Any? = Ekran.cagir("toggleMoneyDropdown", a0_)
val toggleMoneyDropdown_f = Fn { a_ -> toggleMoneyDropdown(a_.al(0)) }

fun updateQuestUI(): Any? = Ekran.cagir("updateQuestUI")
val updateQuestUI_f = Fn { a_ -> updateQuestUI() }

fun rankMissingReq(a0_: Any? = Yok): Any? {
var n: Any? = a0_
var P: Any? = ob(GAME, "producers")
if (es(ob(n, "id"), 5.0)) {
var st: Any? = checkAllBuildingsMaxed()
if (!dogru(ob(st, "isMaxed"))) {
return ob(st, "missingBuilding")
}
}
return null
}
val rankMissingReq_f = Fn { a_ -> rankMissingReq(a_.al(0)) }

fun rankUpReady(): Any? {
var n: Any? = ob(RANKS_DB, art(ob(GAME, "rank"), 1.0))
return (((!!dogru(n) && kiyas(">=", ob(GAME, "money"), ob(n, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(n, "xp"))) && !dogru(rankMissingReq(n)))
}
val rankUpReady_f = Fn { a_ -> rankUpReady() }

fun updateRankUI(): Any? = Ekran.cagir("updateRankUI")
val updateRankUI_f = Fn { a_ -> updateRankUI() }

fun showRankUp(a0_: Any? = Yok): Any? = Ekran.cagir("showRankUp", a0_)
val showRankUp_f = Fn { a_ -> showRankUp(a_.al(0)) }

fun buyRank(): Any? {
var nextRank: Any? = ob(RANKS_DB, art(ob(GAME, "rank"), 1.0))
if (!dogru(nextRank)) {
return Yok
}
var missingReq: Any? = null
if (es(ob(nextRank, "id"), 5.0)) {
var status: Any? = checkAllBuildingsMaxed()
if (!dogru(ob(status, "isMaxed"))) {
missingReq = ob(status, "missingBuilding")
}
}
if (dogru(missingReq)) {
playSystemBeep("error")
showModal("Rütbe Kilitli <svg class=ic><use href=#i-lock></use></svg>", ("<p><b>" + yaz(ob(nextRank, "name")) + "</b> olmak için şu şartı sağlamalısın:</p>\n            <p style=\"color:#d32f2f; font-weight:800;\">Eksik: " + yaz(missingReq) + "</p>\n            <p>Efsane olmak için tüm tesisleri en üst seviyeye çıkarmalısın.</p>"), diz(nes("text", "Tamam", "bg", "#f44336")))
return Yok
}
if ((kiyas(">=", ob(GAME, "money"), ob(nextRank, "cost")) && kiyas(">=", ob(GAME, "xp"), ob(nextRank, "xp")))) {
playSystemBeep("high")
addMoney((-say(ob(nextRank, "cost"))))
arttir(GAME, "rank", 1.0, false)
if (es(ob(GAME, "rank"), 5.0)) {
showEndScreen()
} else {
showRankUp(nextRank)
}
updateUI()
updateRankUI()
} else {
playSystemBeep("error")
}
return Yok
}
val buyRank_f = Fn { a_ -> buyRank() }

fun createInventoryUI(): Any? = Ekran.cagir("createInventoryUI")
val createInventoryUI_f = Fn { a_ -> createInventoryUI() }

fun toggleBag(a0_: Any? = Yok): Any? = Ekran.cagir("toggleBag", a0_)
val toggleBag_f = Fn { a_ -> toggleBag(a_.al(0)) }

fun bagTo(a0_: Any? = Yok): Any? = Ekran.cagir("bagTo", a0_)
val bagTo_f = Fn { a_ -> bagTo(a_.al(0)) }

fun scrollInv(a0_: Any? = Yok): Any? = Ekran.cagir("scrollInv", a0_)
val scrollInv_f = Fn { a_ -> scrollInv(a_.al(0)) }

fun showGlobalTooltip(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("showGlobalTooltip", a0_, a1_)
val showGlobalTooltip_f = Fn { a_ -> showGlobalTooltip(a_.al(0), a_.al(1)) }

fun updateUI(): Any? = Ekran.cagir("updateUI")
val updateUI_f = Fn { a_ -> updateUI() }

fun renderPanels(): Any? = Ekran.cagir("renderPanels")
val renderPanels_f = Fn { a_ -> renderPanels() }

fun flushUI(): Any? = Ekran.cagir("flushUI")
val flushUI_f = Fn { a_ -> flushUI() }

fun getMaxLand(): Any? {
if (es(turu(ob(GAME, "landRights")), "undefined")) {
return 1.0
}
return ob(GAME, "landRights")
}
val getMaxLand_f = Fn { a_ -> getMaxLand() }

fun checkAndBuyLandRight(): Any? {
var minLand: Any? = 5.0
var maxLand: Any? = 100.0
var targetXP: Any? = 420000.0
var calculatedLimit: Any? = 5.0
run {
var lands: Any? = 10.0
d12@ while (kiyas("<=", lands, maxLand)) {
var xpRequired: Any? = kotlin.math.floor((say(targetXP) * us(((say(lands) - 5.0) / 95.0), 2.0)))
if (kiyas(">=", ob(GAME, "xp"), xpRequired)) {
calculatedLimit = lands
} else {
break@d12
}
lands = art(lands, 5.0)
}
}
if (es(turu(ob(GAME, "landRights")), "undefined")) {
ata(GAME, "landRights", 5.0)
}
if (kiyas(">", calculatedLimit, ob(GAME, "landRights"))) {
ata(GAME, "landRights", calculatedLimit)
}
updateUI()
return Yok
}
val checkAndBuyLandRight_f = Fn { a_ -> checkAndBuyLandRight() }

fun toggleBuyMenu(): Any? = Ekran.cagir("toggleBuyMenu")
val toggleBuyMenu_f = Fn { a_ -> toggleBuyMenu() }

fun setBuyMode(a0_: Any? = Yok): Any? = Ekran.cagir("setBuyMode", a0_)
val setBuyMode_f = Fn { a_ -> setBuyMode(a_.al(0)) }

fun actBtn(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var l: Any? = a0_
var p: Any? = a1_
return ("<span class=bl>" + yaz(l) + "</span><span class=bp>" + yaz(p) + "</span>")
}
val actBtn_f = Fn { a_ -> actBtn(a_.al(0), a_.al(1)) }

fun fmtN(a0_: Any? = Yok): Any? {
var n: Any? = a0_
n = yuvarla(say(n))
if ((say(n) >= 1000000.0)) {
return (yaz(cm(cm((say(n) / 1000000.0), "toFixed", 1.0), "replace", ".0", "")) + "M")
}
if ((say(n) >= 10000.0)) {
return (yaz(cm(cm((say(n) / 1000.0), "toFixed", 1.0), "replace", ".0", "")) + "K")
}
return yaz(n)
}
val fmtN_f = Fn { a_ -> fmtN(a_.al(0)) }

fun updateButtonStates(): Any? = Ekran.cagir("updateButtonStates")
val updateButtonStates_f = Fn { a_ -> updateButtonStates() }

fun checkNotifications(): Any? {
var canDeliver: Any? = stallNote()
toggleNotify("nav-orders", canDeliver)
toggleNotify("nav-skills", ve(!!dogru(ob(GAME, "sk"))) { cm(SK12, "some", Fn f13@{ a_ -> 
var n: Any? = a_.al(0)
return@f13 es(skState(n), "can")
Yok }) })
var canBuild: Any? = false
cm(BUILDINGS_DB, "forEach", Fn f14@{ a_ -> 
var b: Any? = a_.al(0)
var i: Any? = a_.al(1)
var locked: Any? = ((say(i) > 0.0) && (!dogru(ob(ob(GAME, "producers"), ob(ob(BUILDINGS_DB, (say(i) - 1.0)), "id"))) || (say(ob(ob(ob(GAME, "producers"), ob(ob(BUILDINGS_DB, (say(i) - 1.0)), "id")), "level")) < 5.0)))
if ((((!dogru(ob(ob(GAME, "producers"), ob(b, "id"))) && !dogru(locked)) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp")))) {
canBuild = true
}
Yok })
toggleNotify("money-container", rankUpReady())
toggleNotify("nav-prod", veya(canBuild) { cm(genel("Object.values", ob(GAME, "producers")), "some", Fn f15@{ a_ -> 
var d: Any? = a_.al(0)
return@f15 (say(ob(d, "storage")) > 0.0)
Yok }) })
return Yok
}
val checkNotifications_f = Fn { a_ -> checkNotifications() }

fun toggleNotify(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var active: Any? = a1_
cm(G_World, "notify", id, !!dogru(active))
var el: Any? = cm(G_document, "getElementById", id)
if (dogru(el)) {
cm(ob(el, "classList"), "toggle", "notify", !!dogru(active))
}
return Yok
}
val toggleNotify_f = Fn { a_ -> toggleNotify(a_.al(0), a_.al(1)) }

fun buyLand(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var cx: Any? = a0_
var cz: Any? = a1_
var maxLand: Any? = getMaxLand()
if ((kiyas("<", ob(GAME, "totalCells"), maxLand) && kiyas(">=", ob(GAME, "money"), landCost))) {
playSystemBeep("coin")
addMoney((-say(landCost)))
landCost = kotlin.math.floor((say(landCost) * 1.08))
var idx: Any? = ob(GAME, "totalCells")
ata(ob(GAME, "farm"), idx, nes("state", 1.0, "timestamp", simdi(), "hazard", "weed", "cx", cx, "cz", cz))
arttir(GAME, "totalCells", 1.0, false)
cm(G_World, "addTile", idx)
trackQuest("own_land", 1.0)
if (!dogru(ob(ob(GAME, "flags"), "shownLandWarning"))) {
cm(G_World, "cancelPlace")
showModal("Yeni Arazi", "Temizlemeyi unutma!", diz(nes("text", "Tamam", "bg", "#4caf50")))
ata(ob(GAME, "flags"), "shownLandWarning", true)
}
updateUI()
saveGame()
} else {
playSystemBeep("error")
if (kiyas(">=", ob(GAME, "totalCells"), maxLand)) {
showLandLimitInfo()
}
}
return Yok
}
val buyLand_f = Fn { a_ -> buyLand(a_.al(0), a_.al(1)) }

fun landYield(): Any? {
return art((1.0 + say(ob(cm(diz(4.0, 6.0, 8.0), "filter", Fn f16@{ a_ -> 
var l: Any? = a_.al(0)
return@f16 kiyas(">=", ob(GAME, "areaLvl"), l)
Yok }), "length"))), getSkillLevel("harvest_boost"))
}
val landYield_f = Fn { a_ -> landYield() }

fun seedCap(): Any? {
return enb(40.0, (say(ob(GAME, "totalCells")) * 3.0))
}
val seedCap_f = Fn { a_ -> seedCap() }

fun sikOn(): Any? {
return (say(ob(ob(GAME, "inventory"), "seed")) >= enb(20.0, (say(ob(GAME, "totalCells")) * 1.5)))
}
val sikOn_f = Fn { a_ -> sikOn() }

fun seedBack(): Any? {
return kotlin.math.floor((((say(ob(ob(GAME, "inventory"), "seed")) - say(seedCap())) * say(getSeedCost(1.0))) / 2.0))
}
val seedBack_f = Fn { a_ -> seedBack() }

fun sellSeeds(): Any? {
if (kiyas("<=", ob(ob(GAME, "inventory"), "seed"), seedCap())) {
return Yok
}
var m: Any? = seedBack()
ata(ob(GAME, "inventory"), "seed", seedCap())
addMoney(m)
playSystemBeep("coin")
toast(("<b>Fazla tohum satıldı</b>+" + yaz(fmtN(m)) + " altın"))
updateUI()
saveGame()
return Yok
}
val sellSeeds_f = Fn { a_ -> sellSeeds() }

fun buySeed(a0_: Any? = Yok): Any? {
var forceOne: Any? = (if (a0_ === Yok) false else a0_)
var singleCost: Any? = getSeedCost(1.0)
var amount: Any? = 0.0
if (dogru(forceOne)) {
amount = 1.0
} else {
if (es(ob(GAME, "buyMode"), "max")) {
amount = kotlin.math.floor((say(ob(GAME, "money")) / say(singleCost)))
} else {
amount = tamSayi(ob(GAME, "buyMode"))
}
}
if (!dogru(forceOne)) {
amount = enk(say(amount), (say(seedCap()) - say(veya(ob(ob(GAME, "inventory"), "seed")) { 0.0 })))
}
if ((say(amount) <= 0.0)) {
if (!dogru(forceOne)) {
playSystemBeep("error")
}
return Yok
}
var totalCost: Any? = (say(singleCost) * say(amount))
if (kiyas(">=", ob(GAME, "money"), totalCost)) {
playSystemBeep("coin")
addMoney((-say(totalCost)))
if (!dogru(ob(ob(GAME, "inventory"), "seed"))) {
ata(ob(GAME, "inventory"), "seed", 0.0)
}
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), amount))
trackQuest("spend", totalCost)
updateUI()
} else {
playSystemBeep("error")
}
return Yok
}
val buySeed_f = Fn { a_ -> buySeed(a_.al(0)) }

fun addMoney(a0_: Any? = Yok): Any? {
var v: Any? = a0_
ata(GAME, "money", art(ob(GAME, "money"), v))
if ((say(v) > 0.0)) {
trackQuest("money_gained", v)
}
updateUI()
return Yok
}
val addMoney_f = Fn { a_ -> addMoney(a_.al(0)) }

fun addXP(a0_: Any? = Yok): Any? {
var v: Any? = a0_
if ((say(getSkillLevel("xp1")) > 0.0)) {
v = art(v, 1.0)
}
run {
var xl: Any? = getSkillLevel("xp_boost")
if (((say(xl) > 0.0) && (say(v) > 0.0))) {
v = kotlin.math.ceil((say(v) * (1.0 + (0.015 * say(xl)))))
}
if ((dogru(seferOn("konya")) && (say(v) > 0.0))) {
v = kotlin.math.ceil((say(v) * 1.1))
}
if ((dogru(perkOn("aylin")) && (say(v) > 0.0))) {
v = kotlin.math.ceil((say(v) * 1.03))
}
}
ata(GAME, "xp", art(ob(GAME, "xp"), v))
trackQuest("xp_gained", v)
checkAndBuyLandRight()
updateUI()
return Yok
}
val addXP_f = Fn { a_ -> addXP(a_.al(0)) }

fun plantAll(): Any? {
playSystemBeep("click")
run {
var kd: Any? = checkKind()
if (dogru(kd)) {
var n: Any? = 0.0
cm(ob(GAME, "farm"), "forEach", Fn f17@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((es(ob(t, "state"), 2.0) && (say(ob(ob(GAME, "seeds"), kd)) > 0.0))) {
arttir(ob(GAME, "seeds"), kd, -1.0, false)
plantSeed(i, kd)
n = say(n) + 1.0
}
Yok })
updateUI()
if (dogru(n)) {
return Yok
}
}
}
var emptyCount: Any? = 0.0
cm(ob(GAME, "farm"), "forEach", Fn f18@{ a_ -> 
var t: Any? = a_.al(0)
if (es(ob(t, "state"), 2.0)) {
emptyCount = say(emptyCount) + 1.0
}
Yok })
if (es(emptyCount, 0.0)) {
return showModal("Boş Yok", "Ekilecek alan yok.")
}
if (kiyas(">=", ob(ob(GAME, "inventory"), "seed"), emptyCount)) {
run {
var used: Any? = 0.0
var sv: Any? = (0.02 * say(getSkillLevel("seed_saver")))
run {
var k: Any? = 0.0
d19@ while (kiyas("<", k, emptyCount)) {
if ((rastgele() >= say(sv))) {
used = say(used) + 1.0
}
k = say(k) + 1.0
}
}
ata(ob(GAME, "inventory"), "seed", say(ob(ob(GAME, "inventory"), "seed")) - (say(used)))
}
cm(ob(GAME, "farm"), "forEach", Fn f20@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (es(ob(t, "state"), 2.0)) {
plantSeed(i)
}
Yok })
updateUI()
} else {
var needed: Any? = (say(emptyCount) - say(ob(ob(GAME, "inventory"), "seed")))
var cost: Any? = getSeedCost(needed)
if (kiyas(">=", ob(GAME, "money"), cost)) {
showModal("Tohum Yetersiz", ("Hepsini ekmek için " + yaz(needed) + " tohum eksik.<br>Eksikleri güncel fiyattan (<b>" + yaz(cost) + "<svg class=ic><use href=#i-coin></use></svg></b>) alıp ekelim mi?"), diz(nes("text", ("Al ve Ek (-" + yaz(cost) + "<svg class=ic><use href=#i-coin></use></svg>)"), "bg", "#4caf50", "fn", Fn f21@{ a_ -> 
addMoney((-say(cost)))
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), needed))
trackQuest("spend", cost)
plantAll()
Yok }), nes("text", "İptal", "bg", "#f44336")))
} else {
showModal("Yetersiz", ("Hepsini ekmek için " + yaz(needed) + " tohum eksik ve paran yetmiyor. (Gereken: " + yaz(cost) + "<svg class=ic><use href=#i-coin></use></svg>)"))
}
}
return Yok
}
val plantAll_f = Fn { a_ -> plantAll() }

fun harvestAll(): Any? {
playSystemBeep("click")
var count: Any? = 0.0
cm(ob(GAME, "farm"), "forEach", Fn f22@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (es(ob(t, "state"), 4.0)) {
handleCellClick(i, cm(G_World, "cell", i))
count = say(count) + 1.0
}
Yok })
if (es(count, 0.0)) {
showModal("Hasat Yok", "Toplanacak çilek yok.")
}
return Yok
}
val harvestAll_f = Fn { a_ -> harvestAll() }

fun cleanAll(): Any? {
playSystemBeep("click")
var weeds: Any? = diz()
cm(ob(GAME, "farm"), "forEach", Fn f23@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (es(ob(t, "state"), 1.0)) {
cm(weeds, "push", i)
}
Yok })
if (es(say(ob(weeds, "length")), 0.0)) {
return showModal("Tertemiz", "Temizlenecek ot yok.")
}
var instant: Any? = say(ob(weeds, "length"))
var manual: Any? = (say(ob(weeds, "length")) - say(instant))
if ((say(instant) > 0.0)) {
run {
var i: Any? = 0.0
d24@ while (kiyas("<", i, instant)) {
var idx: Any? = ob(weeds, i)
var reward: Any? = nes("money", 5.0, "xp", 2.0)
if (es(turu(getCleanReward_f), "function")) {
reward = getCleanReward()
}
addXP(ob(reward, "xp"))
addMoney(ob(reward, "money"))
trackQuest("clean_land", 1.0)
setTileState(idx, 2.0)
i = say(i) + 1.0
}
}
}
if ((say(manual) > 0.0)) {
run {
var i: Any? = instant
d25@ while ((say(i) < say(ob(weeds, "length")))) {
manualClean(ob(weeds, i))
i = say(i) + 1.0
}
}
if (!dogru(ob(ob(GAME, "flags"), "cleanWarned"))) {
showModal("Bilgi", ("" + yaz(instant) + " yer aletle temizlendi, kalan " + yaz(manual) + " yer için işçiler çalışıyor (elle temizlik)."), diz(nes("text", "Tamam", "bg", "#4caf50")))
ata(ob(GAME, "flags"), "cleanWarned", true)
}
}
updateUI()
return Yok
}
val cleanAll_f = Fn { a_ -> cleanAll() }

fun setupNative(): Any? = Ekran.cagir("setupNative")
val setupNative_f = Fn { a_ -> setupNative() }

fun holdRepeat(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? = Ekran.cagir("holdRepeat", a0_, a1_, a2_, a3_)
val holdRepeat_f = Fn { a_ -> holdRepeat(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun setupMerchantHold(): Any? = Ekran.cagir("setupMerchantHold")
val setupMerchantHold_f = Fn { a_ -> setupMerchantHold() }

fun setupHoldControls(): Any? = Ekran.cagir("setupHoldControls")
val setupHoldControls_f = Fn { a_ -> setupHoldControls() }

fun createCell(a0_: Any? = Yok): Any? {
var index: Any? = a0_
cm(G_World, "tile", index)
return Yok
}
val createCell_f = Fn { a_ -> createCell(a_.al(0)) }

fun updateCellVisual(a0_: Any? = Yok): Any? {
var cell: Any? = a0_
cm(G_World, "tile", say(ob(ob(cell, "dataset"), "index")))
return Yok
}
val updateCellVisual_f = Fn { a_ -> updateCellVisual(a_.al(0)) }

fun handleCellClick(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var index: Any? = a0_
var div: Any? = a1_
if (es(ob(GAME, "tutorialStep"), 6.0)) {
return Yok
}
if ((!dogru(helperMode) && (dogru(cm(ob(cm(G_document, "getElementById", "money-dropdown"), "classList"), "contains", "visible")) || dogru(cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "contains", "visible"))))) {
return Yok
}
if ((!dogru(helperMode) && dogru(cm(G_document, "querySelector", ".header-dropdown.visible")))) {
return Yok
}
var tile: Any? = ob(ob(GAME, "farm"), index)
if (es(ob(tile, "state"), 1.0)) {
run {
playSystemBeep("normal")
var reward: Any? = nes("money", 5.0, "xp", 2.0)
if (es(turu(getCleanReward_f), "function")) {
reward = getCleanReward()
}
addXP(ob(reward, "xp"))
addMoney(ob(reward, "money"))
trackQuest("clean_land", 1.0)
setTileState(index, 2.0)
if (es(ob(GAME, "tutorialStep"), 1.0)) {
ata(GAME, "tutorialStep", 2.0)
updateTutorial()
}
}
} else {
if (es(ob(tile, "state"), 2.0)) {
if ((!dogru(ob(GAME, "tutorialStep")) || (say(ob(GAME, "tutorialStep")) > 7.0))) {
var kd: Any? = checkKind()
if (dogru(kd)) {
playSystemBeep("normal")
arttir(ob(GAME, "seeds"), kd, -1.0, false)
plantSeed(index, kd)
updateUI()
return Yok
}
}
if ((say(ob(ob(GAME, "inventory"), "seed")) > 0.0)) {
playSystemBeep("normal")
if ((rastgele() < say(art((0.02 * say(getSkillLevel("seed_saver"))), (if (dogru(curHelper)) eff(curHelper, "tohum") else 0.0))))) {
floatAt(div, "Tohum kurtarıldı")
} else {
arttir(ob(GAME, "inventory"), "seed", -1.0, false)
}
run {
var sk: Any? = ve(sikOn()) { !((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0)) }
plantSeed(index)
if (dogru(sk)) {
arttir(ob(GAME, "inventory"), "seed", -1.0, false)
ata(tile, "sik", 1.0)
}
}
if ((es(ob(GAME, "tutorialStep"), 0.0) || es(ob(GAME, "tutorialStep"), 5.0))) {
trackQuest("plant_seed", 1.0)
}
updateUI()
if (es(ob(GAME, "tutorialStep"), 5.0)) {
ata(GAME, "tutorialStep", 6.0)
updateTutorial()
}
} else {
var c: Any? = getSeedCost(1.0)
if (dogru(helperMode)) {
if (((!es(curHelper, "ekici")) || (say(ob(GAME, "money")) < (say(c) * 5.0)))) {
return Yok
}
addMoney((-say(c)))
plantSeed(index)
updateUI()
return Yok
}
if (kiyas("<", ob(GAME, "money"), c)) {
playSystemBeep("error")
floatAt(div, "Tohum için altın yetmiyor")
} else {
buySeed(true)
arttir(ob(GAME, "inventory"), "seed", -1.0, false)
floatAt(div, ("-" + yaz(c) + " altın"))
plantSeed(index)
updateUI()
if (es(ob(GAME, "tutorialStep"), 5.0)) {
ata(GAME, "tutorialStep", 6.0)
updateTutorial()
}
}
}
} else {
if (es(ob(tile, "state"), 4.0)) {
if (es(ob(GAME, "tutorialStep"), 4.0)) {
return showModal("Ödül", "Önce görev ödülünü al!")
}
var bonus: Any? = 0.0
var hLvl: Any? = getSkillLevel("harvest_boost")
bonus = (say(landYield()) - 1.0)
comboHit(div)
var got: Any? = art(1.0, bonus)
if ((!dogru(helperMode) && dogru(getSkillLevel("el2")))) {
got = art(got, 2.0)
bonus = art(bonus, 2.0)
}
if (dogru(ob(tile, "sik"))) {
got = say(got) + 1.0
bonus = say(bonus) + 1.0
sil(tile, "sik")
}
if ((dogru(curHelper) && dogru(roll(curHelper, "bereket")))) {
got = say(got) + 1.0
}
if ((rastgele() < (0.015 * say(getSkillLevel("lucky_harvest"))))) {
got = say(got) * (2.0)
floatAt(div, "Şanslı! x2")
}
if ((dogru(cm(G_World, "nearItem", "kovan", index)) && (rastgele() < 0.15))) {
got = art(got, 1.0)
floatAt(div, "Arılar: +1")
}
run {
var kd: Any? = ob(tile, "kind")
festWeigh(kd, div)
if (dogru(kd)) {
var fav: Any? = es(ob(ob(KINDS, kd), "mevsim"), seasonIdx())
var n: Any? = art(art((1.0 + (if (dogru(fav)) 1.0 else 0.0)), getSkillLevel("kind2")), (if ((rastgele() < (0.015 * say(getSkillLevel("lucky_harvest"))))) 1.0 else 0.0))
ata(ob(GAME, "inventory"), kd, art(ob(ob(GAME, "inventory"), kd), n))
run { val o26 = ob(GAME, "stats"); val o26k: Any? = ("k_" + yaz(kd)); ata(o26, o26k, art(ob(o26, o26k), n)) }
flyBerry(div, kd)
if ((say(n) > 1.0)) {
floatAt(div, ("+" + yaz(n)))
}
bonus = 0.0
ata(tile, "kind", null)
} else {
ata(ob(GAME, "inventory"), "strawberry", art(ob(ob(GAME, "inventory"), "strawberry"), got))
flyBerry(div)
}
}
run {
var hg: Any? = getSkillLevel("harvest_gold")
if ((say(hg) > 0.0)) {
addMoney(enb(1.0, yuvarla(((say(marketBase()) * 0.015) * say(hg)))))
}
}
addXP((if (dogru(curHelper)) yuvarla(((5.0 * say(art(1.0, eff(curHelper, "merak")))) + (rastgele() * 0.49))) else 5.0))
arttir(GAME, "harvestCount", 1.0, false)
if (!dogru(helperMode)) {
jobHit("el")
raceHit("el")
}
trackQuest("harvest_strawberry", 1.0)
setTileState(index, 2.0)
if (es(ob(GAME, "tutorialStep"), 7.0)) {
ata(GAME, "tutorialStep", 0.0)
ata(GAME, "activeQuest", null)
ata(GAME, "fixedQuestIndex", enb(1.0, say(ob(GAME, "fixedQuestIndex"))))
generateNewQuest()
renderQuestLine()
saveGame()
showModal("Harika! ", "Temelleri öğrendin. Artık görevleri takip ederek çiftliğini büyütebilirsin! <p>Unutma ekilmeyen arazilerde <b>zararlılar</b> oluşur.</p>", diz(nes("text", "Tamam", "bg", "#2196f3", "timer", 3.0, "fn", Fn f27@{ a_ -> 
showWorldTips()
Yok })))
updateTutorial()
}
if ((say(bonus) > 0.0)) {
var floatTxt: Any? = cm(G_document, "createElement", "div")
ata(floatTxt, "className", "float-harvest-text")
ata(floatTxt, "innerHTML", ("+" + yaz(art(1.0, bonus)) + "<svg class=ic><use href=#i-strawberry></use></svg>"))
ata(ob(floatTxt, "style"), "left", (yaz(ob(cm(div, "getBoundingClientRect"), "left")) + "px"))
ata(ob(floatTxt, "style"), "top", (yaz(ob(cm(div, "getBoundingClientRect"), "top")) + "px"))
cm(ob(G_document, "body"), "appendChild", floatTxt)
sonra(Fn f28@{ a_ -> 
return@f28 cm(floatTxt, "remove")
Yok }, 1500.0)
}
}
}
}
return Yok
}
val handleCellClick_f = Fn { a_ -> handleCellClick(a_.al(0), a_.al(1)) }

fun floatAt(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("floatAt", a0_, a1_)
val floatAt_f = Fn { a_ -> floatAt(a_.al(0), a_.al(1)) }

fun setTileState(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var index: Any? = a0_
var state: Any? = a1_
ata(ob(ob(GAME, "farm"), index), "state", state)
ata(ob(ob(GAME, "farm"), index), "timestamp", simdi())
updateCellVisual(cm(G_World, "cell", index))
return Yok
}
val setTileState_f = Fn { a_ -> setTileState(a_.al(0), a_.al(1)) }

fun plantSeed(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var index: Any? = a0_
var kind: Any? = a1_
ata(ob(ob(GAME, "farm"), index), "kind", veya(kind) { null })
setTileState(index, 3.0)
var time: Any? = ata(ob(ob(GAME, "farm"), index), "grow", growMs(index))
trackQuest("plant_seed", 1.0)
sonra(Fn f29@{ a_ -> 
if (es(ob(ob(ob(GAME, "farm"), index), "state"), 3.0)) {
setTileState(index, 4.0)
}
Yok }, time)
return Yok
}
val plantSeed_f = Fn { a_ -> plantSeed(a_.al(0), a_.al(1)) }

fun checkAllBuildingsMaxed(): Any? {
var allBuildingsMaxLevel: Any? = true
var missingBuilding: Any? = null
d30@ for (e30 in yinele(BUILDINGS_DB)) {
var building: Any? = e30
var data: Any? = ob(ob(GAME, "producers"), ob(building, "id"))
if (!dogru(data)) {
allBuildingsMaxLevel = false
missingBuilding = ("" + yaz(ob(building, "name")) + " (Henüz İnşa Edilmemiş)")
break@d30
} else {
if ((say(ob(data, "level")) < 10.0)) {
allBuildingsMaxLevel = false
missingBuilding = ("" + yaz(ob(building, "name")) + " (Sv. " + yaz(ob(data, "level")) + "/10)")
break@d30
}
}
}
return nes("isMaxed", allBuildingsMaxLevel, "missingBuilding", missingBuilding)
}
val checkAllBuildingsMaxed_f = Fn { a_ -> checkAllBuildingsMaxed() }

fun manualClean(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var index: Any? = a0_
var isResume: Any? = (if (a1_ === Yok) false else a1_)
var totalDuration: Any? = 12.0
var lvl: Any? = getSkillLevel("clean")
if ((say(lvl) > 0.0)) {
totalDuration = enb(2.0, (12.0 - (say(lvl) * 2.0)))
}
if (!dogru(isResume)) {
ata(ob(ob(GAME, "farm"), index), "state", 5.0)
ata(ob(ob(GAME, "farm"), index), "cleanEnd", (simdi() + (say(totalDuration) * 1000.0)))
createCell(index)
saveGame()
} else {
if (!dogru(ob(ob(ob(GAME, "farm"), index), "cleanEnd"))) {
ata(ob(ob(GAME, "farm"), index), "cleanEnd", (simdi() + (say(totalDuration) * 1000.0)))
}
}
var now: Any? = simdi()
var remainingMs: Any? = (say(ob(ob(ob(GAME, "farm"), index), "cleanEnd")) - say(now))
var remainingSeconds: Any? = kotlin.math.ceil((say(remainingMs) / 1000.0))
var timerEl: Any? = cm(G_document, "getElementById", ("timer-" + yaz(index)))
if (dogru(timerEl)) {
ata(timerEl, "textContent", (if ((say(remainingSeconds) > 0.0)) remainingSeconds else 0.0))
}
if ((say(remainingSeconds) <= 0.0)) {
finishCleaning(index)
return Yok
}
var intv: Any? = Yok
intv = surekli(Fn f31@{ a_ -> 
var currentNow: Any? = simdi()
var leftMs: Any? = (say(ob(ob(ob(GAME, "farm"), index), "cleanEnd")) - say(currentNow))
var leftSec: Any? = kotlin.math.ceil((say(leftMs) / 1000.0))
var te: Any? = cm(G_document, "getElementById", ("timer-" + yaz(index)))
if (dogru(te)) {
ata(te, "textContent", leftSec)
}
if ((say(leftSec) <= 0.0)) {
iptal(intv)
finishCleaning(index)
}
Yok }, 1000.0)
return Yok
}
val manualClean_f = Fn { a_ -> manualClean(a_.al(0), a_.al(1)) }

fun finishCleaning(a0_: Any? = Yok): Any? {
var index: Any? = a0_
if (es(ob(ob(ob(GAME, "farm"), index), "state"), 5.0)) {
var reward: Any? = (if (es(turu(getCleanReward_f), "function")) getCleanReward() else nes("money", 5.0, "xp", 2.0))
addXP(ob(reward, "xp"))
addMoney(ob(reward, "money"))
trackQuest("clean_land", 1.0)
setTileState(index, 2.0)
sil(ob(ob(GAME, "farm"), index), "cleanEnd")
if (es(ob(GAME, "tutorialStep"), 1.0)) {
ata(GAME, "tutorialStep", 2.0)
updateTutorial()
}
saveGame()
updateUI()
}
return Yok
}
val finishCleaning_f = Fn { a_ -> finishCleaning(a_.al(0)) }

fun checkWeeds(): Any? {
if (es(seasonIdx(), 3.0)) {
return Yok
}
var now: Any? = simdi()
var limit: Any? = 20000.0
var lvl: Any? = getSkillLevel("auto_clean")
if ((say(lvl) > 0.0)) {
limit = art(limit, (say(lvl) * 25000.0))
}
cm(ob(GAME, "farm"), "forEach", Fn f32@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((es(ob(t, "state"), 2.0) && ((say(now) - say(ob(t, "timestamp"))) > say(limit)))) {
if ((rastgele() < 0.6)) {
var hazards: Any? = diz("weed", "lizard", "snake", "mosquito")
ata(ob(ob(GAME, "farm"), i), "hazard", ob(hazards, kotlin.math.floor((rastgele() * say(ob(hazards, "length"))))))
setTileState(i, 1.0)
}
}
Yok })
return Yok
}
val checkWeeds_f = Fn { a_ -> checkWeeds() }

fun getSeedCost(a0_: Any? = Yok): Any? {
var amount: Any? = (if (a0_ === Yok) 1.0 else a0_)
var cells: Any? = veya(ob(GAME, "totalCells")) { 1.0 }
return (enb(3.0, kotlin.math.floor((enk(120.0, (10.0 + kotlin.math.floor((say(cells) * 0.5)))) * (1.0 - (0.015 * say(getSkillLevel("cheap_seed"))))))) * say(amount))
}
val getSeedCost_f = Fn { a_ -> getSeedCost(a_.al(0)) }

fun marketBase(): Any? {
return (20.0 + (2.0 * enb(1.0, say(veya(ob(GAME, "totalCells")) { 1.0 }))))
}
val marketBase_f = Fn { a_ -> marketBase() }

fun strawScale(): Any? {
return (1.0 + ((2.75 * (enk(100.0, enb(5.0, say(veya(ob(GAME, "totalCells")) { 1.0 }))) - 5.0)) / 95.0))
}
val strawScale_f = Fn { a_ -> strawScale() }

fun refreshValueMult(): Any? {
d33@ for (e33 in yinele(BUILDINGS_DB)) {
var b: Any? = e33
var v: Any? = 0.0
d34@ for (e34 in anahtarlar(ob(b, "baseRecipe"))) {
var k: Any? = e34
var amt: Any? = ob(ob(b, "baseRecipe"), k)
if (es(k, "strawberry")) {
amt = yuvarla((say(amt) * say(strawScale())))
}
v = art(v, (say(amt) * say(ob(VALUE_MULT, k))))
}
ata(VALUE_MULT, ob(b, "product"), ((1.35 * say(v)) / say(ob(b, "output"))))
}
d35@ for (e35 in anahtarlar(DISH)) {
var k: Any? = e35
var v: Any? = 0.0
d36@ for (e36 in anahtarlar(ob(ob(DISH, k), "ing"))) {
var q: Any? = e36
v = art(v, (say(ob(ob(ob(DISH, k), "ing"), q)) * say(ob(VALUE_MULT, q))))
}
ata(VALUE_MULT, k, ((((1.2 * say(v)) * say(veya(ob(ob(DISH, k), "m")) { 1.0 })) * (if (dogru(seferOn("antep"))) 1.15 else 1.0)) * (1.0 + (0.15 * (say(dishLv(k)) - 1.0)))))
}
return Yok
}
val refreshValueMult_f = Fn { a_ -> refreshValueMult() }

fun itemValue(a0_: Any? = Yok): Any? {
var k: Any? = a0_
refreshValueMult()
return enb(1.0, yuvarla((say(marketBase()) * say(veya(ob(VALUE_MULT, k)) { 1.0 }))))
}
val itemValue_f = Fn { a_ -> itemValue(a_.al(0)) }

fun getRecipeCost(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var bId: Any? = a0_
var ingredient: Any? = a1_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f37@{ a_ -> 
var x: Any? = a_.al(0)
return@f37 es(ob(x, "id"), bId)
Yok })
var data: Any? = ob(ob(GAME, "producers"), bId)
var base: Any? = ob(ob(b, "baseRecipe"), ingredient)
if (es(ingredient, "strawberry")) {
base = yuvarla((say(base) * say(strawScale())))
}
if (!dogru(data)) {
return base
}
var reduction: Any? = kotlin.math.floor((say(base) * ((0.03 * (say(ob(data, "level")) - 1.0)) + (0.01 * say(getSkillLevel("recipe_saver"))))))
return enb(1.0, (say(base) - say(reduction)))
}
val getRecipeCost_f = Fn { a_ -> getRecipeCost(a_.al(0), a_.al(1)) }

fun getUpgradeTime(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var level: Any? = a1_
var base: Any? = 30000.0
if (es(id, "jam_factory")) {
base = 20000.0
} else {
if (es(id, "milk_factory")) {
base = 30000.0
} else {
if (es(id, "juice_bar")) {
base = 45000.0
} else {
if (es(id, "bakery")) {
base = 75000.0
} else {
if (es(id, "icecream_shop")) {
base = 120000.0
} else {
if (es(id, "candy_factory")) {
base = 180000.0
}
}
}
}
}
}
var time: Any? = (say(base) * us(say(level), 1.1))
var buildLvl: Any? = getSkillLevel("builder")
if ((say(buildLvl) > 0.0)) {
time = say(time) * (us(0.95, say(buildLvl)))
}
return kotlin.math.floor(say(time))
}
val getUpgradeTime_f = Fn { a_ -> getUpgradeTime(a_.al(0), a_.al(1)) }

fun formatTime(a0_: Any? = Yok): Any? {
var ms: Any? = a0_
var s: Any? = kotlin.math.floor((say(ms) / 1000.0))
if ((say(s) < 60.0)) {
return (yaz(s) + "s")
}
var m: Any? = kotlin.math.floor((say(s) / 60.0))
return (yaz(m) + "dk")
}
val formatTime_f = Fn { a_ -> formatTime(a_.al(0)) }

fun showBuildingInfo(a0_: Any? = Yok): Any? = Ekran.cagir("showBuildingInfo", a0_)
val showBuildingInfo_f = Fn { a_ -> showBuildingInfo(a_.al(0)) }

fun upMoney(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var b: Any? = a0_
var L: Any? = a1_
var v: Any? = (((say(ob(ob(b, "upgrade"), "money")) * say(L)) * us(1.28, (say(L) - 1.0))) * say(ob(UP_TIER, cm(BUILDINGS_DB, "indexOf", b))))
var k: Any? = us(10.0, enb(1.0, (kotlin.math.floor(kotlin.math.log10(say(v))) - 1.0)))
return (yuvarla((say(v) / say(k))) * say(k))
}
val upMoney_f = Fn { a_ -> upMoney(a_.al(0), a_.al(1)) }

fun upDisc(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return enb(1.0, kotlin.math.ceil((say(n) * (1.0 - (0.015 * say(getSkillLevel("upgrade_saver")))))))
}
val upDisc_f = Fn { a_ -> upDisc(a_.al(0)) }

fun startUpgrade(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var type: Any? = a1_
var data: Any? = ob(ob(GAME, "producers"), id)
if (dogru(ob(data, "upgrading"))) {
return Yok
}
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f38@{ a_ -> 
var x: Any? = a_.al(0)
return@f38 es(ob(x, "id"), id)
Yok })
var time: Any? = getUpgradeTime(id, ob(data, "level"))
var costMultiplier: Any? = 1.0
if ((es(id, "jam_factory") && (say(ob(data, "level")) >= 15.0))) {
costMultiplier = 2.0
}
if (es(type, "level")) {
var cost: Any? = upDisc(upMoney(b, ob(data, "level")))
var iAmt: Any? = upDisc(((say(ob(ob(b, "upgrade"), "itemAmt")) * say(ob(data, "level"))) * say(costMultiplier)))
var rAmt: Any? = upDisc(((say(ob(ob(b, "upgrade"), "rawAmt")) * say(ob(data, "level"))) * say(costMultiplier)))
if (((kiyas("<", ob(GAME, "money"), cost) || kiyas("<", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "item")), iAmt)) || kiyas("<", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "raw")), rAmt))) {
return showModal("Yetersiz", "Kaynak yetmiyor.")
}
addMoney((-say(cost)))
ata(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "item"), say(ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "item"))) - (say(iAmt)))
ata(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "raw"), say(ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "raw"))) - (say(rAmt)))
} else {
var cost: Any? = (200.0 + (kotlin.math.floor((say(ob(data, "maxStorage")) / 5.0)) * 100.0))
if (kiyas("<", ob(GAME, "money"), cost)) {
return showModal("Yetersiz", "Para yetmiyor.")
}
addMoney((-say(cost)))
}
playSystemBeep("normal")
ata(data, "upgrading", true)
ata(data, "upgradeType", type)
ata(data, "upgradeEnd", art(simdi(), time))
ata(data, "upgradeTotal", time)
updateUI()
return Yok
}
val startUpgrade_f = Fn { a_ -> startUpgrade(a_.al(0), a_.al(1)) }
