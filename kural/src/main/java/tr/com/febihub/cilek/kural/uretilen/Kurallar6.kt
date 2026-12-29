// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun calm(): Any? {
return veya(ob(G_document, "hidden")) { ob(cal(G_matchMedia, "(prefers-reduced-motion: reduce)"), "matches") }
}
val calm_f = Fn { a_ -> calm() }

fun coinFly(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var el: Any? = a0_
var n: Any? = (if (a1_ === Yok) 6.0 else a1_)
if (((dogru(calm()) || !dogru(el)) || !dogru(ob(el, "getBoundingClientRect")))) {
return Yok
}
var a: Any? = cm(el, "getBoundingClientRect")
var to: Any? = cm(cm(G_document, "getElementById", "money-container"), "getBoundingClientRect")
if (!dogru(ob(to, "width"))) {
return Yok
}
var x0: Any? = art(ob(a, "left"), (say(veya(ob(a, "width")) { 40.0 }) / 2.0))
var y0: Any? = art(ob(a, "top"), (say(veya(ob(a, "height")) { 20.0 }) / 2.0))
var x1: Any? = art(ob(to, "left"), 20.0)
var y1: Any? = art(ob(to, "top"), (say(ob(to, "height")) / 2.0))
run {
var i: Any? = 0.0
d293@ while (kiyas("<", i, n)) {
val i_d293: Any? = i
var f: Any? = cm(G_document, "createElement", "div")
ata(f, "className", "cfly")
ata(f, "innerHTML", COIN)
cm(ob(G_document, "body"), "appendChild", f)
var an: Any? = ((say(i_d293) / say(n)) * 6.28)
var r: Any? = (34.0 + (rastgele() * 30.0))
var mx: Any? = art(x0, (kotlin.math.cos(say(an)) * say(r)))
var my: Any? = art(y0, (kotlin.math.sin(say(an)) * say(r)))
ata(cm(f, "animate", diz(nes("transform", ("translate(" + yaz(x0) + "px," + yaz(y0) + "px) scale(.4)"), "opacity", 0.0), nes("transform", ("translate(" + yaz(mx) + "px," + yaz(my) + "px) scale(1.15)"), "opacity", 1.0, "offset", 0.32, "easing", "ease-in"), nes("transform", ("translate(" + yaz(x1) + "px," + yaz(y1) + "px) scale(.75)"), "opacity", 1.0)), nes("duration", (620.0 + (say(i_d293) * 45.0)), "easing", "ease-out", "fill", "both")), "onfinish", Fn f294@{ a_ -> 
cm(f, "remove")
if ((es(i_d293, 0.0) || es(i_d293, (say(n) - 1.0)))) {
var b: Any? = cm(G_document, "getElementById", "money-container")
cm(ob(b, "classList"), "remove", "hit")
ob(b, "offsetWidth")
cm(ob(b, "classList"), "add", "hit")
}
Yok })
i = say(i) + 1.0
}
}
return Yok
}
val coinFly_f = Fn { a_ -> coinFly(a_.al(0), a_.al(1)) }

