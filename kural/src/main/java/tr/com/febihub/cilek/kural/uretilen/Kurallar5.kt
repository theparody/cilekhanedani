// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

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
d236@ for (e236 in anahtarlar(ob(D, "ing"))) {
var q: Any? = e236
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
sonra(Fn f237@{ a_ -> 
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
d238@ while ((say(i) >= 0.0)) {
potTake(i, el)
i = say(i) + -1.0
}
}
return Yok
}
val chefTakeAll_f = Fn { a_ -> chefTakeAll(a_.al(0)) }

fun chefId(): Any? {
var it: Any? = Yok
it = cm(ob(GAME, "items"), "find", Fn f239@{ a_ -> 
var q: Any? = a_.al(0)
return@f239 es(ob(q, "t"), "mutfak")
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

fun renderChef(): Any? {
if (!dogru(viewOpen("chef"))) {
return Yok
}
var C: Any? = ob(GAME, "chef")
var g: Any? = ob(CK, "g")
var stars: Any? = Yok
stars = Fn f240@{ a_ -> 
var k: Any? = a_.al(0)
return@f240 ("<div class=\"ds-s\">" + yaz(cm(genel("Array.from", nes("length", USTA_MAX), Fn f241@{ a_ -> 
var alt1: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f241 ("<svg viewBox=\"0 0 24 24\" class=\"" + (if (kiyas("<", i, dishLv(k))) "on" else "") + "\"><path d=\"M12 2l3 6.500 7 .800-5.200 4.800 1.500 7-6.300-3.600L5.700 21l1.500-7L2 9.300l7-.800z\"/></svg>")
Yok }), "join", "")) + "</div>")
Yok }
var pots: Any? = Yok
pots = cm(genel("Array.from", nes("length", 3.0), Fn f242@{ a_ -> 
var alt1: Any? = a_.al(0)
var i: Any? = a_.al(1)
var p: Any? = ob(ob(C, "p"), i)
if (kiyas(">=", i, ob(C, "pots"))) {
return@f242 (if (es(i, ob(C, "pots"))) ("<div class=\"pt lock\">" + yaz(svgI("lock")) + "<b>Yeni ocak</b><button class=\"pc-b\" onclick=\"potBuy()\" " + (if (kiyas(">=", ob(GAME, "money"), ob(POT_COST, i))) "" else "disabled") + ">" + yaz(fmtN(ob(POT_COST, i))) + yaz(COIN) + "</button></div>") else "")
}
if (!dogru(p)) {
return@f242 ("<div class=\"pt\"><div class=\"pt-r\"><svg viewBox=\"0 0 80 80\"><circle cx=\"40\" cy=\"40\" r=\"35\"/></svg>" + yaz(svgI("chef")) + "</div><b>Boş ocak</b><small>Aşağıdan tarif seç</small></div>")
}
var ok: Any? = potReady(p)
return@f242 ("<div class=\"pt " + (if (dogru(ok)) "ok" else "on") + "\"><div class=\"pt-r\"><svg viewBox=\"0 0 80 80\"><circle cx=\"40\" cy=\"40\" r=\"35\"/><circle class=\"v\" id=\"pv" + yaz(i) + "\" cx=\"40\" cy=\"40\" r=\"35\" pathLength=\"100\"/></svg>" + yaz(ob(ob(ITEMS_INFO, ob(p, "r")), "icon")) + "<u>x" + yaz(ob(p, "n")) + "</u></div>" + (if (dogru(ok)) ("<button class=\"pc-b\" onclick=\"potTake(" + yaz(i) + ",this)\">Al</button>") else ("<b id=\"pt" + yaz(i) + "\"></b><small>" + (if (es(ob(p, "q"), 2.0)) "Tam kıvamında" else (if (dogru(ob(p, "q"))) "Kıvamı güzel" else "Ağır pişiyor")) + "</small>")) + "</div>")
Yok }), "join", "")
var game: Any? = (if (dogru(g)) ("<div class=\"kv " + (if (dogru(ob(g, "done"))) ("r" + yaz(ob(g, "r"))) else "") + "\"><div class=\"kv-h\">" + yaz(ob(ob(ITEMS_INFO, ob(g, "k")), "icon")) + "<div><b>" + yaz((if (dogru(ob(g, "done"))) ob(diz("Kıvam kaçtı", "Güzel oldu", "Tam kıvamında!"), ob(g, "r")) else "Kıvamını tuttur")) + "</b><small>" + yaz((if (dogru(ob(g, "done"))) ob(diz("2 porsiyon, biraz geç pişecek", "2 porsiyon ocakta", "3 porsiyon ocakta"), ob(g, "r")) else "İbre yeşildeyken dokun, 1 porsiyon fazla çıkar")) + "</small></div></div><div class=\"kv-b\"><i style=\"left:" + yaz(((say(ob(g, "z")) - (say(ob(g, "w")) * 2.6)) * 100.0)) + "%;width:" + yaz((say(ob(g, "w")) * 520.0)) + "%\"></i><i class=\"g\" style=\"left:" + yaz(((say(ob(g, "z")) - say(ob(g, "w"))) * 100.0)) + "%;width:" + yaz((say(ob(g, "w")) * 200.0)) + "%\"></i><s id=\"kv-n\" style=\"left:" + yaz((if (dogru(ob(g, "done"))) (say(ob(g, "x")) * 100.0) else 0.0)) + "%\"></s></div>" + (if (dogru(ob(g, "done"))) "" else ("<div class=\"kv-f\"><button class=\"pc-b soft2\" onclick=\"cookBack()\">Vazgeç</button><button class=\"pc-b kv-go\" onpointerdown=\"cookStop()\">Şimdi!</button></div>")) + "</div>") else "")
var list: Any? = Yok
list = cm(cm(genel("Object.keys", DISH), "map", Fn f243@{ a_ -> 
var k: Any? = a_.al(0)
var D: Any? = ob(DISH, k)
var kn: Any? = ob(ob(C, "known"), k)
var lk: Any? = dishLock(k)
var miss: Any? = dishMiss(k)
var md: Any? = veya(ob(ob(C, "made"), k)) { 0.0 }
var L: Any? = dishLv(k)
var c: Any? = ustaCost(k)
var nd: Any? = ustaNeed(k)
var chips: Any? = Yok
chips = cm(cm(genel("Object.keys", ob(D, "ing")), "map", Fn f244@{ a_ -> 
var q: Any? = a_.al(0)
return@f244 ("<span class=\"" + (if (kiyas(">=", veya(ob(ob(GAME, "inventory"), q)) { 0.0 }, ob(ob(D, "ing"), q))) "y" else (if (dogru(kn)) "n" else "")) + "\">" + yaz(ob(ob(ITEMS_INFO, q), "icon")) + (if (dogru(kn)) ("" + yaz(fmtN(enk(999.0, say(veya(ob(ob(GAME, "inventory"), q)) { 0.0 })))) + "/") else "") + yaz(ob(ob(D, "ing"), q)) + "</span>")
Yok }), "join", "")
return@f243 ("<article class=\"ds " + (if (dogru(kn)) "" else "un") + "\"><div class=\"ds-i\">" + yaz(ob(ob(ITEMS_INFO, k), "icon")) + (if (dogru(ob(ob(GAME, "inventory"), k))) ("<u>" + yaz(fmtN(ob(ob(GAME, "inventory"), k))) + "</u>") else "") + "</div><div class=\"ds-t\"><b>" + yaz(ob(D, "name")) + "</b>" + yaz((if (dogru(kn)) cal(stars, k) else "")) + "<small>Tanesi <b>" + yaz(fmtN(unitPrice(k, 1.0, false))) + "</b>" + yaz(COIN) + " " + yaz(durT(dishMs(k))) + "</small></div><div class=\"ds-g\">" + yaz(chips) + "</div><div class=\"ds-f\">" + (if (dogru(kn)) ("<button class=\"pc-b\" onclick=\"cookAsk('" + yaz(k) + "')\" " + (if (((dogru(say(ob(miss, "length"))) || (say(ob(ob(C, "p"), "length")) >= say(ob(C, "pots")))) || dogru(g))) "disabled" else "") + ">" + (if (dogru(say(ob(miss, "length")))) "Malzeme eksik" else (if ((say(ob(ob(C, "p"), "length")) >= say(ob(C, "pots")))) "Ocak dolu" else "Pişir")) + "</button>" + (if (kiyas(">=", L, USTA_MAX)) "<span class=\"ds-m\">En usta sensin</span>" else (if (kiyas("<", md, nd)) ("<span class=\"ds-m\">Ustalık için " + yaz(md) + "/" + yaz(nd) + " kez pişir</span>") else ("<button class=\"pc-b gold\" onclick=\"ustaUp('" + yaz(k) + "')\" " + (if (kiyas(">=", ob(GAME, "money"), c)) "" else "disabled") + ">Ustalaş " + yaz(fmtN(c)) + yaz(COIN) + "</button>")))) else (if (dogru(lk)) ("<span class=\"ds-m\">" + yaz(svgI("lock")) + "Önce gereken: " + yaz(lk) + "</span>") else ("<button class=\"pc-b gold\" onclick=\"learnDish('" + yaz(k) + "')\" " + (if (kiyas(">=", ob(GAME, "money"), ob(D, "learn"))) "" else "disabled") + ">Tarifi öğren " + yaz(fmtN(ob(D, "learn"))) + yaz(COIN) + "</button>"))) + "</div></article>")
Yok }), "join", "")
setHTML("chef-list", ("<div class=\"pts\">" + yaz(pots) + "</div>" + yaz(game) + "<h3>Tarif defteri</h3>" + yaz(list) + "<p class=\"shop-hint\">Pişirdiklerini tezgâhında satarsın. Köylü özel tatları çok sever, hem pahalı hem çabuk gider.</p>"))
chefTick()
return Yok
}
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
cm(ob(ob(GAME, "chef"), "p"), "forEach", Fn f245@{ a_ -> 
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
return art(say(ob(cm(SHELF_LV, "filter", Fn f246@{ a_ -> 
var l: Any? = a_.al(0)
return@f246 kiyas(">=", ob(GAME, "areaLvl"), l)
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
return cm(diz("strawberry", Yay(genel("Object.keys", KINDS)), Yay(cm(cm(BUILDINGS_DB, "filter", Fn f247@{ a_ -> 
var b: Any? = a_.al(0)
return@f247 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f248@{ a_ -> 
var b: Any? = a_.al(0)
return@f248 ob(b, "product")
Yok })), Yay(genel("Object.keys", DISH))), "filter", Fn f249@{ a_ -> 
var k: Any? = a_.al(0)
return@f249 veya(((!dogru(ob(KINDS, k)) && !dogru(ob(DISH, k))) || (say(ob(ob(GAME, "inventory"), k)) > 0.0))) { cm(ob(ob(GAME, "stall"), "s"), "some", Fn f250@{ a_ -> 
var s: Any? = a_.al(0)
return@f250 es(ob(s, "k"), k)
Yok }) }
Yok })
}
val sellable_f = Fn { a_ -> sellable() }

fun hotNow(): Any? {
var S: Any? = ob(GAME, "stall")
var i: Any? = kotlin.math.floor((simdi() / say(HOT_MS)))
if ((!dogru(ob(S, "hot")) || (!es(ob(ob(S, "hot"), "i"), i)))) {
var pool: Any? = Yok
pool = diz("strawberry", Yay(cm(cm(BUILDINGS_DB, "filter", Fn f251@{ a_ -> 
var b: Any? = a_.al(0)
return@f251 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f252@{ a_ -> 
var b: Any? = a_.al(0)
return@f252 ob(b, "product")
Yok })), Yay((if (dogru(countItem("mutfak"))) cm(cm(genel("Object.keys", DISH), "filter", Fn f253@{ a_ -> 
var k: Any? = a_.al(0)
return@f253 ob(ob(ob(GAME, "chef"), "known"), k)
Yok }), "slice", (-3.0)) else diz())))
var old: Any? = ve(ob(S, "hot")) { ob(ob(S, "hot"), "k") }
var L: Any? = Yok
L = (if ((say(ob(pool, "length")) > 1.0)) cm(pool, "filter", Fn f254@{ a_ -> 
var k: Any? = a_.al(0)
return@f254 !es(k, old)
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
b = cm(BUILDINGS_DB, "find", Fn f255@{ a_ -> 
var q: Any? = a_.al(0)
return@f255 es(ob(q, "product"), k)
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
d256@ for (e256 in anahtarlar(DISH)) {
var d: Any? = e256
if ((dogru(ob(ob(ob(GAME, "chef"), "known"), d)) && dogru(ob(ob(ob(DISH, d), "ing"), k)))) {
n = art(n, ob(ob(ob(DISH, d), "ing"), k))
}
}
}
d257@ for (e257 in yinele(BUILDINGS_DB)) {
var b: Any? = e257
var d: Any? = ob(ob(GAME, "producers"), ob(b, "id"))
if (!dogru(d)) {
continue@d257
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
cm(cm(ob(S, "s"), "slice", 0.0, shelfCount()), "forEach", Fn f258@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(ob(s, "k"))) {
return@f258 Yok
}
var cap: Any? = shelfCap(ob(s, "k"))
var inv: Any? = Yok
inv = Fn f259@{ a_ -> 
return@f259 enb(0.0, (say(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }) - say(keepOf(ob(s, "k")))))
Yok }
var tgt: Any? = enk(say(cap), say(veya(ob(s, "m")) { wantOf(s) }))
var half: Any? = Yok
half = Fn f260@{ a_ -> 
return@f260 enk(say(cal(inv)), kotlin.math.floor((say(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }) / 2.0)))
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
return@f258 Yok
}
ata(s, "a", art(veya(ob(s, "a")) { 0.0 }, ms))
var q: Any? = enk(say(have), kotlin.math.floor((say(ob(s, "a")) / say(iv))))
if ((say(q) <= 0.0)) {
return@f258 Yok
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
d261@ for (e261 in yinele(ob(S, "s"))) {
var s: Any? = e261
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
cm(cm(ob(ob(GAME, "stall"), "s"), "slice", 0.0, shelfCount()), "forEach", Fn f262@{ a_ -> 
var s: Any? = a_.al(0)
if (!dogru(ob(s, "k"))) {
return@f262 Yok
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
return cm(cm(cm(ob(ob(GAME, "stall"), "s"), "slice", 0.0, shelfCount()), "filter", Fn f263@{ a_ -> 
var s: Any? = a_.al(0)
return@f263 ve(ob(s, "k")) { (say(ob(s, "n")) > 0.0) }
Yok }), "map", Fn f264@{ a_ -> 
var s: Any? = a_.al(0)
return@f264 nes("type", ob(s, "k"), "amount", ob(s, "n"), "ok", es(hotNow(), ob(s, "k")))
Yok })
}
val stallView_f = Fn { a_ -> stallView() }

fun stallSub(): Any? {
var L: Any? = stallView()
return (if (dogru(say(ob(L, "length")))) ("" + yaz(fmtN(cm(L, "reduce", Fn f265@{ a_ -> 
var a: Any? = a_.al(0)
var s: Any? = a_.al(1)
return@f265 art(a, ob(s, "amount"))
Yok }, 0.0))) + " ürün satışta") else "Tezgâh boş")
}
val stallSub_f = Fn { a_ -> stallSub() }

fun stallNote(): Any? {
return ve(ve(tillOn()) { !dogru(say(ob(stallView(), "length"))) }) { cm(cm(ob(ob(GAME, "stall"), "s"), "slice", 0.0, shelfCount()), "some", Fn f266@{ a_ -> 
var s: Any? = a_.al(0)
return@f266 (if (dogru(ob(s, "k"))) ((say(ob(s, "n")) < 1.0) && (say(freeOf(ob(s, "k"))) > 0.0)) else cm(sellable(), "some", Fn f267@{ a_ -> 
var k: Any? = a_.al(0)
return@f267 ((say(freeOf(k)) > 5.0) && !dogru(cm(ob(ob(GAME, "stall"), "s"), "some", Fn f269@{ a_ -> 
var q: Any? = a_.al(0)
return@f269 es(ob(q, "k"), k)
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

fun renderStall(): Any? {
if (!dogru(viewOpen("orders"))) {
return Yok
}
var S: Any? = ob(GAME, "stall")
var n: Any? = shelfCount()
var hot: Any? = hotNow()
var l: Any? = stallLv()
var mx: Any? = kiyas(">=", l, STALL_MAX)
var c: Any? = tillCost()
var P: Any? = ob(ITEMS_INFO, hot)
d270@ while ((say(ob(ob(S, "s"), "length")) < say(n))) {
cm(ob(S, "s"), "push", nes("k", "", "n", 0.0, "p", 1.0, "a", 0.0))
}
var pick: Any? = Yok
pick = (if ((say(ob(SV, "pick")) >= 0.0)) ("<div class=\"sp\"><div class=\"sp-h\"><b>Rafa ne koyalım?</b><button onclick=\"shelfPick(" + yaz(ob(SV, "pick")) + ")\">Vazgeç</button></div><div class=\"sp-g\">" + yaz(cm(cm(sellable(), "map", Fn f271@{ a_ -> 
var k: Any? = a_.al(0)
var used: Any? = Yok
used = cm(ob(S, "s"), "some", Fn f272@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f272 (es(ob(s, "k"), k) && (!es(i, ob(SV, "pick"))))
Yok })
var h: Any? = veya(ob(ob(GAME, "inventory"), k)) { 0.0 }
return@f271 ("<button onclick=\"shelfSet('" + yaz(k) + "')\" " + (if (dogru(used)) "disabled" else "") + ">" + yaz(ob(ob(ITEMS_INFO, k), "icon")) + (if (es(k, hot)) "<em>Rağbette</em>" else "") + "<b>" + yaz(ob(ob(ITEMS_INFO, k), "name")) + "</b><small>" + (if (dogru(used)) "Başka rafta" else ("Elinde " + yaz(fmtN(h)))) + "</small><span>" + yaz(fmtN(unitPrice(k))) + yaz(COIN) + "</span></button>")
Yok }), "join", "")) + "</div>" + (if (dogru(ob(ob(ob(S, "s"), ob(SV, "pick")), "k"))) ("<button class=\"sp-x\" onclick=\"shelfSet('')\">Rafı boşalt</button>") else "") + "</div>") else "")
var sh: Any? = Yok
sh = cm(cm(cm(ob(S, "s"), "slice", 0.0, n), "map", Fn f273@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(ob(s, "k"))) {
return@f273 ("<button class=\"sf empty\" onclick=\"shelfPick(" + yaz(i) + ")\"><i>+</i><b>Boş raf</b><small>Dokun, ürün seç</small></button>")
}
var Q: Any? = ob(ITEMS_INFO, ob(s, "k"))
var cap: Any? = shelfCap(ob(s, "k"))
var room: Any? = roomOf(s)
var ask: Any? = askOf(s)
var q: Any? = pickOf(s)
var nd: Any? = enk(say(needOf(ob(s, "k"))), say(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }))
var u: Any? = unitPrice(ob(s, "k"), ob(s, "p"))
return@f273 ("<div class=\"sf " + (if (es(ob(s, "k"), hot)) "hot" else "") + " " + (if (dogru(ob(s, "n"))) "" else "out") + "\"><button class=\"sf-i\" onclick=\"shelfPick(" + yaz(i) + ")\" aria-label=\"Ürünü değiştir\">" + yaz(cm(ob(Q, "icon"), "repeat", enb(1.0, enk(3.0, kotlin.math.ceil(((say(ob(s, "n")) / say(cap)) * 3.0)))))) + (if (es(ob(s, "k"), hot)) "<em>Rağbette</em>" else "") + "<u>" + yaz(svgI("refresh")) + "</u></button><b>" + yaz(ob(Q, "name")) + "</b><div class=\"sf-n\"><i><s id=\"sb" + yaz(i) + "\" style=\"width:" + yaz(((say(ob(s, "n")) / say(cap)) * 100.0)) + "%\"></s></i><span id=\"sn" + yaz(i) + "\">" + yaz(fmtN(ob(s, "n"))) + "/" + yaz(fmtN(cap)) + "</span></div><div class=\"sf-p\">" + yaz(cm(cm(PRICE, "map", Fn f274@{ a_ -> 
var p: Any? = a_.al(0)
var j: Any? = a_.al(1)
return@f274 ("<button aria-pressed=\"" + yaz(es(ob(s, "p"), j)) + "\" onclick=\"shelfPrice(" + yaz(i) + "," + yaz(j) + ")\">" + yaz(ob(p, 0.0)) + "</button>")
Yok }), "join", "")) + "</div><div class=\"sf-u\"><span><b>" + yaz(fmtN(u)) + "</b>" + yaz(COIN) + "</span><small id=\"st" + yaz(i) + "\"></small></div>" + (if (dogru(nd)) ("<div class=\"sf-k\">" + yaz(fmtN(nd)) + " tanesi iş için ayrıldı</div>") else "") + (if ((say(room) > 0.0)) ("<div class=\"sf-d\">Köylü yakında <b>" + yaz(fmtN(wantOf(s))) + "</b> tane alır</div><div class=\"sq\"><button onclick=\"shelfQty(" + yaz(i) + ",-1)\" " + (if ((say(q) <= 1.0)) "disabled" else "") + " aria-label=\"Azalt\">−</button><b>" + yaz(fmtN(q)) + "</b><button onclick=\"shelfQty(" + yaz(i) + ",1)\" " + (if (kiyas(">=", q, room)) "disabled" else "") + " aria-label=\"Artır\">+</button></div><div class=\"sc\"><button aria-pressed=\"" + yaz(((say(ask) > 0.0) && es(q, ask))) + "\" onclick=\"shelfQty(" + yaz(i) + ",'ist')\" " + (if (dogru(ask)) "" else "disabled") + ">İstenen<br>" + yaz(fmtN(ask)) + "</button><button aria-pressed=\"" + yaz((es(q, room) && (!es(q, ask)))) + "\" onclick=\"shelfQty(" + yaz(i) + ",'hep')\">En çok<br>" + yaz(fmtN(room)) + "</button></div>") else "") + "<button class=\"pc-b\" id=\"sg" + yaz(i) + "\" onclick=\"shelfFill(" + yaz(i) + ")\" " + (if ((say(room) > 0.0)) "" else "disabled") + ">" + (if (kiyas(">=", ob(s, "n"), cap)) "Raf dolu" else (if ((say(room) > 0.0)) ("" + yaz(fmtN(q)) + " tane koy") else (if (dogru(nd)) "Kalanı ayrıldı" else "Elinde yok"))) + "</button><button class=\"sf-b\" onclick=\"shelfBack(" + yaz(i) + ")\" " + (if (dogru(ob(s, "n"))) "" else "disabled") + ">Raftan geri al</button></div>")
Yok }), "join", "")
var nx: Any? = Yok
nx = cm(SHELF_LV, "find", Fn f275@{ a_ -> 
var v: Any? = a_.al(0)
return@f275 kiyas(">", v, ob(GAME, "areaLvl"))
Yok })
var lock: Any? = (if (dogru(nx)) ("<div class=\"sf lock\">" + yaz(svgI("lock")) + "<b>Yeni raf</b><small>Çiftlik seviye " + yaz(nx) + "</small></div>") else "")
var any: Any? = Yok
any = cm(cm(ob(S, "s"), "slice", 0.0, n), "some", Fn f276@{ a_ -> 
var s: Any? = a_.al(0)
return@f276 ve(ob(s, "k")) { (say(askOf(s)) > 0.0) }
Yok })
setHTML("orders-list", ("<div class=\"hb\"><div class=\"hb-i\">" + yaz(ob(P, "icon")) + "</div><div><small>Köylü bunu arıyor</small><b>" + yaz(ob(P, "name")) + "</b><span>%" + yaz(yuvarla(((say(hotBonus()) - 1.0) * 100.0))) + " pahalıya ve hızlı satılır</span></div><em id=\"hot-t\"></em></div>" + yaz(pick) + "<div class=\"cs\"><div><small>Kasa</small><b><span id=\"cs-n\">" + yaz(fmtN(tillNow())) + "</span>" + yaz(COIN) + "</b></div><button class=\"pc-b gold\" id=\"cs-b\" onclick=\"tillTap(this)\" " + (if (dogru(tillNow())) "" else "disabled") + ">Topla</button>" + (if (dogru(any)) "<button class=\"pc-b\" onclick=\"fillAll()\">İsteneni koy</button>" else "") + "</div><div class=\"sfs\">" + yaz(sh) + yaz(lock) + "</div>\n                <div class=\"hc sl\"><span class=\"hc-i ico\">" + yaz(svgI("user")) + "</span><div class=\"hc-t\"><b>Tezgâhtar</b><small>" + (if (dogru(ob(S, "auto"))) (if (dogru(ob(S, "rest"))) "Molada" else "Rafı en son koyduğun adede tamamlıyor, elindekinin yarısını hep sana bırakıyor") else (if ((say(ob(GAME, "areaLvl")) < 3.0)) "Çiftlik seviye 3 gerekli" else "Sen yokken de rafları çantandan doldurur")) + "</small></div><button class=\"pc-b " + (if ((dogru(ob(S, "auto")) && !dogru(ob(S, "rest")))) "soft2" else "") + "\" onclick=\"hireSeller()\" " + (if ((!dogru(ob(S, "auto")) && (kiyas("<", ob(GAME, "money"), AUTO_COST) || (say(ob(GAME, "areaLvl")) < 3.0)))) "disabled" else "") + ">" + (if (dogru(ob(S, "auto"))) (if (dogru(ob(S, "rest"))) "Çalıştır" else "Durdur") else ("" + yaz(fmtN(AUTO_COST)) + yaz(COIN) + "<i>İşe al</i>")) + "</button></div>\n                <div class=\"hc sl\"><span class=\"hc-i ico\">" + yaz(svgI("shop")) + "<b>Sv. " + yaz(l) + "</b></span><div class=\"hc-t\"><b>Tezgâhı büyüt</b><small>" + (if (dogru(mx)) "En yüksek seviye" else ("Raflar " + yaz(shelfCap("jam")) + " yerine " + yaz(shelfCap("jam", art(l, 1.0))) + " ürün alır, satış %8 hızlanır")) + "</small></div><button class=\"pc-b\" onclick=\"tillUp()\" " + (if ((dogru(mx) || kiyas("<", ob(GAME, "money"), c))) "disabled" else "") + ">" + (if (dogru(mx)) "Tamam" else ("" + yaz(fmtN(c)) + yaz(COIN))) + "</button></div>"))
paintStall()
return Yok
}
val renderStall_f = Fn { a_ -> renderStall() }

fun paintStall(): Any? {
var S: Any? = ob(GAME, "stall")
var set: Any? = Yok
set = Fn f277@{ a_ -> 
var id: Any? = a_.al(0)
var v: Any? = a_.al(1)
var e: Any? = cm(G_document, "getElementById", id)
if ((dogru(e) && (!es(ob(e, "textContent"), v)))) {
ata(e, "textContent", v)
}
Yok }
cm(cm(ob(S, "s"), "slice", 0.0, shelfCount()), "forEach", Fn f278@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(ob(s, "k"))) {
return@f278 Yok
}
var cap: Any? = shelfCap(ob(s, "k"))
var b: Any? = cm(G_document, "getElementById", ("sb" + yaz(i)))
if (!dogru(b)) {
return@f278 Yok
}
ata(ob(b, "style"), "width", (yaz(((say(ob(s, "n")) / say(cap)) * 100.0)) + "%"))
cal(set, ("sn" + yaz(i)), ("" + yaz(fmtN(ob(s, "n"))) + "/" + yaz(fmtN(cap))))
var m: Any? = perMin(s)
cal(set, ("st" + yaz(i)), (if (dogru(ob(s, "n"))) ("" + (if ((say(m) < 2.0)) ("Saatte " + yaz(yuvarla((say(m) * 60.0)))) else ("Dakikada " + yaz((if ((say(m) >= 10.0)) yuvarla(say(m)) else cm(cm(m, "toFixed", 1.0), "replace", ".", ","))))) + " satılır, " + yaz(cutT((say(ob(s, "n")) / say(m)))) + " yeter") else "Raf boşaldı"))
Yok })
cal(set, "cs-n", fmtN(tillNow()))
var b: Any? = cm(G_document, "getElementById", "cs-b")
if (dogru(b)) {
ata(b, "disabled", !dogru(tillNow()))
}
cal(set, "hot-t", dkT(hotLeft()))
return Yok
}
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
L = diz("strawberry", Yay(cm(cm(cm(BUILDINGS_DB, "filter", Fn f279@{ a_ -> 
var b: Any? = a_.al(0)
return@f279 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f280@{ a_ -> 
var b: Any? = a_.al(0)
return@f280 ob(b, "product")
Yok }), "reverse")))
run {
var i: Any? = 0.0
d281@ while ((say(i) < 2.0)) {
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

fun stallTell(): Any? {
if ((!dogru(ob(ob(GAME, "stall"), "tell")) || !dogru(isFree()))) {
return Yok
}
ata(ob(GAME, "stall"), "tell", 0.0)
saveGame()
showModal("Pazar yenilendi", ("<div class=\"wb\"><p>Sipariş listesi kalktı, artık kendi tezgâhın var.</p><div class=\"wb-l\"><div>" + yaz(svgI("crate")) + "<span><b>Raflara ürün koy</b><small>Köylüler sen yokken de alır</small></span></div><div>" + yaz(svgI("coin")) + "<span><b>Fiyatını sen seç</b><small>Ucuz çabuk, pahalı yavaş satılır</small></span></div><div>" + yaz(svgI("star")) + "<span><b>Rağbeti takip et</b><small>Aranan ürün çok daha pahalıya gider</small></span></div></div></div>"), diz(nes("text", "Tezgâhı aç", "bg", "#35a04c", "fn", Fn f282@{ a_ -> 
return@f282 cm(G_World, "openObj", "market")
Yok })))
return Yok
}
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
d283@ for (e283 in yinele(BUILDINGS_DB)) {
var def: Any? = e283
var id: Any? = ob(def, "id")
var d: Any? = ob(ob(GAME, "producers"), id)
if (((!dogru(d) || dogru(ob(d, "upgrading"))) || (!dogru(ob(d, "auto")) && !(say(ob(d, "q")) > 0.0)))) {
continue@d283
}
var c: Any? = kotlin.math.floor((say(ms) / say(prodMs(id))))
if (!dogru(ob(d, "auto"))) {
c = enk(say(c), say(ob(d, "q")))
}
d284@ for (e284 in anahtarlar(ob(def, "baseRecipe"))) {
var k: Any? = e284
c = enk(say(c), kotlin.math.floor((say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }) / say(getRecipeCost(id, k)))))
}
if (!dogru(ob(d, "autoCollect"))) {
c = enk(say(c), kotlin.math.floor(((say(ob(d, "maxStorage")) - say(ob(d, "storage"))) / say(ob(def, "output")))))
}
if ((say(c) <= 0.0)) {
continue@d283
}
d285@ for (e285 in anahtarlar(ob(def, "baseRecipe"))) {
var k: Any? = e285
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

fun processOfflineProduction(): Any? {
var d: Any? = (simdi() - say(veya(ob(GAME, "lastSave")) { simdi() }))
ata(offlineRun_f, "last", simdi())
if ((say(d) < 10000.0)) {
return Yok
}
var R: Any? = offlineRun(d)
if ((say(d) >= 180000.0)) {
sonra(Fn f286@{ a_ -> 
return@f286 welcome(d, R)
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
sonra(Fn f287@{ a_ -> 
return@f287 welcome(g, R)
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
whenFree(Fn f288@{ a_ -> 
return@f288 showModal("Tekrar hoş geldin", ("<div class=\"wb\"><p>" + yaz(t) + " yoktun, çiftlik boş durmadı.</p>" + (if (dogru(g)) ("<div class=\"wb-g\">" + yaz(COIN) + "<b id=\"wb-n\">" + yaz(fmtN(g)) + "</b><small>Kasada bekliyor</small></div>") else "") + (if (dogru(say(ob(R, "length")))) ("<div class=\"wb-l\">" + yaz(cm(cm(R, "map", Fn f289@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f289 ("<div style=\"animation-delay:" + yaz((0.15 + (say(i) * 0.08))) + "s\">" + yaz(ob(r, 0.0)) + "<span><b>" + yaz(ob(r, 1.0)) + "</b><small>" + yaz(ob(r, 3.0)) + "</small></span><em>+" + yaz(fmtN(ob(r, 2.0))) + "</em></div>")
Yok }), "join", "")) + "</div>") else "") + "</div>"), diz(nes("text", (if (dogru(g)) "Topla" else "Devam et"), "bg", "#35a04c", "fn", Fn f290@{ a_ -> 
if (dogru(g)) {
tillTap(cm(G_document, "getElementById", "modal-title"))
}
Yok })))
Yok })
return Yok
}
val welcome_f = Fn { a_ -> welcome(a_.al(0), a_.al(1)) }

fun rollNum(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var v: Any? = a1_
var e: Any? = cm(G_document, "getElementById", id)
var o: Any? = ob(roll0, id)
if (((es(o, Yok) || dogru(ob(G_document, "hidden"))) || ((kotlin.math.abs((say(v) - say(ob(o, "to")))) < 2.0) && !dogru(ob(o, "raf"))))) {
ata(roll0, id, nes("v", v, "to", v))
ata(e, "textContent", cm(v, "toLocaleString", "tr-TR"))
return Yok
}
if (es(ob(o, "to"), v)) {
return Yok
}
ata(o, "from", ob(o, "v"))
ata(o, "to", v)
ata(o, "t0", cm(G_performance, "now"))
if (dogru(ob(o, "raf"))) {
return Yok
}
var f: Any? = Yok
f = Fn f291@{ a_ -> 
var t: Any? = a_.al(0)
var k: Any? = enk(1.0, enb(0.0, ((say(t) - say(ob(o, "t0"))) / 480.0)))
var q: Any? = (1.0 - us((1.0 - say(k)), 3.0))
ata(o, "v", art(ob(o, "from"), ((say(ob(o, "to")) - say(ob(o, "from"))) * say(q))))
ata(e, "textContent", cm(yuvarla(say(ob(o, "v"))), "toLocaleString", "tr-TR"))
if ((say(k) < 1.0)) {
ata(o, "raf", sonra(f, 16.0))
} else {
ata(o, "v", ob(o, "to"))
ata(o, "raf", 0.0)
}
Yok }
ata(o, "raf", sonra(f, 16.0))
return Yok
}
val rollNum_f = Fn { a_ -> rollNum(a_.al(0), a_.al(1)) }
