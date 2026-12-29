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
d6@ for (e6 in yinele(SK12)) {
var n: Any? = e6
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
ata(q, "checkFn", Fn f7@{ a_ -> 
return@f7 kiyas(">=", ob(GAME, "totalCells"), ob(q, "target"))
Yok })
} else {
if (es(ob(c, "t"), "build")) {
ata(q, "checkFn", Fn f8@{ a_ -> 
return@f8 !!dogru(ob(ob(GAME, "producers"), ob(c, "id")))
Yok })
} else {
if (es(ob(c, "t"), "level")) {
ata(q, "checkFn", Fn f9@{ a_ -> 
return@f9 (!!dogru(ob(ob(GAME, "producers"), ob(c, "id"))) && kiyas(">=", ob(ob(ob(GAME, "producers"), ob(c, "id")), "level"), ob(q, "target")))
Yok })
} else {
if (es(ob(c, "t"), "hold")) {
ata(q, "checkFn", Fn f10@{ a_ -> 
return@f10 kiyas(">=", veya(ob(ob(GAME, "inventory"), ob(c, "id"))) { 0.0 }, ob(q, "target"))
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

fun rerollHtml(a0_: Any? = Yok): Any? {
var isReady: Any? = a0_
if (((dogru(isReady) || ((!es(ob(GAME, "tutorialStep"), 0.0)) && (say(ob(GAME, "tutorialStep")) < 10.0))) || (say(ob(GAME, "fixedQuestIndex")) < 6.0))) {
return ""
}
var left: Any? = kotlin.math.ceil(((say(veya(ob(GAME, "questRerollAt")) { 0.0 }) - simdi()) / 1000.0))
if ((say(left) > 0.0)) {
return ("<div class=\"reroll-note\">Görev değiştirme: " + yaz(kotlin.math.floor((say(left) / 60.0))) + ":" + yaz(cm(("0" + yaz((say(left) % 60.0))), "slice", (-2.0))) + "</div>")
}
return ("<button class=\"btn-reroll\" onclick=\"rerollQuest()\">Görevi Değiştir</button>")
}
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

fun startMusicOnInteraction(): Any? {
if (es(ob(audioCtx, "state"), "suspended")) {
cm(audioCtx, "resume")
}
if (((dogru(cm(G_document, "getElementById", "fin")) && (say(ob(ob(GAME, "settings"), "musicVol")) > 0.0)) && !dogru(isMusicPlaying))) {
startMusicLoop()
}
return Yok
}
val startMusicOnInteraction_f = Fn { a_ -> startMusicOnInteraction() }

fun init(): Any? {
loadGame()
extrasInit()
melInit()
paintInit()
raceInit()
seferInit()
chefInit()
jobsInit()
ata(GAME, "till", genel("Object.assign", nes("t", veya(ob(GAME, "lastSave")) { simdi() }, "l", 1.0), ob(GAME, "till")))
stallInit()
ata(GAME, "catWear", veya(ob(GAME, "catWear")) { diz() })
d11@ for (e11 in yinele(ob(GAME, "items"))) {
var i: Any? = e11
if (((es(ob(i, "t"), "kedievi") && dogru(ob(i, "acc"))) && !dogru(cm(ob(GAME, "catWear"), "includes", ob(i, "acc"))))) {
cm(ob(GAME, "catWear"), "push", ob(i, "acc"))
}
}
ata(GAME, "till", genel("Object.assign", nes("t", veya(ob(GAME, "lastSave")) { simdi() }, "l", 1.0), ob(GAME, "till")))
v8Init()
v9Init()
v10Init()
v14Init()
if (dogru(ob(GAME, "activeQuest"))) {
rehydrateQuest(ob(GAME, "activeQuest"))
}
d12@ for (e12 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e12
var pp: Any? = ob(ob(GAME, "producers"), id)
ata(pp, "level", enk(10.0, say(ob(pp, "level"))))
ata(pp, "maxStorage", enb(say(veya(ob(pp, "maxStorage")) { 5.0 }), say(depoAt(ob(pp, "level")))))
ata(pp, "storage", enk(say(veya(ob(pp, "storage")) { 0.0 }), say(veya(ob(pp, "maxStorage")) { 5.0 })))
if ((say(ob(pp, "level")) < 10.0)) {
ata(pp, "auto", false)
}
if ((say(ob(pp, "level")) < 5.0)) {
ata(pp, "autoCollect", false)
}
}
if (!dogru(ob(GAME, "startedAt"))) {
ata(GAME, "startedAt", simdi())
}
sonra(Fn f13@{ a_ -> 
var screen: Any? = cm(G_document, "getElementById", "loading-screen")
if (dogru(screen)) {
cm(ob(screen, "classList"), "add", "fade-out")
sonra(Fn f14@{ a_ -> 
ata(ob(screen, "style"), "display", "none")
Yok }, 500.0)
}
Yok }, 2000.0)
if (((dogru(ob(G_window, "Capacitor")) && dogru(ob(G_Capacitor, "Plugins"))) && dogru(ob(ob(G_Capacitor, "Plugins"), "SplashScreen")))) {
cm(ob(ob(G_Capacitor, "Plugins"), "SplashScreen"), "hide")
}
var progress: Any? = 0.0
var spT: Any? = cm(G_performance, "now")
var bar: Any? = cm(G_document, "getElementById", "splash-bar")
var txt: Any? = cm(G_document, "getElementById", "loading-pct")
var screen: Any? = cm(G_document, "getElementById", "splash-screen")
run {
var T: Any? = diz("Tesisin üstündeki sol balon toplar, sağ balon üretir", "Tezgâhtar tutarsan raflar sen yokken de dolar", "Tesisin yanına tarla kurarsan daha hızlı üretir", "Kedini okşa, kargaları kovalasın", "Uzağa atılan oltaya nadir balık gelir", "Art arda hasat yaparsan seri altın kazandırır")
ata(cm(G_document, "getElementById", "sp-tip"), "textContent", ob(T, kotlin.math.floor((rastgele() * say(ob(T, "length"))))))
}
var interval: Any? = Yok
interval = surekli(Fn f15@{ a_ -> 
run {
var t: Any? = enk(1.0, ((say(cm(G_performance, "now")) - say(spT)) / 1900.0))
progress = yuvarla((100.0 * (1.0 - us((1.0 - say(t)), 1.6))))
}
if ((say(progress) > 100.0)) {
progress = 100.0
}
if (dogru(bar)) {
ata(ob(bar, "style"), "width", (yaz(progress) + "%"))
}
if (dogru(txt)) {
ata(txt, "textContent", progress)
}
if ((say(progress) >= 100.0)) {
iptal(interval)
sonra(Fn f16@{ a_ -> 
if (dogru(screen)) {
cm(ob(screen, "classList"), "add", "fade-out")
cm(G_World, "intro")
sonra(Fn f17@{ a_ -> 
ata(ob(screen, "style"), "display", "none")
Yok }, 600.0)
}
Yok }, 500.0)
}
Yok }, 30.0)
createInventoryUI()
if (es(say(ob(ob(GAME, "farm"), "length")), 0.0)) {
ata(ob(GAME, "farm"), 0.0, nes("state", 1.0, "timestamp", simdi(), "hazard", "weed"))
ata(GAME, "totalCells", 1.0)
ata(GAME, "tutorialStep", 0.0)
}
if (es(cm(store, "getItem", "SKIP_TUTORIAL"), "true")) {
ata(GAME, "tutorialStep", 10.0)
ata(GAME, "fixedQuestIndex", 6.0)
if ((say(ob(ob(GAME, "inventory"), "seed")) < 5.0)) {
ata(ob(GAME, "inventory"), "seed", 5.0)
}
cm(store, "removeItem", "SKIP_TUTORIAL")
}
guideInit()
cm(G_World, "load")
var now: Any? = simdi()
processOfflineProduction()
var hazardLimit: Any? = 20000.0
var autoCleanLvl: Any? = getSkillLevel("auto_clean")
if ((say(autoCleanLvl) > 0.0)) {
hazardLimit = art(hazardLimit, (say(autoCleanLvl) * 25000.0))
}
run {
var i: Any? = 0.0
d18@ while (kiyas("<", i, ob(GAME, "totalCells"))) {
run gd18@{
val i_d18: Any? = i
if (!dogru(ob(ob(GAME, "farm"), i_d18))) {
ata(ob(GAME, "farm"), i_d18, nes("state", 1.0, "timestamp", simdi(), "hazard", "weed"))
}
if (es(ob(ob(ob(GAME, "farm"), i_d18), "state"), 3.0)) {
var time: Any? = veya(ob(ob(ob(GAME, "farm"), i_d18), "grow")) { growMs(i_d18) }
var passed: Any? = (say(now) - say(ob(ob(ob(GAME, "farm"), i_d18), "timestamp")))
if (kiyas(">=", passed, time)) {
ata(ob(ob(GAME, "farm"), i_d18), "state", 4.0)
} else {
sonra(Fn f19@{ a_ -> 
if (es(ob(ob(ob(GAME, "farm"), i_d18), "state"), 3.0)) {
setTileState(i_d18, 4.0)
}
Yok }, (say(time) - say(passed)))
}
} else {
if (es(ob(ob(ob(GAME, "farm"), i_d18), "state"), 5.0)) {
createCell(i_d18)
manualClean(i_d18, true)
return@gd18
} else {
if (es(ob(ob(ob(GAME, "farm"), i_d18), "state"), 2.0)) {
var passed: Any? = (say(now) - say(ob(ob(ob(GAME, "farm"), i_d18), "timestamp")))
if (kiyas(">", passed, hazardLimit)) {
if ((rastgele() < 0.6)) {
var hazards: Any? = diz("weed", "lizard", "snake", "mosquito")
ata(ob(ob(GAME, "farm"), i_d18), "state", 1.0)
ata(ob(ob(GAME, "farm"), i_d18), "hazard", ob(hazards, kotlin.math.floor((rastgele() * say(ob(hazards, "length"))))))
ata(ob(ob(GAME, "farm"), i_d18), "timestamp", now)
}
}
}
}
}
createCell(i_d18)
}
i = say(i) + 1.0
}
}
if (!dogru(ob(GAME, "activeQuest"))) {
if ((say(ob(GAME, "tutorialStep")) >= 10.0)) {
generateNewQuest()
} else {
if (((es(ob(GAME, "tutorialStep"), 0.0) || es(ob(GAME, "tutorialStep"), 1.0)) || es(ob(GAME, "tutorialStep"), 2.0))) {
generateNewQuest()
}
}
}
if (!dogru(ob(GAME, "settings"))) {
ata(GAME, "settings", nes("musicVol", 50.0, "sfxVol", 50.0))
}
ata(cm(G_document, "getElementById", "range-music"), "value", ob(ob(GAME, "settings"), "musicVol"))
ata(cm(G_document, "getElementById", "disp-music"), "textContent", (yaz(ob(ob(GAME, "settings"), "musicVol")) + "%"))
ata(cm(G_document, "getElementById", "range-amb"), "value", ob(ob(GAME, "settings"), "ambVol"))
ata(cm(G_document, "getElementById", "disp-amb"), "textContent", (yaz(ob(ob(GAME, "settings"), "ambVol")) + "%"))
ata(cm(G_document, "getElementById", "range-sfx"), "value", ob(ob(GAME, "settings"), "sfxVol"))
ata(cm(G_document, "getElementById", "disp-sfx"), "textContent", (yaz(ob(ob(GAME, "settings"), "sfxVol")) + "%"))
run {
var hc: Any? = cm(G_document, "getElementById", "chk-haptic")
if (dogru(hc)) {
ata(hc, "checked", !es(ob(ob(GAME, "settings"), "haptic"), false))
if (!dogru(hapticSupported())) {
ata(hc, "disabled", true)
ata(hc, "checked", false)
ata(ob(cm(G_document, "getElementById", "haptic-note"), "style"), "display", "block")
}
}
}
surekli(updateMerchantTimer_f, 1000.0)
surekli(checkWeeds_f, 5000.0)
surekli(autoLoop_f, 100.0)
surekli(updateOrderTimer_f, 1000.0)
surekli(updateUpgradeTimers_f, 100.0)
surekli(autoSave_f, 500.0)
surekli(updateTutorial_f, 500.0)
cm(G_window, "addEventListener", "click", Fn f20@{ a_ -> 
var e: Any? = a_.al(0)
if ((es(ob(GAME, "tutorialStep"), 3.0) && dogru(cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "contains", "visible")))) {
cm(e, "stopPropagation")
cm(e, "preventDefault")
return@f20 Yok
}
if ((es(ob(GAME, "tutorialStep"), 4.0) && dogru(cm(ob(cm(G_document, "getElementById", "money-dropdown"), "classList"), "contains", "visible")))) {
cm(e, "stopPropagation")
cm(e, "preventDefault")
return@f20 Yok
}
if (!dogru(cm(cm(G_document, "getElementById", "xp-wrapper"), "contains", ob(e, "target")))) {
cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "remove", "visible")
}
if (!dogru(cm(cm(G_document, "getElementById", "money-wrapper"), "contains", ob(e, "target")))) {
cm(ob(cm(G_document, "getElementById", "money-dropdown"), "classList"), "remove", "visible")
}
checkFarmLock()
Yok })
if (false) {
showModal("Hoşgeldin Çiftçi! ", "<p>Sana küçük bir çiftlik miras kaldı.</p><p>Kendi çilek imparatorluğunu kurmak için büyük fırsat.</p><p>Hadi işe koyulalım, parmağı (<svg class=ic><use href=#i-handdown></use></svg>) takip et!</p>", diz(nes("text", "Başlayalım", "bg", "#4caf50", "fn", Fn f21@{ a_ -> 
ata(GAME, "tutorialStep", 1.0)
updateTutorial()
Yok })))
}
ata(cm(G_document, "getElementById", "chk-night"), "checked", !es(ob(ob(GAME, "settings"), "night"), false))
ata(cm(G_document, "getElementById", "sel-gfx"), "value", veya(ob(ob(GAME, "settings"), "gfx")) { "auto" })
cm(G_World, "setQuality", veya(ob(ob(GAME, "settings"), "gfx")) { "auto" })
flushUI()
checkAndBuyLandRight()
if (es(ob(GAME, "buyMode"), "max")) {
ata(GAME, "buyMode", 100.0)
}
var btnMode: Any? = cm(G_document, "getElementById", "btn-buy-mode")
if (dogru(btnMode)) {
ata(btnMode, "textContent", (if (es(ob(GAME, "buyMode"), "max")) "MAX" else (yaz(ob(GAME, "buyMode")) + "x")))
if ((!es(ob(GAME, "buyMode"), 1.0))) {
cm(ob(btnMode, "classList"), "add", "active")
}
}
return Yok
}
val init_f = Fn { a_ -> init() }

fun updateTutorial(): Any? {
var ptr: Any? = cm(G_document, "getElementById", "tutorial-pointer")
var blocker: Any? = cm(G_document, "getElementById", "tutorial-blocker")
cm(cm(G_document, "querySelectorAll", ".tutorial-focus"), "forEach", Fn f22@{ a_ -> 
var el: Any? = a_.al(0)
return@f22 cm(ob(el, "classList"), "remove", "tutorial-focus")
Yok })
cm(ob(ob(G_document, "body"), "classList"), "remove", "tutorial-active")
ata(ob(ptr, "style"), "display", "none")
ata(ob(blocker, "style"), "display", "none")
if (es(ob(GAME, "tutorialStep"), 0.0)) {
return Yok
}
if (es(ob(GAME, "tutorialStep"), 1.0)) {
if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 1.0)) {
pointToElement(cm(G_World, "cell", 0.0), "Tarlayı Temizle")
}
} else {
if (es(ob(GAME, "tutorialStep"), 2.0)) {
var questDrop: Any? = cm(G_document, "getElementById", "quest-dropdown")
if (!dogru(cm(ob(questDrop, "classList"), "contains", "visible"))) {
pointToElement(cm(G_document, "getElementById", "xp-container"), "Görevi Aç")
}
} else {
if (es(ob(GAME, "tutorialStep"), 3.0)) {
var claimBtn: Any? = cm(G_document, "querySelector", ".btn-claim.ready")
if (dogru(claimBtn)) {
pointToElement(claimBtn, "Ödülü Al!")
} else {
var questDrop: Any? = cm(G_document, "getElementById", "quest-dropdown")
if (!dogru(cm(ob(questDrop, "classList"), "contains", "visible"))) {
ata(GAME, "tutorialStep", 2.0)
}
}
} else {
if (es(ob(GAME, "tutorialStep"), 4.0)) {
cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "remove", "visible")
var moneyDrop: Any? = cm(G_document, "getElementById", "money-dropdown")
if (!dogru(cm(ob(moneyDrop, "classList"), "contains", "visible"))) {
pointToElement(cm(G_document, "getElementById", "money-container"), "Rütbeni Gör")
} else {
var wrapper: Any? = cm(G_document, "getElementById", "money-wrapper")
cm(ob(wrapper, "classList"), "add", "tutorial-focus")
cm(ob(ob(G_document, "body"), "classList"), "add", "tutorial-active")
}
} else {
if (es(ob(GAME, "tutorialStep"), 5.0)) {
cm(ob(cm(G_document, "getElementById", "money-dropdown"), "classList"), "remove", "visible")
if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 2.0)) {
pointToElement(cm(G_World, "cell", 0.0), "Tohum Ek")
}
} else {
if (es(ob(GAME, "tutorialStep"), 6.0)) {
if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 4.0)) {
ata(GAME, "tutorialStep", 7.0)
updateTutorial()
return Yok
}
ata(ob(blocker, "style"), "display", "flex")
} else {
if (es(ob(GAME, "tutorialStep"), 7.0)) {
if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 4.0)) {
pointToElement(cm(G_World, "cell", 0.0), "Hasat Et!")
}
}
}
}
}
}
}
}
return Yok
}
val updateTutorial_f = Fn { a_ -> updateTutorial() }