fun bigGain(a0_: Any? = Yok): Any? {
var d: Any? = a0_
if ((((say(d) >= (say(marketBase()) * 2.0)) && ((simdi() - say(ob(lastTap, "t"))) < 900.0)) && !dogru(cm(G_document, "querySelector", ".cfly")))) {
coinFly(nes("getBoundingClientRect", Fn f295@{ a_ -> 
return@f295 nes("left", ob(lastTap, "x"), "top", ob(lastTap, "y"), "width", 1.0, "height", 1.0)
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
d296@ for (e296 in yinele(ob(ob(GAME, "jobs"), "L"))) {
var j: Any? = e296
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
b = veya(cm(BUILDINGS_DB, "find", Fn f297@{ a_ -> 
var b: Any? = a_.al(0)
return@f297 ve(ob(ob(GAME, "producers"), ob(b, "id"))) { ob(ob(b, "baseRecipe"), k) }
Yok })) { cm(BUILDINGS_DB, "find", Fn f298@{ a_ -> 
var b: Any? = a_.al(0)
return@f298 ob(ob(b, "baseRecipe"), k)
Yok }) }
return (if (dogru(b)) ob(b, "name") else "")
}
val MUSE_f = Fn { a_ -> MUSE(a_.al(0)) }

fun merchPer(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return cm(BUILDINGS_DB, "reduce", Fn f299@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f299 art(a, (if ((dogru(ob(ob(GAME, "producers"), ob(b, "id"))) && dogru(ob(ob(b, "baseRecipe"), k)))) getRecipeCost(ob(b, "id"), k) else 0.0))
Yok }, 0.0)
}
val merchPer_f = Fn { a_ -> merchPer(a_.al(0)) }

fun merchSay(): Any? {
var L: Any? = veya(ob(GAME, "activeMerchantItems")) { diz() }
if ((!es(merchantState, "here"))) {
return "Yoldayım, tezgâhını hazır tut."
}
var low: Any? = Yok
low = cm(L, "filter", Fn f300@{ a_ -> 
var it: Any? = a_.al(0)
return@f300 kiyas("<", veya(ob(ob(GAME, "inventory"), ob(it, "id"))) { 0.0 }, merchPer(ob(it, "id")))
Yok })
return (if (dogru(say(ob(low, "length")))) ("Görüyorum ki " + yaz(cm(cm(cm(low, "map", Fn f301@{ a_ -> 
var i: Any? = a_.al(0)
return@f301 cm(ob(ob(ITEMS_INFO, ob(i, "id")), "name"), "toLocaleLowerCase", "tr-TR")
Yok }), "slice", 0.0, 2.0), "join", " ve ")) + " azalmış. Tam vaktinde geldim.") else (if (dogru(say(ob(L, "length")))) "Hoş gördük komşu. Buyur, malın iyisi burada." else "Tesislerin büyüdükçe sana göre mal getiririm."))
}
val merchSay_f = Fn { a_ -> merchSay() }

fun merchHero(): Any? {
if (!dogru(viewOpen("merchant"))) {
return Yok
}
if (!dogru(mShot)) {
mShot = cm(G_World, "cartShot")
ata(cm(G_document, "getElementById", "mt-img"), "src", mShot)
}
setHTML("mt-say", merchSay())
var T: Any? = (if (es(merchantState, "here")) 120.0 else (240.0 * us(0.95, say(getSkillLevel("han")))))
var l: Any? = enb(0.0, ((say(nextMerchantTime) - simdi()) / 1000.0))
ata(ob(cm(G_document, "getElementById", "mt-ring"), "style"), "strokeDashoffset", (100.0 - enk(100.0, ((say(l) / say(T)) * 100.0))))
cm(ob(cm(G_document, "getElementById", "mt-hero"), "classList"), "toggle", "away", !es(merchantState, "here"))
var e: Any? = cm(G_document, "getElementById", "mt-next")
setHTML("mt-next", (if (es(merchantState, "here")) "" else ("<h3>Gelince getirecekleri</h3><div class=\"mt-l\">" + yaz(cm(cm(neededMerchantGoods(), "map", Fn f302@{ a_ -> 
var k: Any? = a_.al(0)
return@f302 ("<div>" + yaz(ob(ob(ITEMS_INFO, k), "icon")) + "<b>" + yaz(ob(ob(ITEMS_INFO, k), "name")) + "</b><small>Elinde " + yaz(fmtN(veya(ob(ob(GAME, "inventory"), k)) { 0.0 })) + "</small></div>")
Yok }), "join", "")) + "</div>")))
return Yok
}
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

fun berryHTML(): Any? {
var a: Any? = berryN()
var c: Any? = (say(a) * say(berryP()))
var q: Any? = berryQ()
var P: Any? = ob(ITEMS_INFO, "strawberry")
var card: Any? = Yok
card = Fn f303@{ a_ -> 
var n: Any? = a_.al(0)
var t: Any? = a_.al(1)
var s: Any? = a_.al(2)
var h: Any? = a_.al(3)
var f: Any? = a_.al(4)
var ok: Any? = a_.al(5)
var v: Any? = a_.al(6)
var l: Any? = a_.al(7)
return@f303 ("<div class=\"mt-c\"><div class=\"mt-i\">" + yaz(ob(P, "icon")) + "<b>x" + yaz(fmtN(n)) + "</b></div><div class=\"mt-t\"><b>" + yaz(t) + "</b><small>" + yaz(s) + "</small><span>" + yaz(h) + "</span></div><button class=\"pc-b\" onclick=\"" + yaz(f) + "()\" " + (if (dogru(ok)) "" else "disabled") + ">" + yaz(fmtN(v)) + yaz(COIN) + "<i>" + yaz(l) + "</i></button></div>")
Yok }
return art((if (((say(a) > 0.0) && (say(q) < 1.0))) cal(card, a, "Çilek", "Çileğin yetişmediğinde", ("Elinde " + yaz(fmtN(veya(ob(ob(GAME, "inventory"), "strawberry")) { 0.0 }))), "berryBuy", kiyas(">=", ob(GAME, "money"), c), c, "Satın al") else ""), (if ((say(q) > 0.0)) cal(card, q, "Fazla çilek", "Tüccar yarı fiyatına alır", "Sana lazım olanı ayırdık", "berrySell", true, (say(q) * say(berryG())), "Sat") else ""))
}
val berryHTML_f = Fn { a_ -> berryHTML() }

fun merchHTML(): Any? {
return art(merchGoods(), berryHTML())
}
val merchHTML_f = Fn { a_ -> merchHTML() }

fun merchGoods(): Any? {
var L: Any? = ob(GAME, "activeMerchantItems")
if (!dogru(say(ob(L, "length")))) {
return "<p class=\"empty\">Şu an işine yarayacak bir malı yok. Yeni tesis kurunca burada görünecek.</p>"
}
return cm(cm(L, "map", Fn f304@{ a_ -> 
var it: Any? = a_.al(0)
var q: Any? = merchantBuyAmount
var t: Any? = (say(ob(it, "unitPrice")) * say(q))
var P: Any? = ob(ITEMS_INFO, ob(it, "id"))
var have: Any? = veya(ob(ob(GAME, "inventory"), ob(it, "id"))) { 0.0 }
var per: Any? = merchPer(ob(it, "id"))
var r: Any? = (say(ob(it, "unitPrice")) / ((say(marketBase()) * say(ob(MRATIO, ob(it, "id")))) * (1.0 - (0.02 * say(getSkillLevel("merchant"))))))
var tag: Any? = (if (kiyas("<", have, per)) "<em class=\"no\">Bitmek üzere</em>" else (if ((say(r) < 0.96)) "<em class=\"ok\">Ucuz</em>" else (if ((say(r) > 1.05)) "<em>Pahalı</em>" else "")))
return@f304 ("<div class=\"mt-c\"><div class=\"mt-i\">" + yaz(ob(P, "icon")) + "<b>x" + yaz(q) + "</b></div><div class=\"mt-t\"><b>" + yaz(ob(P, "name")) + "</b>" + yaz(tag) + "<small>" + yaz(MUSE(ob(it, "id"))) + " kullanır</small><span>Elinde <u data-mh=\"" + yaz(ob(it, "id")) + "\">" + yaz(fmtN(have)) + "</u>" + (if (dogru(per)) (", " + yaz(fmtN(kotlin.math.floor((say(have) / say(per))))) + " üretimlik") else "") + "</span></div><button class=\"pc-b\" data-merch=\"" + yaz(ob(it, "id")) + "\" onclick=\"buyMerchItem('" + yaz(ob(it, "id")) + "', " + yaz(t) + ", " + yaz(q) + ")\" " + (if (kiyas(">=", ob(GAME, "money"), t)) "" else "disabled") + ">" + yaz(fmtN(t)) + yaz(COIN) + "<i>Satın al</i></button></div>")
Yok }), "join", "")
}
val merchGoods_f = Fn { a_ -> merchGoods() }

fun buildBuilding(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var pos: Any? = a1_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f305@{ a_ -> 
var x: Any? = a_.al(0)
return@f305 es(ob(x, "id"), id)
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
e = cm(ob(S, "s"), "find", Fn f306@{ a_ -> 
var s: Any? = a_.al(0)
return@f306 !dogru(ob(s, "k"))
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
showModal("Tesis Kuruldu! ", ("<p><b>" + yaz(ob(b, "name")) + "</b> başarıyla inşa edildi.</p>\n         <p>" + yaz(extraMsg) + "</p>\n         <p style=\"font-size:0.9em; color:#666;\">İpucu: Bu binayı yükselterek daha da fazla kazanabilirsin.</p>"), diz(nes("text", "Hemen Üretime Başla", "bg", "#4caf50", "fn", Fn f307@{ a_ -> 
return@f307 cm(G_World, "openObj", id)
Yok })))
updateUI()
return Yok
}
val buildBuilding_f = Fn { a_ -> buildBuilding(a_.al(0), a_.al(1)) }

fun startProduction(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var isAuto: Any? = (if (a1_ === Yok) false else a1_)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f308@{ a_ -> 
var x: Any? = a_.al(0)
return@f308 es(ob(x, "id"), id)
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
d309@ for (e309 in anahtarlar(ob(b, "baseRecipe"))) {
var ing: Any? = e309
var cost: Any? = getRecipeCost(id, ing)
if (kiyas("<", ob(ob(GAME, "inventory"), ing), art(cost, (if (dogru(ob(data, "auto"))) nextGood(ing) else 0.0)))) {
if (!dogru(isAuto)) {
showModal("Eksik", "Malzeme yetersiz.")
}
return Yok
}
}
if (!(dogru(ob(data, "auto")) && dogru(roll((yaz(id) + "_p"), "idare")))) {
d310@ for (e310 in anahtarlar(ob(b, "baseRecipe"))) {
var ing: Any? = e310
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
b = cm(BUILDINGS_DB, "find", Fn f311@{ a_ -> 
var x: Any? = a_.al(0)
return@f311 es(ob(x, "id"), id)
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
cm(BUILDINGS_DB, "forEach", Fn f312@{ a_ -> 
var b: Any? = a_.al(0)
var i: Any? = a_.al(1)
var owned: Any? = !!dogru(ob(ob(GAME, "producers"), ob(b, "id")))
var prev: Any? = (if ((say(i) > 0.0)) ob(ob(GAME, "producers"), ob(ob(BUILDINGS_DB, (say(i) - 1.0)), "id")) else null)
var next: Any? = ((!dogru(owned) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp")))
if ((!dogru(owned) && !dogru(next))) {
return@f312 Yok
}
cm(genel("Object.keys", ob(b, "baseRecipe")), "forEach", Fn f313@{ a_ -> 
var k: Any? = a_.al(0)
return@f313 cm(need, "add", k)
Yok })
if ((dogru(owned) && dogru(ob(b, "upgrade")))) {
cm(need, "add", ob(ob(b, "upgrade"), "item"))
cm(need, "add", ob(ob(b, "upgrade"), "raw"))
}
Yok })
return cm(GOODS, "filter", Fn f314@{ a_ -> 
var g: Any? = a_.al(0)
return@f314 cm(need, "has", g)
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
cm(items, "forEach", Fn f315@{ a_ -> 
var type: Any? = a_.al(0)
var dynamicPrice: Any? = kotlin.math.ceil(((say(baseRef) * say(ob(priceRatios, type))) * (0.9 + (rastgele() * 0.2))))
dynamicPrice = enb(5.0, kotlin.math.ceil((say(dynamicPrice) * (1.0 - (0.02 * say(getSkillLevel("merchant")))))))
cm(ob(GAME, "activeMerchantItems"), "push", nes("id", type, "unitPrice", dynamicPrice))
Yok })
saveGame()
return Yok
}
val generateMerchantItems_f = Fn { a_ -> generateMerchantItems() }

fun renderMerchantItems(): Any? {
if (((!es(merchantState, "here")) || !dogru(viewOpen("merchant")))) {
return Yok
}
var container: Any? = cm(G_document, "getElementById", "merchant-items")
ata(ob(container, "style"), "display", "block")
if (dogru(merchHold)) {
cm(cm(G_document, "querySelectorAll", "#merchant-items [data-mh]"), "forEach", Fn f316@{ a_ -> 
var e: Any? = a_.al(0)
var v: Any? = fmtN(veya(ob(ob(GAME, "inventory"), ob(ob(e, "dataset"), "mh"))) { 0.0 })
if ((!es(ob(e, "textContent"), v))) {
ata(e, "textContent", v)
}
Yok })
return Yok
}
setHTML("merchant-items", merchHTML())
return Yok
}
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
cm(cm(G_document, "querySelectorAll", ".btn-qty"), "forEach", Fn f317@{ a_ -> 
var b: Any? = a_.al(0)
return@f317 cm(ob(b, "classList"), "remove", "active")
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

fun openShop(a0_: Any? = Yok): Any? {
var tab: Any? = a0_
ata(G_World, "focus", null)
switchView((if (es(tab, "build")) "production" else tab))
return Yok
}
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

fun renderShop(): Any? {
cm(cm(G_document, "querySelectorAll", ".shop-qty button"), "forEach", Fn f318@{ a_ -> 
var b: Any? = a_.al(0)
cm(ob(b, "classList"), "toggle", "active", es(say(ob(ob(b, "dataset"), "m")), ob(GAME, "buyMode")))
cm(ob(b, "classList"), "toggle", "locked", ((!es(say(ob(ob(b, "dataset"), "m")), 1.0)) && (say(getSkillLevel("quick_buy")) < 1.0)))
Yok })
ata(cm(G_document, "getElementById", "shop-land"), "textContent", ("" + yaz(ob(GAME, "totalCells")) + "/" + yaz(getMaxLand()) + " arazi"))
setHTML("shop-seed", (("Elinde " + yaz(ob(ob(GAME, "inventory"), "seed")) + "/" + yaz(seedCap()) + ". " + (if (dogru(sikOn())) "Sık ekim açık: 2 tohum ekilir, 1 çilek fazla gelir" else ("" + yaz(kotlin.math.ceil(enb(20.0, (say(ob(GAME, "totalCells")) * 1.5)))) + " tohumu geçince sık ekim başlar"))) + (if (kiyas(">", ob(ob(GAME, "inventory"), "seed"), seedCap())) ("<button class=\"sd-x\" onclick=\"sellSeeds()\">Fazla " + yaz(fmtN((say(ob(ob(GAME, "inventory"), "seed")) - say(seedCap())))) + " tohumu sat, +" + yaz(fmtN(seedBack())) + yaz(COIN) + "</button>") else "")))
return Yok
}
val renderShop_f = Fn { a_ -> renderShop() }

fun viewOpen(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return cm(ob(cm(G_document, "getElementById", ("" + yaz(id) + "-view")), "classList"), "contains", "active-view")
}
val viewOpen_f = Fn { a_ -> viewOpen(a_.al(0)) }

fun switchView(a0_: Any? = Yok): Any? {
var id: Any? = a0_
playSystemBeep("click")
cm(cm(G_document, "querySelectorAll", ".view-section"), "forEach", Fn f319@{ a_ -> 
var e: Any? = a_.al(0)
return@f319 cm(ob(e, "classList"), "remove", "active-view")
Yok })
cm(ob(ob(G_document, "body"), "classList"), "toggle", "sheet-open", !es(id, "farm"))
cm(ob(ob(G_document, "body"), "classList"), "toggle", "wear", es(id, "wear"))
cm(ob(ob(G_document, "body"), "classList"), "toggle", "fac", ((!es(id, "farm")) && (!es(id, "wear"))))
cm(ob(cm(G_document, "getElementById", "sheet"), "classList"), "toggle", "open", !es(id, "farm"))
if (es(id, "farm")) {
ata(G_World, "focus", null)
return Yok
}
cm(ob(cm(G_document, "getElementById", ("" + yaz(id) + "-view")), "classList"), "add", "active-view")
var b: Any? = Yok
b = (if ((es(id, "production") && dogru(ob(G_World, "focus")))) cm(BUILDINGS_DB, "find", Fn f320@{ a_ -> 
var x: Any? = a_.al(0)
return@f320 es(ob(x, "id"), ob(G_World, "focus"))
Yok }) else null)
ata(cm(G_document, "getElementById", "sheet-title"), "textContent", (if (dogru(b)) ob(b, "name") else ob(SHEET_TITLES, id)))
ata(ob(cm(G_document, "getElementById", "shop-tabs"), "style"), "display", (if ((dogru(cm(diz("shop", "crew", "hayvan", "decor"), "includes", id)) || (es(id, "production") && !dogru(b)))) "" else "none"))
ata(ob(cm(G_document, "getElementById", "ach-tabs"), "style"), "display", (if (dogru(cm(diz("dost", "race"), "includes", id))) "" else "none"))
d321@ for (e321 in yinele(diz(diz("shop", "shop"), diz("build", "production"), diz("crew", "crew"), diz("hayvan", "hayvan"), diz("decor", "decor"), diz("dost", "dost"), diz("race", "race")))) {
val p322: Any? = e321
var t: Any? = sira(p322, 0)
var v: Any? = sira(p322, 1)
cm(cm(G_document, "getElementById", ("tab-" + yaz(t))), "setAttribute", "aria-pressed", es(id, v))
}
ata(cm(G_document, "getElementById", "sheet-body"), "scrollTop", 0.0)
renderPanels()
updateMerchantTimer()
renderMerchantItems()
if (es(id, "settings")) {
renderSet()
}
return Yok
}
val switchView_f = Fn { a_ -> switchView(a_.al(0)) }

fun showModal(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var title: Any? = a0_
var msg: Any? = a1_
var btns: Any? = (if (a2_ === Yok) diz(nes("text", "Tamam", "bg", "#4caf50")) else a2_)
if ((dogru(cm(SOFT, "includes", title)) && (say(ob(btns, "length")) < 2.0))) {
playSystemBeep("error")
return toast(("<b>" + yaz(title) + "</b>" + yaz(msg)))
}
run {
var o: Any? = cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "contains", "open")
var k: Any? = art(title, msg)
if ((dogru(o) && !dogru(ob(showModal_f, "next")))) {
if (((!es(ob(showModal_f, "now"), k)) && !dogru(cm(modalQ, "some", Fn f323@{ a_ -> 
var m: Any? = a_.al(0)
return@f323 es(art(ob(m, 0.0), ob(m, 1.0)), k)
Yok })))) {
cm(modalQ, "push", diz(title, msg, btns))
}
return Yok
}
ata(showModal_f, "now", k)
}
ata(cm(G_document, "getElementById", "modal-title"), "innerHTML", title)
ata(cm(G_document, "getElementById", "modal-msg"), "innerHTML", msg)
var con: Any? = cm(G_document, "getElementById", "modal-btns")
ata(con, "innerHTML", "")
cm(btns, "forEach", Fn f324@{ a_ -> 
var b: Any? = a_.al(0)
var btn: Any? = cm(G_document, "createElement", "button")
ata(btn, "className", "modal-btn")
ata(ob(btn, "style"), "background", ob(b, "bg"))
if (dogru(ob(b, "timer"))) {
var timeLeft: Any? = ob(b, "timer")
var originalText: Any? = ob(b, "text")
ata(btn, "disabled", true)
ata(btn, "textContent", ("" + yaz(originalText) + " (" + yaz(timeLeft) + ")"))
ata(ob(btn, "style"), "opacity", "0.5")
ata(ob(btn, "style"), "cursor", "wait")
var timerInt: Any? = Yok
timerInt = surekli(Fn f325@{ a_ -> 
timeLeft = say(timeLeft) + -1.0
if ((say(timeLeft) <= 0.0)) {
iptal(timerInt)
ata(btn, "textContent", originalText)
ata(btn, "disabled", false)
ata(ob(btn, "style"), "opacity", "1")
ata(ob(btn, "style"), "cursor", "pointer")
if (es(turu(playSystemBeep_f), "function")) {
playSystemBeep("click")
}
} else {
ata(btn, "textContent", ("" + yaz(originalText) + " (" + yaz(timeLeft) + ")"))
}
Yok }, 1000.0)
} else {
ata(btn, "innerHTML", ob(b, "text"))
if (dogru(ob(b, "disabled"))) {
ata(btn, "disabled", true)
}
}
ata(btn, "onclick", Fn f326@{ a_ -> 
playSystemBeep("click")
cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "remove", "open")
try {
if (dogru(ob(b, "fn"))) {
cm(b, "fn")
}
} finally {
if ((dogru(say(ob(modalQ, "length"))) && !dogru(cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "contains", "open")))) {
showModal_f.cagir(Yay(cm(modalQ, "shift")))
}
}
Yok })
cm(con, "appendChild", btn)
Yok })
cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "add", "open")
return Yok
}
val showModal_f = Fn { a_ -> showModal(a_.al(0), a_.al(1), a_.al(2)) }

fun skillDesc(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var s: Any? = a0_
var lvl: Any? = a1_
if (!dogru(ob(s, "vals"))) {
return ob(s, "desc")
}
var v: Any? = Yok
v = cm(cm(ob(s, "vals"), "map", Fn f327@{ a_ -> 
var x: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f327 (if (es(art(i, 1.0), lvl)) ("<b style=\"color:#2196f3\">" + yaz(x) + "</b>") else x)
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
val p328: Any? = ob(o, "i")
var a: Any? = sira(p328, 0)
var b: Any? = sira(p328, 1)
return ("<span class=\"sk-i\">" + yaz(svgI(a)) + "<i class=\"sk-m\">" + yaz((if (dogru(cm(Duzen("^[+x%]", ""), "test", b))) b else svgI(b))) + "</i></span>")
}
val skIcon_f = Fn { a_ -> skIcon(a_.al(0)) }

fun learnSkill(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var k: Any? = a1_
var n: Any? = Yok
n = cm(SK12, "find", Fn f329@{ a_ -> 
var x: Any? = a_.al(0)
return@f329 es(ob(x, "id"), id)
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
go = Fn f330@{ a_ -> 
if (kiyas("<", ob(GAME, "money"), c)) {
return@f330 playSystemBeep("error")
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

fun renderSkills(): Any? {
if (!dogru(viewOpen("skills"))) {
return Yok
}
if (!dogru(ob(SK, "img"))) {
ata(SK, "img", cm(G_World, "treeShot"))
}
var have: Any? = say(ob(cm(SK12, "filter", skHas_f), "length"))
var can: Any? = Yok
can = say(ob(cm(SK12, "filter", Fn f331@{ a_ -> 
var n: Any? = a_.al(0)
return@f331 es(skState(n), "can")
Yok }), "length"))
setHTML("skills-list", (("<div class=\"sk-top\"><img alt=\"\" src=\"" + yaz(ob(SK, "img")) + "\"><div><b>" + yaz(have) + "/12 beceri seçildi</b><i class=\"cbar\"><s style=\"width:" + yaz(((say(have) / 12.0) * 100.0)) + "%\"></s></i><small>" + (if (dogru(can)) ("Şimdi seçebileceğin " + yaz(can) + " beceri var") else (if (es(have, 12.0)) "Bütün yollar açık" else "Her basamakta iki yoldan birini seç")) + "</small></div></div>") + yaz(cm(cm(genel("Object.keys", SK_CAT), "map", Fn f332@{ a_ -> 
var c: Any? = a_.al(0)
var L: Any? = Yok
L = cm(SK12, "filter", Fn f333@{ a_ -> 
var n: Any? = a_.al(0)
return@f333 es(ob(n, "cat"), c)
Yok })
val p334: Any? = ob(SK_CAT, c)
var col: Any? = sira(p334, 0)
var bg: Any? = sira(p334, 1)
var ic: Any? = sira(p334, 2)
var shut: Any? = false
return@f332 ("<section class=\"sk-c\" style=\"--c:" + yaz(col) + ";--b:" + yaz(bg) + "\"><div class=\"sk-h\">" + yaz(svgI(ic)) + "<b>" + yaz(c) + "</b><span>" + yaz(say(ob(cm(L, "filter", skHas_f), "length"))) + "/" + yaz(say(ob(L, "length"))) + "</span></div>" + yaz(cm(cm(L, "map", Fn f335@{ a_ -> 
var n: Any? = a_.al(0)
var i: Any? = a_.al(1)
var st: Any? = skState(n)
var own: Any? = ob(ob(GAME, "sk"), ob(n, "id"))
if (dogru(shut)) {
return@f335 ("<div class=\"s2 far\">" + yaz(svgI("lock")) + "<span>" + yaz(art(i, 1.0)) + ". basamak</span></div>")
}
if ((!es(st, "own"))) {
shut = true
}
return@f335 ("<div class=\"s2 " + yaz(st) + "\"><div class=\"s2-h\"><u>" + yaz(art(i, 1.0)) + "</u><span>" + (if (es(st, "own")) "Seçildi" else (if (es(st, "lock")) "Henüz kapalı" else "Birini seç")) + "</span>" + (if (es(st, "own")) "" else (if (es(st, "lock")) ("<em>" + yaz(fmtN(ob(GAME, "xp"))) + "/" + yaz(fmtN(ob(n, "xp"))) + yaz(svgI("star")) + "</em>") else ("<em>" + yaz(fmtN(ob(n, "cost"))) + yaz(COIN) + "</em>"))) + "</div>" + (if (es(st, "lock")) ("<i class=\"cbar\"><s style=\"width:" + yaz(enk(100.0, ((say(ob(GAME, "xp")) / say(ob(n, "xp"))) * 100.0))) + "%\"></s></i>") else "") + "<div class=\"s2-g\">" + yaz(cm(cm(ob(n, "o"), "map", Fn f336@{ a_ -> 
var o: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f336 ("<button class=\"" + (if (es(own, k)) "on" else (if ((!es(own, Yok))) "off" else "")) + "\" onclick=\"learnSkill('" + yaz(ob(n, "id")) + "'," + yaz(k) + ")\" " + (if ((es(st, "lock") || es(st, "poor"))) "disabled" else "") + ">" + yaz(skIcon(o)) + "<b>" + yaz(ob(o, "n")) + "</b><small>" + yaz(ob(o, "d")) + "</small>" + (if (es(own, k)) "<q>Seçili</q>" else (if ((!es(own, Yok))) ("<q class=\"sw\">Değiştir " + yaz(fmtN(skSwap(n))) + yaz(COIN) + "</q>") else (if (es(st, "can")) "<q class=\"go\">Seç</q>" else (if (es(st, "poor")) ("<q class=\"sw\">" + yaz(fmtN((say(ob(n, "cost")) - say(ob(GAME, "money"))))) + " altın eksik</q>") else "")))) + "</button>")
Yok }), "join", "")) + "</div></div>")
Yok }), "join", "")) + "</section>")
Yok }), "join", ""))))
return Yok
}
val renderSkills_f = Fn { a_ -> renderSkills() }

fun checkFarmLock(): Any? {
var moneyOpen: Any? = cm(ob(cm(G_document, "getElementById", "money-dropdown"), "classList"), "contains", "visible")
var questOpen: Any? = cm(ob(cm(G_document, "getElementById", "quest-dropdown"), "classList"), "contains", "visible")
if ((dogru(moneyOpen) || dogru(questOpen))) {
cm(ob(ob(G_document, "body"), "classList"), "add", "farm-disabled")
} else {
cm(ob(ob(G_document, "body"), "classList"), "remove", "farm-disabled")
}
return Yok
}
val checkFarmLock_f = Fn { a_ -> checkFarmLock() }

fun getDynamicOrderTime(): Any? {
var minTime: Any? = 300.0
var maxTime: Any? = 600.0
var bonusSeconds: Any? = kotlin.math.floor((say(ob(GAME, "xp")) / 200.0))
var total: Any? = art(minTime, bonusSeconds)
return enk(say(maxTime), say(total))
}
val getDynamicOrderTime_f = Fn { a_ -> getDynamicOrderTime() }

fun showEndScreen(): Any? {
playSystemBeep("high")
var lv: Any? = 0.0
d337@ for (e337 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e337
lv = art(lv, ob(ob(ob(GAME, "producers"), id), "level"))
}
var ms: Any? = (simdi() - say(veya(ob(GAME, "startedAt")) { simdi() }))
var h: Any? = kotlin.math.floor((say(ms) / 3600000.0))
var m: Any? = (kotlin.math.floor((say(ms) / 60000.0)) % 60.0)
var row: Any? = Yok
row = Fn f338@{ a_ -> 
var k: Any? = a_.al(0)
var v: Any? = a_.al(1)
return@f338 ("<div class=eg-row><span>" + yaz(k) + "</span><b>" + yaz(v) + "</b></div>")
Yok }
ata(cm(G_document, "getElementById", "eg-stats"), "innerHTML", art(art(art(art(art(art(cal(row, "Oynama süresi", (if ((say(h) > 0.0)) ("" + yaz(h) + " sa " + yaz(m) + " dk") else ("" + yaz(m) + " dk"))), cal(row, "Toplam hasat", cm(veya(ob(GAME, "harvestCount")) { 0.0 }, "toLocaleString", "tr-TR"))), cal(row, "Arazi", ob(GAME, "totalCells"))), cal(row, "Tesis seviyeleri toplamı", lv)), cal(row, "Tamamlanan iş", ob(GAME, "fixedQuestIndex"))), cal(row, "Kasa", ((yaz(cm(ob(GAME, "money"), "toLocaleString", "tr-TR")) + " ") + yaz(COIN)))), cal(row, "Tecrübe", (yaz(cm(ob(GAME, "xp"), "toLocaleString", "tr-TR")) + " <svg class=ic><use href=#i-star></use></svg>"))))
cm(ob(cm(G_document, "getElementById", "endgame-screen"), "classList"), "add", "open")
return Yok
}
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
cm(FARM_AREAS, "forEach", Fn f339@{ a_ -> 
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

fun toast(a0_: Any? = Yok): Any? {
var html: Any? = a0_
if ((say(ob(toastQ, "length")) < 5.0)) {
cm(toastQ, "push", html)
}
if (!dogru(toastOn)) {
nextToast()
}
return Yok
}
val toast_f = Fn { a_ -> toast(a_.al(0)) }

fun nextToast(): Any? {
var h: Any? = cm(toastQ, "shift")
if (!dogru(h)) {
toastOn = false
return Yok
}
toastOn = true
var e: Any? = cm(G_document, "createElement", "div")
ata(e, "className", "toast")
ata(e, "innerHTML", h)
cm(ob(G_document, "body"), "appendChild", e)
sonra(Fn f340@{ a_ -> 
cm(ob(e, "classList"), "add", "bye")
sonra(Fn f341@{ a_ -> 
cm(e, "remove")
nextToast()
Yok }, 260.0)
Yok }, (if (dogru(say(ob(toastQ, "length")))) 1900.0 else 3400.0))
return Yok
}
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
