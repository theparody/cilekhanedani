// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun processOfflineProduction(): Any? {
var d: Any? = (simdi() - say(veya(ob(GAME, "lastSave")) { simdi() }))
ata(offlineRun_f, "last", simdi())
if ((say(d) < 10000.0)) {
return Yok
}
var R: Any? = offlineRun(d)
if ((say(d) >= 180000.0)) {
sonra(Fn f171@{ a_ -> 
return@f171 welcome(d, R)
Yok }, 2600.0)
}
return Yok
}
val processOfflineProduction_f = Fn { a_ -> processOfflineProduction() }

fun gapCheck(): Any? {
var now: Any? = simdi()
var g: Any? = (say(now) - say(veya(ob(offlineRun_f, "last")) { now }))
ata(offlineRun_f, "last", now)
if ((say(g) > 45000.0)) {
var R: Any? = offlineRun(g)
if ((say(g) >= 300000.0)) {
sonra(Fn f172@{ a_ -> 
return@f172 welcome(g, R)
Yok }, 600.0)
}
}
return Yok
}
val gapCheck_f = Fn { a_ -> gapCheck() }

fun welcome(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var ms: Any? = a0_
var R: Any? = a1_
var m: Any? = kotlin.math.floor((say(ms) / 60000.0))
var t: Any? = (if ((say(m) >= 60.0)) ("" + yaz(kotlin.math.floor((say(m) / 60.0))) + " saat" + (if (dogru((say(m) % 60.0))) (" " + yaz((say(m) % 60.0)) + " dk") else "")) else (yaz(m) + " dk"))
var g: Any? = (if (dogru(tillOn())) tillNow() else 0.0)
if ((!dogru(g) && !dogru(say(ob(R, "length"))))) {
return Yok
}
whenFree(Fn f173@{ a_ -> 
return@f173 showModal("Tekrar hoş geldin", ("<div class=\"wb\"><p>" + yaz(t) + " yoktun, çiftlik boş durmadı.</p>" + (if (dogru(g)) ("<div class=\"wb-g\">" + yaz(COIN) + "<b id=\"wb-n\">" + yaz(fmtN(g)) + "</b><small>Kasada bekliyor</small></div>") else "") + (if (dogru(say(ob(R, "length")))) ("<div class=\"wb-l\">" + yaz(cm(cm(R, "map", Fn f174@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f174 ("<div style=\"animation-delay:" + yaz((0.15 + (say(i) * 0.08))) + "s\">" + yaz(ob(r, 0.0)) + "<span><b>" + yaz(ob(r, 1.0)) + "</b><small>" + yaz(ob(r, 3.0)) + "</small></span><em>+" + yaz(fmtN(ob(r, 2.0))) + "</em></div>")
Yok }), "join", "")) + "</div>") else "") + "</div>"), diz(nes("text", (if (dogru(g)) "Topla" else "Devam et"), "bg", "#35a04c", "fn", Fn f175@{ a_ -> 
if (dogru(g)) {
tillTap(cm(G_document, "getElementById", "modal-title"))
}
Yok })))
Yok })
return Yok
}
val welcome_f = Fn { a_ -> welcome(a_.al(0), a_.al(1)) }

