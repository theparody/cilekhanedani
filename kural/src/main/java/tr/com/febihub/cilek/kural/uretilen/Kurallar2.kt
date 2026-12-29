// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun bagTo(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var b: Any? = cm(G_document, "getElementById", "bag")
return (if (dogru(cm(ob(b, "classList"), "contains", "open"))) cm(G_document, "getElementById", ("inv-" + yaz(k))) else cm(G_document, "getElementById", "bag-chip"))
}
val bagTo_f = Fn { a_ -> bagTo(a_.al(0)) }

fun scrollInv(a0_: Any? = Yok): Any? {
var dir: Any? = a0_
cm(cm(G_document, "getElementById", "inventory-window"), "scrollBy", nes("left", (say(dir) * 150.0), "behavior", "smooth"))
playSystemBeep("click")
return Yok
}
val scrollInv_f = Fn { a_ -> scrollInv(a_.al(0)) }

fun showGlobalTooltip(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var e: Any? = a0_
var text: Any? = a1_
var tooltip: Any? = cm(G_document, "getElementById", "global-tooltip")
iptal(tooltipTimeout)
var rect: Any? = cm(ob(e, "currentTarget"), "getBoundingClientRect")
ata(tooltip, "textContent", text)
ata(ob(tooltip, "style"), "top", (yaz(art(ob(rect, "bottom"), 8.0)) + "px"))
ata(ob(tooltip, "style"), "left", (yaz(art(ob(rect, "left"), (say(ob(rect, "width")) / 2.0))) + "px"))
cm(ob(tooltip, "classList"), "add", "visible")
tooltipTimeout = sonra(Fn f47@{ a_ -> 
return@f47 cm(ob(tooltip, "classList"), "remove", "visible")
Yok }, 500.0)
return Yok
}
val showGlobalTooltip_f = Fn { a_ -> showGlobalTooltip(a_.al(0), a_.al(1)) }

fun updateUI(): Any? {
if (dogru(uiDirty)) {
return Yok
}
uiDirty = true
sonra(Fn f48@{ a_ -> 
uiDirty = false
flushUI()
Yok }, 0.0)
return Yok
}
val updateUI_f = Fn { a_ -> updateUI() }

fun renderPanels(): Any? {
if ((dogru(uiPressed) && !dogru(viewOpen("merchant")))) {
ata(renderPanels_f, "late", true)
ata(renderOrders_f, "logicOnly", true)
} else {
renderBuildings()
renderSkills()
renderFarmShop()
}
renderOrders()
ata(renderOrders_f, "logicOnly", false)
return Yok
}
val renderPanels_f = Fn { a_ -> renderPanels() }