fun pointToElement(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var el: Any? = a0_
var text: Any? = a1_
if (!dogru(el)) {
return Yok
}
cm(G_World, "setTutTile", !!dogru(ob(el, "isTile")))
if (dogru(ob(el, "isTile"))) {
cm(G_World, "focusTile", 0.0)
}
var ptr: Any? = cm(G_document, "getElementById", "tutorial-pointer")
var msg: Any? = cm(G_document, "getElementById", "tutorial-msg")
var rect: Any? = cm(el, "getBoundingClientRect")
if (dogru(text)) {
ata(msg, "textContent", text)
}
ata(ob(ptr, "style"), "display", "flex")
var leftPos: Any? = art(ob(rect, "left"), (say(ob(rect, "width")) / 2.0))
ata(ob(ptr, "style"), "left", (yaz(leftPos) + "px"))
if ((say(ob(rect, "top")) < 150.0)) {
ata(ptr, "innerHTML", (("<div class=\"tutorial-emoji\"><svg class=ic><use href=#i-handup></use></svg></div><div class=\"tutorial-text\" id=\"tutorial-msg\">" + yaz(veya(text) { "" })) + "</div>"))
ata(ob(ptr, "style"), "top", (yaz(art(ob(rect, "bottom"), 10.0)) + "px"))
} else {
ata(ptr, "innerHTML", (("<div class=\"tutorial-text\" id=\"tutorial-msg\">" + yaz(veya(text) { "" })) + "</div><div class=\"tutorial-emoji\"><svg class=ic><use href=#i-handdown></use></svg></div>"))
ata(ob(ptr, "style"), "top", (yaz((say(ob(rect, "top")) - 80.0)) + "px"))
}
cm(ob(el, "classList"), "add", "tutorial-focus")
cm(ob(ob(G_document, "body"), "classList"), "add", "tutorial-active")
return Yok
}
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
} catch (h23: Exception) {
val e: Any? = hata(h23)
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
cm(allItems, "forEach", Fn f24@{ a_ -> 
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
} catch (h25: Exception) {
val e: Any? = hata(h25)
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

fun resetGame(): Any? {
resetting = true
cm(store, "removeItem", SAVE_KEY)
cm(G_location, "reload")
return Yok
}
val resetGame_f = Fn { a_ -> resetGame() }

fun nativeHaptics(): Any? {
var C: Any? = ve(!es(turu(G_window), "undefined")) { ob(G_window, "Capacitor") }
return veya(ve(ve(C) { ob(C, "Plugins") }) { ob(ob(C, "Plugins"), "Haptics") }) { null }
}
val nativeHaptics_f = Fn { a_ -> nativeHaptics() }

fun hapticSupported(): Any? {
return (!!dogru(nativeHaptics()) || ((!es(turu(G_navigator), "undefined")) && !!dogru(ob(G_navigator, "vibrate"))))
}
val hapticSupported_f = Fn { a_ -> hapticSupported() }

fun haptic(a0_: Any? = Yok): Any? {
var type: Any? = a0_
if ((dogru(ob(GAME, "settings")) && es(ob(ob(GAME, "settings"), "haptic"), false))) {
return Yok
}
var H: Any? = nativeHaptics()
if (dogru(H)) {
try {
val p26: Any? = veya(ob(NATIVE_H, type)) { ob(NATIVE_H, "normal") }
var k: Any? = sira(p26, 0)
var v: Any? = sira(p26, 1)
cm(genel("Promise.resolve", (if (es(k, "impact")) cm(H, "impact", nes("style", v)) else cm(H, "notification", nes("type", v)))), "catch", Fn f27@{ a_ -> Yok })
} catch (h28: Exception) {
val alt1: Any? = hata(h28)
}
return Yok
}
if ((es(turu(G_navigator), "undefined") || !dogru(ob(G_navigator, "vibrate")))) {
return Yok
}
try {
cm(G_navigator, "vibrate", veya(ob(HAPTIC, type)) { 10.0 })
} catch (h29: Exception) {
val alt1: Any? = hata(h29)
}
return Yok
}
val haptic_f = Fn { a_ -> haptic(a_.al(0)) }

fun playSystemBeep(a0_: Any? = Yok): Any? {
var type: Any? = a0_
try {
beepNow(type)
} catch (h30: Exception) {
val alt1: Any? = hata(h30)
}
return Yok
}
val playSystemBeep_f = Fn { a_ -> playSystemBeep(a_.al(0)) }

fun beepNow(a0_: Any? = Yok): Any? {
var type: Any? = (if (a0_ === Yok) "normal" else a0_)
if (dogru(helperMode)) {
return Yok
}
var nowMs: Any? = simdi()
if (((say(nowMs) - say(veya(ob(lastBeep, type)) { 0.0 })) < 45.0)) {
return Yok
}
ata(lastBeep, type, nowMs)
haptic(type)
if ((say(ob(ob(GAME, "settings"), "sfxVol")) <= 0.0)) {
return Yok
}
if (es(ob(audioCtx, "state"), "suspended")) {
cm(audioCtx, "resume")
}
var t0: Any? = ob(audioCtx, "currentTime")
var v: Any? = ((say(ob(ob(GAME, "settings"), "sfxVol")) / 100.0) * 0.14)
d31@ for (e31 in yinele(veya(ob(SFX, type)) { ob(SFX, "normal") })) {
val p32: Any? = e31
var f: Any? = sira(p32, 0)
var d: Any? = sira(p32, 1)
var len: Any? = sira(p32, 2)
var w: Any? = sira(p32, 3)
var k: Any? = sira(p32, 4)
var o: Any? = cm(audioCtx, "createOscillator")
var g: Any? = cm(audioCtx, "createGain")
ata(o, "type", w)
ata(ob(o, "frequency"), "value", (say(f) * (if (es(type, "normal")) (0.96 + (rastgele() * 0.08)) else 1.0)))
cm(ob(g, "gain"), "setValueAtTime", 0.0, art(t0, d))
cm(ob(g, "gain"), "linearRampToValueAtTime", (say(v) * say(k)), art(art(t0, d), 0.008))
cm(ob(g, "gain"), "exponentialRampToValueAtTime", 0.0008, art(art(t0, d), len))
cm(o, "connect", g)
cm(g, "connect", ob(audioCtx, "destination"))
cm(o, "start", art(t0, d))
cm(o, "stop", art(art(art(t0, d), len), 0.02))
}
return Yok
}
val beepNow_f = Fn { a_ -> beepNow(a_.al(0)) }

fun updateSetting(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var type: Any? = a0_
var val_: Any? = a1_
if (es(type, "night")) {
ata(ob(GAME, "settings"), "night", !!dogru(val_))
return Yok
}
if (es(type, "gfx")) {
ata(ob(GAME, "settings"), "gfx", val_)
cm(G_World, "setQuality", val_)
return Yok
}
if (es(type, "haptic")) {
ata(ob(GAME, "settings"), "haptic", !!dogru(val_))
if (dogru(val_)) {
haptic("high")
}
return Yok
}
val_ = tamSayi(val_)
if (es(type, "amb")) {
ata(ob(GAME, "settings"), "ambVol", val_)
ata(cm(G_document, "getElementById", "disp-amb"), "textContent", (yaz(val_) + "%"))
return Yok
}
if (es(type, "music")) {
ata(ob(GAME, "settings"), "musicVol", val_)
ata(cm(G_document, "getElementById", "disp-music"), "textContent", (yaz(val_) + "%"))
if (((say(val_) > 0.0) && !dogru(isMusicPlaying))) {
startMusicLoop()
}
if (es(val_, 0.0)) {
stopMusicLoop()
}
} else {
if (es(type, "sfx")) {
ata(ob(GAME, "settings"), "sfxVol", val_)
ata(cm(G_document, "getElementById", "disp-sfx"), "textContent", (yaz(val_) + "%"))
run {
var r: Any? = cm(G_document, "querySelector", "input[type=range][oninput*=\"sfx\"]")
if ((dogru(r) && (!es(say(ob(r, "value")), val_)))) {
ata(r, "value", val_)
}
}
}
}
return Yok
}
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
d33@ for (e33 in anahtarlar(sq)) {
var k: Any? = e33
if (kiyas("<", veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, ob(sq, k))) {
playSystemBeep("error")
return showModal("Eksik Ürün", "Teslim için stoğun yetersiz.", diz(nes("text", "Tamam", "bg", "#f44336")))
}
}
d34@ for (e34 in anahtarlar(sq)) {
var k: Any? = e34
ata(ob(GAME, "inventory"), k, say(ob(ob(GAME, "inventory"), k)) - (say(ob(sq, k))))
}
}
d35@ for (e35 in anahtarlar(ob(ob(GAME, "activeQuest"), "reward"))) {
var key: Any? = e35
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

fun tapQuestLine(a0_: Any? = Yok): Any? {
var ev: Any? = a0_
if ((dogru(ob(GAME, "jobs")) && dogru(jobsOn()))) {
cm(ev, "stopPropagation")
var i: Any? = lineJob()
var j: Any? = ob(ob(ob(GAME, "jobs"), "L"), i)
if (((simdi() - say(claimedAt)) < 700.0)) {
return Yok
}
if ((say(i) < 0.0)) {
return openBox()
}
if ((dogru(j) && dogru(jobDone(j)))) {
claimedAt = simdi()
return claimJob(i, cm(G_document, "getElementById", "quest-line"))
}
return openJobs()
}
if (((simdi() - say(claimedAt)) < 700.0)) {
return cm(ev, "stopPropagation")
}
var q: Any? = ob(GAME, "activeQuest")
if (((!dogru(q) || kiyas("<", ob(q, "current"), ob(q, "target"))) || ((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0)))) {
return toggleQuestDropdown(ev)
}
cm(ev, "stopPropagation")
var r: Any? = Yok
r = cm(cm(genel("Object.keys", ob(q, "reward")), "map", Fn f36@{ a_ -> 
var k: Any? = a_.al(0)
return@f36 ((("+" + yaz(fmtN(ob(ob(q, "reward"), k)))) + " ") + yaz((if (es(k, "money")) "altın" else (if (es(k, "xp")) "XP" else (if (dogru(ob(ITEMS_INFO, k))) ob(ob(ITEMS_INFO, k), "name") else k)))))
Yok }), "join", ", ")
var i: Any? = ob(GAME, "fixedQuestIndex")
claimQuestReward()
if ((!es(ob(GAME, "fixedQuestIndex"), i))) {
claimedAt = simdi()
renderQuestLine()
cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "remove", "visible")
toast(("<b>Görev tamam</b>" + yaz(r)))
}
return Yok
}
val tapQuestLine_f = Fn { a_ -> tapQuestLine(a_.al(0)) }

fun toggleQuestDropdown(a0_: Any? = Yok): Any? {
var event: Any? = a0_
cm(event, "stopPropagation")
if ((dogru(ob(GAME, "jobs")) && dogru(jobsOn()))) {
return openJobs()
}
playSystemBeep("click")
var drop: Any? = cm(G_document, "getElementById", "quest-dropdown")
if ((es(ob(GAME, "tutorialStep"), 3.0) && dogru(cm(ob(drop, "classList"), "contains", "visible")))) {
return Yok
}
cm(ob(drop, "classList"), "toggle", "visible")
cm(ob(cm(G_document, "getElementById", "money-dropdown"), "classList"), "remove", "visible")
updateQuestUI()
checkFarmLock()
if ((es(ob(GAME, "tutorialStep"), 2.0) && dogru(cm(ob(drop, "classList"), "contains", "visible")))) {
ata(GAME, "tutorialStep", 3.0)
updateTutorial()
}
return Yok
}
val toggleQuestDropdown_f = Fn { a_ -> toggleQuestDropdown(a_.al(0)) }

fun toggleMoneyDropdown(a0_: Any? = Yok): Any? {
var event: Any? = a0_
cm(event, "stopPropagation")
playSystemBeep("click")
var drop: Any? = cm(G_document, "getElementById", "money-dropdown")
cm(ob(drop, "classList"), "toggle", "visible")
cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "remove", "visible")
updateRankUI()
checkFarmLock()
if ((es(ob(GAME, "tutorialStep"), 4.0) && dogru(cm(ob(drop, "classList"), "contains", "visible")))) {
updateTutorial()
sonra(Fn f37@{ a_ -> 
if (es(ob(GAME, "tutorialStep"), 4.0)) {
ata(GAME, "tutorialStep", 5.0)
cm(ob(drop, "classList"), "remove", "visible")
checkFarmLock()
updateTutorial()
}
Yok }, 2000.0)
}
return Yok
}
val toggleMoneyDropdown_f = Fn { a_ -> toggleMoneyDropdown(a_.al(0)) }

fun updateQuestUI(): Any? {
if (((say(ob(GAME, "tutorialStep")) >= 3.0) && (say(ob(GAME, "tutorialStep")) <= 6.0))) {
var container: Any? = cm(G_document, "getElementById", "quest-dropdown")
var badge: Any? = cm(G_document, "getElementById", "xp-container")
ata(container, "innerHTML", "<div style=\"padding:15px; text-align:center; color:#999; font-style:italic;\">Yeni görev bekleniyor...<br><span style=\"font-size:0.8em\">Öğreticiyi tamamla!</span></div>")
cm(ob(badge, "classList"), "remove", "notify")
return Yok
}
var q: Any? = ob(GAME, "activeQuest")
var container: Any? = cm(G_document, "getElementById", "quest-dropdown")
var badge: Any? = cm(G_document, "getElementById", "xp-container")
if ((dogru(ob(GAME, "jobs")) && dogru(jobsOn()))) {
cm(ob(container, "classList"), "remove", "visible")
cm(ob(badge, "classList"), "remove", "notify")
return Yok
}
if (!dogru(q)) {
var emptyMsg: Any? = "Yeni görev bekleniyor..."
if ((say(ob(GAME, "tutorialStep")) < 10.0)) {
emptyMsg = art(emptyMsg, "<br><span style=\"font-size:0.8em\">Öğreticiyi tamamla!</span>")
} else {
emptyMsg = art(emptyMsg, "<br><button onclick=\"generateNewQuest()\" style=\"margin-top:5px; font-size:0.8em; padding:5px 10px; cursor:pointer;\">Görev Al</button>")
}
ata(container, "innerHTML", ("<div style=\"padding:15px; text-align:center; color:#999; font-style:italic;\">" + yaz(emptyMsg) + "</div>"))
cm(ob(badge, "classList"), "remove", "notify")
return Yok
}
syncQuest(q)
if ((dogru(ob(q, "checkFn")) && dogru(cm(q, "checkFn")))) {
ata(q, "current", ob(q, "target"))
}
var pct: Any? = enk(100.0, ((say(ob(q, "current")) / say(ob(q, "target"))) * 100.0))
var isReady: Any? = kiyas(">=", ob(q, "current"), ob(q, "target"))
if (dogru(isReady)) {
cm(ob(badge, "classList"), "add", "notify")
} else {
cm(ob(badge, "classList"), "remove", "notify")
}
var rewardHtml: Any? = ""
d38@ for (e38 in anahtarlar(ob(q, "reward"))) {
var key: Any? = e38
var icon: Any? = (if (dogru(ob(ITEMS_INFO, key))) ob(ob(ITEMS_INFO, key), "icon") else (if (es(key, "money")) "<svg class=ic><use href=#i-coin></use></svg>" else (if (es(key, "xp")) "<svg class=ic><use href=#i-star></use></svg>" else "")))
rewardHtml = art(rewardHtml, ("" + yaz(icon) + yaz(ob(ob(q, "reward"), key)) + " "))
}
ata(container, "innerHTML", ("<div class=\"quest-header-text\">" + yaz(veya(ob(q, "title")) { "GÖREV" }) + " #" + yaz(art(ob(GAME, "fixedQuestIndex"), 1.0)) + "</div><div class=\"quest-item\"><div style=\"display:flex; justify-content:space-between; align-items:center; margin-bottom:5px;\"><span class=\"quest-title\">" + yaz(ob(q, "text")) + "</span><span style=\"font-size:0.8em; font-weight:800; color:" + (if (dogru(isReady)) "#4caf50" else "#666") + "\">" + yaz(ob(q, "current")) + "/" + yaz(ob(q, "target")) + "</span></div><div style=\"font-size:0.8em; color:#666; margin-bottom:5px;\">" + yaz(veya(ob(q, "desc")) { "" }) + "</div><div class=\"quest-progress-bar\"><div class=\"quest-progress-fill\" style=\"width:" + yaz(pct) + "%; background:" + (if (dogru(isReady)) "#4caf50" else "#8e24aa") + "\"></div></div><div class=\"quest-reward-box\"><span class=\"reward-tag\">Ödül: " + yaz(rewardHtml) + "</span>" + (if (dogru(isReady)) ("<button class=\"btn-claim ready\" onclick=\"claimQuestReward()\">ÖDÜLÜ AL</button>") else ("<span style=\"font-size:0.8em; opacity:0.5\">Devam Et...</span>")) + "</div></div>"))
cm(container, "insertAdjacentHTML", "beforeend", rerollHtml(isReady))
return Yok
}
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

fun updateRankUI(): Any? {
var container: Any? = cm(G_document, "getElementById", "rank-info-container")
var currentRank: Any? = ob(RANKS_DB, ob(GAME, "rank"))
var nextRank: Any? = ob(RANKS_DB, art(ob(GAME, "rank"), 1.0))
var html: Any? = ("<div class=\"rank-card\">\n                <span class=\"rank-title\">" + yaz(ob(currentRank, "name")) + "</span>\n                <span class=\"rank-bonus\">+%" + yaz((say(ob(currentRank, "bonus")) * 100.0)) + " Kazanç</span>\n                <p style=\"font-size:0.8em; color:#666;\">" + yaz(ob(currentRank, "desc")) + "</p>\n            </div>")
if (dogru(nextRank)) {
var missing: Any? = rankMissingReq(nextRank)
var canBuy: Any? = ((kiyas(">=", ob(GAME, "money"), ob(nextRank, "cost")) && kiyas(">=", ob(GAME, "xp"), ob(nextRank, "xp"))) && !dogru(missing))
html = art(html, ("<div style=\"margin-top:10px; border-top:1px dashed #ddd; padding-top:10px;\">\n                    <div style=\"font-weight:800; font-size:0.9em; margin-bottom:5px;\">Sıradaki: " + yaz(ob(nextRank, "name")) + "</div>\n                    <div style=\"font-size:0.85em; color:#555; margin-bottom:5px;\">Gereken: " + yaz(cm(ob(nextRank, "cost"), "toLocaleString", "tr-TR")) + "<svg class=ic><use href=#i-coin></use></svg> / " + yaz(cm(ob(nextRank, "xp"), "toLocaleString", "tr-TR")) + "<svg class=ic><use href=#i-star></use></svg></div>\n                    " + (if (dogru(missing)) ("<div style=\"font-size:0.8em; color:#d32f2f; font-weight:800; margin-bottom:6px;\">Eksik: " + yaz(missing) + "</div>") else "") + "\n                    <button class=\"btn-rankup\" onclick=\"buyRank()\" " + (if (dogru(canBuy)) "" else "disabled") + ">\n                        Rütbe Atla (" + yaz(cm(ob(nextRank, "cost"), "toLocaleString", "tr-TR")) + "<svg class=ic><use href=#i-coin></use></svg>)\n                    </button>\n                </div>"))
} else {
html = art(html, ("<div style=\"margin-top:10px; color:#4caf50; font-weight:800;\">Maksimum Rütbe! <svg class=ic><use href=#i-crown></use></svg></div>"))
}
ata(container, "innerHTML", html)
return Yok
}
val updateRankUI_f = Fn { a_ -> updateRankUI() }

fun showRankUp(a0_: Any? = Yok): Any? {
var r: Any? = a0_
var nb: Any? = Yok
nb = cm(BUILDINGS_DB, "filter", Fn f39@{ a_ -> 
var b: Any? = a_.al(0)
return@f39 (es(ob(b, "rank"), ob(r, "id")) && !dogru(ob(ob(GAME, "producers"), ob(b, "id"))))
Yok })
var nx: Any? = ob(RANKS_DB, art(ob(r, "id"), 1.0))
cm(G_World, "confetti")
showModal(("<span class=\"rk-b\"><svg class=\"sh\" viewBox=\"0 0 112 104\"><path d=\"M56 3l20 9 22-2 3 21 10 19-13 17-5 21-21 1-16 12-16-12-21-1-5-21L1 50l10-19 3-21 22 2z\" fill=\"#8c46bd\" stroke=\"#ecdcf7\" stroke-width=\"5\" stroke-linejoin=\"round\"/></svg>" + yaz(svgI("crown")) + "</span>" + yaz(ob(r, "name")) + " oldun"), ("<div class=\"rk\"><p>Köyde adın artık böyle anılıyor.</p><div class=\"rk-g\">" + yaz(COIN) + "<div><small>Tezgâhta her satış</small><b>%" + yaz(yuvarla((say(ob(r, "bonus")) * 100.0))) + " daha kazançlı</b></div></div>" + (if (dogru(say(ob(nb, "length")))) ("<h4>Artık kurabilirsin</h4><div class=\"lv-n\">" + yaz(cm(cm(nb, "map", Fn f40@{ a_ -> 
var b: Any? = a_.al(0)
return@f40 ("<div><span>" + yaz(bimg(ob(b, "id"))) + "</span><b>" + yaz(ob(b, "name")) + "</b></div>")
Yok }), "join", "")) + "</div>") else "") + "<div class=\"rk-s\">" + yaz(cm(cm(RANKS_DB, "map", Fn f41@{ a_ -> 
var q: Any? = a_.al(0)
return@f41 ("<div class=\"" + (if (kiyas("<", ob(q, "id"), ob(r, "id"))) "ok" else (if (es(ob(q, "id"), ob(r, "id"))) "on" else "")) + "\"><i>" + (if (kiyas("<=", ob(q, "id"), ob(r, "id"))) "<svg viewBox=\"0 0 24 24\"><path d=\"M5 13l5 5 9-11\"/></svg>" else "") + "</i>" + yaz(ob(q, "name")) + "</div>")
Yok }), "join", "")) + "</div>" + (if (dogru(nx)) ("<p class=\"rk-n\">Sıradaki: <b>" + yaz(ob(nx, "name")) + "</b>, " + yaz(fmtN(ob(nx, "cost"))) + yaz(COIN) + " " + yaz(fmtN(ob(nx, "xp"))) + yaz(svgI("star")) + "</p>") else "") + "</div>"), diz(nes("text", "Devam et", "bg", "#35a04c")))
var fill: Any? = Yok
fill = Fn f42@{ a_ -> 
var e: Any? = cm(G_document, "querySelector", "#modal-msg img[data-b]")
if (!dogru(e)) {
return@f42 Yok
}
val p43: Any? = cm(ob(ob(e, "dataset"), "b"), "split", "|")
var id: Any? = sira(p43, 0)
var k: Any? = sira(p43, 1)
ata(e, "src", veya(ob(BIMG, k)) { ata(BIMG, k, cm(G_World, "buildShot", id)) })
cm(e, "removeAttribute", "data-b")
sonra(fill, 40.0)
Yok }
sonra(fill, 60.0)
return Yok
}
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

fun createInventoryUI(): Any? {
var track: Any? = cm(G_document, "getElementById", "inventory-track")
ata(track, "innerHTML", "")
var ORD: Any? = diz("seed", "strawberry", "dag", "beyaz", "altin", "balik", "tavuk")
val d44l = yinele(diz(Yay(ORD), Yay(cm(genel("Object.keys", ob(GAME, "inventory")), "filter", Fn f45@{ a_ -> 
var k: Any? = a_.al(0)
return@f45 !dogru(cm(ORD, "includes", k))
Yok }))))
d44@ for (e44 in d44l) {
var key: Any? = e44
if (es(key, "tool")) {
continue@d44
}
var info: Any? = ob(ITEMS_INFO, key)
if (!dogru(info)) {
continue@d44
}
var div: Any? = cm(G_document, "createElement", "div")
ata(div, "className", "inv-item")
ata(div, "innerHTML", ("<span class=\"inv-icon\">" + yaz(ob(info, "icon")) + "</span><b class=\"inv-count\" id=\"inv-" + yaz(key) + "\">0</b><small>" + yaz(ob(info, "name")) + "</small>"))
ata(ob(div, "style"), "display", "none")
cm(track, "appendChild", div)
}
return Yok
}
val createInventoryUI_f = Fn { a_ -> createInventoryUI() }

fun toggleBag(a0_: Any? = Yok): Any? {
var on: Any? = a0_
var e: Any? = cm(G_document, "getElementById", "bag")
var o: Any? = cm(ob(e, "classList"), "toggle", "open", on)
cm(ob(cm(G_document, "getElementById", "seed-pop"), "classList"), "remove", "open")
playSystemBeep("click")
return o
}
val toggleBag_f = Fn { a_ -> toggleBag(a_.al(0)) }
