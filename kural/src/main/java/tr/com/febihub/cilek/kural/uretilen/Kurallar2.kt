// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun updateUpgradeTimers(): Any? {
var now: Any? = simdi()
d39@ for (e39 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e39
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
toast(("<b>" + yaz(ob(cm(BUILDINGS_DB, "find", Fn f40@{ a_ -> 
var x: Any? = a_.al(0)
return@f40 es(ob(x, "id"), id)
Yok }), "name")) + " Sv. " + yaz(ob(data, "level")) + "</b>" + (if (es(ob(data, "level"), 5.0)) "Artık tedarikçi alabilirsin" else (if (es(ob(data, "level"), 10.0)) "Artık üretimci alabilirsin" else "Tadilat tamamlandı"))))
cm(G_World, "celebrate", id)
trackQuest("upgrade_building", 1.0)
} else {
ata(data, "maxStorage", art(ob(data, "maxStorage"), 5.0))
toast(("<b>Depo genişledi</b>" + yaz(ob(cm(BUILDINGS_DB, "find", Fn f41@{ a_ -> 
var x: Any? = a_.al(0)
return@f41 es(ob(x, "id"), id)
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
d42@ for (e42 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e42
var data: Any? = ob(ob(GAME, "producers"), id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f43@{ a_ -> 
var x: Any? = a_.al(0)
return@f43 es(ob(x, "id"), id)
Yok })
if (dogru(ob(data, "upgrading"))) {
continue@d42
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

fun secT(a0_: Any? = Yok): Any? {
var ms: Any? = a0_
return (yaz((if (((say(ms) / 1000.0) < 10.0)) cm(cm((say(ms) / 1000.0), "toFixed", 1.0), "replace", ".", ",") else yuvarla((say(ms) / 1000.0)))) + " sn")
}
val secT_f = Fn { a_ -> secT(a_.al(0)) }

fun durT(a0_: Any? = Yok): Any? {
var ms: Any? = a0_
var s: Any? = kotlin.math.ceil((say(ms) / 1000.0))
return (if ((say(s) >= 60.0)) ((yaz(kotlin.math.floor((say(s) / 60.0))) + " dk") + (if (dogru((say(s) % 60.0))) ((" " + yaz((say(s) % 60.0))) + " sn") else "")) else (yaz(s) + " sn"))
}
val durT_f = Fn { a_ -> durT(a_.al(0)) }

fun depoAt(a0_: Any? = Yok): Any? {
var l: Any? = a0_
return (say(l) * 5.0)
}
val depoAt_f = Fn { a_ -> depoAt(a_.al(0)) }

fun prodMs(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var lvl: Any? = a1_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f44@{ a_ -> 
var x: Any? = a_.al(0)
return@f44 es(ob(x, "id"), id)
Yok })
var d: Any? = ob(ob(GAME, "producers"), id)
var t: Any? = (say(ob(b, "baseTime")) * (1.0 - (0.025 * say(getSkillLevel("master")))))
if (dogru(ob(d, "auto"))) {
t = say(t) * (((1.0 - (0.04 * say(getSkillLevel("staff_speed")))) * (1.0 - say(eff((yaz(id) + "_p"), "hizli")))))
}
return ((((say(t) * us(0.9, (say(veya(lvl) { ob(d, "level") }) - 1.0))) * say(nearBonus(id))) * (if (dogru(seferOn("bursa"))) 0.94 else 1.0)) * (if (dogru(ob(offlineRun_f, "on"))) (if (dogru(getSkillLevel("nightw"))) (1.0 / 1.5) else 1.0) else ((if (dogru(getSkillLevel("day"))) (1.0 / 1.2) else 1.0) * (if (dogru(buffOn("tesis"))) (1.0 / 1.5) else 1.0))))
}
val prodMs_f = Fn { a_ -> prodMs(a_.al(0), a_.al(1)) }

fun discAt(a0_: Any? = Yok): Any? {
var l: Any? = a0_
return enk(40.0, kotlin.math.floor(say(art((3.0 * (say(l) - 1.0)), getSkillLevel("recipe_saver")))))
}
val discAt_f = Fn { a_ -> discAt(a_.al(0)) }

fun needChip(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var icon: Any? = a0_
var have: Any? = a1_
var need: Any? = a2_
var name: Any? = a3_
return ("<div class=\"fx-chip " + (if (kiyas(">=", have, need)) "" else "miss") + "\" title=\"" + yaz(name) + "\">" + yaz(icon) + "<span><b>" + yaz(fmtN(have)) + "</b>/" + yaz(fmtN(need)) + "</span></div>")
}
val needChip_f = Fn { a_ -> needChip(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun bimg(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var k: Any? = art(id, (if (dogru(ob(ob(GAME, "producers"), id))) (if ((say(ob(ob(ob(GAME, "producers"), id), "level")) >= 10.0)) 3.0 else (if ((say(ob(ob(ob(GAME, "producers"), id), "level")) >= 5.0)) 2.0 else 1.0)) else 0.0))
return (if (dogru(ob(BIMG, k))) ("<img alt=\"\" src=\"" + yaz(ob(BIMG, k)) + "\">") else ("<img alt=\"\" data-b=\"" + yaz(id) + "|" + yaz(k) + "\">"))
}
val bimg_f = Fn { a_ -> bimg(a_.al(0)) }

fun fillBimg(): Any? = Ekran.cagir("fillBimg")
val fillBimg_f = Fn { a_ -> fillBimg() }

fun upCard(a0_: Any? = Yok): Any? = Ekran.cagir("upCard", a0_)
val upCard_f = Fn { a_ -> upCard(a_.al(0)) }

fun factoryHTML(a0_: Any? = Yok): Any? = Ekran.cagir("factoryHTML", a0_)
val factoryHTML_f = Fn { a_ -> factoryHTML(a_.al(0)) }

fun upTap(a0_: Any? = Yok): Any? {
var id: Any? = a0_
startUpgrade(id, "level")
renderBuildings()
return Yok
}
val upTap_f = Fn { a_ -> upTap(a_.al(0)) }

fun buildHTML(): Any? = Ekran.cagir("buildHTML")
val buildHTML_f = Fn { a_ -> buildHTML() }

fun renderBuildings(): Any? = Ekran.cagir("renderBuildings")
val renderBuildings_f = Fn { a_ -> renderBuildings() }

fun fxTick(): Any? = Ekran.cagir("fxTick")
val fxTick_f = Fn { a_ -> fxTick() }

fun prodAuto(a0_: Any? = Yok): Any? {
var d: Any? = a0_
return ve(ve(ob(d, "auto")) { ob(d, "staff") }) { ob(ob(d, "staff"), "p") }
}
val prodAuto_f = Fn { a_ -> prodAuto(a_.al(0)) }

fun prodMiss(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f45@{ a_ -> 
var x: Any? = a_.al(0)
return@f45 es(ob(x, "id"), id)
Yok })
return cm(genel("Object.keys", ob(b, "baseRecipe")), "filter", Fn f46@{ a_ -> 
var k: Any? = a_.al(0)
return@f46 kiyas("<", veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, getRecipeCost(id, k))
Yok })
}
val prodMiss_f = Fn { a_ -> prodMiss(a_.al(0)) }

fun depoFull(a0_: Any? = Yok): Any? {
var d: Any? = a0_
return (kiyas(">=", ob(d, "storage"), ob(d, "maxStorage")) && !dogru(ob(d, "autoCollect")))
}
val depoFull_f = Fn { a_ -> depoFull(a_.al(0)) }

fun popState(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = ob(ob(GAME, "producers"), id)
return (if ((((!dogru(d) || dogru(ob(d, "upgrading"))) || dogru(ob(d, "autoCollect"))) || !(say(ob(d, "storage")) > 0.0))) "" else (if (kiyas(">=", ob(d, "storage"), ob(d, "maxStorage"))) "full" else "get"))
}
val popState_f = Fn { a_ -> popState(a_.al(0)) }

fun makeState(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = ob(ob(GAME, "producers"), id)
if (((!dogru(d) || dogru(ob(d, "upgrading"))) || dogru(depoFull(d)))) {
return ""
}
if ((say(ob(d, "produceEnd")) > 0.0)) {
return "busy"
}
return (if (dogru(say(ob(prodMiss(id), "length")))) "need" else (if (dogru(prodAuto(d))) "" else "make"))
}
val makeState_f = Fn { a_ -> makeState(a_.al(0)) }

fun popKey(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var s: Any? = a1_
return art(s, (if (es(id, "market")) fmtN(tillNow()) else ob(ob(ob(GAME, "producers"), id), "storage")))
}
val popKey_f = Fn { a_ -> popKey(a_.al(0), a_.al(1)) }

fun makeKey(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var s: Any? = a1_
return art(s, (if (es(s, "need")) ob(prodMiss(id), 0.0) else (if (es(s, "busy")) ("q" + yaz(veya(ob(ob(ob(GAME, "producers"), id), "q")) { 0.0 })) else (if (es(s, "make")) ("n" + yaz(enk(say(batchN()), say(canMake(id))))) else ""))))
}
val makeKey_f = Fn { a_ -> makeKey(a_.al(0), a_.al(1)) }

fun popRing(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = ob(ob(GAME, "producers"), id)
return (if (((dogru(d) && (say(ob(d, "produceEnd")) > 0.0)) && !dogru(ob(d, "upgrading")))) clamp((1.0 - ((say(ob(d, "produceEnd")) - simdi()) / say(veya(ob(d, "produceMs")) { 8000.0 }))), 0.0, 1.0) else 0.0)
}
val popRing_f = Fn { a_ -> popRing(a_.al(0)) }

fun popHTML(a0_: Any? = Yok): Any? = Ekran.cagir("popHTML", a0_)
val popHTML_f = Fn { a_ -> popHTML(a_.al(0)) }

fun makeHTML(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("makeHTML", a0_, a1_)
val makeHTML_f = Fn { a_ -> makeHTML(a_.al(0), a_.al(1)) }

fun popAria(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return veya(ob(nes("till", "Kasayı topla"), s)) { "Ürünleri topla" }
}
val popAria_f = Fn { a_ -> popAria(a_.al(0)) }

fun makeAria(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return ob(nes("make", "Üret", "need", "Malzeme eksik", "busy", "Üretiliyor"), s)
}
val makeAria_f = Fn { a_ -> makeAria(a_.al(0)) }

fun needToast(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var L: Any? = prodMiss(id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f47@{ a_ -> 
var x: Any? = a_.al(0)
return@f47 es(ob(x, "id"), id)
Yok })
toast(("<b>" + yaz(ob(b, "name")) + ": malzeme eksik</b>" + yaz(cm(cm(L, "map", Fn f48@{ a_ -> 
var k: Any? = a_.al(0)
return@f48 ("" + yaz(fmtN((say(getRecipeCost(id, k)) - say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 })))) + " " + yaz(ob(ob(ITEMS_INFO, k), "name")))
Yok }), "join", ", ")) + " lazım" + (if (dogru(cm(L, "some", Fn f49@{ a_ -> 
var k: Any? = a_.al(0)
return@f49 cm(MERCH, "includes", k)
Yok }))) ". Gezgin tüccarda bulunur" else "")))
return Yok
}
val needToast_f = Fn { a_ -> needToast(a_.al(0)) }

fun popTap(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var el: Any? = a1_
if ((dogru(popState(id)) && !dogru(ob(G_World, "placing")))) {
collectTap(id, el)
}
return Yok
}
val popTap_f = Fn { a_ -> popTap(a_.al(0), a_.al(1)) }

fun makeTap(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var s: Any? = makeState(id)
if ((!dogru(s) || dogru(ob(G_World, "placing")))) {
return Yok
}
cm(G_World, "bump", id)
if (es(s, "need")) {
playSystemBeep("error")
return needToast(id)
}
if (es(s, "busy")) {
return addBatch(id)
}
if (es(s, "make")) {
startBatch(id)
playSystemBeep("normal")
}
return Yok
}
val makeTap_f = Fn { a_ -> makeTap(a_.al(0)) }

fun collectTap(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var el: Any? = a1_
var d: Any? = ob(ob(GAME, "producers"), id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f50@{ a_ -> 
var x: Any? = a_.al(0)
return@f50 es(ob(x, "id"), id)
Yok })
var n: Any? = ob(d, "storage")
if (!dogru(n)) {
return Yok
}
collectProduct(id)
cm(G_World, "bump", id)
run {
var i: Any? = 0.0
d51@ while ((say(i) < enk(6.0, say(n)))) {
val i_d51: Any? = i
sonra(Fn f52@{ a_ -> 
return@f52 flyBerry(el, ob(b, "product"))
Yok }, (say(i_d51) * 70.0))
i = say(i) + 1.0
}
}
floatAt(el, ("+" + yaz(n)))
saveGame()
return Yok
}
val collectTap_f = Fn { a_ -> collectTap(a_.al(0), a_.al(1)) }

fun produceTap(a0_: Any? = Yok): Any? {
var id: Any? = a0_
if ((!es(makeState(id), "make"))) {
return Yok
}
startBatch(id)
playSystemBeep("normal")
cm(G_World, "bump", id)
renderBuildings()
return Yok
}
val produceTap_f = Fn { a_ -> produceTap(a_.al(0)) }

fun batchN(): Any? {
return veya(ob(GAME, "batch")) { 5.0 }
}
val batchN_f = Fn { a_ -> batchN() }

fun canMake(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f53@{ a_ -> 
var x: Any? = a_.al(0)
return@f53 es(ob(x, "id"), id)
Yok })
return enkL(Yay(cm(genel("Object.keys", ob(b, "baseRecipe")), "map", Fn f54@{ a_ -> 
var k: Any? = a_.al(0)
return@f54 kotlin.math.floor((say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }) / say(getRecipeCost(id, k))))
Yok })))
}
val canMake_f = Fn { a_ -> canMake(a_.al(0)) }

fun setBatch(a0_: Any? = Yok): Any? {
var n: Any? = a0_
ata(GAME, "batch", n)
playSystemBeep("click")
saveGame()
renderBuildings()
return Yok
}
val setBatch_f = Fn { a_ -> setBatch(a_.al(0)) }

fun startBatch(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = ob(ob(GAME, "producers"), id)
var n: Any? = enb(1.0, enk(say(batchN()), say(canMake(id))))
startProduction(id)
if ((say(ob(d, "produceEnd")) > 0.0)) {
ata(d, "q", (say(n) - 1.0))
}
return Yok
}
val startBatch_f = Fn { a_ -> startBatch(a_.al(0)) }

fun addBatch(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = ob(ob(GAME, "producers"), id)
if ((dogru(prodAuto(d)) || !(say(ob(d, "produceEnd")) > 0.0))) {
return Yok
}
var n: Any? = enkL(batchN(), ((say(QMAX) - 1.0) - say(veya(ob(d, "q")) { 0.0 })), (say(canMake(id)) - say(veya(ob(d, "q")) { 0.0 })))
if ((say(n) <= 0.0)) {
playSystemBeep("error")
return toast((if ((say(veya(ob(d, "q")) { 0.0 }) >= (say(QMAX) - 1.0))) "<b>Sıra dolu</b>En çok 10 üretim sıraya girer" else "<b>Sıraya eklenemedi</b>Malzeme bu kadarına yetiyor"))
}
ata(d, "q", art(veya(ob(d, "q")) { 0.0 }, n))
playSystemBeep("normal")
cm(G_World, "bump", id)
saveGame()
renderBuildings()
return Yok
}
val addBatch_f = Fn { a_ -> addBatch(a_.al(0)) }

fun clearQ(a0_: Any? = Yok): Any? {
var id: Any? = a0_
ata(ob(ob(GAME, "producers"), id), "q", 0.0)
playSystemBeep("click")
saveGame()
renderBuildings()
return Yok
}
val clearQ_f = Fn { a_ -> clearQ(a_.al(0)) }

fun qNext(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = a1_
if (dogru(ob(d, "auto"))) {
return startProduction(id, true)
}
if (!(say(ob(d, "q")) > 0.0)) {
return Yok
}
if (dogru(say(ob(prodMiss(id), "length")))) {
ata(d, "q", 0.0)
return Yok
}
startProduction(id, true)
if ((say(ob(d, "produceEnd")) > 0.0)) {
arttir(d, "q", -1.0, false)
}
return Yok
}
val qNext_f = Fn { a_ -> qNext(a_.al(0), a_.al(1)) }

fun allList(): Any? {
return cm(genel("Object.keys", ob(GAME, "producers")), "filter", Fn f55@{ a_ -> 
var id: Any? = a_.al(0)
return@f55 veya(popState(id)) { es(makeState(id), "make") }
Yok })
}
val allList_f = Fn { a_ -> allList() }

fun allTap(): Any? {
var L: Any? = allList()
cm(L, "forEach", Fn f56@{ a_ -> 
var id: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f56 sonra(Fn f57@{ a_ -> 
if (dogru(popState(id))) {
collectTap(id, veya(cm(G_World, "popEl", id)) { cm(G_document, "getElementById", "allbtn") })
}
if (es(makeState(id), "make")) {
startBatch(id)
cm(G_World, "bump", id)
}
Yok }, (say(i) * 90.0))
Yok })
if (dogru(say(ob(L, "length")))) {
playSystemBeep("coin")
}
return Yok
}
val allTap_f = Fn { a_ -> allTap() }

fun oldTill(a0_: Any? = Yok): Any? {
var l: Any? = (if (a0_ === Yok) ob(ob(GAME, "till"), "l") else a0_)
var s: Any? = 0.0
cm(BUILDINGS_DB, "forEach", Fn f58@{ a_ -> 
var b: Any? = a_.al(0)
var i: Any? = a_.al(1)
var d: Any? = ob(ob(GAME, "producers"), ob(b, "id"))
if (dogru(d)) {
s = art(s, (say(ob(d, "level")) * say(art(i, 1.0))))
}
Yok })
return (((say(marketBase()) * 0.9) * (1.0 + (say(s) * 0.2))) * (1.0 + (0.2 * (say(l) - 1.0))))
}
val oldTill_f = Fn { a_ -> oldTill(a_.al(0)) }

fun tillNow(): Any? {
return kotlin.math.floor(say(ob(ob(GAME, "stall"), "cash")))
}
val tillNow_f = Fn { a_ -> tillNow() }

fun tillCost(): Any? {
var c: Any? = ((say(oldTill()) * 40.0) * say(ob(ob(GAME, "till"), "l")))
var k: Any? = us(10.0, enb(1.0, (kotlin.math.floor(kotlin.math.log10(say(c))) - 1.0)))
return (yuvarla((say(c) / say(k))) * say(k))
}
val tillCost_f = Fn { a_ -> tillCost() }

fun inTutorialG(): Any? {
return (((say(ob(GAME, "guide")) < 4.0) || ((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0))) || (!dogru(ob(GAME, "tutorialStep")) && (say(ob(GAME, "harvestCount")) < 1.0)))
}
val inTutorialG_f = Fn { a_ -> inTutorialG() }

fun tillOn(): Any? {
return !dogru(inTutorialG())
}
val tillOn_f = Fn { a_ -> tillOn() }

fun tillState(): Any? {
var n: Any? = tillNow()
if ((!dogru(tillOn()) || (say(n) <= 0.0))) {
return ""
}
var e: Any? = !dogru(say(ob(stallView(), "length")))
return (if (dogru(e)) "till full" else (if ((say(n) >= (say(marketBase()) * 4.0))) "till" else ""))
}
val tillState_f = Fn { a_ -> tillState() }

fun tillTap(a0_: Any? = Yok): Any? {
var el: Any? = a0_
var n: Any? = tillNow()
var S: Any? = ob(GAME, "stall")
if ((say(n) <= 0.0)) {
return Yok
}
var x: Any? = yuvarla(say(ob(S, "xp")))
ata(S, "cash", 0.0)
ata(S, "xp", 0.0)
addMoney(n)
jobHit("kasa", n)
if ((say(x) > 0.0)) {
addXP(x)
}
playSystemBeep("coin")
cm(G_World, "bump", "market")
coinFly(el, 8.0)
floatAt(el, ("+" + yaz(fmtN(n)) + (if (dogru(x)) (", +" + yaz(fmtN(x)) + " XP") else "")))
saveGame()
renderStall()
return Yok
}
val tillTap_f = Fn { a_ -> tillTap(a_.al(0)) }

fun tillUp(): Any? {
var c: Any? = tillCost()
if ((kiyas(">=", ob(ob(GAME, "till"), "l"), STALL_MAX) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
arttir(ob(GAME, "till"), "l", 1.0, false)
playSystemBeep("high")
cm(G_World, "celebrate", "market")
toast(("<b>Tezgâh Sv. " + yaz(ob(ob(GAME, "till"), "l")) + "</b>Raflar büyüdü, satış hızlandı"))
renderStall()
saveGame()
return Yok
}
val tillUp_f = Fn { a_ -> tillUp() }

fun jobsOn(): Any? {
return ((say(ob(GAME, "fixedQuestIndex")) >= 6.0) && !dogru(busyTutorial()))
}
val jobsOn_f = Fn { a_ -> jobsOn() }

fun ownB(): Any? {
return cm(BUILDINGS_DB, "filter", Fn f59@{ a_ -> 
var b: Any? = a_.al(0)
return@f59 ob(ob(GAME, "producers"), ob(b, "id"))
Yok })
}
val ownB_f = Fn { a_ -> ownB() }

fun jobVal(a0_: Any? = Yok): Any? {
var z: Any? = a0_
return (enbL((say(marketBase()) * 12.0), Yay(cm(ownB(), "map", Fn f60@{ a_ -> 
var b: Any? = a_.al(0)
return@f60 itemValue(ob(b, "product"))
Yok }))) * say(ob(diz(0.9, 2.0, 4.2), z)))
}
val jobVal_f = Fn { a_ -> jobVal(a_.al(0)) }

fun jcount(a0_: Any? = Yok): Any? {
var c: Any? = a0_
return (if (dogru(ob(JC, c))) cm(JC, c) else (if (dogru(cm(c, "startsWith", "s:"))) veya(ob(ob(GAME, "stats"), cm(c, "slice", 2.0))) { 0.0 } else (if (dogru(cm(c, "startsWith", "lv:"))) ob(veya(ob(ob(GAME, "producers"), cm(c, "slice", 3.0))) { nes("level", 0.0) }, "level") else veya(ob(ob(ob(GAME, "jobs"), "jc"), c)) { 0.0 })))
}
val jcount_f = Fn { a_ -> jcount(a_.al(0)) }

fun jobHit(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var n: Any? = (if (a1_ === Yok) 1.0 else a1_)
if (!dogru(ob(GAME, "jobs"))) {
return Yok
}
ata(ob(ob(GAME, "jobs"), "jc"), c, art(veya(ob(ob(ob(GAME, "jobs"), "jc"), c)) { 0.0 }, n))
return Yok
}
val jobHit_f = Fn { a_ -> jobHit(a_.al(0), a_.al(1)) }

fun jobRace(): Any? {
return ve(jobsOn()) { cm(ob(ob(GAME, "jobs"), "L"), "some", Fn f68@{ a_ -> 
var j: Any? = a_.al(0)
return@f68 ve(ve(ve(j) { ob(j, "race") }) { ob(j, "s") }) { !dogru(ob(j, "ok")) }
Yok }) }
}
val jobRace_f = Fn { a_ -> jobRace() }

fun jobProg(a0_: Any? = Yok): Any? {
var j: Any? = a0_
if (dogru(ob(j, "sup"))) {
var h: Any? = 0.0
var t: Any? = 0.0
d69@ for (e69 in anahtarlar(ob(j, "sup"))) {
var k: Any? = e69
h = art(h, enk(say(ob(ob(j, "sup"), k)), say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 })))
t = art(t, ob(ob(j, "sup"), k))
}
return diz(h, t)
}
if (dogru(ob(j, "ok"))) {
return diz(ob(j, "n"), ob(j, "n"))
}
if ((dogru(ob(j, "race")) && !dogru(ob(j, "s")))) {
return diz(0.0, ob(j, "n"))
}
if (es(ob(j, "c"), "seri")) {
return diz(enk(say(ob(j, "n")), say(veya(ob(j, "m")) { 0.0 })), ob(j, "n"))
}
return diz(enb(0.0, enk(say(ob(j, "n")), kotlin.math.floor((say(jcount(ob(j, "c"))) - say(ob(j, "b")))))), ob(j, "n"))
}
val jobProg_f = Fn { a_ -> jobProg(a_.al(0)) }

fun jobDone(a0_: Any? = Yok): Any? {
var j: Any? = a0_
val p70: Any? = jobProg(j)
var a: Any? = sira(p70, 0)
var b: Any? = sira(p70, 1)
return kiyas(">=", a, b)
}
val jobDone_f = Fn { a_ -> jobDone(a_.al(0)) }

fun supText(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return cm(cm(cm(genel("Object.keys", s), "map", Fn f71@{ a_ -> 
var k: Any? = a_.al(0)
return@f71 ("" + yaz(ob(s, k)) + " " + yaz(cm(ob(ob(ITEMS_INFO, k), "name"), "toLocaleLowerCase", "tr-TR")))
Yok }), "join", ", "), "replace", Duzen(", ([^,]*)\$", ""), " ve \$1")
}
val supText_f = Fn { a_ -> supText(a_.al(0)) }

fun pickR(a0_: Any? = Yok): Any? {
var a: Any? = a0_
return ob(a, kotlin.math.floor((rastgele() * say(ob(a, "length")))))
}
val pickR_f = Fn { a_ -> pickR(a_.al(0)) }

fun supJob(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var id: Any? = a0_
var list: Any? = a1_
var sup: Any? = a2_
var who: Any? = Yok
who = cm(list, "filter", Fn f72@{ a_ -> 
var w: Any? = a_.al(0)
return@f72 isMet(ob(w, 0.0))
Yok })
var w: Any? = Yok
w = pickR((if (dogru(say(ob(who, "length")))) who else cm(list, "filter", Fn f73@{ a_ -> 
var q: Any? = a_.al(0)
return@f73 es(ob(q, 0.0), "cemile")
Yok })))
return nes("id", id, "who", ob(w, 0.0), "t", ob(w, 1.0), "d", cm(ob(w, 2.0), "replace", "{x}", supText(sup)), "sup", sup, "val", cm(genel("Object.keys", sup), "reduce", Fn f74@{ a_ -> 
var a: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f74 art(a, (say(ob(sup, k)) * say(itemValue(k))))
Yok }, 0.0))
}
val supJob_f = Fn { a_ -> supJob(a_.al(0), a_.al(1), a_.al(2)) }

fun jobPool(a0_: Any? = Yok): Any? {
var z: Any? = a0_
var L: Any? = diz()
var P: Any? = ownB()
var cells: Any? = ob(GAME, "totalCells")
var lvl: Any? = ob(GAME, "areaLvl")
var met: Any? = Yok
met = Fn f75@{ a_ -> 
var k: Any? = a_.al(0)
var o: Any? = (if (a_.al(1) === Yok) "cemile" else a_.al(1))
return@f75 (if (dogru(isMet(k))) k else o)
Yok }
var add: Any? = Yok
add = Fn f76@{ a_ -> 
var id: Any? = a_.al(0)
var who: Any? = a_.al(1)
var t: Any? = a_.al(2)
var d: Any? = a_.al(3)
var c: Any? = a_.al(4)
var n: Any? = a_.al(5)
var x: Any? = a_.al(6)
return@f76 cm(L, "push", genel("Object.assign", nes("id", id, "who", who, "t", t, "d", cm(d, "replace", "{n}", fmtN(n)), "c", c, "n", n), x))
Yok }
if (es(z, 0.0)) {
if ((say(cells) >= 6.0)) {
cal(add, "yaris", cal(met, "defne"), "Var mısın yarışa?", "60 saniyede elinle {n} tarla hasat et. Toplayıcı karışmaz.", "el", enb(8.0, enk(40.0, yuvarla((say(cells) * 1.2)))), nes("race", 60.0, "k", 1.5))
}
if (((say(cells) >= 6.0) && (bit("|", say(ob(ob(GAME, "helpers"), "toplayici")), 0.0) < 3.0))) {
cal(add, "seri", cal(met, "defne"), "Hiç durmadan", "Hiç durmadan art arda {n} tarla hasat et.", "seri", enb(5.0, enk(20.0, yuvarla((say(cells) * 0.5)))), nes("k", 1.2))
}
cal(add, "elhasat", "cemile", "Kazan kaynıyor", "Kazan boş kaldı. Elinle {n} tarla hasat et.", "el", enb(8.0, enk(60.0, (say(cells) * 2.0))))
d77@ for (e77 in yinele(P)) {
var b: Any? = e77
cm(L, "push", supJob(("ver_" + yaz(ob(b, "product"))), WANT, nes(yaz(ob(b, "product")), (2.0 + enk(8.0, kotlin.math.ceil((say(ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")) * 0.8)))))))
}
d78@ for (e78 in yinele(cats())) {
var it: Any? = e78
if (((simdi() - say(veya(ob(it, "pet")) { 0.0 })) > say(PET_MS))) {
cal(add, "sev", cal(met, "defne"), ("" + yaz(catName(it)) + " seni özledi"), ("" + yaz(catName(it)) + " mırlayana kadar sırtını sev."), "sev", 1.0, nes("go", "kedi", "esc", 1.0))
break@d78
}
}
if (dogru(say(ob(cats(), "length")))) {
cal(add, "oyna", cal(met, "defne"), "Canı sıkılmış", ("" + yaz(catName(ob(cats(), 0.0))) + " evde tek başına. Onunla bir oyun oyna."), "oyna", 1.0, nes("go", "kedi"))
}
cal(add, "rafbos", "cemile", "Kapış kapış", "Bir raftaki malı sonuna kadar sat.", "bos", 1.0, nes("go", "market"))
} else {
if (es(z, 1.0)) {
var h: Any? = hotNow()
var hn: Any? = (if (es(h, "strawberry")) 25.0 else 8.0)
cal(add, "ragbet", cal(met, "riza"), "Köyün dilinde", "Köylünün o an aradığı üründen {n} tane sat.", "rag", hn, nes("go", "market"))
cal(add, "pahali", "cemile", "Malın iyisi", "Pahalı fiyattan {n} ürün sat. Kaliten konuşsun.", "pah", (if (dogru(say(ob(P, "length")))) 12.0 else 30.0), nes("go", "market"))
cal(add, "kasa", cal(met, "riza"), "Kasa dolsun", "Tezgâhın kasasından {n} altın topla.", "kasa", (yuvarla(((say(jobVal(1.0)) * 1.6) / 50.0)) * 50.0), nes("go", "market"))
d79@ for (e79 in yinele(P)) {
var b: Any? = e79
var n: Any? = (enb(4.0, enk(30.0, yuvarla((200000.0 / say(prodMs(ob(b, "id"))))))) * say(ob(b, "output")))
cal(add, ("uret_" + yaz(ob(b, "product"))), pickR(diz("cemile", cal(met, "aylin"))), ("" + yaz(ob(ob(ITEMS_INFO, ob(b, "product")), "name")) + " zamanı"), ("Bütün köy " + yaz(cm(ob(ob(ITEMS_INFO, ob(b, "product")), "name"), "toLocaleLowerCase", "tr-TR")) + " konuşuyor. {n} tane üret."), ("produce_" + yaz(ob(b, "product"))), n, nes("go", ob(b, "id")))
}
if (dogru(countItem("golet"))) {
cal(add, "balik", "nuri", "Rastgele", "Göl bugün cömert. {n} balık tut.", "s:fish", 3.0, nes("go", "golet"))
if ((say(cm(JC, "tur")) < say(ob(cm(FISH, "filter", Fn f80@{ a_ -> 
var f: Any? = a_.al(0)
return@f80 ob(f, "kg")
Yok }), "length")))) {
cal(add, "tur", "nuri", "Yeni bir tür", "Daha önce hiç tutmadığın bir balık yakala.", "tur", 1.0, nes("go", "golet", "k", 1.6))
}
}
if (((say(lvl) >= 3.0) && (!es(seasonIdx(), 3.0)))) {
cal(add, "karga", cal(met, "defne"), "Karga nöbeti", "Kargalar çileklere göz dikti. {n} tanesini kovala.", "s:crows", 4.0)
}
d81@ for (e81 in yinele(genel("Object.keys", KINDS))) {
var k: Any? = e81
if (dogru(kindOpen(k))) {
cal(add, ("tur_" + yaz(k)), "cemile", ("" + yaz(ob(ob(KINDS, k), "name")) + " mevsimi"), ("Özel tohumdan ek ve {n} " + yaz(cm(ob(ob(KINDS, k), "name"), "toLocaleLowerCase", "tr-TR")) + " topla."), ("s:k_" + yaz(k)), (if ((es(k, "altin") || (say(ob(ob(KINDS, k), "kat")) > 2.0))) 2.0 else (if (dogru(ob(ob(KINDS, k), "mel"))) 4.0 else 6.0)), nes("go", "shop", "k", 1.4))
}
}
if ((say(ob(ob(GAME, "obstacles"), "length")) >= 2.0)) {
cal(add, "engel", cal(met, "riza"), "Yolu aç", "Haritada {n} engel kaldır. Altından ne çıkacağı belli olmaz.", "s:obstacles", 2.0)
}
if ((dogru(countItem("mutfak")) && !dogru(dishLock("tatli")))) {
cal(add, "pisir", "cemile", "Yeni bir tat", "Usta Mutfağında {n} porsiyon özel tat pişir.", "pis", 4.0, nes("go", "mutfak", "k", 1.4))
cal(add, "kivam", cal(met, "defne"), "Tam kıvamında", "Usta Mutfağında ibreyi {n} kez tam yeşilde durdur.", "tam", 2.0, nes("go", "mutfak", "k", 1.5))
}
if (dogru(countItem("fidanlik"))) {
cal(add, "melez", cal(met, "nuri"), "Meraklı eller", "Fidanlıkta iki çileği çaprazla, ne çıkacağına bak.", "melez", 1.0, nes("go", "fid", "k", 1.2))
}
cal(add, "ziyaret", "cemile", "Misafir ağırla", "Çiftliğe gelen bir köylünün isteğini karşıla.", "s:visits", 1.0)
if ((say(ob(P, "length")) > 1.0)) {
val p83: Any? = cm(diz(Yay(P)), "sort", Fn f82@{ a_ -> 
return@f82 (rastgele() - 0.5)
Yok })
var a: Any? = sira(p83, 0)
var b: Any? = sira(p83, 1)
cm(L, "push", supJob("iki", WANT, nes(yaz(ob(a, "product")), art(3.0, ob(ob(ob(GAME, "producers"), ob(a, "id")), "level")), yaz(ob(b, "product")), art(3.0, ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")))))
}
} else {
var nb: Any? = Yok
nb = cm(BUILDINGS_DB, "find", Fn f84@{ a_ -> 
var b: Any? = a_.al(0)
return@f84 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
var nr: Any? = ob(RANKS_DB, art(ob(GAME, "rank"), 1.0))
if (((dogru(nb) && kiyas(">=", ob(GAME, "rank"), ob(nb, "rank"))) && (say(ob(GAME, "xp")) >= (say(ob(nb, "xp")) * 0.5)))) {
cal(add, "tesis", cal(met, "riza"), ("Sırada " + yaz(ob(nb, "name"))), ("Temeli birlikte atalım. " + yaz(ob(nb, "name")) + " tesisini kur."), ("lv:" + yaz(ob(nb, "id"))), 1.0, nes("go", "build", "w", 4.0))
}
d85@ for (e85 in yinele(P)) {
var b: Any? = e85
var l: Any? = ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")
var to: Any? = enk(10.0, say(art(l, (if ((say(l) < 3.0)) 3.0 else 2.0))))
if ((say(l) < 10.0)) {
cal(add, ("yuk_" + yaz(ob(b, "id"))), cal(met, "riza"), "Tadilat vakti", ("" + yaz(ob(b, "name")) + " tesisini seviye " + yaz(to) + " yap."), ("lv:" + yaz(ob(b, "id"))), (say(to) - say(l)), nes("go", ob(b, "id")))
}
}
if (kiyas("<=", art(ob(GAME, "totalCells"), 3.0), getMaxLand())) {
cal(add, "arazi", "cemile", "Toprak bereketi", "Çiftliğe {n} yeni arazi kat.", "land", 3.0, nes("go", "shop", "k", (if ((say(cells) < 9.0)) 0.4 else 1.0)))
}
if (((dogru(nr) && (say(ob(GAME, "rank")) < 4.0)) && (say(ob(GAME, "xp")) >= (say(ob(nr, "xp")) * 0.5)))) {
cal(add, "rutbe", cal(met, "aylin"), "Adın duyulsun", ("Köy seni " + yaz(ob(nr, "name")) + " olarak anmak istiyor. Rütbeni yükselt."), "rank", 1.0, nes("w", 3.0))
}
if (kiyas(">=", lvl, TRUCK_LEVEL)) {
cal(add, "kamyon", cal(met, "nuri"), "Şehre mal", "Şehir kamyonunu {n} kez tam dolu gönder.", "s:trucks", 2.0)
}
if ((say(lvl) >= 3.0)) {
cal(add, "sus", cal(met, "defne"), "Güzel bir köşe", "Çiftliğe süs koy, güzelliği {n} puan artır.", "puan", 8.0, nes("go", "decor"))
}
if ((say(heartSum()) < 25.0)) {
cal(add, "kalp", cal(met, "aylin"), "Gönül işi", "Köyden biriyle dostluğunu bir kalp büyüt.", "kalp", 1.0, nes("go", "dost"))
}
if (dogru(cm(SK12, "some", Fn f86@{ a_ -> 
var n: Any? = a_.al(0)
return@f86 ((!es(skState(n), "own")) && kiyas(">=", ob(GAME, "xp"), ob(n, "xp")))
Yok }))) {
cal(add, "beceri", cal(met, "aylin"), "Yeni bir yol", "Bilgi Ağacında yeni bir beceri seç.", "unlock_skill", 1.0, nes("go", "tree"))
}
cal(add, "buyuksat", "cemile", "Pazarın yıldızı", "Tezgâhında {n} ürün sat.", "s:sold", (if ((say(ob(P, "length")) > 2.0)) 200.0 else 120.0), nes("go", "market"))
if ((say(ob(P, "length")) > 1.0)) {
var s: Any? = nes()
cm(cm(cm(diz(Yay(P)), "sort", Fn f87@{ a_ -> 
return@f87 (rastgele() - 0.5)
Yok }), "slice", 0.0, 3.0), "forEach", Fn f88@{ a_ -> 
var b: Any? = a_.al(0)
return@f88 ata(s, ob(b, "product"), (5.0 + (say(ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")) * 2.0)))
Yok })
cm(L, "push", genel("Object.assign", supJob("kermes", FEAST, s), nes("w", 2.0)))
}
}
}
return L
}
val jobPool_f = Fn { a_ -> jobPool(a_.al(0)) }

fun newJob(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var J: Any? = ob(GAME, "jobs")
var busy: Any? = Yok
busy = cm(cm(ob(J, "L"), "filter", Fn f89@{ a_ -> 
var x: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f89 ve(x) { !es(k, i) }
Yok }), "map", Fn f90@{ a_ -> 
var x: Any? = a_.al(0)
return@f90 ob(x, "id")
Yok })
var all: Any? = Yok
all = cm(jobPool(i), "filter", Fn f91@{ a_ -> 
var x: Any? = a_.al(0)
return@f91 !dogru(cm(busy, "includes", ob(x, "id")))
Yok })
var fresh: Any? = Yok
fresh = cm(all, "filter", Fn f92@{ a_ -> 
var x: Any? = a_.al(0)
return@f92 !dogru(cm(ob(J, "old"), "includes", ob(x, "id")))
Yok })
var P: Any? = (if (dogru(say(ob(fresh, "length")))) fresh else all)
var r: Any? = Yok
r = (rastgele() * say(cm(P, "reduce", Fn f93@{ a_ -> 
var a: Any? = a_.al(0)
var x: Any? = a_.al(1)
return@f93 art(a, veya(ob(x, "w")) { 1.0 })
Yok }, 0.0)))
var j: Any? = ob(P, 0.0)
d94@ for (e94 in yinele(P)) {
var x: Any? = e94
r = say(r) - (say(veya(ob(x, "w")) { 1.0 }))
if ((say(r) <= 0.0)) {
j = x
break@d94
}
}
var v: Any? = enb((say(jobVal(i)) * say(veya(ob(j, "k")) { 1.0 })), (say(veya(ob(j, "val")) { 0.0 }) * 1.4))
var m: Any? = (say(v) * (0.9 + (rastgele() * 0.25)))
var c: Any? = us(10.0, enb(0.0, (kotlin.math.floor(kotlin.math.log10(say(m))) - 1.0)))
ata(j, "rw", nes("money", enb(20.0, (yuvarla((say(m) / say(c))) * say(c))), "xp", kotlin.math.ceil(((say(v) * 0.02) + (kotlin.math.sqrt(say(v)) * 2.5)))))
var kd: Any? = cm(genel("Object.keys", KINDS), "filter", kindOpen_f)
if (((dogru(i) && dogru(say(ob(kd, "length")))) && (rastgele() < 0.35))) {
ata(ob(j, "rw"), "kd", diz(pickR(kd), (if (es(i, 2.0)) 6.0 else 3.0)))
}
if ((dogru(ob(j, "c")) && !dogru(ob(j, "race")))) {
ata(j, "b", jcount(ob(j, "c")))
}
sil(j, "val")
sil(j, "w")
sil(j, "k")
ata(ob(J, "L"), i, j)
cm(ob(J, "old"), "push", ob(j, "id"))
if ((say(ob(ob(J, "old"), "length")) > 12.0)) {
cm(ob(J, "old"), "shift")
}
return j
}
val newJob_f = Fn { a_ -> newJob(a_.al(0)) }

fun jobsInit(): Any? {
var J: Any? = ata(GAME, "jobs", genel("Object.assign", nes("L", diz(null, null, null), "st", 0.0, "done", 0.0, "old", diz(), "cd", diz(0.0, 0.0, 0.0), "jc", nes(), "box", null), ob(GAME, "jobs")))
if (!dogru(ob(GAME, "sk"))) {
var back: Any? = 0.0
d95@ for (e95 in yinele(SKILLS_OLD)) {
var s: Any? = e95
run {
var l: Any? = 0.0
d96@ while ((say(l) < enk(say(ob(s, "maxLevel")), say(veya(ob(ob(GAME, "skills"), ob(s, "id"))) { 0.0 })))) {
back = art(back, skillCostOf(s, l))
l = say(l) + 1.0
}
}
}
var tool: Any? = (say(veya(ob(ob(GAME, "inventory"), "tool")) { 0.0 }) * 10.0)
ata(GAME, "sk", nes())
ata(GAME, "skills", nes())
ata(GAME, "money", art(ob(GAME, "money"), art(back, tool)))
if (((say(ob(GAME, "totalCells")) > 5.0) || dogru(back))) {
ata(J, "tell", diz(back, tool))
}
}
sil(ob(GAME, "inventory"), "tool")
d97@ for (e97 in yinele(diz(ob(GAME, "activeQuest")))) {
var q: Any? = e97
if ((dogru(q) && dogru(ob(q, "reward")))) {
sil(ob(q, "reward"), "tool")
}
}
if (dogru(jobsOn())) {
ata(GAME, "activeQuest", null)
}
return Yok
}
val jobsInit_f = Fn { a_ -> jobsInit() }

fun jobTick(): Any? {
var J: Any? = ob(GAME, "jobs")
if ((dogru(ob(J, "tell")) && dogru(isFree()))) {
val p98: Any? = ob(J, "tell")
var b: Any? = sira(p98, 0)
var t: Any? = sira(p98, 1)
ata(J, "tell", 0.0)
saveGame()
showModal("Çiftlikte yenilikler", ("<div class=\"wb\">" + (if (dogru(art(b, t))) ("<div class=\"wb-g\">" + yaz(COIN) + "<b>" + yaz(fmtN(art(b, t))) + "</b><small>Eski beceriler ve aletlerin parası geri verildi</small></div>") else "") + "<div class=\"wb-l\"><div>" + yaz(svgI("scroll")) + "<span><b>Üç iş birden</b><small>Köylüler iş veriyor, 5 işte bir sandık açılıyor</small></span></div><div>" + yaz(svgI("star")) + "<span><b>12 beceri, iki yol</b><small>Bilgi Ağacında yolunu yeniden seç</small></span></div><div>" + yaz(svgI("crate")) + "<span><b>Görev malı ayrılır</b><small>Tezgâh, işe gereken ürüne dokunmaz</small></span></div></div></div>"), diz(nes("text", "Harika", "bg", "#35a04c")))
}
if (!dogru(jobsOn())) {
return Yok
}
var ch: Any? = false
run {
var i: Any? = 0.0
d99@ while ((say(i) < 3.0)) {
run gd99@{
var j: Any? = ob(ob(J, "L"), i)
if (!dogru(j)) {
newJob(i)
ch = true
return@gd99
}
if (dogru(ob(j, "sup"))) {
if ((!dogru(ob(j, "said")) && dogru(jobDone(j)))) {
ata(j, "said", 1.0)
playSystemBeep("normal")
}
return@gd99
}
if (dogru(ob(j, "ok"))) {
return@gd99
}
if ((dogru(cm(ob(j, "c"), "startsWith", "s:k_")) && es(ob(ob(GAME, "seeds"), cm(ob(j, "c"), "slice", 4.0)), Yok))) {
newJob(i)
return@gd99
}
if (dogru(jobDone(j))) {
ata(j, "ok", 1.0)
playSystemBeep("high")
ch = true
if (dogru(ob(j, "race"))) {
toast(("<b>Yetiştin!</b>" + yaz(ob(j, "t")) + " tamam"))
}
} else {
if (((dogru(ob(j, "race")) && dogru(ob(j, "s"))) && (simdi() > say(art(ob(j, "s"), (say(ob(j, "race")) * 1000.0)))))) {
ata(j, "s", 0.0)
playSystemBeep("error")
toast("<b>Süre bitti</b>Hazır olunca yeniden dene")
ch = true
}
}
}
i = say(i) + 1.0
}
}
if (dogru(ch)) {
saveGame()
}
renderQuestLine()
if ((dogru(viewOpen("jobs")) && !dogru(uiPressed))) {
renderJobs()
}
return Yok
}
val jobTick_f = Fn { a_ -> jobTick() }

fun rwText(a0_: Any? = Yok): Any? {
var r: Any? = a0_
return ("+" + yaz(fmtN(ob(r, "money"))) + " altın, +" + yaz(fmtN(ob(r, "xp"))) + " XP" + (if (dogru(ob(r, "kd"))) (", " + yaz(ob(ob(r, "kd"), 1.0)) + " " + yaz(ob(ob(KINDS, ob(ob(r, "kd"), 0.0)), "name")) + " tohumu") else ""))
}
val rwText_f = Fn { a_ -> rwText(a_.al(0)) }

fun claimJob(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var i: Any? = a0_
var el: Any? = a1_
var J: Any? = ob(GAME, "jobs")
var j: Any? = ob(ob(J, "L"), i)
if ((!dogru(j) || !dogru(jobDone(j)))) {
return playSystemBeep("error")
}
if (dogru(ob(j, "sup"))) {
d100@ for (e100 in anahtarlar(ob(j, "sup"))) {
var k: Any? = e100
ata(ob(GAME, "inventory"), k, say(ob(ob(GAME, "inventory"), k)) - (say(ob(ob(j, "sup"), k))))
}
}
addMoney(ob(ob(j, "rw"), "money"))
addXP(ob(ob(j, "rw"), "xp"))
if (dogru(ob(ob(j, "rw"), "kd"))) {
ata(ob(GAME, "seeds"), ob(ob(ob(j, "rw"), "kd"), 0.0), art(ob(ob(GAME, "seeds"), ob(ob(ob(j, "rw"), "kd"), 0.0)), ob(ob(ob(j, "rw"), "kd"), 1.0)))
}
arttir(J, "st", 1.0, false)
arttir(J, "done", 1.0, false)
raceHit("is")
arttir(GAME, "fixedQuestIndex", 1.0, false)
playSystemBeep("coin")
coinFly(el, 8.0)
toast(("<b>" + yaz(ob(j, "t")) + "</b>" + yaz(rwText(ob(j, "rw")))))
ata(ob(J, "cd"), i, 0.0)
newJob(i)
updateUI()
saveGame()
renderJobs()
renderQuestLine()
return Yok
}
val claimJob_f = Fn { a_ -> claimJob(a_.al(0), a_.al(1)) }

fun skipJob(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var J: Any? = ob(GAME, "jobs")
if ((simdi() < say(ob(ob(J, "cd"), i)))) {
return playSystemBeep("error")
}
playSystemBeep("click")
ata(ob(J, "cd"), i, art(simdi(), JCD))
newJob(i)
saveGame()
renderJobs()
renderQuestLine()
return Yok
}
val skipJob_f = Fn { a_ -> skipJob(a_.al(0)) }

fun startRace(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var j: Any? = ob(ob(ob(GAME, "jobs"), "L"), i)
if ((!dogru(j) || !dogru(ob(j, "race")))) {
return Yok
}
ata(j, "s", simdi())
ata(j, "b", jcount(ob(j, "c")))
playSystemBeep("high")
cm(G_World, "closeSheet")
renderQuestLine()
return Yok
}
val startRace_f = Fn { a_ -> startRace(a_.al(0)) }

fun goJob(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var g: Any? = ob(ob(ob(ob(GAME, "jobs"), "L"), i), "go")
if (!dogru(g)) {
return Yok
}
if (es(g, "kedi")) {
var c: Any? = ob(cats(), 0.0)
if (dogru(c)) {
return openCat(ob(c, "id"))
}
return openShop("hayvan")
}
if (es(g, "golet")) {
cm(G_World, "closeSheet")
return openFish()
}
if (es(g, "mutfak")) {
return openChef()
}
if (es(g, "fid")) {
return openFid()
}
if (dogru(cm(diz("shop", "build", "decor"), "includes", g))) {
return openShop(g)
}
if (es(g, "dost")) {
ata(G_World, "focus", null)
return switchView("dost")
}
cm(G_World, "closeSheet")
cm(G_World, "openObj", g)
return Yok
}
val goJob_f = Fn { a_ -> goJob(a_.al(0)) }

fun openBox(): Any? {
var J: Any? = ob(GAME, "jobs")
if (kiyas("<", ob(J, "st"), STAMPS)) {
return playSystemBeep("error")
}
if (!dogru(ob(J, "box"))) {
var m: Any? = (yuvarla(((say(jobVal(2.0)) * 1.2) / 10.0)) * 10.0)
var kd: Any? = cm(genel("Object.keys", KINDS), "filter", kindOpen_f)
var A: Any? = Yok
A = diz(diz("altin", m), Yay(cm(cm(genel("Object.keys", BUFFS), "filter", Fn f101@{ a_ -> 
var k: Any? = a_.al(0)
return@f101 veya(!es(k, "tesis")) { say(ob(ownB(), "length")) }
Yok }), "map", Fn f102@{ a_ -> 
var k: Any? = a_.al(0)
return@f102 diz(k)
Yok })))
if (dogru(say(ob(kd, "length")))) {
cm(A, "push", diz("kd", pickR(kd), 10.0))
}
ata(J, "box", cm(cm(A, "sort", Fn f103@{ a_ -> 
return@f103 (rastgele() - 0.5)
Yok }), "slice", 0.0, 3.0))
saveGame()
}
playSystemBeep("high")
showModal("Sandığı aç", ("<p>Birini seç, senin olsun.</p><div class=\"bx\">" + yaz(cm(cm(ob(J, "box"), "map", Fn f104@{ a_ -> 
var b: Any? = a_.al(0)
var i: Any? = a_.al(1)
var B: Any? = ob(BUFFS, ob(b, 0.0))
return@f104 ("<button onclick=\"takeBox(" + yaz(i) + ")\">" + yaz((if (dogru(B)) svgI(ob(B, 0.0)) else (if (es(ob(b, 0.0), "altin")) COIN else ob(ob(ITEMS_INFO, ob(b, 1.0)), "icon")))) + "<span><b>" + yaz((if (dogru(B)) ob(B, 1.0) else (if (es(ob(b, 0.0), "altin")) (yaz(fmtN(ob(b, 1.0))) + " altın") else ("" + yaz(ob(b, 2.0)) + " " + yaz(ob(ob(KINDS, ob(b, 1.0)), "name")) + " tohumu")))) + "</b><small>" + yaz((if (dogru(B)) ob(B, 2.0) else (if (es(ob(b, 0.0), "altin")) "Hemen kasana girer" else "Köyde zor bulunur"))) + "</small></span></button>")
Yok }), "join", "")) + "</div>"), diz(nes("text", "Sonra seçerim", "bg", "#7d8a83")))
return Yok
}
val openBox_f = Fn { a_ -> openBox() }

fun takeBox(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var J: Any? = ob(GAME, "jobs")
var b: Any? = ob(veya(ob(J, "box")) { diz() }, i)
if ((!dogru(b) || kiyas("<", ob(J, "st"), STAMPS))) {
return Yok
}
cm(cm(G_document, "querySelector", "#modal-btns button"), "click")
if (es(ob(b, 0.0), "altin")) {
addMoney(ob(b, 1.0))
} else {
if (es(ob(b, 0.0), "kd")) {
ata(ob(GAME, "seeds"), ob(b, 1.0), art(ob(ob(GAME, "seeds"), ob(b, 1.0)), ob(b, 2.0)))
} else {
ata(GAME, "buff", genel("Object.assign", nes(), ob(GAME, "buff"), nes(yaz(ob(b, 0.0)), art(enb(simdi(), say(veya(ob(veya(ob(GAME, "buff")) { nes() }, ob(b, 0.0))) { 0.0 })), BUFF_MS))))
}
}
ata(J, "box", null)
ata(J, "st", say(ob(J, "st")) - (say(STAMPS)))
playSystemBeep("coin")
var B: Any? = ob(BUFFS, ob(b, 0.0))
toast(("<b>" + yaz((if (dogru(B)) ob(B, 1.0) else "Sandıktan çıktı")) + "</b>" + yaz((if (dogru(B)) ob(B, 2.0) else (if (es(ob(b, 0.0), "altin")) ("+" + yaz(fmtN(ob(b, 1.0))) + " altın") else ("" + yaz(ob(b, 2.0)) + " " + yaz(ob(ob(KINDS, ob(b, 1.0)), "name")) + " tohumu"))))))
updateUI()
saveGame()
renderJobs()
return Yok
}
val takeBox_f = Fn { a_ -> takeBox(a_.al(0)) }

fun renderJobs(): Any? = Ekran.cagir("renderJobs")
val renderJobs_f = Fn { a_ -> renderJobs() }

fun lineJob(): Any? {
var L: Any? = ob(ob(GAME, "jobs"), "L")
var b: Any? = Yok
b = cm(L, "findIndex", Fn f105@{ a_ -> 
var j: Any? = a_.al(0)
return@f105 ve(ve(ve(j) { ob(j, "race") }) { ob(j, "s") }) { !dogru(ob(j, "ok")) }
Yok })
if ((say(b) >= 0.0)) {
return b
}
b = cm(L, "findIndex", Fn f106@{ a_ -> 
var j: Any? = a_.al(0)
return@f106 ve(j) { jobDone(j) }
Yok })
if ((say(b) >= 0.0)) {
return b
}
if (kiyas(">=", ob(ob(GAME, "jobs"), "st"), STAMPS)) {
return (-1.0)
}
return enb(0.0, say(ob(ob(cm(cm(L, "map", Fn f107@{ a_ -> 
var j: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f107 diz((if (dogru(j)) ((say(ob(jobProg(j), 0.0)) / say(ob(jobProg(j), 1.0))) - (say(i) * 0.01)) else (-1.0)), i)
Yok }), "sort", Fn f108@{ a_ -> 
var x: Any? = a_.al(0)
var y: Any? = a_.al(1)
return@f108 (say(ob(y, 0.0)) - say(ob(x, 0.0)))
Yok }), 0.0), 1.0)))
}
val lineJob_f = Fn { a_ -> lineJob() }

fun jobLine(a0_: Any? = Yok): Any? = Ekran.cagir("jobLine", a0_)
val jobLine_f = Fn { a_ -> jobLine(a_.al(0)) }

fun openJobs(): Any? {
ata(G_World, "focus", null)
switchView("jobs")
return Yok
}
val openJobs_f = Fn { a_ -> openJobs() }

fun needOf(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = 0.0
if ((dogru(ob(GAME, "jobs")) && dogru(jobsOn()))) {
d109@ for (e109 in yinele(ob(ob(GAME, "jobs"), "L"))) {
var j: Any? = e109
if (((dogru(j) && dogru(ob(j, "sup"))) && dogru(ob(ob(j, "sup"), k)))) {
n = art(n, ob(ob(j, "sup"), k))
}
}
}
var q: Any? = ob(GAME, "truck")
var v: Any? = ob(GAME, "visit")
if ((dogru(q) && dogru(ob(q, "on")))) {
d110@ for (e110 in yinele(ob(q, "items"))) {
var i: Any? = e110
if (es(ob(i, "k"), k)) {
n = art(n, (say(ob(i, "n")) - say(ob(i, "have"))))
}
}
}
if (((dogru(v) && dogru(ob(v, "who"))) && es(ob(v, "k"), k))) {
n = art(n, ob(v, "n"))
}
run {
var S: Any? = ob(GAME, "sefer")
var p: Any? = ve(S) { ob(CITY, ob(S, "pin")) }
if ((dogru(p) && dogru(ob(ob(p, "g"), k)))) {
n = art(n, enb(0.0, say(ldLeft(ob(S, "pin"), k))))
}
}
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f111@{ a_ -> 
var b: Any? = a_.al(0)
return@f111 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
if (((((dogru(b) && es(ob(b, "buildItem"), k)) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && (say(ob(GAME, "xp")) >= (say(ob(b, "xp")) * 0.7))) && (say(ob(GAME, "money")) >= (say(ob(b, "cost")) * 0.3)))) {
n = art(n, ob(b, "buildAmt"))
}
return n
}
val needOf_f = Fn { a_ -> needOf(a_.al(0)) }

fun nextGood(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f112@{ a_ -> 
var b: Any? = a_.al(0)
return@f112 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
return (if (((((dogru(b) && es(ob(b, "buildItem"), k)) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && (say(ob(GAME, "xp")) >= (say(ob(b, "xp")) * 0.7))) && (say(ob(GAME, "money")) >= (say(ob(b, "cost")) * 0.3)))) ob(b, "buildAmt") else 0.0)
}
val nextGood_f = Fn { a_ -> nextGood(a_.al(0)) }

fun freeOf(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return enb(0.0, (say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }) - say(needOf(k))))
}
val freeOf_f = Fn { a_ -> freeOf(a_.al(0)) }

fun shelfBack(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var s: Any? = ob(ob(ob(GAME, "stall"), "s"), i)
if ((!dogru(s) || !dogru(ob(s, "n")))) {
return Yok
}
ata(ob(GAME, "inventory"), ob(s, "k"), art(veya(ob(ob(GAME, "inventory"), ob(s, "k"))) { 0.0 }, ob(s, "n")))
ata(s, "n", 0.0)
ata(s, "a", 0.0)
ata(s, "off", 1.0)
playSystemBeep("plop")
updateUI()
saveGame()
renderStall()
return Yok
}
val shelfBack_f = Fn { a_ -> shelfBack(a_.al(0)) }

fun lifeLine(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var act: Any? = a1_
var r: Any? = rastgele()
var L: Any? = ob(LIFE_LINES, id)
if ((((dogru(ob(GAME, "weather")) && dogru(ob(ob(GAME, "weather"), "rain"))) && (!es(seasonIdx(), 3.0))) && (say(r) < 0.3))) {
return "Yağmur berekettir."
}
if ((say(r) < 0.15)) {
return pickR(ob(LIFE_SEA, seasonIdx()))
}
if ((((say(r) < 0.27) && dogru(ob(GAME, "race"))) && es(raceRank(), 1.0))) {
return "Yarışta seni geçen yok, bravo!"
}
return pickR((if (((say(r) < 0.72) && dogru(ob(L, act)))) ob(L, act) else ob(L, "ort")))
}
val lifeLine_f = Fn { a_ -> lifeLine(a_.al(0), a_.al(1)) }