fun flushUI(): Any? {
run {
var o: Any? = ob(flushUI_f, "m")
ata(flushUI_f, "m", ob(GAME, "money"))
if (((!es(o, Yok)) && !dogru(helperMode))) {
bigGain((say(ob(GAME, "money")) - say(o)))
}
}
rollNum("ui-money", ob(GAME, "money"))
rollNum("ui-xp", ob(GAME, "xp"))
d49@ for (e49 in anahtarlar(ob(GAME, "inventory"))) {
var k: Any? = e49
if (es(k, "tool")) {
continue@d49
}
var el: Any? = cm(G_document, "getElementById", ("inv-" + yaz(k)))
if (dogru(el)) {
var v: Any? = fmtN(ob(ob(GAME, "inventory"), k))
ata(ob(ob(el, "parentElement"), "style"), "display", (if ((say(ob(ob(GAME, "inventory"), k)) > 0.0)) "" else "none"))
if ((!es(ob(el, "textContent"), v))) {
ata(el, "textContent", v)
if (!dogru(helperMode)) {
var p: Any? = ob(el, "parentElement")
cm(ob(p, "classList"), "remove", "bump")
ob(p, "offsetWidth")
cm(ob(p, "classList"), "add", "bump")
}
}
}
}
if (es(merchantState, "here")) {
renderMerchantItems()
}
updateButtonStates()
checkNotifications()
run {
var eb: Any? = cm(G_document, "getElementById", "btn-endscreen")
if (dogru(eb)) {
ata(ob(eb, "style"), "display", (if ((say(ob(GAME, "rank")) >= 5.0)) "block" else "none"))
}
}
renderPanels()
renderSeedChip()
renderShop()
updateQuestUI()
renderQuestLine()
return Yok
}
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
d50@ while (kiyas("<=", lands, maxLand)) {
var xpRequired: Any? = kotlin.math.floor((say(targetXP) * us(((say(lands) - 5.0) / 95.0), 2.0)))
if (kiyas(">=", ob(GAME, "xp"), xpRequired)) {
calculatedLimit = lands
} else {
break@d50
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

fun toggleBuyMenu(): Any? {
playSystemBeep("click")
var drop: Any? = cm(G_document, "getElementById", "buy-dropdown")
cm(ob(drop, "classList"), "toggle", "visible")
if (dogru(cm(ob(drop, "classList"), "contains", "visible"))) {
sonra(Fn f51@{ a_ -> 
var closeFn: Any? = Yok
closeFn = Fn f52@{ a_ -> 
var e: Any? = a_.al(0)
if (!dogru(cm(ob(e, "target"), "closest", ".max-btn-wrapper"))) {
cm(ob(drop, "classList"), "remove", "visible")
cm(G_window, "removeEventListener", "click", closeFn)
}
Yok }
cm(G_window, "addEventListener", "click", closeFn)
Yok }, 100.0)
}
return Yok
}
val toggleBuyMenu_f = Fn { a_ -> toggleBuyMenu() }

fun setBuyMode(a0_: Any? = Yok): Any? {
var mode: Any? = a0_
playSystemBeep("click")
ata(GAME, "buyMode", mode)
var btn: Any? = cm(G_document, "getElementById", "btn-buy-mode")
ata(btn, "textContent", (if (es(mode, "max")) "MAX" else (yaz(mode) + "x")))
if ((!es(mode, 1.0))) {
cm(ob(btn, "classList"), "add", "active")
} else {
cm(ob(btn, "classList"), "remove", "active")
}
cm(ob(cm(G_document, "getElementById", "buy-dropdown"), "classList"), "remove", "visible")
updateUI()
return Yok
}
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

fun updateButtonStates(): Any? {
var maxLand: Any? = getMaxLand()
var landBtn: Any? = cm(G_document, "getElementById", "btn-land")
if (kiyas(">=", ob(GAME, "totalCells"), maxLand)) {
ata(landBtn, "disabled", true)
ata(landBtn, "innerHTML", actBtn("Arazi", ("Limit " + yaz(maxLand))))
} else {
if (kiyas("<", ob(GAME, "money"), landCost)) {
ata(landBtn, "disabled", true)
ata(landBtn, "innerHTML", actBtn("+ Arazi", art(fmtN(landCost), COIN)))
} else {
ata(landBtn, "disabled", false)
ata(landBtn, "innerHTML", actBtn("+ Arazi", art(fmtN(landCost), COIN)))
}
}
ata(cm(G_document, "getElementById", "farm-count-display"), "textContent", ("" + yaz(ob(GAME, "totalCells")) + "/" + yaz(maxLand)))
var seedBtn: Any? = cm(G_document, "getElementById", "btn-seed")
var mode: Any? = ob(GAME, "buyMode")
var seedAmount: Any? = 1.0
var seedCost: Any? = 0.0
var singleSeedCost: Any? = getSeedCost(1.0)
if (es(mode, "max")) {
seedAmount = kotlin.math.floor((say(ob(GAME, "money")) / say(singleSeedCost)))
seedAmount = enb(1.0, say(seedAmount))
seedCost = (say(singleSeedCost) * say(seedAmount))
} else {
seedAmount = tamSayi(mode)
seedCost = (say(singleSeedCost) * say(seedAmount))
}
var room: Any? = (say(seedCap()) - say(ob(ob(GAME, "inventory"), "seed")))
if (((say(room) > 0.0) && kiyas("<", room, seedAmount))) {
seedAmount = room
seedCost = (say(singleSeedCost) * say(room))
}
if ((say(room) <= 0.0)) {
ata(seedBtn, "disabled", true)
ata(seedBtn, "innerHTML", actBtn("Çanta dolu", "Ektikçe yer açılır"))
} else {
if ((kiyas(">=", ob(GAME, "money"), seedCost) && (say(seedAmount) > 0.0))) {
ata(seedBtn, "disabled", false)
ata(seedBtn, "innerHTML", actBtn((("+" + (if ((say(seedAmount) > 1.0)) (yaz(seedAmount) + " ") else "")) + "Tohum"), art(fmtN(seedCost), COIN)))
} else {
ata(seedBtn, "disabled", true)
if (es(mode, "max")) {
ata(seedBtn, "innerHTML", actBtn("+0 Tohum", "Yetersiz"))
} else {
ata(seedBtn, "innerHTML", actBtn((("+" + yaz(seedAmount)) + " Tohum"), art(fmtN(seedCost), COIN)))
}
}
}
var bulkDiv: Any? = cm(G_document, "getElementById", "bulk-actions")
var hasBulk: Any? = false
ata(ob(bulkDiv, "style"), "display", (if (dogru(hasBulk)) "flex" else "none"))
if (dogru(hasBulk)) {
ata(ob(cm(G_document, "getElementById", "btn-plant-all"), "style"), "display", (if ((say(getSkillLevel("plant_all")) > 0.0)) "block" else "none"))
ata(ob(cm(G_document, "getElementById", "btn-harvest-all"), "style"), "display", (if ((say(getSkillLevel("harvest_all")) > 0.0)) "block" else "none"))
ata(ob(cm(G_document, "getElementById", "btn-clean-all"), "style"), "display", (if ((say(getSkillLevel("clean_all")) > 0.0)) "block" else "none"))
}
return Yok
}
val updateButtonStates_f = Fn { a_ -> updateButtonStates() }

fun checkNotifications(): Any? {
var canDeliver: Any? = stallNote()
toggleNotify("nav-orders", canDeliver)
toggleNotify("nav-skills", ve(!!dogru(ob(GAME, "sk"))) { cm(SK12, "some", Fn f53@{ a_ -> 
var n: Any? = a_.al(0)
return@f53 es(skState(n), "can")
Yok }) })
var canBuild: Any? = false
cm(BUILDINGS_DB, "forEach", Fn f54@{ a_ -> 
var b: Any? = a_.al(0)
var i: Any? = a_.al(1)
var locked: Any? = ((say(i) > 0.0) && (!dogru(ob(ob(GAME, "producers"), ob(ob(BUILDINGS_DB, (say(i) - 1.0)), "id"))) || (say(ob(ob(ob(GAME, "producers"), ob(ob(BUILDINGS_DB, (say(i) - 1.0)), "id")), "level")) < 5.0)))
if ((((!dogru(ob(ob(GAME, "producers"), ob(b, "id"))) && !dogru(locked)) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp")))) {
canBuild = true
}
Yok })
toggleNotify("money-container", rankUpReady())
toggleNotify("nav-prod", veya(canBuild) { cm(genel("Object.values", ob(GAME, "producers")), "some", Fn f55@{ a_ -> 
var d: Any? = a_.al(0)
return@f55 (say(ob(d, "storage")) > 0.0)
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
return art((1.0 + say(ob(cm(diz(4.0, 6.0, 8.0), "filter", Fn f56@{ a_ -> 
var l: Any? = a_.al(0)
return@f56 kiyas(">=", ob(GAME, "areaLvl"), l)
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
cm(ob(GAME, "farm"), "forEach", Fn f57@{ a_ -> 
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
cm(ob(GAME, "farm"), "forEach", Fn f58@{ a_ -> 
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
d59@ while (kiyas("<", k, emptyCount)) {
if ((rastgele() >= say(sv))) {
used = say(used) + 1.0
}
k = say(k) + 1.0
}
}
ata(ob(GAME, "inventory"), "seed", say(ob(ob(GAME, "inventory"), "seed")) - (say(used)))
}
cm(ob(GAME, "farm"), "forEach", Fn f60@{ a_ -> 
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
showModal("Tohum Yetersiz", ("Hepsini ekmek için " + yaz(needed) + " tohum eksik.<br>Eksikleri güncel fiyattan (<b>" + yaz(cost) + "<svg class=ic><use href=#i-coin></use></svg></b>) alıp ekelim mi?"), diz(nes("text", ("Al ve Ek (-" + yaz(cost) + "<svg class=ic><use href=#i-coin></use></svg>)"), "bg", "#4caf50", "fn", Fn f61@{ a_ -> 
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
cm(ob(GAME, "farm"), "forEach", Fn f62@{ a_ -> 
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
cm(ob(GAME, "farm"), "forEach", Fn f63@{ a_ -> 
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
d64@ while (kiyas("<", i, instant)) {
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
d65@ while ((say(i) < say(ob(weeds, "length")))) {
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

fun setupNative(): Any? {
var C: Any? = ve(!es(turu(G_window), "undefined")) { ob(G_window, "Capacitor") }
if (((!dogru(C) || !dogru(ob(C, "isNativePlatform"))) || !dogru(cm(C, "isNativePlatform")))) {
return Yok
}
var App: Any? = ve(ob(C, "Plugins")) { ob(ob(C, "Plugins"), "App") }
if (!dogru(App)) {
return Yok
}
cm(App, "addListener", "backButton", Fn f66@{ a_ -> 
if (dogru(cm(ob(cm(G_document, "getElementById", "endgame-screen"), "classList"), "contains", "open"))) {
return@f66 closeEndScreen()
}
if (dogru(cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "contains", "open"))) {
return@f66 Yok
}
var dd: Any? = cm(G_document, "querySelector", ".header-dropdown.visible")
if (dogru(dd)) {
cm(ob(dd, "classList"), "remove", "visible")
return@f66 Yok
}
if (dogru(ob(G_World, "placing"))) {
return@f66 cm(G_World, "cancelPlace")
}
if (dogru(cm(ob(cm(G_document, "getElementById", "sheet"), "classList"), "contains", "open"))) {
return@f66 cm(G_World, "closeSheet")
}
cm(App, "exitApp")
Yok })
cm(App, "addListener", "appStateChange", Fn f67@{ a_ -> 
var st: Any? = a_.al(0)
if (!dogru(ob(st, "isActive"))) {
try {
saveGame()
} catch (h68: Exception) {
val alt1: Any? = hata(h68)
}
}
Yok })
return Yok
}
val setupNative_f = Fn { a_ -> setupNative() }

fun holdRepeat(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var root: Any? = a0_
var pick: Any? = a1_
var buy: Any? = a2_
var busy: Any? = a3_
var cur: Any? = null
var held: Any? = false
var t1: Any? = 0.0
var t2: Any? = 0.0
var n: Any? = 0.0
var tgt: Any? = null
var END: Any? = diz("pointerup", "pointercancel", "touchend", "touchcancel", "lostpointercapture")
var stop: Any? = Yok
stop = Fn f69@{ a_ -> 
iptal(t1)
iptal(t2)
if (dogru(tgt)) {
cm(END, "forEach", Fn f70@{ a_ -> 
var ev: Any? = a_.al(0)
return@f70 cm(tgt, "removeEventListener", ev, stop)
Yok })
}
tgt = null
if (es(cur, null)) {
return@f69 Yok
}
cur = null
if (dogru(busy)) {
cal(busy, false)
}
sonra(Fn f71@{ a_ -> 
held = false
Yok }, 80.0)
Yok }
var tick: Any? = Yok
tick = Fn f72@{ a_ -> 
if ((((es(cur, null) || dogru(ob(G_document, "hidden"))) || !dogru(ob(root, "offsetParent"))) || es(cal(buy, cur), false))) {
return@f72 cal(stop)
}
n = say(n) + 1.0
var c0: Any? = cur
var w0: Any? = cm(G_performance, "now")
sonra(Fn f73@{ a_ -> 
if (((!es(cur, null)) && es(cur, c0))) {
iptal(t2)
t2 = sonra(tick, enbL(75.0, (170.0 - (say(n) * 6.0)), ((say(cm(G_performance, "now")) - say(w0)) * 1.5)))
}
Yok }, 16.0)
Yok }
var down: Any? = Yok
down = Fn f74@{ a_ -> 
var e: Any? = a_.al(0)
if ((es(ob(e, "pointerType"), "mouse") && dogru(ob(e, "button")))) {
return@f74 Yok
}
cal(stop)
var k: Any? = cal(pick, ob(e, "target"))
if (es(k, null)) {
return@f74 Yok
}
cur = k
n = 0.0
held = false
tgt = ob(e, "target")
cm(END, "forEach", Fn f75@{ a_ -> 
var ev: Any? = a_.al(0)
return@f75 cm(tgt, "addEventListener", ev, stop)
Yok })
if (dogru(busy)) {
cal(busy, true)
}
t1 = sonra(Fn f76@{ a_ -> 
held = true
cal(tick)
Yok }, 420.0)
Yok }
cm(root, "addEventListener", "pointerdown", down)
cm(diz(Yay(END), "blur", "pagehide"), "forEach", Fn f77@{ a_ -> 
var ev: Any? = a_.al(0)
return@f77 cm(G_window, "addEventListener", ev, stop, true)
Yok })
cm(G_document, "addEventListener", "visibilitychange", stop)
cm(G_window, "addEventListener", "touchstart", Fn f78@{ a_ -> 
var e: Any? = a_.al(0)
if (((!es(cur, null)) && (say(ob(ob(e, "touches"), "length")) > 1.0))) {
cal(stop)
}
Yok }, true)
cm(G_window, "addEventListener", "pointermove", Fn f79@{ a_ -> 
var e: Any? = a_.al(0)
if ((((!es(cur, null)) && es(ob(e, "pointerType"), "mouse")) && !dogru(ob(e, "buttons")))) {
cal(stop)
}
Yok }, true)
cm(root, "addEventListener", "click", Fn f80@{ a_ -> 
var e: Any? = a_.al(0)
if (dogru(held)) {
cm(e, "stopPropagation")
cm(e, "preventDefault")
}
Yok }, true)
cm(root, "addEventListener", "contextmenu", Fn f81@{ a_ -> 
var e: Any? = a_.al(0)
return@f81 cm(e, "preventDefault")
Yok })
return Yok
}
val holdRepeat_f = Fn { a_ -> holdRepeat(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun setupMerchantHold(): Any? {
var mc: Any? = cm(G_document, "getElementById", "merchant-items")
holdRepeat(mc, Fn f82@{ a_ -> 
var t: Any? = a_.al(0)
var b: Any? = ve(ob(t, "closest")) { cm(t, "closest", "button[data-merch]") }
return@f82 (if ((dogru(b) && !dogru(ob(b, "disabled")))) ob(ob(b, "dataset"), "merch") else null)
Yok }, Fn f83@{ a_ -> 
var id: Any? = a_.al(0)
var it: Any? = Yok
it = cm(veya(ob(GAME, "activeMerchantItems")) { diz() }, "find", Fn f84@{ a_ -> 
var x: Any? = a_.al(0)
return@f84 es(ob(x, "id"), id)
Yok })
var q: Any? = merchantBuyAmount
if (((!dogru(it) || (!es(merchantState, "here"))) || (say(ob(GAME, "money")) < (say(ob(it, "unitPrice")) * say(q))))) {
return@f83 false
}
buyMerchItem(id, (say(ob(it, "unitPrice")) * say(q)), q)
Yok }, Fn f85@{ a_ -> 
var on: Any? = a_.al(0)
merchHold = on
if (!dogru(on)) {
sonra(renderMerchantItems_f, 90.0)
}
Yok })
return Yok
}
val setupMerchantHold_f = Fn { a_ -> setupMerchantHold() }

fun setupHoldControls(): Any? {
val d86l = yinele(diz(diz("btn-seed", buySeed_f, Fn f87@{ a_ -> 
return@f87 getSeedCost(1.0)
Yok })))
d86@ for (e86 in d86l) {
val p88: Any? = e86
var id: Any? = sira(p88, 0)
var fn: Any? = sira(p88, 1)
var price: Any? = sira(p88, 2)
var b: Any? = cm(G_document, "getElementById", id)
if (dogru(b)) {
holdRepeat(b, Fn f89@{ a_ -> 
return@f89 (if (dogru(ob(b, "disabled"))) null else id)
Yok }, Fn f90@{ a_ -> 
var m: Any? = ob(GAME, "money")
if (kiyas("<", m, cal(price))) {
return@f90 false
}
cal(fn)
if (kiyas(">=", ob(GAME, "money"), m)) {
return@f90 false
}
Yok })
}
}
return Yok
}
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
run { val o91 = ob(GAME, "stats"); val o91k: Any? = ("k_" + yaz(kd)); ata(o91, o91k, art(ob(o91, o91k), n)) }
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
showModal("Harika! ", "Temelleri öğrendin. Artık görevleri takip ederek çiftliğini büyütebilirsin! <p>Unutma ekilmeyen arazilerde <b>zararlılar</b> oluşur.</p>", diz(nes("text", "Tamam", "bg", "#2196f3", "timer", 3.0, "fn", Fn f92@{ a_ -> 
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
sonra(Fn f93@{ a_ -> 
return@f93 cm(floatTxt, "remove")
Yok }, 1500.0)
}
}
}
}
return Yok
}
val handleCellClick_f = Fn { a_ -> handleCellClick(a_.al(0), a_.al(1)) }

fun floatAt(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var el: Any? = a0_
var text: Any? = a1_
if (!dogru(el)) {
return Yok
}
var f: Any? = cm(G_document, "createElement", "div")
ata(f, "className", "float-harvest-text")
ata(f, "textContent", text)
var r: Any? = cm(el, "getBoundingClientRect")
ata(ob(f, "style"), "left", (yaz(ob(r, "left")) + "px"))
ata(ob(f, "style"), "top", (yaz(ob(r, "top")) + "px"))
cm(ob(G_document, "body"), "appendChild", f)
sonra(Fn f94@{ a_ -> 
return@f94 cm(f, "remove")
Yok }, 1500.0)
return Yok
}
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
sonra(Fn f95@{ a_ -> 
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
d96@ for (e96 in yinele(BUILDINGS_DB)) {
var building: Any? = e96
var data: Any? = ob(ob(GAME, "producers"), ob(building, "id"))
if (!dogru(data)) {
allBuildingsMaxLevel = false
missingBuilding = ("" + yaz(ob(building, "name")) + " (Henüz İnşa Edilmemiş)")
break@d96
} else {
if ((say(ob(data, "level")) < 10.0)) {
allBuildingsMaxLevel = false
missingBuilding = ("" + yaz(ob(building, "name")) + " (Sv. " + yaz(ob(data, "level")) + "/10)")
break@d96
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
intv = surekli(Fn f97@{ a_ -> 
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
cm(ob(GAME, "farm"), "forEach", Fn f98@{ a_ -> 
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
d99@ for (e99 in yinele(BUILDINGS_DB)) {
var b: Any? = e99
var v: Any? = 0.0
d100@ for (e100 in anahtarlar(ob(b, "baseRecipe"))) {
var k: Any? = e100
var amt: Any? = ob(ob(b, "baseRecipe"), k)
if (es(k, "strawberry")) {
amt = yuvarla((say(amt) * say(strawScale())))
}
v = art(v, (say(amt) * say(ob(VALUE_MULT, k))))
}
ata(VALUE_MULT, ob(b, "product"), ((1.35 * say(v)) / say(ob(b, "output"))))
}
d101@ for (e101 in anahtarlar(DISH)) {
var k: Any? = e101
var v: Any? = 0.0
d102@ for (e102 in anahtarlar(ob(ob(DISH, k), "ing"))) {
var q: Any? = e102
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
b = cm(BUILDINGS_DB, "find", Fn f103@{ a_ -> 
var x: Any? = a_.al(0)
return@f103 es(ob(x, "id"), bId)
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

fun showBuildingInfo(a0_: Any? = Yok): Any? {
var id: Any? = a0_
playSystemBeep("click")
var data: Any? = ob(ob(GAME, "producers"), id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f104@{ a_ -> 
var x: Any? = a_.al(0)
return@f104 es(ob(x, "id"), id)
Yok })
var currentSpeed: Any? = (say(ob(b, "baseTime")) / 1000.0)
run {
var i: Any? = 1.0
d105@ while (kiyas("<", i, ob(data, "level"))) {
currentSpeed = say(currentSpeed) * (0.9)
i = say(i) + 1.0
}
}
var currentDiscountPct: Any? = enk(40.0, kotlin.math.floor(((3.0 * (say(ob(data, "level")) - 1.0)) + (1.0 * say(getSkillLevel("recipe_saver"))))))
var msg: Any? = ("\n        <p><b>Seviye " + yaz(ob(data, "level")) + "</b></p>\n        <hr style=\"border:0; border-top:1px dashed #ddd; margin: 10px 0;\">\n        \n        <p>Üretim Hızı: <b>" + yaz(cm(currentSpeed, "toFixed", 1.0)) + "s</b> (Her seviyede %10 hızlanır)</p>\n        <p>Malzeme İndirimi: <b>%" + yaz(currentDiscountPct) + "</b></p>\n        \n        <hr style=\"border:0; border-top:1px dashed #ddd; margin: 10px 0;\">\n        \n        <p><b><svg class=ic><use href=#i-unlock></use></svg> Kilitler:</b></p>\n        <ul style=\"padding-left:20px; margin:5px 0;\">\n            <li>Sv. 1: Elle üretim</li>\n            <li>Sv. 10: Üretimci işe alınır " + (if ((say(ob(data, "level")) >= 10.0)) "<svg class=ic><use href=#i-check></use></svg>" else "<svg class=ic><use href=#i-lock></use></svg>") + "</li>\n            <li>Sv. 5 ve depo 50: Tedarikçi işe alınır " + (if ((say(ob(data, "level")) >= 5.0)) "<svg class=ic><use href=#i-check></use></svg>" else "<svg class=ic><use href=#i-lock></use></svg>") + "</li>\n        </ul>\n    ")
showModal(ob(b, "name"), "", diz(nes("text", "Tamam", "bg", "#2196f3")))
ata(cm(G_document, "getElementById", "modal-msg"), "innerHTML", msg)
return Yok
}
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
b = cm(BUILDINGS_DB, "find", Fn f106@{ a_ -> 
var x: Any? = a_.al(0)
return@f106 es(ob(x, "id"), id)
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

fun updateUpgradeTimers(): Any? {
var now: Any? = simdi()
d107@ for (e107 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e107
var data: Any? = ob(ob(GAME, "producers"), id)
if (dogru(ob(data, "upgrading"))) {
var timeLeft: Any? = kotlin.math.ceil(((say(ob(data, "upgradeEnd")) - say(now)) / 1000.0))
var min: Any? = kotlin.math.floor((say(timeLeft) / 60.0))
var sec: Any? = (say(timeLeft) % 60.0)
if (kiyas(">=", now, ob(data, "upgradeEnd"))) {
ata(data, "upgrading", false)
if (es(ob(data, "upgradeType"), "level")) {
arttir(data, "level", 1.0, false)
ata(data, "maxStorage", enb(say(ob(data, "maxStorage")), say(depoAt(ob(data, "level")))))
toast(("<b>" + yaz(ob(cm(BUILDINGS_DB, "find", Fn f108@{ a_ -> 
var x: Any? = a_.al(0)
return@f108 es(ob(x, "id"), id)
Yok }), "name")) + " Sv. " + yaz(ob(data, "level")) + "</b>" + (if (es(ob(data, "level"), 5.0)) "Artık tedarikçi alabilirsin" else (if (es(ob(data, "level"), 10.0)) "Artık üretimci alabilirsin" else "Tadilat tamamlandı"))))
cm(G_World, "celebrate", id)
trackQuest("upgrade_building", 1.0)
} else {
ata(data, "maxStorage", art(ob(data, "maxStorage"), 5.0))
toast(("<b>Depo genişledi</b>" + yaz(ob(cm(BUILDINGS_DB, "find", Fn f109@{ a_ -> 
var x: Any? = a_.al(0)
return@f109 es(ob(x, "id"), id)
Yok }), "name")) + ": " + yaz(ob(data, "maxStorage"))))
}
playSystemBeep("high")
updateUI()
}
}
}
return Yok
}
val updateUpgradeTimers_f = Fn { a_ -> updateUpgradeTimers() }

fun autoLoop(): Any? {
var now: Any? = simdi()
d110@ for (e110 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e110
var data: Any? = ob(ob(GAME, "producers"), id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f111@{ a_ -> 
var x: Any? = a_.al(0)
return@f111 es(ob(x, "id"), id)
Yok })
if (dogru(ob(data, "upgrading"))) {
continue@d110
}
if ((say(ob(data, "produceEnd")) > 0.0)) {
if (kiyas(">=", now, ob(data, "produceEnd"))) {
ata(data, "produceEnd", 0.0)
if (dogru(ob(data, "auto"))) {
gainWork((yaz(id) + "_p"))
}
var dbl: Any? = ve((rastgele() < say(art((0.01 * say(getSkillLevel("double_prod"))), (if (dogru(ob(data, "auto"))) eff((yaz(id) + "_p"), "cift") else 0.0))))) { veya(ob(data, "autoCollect")) { kiyas("<=", art(ob(data, "storage"), (2.0 * say(ob(b, "output")))), ob(data, "maxStorage")) } }
var outN: Any? = (say(ob(b, "output")) * (if (dogru(dbl)) 2.0 else 1.0))
if (dogru(ob(data, "autoCollect"))) {
ata(ob(GAME, "inventory"), ob(b, "product"), art(ob(ob(GAME, "inventory"), ob(b, "product")), outN))
cm(G_World, "haul", id)
var w: Any? = (yaz(id) + "_t")
gainWork(w)
if (dogru(roll(w, "bahsis"))) {
addMoney(yuvarla((say(marketBase()) * 1.5)))
}
if (dogru(roll(w, "sans"))) {
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), 3.0))
}
if (dogru(eff(w, "merak"))) {
addXP(yuvarla(((5.0 * say(eff(w, "merak"))) + (rastgele() * 0.99))))
}
} else {
ata(data, "storage", enk(say(ob(data, "maxStorage")), say(art(ob(data, "storage"), outN))))
if ((!dogru(ob(data, "auto")) && !dogru(cm(ob(cm(G_document, "getElementById", "production-view"), "classList"), "contains", "active-view")))) {
playSystemBeep("high")
}
}
addXP((5.0 + (3.0 * say(getSkillLevel("xp_prod")))))
trackQuest(("produce_" + yaz(ob(b, "product"))), outN)
trackQuest("produce", outN)
updateUI()
qNext(id, data)
}
} else {
qNext(id, data)
}
}
return Yok
}
val autoLoop_f = Fn { a_ -> autoLoop() }