fun rollNum(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("rollNum", a0_, a1_)
val rollNum_f = Fn { a_ -> rollNum(a_.al(0), a_.al(1)) }

fun calm(): Any? {
return veya(ob(G_document, "hidden")) { ob(cal(G_matchMedia, "(prefers-reduced-motion: reduce)"), "matches") }
}
val calm_f = Fn { a_ -> calm() }

fun coinFly(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("coinFly", a0_, a1_)
val coinFly_f = Fn { a_ -> coinFly(a_.al(0), a_.al(1)) }

fun bigGain(a0_: Any? = Yok): Any? {
var d: Any? = a0_
if ((((say(d) >= (say(marketBase()) * 2.0)) && ((simdi() - say(ob(lastTap, "t"))) < 900.0)) && !dogru(cm(G_document, "querySelector", ".cfly")))) {
coinFly(nes("getBoundingClientRect", Fn f176@{ a_ -> 
return@f176 nes("left", ob(lastTap, "x"), "top", ob(lastTap, "y"), "width", 1.0, "height", 1.0)
Yok }), enk(9.0, (4.0 + kotlin.math.floor(kotlin.math.log10(say(d))))))
}
return Yok
}
val bigGain_f = Fn { a_ -> bigGain(a_.al(0)) }

fun comboHit(a0_: Any? = Yok): Any? {
var el: Any? = a0_
if (dogru(helperMode)) {
return Yok
}
var now: Any? = simdi()
ata(combo, "n", (if (((say(now) - say(ob(combo, "t"))) < 1100.0)) art(ob(combo, "n"), 1.0) else 1.0))
ata(combo, "t", now)
if (dogru(ob(GAME, "jobs"))) {
d177@ for (e177 in yinele(ob(ob(GAME, "jobs"), "L"))) {
var j: Any? = e177
if ((dogru(j) && es(ob(j, "c"), "seri"))) {
ata(j, "r", (if (((say(now) - say(veya(ob(j, "lt")) { 0.0 })) < 2500.0)) art(veya(ob(j, "r")) { 0.0 }, 1.0) else 1.0))
ata(j, "lt", now)
ata(j, "m", enb(say(veya(ob(j, "m")) { 0.0 }), say(ob(j, "r"))))
}
}
}
ata(SFX, "pick", diz(diz((660.0 * us(1.0595, enk(19.0, say(art(ob(diz(0.0, 2.0, 4.0, 7.0, 9.0), (say(ob(combo, "n")) % 5.0)), (12.0 * enk(1.0, kotlin.math.floor((say(ob(combo, "n")) / 5.0))))))))), 0.0, 0.13, "sine", 0.8), diz(1320.0, 0.03, 0.06, "triangle", 0.25)))
ata(lastBeep, "pick", 0.0)
playSystemBeep("pick")
if (((say(ob(combo, "n")) >= 5.0) && es((say(ob(combo, "n")) % 5.0), 0.0))) {
floatAt(el, ("" + yaz(ob(combo, "n")) + " seri!"))
addMoney(yuvarla((say(marketBase()) * 0.2)))
}
return Yok
}
val comboHit_f = Fn { a_ -> comboHit(a_.al(0)) }

fun v23Tick(): Any? {
gapCheck()
stallTell()
jobTick()
chefTick()
raceTick()
seferTick()
fidTick()
run {
var q: Any? = cm(G_document, "getElementById", "quest-line")
var r: Any? = cm(q, "getBoundingClientRect")
var h: Any? = yuvarla(say(art((if (dogru(ob(r, "height"))) ob(r, "bottom") else ob(cm(cm(G_document, "getElementById", "money-container"), "getBoundingClientRect"), "bottom")), 10.0)))
if (((say(h) > 40.0) && (!es(h, ob(v23Tick_f, "h"))))) {
ata(v23Tick_f, "h", h)
cm(ob(ob(G_document, "documentElement"), "style"), "setProperty", "--hd", (yaz(h) + "px"))
}
}
var L: Any? = allList()
var e: Any? = cm(G_document, "getElementById", "allbtn")
var on: Any? = ve(((say(ob(L, "length")) > 1.0) && !dogru(ob(G_World, "placing")))) { isFree() }
cm(ob(e, "classList"), "toggle", "on", on)
if (dogru(on)) {
setHTML("allbtn", ("" + yaz(svgI("crate")) + "<b>" + yaz(say(ob(L, "length"))) + "</b><span>Topla, üret</span>"))
}
return Yok
}
val v23Tick_f = Fn { a_ -> v23Tick() }

fun MUSE(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var b: Any? = Yok
b = veya(cm(BUILDINGS_DB, "find", Fn f178@{ a_ -> 
var b: Any? = a_.al(0)
return@f178 ve(ob(ob(GAME, "producers"), ob(b, "id"))) { ob(ob(b, "baseRecipe"), k) }
Yok })) { cm(BUILDINGS_DB, "find", Fn f179@{ a_ -> 
var b: Any? = a_.al(0)
return@f179 ob(ob(b, "baseRecipe"), k)
Yok }) }
return (if (dogru(b)) ob(b, "name") else "")
}
val MUSE_f = Fn { a_ -> MUSE(a_.al(0)) }

fun merchPer(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return cm(BUILDINGS_DB, "reduce", Fn f180@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f180 art(a, (if ((dogru(ob(ob(GAME, "producers"), ob(b, "id"))) && dogru(ob(ob(b, "baseRecipe"), k)))) getRecipeCost(ob(b, "id"), k) else 0.0))
Yok }, 0.0)
}
val merchPer_f = Fn { a_ -> merchPer(a_.al(0)) }

fun merchSay(): Any? {
var L: Any? = veya(ob(GAME, "activeMerchantItems")) { diz() }
if ((!es(merchantState, "here"))) {
return "Yoldayım, tezgâhını hazır tut."
}
var low: Any? = Yok
low = cm(L, "filter", Fn f181@{ a_ -> 
var it: Any? = a_.al(0)
return@f181 kiyas("<", veya(ob(ob(GAME, "inventory"), ob(it, "id"))) { 0.0 }, merchPer(ob(it, "id")))
Yok })
return (if (dogru(say(ob(low, "length")))) ("Görüyorum ki " + yaz(cm(cm(cm(low, "map", Fn f182@{ a_ -> 
var i: Any? = a_.al(0)
return@f182 cm(ob(ob(ITEMS_INFO, ob(i, "id")), "name"), "toLocaleLowerCase", "tr-TR")
Yok }), "slice", 0.0, 2.0), "join", " ve ")) + " azalmış. Tam vaktinde geldim.") else (if (dogru(say(ob(L, "length")))) "Hoş gördük komşu. Buyur, malın iyisi burada." else "Tesislerin büyüdükçe sana göre mal getiririm."))
}
val merchSay_f = Fn { a_ -> merchSay() }

fun merchHero(): Any? = Ekran.cagir("merchHero")
val merchHero_f = Fn { a_ -> merchHero() }

fun berryN(): Any? {
return enb(0.0, ((say(ob(GAME, "totalCells")) * 6.0) - say(veya(ob(GAME, "berryB")) { 0.0 })))
}
val berryN_f = Fn { a_ -> berryN() }

fun berryP(): Any? {
return kotlin.math.ceil((say(itemValue("strawberry")) * 3.0))
}
val berryP_f = Fn { a_ -> berryP() }

fun berryQ(): Any? {
return enb(0.0, enk(((say(ob(GAME, "totalCells")) * 20.0) - say(veya(ob(GAME, "berryS")) { 0.0 })), (say(veya(ob(ob(GAME, "inventory"), "strawberry")) { 0.0 }) - enb(300.0, say(keepOf("strawberry"))))))
}
val berryQ_f = Fn { a_ -> berryQ() }

fun berryG(): Any? {
return enb(1.0, kotlin.math.floor((say(itemValue("strawberry")) * 0.5)))
}
val berryG_f = Fn { a_ -> berryG() }

fun berryBuy(): Any? {
var n: Any? = berryN()
var c: Any? = (say(n) * say(berryP()))
if ((((!es(merchantState, "here")) || (say(n) < 1.0)) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
ata(ob(GAME, "inventory"), "strawberry", art(ob(ob(GAME, "inventory"), "strawberry"), n))
ata(GAME, "berryB", art(veya(ob(GAME, "berryB")) { 0.0 }, n))
playSystemBeep("coin")
updateUI()
saveGame()
renderMerchantItems()
return Yok
}
val berryBuy_f = Fn { a_ -> berryBuy() }

fun berrySell(): Any? {
var n: Any? = berryQ()
if (((!es(merchantState, "here")) || (say(n) < 1.0))) {
return playSystemBeep("error")
}
ata(ob(GAME, "inventory"), "strawberry", say(ob(ob(GAME, "inventory"), "strawberry")) - (say(n)))
ata(GAME, "berryS", art(veya(ob(GAME, "berryS")) { 0.0 }, n))
addMoney((say(n) * say(berryG())))
playSystemBeep("coin")
updateUI()
saveGame()
renderMerchantItems()
return Yok
}
val berrySell_f = Fn { a_ -> berrySell() }

fun berryHTML(): Any? = Ekran.cagir("berryHTML")
val berryHTML_f = Fn { a_ -> berryHTML() }

fun merchHTML(): Any? = Ekran.cagir("merchHTML")
val merchHTML_f = Fn { a_ -> merchHTML() }

fun merchGoods(): Any? {
var L: Any? = ob(GAME, "activeMerchantItems")
if (!dogru(say(ob(L, "length")))) {
return "<p class=\"empty\">Şu an işine yarayacak bir malı yok. Yeni tesis kurunca burada görünecek.</p>"
}
return cm(cm(L, "map", Fn f183@{ a_ -> 
var it: Any? = a_.al(0)
var q: Any? = merchantBuyAmount
var t: Any? = (say(ob(it, "unitPrice")) * say(q))
var P: Any? = ob(ITEMS_INFO, ob(it, "id"))
var have: Any? = veya(ob(ob(GAME, "inventory"), ob(it, "id"))) { 0.0 }
var per: Any? = merchPer(ob(it, "id"))
var r: Any? = (say(ob(it, "unitPrice")) / ((say(marketBase()) * say(ob(MRATIO, ob(it, "id")))) * (1.0 - (0.02 * say(getSkillLevel("merchant"))))))
var tag: Any? = (if (kiyas("<", have, per)) "<em class=\"no\">Bitmek üzere</em>" else (if ((say(r) < 0.96)) "<em class=\"ok\">Ucuz</em>" else (if ((say(r) > 1.05)) "<em>Pahalı</em>" else "")))
return@f183 ("<div class=\"mt-c\"><div class=\"mt-i\">" + yaz(ob(P, "icon")) + "<b>x" + yaz(q) + "</b></div><div class=\"mt-t\"><b>" + yaz(ob(P, "name")) + "</b>" + yaz(tag) + "<small>" + yaz(MUSE(ob(it, "id"))) + " kullanır</small><span>Elinde <u data-mh=\"" + yaz(ob(it, "id")) + "\">" + yaz(fmtN(have)) + "</u>" + (if (dogru(per)) (", " + yaz(fmtN(kotlin.math.floor((say(have) / say(per))))) + " üretimlik") else "") + "</span></div><button class=\"pc-b\" data-merch=\"" + yaz(ob(it, "id")) + "\" onclick=\"buyMerchItem('" + yaz(ob(it, "id")) + "', " + yaz(t) + ", " + yaz(q) + ")\" " + (if (kiyas(">=", ob(GAME, "money"), t)) "" else "disabled") + ">" + yaz(fmtN(t)) + yaz(COIN) + "<i>Satın al</i></button></div>")
Yok }), "join", "")
}
val merchGoods_f = Fn { a_ -> merchGoods() }

fun buildBuilding(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var pos: Any? = a1_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f184@{ a_ -> 
var x: Any? = a_.al(0)
return@f184 es(ob(x, "id"), id)
Yok })
if (((((dogru(ob(ob(GAME, "producers"), id)) || kiyas("<", ob(GAME, "money"), ob(b, "cost"))) || kiyas("<", ob(GAME, "xp"), ob(b, "xp"))) || kiyas("<", ob(GAME, "rank"), ob(b, "rank"))) || (dogru(ob(b, "buildItem")) && kiyas("<", veya(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) { 0.0 }, ob(b, "buildAmt"))))) {
return playSystemBeep("error")
}
playSystemBeep("high")
addMoney((-say(ob(b, "cost"))))
if (dogru(ob(b, "buildItem"))) {
ata(ob(GAME, "inventory"), ob(b, "buildItem"), say(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) - (say(ob(b, "buildAmt"))))
}
ata(ob(GAME, "producers"), id, nes("staff", nes("t", 0.0, "p", 0.0), "level", 1.0, "storage", 0.0, "maxStorage", 5.0, "auto", false, "autoCollect", false, "upgrading", false, "produceEnd", 0.0, "pos", pos))
run {
var S: Any? = ob(GAME, "stall")
ata(S, "hot", nes("i", kotlin.math.floor((simdi() / say(HOT_MS))), "k", ob(b, "product")))
var e: Any? = Yok
e = cm(ob(S, "s"), "find", Fn f185@{ a_ -> 
var s: Any? = a_.al(0)
return@f185 !dogru(ob(s, "k"))
Yok })
if (dogru(e)) {
genel("Object.assign", e, nes("k", ob(b, "product"), "n", 0.0, "p", 1.0, "a", 0.0))
}
}
trackQuest(("build_" + yaz(id)), 1.0)
var extraMsg: Any? = ""
if (es(id, "milk_factory")) {
extraMsg = "Çilekli Süt, Reçelden <b>3 KAT</b> daha kârlıdır! Tezgâhında bir rafı ona ayır."
}
if (es(id, "icecream_shop")) {
extraMsg = "Dondurma bu oyunun en değerli ürünüdür. Artık zenginlik kapıda!"
}
if (es(id, "candy_factory")) {
extraMsg = "Şeker Fabrikası tek seferde 2 ürün verir! Sürümden kazanacaksın."
}
showModal("Tesis Kuruldu! ", ("<p><b>" + yaz(ob(b, "name")) + "</b> başarıyla inşa edildi.</p>\n         <p>" + yaz(extraMsg) + "</p>\n         <p style=\"font-size:0.9em; color:#666;\">İpucu: Bu binayı yükselterek daha da fazla kazanabilirsin.</p>"), diz(nes("text", "Hemen Üretime Başla", "bg", "#4caf50", "fn", Fn f186@{ a_ -> 
return@f186 cm(G_World, "openObj", id)
Yok })))
updateUI()
return Yok
}
val buildBuilding_f = Fn { a_ -> buildBuilding(a_.al(0), a_.al(1)) }

fun startProduction(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var isAuto: Any? = (if (a1_ === Yok) false else a1_)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f187@{ a_ -> 
var x: Any? = a_.al(0)
return@f187 es(ob(x, "id"), id)
Yok })
var data: Any? = ob(ob(GAME, "producers"), id)
if ((say(ob(data, "produceEnd")) > 0.0)) {
return Yok
}
if ((kiyas(">=", ob(data, "storage"), ob(data, "maxStorage")) && !dogru(ob(data, "autoCollect")))) {
if (!dogru(isAuto)) {
showModal("Depo Dolu", "Tedarik etmelisin.")
}
return Yok
}
d188@ for (e188 in anahtarlar(ob(b, "baseRecipe"))) {
var ing: Any? = e188
var cost: Any? = getRecipeCost(id, ing)
if (kiyas("<", ob(ob(GAME, "inventory"), ing), art(cost, (if (dogru(ob(data, "auto"))) nextGood(ing) else 0.0)))) {
if (!dogru(isAuto)) {
showModal("Eksik", "Malzeme yetersiz.")
}
return Yok
}
}
if (!(dogru(ob(data, "auto")) && dogru(roll((yaz(id) + "_p"), "idare")))) {
d189@ for (e189 in anahtarlar(ob(b, "baseRecipe"))) {
var ing: Any? = e189
var cost: Any? = getRecipeCost(id, ing)
ata(ob(GAME, "inventory"), ing, say(ob(ob(GAME, "inventory"), ing)) - (say(cost)))
}
}
updateUI()
var time: Any? = prodMs(id)
ata(data, "produceMs", time)
ata(data, "produceEnd", art(simdi(), time))
return Yok
}
val startProduction_f = Fn { a_ -> startProduction(a_.al(0), a_.al(1)) }

fun collectProduct(a0_: Any? = Yok): Any? {
var id: Any? = a0_
playSystemBeep("coin")
var data: Any? = ob(ob(GAME, "producers"), id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f190@{ a_ -> 
var x: Any? = a_.al(0)
return@f190 es(ob(x, "id"), id)
Yok })
ata(ob(GAME, "inventory"), ob(b, "product"), art(ob(ob(GAME, "inventory"), ob(b, "product")), ob(data, "storage")))
ata(data, "storage", 0.0)
updateUI()
return Yok
}
val collectProduct_f = Fn { a_ -> collectProduct(a_.al(0)) }

fun neededMerchantGoods(): Any? {
var GOODS: Any? = diz("flour", "milk", "sugar", "ice")
var need: Any? = Kume()
cm(BUILDINGS_DB, "forEach", Fn f191@{ a_ -> 
var b: Any? = a_.al(0)
var i: Any? = a_.al(1)
var owned: Any? = !!dogru(ob(ob(GAME, "producers"), ob(b, "id")))
var prev: Any? = (if ((say(i) > 0.0)) ob(ob(GAME, "producers"), ob(ob(BUILDINGS_DB, (say(i) - 1.0)), "id")) else null)
var next: Any? = ((!dogru(owned) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp")))
if ((!dogru(owned) && !dogru(next))) {
return@f191 Yok
}
cm(genel("Object.keys", ob(b, "baseRecipe")), "forEach", Fn f192@{ a_ -> 
var k: Any? = a_.al(0)
return@f192 cm(need, "add", k)
Yok })
if ((dogru(owned) && dogru(ob(b, "upgrade")))) {
cm(need, "add", ob(ob(b, "upgrade"), "item"))
cm(need, "add", ob(ob(b, "upgrade"), "raw"))
}
Yok })
return cm(GOODS, "filter", Fn f193@{ a_ -> 
var g: Any? = a_.al(0)
return@f193 cm(need, "has", g)
Yok })
}
val neededMerchantGoods_f = Fn { a_ -> neededMerchantGoods() }

fun callMerchantCost(): Any? {
return enb(20.0, (yuvarla((((say(marketBase()) * 4.0) * say(ob(diz(1.0, 0.75, 0.5), enb(0.0, (say(getSkillLevel("merchant_call")) - 1.0))))) / 5.0)) * 5.0))
}
val callMerchantCost_f = Fn { a_ -> callMerchantCost() }

fun callMerchant(): Any? {
if (((!es(merchantState, "away")) || (say(getSkillLevel("merchant_call")) < 1.0))) {
return Yok
}
var c: Any? = callMerchantCost()
if (kiyas("<", ob(GAME, "money"), c)) {
return playSystemBeep("error")
}
addMoney((-say(c)))
nextMerchantTime = simdi()
playSystemBeep("coin")
updateMerchantTimer()
return Yok
}
val callMerchant_f = Fn { a_ -> callMerchant() }

fun generateMerchantItems(): Any? {
ata(GAME, "berryB", 0.0)
ata(GAME, "berryS", 0.0)
ata(GAME, "activeMerchantItems", diz())
var items: Any? = neededMerchantGoods()
var baseRef: Any? = marketBase()
var priceRatios: Any? = nes("flour", 0.8, "sugar", 0.5, "milk", 1.5, "ice", 0.3)
cm(items, "forEach", Fn f194@{ a_ -> 
var type: Any? = a_.al(0)
var dynamicPrice: Any? = kotlin.math.ceil(((say(baseRef) * say(ob(priceRatios, type))) * (0.9 + (rastgele() * 0.2))))
dynamicPrice = enb(5.0, kotlin.math.ceil((say(dynamicPrice) * (1.0 - (0.02 * say(getSkillLevel("merchant")))))))
cm(ob(GAME, "activeMerchantItems"), "push", nes("id", type, "unitPrice", dynamicPrice))
Yok })
saveGame()
return Yok
}
val generateMerchantItems_f = Fn { a_ -> generateMerchantItems() }

fun renderMerchantItems(): Any? = Ekran.cagir("renderMerchantItems")
val renderMerchantItems_f = Fn { a_ -> renderMerchantItems() }

fun buyMerchItem(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var id: Any? = a0_
var total: Any? = a1_
var qty: Any? = a2_
if (((!es(merchantState, "here")) || kiyas("<", ob(GAME, "money"), total))) {
return playSystemBeep("error")
}
playSystemBeep("coin")
addMoney((-say(total)))
ata(ob(GAME, "inventory"), id, art(veya(ob(ob(GAME, "inventory"), id)) { 0.0 }, qty))
trackQuest("buy_merch", 1.0)
updateUI()
return Yok
}
val buyMerchItem_f = Fn { a_ -> buyMerchItem(a_.al(0), a_.al(1), a_.al(2)) }

fun toggleMerchantQty(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var val_: Any? = a0_
var btn: Any? = a1_
playSystemBeep("click")
merchantBuyAmount = val_
cm(cm(G_document, "querySelectorAll", ".btn-qty"), "forEach", Fn f195@{ a_ -> 
var b: Any? = a_.al(0)
return@f195 cm(ob(b, "classList"), "remove", "active")
Yok })
cm(ob(btn, "classList"), "add", "active")
if (es(merchantState, "here")) {
renderMerchantItems()
}
return Yok
}
val toggleMerchantQty_f = Fn { a_ -> toggleMerchantQty(a_.al(0), a_.al(1)) }

fun updateMerchantTimer(): Any? {
var hasXP: Any? = (say(ob(GAME, "rank")) >= 1.0)
var hasFactory: Any? = ob(ob(GAME, "producers"), "milk_factory")
if ((!dogru(hasXP) || !dogru(hasFactory))) {
ata(ob(cm(G_document, "getElementById", "merchant-locked"), "style"), "display", "block")
ata(ob(cm(G_document, "getElementById", "merchant-unlocked"), "style"), "display", "none")
var xpColor: Any? = (if (dogru(hasXP)) "#4caf50" else "#d32f2f")
var xpIcon: Any? = (if (dogru(hasXP)) "<svg class=ic><use href=#i-check></use></svg>" else "<svg class=ic><use href=#i-cross></use></svg>")
var factoryColor: Any? = (if (dogru(hasFactory)) "#4caf50" else "#d32f2f")
var factoryIcon: Any? = (if (dogru(hasFactory)) "<svg class=ic><use href=#i-check></use></svg>" else "<svg class=ic><use href=#i-cross></use></svg>")
setHTML("merchant-locked", ("<div class=\"mt-lock\">" + yaz(svgI("merchant")) + "<b>Tüccar daha uğramıyor</b><p>Yolunun buraya düşmesi için iki şart var:</p><div class=\"" + (if (dogru(hasXP)) "ok" else "") + "\">" + yaz((if (dogru(hasXP)) svgI("check") else svgI("lock"))) + "<span><b>Kalfa rütbesi</b><small>Şimdi: " + yaz(ob(ob(RANKS_DB, ob(GAME, "rank")), "name")) + "</small></span></div><div class=\"" + (if (dogru(hasFactory)) "ok" else "") + "\">" + yaz((if (dogru(hasFactory)) svgI("check") else svgI("lock"))) + "<span><b>Tarihi Çilekli Süt</b><small>" + (if (dogru(hasFactory)) "Kuruldu" else "Bu tesisi kur") + "</small></span></div></div>"))
return Yok
}
ata(ob(cm(G_document, "getElementById", "merchant-locked"), "style"), "display", "none")
ata(ob(cm(G_document, "getElementById", "merchant-unlocked"), "style"), "display", "block")
var qtyBar: Any? = cm(G_document, "querySelector", ".merchant-qty-bar")
if (((es(merchantState, "here") && (!dogru(ob(GAME, "activeMerchantItems")) || !dogru(say(ob(ob(GAME, "activeMerchantItems"), "length"))))) && dogru(say(ob(neededMerchantGoods(), "length"))))) {
generateMerchantItems()
renderMerchantItems()
}
if (((es(merchantState, "here") && dogru(ob(GAME, "activeMerchantItems"))) && dogru(say(ob(ob(GAME, "activeMerchantItems"), "length"))))) {
ata(ob(qtyBar, "style"), "display", "flex")
} else {
ata(ob(qtyBar, "style"), "display", "none")
}
var now: Any? = simdi()
var diff: Any? = kotlin.math.ceil(((say(nextMerchantTime) - say(now)) / 1000.0))
if ((say(diff) <= 0.0)) {
if (es(merchantState, "away")) {
merchantState = "here"
nextMerchantTime = art(now, 120000.0)
generateMerchantItems()
renderMerchantItems()
if (dogru(say(ob(ob(GAME, "activeMerchantItems"), "length")))) {
toggleNotify("nav-merchant", true)
playSystemBeep("high")
}
} else {
merchantState = "away"
var waitTime: Any? = 240000.0
var hanLvl: Any? = getSkillLevel("han")
if ((say(hanLvl) > 0.0)) {
waitTime = say(waitTime) * (us(0.95, say(hanLvl)))
}
nextMerchantTime = art(now, waitTime)
ata(ob(cm(G_document, "getElementById", "merchant-items"), "style"), "display", "none")
toggleNotify("nav-merchant", false)
}
}
var min: Any? = kotlin.math.floor((kotlin.math.abs(say(diff)) / 60.0))
var sec: Any? = (kotlin.math.abs(say(diff)) % 60.0)
ata(cm(G_document, "getElementById", "merchant-countdown"), "textContent", ("" + yaz(min) + ":" + (if ((say(sec) < 10.0)) "0" else "") + yaz(sec)))
ata(cm(G_document, "getElementById", "merchant-status-text"), "textContent", (if (es(merchantState, "away")) "Yolda" else "Tezgâh açık"))
if (es(merchantState, "away")) {
ata(ob(cm(G_document, "getElementById", "merchant-items"), "style"), "display", "none")
}
merchHero()
var cb: Any? = cm(G_document, "getElementById", "btn-call-merchant")
if (dogru(cb)) {
if ((es(merchantState, "away") && (say(getSkillLevel("merchant_call")) > 0.0))) {
var cc: Any? = callMerchantCost()
ata(ob(cb, "style"), "display", "inline-block")
ata(cb, "innerHTML", (("Hemen çağır " + yaz(fmtN(cc))) + yaz(COIN)))
ata(cb, "disabled", (kiyas("<", ob(GAME, "money"), cc) || (say(diff) <= 15.0)))
} else {
ata(ob(cb, "style"), "display", "none")
}
}
var ht: Any? = cm(G_document, "getElementById", "merchant-call-hint")
if (dogru(ht)) {
ata(ob(ht, "style"), "display", (if ((es(merchantState, "away") && (say(getSkillLevel("merchant_call")) < 1.0))) "block" else "none"))
}
return Yok
}
val updateMerchantTimer_f = Fn { a_ -> updateMerchantTimer() }

fun updateOrderTimer(): Any? {
stallTick()
return Yok
}
val updateOrderTimer_f = Fn { a_ -> updateOrderTimer() }

fun stockFactor(a0_: Any? = Yok): Any? {
var type: Any? = a0_
var ref: Any? = veya(ob(FLOOD_REF, type)) { 30.0 }
var st: Any? = veya(ob(ob(GAME, "inventory"), type)) { 0.0 }
if (kiyas("<=", st, ref)) {
return 1.0
}
return enb(0.15, (1.0 / (1.0 + ((say(st) - say(ref)) / (say(ref) * 2.0)))))
}
val stockFactor_f = Fn { a_ -> stockFactor(a_.al(0)) }

fun skillCostOf(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var s: Any? = a0_
var lvl: Any? = a1_
var first: Any? = (say(ob(s, "baseCost")) * say(SKILL_COST_MULT))
if (!dogru(ob(s, "finalCost"))) {
return kotlin.math.floor((say(first) * us(say(SKILL_COST_GROWTH), say(lvl))))
}
if ((say(ob(s, "maxLevel")) <= 1.0)) {
return ob(s, "finalCost")
}
return kotlin.math.floor((say(first) * us((say(ob(s, "finalCost")) / say(first)), (say(lvl) / (say(ob(s, "maxLevel")) - 1.0)))))
}
val skillCostOf_f = Fn { a_ -> skillCostOf(a_.al(0), a_.al(1)) }

fun renderOrders(): Any? {
if (!dogru(ob(renderOrders_f, "logicOnly"))) {
renderStall()
}
return Yok
}
val renderOrders_f = Fn { a_ -> renderOrders() }

fun openShop(a0_: Any? = Yok): Any? = Ekran.cagir("openShop", a0_)
val openShop_f = Fn { a_ -> openShop(a_.al(0)) }

fun pickBuyMode(a0_: Any? = Yok): Any? {
var m: Any? = a0_
if (((!es(m, 1.0)) && (say(getSkillLevel("quick_buy")) < 1.0))) {
return toggleBuyMenu()
}
setBuyMode(m)
return Yok
}
val pickBuyMode_f = Fn { a_ -> pickBuyMode(a_.al(0)) }

fun renderShop(): Any? = Ekran.cagir("renderShop")
val renderShop_f = Fn { a_ -> renderShop() }

fun viewOpen(a0_: Any? = Yok): Any? = Ekran.cagir("viewOpen", a0_)
val viewOpen_f = Fn { a_ -> viewOpen(a_.al(0)) }

fun switchView(a0_: Any? = Yok): Any? = Ekran.cagir("switchView", a0_)
val switchView_f = Fn { a_ -> switchView(a_.al(0)) }

fun showModal(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("showModal", a0_, a1_, a2_)
val showModal_f = Fn { a_ -> showModal(a_.al(0), a_.al(1), a_.al(2)) }

fun skillDesc(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var s: Any? = a0_
var lvl: Any? = a1_
if (!dogru(ob(s, "vals"))) {
return ob(s, "desc")
}
var v: Any? = Yok
v = cm(cm(ob(s, "vals"), "map", Fn f196@{ a_ -> 
var x: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f196 (if (es(art(i, 1.0), lvl)) ("<b style=\"color:#2196f3\">" + yaz(x) + "</b>") else x)
Yok }), "join", " / ")
return cm(ob(s, "desc"), "replace", "{v}", v)
}
val skillDesc_f = Fn { a_ -> skillDesc(a_.al(0), a_.al(1)) }

fun skPrev(a0_: Any? = Yok): Any? {
var n: Any? = a0_
var i: Any? = cm(SK12, "indexOf", n)
var p: Any? = ob(SK12, (say(i) - 1.0))
return (if ((dogru(p) && es(ob(p, "cat"), ob(n, "cat")))) p else null)
}
val skPrev_f = Fn { a_ -> skPrev(a_.al(0)) }

fun skHas(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return !es(ob(ob(GAME, "sk"), ob(n, "id")), Yok)
}
val skHas_f = Fn { a_ -> skHas(a_.al(0)) }

fun skSwap(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return yuvarla((say(ob(n, "cost")) * 0.3))
}
val skSwap_f = Fn { a_ -> skSwap(a_.al(0)) }

fun skState(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return (if (dogru(skHas(n))) "own" else (if (((dogru(skPrev(n)) && !dogru(skHas(skPrev(n)))) || kiyas("<", ob(GAME, "xp"), ob(n, "xp")))) "lock" else (if (kiyas(">=", ob(GAME, "money"), ob(n, "cost"))) "can" else "poor")))
}
val skState_f = Fn { a_ -> skState(a_.al(0)) }

fun skIcon(a0_: Any? = Yok): Any? {
var o: Any? = a0_
val p197: Any? = ob(o, "i")
var a: Any? = sira(p197, 0)
var b: Any? = sira(p197, 1)
return ("<span class=\"sk-i\">" + yaz(svgI(a)) + "<i class=\"sk-m\">" + yaz((if (dogru(cm(Duzen("^[+x%]", ""), "test", b))) b else svgI(b))) + "</i></span>")
}
val skIcon_f = Fn { a_ -> skIcon(a_.al(0)) }

fun learnSkill(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var k: Any? = a1_
var n: Any? = Yok
n = cm(SK12, "find", Fn f198@{ a_ -> 
var x: Any? = a_.al(0)
return@f198 es(ob(x, "id"), id)
Yok })
var st: Any? = skState(n)
var own: Any? = es(st, "own")
var c: Any? = (if (dogru(own)) skSwap(n) else ob(n, "cost"))
if ((dogru(own) && es(ob(ob(GAME, "sk"), id), k))) {
return Yok
}
if ((es(st, "lock") || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
var go: Any? = Yok
go = Fn f199@{ a_ -> 
if (kiyas("<", ob(GAME, "money"), c)) {
return@f199 playSystemBeep("error")
}
addMoney((-say(c)))
ata(ob(GAME, "sk"), id, k)
playSystemBeep("high")
if (!dogru(own)) {
trackQuest("unlock_skill", 1.0)
}
cm(G_World, "celebrate", "tree")
toast(("<b>" + yaz(ob(ob(ob(n, "o"), k), "n")) + "</b>" + yaz(ob(ob(ob(n, "o"), k), "d"))))
if ((dogru(ob(ob(ob(ob(n, "o"), k), "fx"), "han")) && es(merchantState, "away"))) {
nextMerchantTime = (simdi() + (enb(0.0, (say(nextMerchantTime) - simdi())) * 0.7))
}
updateUI()
renderSkills()
saveGame()
Yok }
if (dogru(own)) {
showModal("Yolunu değiştir", ("<p><b>" + yaz(ob(ob(ob(n, "o"), (1.0 - say(k))), "n")) + "</b> yerine <b>" + yaz(ob(ob(ob(n, "o"), k), "n")) + "</b> geçsin mi?</p><p>Bedeli " + yaz(fmtN(c)) + " altın.</p>"), diz(nes("text", "Değiştir", "bg", "#35a04c", "fn", go), nes("text", "Vazgeç", "bg", "#7d8a83")))
} else {
cal(go)
}
return Yok
}
val learnSkill_f = Fn { a_ -> learnSkill(a_.al(0), a_.al(1)) }

fun renderSkills(): Any? = Ekran.cagir("renderSkills")
val renderSkills_f = Fn { a_ -> renderSkills() }

fun checkFarmLock(): Any? = Ekran.cagir("checkFarmLock")
val checkFarmLock_f = Fn { a_ -> checkFarmLock() }

fun getDynamicOrderTime(): Any? {
var minTime: Any? = 300.0
var maxTime: Any? = 600.0
var bonusSeconds: Any? = kotlin.math.floor((say(ob(GAME, "xp")) / 200.0))
var total: Any? = art(minTime, bonusSeconds)
return enk(say(maxTime), say(total))
}
val getDynamicOrderTime_f = Fn { a_ -> getDynamicOrderTime() }

fun showEndScreen(): Any? = Ekran.cagir("showEndScreen")
val showEndScreen_f = Fn { a_ -> showEndScreen() }

fun closeEndScreen(): Any? {
playSystemBeep("click")
cm(ob(cm(G_document, "getElementById", "endgame-screen"), "classList"), "remove", "open")
return Yok
}
val closeEndScreen_f = Fn { a_ -> closeEndScreen() }

fun farmLevelFor(a0_: Any? = Yok): Any? {
var xp: Any? = a0_
var l: Any? = 1.0
cm(FARM_AREAS, "forEach", Fn f200@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (kiyas(">=", xp, ob(a, "xp"))) {
l = art(i, 1.0)
}
Yok })
return l
}
val farmLevelFor_f = Fn { a_ -> farmLevelFor(a_.al(0)) }

fun areaText(a0_: Any? = Yok): Any? {
var l: Any? = a0_
var a: Any? = ob(ob(FARM_AREAS, (say(l) - 1.0)), "alan")
return ("" + yaz((say(ob(a, 2.0)) - say(ob(a, 0.0)))) + "x" + yaz((say(ob(a, 3.0)) - say(ob(a, 1.0)))))
}
val areaText_f = Fn { a_ -> areaText(a_.al(0)) }

fun toast(a0_: Any? = Yok): Any? = Ekran.cagir("toast", a0_)
val toast_f = Fn { a_ -> toast(a_.al(0)) }

fun nextToast(): Any? = Ekran.cagir("nextToast")
val nextToast_f = Fn { a_ -> nextToast() }

fun checkFarmLevel(): Any? {
var l: Any? = farmLevelFor(ob(GAME, "xp"))
if ((kiyas(">", l, ob(GAME, "areaLvl")) && !dogru(ob(G_World, "placing")))) {
ata(GAME, "areaLvl", l)
cm(G_World, "expand", ob(ob(FARM_AREAS, (say(l) - 1.0)), "alan"))
playSystemBeep("high")
saveGame()
toast(("<b>Çiftlik Seviye " + yaz(l) + "</b>Arazin genişledi: " + yaz(areaText(l)) + " kare"))
}
var n: Any? = ob(FARM_AREAS, ob(GAME, "areaLvl"))
var p: Any? = ob(ob(FARM_AREAS, (say(ob(GAME, "areaLvl")) - 1.0)), "xp")
ata(cm(G_document, "getElementById", "farm-level"), "textContent", ("Seviye " + yaz(ob(GAME, "areaLvl"))))
ata(ob(cm(G_document, "getElementById", "farm-level-bar"), "style"), "width", (yaz((if (dogru(n)) enb(0.0, enk(100.0, (((say(ob(GAME, "xp")) - say(p)) / (say(ob(n, "xp")) - say(p))) * 100.0))) else 100.0)) + "%"))
return Yok
}
val checkFarmLevel_f = Fn { a_ -> checkFarmLevel() }

fun digMs(a0_: Any? = Yok): Any? {
var o: Any? = a0_
return (((say(ob(ob(OBSTACLES_DB, ob(o, "t")), "sn")) * 1000.0) * (if (dogru(perkOn("riza"))) 0.8 else 1.0)) * (1.0 - (0.06 * say(getSkillLevel("dig_speed")))))
}
val digMs_f = Fn { a_ -> digMs(a_.al(0)) }

fun helperCost(a0_: Any? = Yok): Any? {
var t: Any? = a0_
return (yuvarla(((say(ob(ob(HELPERS_DB, t), "cost")) * us(3.2, bit("|", say(ob(ob(GAME, "helpers"), t)), 0.0))) / 100.0)) * 100.0)
}
val helperCost_f = Fn { a_ -> helperCost(a_.al(0)) }

fun hireHelper(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var l: Any? = bit("|", say(ob(ob(GAME, "helpers"), t)), 0.0)
var c: Any? = helperCost(t)
if (((kiyas(">=", l, HELPER_MAX) || kiyas("<", ob(GAME, "areaLvl"), HELPER_LEVEL)) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
ata(ob(GAME, "helpers"), t, art(l, 1.0))
playSystemBeep("high")
toast((if (dogru(l)) ("<b>" + yaz(ob(ob(HELPERS_DB, t), "name")) + " Sv. " + yaz(art(l, 1.0)) + "</b>Artık daha hızlı") else ("<b>" + yaz(ob(ob(HELPERS_DB, t), "name")) + " işe başladı</b>Tarlada çalışıyor")))
saveGame()
return Yok
}
val hireHelper_f = Fn { a_ -> hireHelper(a_.al(0)) }

fun helperDo(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var t: Any? = a0_
var i: Any? = a1_
var crew: Any? = a2_
helperMode = true
curHelper = (if (dogru(crew)) t else null)
try {
if (es(t, "temizlikci")) {
var r: Any? = getCleanReward()
cm(G_World, "quiet", true)
addXP(yuvarla((say(ob(r, "xp")) * say(art(1.0, (if (dogru(crew)) eff(t, "merak") else 0.0))))))
addMoney(yuvarla((say(ob(r, "money")) * say(art(1.0, (if (dogru(crew)) eff(t, "titiz") else 0.0))))))
trackQuest("clean_land", 1.0)
setTileState(i, 2.0)
cm(G_World, "quiet", false)
updateUI()
} else {
handleCellClick(i, cm(G_World, "cell", i))
}
if (dogru(crew)) {
gainWork(t)
}
} finally {
helperMode = false
curHelper = null
}
return Yok
}
val helperDo_f = Fn { a_ -> helperDo(a_.al(0), a_.al(1), a_.al(2)) }

fun countItem(a0_: Any? = Yok): Any? {
var t: Any? = a0_
return say(ob(cm(ob(GAME, "items"), "filter", Fn f202@{ a_ -> 
var i: Any? = a_.al(0)
return@f202 es(ob(i, "t"), t)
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
return art((if (dogru(perkOn("defne"))) 10.0 else 0.0), cm(ob(GAME, "items"), "reduce", Fn f203@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f203 art(a, (if (dogru(ob(ITEMS_DB, ob(i, "t")))) ob(ob(ITEMS_DB, ob(i, "t")), "puan") else 0.0))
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
own = cm(cm(cm(BUILDINGS_DB, "filter", Fn f204@{ a_ -> 
var b: Any? = a_.al(0)
return@f204 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "sort", Fn f205@{ a_ -> 
return@f205 (rastgele() - 0.5)
Yok }), "slice", 0.0, 2.0)
var items: Any? = Yok
items = cm(diz(nes("k", "strawberry", "n", enk(150.0, enb(15.0, yuvarla((say(ob(GAME, "totalCells")) * 2.5)))), "have", 0.0)), "concat", cm(own, "map", Fn f206@{ a_ -> 
var b: Any? = a_.al(0)
return@f206 nes("k", ob(b, "product"), "n", yuvarla((3.0 + (say(ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")) * 1.5))), "have", 0.0)
Yok }))
var v: Any? = Yok
v = cm(items, "reduce", Fn f207@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f207 art(a, (say(ob(i, "n")) * say(itemValue(ob(i, "k")))))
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
i = cm(ob(q, "items"), "find", Fn f208@{ a_ -> 
var x: Any? = a_.al(0)
return@f208 es(ob(x, "k"), k)
Yok })
var n: Any? = enk((say(ob(i, "n")) - say(ob(i, "have"))), say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }))
if ((say(n) <= 0.0)) {
return playSystemBeep("error")
}
ata(ob(GAME, "inventory"), k, say(ob(ob(GAME, "inventory"), k)) - (say(n)))
ata(i, "have", art(ob(i, "have"), n))
playSystemBeep("coin")
if (dogru(cm(ob(q, "items"), "every", Fn f209@{ a_ -> 
var x: Any? = a_.al(0)
return@f209 kiyas(">=", ob(x, "have"), ob(x, "n"))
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
v = yuvarla((say(cm(ob(q, "items"), "reduce", Fn f210@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f210 art(a, (say(ob(i, "have")) * say(itemValue(ob(i, "k")))))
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
showModal("Mevsimler", (("<p>" + yaz(ob(ob(SEASONS, (say(art(s, 1.0)) % 4.0)), "name")) + " için kalan süre: <b>" + yaz(sureYaz(seasonLeft())) + "</b></p>") + yaz(cm(cm(SEASONS, "map", Fn f211@{ a_ -> 
var d: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f211 ("<div class=\"sea " + (if (es(i, s)) "now" else "") + "\">" + yaz(svgI(ob(d, "icon"))) + "<div><b>" + yaz(ob(d, "name")) + "</b>" + yaz(ob(d, "txt")) + "</div></div>")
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
sonra(Fn f212@{ a_ -> 
return@f212 cm(ob(n, "s"), "stop")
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
d213@ while ((say(i) < say(ob(d, "length")))) {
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
} catch (h214: Exception) {
val alt1: Any? = hata(h214)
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
a = cm(ACH_DB, "find", Fn f234@{ a_ -> 
var x: Any? = a_.al(0)
return@f234 es(ob(x, "id"), id)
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
