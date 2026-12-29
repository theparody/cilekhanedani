// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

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
b = cm(BUILDINGS_DB, "find", Fn f112@{ a_ -> 
var x: Any? = a_.al(0)
return@f112 es(ob(x, "id"), id)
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

fun fillBimg(): Any? {
var e: Any? = cm(G_document, "querySelector", "#buildings-list img[data-b]")
if (!dogru(e)) {
ata(fillBimg_f, "on", 0.0)
return Yok
}
val p113: Any? = cm(ob(ob(e, "dataset"), "b"), "split", "|")
var id: Any? = sira(p113, 0)
var k: Any? = sira(p113, 1)
ata(e, "src", ata(BIMG, k, cm(G_World, "buildShot", id)))
cm(e, "removeAttribute", "data-b")
ata(cm(G_document, "getElementById", "buildings-list"), "_h", "")
sonra(fillBimg_f, 16.0)
return Yok
}
val fillBimg_f = Fn { a_ -> fillBimg() }

fun upCard(a0_: Any? = Yok): Any? {
var o: Any? = a0_
return ("<div class=\"fx-up " + (if (dogru(ob(o, "run"))) "run" else "") + " " + (if (dogru(ob(o, "max"))) "max" else "") + "\"><div class=\"fx-uh\">" + yaz(svgI(ob(o, "icon"))) + "<b>" + yaz(ob(o, "title")) + "</b></div><div class=\"fx-lv\">" + yaz(ob(o, "from")) + (if (dogru(ob(o, "max"))) "" else ("<svg viewBox=\"0 0 24 24\"><path d=\"M4 12h14M13 6l6 6-6 6\"/></svg><em>" + yaz(ob(o, "to")) + "</em>")) + "</div>" + yaz(ob(o, "info")) + (if (dogru(ob(o, "run"))) ("<div class=\"fx-wait\"><i><s id=\"fx-upbar\"></s></i><b id=\"fx-uptime\"></b></div>") else (if (dogru(ob(o, "max"))) "<div class=\"fx-full\">En yüksek</div>" else ("<div class=\"fx-need\">" + yaz(ob(o, "need")) + "</div><button class=\"fx-buy\" onclick=\"" + yaz(ob(o, "fn")) + "\" " + (if (dogru(ob(o, "ok"))) "" else "disabled") + "><span>" + yaz(fmtN(ob(o, "cost"))) + yaz(COIN) + "</span><small>" + yaz(ob(o, "time")) + "</small></button>"))) + "</div>")
}
val upCard_f = Fn { a_ -> upCard(a_.al(0)) }

fun factoryHTML(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f114@{ a_ -> 
var x: Any? = a_.al(0)
return@f114 es(ob(x, "id"), id)
Yok })
var d: Any? = ob(ob(GAME, "producers"), id)
var I: Any? = ob(GAME, "inventory")
var ing: Any? = genel("Object.keys", ob(b, "baseRecipe"))
var miss: Any? = Yok
miss = cm(ing, "filter", Fn f115@{ a_ -> 
var k: Any? = a_.al(0)
return@f115 kiyas("<", veya(ob(I, k)) { 0.0 }, getRecipeCost(id, k))
Yok })
var full: Any? = (kiyas(">=", ob(d, "storage"), ob(d, "maxStorage")) && !dogru(ob(d, "autoCollect")))
var busy: Any? = (say(ob(d, "produceEnd")) > 0.0)
var P: Any? = ob(ITEMS_INFO, ob(b, "product"))
var near: Any? = (say(nearBonus(id)) < 1.0)
var L: Any? = ob(d, "level")
var M: Any? = (if ((es(id, "jam_factory") && (say(L) >= 15.0))) 2.0 else 1.0)
var c1: Any? = upDisc(upMoney(b, L))
var ia: Any? = upDisc(((say(ob(ob(b, "upgrade"), "itemAmt")) * say(L)) * say(M)))
var ra: Any? = upDisc(((say(ob(ob(b, "upgrade"), "rawAmt")) * say(L)) * say(M)))
var okI: Any? = kiyas(">=", ob(I, ob(ob(b, "upgrade"), "item")), ia)
var okR: Any? = kiyas(">=", ob(I, ob(ob(b, "upgrade"), "raw")), ra)
var up: Any? = ob(d, "upgrading")
var time: Any? = durT(getUpgradeTime(id, L))
var label: Any? = (if (dogru(up)) "Tadilat sürüyor" else (if (dogru(busy)) "" else (if (dogru(full)) "Depo dolu, önce topla" else (if (dogru(say(ob(miss, "length")))) "Malzeme eksik" else ("" + yaz(fmtN((enb(1.0, enk(say(batchN()), say(canMake(id)))) * say(ob(b, "output"))))) + " tane üret")))))
return ("<div class=\"fx-hero\">" + yaz(bimg(id)) + "<div class=\"fx-badge\"><small>Seviye</small><b>" + yaz(L) + "</b></div><div class=\"fx-near " + (if (dogru(near)) "on" else "") + "\">" + (if (dogru(near)) "Yakın tarlalar: %10 hızlı" else ("Çevrede " + yaz(enk(say(NEAR_NEED), say(cm(G_World, "nearFields", id)))) + "/" + yaz(NEAR_NEED) + " arazi")) + "</div></div>\n                <div class=\"fx-card\"><div class=\"fx-line\"><div class=\"fx-chips\">" + yaz(cm(cm(ing, "map", Fn f116@{ a_ -> 
var k: Any? = a_.al(0)
return@f116 needChip(ob(ob(ITEMS_INFO, k), "icon"), veya(ob(I, k)) { 0.0 }, getRecipeCost(id, k), ob(ob(ITEMS_INFO, k), "name"))
Yok }), "join", "")) + "</div><svg class=\"fx-arrow\" viewBox=\"0 0 24 24\"><path d=\"M4 12h14M13 6l6 6-6 6\"/></svg><div class=\"fx-ring\"><svg viewBox=\"0 0 80 80\"><circle cx=\"40\" cy=\"40\" r=\"35\"/><circle id=\"fx-ring\" cx=\"40\" cy=\"40\" r=\"35\" pathLength=\"100\"/></svg>" + yaz(ob(P, "icon")) + (if ((say(ob(b, "output")) > 1.0)) ("<b>x" + yaz(ob(b, "output")) + "</b>") else "") + "</div></div>\n                " + (if (((!dogru(busy) && !dogru(up)) && dogru(say(ob(miss, "length"))))) ("<p class=\"fx-hint\">" + yaz(cm(cm(miss, "map", Fn f117@{ a_ -> 
var k: Any? = a_.al(0)
return@f117 ("" + yaz(fmtN((say(getRecipeCost(id, k)) - say(veya(ob(I, k)) { 0.0 })))) + " " + yaz(ob(ob(ITEMS_INFO, k), "name")))
Yok }), "join", ", ")) + " eksik." + (if (dogru(cm(miss, "some", Fn f118@{ a_ -> 
var k: Any? = a_.al(0)
return@f118 cm(MERCH, "includes", k)
Yok }))) " Gezgin tüccarda bulunur." else "") + "</p>") else "") + "\n                <button class=\"fx-go " + (if (dogru(busy)) "busy" else "") + "\" onclick=\"produceTap('" + yaz(id) + "')\" " + (if ((((dogru(busy) || dogru(up)) || dogru(full)) || dogru(say(ob(miss, "length"))))) "disabled" else "") + "><s id=\"fx-fill\"></s><span id=\"fx-text\">" + yaz(label) + "</span></button>" + (if ((dogru(up) || dogru(prodAuto(d)))) "" else ("<div class=\"fx-q\">" + (if (dogru(busy)) ("<span>" + (if (dogru(ob(d, "q"))) ("Sırada " + yaz(ob(d, "q")) + " üretim var") else "Sıra boş") + "</span>" + (if (dogru(ob(d, "q"))) ("<button class=\"qx\" onclick=\"clearQ('" + yaz(id) + "')\">Sırayı sil</button>") else "") + "<button class=\"qa\" onclick=\"addBatch('" + yaz(id) + "')\" " + (if (((say(veya(ob(d, "q")) { 0.0 }) >= (say(QMAX) - 1.0)) || kiyas("<=", canMake(id), veya(ob(d, "q")) { 0.0 }))) "disabled" else "") + ">+" + yaz(batchN()) + " ekle</button>") else ("<span>Bir dokunuşta kaç üretim?</span><div class=\"seg\">" + yaz(cm(cm(diz(1.0, 5.0, 10.0), "map", Fn f119@{ a_ -> 
var n: Any? = a_.al(0)
return@f119 ("<button aria-pressed=\"" + yaz(es(batchN(), n)) + "\" onclick=\"setBatch(" + yaz(n) + ")\">" + yaz(n) + "</button>")
Yok }), "join", "")) + "</div>")) + "</div>")) + "</div>\n                <div class=\"fx-card fx-store\"><div class=\"fx-crate " + (if (dogru(ob(d, "storage"))) "has" else "") + "\">" + yaz(ob(P, "icon")) + "</div><div class=\"fx-smid\"><div class=\"fx-sh\"><b>Depo</b><span>" + yaz(ob(d, "storage")) + "/" + yaz(ob(d, "maxStorage")) + "</span></div><i class=\"fx-bar " + (if (dogru(full)) "full" else "") + "\"><s style=\"width:" + yaz(((say(ob(d, "storage")) / say(ob(d, "maxStorage"))) * 100.0)) + "%\"></s></i><small>" + yaz((if (dogru(ob(d, "autoCollect"))) (yaz(ob(ob(ob(STAFF, id), "t"), "name")) + " ürünleri çantana taşıyor") else (if (dogru(full)) "Dolu, üretim bekliyor" else ob(P, "name")))) + "</small></div>" + (if (dogru(ob(d, "autoCollect"))) "" else ("<button class=\"fx-get\" onclick=\"collectTap('" + yaz(id) + "', this)\" " + (if (dogru(ob(d, "storage"))) "" else "disabled") + ">Topla</button>")) + "</div>\n                " + yaz(upCard(nes("icon", "hammer", "title", (if ((say(L) >= 10.0)) "Tesis" else "Geliştir"), "from", ("Sv. " + yaz(L)), "to", ("Sv. " + yaz(art(L, 1.0))), "max", (say(L) >= 10.0), "run", up, "info", ("<div class=\"fx-gain\"><div><small>Üretim</small><b>" + yaz(secT(prodMs(id))) + "</b>" + (if ((say(L) < 10.0)) ("<em>" + yaz(secT(prodMs(id, art(L, 1.0)))) + "</em>") else "") + "</div><div><small>Malzeme</small><b>-%" + yaz(discAt(L)) + "</b>" + (if ((say(L) < 10.0)) ("<em>-%" + yaz(discAt(art(L, 1.0))) + "</em>") else "") + "</div><div><small>Depo</small><b>" + yaz(ob(d, "maxStorage")) + "</b>" + (if ((say(L) < 10.0)) ("<em>" + yaz(enb(say(ob(d, "maxStorage")), say(depoAt(art(L, 1.0))))) + "</em>") else "") + "</div><div><small>Satış</small><b>+%" + yaz(((say(L) - 1.0) * 3.0)) + "</b>" + (if ((say(L) < 10.0)) ("<em>+%" + yaz((say(L) * 3.0)) + "</em>") else "") + "</div></div>" + (if (es(L, 4.0)) "<p class=\"fx-new\">5. seviyede tedarikçi alabilirsin</p>" else (if (es(L, 9.0)) "<p class=\"fx-new\">10. seviyede üretimci alabilirsin</p>" else ""))), "need", art(needChip(ob(ob(ITEMS_INFO, ob(ob(b, "upgrade"), "item")), "icon"), ob(I, ob(ob(b, "upgrade"), "item")), ia, ""), needChip(ob(ob(ITEMS_INFO, ob(ob(b, "upgrade"), "raw")), "icon"), ob(I, ob(ob(b, "upgrade"), "raw")), ra, "")), "cost", c1, "time", time, "ok", ve(ve((!dogru(up) && kiyas(">=", ob(GAME, "money"), c1))) { okI }) { okR }, "fn", ("upTap('" + yaz(id) + "')")))) + "\n                <h3 class=\"fx-h\">Çalışanlar</h3>" + yaz(staffRows(id)) + "<button class=\"fx-move\" onclick=\"World.startMove('" + yaz(id) + "')\">Tesisi taşı</button>")
}
val factoryHTML_f = Fn { a_ -> factoryHTML(a_.al(0)) }

fun upTap(a0_: Any? = Yok): Any? {
var id: Any? = a0_
startUpgrade(id, "level")
renderBuildings()
return Yok
}
val upTap_f = Fn { a_ -> upTap(a_.al(0)) }

fun buildHTML(): Any? {
var L: Any? = Yok
L = cm(BUILDINGS_DB, "filter", Fn f120@{ a_ -> 
var b: Any? = a_.al(0)
return@f120 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
var yapi: Any? = ("<h3>Çiftlik yapıları</h3>" + yaz(grid(diz("mutfak", "fidanlik", "golet", "korkuluk", "sera"))))
if (!dogru(say(ob(L, "length")))) {
return ("<p class=\"empty\">Bütün tesisler kuruldu. Geliştirmek için haritada tesise dokun.</p>" + yaz(yapi))
}
var first: Any? = ob(L, 0.0)
return art(cm(cm(L, "map", Fn f121@{ a_ -> 
var b: Any? = a_.al(0)
var lock: Any? = kiyas("<", ob(GAME, "rank"), ob(b, "rank"))
var have: Any? = (if (dogru(ob(b, "buildItem"))) veya(ob(ob(GAME, "inventory"), ob(b, "buildItem"))) { 0.0 } else 0.0)
var okItem: Any? = (!dogru(ob(b, "buildItem")) || kiyas(">=", have, ob(b, "buildAmt")))
var ok: Any? = ve(((!dogru(lock) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp")))) { okItem }
var P: Any? = ob(ITEMS_INFO, ob(b, "product"))
var req: Any? = Yok
req = Fn f122@{ a_ -> 
var t: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f122 ("<li class=\"" + (if (dogru(k)) "ok" else "") + "\">" + yaz(t) + "</li>")
Yok }
return@f121 ("<div class=\"fx-build " + (if (dogru(lock)) "lock" else "") + " " + (if (es(b, first)) "next" else "") + "\"><div class=\"fx-pic\">" + yaz(bimg(ob(b, "id"))) + "<span>" + yaz(ob(P, "icon")) + "</span></div><div class=\"fx-bi\"><b>" + yaz(ob(b, "name")) + "</b><small>" + yaz(ob(P, "name")) + " üretir</small><ul>" + yaz((if (dogru(ob(b, "rank"))) cal(req, ("Rütbe: " + yaz(ob(ob(RANKS_DB, ob(b, "rank")), "name"))), !dogru(lock)) else "")) + yaz(cal(req, (yaz(fmtN(ob(b, "xp"))) + " XP"), kiyas(">=", ob(GAME, "xp"), ob(b, "xp")))) + yaz((if (dogru(ob(b, "buildItem"))) cal(req, ("" + yaz(ob(ob(ITEMS_INFO, ob(b, "buildItem")), "name")) + " " + yaz(enk(say(have), say(ob(b, "buildAmt")))) + "/" + yaz(ob(b, "buildAmt"))), okItem) else "")) + "</ul></div><button class=\"fx-buy\" onclick=\"World.startBuild('" + yaz(ob(b, "id")) + "')\" " + (if (dogru(ok)) "" else "disabled") + "><span>" + yaz(fmtN(ob(b, "cost"))) + yaz(COIN) + "</span><small>" + (if (dogru(ok)) "Kur" else (if (dogru(lock)) "Kilitli" else (if ((kiyas(">=", ob(GAME, "xp"), ob(b, "xp")) && dogru(okItem))) "Altın yetmiyor" else "Eksik var"))) + "</small></button></div>")
Yok }), "join", ""), yapi)
}
val buildHTML_f = Fn { a_ -> buildHTML() }

fun renderBuildings(): Any? {
if (!dogru(viewOpen("production"))) {
return Yok
}
var id: Any? = ob(G_World, "focus")
setHTML("buildings-list", (if ((dogru(id) && dogru(ob(ob(GAME, "producers"), id)))) factoryHTML(id) else buildHTML()))
fxTick()
if (!dogru(ob(fillBimg_f, "on"))) {
ata(fillBimg_f, "on", 1.0)
sonra(fillBimg_f, 16.0)
}
return Yok
}
val renderBuildings_f = Fn { a_ -> renderBuildings() }

fun fxTick(): Any? {
var id: Any? = ob(G_World, "focus")
var d: Any? = ve(id) { ob(ob(GAME, "producers"), id) }
if ((!dogru(d) || !dogru(viewOpen("production")))) {
return Yok
}
var now: Any? = simdi()
var r: Any? = cm(G_document, "getElementById", "fx-ring")
var f: Any? = cm(G_document, "getElementById", "fx-fill")
var t: Any? = cm(G_document, "getElementById", "fx-text")
if (!dogru(r)) {
return Yok
}
var on: Any? = (say(ob(d, "produceEnd")) > 0.0)
var left: Any? = enb(0.0, (say(ob(d, "produceEnd")) - say(now)))
var p: Any? = (if (dogru(on)) enk(1.0, (1.0 - (say(left) / say(veya(ob(d, "produceMs")) { prodMs(id) })))) else 0.0)
ata(ob(r, "style"), "strokeDashoffset", (100.0 - (say(p) * 100.0)))
ata(ob(f, "style"), "width", (yaz((say(p) * 100.0)) + "%"))
if ((dogru(on) && !dogru(ob(d, "upgrading")))) {
ata(t, "textContent", ((if ((dogru(ob(d, "auto")) && dogru(ob(ob(d, "staff"), "p")))) (yaz(ob(ob(ob(STAFF, id), "p"), "name")) + " üretiyor, ") else "Üretiliyor, ") + yaz(secT(left))))
}
var u: Any? = cm(G_document, "getElementById", "fx-upbar")
if ((dogru(u) && dogru(ob(d, "upgrading")))) {
ata(ob(u, "style"), "width", (yaz(enk(100.0, (100.0 - (((say(ob(d, "upgradeEnd")) - say(now)) / say(ob(d, "upgradeTotal"))) * 100.0)))) + "%"))
ata(cm(G_document, "getElementById", "fx-uptime"), "textContent", durT(enb(0.0, (say(ob(d, "upgradeEnd")) - say(now)))))
}
return Yok
}
val fxTick_f = Fn { a_ -> fxTick() }

fun prodAuto(a0_: Any? = Yok): Any? {
var d: Any? = a0_
return ve(ve(ob(d, "auto")) { ob(d, "staff") }) { ob(ob(d, "staff"), "p") }
}
val prodAuto_f = Fn { a_ -> prodAuto(a_.al(0)) }

fun prodMiss(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f123@{ a_ -> 
var x: Any? = a_.al(0)
return@f123 es(ob(x, "id"), id)
Yok })
return cm(genel("Object.keys", ob(b, "baseRecipe")), "filter", Fn f124@{ a_ -> 
var k: Any? = a_.al(0)
return@f124 kiyas("<", veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, getRecipeCost(id, k))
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

fun popHTML(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return (if (es(id, "market")) ("" + yaz(COIN) + "<b>" + yaz(fmtN(tillNow())) + "</b>") else ("" + yaz(ob(ob(ITEMS_INFO, ob(cm(BUILDINGS_DB, "find", Fn f125@{ a_ -> 
var x: Any? = a_.al(0)
return@f125 es(ob(x, "id"), id)
Yok }), "product")), "icon")) + "<b>" + yaz(ob(ob(ob(GAME, "producers"), id), "storage")) + "</b>"))
}
val popHTML_f = Fn { a_ -> popHTML(a_.al(0)) }

fun makeHTML(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var s: Any? = a1_
return (if (es(s, "need")) (yaz(ob(ob(ITEMS_INFO, ob(prodMiss(id), 0.0)), "icon")) + "<b>!</b>") else (if (es(s, "busy")) (yaz(svgI("factory")) + (if ((say(ob(ob(ob(GAME, "producers"), id), "q")) > 0.0)) ("<b>" + yaz(art(ob(ob(ob(GAME, "producers"), id), "q"), 1.0)) + "</b>") else "")) else ("<svg class=\"mk\" viewBox=\"0 0 24 24\"><path d=\"M8 4.500l12 7.500-12 7.500z\"/></svg>" + (if ((enk(say(batchN()), say(canMake(id))) > 1.0)) ("<b>" + yaz(enk(say(batchN()), say(canMake(id)))) + "</b>") else ""))))
}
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
b = cm(BUILDINGS_DB, "find", Fn f126@{ a_ -> 
var x: Any? = a_.al(0)
return@f126 es(ob(x, "id"), id)
Yok })
toast(("<b>" + yaz(ob(b, "name")) + ": malzeme eksik</b>" + yaz(cm(cm(L, "map", Fn f127@{ a_ -> 
var k: Any? = a_.al(0)
return@f127 ("" + yaz(fmtN((say(getRecipeCost(id, k)) - say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 })))) + " " + yaz(ob(ob(ITEMS_INFO, k), "name")))
Yok }), "join", ", ")) + " lazım" + (if (dogru(cm(L, "some", Fn f128@{ a_ -> 
var k: Any? = a_.al(0)
return@f128 cm(MERCH, "includes", k)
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
b = cm(BUILDINGS_DB, "find", Fn f129@{ a_ -> 
var x: Any? = a_.al(0)
return@f129 es(ob(x, "id"), id)
Yok })
var n: Any? = ob(d, "storage")
if (!dogru(n)) {
return Yok
}
collectProduct(id)
cm(G_World, "bump", id)
run {
var i: Any? = 0.0
d130@ while ((say(i) < enk(6.0, say(n)))) {
val i_d130: Any? = i
sonra(Fn f131@{ a_ -> 
return@f131 flyBerry(el, ob(b, "product"))
Yok }, (say(i_d130) * 70.0))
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
b = cm(BUILDINGS_DB, "find", Fn f132@{ a_ -> 
var x: Any? = a_.al(0)
return@f132 es(ob(x, "id"), id)
Yok })
return enkL(Yay(cm(genel("Object.keys", ob(b, "baseRecipe")), "map", Fn f133@{ a_ -> 
var k: Any? = a_.al(0)
return@f133 kotlin.math.floor((say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }) / say(getRecipeCost(id, k))))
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
return cm(genel("Object.keys", ob(GAME, "producers")), "filter", Fn f134@{ a_ -> 
var id: Any? = a_.al(0)
return@f134 veya(popState(id)) { es(makeState(id), "make") }
Yok })
}
val allList_f = Fn { a_ -> allList() }

fun allTap(): Any? {
var L: Any? = allList()
cm(L, "forEach", Fn f135@{ a_ -> 
var id: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f135 sonra(Fn f136@{ a_ -> 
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
cm(BUILDINGS_DB, "forEach", Fn f137@{ a_ -> 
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
return cm(BUILDINGS_DB, "filter", Fn f138@{ a_ -> 
var b: Any? = a_.al(0)
return@f138 ob(ob(GAME, "producers"), ob(b, "id"))
Yok })
}
val ownB_f = Fn { a_ -> ownB() }

fun jobVal(a0_: Any? = Yok): Any? {
var z: Any? = a0_
return (enbL((say(marketBase()) * 12.0), Yay(cm(ownB(), "map", Fn f139@{ a_ -> 
var b: Any? = a_.al(0)
return@f139 itemValue(ob(b, "product"))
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
return ve(jobsOn()) { cm(ob(ob(GAME, "jobs"), "L"), "some", Fn f147@{ a_ -> 
var j: Any? = a_.al(0)
return@f147 ve(ve(ve(j) { ob(j, "race") }) { ob(j, "s") }) { !dogru(ob(j, "ok")) }
Yok }) }
}
val jobRace_f = Fn { a_ -> jobRace() }

fun jobProg(a0_: Any? = Yok): Any? {
var j: Any? = a0_
if (dogru(ob(j, "sup"))) {
var h: Any? = 0.0
var t: Any? = 0.0
d148@ for (e148 in anahtarlar(ob(j, "sup"))) {
var k: Any? = e148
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
val p149: Any? = jobProg(j)
var a: Any? = sira(p149, 0)
var b: Any? = sira(p149, 1)
return kiyas(">=", a, b)
}
val jobDone_f = Fn { a_ -> jobDone(a_.al(0)) }

fun supText(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return cm(cm(cm(genel("Object.keys", s), "map", Fn f150@{ a_ -> 
var k: Any? = a_.al(0)
return@f150 ("" + yaz(ob(s, k)) + " " + yaz(cm(ob(ob(ITEMS_INFO, k), "name"), "toLocaleLowerCase", "tr-TR")))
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
who = cm(list, "filter", Fn f151@{ a_ -> 
var w: Any? = a_.al(0)
return@f151 isMet(ob(w, 0.0))
Yok })
var w: Any? = Yok
w = pickR((if (dogru(say(ob(who, "length")))) who else cm(list, "filter", Fn f152@{ a_ -> 
var q: Any? = a_.al(0)
return@f152 es(ob(q, 0.0), "cemile")
Yok })))
return nes("id", id, "who", ob(w, 0.0), "t", ob(w, 1.0), "d", cm(ob(w, 2.0), "replace", "{x}", supText(sup)), "sup", sup, "val", cm(genel("Object.keys", sup), "reduce", Fn f153@{ a_ -> 
var a: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f153 art(a, (say(ob(sup, k)) * say(itemValue(k))))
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
met = Fn f154@{ a_ -> 
var k: Any? = a_.al(0)
var o: Any? = (if (a_.al(1) === Yok) "cemile" else a_.al(1))
return@f154 (if (dogru(isMet(k))) k else o)
Yok }
var add: Any? = Yok
add = Fn f155@{ a_ -> 
var id: Any? = a_.al(0)
var who: Any? = a_.al(1)
var t: Any? = a_.al(2)
var d: Any? = a_.al(3)
var c: Any? = a_.al(4)
var n: Any? = a_.al(5)
var x: Any? = a_.al(6)
return@f155 cm(L, "push", genel("Object.assign", nes("id", id, "who", who, "t", t, "d", cm(d, "replace", "{n}", fmtN(n)), "c", c, "n", n), x))
Yok }
if (es(z, 0.0)) {
if ((say(cells) >= 6.0)) {
cal(add, "yaris", cal(met, "defne"), "Var mısın yarışa?", "60 saniyede elinle {n} tarla hasat et. Toplayıcı karışmaz.", "el", enb(8.0, enk(40.0, yuvarla((say(cells) * 1.2)))), nes("race", 60.0, "k", 1.5))
}
if (((say(cells) >= 6.0) && (bit("|", say(ob(ob(GAME, "helpers"), "toplayici")), 0.0) < 3.0))) {
cal(add, "seri", cal(met, "defne"), "Hiç durmadan", "Hiç durmadan art arda {n} tarla hasat et.", "seri", enb(5.0, enk(20.0, yuvarla((say(cells) * 0.5)))), nes("k", 1.2))
}
cal(add, "elhasat", "cemile", "Kazan kaynıyor", "Kazan boş kaldı. Elinle {n} tarla hasat et.", "el", enb(8.0, enk(60.0, (say(cells) * 2.0))))
d156@ for (e156 in yinele(P)) {
var b: Any? = e156
cm(L, "push", supJob(("ver_" + yaz(ob(b, "product"))), WANT, nes(yaz(ob(b, "product")), (2.0 + enk(8.0, kotlin.math.ceil((say(ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")) * 0.8)))))))
}
d157@ for (e157 in yinele(cats())) {
var it: Any? = e157
if (((simdi() - say(veya(ob(it, "pet")) { 0.0 })) > say(PET_MS))) {
cal(add, "sev", cal(met, "defne"), ("" + yaz(catName(it)) + " seni özledi"), ("" + yaz(catName(it)) + " mırlayana kadar sırtını sev."), "sev", 1.0, nes("go", "kedi", "esc", 1.0))
break@d157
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
d158@ for (e158 in yinele(P)) {
var b: Any? = e158
var n: Any? = (enb(4.0, enk(30.0, yuvarla((200000.0 / say(prodMs(ob(b, "id"))))))) * say(ob(b, "output")))
cal(add, ("uret_" + yaz(ob(b, "product"))), pickR(diz("cemile", cal(met, "aylin"))), ("" + yaz(ob(ob(ITEMS_INFO, ob(b, "product")), "name")) + " zamanı"), ("Bütün köy " + yaz(cm(ob(ob(ITEMS_INFO, ob(b, "product")), "name"), "toLocaleLowerCase", "tr-TR")) + " konuşuyor. {n} tane üret."), ("produce_" + yaz(ob(b, "product"))), n, nes("go", ob(b, "id")))
}
if (dogru(countItem("golet"))) {
cal(add, "balik", "nuri", "Rastgele", "Göl bugün cömert. {n} balık tut.", "s:fish", 3.0, nes("go", "golet"))
if ((say(cm(JC, "tur")) < say(ob(cm(FISH, "filter", Fn f159@{ a_ -> 
var f: Any? = a_.al(0)
return@f159 ob(f, "kg")
Yok }), "length")))) {
cal(add, "tur", "nuri", "Yeni bir tür", "Daha önce hiç tutmadığın bir balık yakala.", "tur", 1.0, nes("go", "golet", "k", 1.6))
}
}
if (((say(lvl) >= 3.0) && (!es(seasonIdx(), 3.0)))) {
cal(add, "karga", cal(met, "defne"), "Karga nöbeti", "Kargalar çileklere göz dikti. {n} tanesini kovala.", "s:crows", 4.0)
}
d160@ for (e160 in yinele(genel("Object.keys", KINDS))) {
var k: Any? = e160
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
val p162: Any? = cm(diz(Yay(P)), "sort", Fn f161@{ a_ -> 
return@f161 (rastgele() - 0.5)
Yok })
var a: Any? = sira(p162, 0)
var b: Any? = sira(p162, 1)
cm(L, "push", supJob("iki", WANT, nes(yaz(ob(a, "product")), art(3.0, ob(ob(ob(GAME, "producers"), ob(a, "id")), "level")), yaz(ob(b, "product")), art(3.0, ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")))))
}
} else {
var nb: Any? = Yok
nb = cm(BUILDINGS_DB, "find", Fn f163@{ a_ -> 
var b: Any? = a_.al(0)
return@f163 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
var nr: Any? = ob(RANKS_DB, art(ob(GAME, "rank"), 1.0))
if (((dogru(nb) && kiyas(">=", ob(GAME, "rank"), ob(nb, "rank"))) && (say(ob(GAME, "xp")) >= (say(ob(nb, "xp")) * 0.5)))) {
cal(add, "tesis", cal(met, "riza"), ("Sırada " + yaz(ob(nb, "name"))), ("Temeli birlikte atalım. " + yaz(ob(nb, "name")) + " tesisini kur."), ("lv:" + yaz(ob(nb, "id"))), 1.0, nes("go", "build", "w", 4.0))
}
d164@ for (e164 in yinele(P)) {
var b: Any? = e164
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
if (dogru(cm(SK12, "some", Fn f165@{ a_ -> 
var n: Any? = a_.al(0)
return@f165 ((!es(skState(n), "own")) && kiyas(">=", ob(GAME, "xp"), ob(n, "xp")))
Yok }))) {
cal(add, "beceri", cal(met, "aylin"), "Yeni bir yol", "Bilgi Ağacında yeni bir beceri seç.", "unlock_skill", 1.0, nes("go", "tree"))
}
cal(add, "buyuksat", "cemile", "Pazarın yıldızı", "Tezgâhında {n} ürün sat.", "s:sold", (if ((say(ob(P, "length")) > 2.0)) 200.0 else 120.0), nes("go", "market"))
if ((say(ob(P, "length")) > 1.0)) {
var s: Any? = nes()
cm(cm(cm(diz(Yay(P)), "sort", Fn f166@{ a_ -> 
return@f166 (rastgele() - 0.5)
Yok }), "slice", 0.0, 3.0), "forEach", Fn f167@{ a_ -> 
var b: Any? = a_.al(0)
return@f167 ata(s, ob(b, "product"), (5.0 + (say(ob(ob(ob(GAME, "producers"), ob(b, "id")), "level")) * 2.0)))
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
busy = cm(cm(ob(J, "L"), "filter", Fn f168@{ a_ -> 
var x: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f168 ve(x) { !es(k, i) }
Yok }), "map", Fn f169@{ a_ -> 
var x: Any? = a_.al(0)
return@f169 ob(x, "id")
Yok })
var all: Any? = Yok
all = cm(jobPool(i), "filter", Fn f170@{ a_ -> 
var x: Any? = a_.al(0)
return@f170 !dogru(cm(busy, "includes", ob(x, "id")))
Yok })
var fresh: Any? = Yok
fresh = cm(all, "filter", Fn f171@{ a_ -> 
var x: Any? = a_.al(0)
return@f171 !dogru(cm(ob(J, "old"), "includes", ob(x, "id")))
Yok })
var P: Any? = (if (dogru(say(ob(fresh, "length")))) fresh else all)
var r: Any? = Yok
r = (rastgele() * say(cm(P, "reduce", Fn f172@{ a_ -> 
var a: Any? = a_.al(0)
var x: Any? = a_.al(1)
return@f172 art(a, veya(ob(x, "w")) { 1.0 })
Yok }, 0.0)))
var j: Any? = ob(P, 0.0)
d173@ for (e173 in yinele(P)) {
var x: Any? = e173
r = say(r) - (say(veya(ob(x, "w")) { 1.0 }))
if ((say(r) <= 0.0)) {
j = x
break@d173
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
d174@ for (e174 in yinele(SKILLS_OLD)) {
var s: Any? = e174
run {
var l: Any? = 0.0
d175@ while ((say(l) < enk(say(ob(s, "maxLevel")), say(veya(ob(ob(GAME, "skills"), ob(s, "id"))) { 0.0 })))) {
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
d176@ for (e176 in yinele(diz(ob(GAME, "activeQuest")))) {
var q: Any? = e176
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
val p177: Any? = ob(J, "tell")
var b: Any? = sira(p177, 0)
var t: Any? = sira(p177, 1)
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
d178@ while ((say(i) < 3.0)) {
run gd178@{
var j: Any? = ob(ob(J, "L"), i)
if (!dogru(j)) {
newJob(i)
ch = true
return@gd178
}
if (dogru(ob(j, "sup"))) {
if ((!dogru(ob(j, "said")) && dogru(jobDone(j)))) {
ata(j, "said", 1.0)
playSystemBeep("normal")
}
return@gd178
}
if (dogru(ob(j, "ok"))) {
return@gd178
}
if ((dogru(cm(ob(j, "c"), "startsWith", "s:k_")) && es(ob(ob(GAME, "seeds"), cm(ob(j, "c"), "slice", 4.0)), Yok))) {
newJob(i)
return@gd178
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
