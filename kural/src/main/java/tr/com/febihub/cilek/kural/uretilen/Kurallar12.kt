// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun traitText(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var t: Any? = a0_
var l: Any? = a1_
return cm(ob(ob(TRAIT, t), 2.0), "replace", "{n}", cm(yaz((yuvarla(((say(ob(ob(TRAIT, t), 1.0)) * say(l)) * 10.0)) / 10.0)), "replace", ".", ","))
}
val traitText_f = Fn { a_ -> traitText(a_.al(0), a_.al(1)) }

fun pickTrait(a0_: Any? = Yok): Any? {
var t: Any? = a0_
if ((!dogru(needPick(ob(WK, "k"))) || !dogru(cm(ob(BORN, ob(WK, "k")), "includes", t)))) {
return Yok
}
ata(ob(GAME, "pick"), ob(WK, "k"), t)
playSystemBeep("high")
toast(("<b>" + yaz(workName(ob(WK, "k"))) + ": " + yaz(ob(ob(TRAIT, t), 0.0)) + "</b>" + yaz(traitText(t, workLvl(ob(WK, "k"))))))
saveGame()
renderWorker()
return Yok
}
val pickTrait_f = Fn { a_ -> pickTrait(a_.al(0)) }

fun renderWorker(): Any? {
var k: Any? = ob(WK, "k")
var l: Any? = workLvl(k)
var S: Any? = steps(k)
var n: Any? = veya(ob(ob(GAME, "work"), k)) { 0.0 }
var nx: Any? = ob(S, l)
var card: Any? = Yok
card = Fn f936@{ a_ -> 
var t: Any? = a_.al(0)
var x: Any? = a_.al(1)
return@f936 ("<div class=\"trait\"><b>" + yaz(ob(ob(TRAIT, t), 0.0)) + "</b>" + yaz(traitText(t, l)) + (if ((say(l) < 5.0)) ("<small>Sonraki ustalıkta: " + yaz(traitText(t, art(l, 1.0))) + "</small>") else "") + yaz(veya(x) { "" }) + "</div>")
Yok }
ata(cm(G_document, "getElementById", "sheet-title"), "textContent", workName(k))
setHTML("worker-list", ("<div class=\"wkhead\">" + yaz(workerPic(k)) + "<div><b>" + yaz(ob(MASTER, (say(l) - 1.0))) + "</b><span>" + (if (dogru(ob(HELPERS_DB, k))) "Tarla yardımcısı" else ((yaz(ob(cm(BUILDINGS_DB, "find", Fn f937@{ a_ -> 
var b: Any? = a_.al(0)
return@f937 es(ob(b, "id"), cm(k, "slice", 0.0, (-2.0)))
Yok }), "name")) + ", ") + yaz(ob(ob(ROLE, cm(k, "slice", (-1.0))), "name")))) + "</span><i class=\"cbar\"><s style=\"width:" + yaz((if (dogru(nx)) (((say(n) - say(ob(S, (say(l) - 1.0)))) / (say(nx) - say(ob(S, (say(l) - 1.0))))) * 100.0) else 100.0)) + "%\"></s></i><small>" + (if (dogru(nx)) ("" + yaz(cm(n, "toLocaleString", "tr-TR")) + "/" + yaz(cm(nx, "toLocaleString", "tr-TR")) + " iş, sonra " + yaz(ob(MASTER, l))) else "En yüksek ustalık") + "</small></div></div><h3>Özellikleri</h3>" + yaz(cm(cm(traits(k), "map", Fn f938@{ a_ -> 
var t: Any? = a_.al(0)
return@f938 cal(card, t)
Yok }), "join", "")) + (if (dogru(ob(ob(GAME, "pick"), k))) "" else (if ((say(l) >= 3.0)) ("<h3>Yeni özellik seç</h3>" + yaz(cm(cm(cm(ob(BORN, k), "slice", 1.0), "map", Fn f939@{ a_ -> 
var t: Any? = a_.al(0)
return@f939 cal(card, t, ("<button class=\"buy\" onclick=\"pickTrait('" + yaz(t) + "')\">Bunu öğrensin</button>"))
Yok }), "join", ""))) else "<p class=\"empty\">Kalfa olunca ikinci bir özellik seçeceksin.</p>")) + "<p class=\"wknote\">Çalıştıkça ustalaşır, ustalaştıkça özellikleri güçlenir.</p>"))
return Yok
}
val renderWorker_f = Fn { a_ -> renderWorker() }

fun masterChip(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (dogru(hired(k))) ("<button class=\"mchip " + (if (dogru(needPick(k))) "new" else "") + "\" onclick=\"openWorker('" + yaz(k) + "')\">" + (if (dogru(needPick(k))) "Özellik seç" else ((yaz(ob(MASTER, (say(workLvl(k)) - 1.0))) + ", ") + yaz(ob(ob(TRAIT, ob(ob(BORN, k), 0.0)), 0.0)))) + "</button>") else "")
}
val masterChip_f = Fn { a_ -> masterChip(a_.al(0)) }

fun v14Init(): Any? {
ata(GAME, "work", veya(ob(GAME, "work")) { nes() })
ata(GAME, "pick", veya(ob(GAME, "pick")) { nes() })
return Yok
}
val v14Init_f = Fn { a_ -> v14Init() }

fun v14Tick(): Any? {
catTick()
if ((dogru(cm(ob(cm(G_document, "getElementById", "seed-pop"), "classList"), "contains", "open")) && !dogru(uiPressed))) {
setHTML("seed-pop", seedPop())
}
if (((dogru(ob(CT, "on")) && !dogru(uiPressed)) && (!es(ob(ob(G_document, "activeElement"), "className"), "catname")))) {
renderCat()
}
if ((dogru(viewOpen("worker")) && !dogru(uiPressed))) {
renderWorker()
}
cm(ob(cm(G_document, "getElementById", "btn-crew"), "classList"), "toggle", "note", cm(genel("Object.keys", BORN), "some", needPick_f))
return Yok
}
val v14Tick_f = Fn { a_ -> v14Tick() }

fun wearOpen(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var k: Any? = a1_
var w: Any? = ob(ob(ob(WEAR, c), "l"), k)
return veya(veya(!dogru(ob(w, 1.0))) { cm(ob(GAME, "owned"), "includes", art(c, k)) }) { !!(dogru(ob(w, 2.0)) && dogru(cm(w, 2.0))) }
}
val wearOpen_f = Fn { a_ -> wearOpen(a_.al(0), a_.al(1)) }

fun openWear(): Any? {
ata(G_World, "focus", null)
ata(W, "pv", ata(W, "pick", null))
switchView("wear")
renderWear()
return Yok
}
val openWear_f = Fn { a_ -> openWear() }

fun wearTab(a0_: Any? = Yok): Any? {
var t: Any? = a0_
playSystemBeep("click")
ata(W, "tab", t)
ata(W, "pv", ata(W, "pick", null))
renderWear()
ata(cm(G_document, "getElementById", "sheet-body"), "scrollTop", 0.0)
return Yok
}
val wearTab_f = Fn { a_ -> wearTab(a_.al(0)) }

fun wearTurn(a0_: Any? = Yok): Any? {
var d: Any? = a0_
ata(W, "yaw", (say(art(art(ob(W, "yaw"), d), 8.0)) % 8.0))
renderWear()
return Yok
}
val wearTurn_f = Fn { a_ -> wearTurn(a_.al(0)) }

fun pickWear(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var k: Any? = a1_
playSystemBeep("click")
if (dogru(wearOpen(c, k))) {
ata(ob(GAME, "look"), c, k)
ata(W, "pv", ata(W, "pick", null))
return lookChanged()
}
ata(W, "pv", nes(Yay(ob(GAME, "look")), null, yaz(c), k))
ata(W, "pick", diz(c, k))
renderWear()
return Yok
}
val pickWear_f = Fn { a_ -> pickWear(a_.al(0), a_.al(1)) }

fun dropWear(): Any? {
playSystemBeep("click")
ata(W, "pv", ata(W, "pick", null))
renderWear()
return Yok
}
val dropWear_f = Fn { a_ -> dropWear() }

fun buyWear(): Any? {
if (!dogru(ob(W, "pick"))) {
return Yok
}
val p940: Any? = ob(W, "pick")
var c: Any? = sira(p940, 0)
var k: Any? = sira(p940, 1)
var w: Any? = ob(ob(ob(WEAR, c), "l"), k)
if ((dogru(ob(w, 2.0)) || kiyas("<", ob(GAME, "money"), ob(w, 1.0)))) {
return playSystemBeep("error")
}
addMoney((-say(ob(w, 1.0))))
cm(ob(GAME, "owned"), "push", art(c, k))
ata(ob(GAME, "look"), c, k)
ata(W, "pv", ata(W, "pick", null))
playSystemBeep("coin")
lookChanged()
updateUI()
return Yok
}
val buyWear_f = Fn { a_ -> buyWear() }

fun setColor(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var i: Any? = a1_
ata(ob(GAME, "look"), c, i)
playSystemBeep("click")
lookChanged()
return Yok
}
val setColor_f = Fn { a_ -> setColor(a_.al(0), a_.al(1)) }

fun lookChanged(): Any? {
sil(FACES, "ben")
cm(G_World, "dressFarmer")
renderWear()
mePic()
saveGame()
return Yok
}
val lookChanged_f = Fn { a_ -> lookChanged() }

fun thKey(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var k: Any? = a1_
var L: Any? = ob(GAME, "look")
return cm(diz(c, k, ob(L, "ust"), ob(L, "alt"), ob(L, "sacR"), ob(L, "ten"), (if (es(c, "sac")) "" else ob(L, "sac")), (if (es(c, "kesim")) "" else ob(L, "kesim"))), "join")
}
val thKey_f = Fn { a_ -> thKey(a_.al(0), a_.al(1)) }

fun fillThumbs(): Any? {
var e: Any? = cm(G_document, "querySelector", "#wear-list img[data-k]:not([src])")
if ((!dogru(e) || !dogru(viewOpen("wear")))) {
ata(fillThumbs_f, "on", 0.0)
return Yok
}
val p941: Any? = cm(ob(ob(e, "dataset"), "k"), "split", "|")
var c: Any? = sira(p941, 0)
var k: Any? = sira(p941, 1)
ata(e, "src", ata(TH, thKey(c, k), cm(G_World, "wearShot", c, k)))
sonra(fillThumbs_f, 16.0)
return Yok
}
val fillThumbs_f = Fn { a_ -> fillThumbs() }

fun renderWear(): Any? {
var L: Any? = veya(ob(W, "pv")) { ob(GAME, "look") }
var hex: Any? = Yok
hex = Fn f942@{ a_ -> 
var v: Any? = a_.al(0)
return@f942 ("#" + yaz(cm(cm(v, "toString", 16.0), "padStart", 6.0, "0")))
Yok }
var key: Any? = art(genel("JSON.stringify", L), ob(W, "yaw"))
if ((!es(ob(W, "key"), key))) {
ata(W, "key", key)
ata(W, "img", cm(G_World, "farmerShot", L, (((say(ob(W, "yaw")) * Math.PI) / 4.0) - 0.4)))
}
var tabs: Any? = Yok
tabs = diz(Yay(cm(genel("Object.keys", WEAR), "map", Fn f943@{ a_ -> 
var c: Any? = a_.al(0)
return@f943 diz(c, ob(ob(WEAR, c), "name"))
Yok })), diz("renk", "Renkler"))
var body: Any? = Yok
var foot: Any? = ""
if (es(ob(W, "tab"), "renk")) {
body = (("<div class=\"wcol\">" + yaz(cm(cm(genel("Object.keys", COLORS), "map", Fn f944@{ a_ -> 
var c: Any? = a_.al(0)
return@f944 ("<div><b>" + yaz(ob(ob(COLORS, c), 0.0)) + "</b><div class=\"sw\">" + yaz(cm(cm(ob(ob(COLORS, c), 1.0), "map", Fn f945@{ a_ -> 
var v: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f945 ("<button aria-label=\"" + yaz(ob(ob(COLORS, c), 0.0)) + " " + yaz(art(i, 1.0)) + "\" class=\"" + (if (es(ob(ob(GAME, "look"), c), i)) "on" else "") + "\" style=\"--c:" + yaz(cal(hex, v)) + "\" onclick=\"setColor('" + yaz(c) + "'," + yaz(i) + ")\"></button>")
Yok }), "join", "")) + "</div></div>")
Yok }), "join", ""))) + "</div>")
} else {
var c: Any? = ob(W, "tab")
body = (("<div class=\"wgrid\">" + yaz(cm(cm(genel("Object.keys", ob(ob(WEAR, c), "l")), "map", Fn f946@{ a_ -> 
var k: Any? = a_.al(0)
var w: Any? = ob(ob(ob(WEAR, c), "l"), k)
var op: Any? = wearOpen(c, k)
var on: Any? = es(ob(ob(GAME, "look"), c), k)
var sel: Any? = es(ob(L, c), k)
var src: Any? = ob(TH, thKey(c, k))
return@f946 ("<button class=\"wc " + (if (dogru(sel)) "sel" else "") + "\" aria-pressed=\"" + yaz(sel) + "\" onclick=\"pickWear('" + yaz(c) + "','" + yaz(k) + "')\"><img alt=\"\" data-k=\"" + yaz(c) + "|" + yaz(k) + "\" " + (if (dogru(src)) ("src=\"" + yaz(src) + "\"") else "") + "><b>" + yaz(ob(w, 0.0)) + "</b><small>" + yaz((if (dogru(on)) "Üstünde" else (if (dogru(op)) "Senin" else (if (dogru(ob(w, 2.0))) (yaz(svgI("lock")) + "Kilitli") else art(fmtN(ob(w, 1.0)), COIN))))) + "</small></button>")
Yok }), "join", ""))) + "</div>")
}
if (dogru(ob(W, "pick"))) {
var w: Any? = ob(ob(ob(WEAR, ob(ob(W, "pick"), 0.0)), "l"), ob(ob(W, "pick"), 1.0))
var poor: Any? = (!dogru(ob(w, 2.0)) && kiyas("<", ob(GAME, "money"), ob(w, 1.0)))
foot = ("<div class=\"wfoot\"><div><b>" + yaz(ob(w, 0.0)) + "</b><small>" + (if (dogru(ob(w, 2.0))) (yaz(ob(w, 1.0)) + ", açılır") else (if (dogru(poor)) ("" + yaz(cm((say(ob(w, 1.0)) - say(ob(GAME, "money"))), "toLocaleString", "tr-TR")) + " altın daha gerek") else "Deniyorsun, henüz almadın")) + "</small></div><button class=\"wno\" onclick=\"dropWear()\">Vazgeç</button>" + (if (dogru(ob(w, 2.0))) "" else ("<button class=\"buy\" onclick=\"buyWear()\" " + (if (dogru(poor)) "disabled" else "") + ">Satın al " + yaz(cm(ob(w, 1.0), "toLocaleString", "tr-TR")) + yaz(COIN) + "</button>")) + "</div>")
}
setHTML("wear-list", ("<div class=\"wtop\"><div class=\"wstage\"><button class=\"wt\" onclick=\"wearTurn(-1)\" aria-label=\"Sola çevir\"><svg viewBox=\"0 0 24 24\"><path d=\"M15 5l-7 7 7 7\"/></svg></button><img alt=\"Çiftçin\" src=\"" + yaz(ob(W, "img")) + "\"><button class=\"wt\" onclick=\"wearTurn(1)\" aria-label=\"Sağa çevir\"><svg viewBox=\"0 0 24 24\"><path d=\"M9 5l7 7-7 7\"/></svg></button></div><div class=\"wtabs\"><button onclick=\"openMaker()\">Yüz, vücut</button>" + yaz(cm(cm(tabs, "map", Fn f947@{ a_ -> 
val p948: Any? = a_.al(0)
var t: Any? = sira(p948, 0)
var n: Any? = sira(p948, 1)
return@f947 ("<button class=\"" + (if (es(ob(W, "tab"), t)) "on" else "") + "\" onclick=\"wearTab('" + yaz(t) + "')\">" + yaz(n) + "</button>")
Yok }), "join", "")) + "</div></div><div class=\"wbody\" id=\"wbody\">" + yaz(body) + "</div>" + yaz(foot)))
run {
var w: Any? = cm(G_document, "getElementById", "wbody")
if (dogru(w)) {
if ((dogru(ob(W, "st")) && es(ob(ob(W, "st"), 0.0), ob(W, "tab")))) {
ata(w, "scrollTop", ob(ob(W, "st"), 1.0))
}
ata(w, "onscroll", Fn f949@{ a_ -> 
ata(W, "st", diz(ob(W, "tab"), ob(w, "scrollTop")))
Yok })
}
}
if (!dogru(ob(fillThumbs_f, "on"))) {
ata(fillThumbs_f, "on", 1.0)
sonra(fillThumbs_f, 16.0)
}
return Yok
}
val renderWear_f = Fn { a_ -> renderWear() }

fun v10Init(): Any? {
var old: Any? = nes("plant_all", 150000.0, "harvest_all", 250000.0, "clean_all", 200000.0)
var back: Any? = 0.0
d950@ for (e950 in anahtarlar(old)) {
var k: Any? = e950
if (dogru(ob(ob(GAME, "skills"), k))) {
back = art(back, ob(old, k))
sil(ob(GAME, "skills"), k)
}
}
if (dogru(back)) {
ata(GAME, "money", art(ob(GAME, "money"), back))
sonra(Fn f951@{ a_ -> 
return@f951 toast(("<b>Toplu beceriler kalktı</b>+" + yaz(cm(back, "toLocaleString", "tr-TR")) + " altın geri ödendi"))
Yok }, 4500.0)
}
d952@ for (e952 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e952
var d: Any? = ob(ob(GAME, "producers"), id)
if (!dogru(ob(d, "staff"))) {
ata(d, "staff", nes("t", (if (dogru(ob(d, "autoCollect"))) 1.0 else 0.0), "p", (if ((say(ob(d, "level")) >= 10.0)) 1.0 else 0.0)))
}
}
return Yok
}
val v10Init_f = Fn { a_ -> v10Init() }

fun healQuest(): Any? {
var i: Any? = bit("|", say(ob(GAME, "fixedQuestIndex")), 0.0)
var q: Any? = ob(GAME, "activeQuest")
if (((((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0)) || (say(i) < 1.0)) || (say(i) > 5.0))) {
return Yok
}
var w: Any? = getNextQuest(i)
if (((!dogru(q) || (!es(ob(q, "type"), ob(w, "type")))) || (!es(ob(q, "target"), ob(w, "target"))))) {
ata(GAME, "activeQuest", null)
generateNewQuest()
saveGame()
}
return Yok
}
val healQuest_f = Fn { a_ -> healQuest() }

fun setHTML(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var h: Any? = a1_
var e: Any? = cm(G_document, "getElementById", id)
if ((!es(ob(e, "_h"), h))) {
ata(e, "_h", h)
ata(e, "innerHTML", h)
}
return Yok
}
val setHTML_f = Fn { a_ -> setHTML(a_.al(0), a_.al(1)) }

fun svgI(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return ("<svg class=ic><use href=#i-" + yaz(n) + "></use></svg>")
}
val svgI_f = Fn { a_ -> svgI(a_.al(0)) }

fun thumb(a0_: Any? = Yok): Any? {
var t: Any? = a0_
return ("<img alt=\"\" src=\"" + yaz(veya(ob(SHOTS, t)) { ata(SHOTS, t, cm(G_World, "shot", t)) }) + "\">")
}
val thumb_f = Fn { a_ -> thumb(a_.al(0)) }

fun shopRow(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok): Any? {
var t: Any? = a0_
var title: Any? = a1_
var sub: Any? = a2_
var desc: Any? = a3_
var btn: Any? = a4_
var fn: Any? = a5_
var dis: Any? = a6_
return ("<div class=\"shop-item\">" + yaz(thumb(t)) + "<div><b>" + yaz(title) + "</b><span>" + yaz(sub) + "</span>" + (if (dogru(desc)) ("<small>" + yaz(desc) + "</small>") else "") + "</div><button class=\"buy\" onclick=\"" + yaz(fn) + "\" " + (if (dogru(dis)) "disabled" else "") + ">" + yaz(btn) + "</button></div>")
}
val shopRow_f = Fn { a_ -> shopRow(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6)) }

fun itemRow(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var d: Any? = ob(ITEMS_DB, t)
var bl: Any? = itemBlock(t)
var c: Any? = itemCost(t)
var n: Any? = countItem(t)
return shopRow(t, ob(d, "name"), ("" + (if (dogru(ob(d, "max"))) ("" + yaz(n) + "/" + yaz(ob(d, "max"))) else (yaz(n) + " adet")) + ", güzellik +" + yaz(cm(yaz(ob(d, "puan")), "replace", ".", ","))), ob(d, "desc"), veya(bl) { art(fmtN(c), COIN) }, ("startItem('" + yaz(t) + "')"), veya(bl) { kiyas("<", ob(GAME, "money"), c) })
}
val itemRow_f = Fn { a_ -> itemRow(a_.al(0)) }

fun catImg(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var c: Any? = catKey(it)
return veya(ob(CIMG, c)) { ata(CIMG, c, cm(G_World, "catShot", c)) }
}
val catImg_f = Fn { a_ -> catImg(a_.al(0)) }

fun puanT(a0_: Any? = Yok): Any? {
var p: Any? = a0_
return cm(yaz(p), "replace", ".", ",")
}
val puanT_f = Fn { a_ -> puanT(a_.al(0)) }

fun itemCard(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var d: Any? = ob(ITEMS_DB, t)
var bl: Any? = itemBlock(t)
var c: Any? = itemCost(t)
var n: Any? = countItem(t)
var lock: Any? = ve(bl) { cm(bl, "startsWith", "Seviye") }
var full: Any? = ve(bl) { !dogru(lock) }
var poor: Any? = (!dogru(bl) && kiyas("<", ob(GAME, "money"), c))
return ("<div class=\"pc " + (if (dogru(lock)) "lock" else "") + "\"><div class=\"pc-i\">" + yaz(thumb(t)) + (if (dogru(n)) ("<b class=\"pc-n\">" + (if (dogru(ob(d, "max"))) ((yaz(n) + "/") + yaz(ob(d, "max"))) else ("x" + yaz(n))) + "</b>") else "") + "<span class=\"pc-f\">" + yaz(svgI("flower")) + yaz(puanT(ob(d, "puan"))) + "</span></div><b>" + yaz(ob(d, "name")) + "</b>" + (if (dogru(ob(d, "desc"))) ("<small>" + yaz(ob(d, "desc")) + "</small>") else "") + "<button class=\"pc-b\" onclick=\"startItem('" + yaz(t) + "')\" " + (if ((dogru(bl) || dogru(poor))) "disabled" else "") + ">" + yaz((if (dogru(lock)) art(svgI("lock"), cm(bl, "replace", " gerekli", "")) else (if (dogru(full)) "Hepsi sende" else (if (dogru(c)) art(fmtN(c), COIN) else "Yerleştir")))) + "</button></div>")
}
val itemCard_f = Fn { a_ -> itemCard(a_.al(0)) }

fun grid(a0_: Any? = Yok): Any? {
var L: Any? = a0_
return ("<div class=\"pc-g\">" + yaz(cm(cm(L, "map", itemCard_f), "join", "")) + "</div>")
}
val grid_f = Fn { a_ -> grid(a_.al(0)) }

fun kindCards(): Any? {
return (("<h3>Özel tohumlar</h3><div class=\"pc-g three\">" + yaz(cm(cm(cm(genel("Object.keys", KINDS), "filter", Fn f953@{ a_ -> 
var k: Any? = a_.al(0)
return@f953 veya(!dogru(ob(ob(KINDS, k), "mel"))) { kindOpen(k) }
Yok }), "map", Fn f954@{ a_ -> 
var k: Any? = a_.al(0)
var d: Any? = ob(KINDS, k)
var op: Any? = kindOpen(k)
var n: Any? = (if (es(ob(GAME, "buyMode"), "max")) 1.0 else ob(GAME, "buyMode"))
var c: Any? = (say(kindCost(k)) * say(n))
var s: Any? = ob(SEASONS, ob(d, "mevsim"))
return@f954 ("<div class=\"pc " + (if (dogru(op)) "" else "lock") + "\"><div class=\"pc-i ico\">" + yaz(ob(ob(ITEMS_INFO, k), "icon")) + (if (dogru(ob(ob(GAME, "seeds"), k))) ("<b class=\"pc-n\">" + yaz(ob(ob(GAME, "seeds"), k)) + "</b>") else "") + "</div><b>" + yaz(ob(d, "name")) + "</b><small>" + yaz(sureYaz((8000.0 * say(ob(d, "sure"))))) + ", " + yaz(cm(yaz((yuvarla(((say(ob(d, "deger")) / 1.2) * 10.0)) / 10.0)), "replace", ".", ",")) + " kat değerli. " + yaz(ob(s, "name")) + " çileği.</small><button class=\"pc-b\" onclick=\"buyKind('" + yaz(k) + "')\" " + (if ((!dogru(op) || kiyas("<", ob(GAME, "money"), c))) "disabled" else "") + ">" + (if (dogru(op)) (((if ((say(n) > 1.0)) ("<i>" + yaz(n) + " tane</i>") else "") + yaz(fmtN(c))) + yaz(COIN)) else (yaz(svgI("lock")) + ("<i>" + yaz(kindLock(k)) + "</i>"))) + "</button></div>")
Yok }), "join", ""))) + "</div>")
}
val kindCards_f = Fn { a_ -> kindCards() }

fun fedBar(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var left: Any? = enb(0.0, (say(veya(ob(it, "fed")) { 0.0 }) - simdi()))
var p: Any? = enk(100.0, ((say(left) / (say(FED_MS) * 2.0)) * 100.0))
return ("<i class=\"fed\"><s style=\"width:" + yaz((if (dogru(left)) enb(6.0, say(p)) else 0.0)) + "%\"></s></i><small>" + (if (dogru(left)) (("Tok, " + yaz(dkT(left))) + " kaldı") else "Karnı aç") + "</small>")
}
val fedBar_f = Fn { a_ -> fedBar(a_.al(0)) }

fun feedFrom(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var el: Any? = a1_
var it: Any? = Yok
it = cm(ob(GAME, "items"), "find", Fn f955@{ a_ -> 
var i: Any? = a_.al(0)
return@f955 es(ob(i, "id"), id)
Yok })
if (dogru(it)) {
feedItem(it, el)
renderFarmShop()
}
return Yok
}
val feedFrom_f = Fn { a_ -> feedFrom(a_.al(0), a_.al(1)) }

fun animalHTML(): Any? {
var C: Any? = cats()
var H: Any? = Yok
H = cm(ob(GAME, "items"), "filter", Fn f956@{ a_ -> 
var i: Any? = a_.al(0)
return@f956 es(ob(i, "t"), "kumes")
Yok })
var B: Any? = countItem("kovan")
var fish: Any? = veya(ob(ob(GAME, "inventory"), "balik")) { 0.0 }
var pond: Any? = countItem("golet")
var hungry: Any? = Yok
hungry = say(ob(cm(diz(Yay(C), Yay(H)), "filter", Fn f957@{ a_ -> 
var i: Any? = a_.al(0)
return@f957 !dogru(isFed(i))
Yok }), "length"))
var own: Any? = art((say(ob(C, "length")) + say(ob(H, "length"))), B)
return ("<div class=\"an-top\"><div class=\"an-fish\">" + yaz(svgI("fish")) + "<b>" + yaz(fmtN(fish)) + "</b></div><div><b>" + (if (dogru(own)) (if (dogru(hungry)) ("" + yaz(hungry) + " hayvanın aç") else "Hepsinin keyfi yerinde") else "Henüz hayvanın yok") + "</b><small>" + (if (dogru(pond)) "Balıkla kedileri ve tavukları besle" else (if (dogru(cm(itemBlock("golet"), "startsWith", "Seviye"))) "Balık göleti 4. seviyede açılır" else "Balık için bir gölet kur")) + "</small></div>" + (if (dogru(pond)) "<button class=\"pc-b\" onclick=\"openFish()\">Balık tut</button>" else (if (dogru(itemBlock("golet"))) "" else ("<button class=\"pc-b\" onclick=\"openShop('build')\">Göleti gör</button>"))) + "</div>\n                " + (if (dogru(own)) "<h3>Hayvanların</h3>" else "") + yaz(cm(cm(C, "map", Fn f958@{ a_ -> 
var it: Any? = a_.al(0)
return@f958 ("<button class=\"an-c\" onclick=\"openCat(" + yaz(ob(it, "id")) + ")\"><span class=\"an-i\"><img alt=\"\" src=\"" + yaz(catImg(it)) + "\"></span><span class=\"an-t\"><b>" + yaz(esc(catName(it))) + "</b>" + yaz(heartsHtml(catHeart(it))) + yaz(fedBar(it)) + "</span><span class=\"an-go\">" + (if (dogru(isFed(it))) "Sev" else "Besle") + "</span></button>")
Yok }), "join", "")) + yaz(cm(cm(H, "map", Fn f959@{ a_ -> 
var it: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f959 ("<div class=\"an-c\"><span class=\"an-i\">" + yaz(thumb("kumes")) + "</span><span class=\"an-t\"><b>Tavuklar" + (if ((say(ob(H, "length")) > 1.0)) (" " + yaz(art(i, 1.0))) else "") + "</b><small>" + (if (dogru(ob(it, "hs"))) ("" + yaz(ob(it, "hs")) + " tavuk hazır") else (if (dogru(isFed(it))) ("Yeni tavuk " + yaz(dkT(henLeft(it))) + " sonra") else "Besle, tavuk yetiştirsin")) + "</small>" + yaz(fedBar(it)) + "</span>" + (if (dogru(ob(it, "hs"))) ("<button class=\"an-go get\" onclick=\"henTake(catOf(" + yaz(ob(it, "id")) + "), this)\">Topla " + yaz(ob(it, "hs")) + "</button>") else "") + "<button class=\"an-go\" onclick=\"feedFrom(" + yaz(ob(it, "id")) + ", this)\" " + (if (dogru(fish)) "" else "disabled") + ">" + (if (dogru(fish)) "Besle" else "Balık yok") + "</button></div>")
Yok }), "join", "")) + (if (dogru(B)) ("<div class=\"an-c\"><span class=\"an-i\">" + yaz(thumb("kovan")) + "</span><span class=\"an-t\"><b>" + yaz(B) + " arı kovanı</b><small>Yakındaki hasatlarda %15 ihtimalle fazladan çilek. Beslenmeleri gerekmez.</small></span></div>") else "") + "\n                <h3>Yeni yuva al</h3>" + yaz(grid(diz("kedievi", "kumes", "kovan"))))
}
val animalHTML_f = Fn { a_ -> animalHTML() }

fun helperCard(a0_: Any? = Yok): Any? {
var t: Any? = a0_
var d: Any? = ob(HELPERS_DB, t)
var l: Any? = bit("|", say(ob(ob(GAME, "helpers"), t)), 0.0)
var c: Any? = helperCost(t)
var lk: Any? = kiyas("<", ob(GAME, "areaLvl"), HELPER_LEVEL)
var mx: Any? = kiyas(">=", l, HELPER_MAX)
var on: Any? = helperOn(t)
return ("<div class=\"hc " + (if (dogru(l)) "" else "new") + "\"><span class=\"hc-i\">" + yaz(thumb(t)) + "</span><div class=\"hc-t\"><b>" + yaz(ob(d, "name")) + "</b><em>" + yaz(cm(cm(diz(0.0, 1.0, 2.0, 3.0, 4.0), "map", Fn f960@{ a_ -> 
var i: Any? = a_.al(0)
return@f960 ("<s class=\"" + (if (kiyas("<", i, l)) "on" else "") + "\"></s>")
Yok }), "join", "")) + "</em><small>" + yaz(ob(d, "desc")) + "</small></div><button class=\"pc-b\" onclick=\"hireHelper('" + yaz(t) + "')\" " + (if (((dogru(mx) || dogru(lk)) || kiyas("<", ob(GAME, "money"), c))) "disabled" else "") + ">" + (if (dogru(mx)) "En yüksek" else (if (dogru(lk)) ((yaz(svgI("lock")) + "Seviye ") + yaz(HELPER_LEVEL)) else ("<i>" + (if (dogru(l)) "Hızlandır" else "İşe al") + "</i>" + yaz(fmtN(c)) + yaz(COIN)))) + "</button>" + (if (dogru(l)) ("<div class=\"hc-f\"><label class=\"wk\"><span class=\"switch\"><input type=\"checkbox\" " + (if (dogru(on)) "checked" else "") + " onchange=\"restHelper('" + yaz(t) + "')\"><span class=\"slider\"></span></span>" + (if (dogru(on)) "Çalışıyor" else "Molada") + "</label>" + yaz(masterChip(t)) + "</div>") else "") + "</div>")
}
val helperCard_f = Fn { a_ -> helperCard(a_.al(0)) }

fun decorHTML(): Any? {
var p: Any? = beautyPoints()
var b: Any? = (say(beautyBonus()) * 100.0)
return ("<div class=\"be-top\"><div class=\"be-r\"><svg viewBox=\"0 0 80 80\"><circle cx=\"40\" cy=\"40\" r=\"34\"/><circle class=\"v\" cx=\"40\" cy=\"40\" r=\"34\" pathLength=\"100\" style=\"stroke-dashoffset:" + yaz((100.0 - enk(100.0, say(p)))) + "\"/></svg><b>" + yaz(kotlin.math.floor(say(p))) + "</b></div><div><b>Çiftliğin güzelliği</b><small>" + (if ((say(b) >= 10.0)) "Tam puan! Tezgâhta her şey %10 pahalıya satılıyor." else ("Tezgâhta her şey %" + yaz(cm(cm(b, "toFixed", 1.0), "replace", ".", ",")) + " pahalıya satılıyor. 100 puanda %10 olur.")) + "</small></div></div>" + yaz(paintHTML()) + "<h3>Süsler</h3>" + yaz(grid(cm(genel("Object.keys", ITEMS_DB), "filter", Fn f961@{ a_ -> 
var t: Any? = a_.al(0)
return@f961 ve(es(ob(ob(ITEMS_DB, t), "grup"), "sus")) { veya(!es(t, "kupa")) { ob(GAME, "cups") } }
Yok }))))
}
val decorHTML_f = Fn { a_ -> decorHTML() }

fun renderFarmShop(): Any? {
if (dogru(viewOpen("book"))) {
renderBook()
}
if (dogru(viewOpen("wear"))) {
renderWear()
}
if (dogru(viewOpen("dost"))) {
renderFriends()
}
if (dogru(viewOpen("race"))) {
renderRace()
}
if (dogru(viewOpen("fid"))) {
renderFid()
}
if (dogru(viewOpen("sefer"))) {
renderSefer()
}
if ((dogru(viewOpen("chef")) && !(dogru(ob(CK, "g")) && !dogru(ob(ob(CK, "g"), "done"))))) {
renderChef()
}
if (dogru(viewOpen("jobs"))) {
renderJobs()
}
if (dogru(viewOpen("shop"))) {
setHTML("kind-list", kindCards())
var m: Any? = getMaxLand()
setHTML("land-bar", ("<i class=\"cbar\"><s style=\"width:" + yaz(((say(ob(GAME, "totalCells")) / 100.0) * 100.0)) + "%\"></s><u style=\"width:" + yaz(m) + "%\"></u></i><small>" + (if (kiyas("<", ob(GAME, "totalCells"), m)) ("" + yaz((say(m) - say(ob(GAME, "totalCells")))) + " arazi daha alabilirsin") else (if ((say(m) >= 100.0)) "Bütün araziler senin" else "XP kazandıkça yeni arazi hakkı açılır")) + "</small>"))
}
if (dogru(viewOpen("crew"))) {
setHTML("crew-list", (((yaz(crewBar()) + "<h3>Tarla yardımcıları</h3>") + yaz(cm(cm(genel("Object.keys", HELPERS_DB), "map", helperCard_f), "join", ""))) + yaz(staffShop())))
}
if (dogru(viewOpen("hayvan"))) {
setHTML("animal-list", animalHTML())
}
if (dogru(viewOpen("decor"))) {
setHTML("decor-list", decorHTML())
}
if (dogru(viewOpen("ach"))) {
setHTML("ach-list", cm(cm(ACH_DB, "map", Fn f962@{ a_ -> 
var a: Any? = a_.al(0)
var s: Any? = bit("|", say(ob(ob(GAME, "ach"), ob(a, "id"))), 0.0)
var v: Any? = cm(a, "val")
var done: Any? = (say(s) >= 3.0)
var n: Any? = ob(ob(a, "n"), enk(2.0, say(s)))
return@f962 ("<div class=\"ach " + (if (dogru(done)) "done" else "") + "\"><div class=\"stars\">" + yaz(cm(cm(diz(0.0, 1.0, 2.0), "map", Fn f963@{ a_ -> 
var i: Any? = a_.al(0)
return@f963 ("<svg viewBox=\"0 0 24 24\" class=\"" + (if (kiyas("<", i, s)) "on" else "") + "\"><path d=\"M12 2l3 6.500 7 .800-5.200 4.800 1.500 7-6.300-3.600L5.700 21l1.500-7L2 9.300l7-.800z\"/></svg>")
Yok }), "join", "")) + "</div><div class=\"at\"><b>" + yaz(ob(a, "name")) + "</b><span>" + yaz(cm(ob(a, "txt"), "replace", "{n}", cm(n, "toLocaleString", "tr-TR"))) + "</span><i><s style=\"width:" + yaz((if (dogru(done)) 100.0 else enk(100.0, ((say(v) / say(n)) * 100.0)))) + "%\"></s></i><small>" + (if (dogru(done)) "Tamamlandı" else ("" + yaz(cm(enk(say(v), say(n)), "toLocaleString", "tr-TR")) + "/" + yaz(cm(n, "toLocaleString", "tr-TR")) + ", ödül " + yaz(fmtN(ob(ACH_GOLD, s))) + " altın ve " + yaz(fmtN(ob(ACH_XP, s))) + " XP")) + "</small></div>" + (if (dogru(achReady(a))) ("<button class=\"buy\" onclick=\"claimAch('" + yaz(ob(a, "id")) + "')\">Al</button>") else "") + "</div>")
Yok }), "join", ""))
}
if (dogru(viewOpen("truck"))) {
var q: Any? = ob(GAME, "truck")
setHTML("truck-list", (if ((!dogru(q) || !dogru(ob(q, "on")))) "<p class=\"empty\">Kamyon şu an yolda değil.</p>" else (("<div class=\"beauty\"><b>Büyük sipariş</b>Ödül: " + yaz(cm(ob(q, "reward"), "toLocaleString", "tr-TR")) + " " + yaz(COIN) + " ve " + yaz(cm(ob(q, "xp"), "toLocaleString", "tr-TR")) + " " + yaz(svgI("star")) + "<br><small>Tamamlanmazsa yüklediğin malların %60 değeri ödenir.</small></div>") + yaz(cm(cm(ob(q, "items"), "map", Fn f964@{ a_ -> 
var i: Any? = a_.al(0)
var have: Any? = veya(ob(ob(GAME, "inventory"), ob(i, "k"))) { 0.0 }
var full: Any? = kiyas(">=", ob(i, "have"), ob(i, "n"))
return@f964 ("<div class=\"shop-item\"><span class=\"big\">" + yaz(ob(ob(ITEMS_INFO, ob(i, "k")), "icon")) + "</span><div><b>" + yaz(ob(ob(ITEMS_INFO, ob(i, "k")), "name")) + "</b><span>Yüklenen " + yaz(ob(i, "have")) + "/" + yaz(ob(i, "n")) + "</span><small>Elinde " + yaz(have) + "</small><i class=\"bar\"><s style=\"width:" + yaz(((say(ob(i, "have")) / say(ob(i, "n"))) * 100.0)) + "%\"></s></i></div><button class=\"buy\" onclick=\"truckLoad('" + yaz(ob(i, "k")) + "')\" " + (if ((dogru(full) || !dogru(have))) "disabled" else "") + ">" + (if (dogru(full)) "Tamam" else "Yükle") + "</button></div>")
Yok }), "join", "")))))
}
return Yok
}
val renderFarmShop_f = Fn { a_ -> renderFarmShop() }

fun renderQuestLine(): Any? {
if ((dogru(ob(GAME, "jobs")) && dogru(jobsOn()))) {
return jobLine(cm(G_document, "getElementById", "quest-line"))
}
var q: Any? = ob(GAME, "activeQuest")
var e: Any? = cm(G_document, "getElementById", "quest-line")
var hide: Any? = (!dogru(q) || ((say(ob(GAME, "tutorialStep")) >= 1.0) && (say(ob(GAME, "tutorialStep")) <= 7.0)))
ata(ob(e, "style"), "display", (if (dogru(hide)) "none" else ""))
if (dogru(hide)) {
return Yok
}
var ok: Any? = kiyas(">=", ob(q, "current"), ob(q, "target"))
cm(ob(e, "classList"), "toggle", "ok", ok)
setHTML("quest-line", ("<span>" + yaz(veya(ob(q, "desc")) { ob(q, "text") }) + "</span><b>" + (if (dogru(ok)) (if (dogru(ob(q, "supply"))) "Teslim et" else "Ödülü al") else ("" + yaz(fmtN(ob(q, "current"))) + "/" + yaz(fmtN(ob(q, "target"))))) + "</b><s style=\"width:" + yaz(enk(100.0, ((say(ob(q, "current")) / say(ob(q, "target"))) * 100.0))) + "%\"></s>"))
return Yok
}
val renderQuestLine_f = Fn { a_ -> renderQuestLine() }

fun flyBerry(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var el: Any? = a0_
var kind: Any? = a1_
if ((((say(flying) > 9.0) || dogru(ob(G_document, "hidden"))) || dogru(ob(cal(G_matchMedia, "(prefers-reduced-motion: reduce)"), "matches")))) {
return Yok
}
var to: Any? = bagTo(veya(kind) { "strawberry" })
if (((!dogru(to) || !dogru(el)) || !dogru(ob(el, "getBoundingClientRect")))) {
return Yok
}
var a: Any? = cm(el, "getBoundingClientRect")
var b: Any? = cm(to, "getBoundingClientRect")
if (((((say(ob(a, "left")) < (-60.0)) || kiyas(">", ob(a, "left"), G_innerWidth)) || (say(ob(a, "top")) < 0.0)) || kiyas(">", ob(a, "top"), G_innerHeight))) {
return Yok
}
var f: Any? = cm(G_document, "createElement", "div")
ata(f, "className", "fly")
ata(f, "innerHTML", (if (dogru(kind)) ob(ob(ITEMS_INFO, kind), "icon") else svgI("strawberry")))
cm(ob(G_document, "body"), "appendChild", f)
flying = say(flying) + 1.0
var x0: Any? = art(ob(a, "left"), 12.0)
var y0: Any? = ob(a, "top")
var x1: Any? = (say(art(ob(b, "left"), (say(ob(b, "width")) / 2.0))) - 12.0)
var y1: Any? = (say(art(ob(b, "top"), (say(ob(b, "height")) / 2.0))) - 12.0)
var an: Any? = cm(f, "animate", diz(nes("transform", ("translate(" + yaz(x0) + "px," + yaz(y0) + "px) scale(1.2)")), nes("transform", ("translate(" + yaz(((say(art(x0, x1)) / 2.0) + 40.0)) + "px," + yaz((enk(say(y0), say(y1)) + (kotlin.math.abs((say(y0) - say(y1))) * 0.35))) + "px) scale(1.35)"), "offset", 0.5), nes("transform", ("translate(" + yaz(x1) + "px," + yaz(y1) + "px) scale(.7)"))), nes("duration", 620.0, "easing", "ease-in"))
ata(an, "onfinish", Fn f965@{ a_ -> 
cm(f, "remove")
flying = say(flying) + -1.0
cm(ob(to, "classList"), "remove", "hit")
ob(to, "offsetWidth")
cm(ob(to, "classList"), "add", "hit")
Yok })
return Yok
}
val flyBerry_f = Fn { a_ -> flyBerry(a_.al(0), a_.al(1)) }

fun extrasInit(): Any? {
ata(GAME, "stats", genel("Object.assign", nes("orders", 0.0, "trucks", 0.0, "obstacles", 0.0, "seasons", 0.0), ob(GAME, "stats")))
ata(GAME, "helpers", veya(ob(GAME, "helpers")) { nes() })
ata(GAME, "rest", veya(ob(GAME, "rest")) { nes() })
ata(GAME, "ach", veya(ob(GAME, "ach")) { nes() })
ata(GAME, "items", veya(ob(GAME, "items")) { diz() })
cm(ob(GAME, "items"), "forEach", Fn f966@{ a_ -> 
var i: Any? = a_.al(0)
if (es(ob(i, "t"), "kulube")) {
ata(i, "t", "kedievi")
}
Yok })
var cows: Any? = Yok
cows = say(ob(cm(ob(GAME, "items"), "filter", Fn f967@{ a_ -> 
var i: Any? = a_.al(0)
return@f967 es(ob(i, "t"), "inek")
Yok }), "length"))
if (dogru(cows)) {
var back: Any? = 0.0
run {
var i: Any? = 0.0
d968@ while (kiyas("<", i, cows)) {
back = art(back, (yuvarla(((15000.0 * us(1.8, say(i))) / 10.0)) * 10.0))
i = say(i) + 1.0
}
}
ata(GAME, "items", cm(ob(GAME, "items"), "filter", Fn f969@{ a_ -> 
var i: Any? = a_.al(0)
return@f969 !es(ob(i, "t"), "inek")
Yok }))
ata(GAME, "money", art(ob(GAME, "money"), back))
sonra(Fn f970@{ a_ -> 
return@f970 toast(("<b>İnekler emekli oldu</b>+" + yaz(cm(back, "toLocaleString", "tr-TR")) + " altın geri ödendi"))
Yok }, 4000.0)
}
if (!dogru(ob(GAME, "yearStart"))) {
ata(GAME, "yearStart", simdi())
}
if (es(ob(GAME, "seasonSeen"), Yok)) {
ata(GAME, "seasonSeen", seasonIdx())
}
return Yok
}
val extrasInit_f = Fn { a_ -> extrasInit() }

fun extrasTick(): Any? {
healQuest()
notifyTick()
seasonTick()
v8Tick()
v9Tick()
v14Tick()
v23Tick()
truckTick()
weatherTick()
var r: Any? = cm(ACH_DB, "some", achReady_f)
run {
var a: Any? = raceNote()
var c: Any? = (!!dogru(ob(GAME, "sefer")) && !!dogru(seferReady()))
cm(ob(cm(G_document, "getElementById", "tab-race"), "classList"), "toggle", "note", a)
cm(ob(cm(G_document, "getElementById", "btn-sefer"), "classList"), "toggle", "note", c)
cm(ob(cm(G_document, "getElementById", "btn-sefer"), "classList"), "toggle", "new", !dogru(seferOpen()))
cm(ob(cm(G_document, "getElementById", "btn-book"), "classList"), "toggle", "note", cm(genel("Object.keys", BOOK_SETS), "some", Fn f971@{ a_ -> 
var k: Any? = a_.al(0)
return@f971 (!dogru(ob(ob(ob(GAME, "book"), "got"), k)) && kiyas(">=", cm(ob(BOOK_SETS, k), "have"), cm(ob(BOOK_SETS, k), "all")))
Yok }))
}
cm(ob(cm(G_document, "getElementById", "btn-koy"), "classList"), "toggle", "note", raceNote())
cm(ob(cm(G_document, "getElementById", "btn-ach"), "classList"), "toggle", "note", r)
if ((((((dogru(viewOpen("truck")) || dogru(viewOpen("shop"))) || dogru(viewOpen("crew"))) || dogru(viewOpen("decor"))) || dogru(viewOpen("hayvan"))) || dogru(viewOpen("ach")))) {
if (!dogru(uiPressed)) {
renderFarmShop()
}
}
var today: Any? = dayKey(Tarih())
if ((((dogru(ob(GAME, "daily")) && dogru(ob(ob(GAME, "daily"), "d"))) && (!es(ob(ob(GAME, "daily"), "d"), today))) && !dogru(ob(extrasTick_f, "asked")))) {
ata(extrasTick_f, "asked", today)
checkDaily()
}
return Yok
}
val extrasTick_f = Fn { a_ -> extrasTick() }

fun obstacleCost(a0_: Any? = Yok): Any? {
var o: Any? = a0_
return (if (es(ob(o, "t"), "hazine")) 0.0 else enb(5.0, (yuvarla(((say(marketBase()) * say(ob(ob(OBSTACLES_DB, ob(o, "t")), "fiyat"))) / 5.0)) * 5.0)))
}
val obstacleCost_f = Fn { a_ -> obstacleCost(a_.al(0)) }

fun obstacleBusy(): Any? {
return say(ob(cm(ob(GAME, "obstacles"), "filter", Fn f972@{ a_ -> 
var o: Any? = a_.al(0)
return@f972 ob(o, "end")
Yok }), "length"))
}
val obstacleBusy_f = Fn { a_ -> obstacleBusy() }

fun clearObstacle(): Any? {
var o: Any? = ob(G_World, "obSel")
if ((!dogru(o) || dogru(ob(o, "end")))) {
return Yok
}
var c: Any? = obstacleCost(o)
if ((kiyas("<", ob(GAME, "money"), c) || kiyas(">=", obstacleBusy(), OBSTACLE_WORKERS))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
ata(o, "ms", digMs(o))
ata(o, "end", art(simdi(), ob(o, "ms")))
ata(o, "paid", c)
playSystemBeep("normal")
cm(G_World, "closeOb")
saveGame()
return Yok
}
val clearObstacle_f = Fn { a_ -> clearObstacle() }

fun obstacleTick(): Any? {
var now: Any? = simdi()
var changed: Any? = false
d973@ for (e973 in yinele(ob(GAME, "obstacles"))) {
var o: Any? = e973
if (dogru(ob(o, "end"))) {
sil(o, "end")
ata(o, "hp", 1.0)
}
}
if (!dogru(ob(GAME, "obsNext"))) {
ata(GAME, "obsNext", art(now, OBSTACLE_RESPAWN))
}
run {
var i: Any? = 0.0
d974@ while ((kiyas("<", i, OBSTACLE_LIMIT) && kiyas(">=", now, ob(GAME, "obsNext")))) {
val i_d974: Any? = i
ata(GAME, "obsNext", art(ob(GAME, "obsNext"), OBSTACLE_RESPAWN))
if ((say(ob(cm(ob(GAME, "obstacles"), "filter", Fn f975@{ a_ -> 
var o: Any? = a_.al(0)
return@f975 !es(ob(o, "t"), "hazine")
Yok }), "length")) < say(OBSTACLE_LIMIT))) {
cm(G_World, "addOb", ob(diz("cali", "cali", "tas", "tas", "kutuk", "kalas", "agac"), kotlin.math.floor((rastgele() * 7.0))))
changed = true
}
i = say(i) + 1.0
}
}
if (kiyas(">=", now, ob(GAME, "obsNext"))) {
ata(GAME, "obsNext", art(now, OBSTACLE_RESPAWN))
}
if (dogru(changed)) {
updateUI()
saveGame()
}
return Yok
}
val obstacleTick_f = Fn { a_ -> obstacleTick() }

fun sureYaz(a0_: Any? = Yok): Any? {
var ms: Any? = a0_
var s: Any? = enb(0.0, kotlin.math.ceil((say(ms) / 1000.0)))
return (if ((say(s) < 60.0)) (yaz(s) + " sn") else ((yaz(kotlin.math.floor((say(s) / 60.0))) + " dk") + (if (dogru((say(s) % 60.0))) ((" " + yaz((say(s) % 60.0))) + " sn") else "")))
}
val sureYaz_f = Fn { a_ -> sureYaz(a_.al(0)) }

fun renderObBar(a0_: Any? = Yok): Any? {
var o: Any? = a0_
var d: Any? = ob(OBSTACLES_DB, ob(o, "t"))
var c: Any? = obstacleCost(o)
var busy: Any? = obstacleBusy()
var full: Any? = kiyas(">=", busy, OBSTACLE_WORKERS)
var msg: Any? = cm(G_document, "getElementById", "ob-msg")
var btn: Any? = cm(G_document, "getElementById", "ob-clear")
var m: Any? = (("<b>" + yaz(ob(d, "name")) + "</b><br>") + (if (dogru(ob(o, "end"))) ("Kaldırılıyor, " + yaz(sureYaz((say(ob(o, "end")) - simdi()))) + " kaldı") else ("Süre " + yaz(sureYaz(digMs(o))) + ", ödül " + yaz(ob(d, "xp")) + " XP<br><small>" + (if (dogru(full)) "İki işçi de meşgul, birinin bitmesini bekle" else ("Boşta işçi: " + yaz((say(OBSTACLE_WORKERS) - say(busy))) + "/" + yaz(OBSTACLE_WORKERS))) + "</small>")))
if ((!es(ob(msg, "innerHTML"), m))) {
ata(msg, "innerHTML", m)
}
ata(ob(btn, "style"), "display", (if (dogru(ob(o, "end"))) "none" else ""))
ata(btn, "disabled", veya(full) { kiyas("<", ob(GAME, "money"), c) })
var t: Any? = (if (es(ob(o, "t"), "hazine")) "Kaz" else ("Kaldır " + yaz(fmtN(c)) + yaz(COIN)))
if ((!es(ob(ob(btn, "dataset"), "t"), t))) {
ata(ob(btn, "dataset"), "t", t)
ata(btn, "innerHTML", t)
}
return Yok
}
val renderObBar_f = Fn { a_ -> renderObBar(a_.al(0)) }

fun showWorldTips(a0_: Any? = Yok): Any? {
var full: Any? = a0_
sonra(Fn f976@{ a_ -> 
if (!dogru(full)) {
cm(cm(G_document, "querySelectorAll", "#modal-msg .tips li"), "forEach", Fn f977@{ a_ -> 
var li: Any? = a_.al(0)
var b: Any? = cm(li, "querySelector", "b")
if ((dogru(b) && dogru(cm(diz("Köylüler", "Kargalar", "Mevsimler", "Kamyon"), "includes", ob(b, "textContent"))))) {
cm(li, "remove")
}
Yok })
}
Yok }, 0.0)
ata(ob(GAME, "flags"), "tips3d", true)
cm(G_World, "closeSheet")
cm(G_World, "overview")
showModal("Çiftliğini Tanı", ("<ul class=\"tips\">\n                <li><b>Pazar</b>: tezgâhın burada. Raflara ürün koy, köylüler alsın.</li>\n                <li><b>Alttaki düğmeler</b>: malzeme, tesis, ekip, hayvan ve süs. Yeni şeyler seviye atladıkça açılır.</li>\n                <li><b>Köylüler</b>: yoldan gelip bir şey isterler. Dost oldukça hikâyeyi öğrenirsin. Hepsiyle dost olunca Büyük Şenlik yapılır.</li>\n                <li><b>Kargalar</b> olgun çileği yer, dokunup kovala. <b>Gölette</b> tuttuğun balıkla kedileri ve tavukları besle.</li>\n                <li><b>Mevsimler</b>: 12 dakikada bir değişir. Üstteki mevsime dokunup etkilerini gör.</li>\n                <li><b>Kamyon</b>: seviye 6'dan sonra gelir, büyük siparişi süresinde yükle.</li>\n                <li><b>Düzenle</b>: arazileri ve yapıları sürükleyerek taşı, çevir, geri al.</li>\n                <li><b>Seviye</b>: XP kazandıkça orman açılır, arazin genişler.</li>\n                <li><b>Taş, ağaç, kütük ve kalaslar</b> yer kaplar. Dokun, çiftçin gidip kaldırsın. Dokundukça hızlanır.</li>\n                <li><b>Bilgi Ağacı</b>: beceriler. <b>Çiftlik Evi</b>: ayarlar. <b>Köy</b>: dostların ve defterin.</li>\n                <li><b>Tüccar Durağı</b>: tüccar arabasıyla yoldan buraya gelir.</li>\n                <li>Kaydırarak gez, iki parmakla yaklaş ve döndür. Tarlaya basılı tutup sürükleyerek art arda ek, topla, temizle.</li>\n                <li><b>Çiftçin</b> haritada gezer. Boş yere dokun, oraya yürür. Ona dokunup kıyafetini değiştir.</li></ul>"), diz(nes("text", "Tamam", "bg", "#4caf50")))
return Yok
}
val showWorldTips_f = Fn { a_ -> showWorldTips(a_.al(0)) }

fun showAbout(): Any? {
playSystemBeep("click")
var content: Any? = ("\n                <div style=\"text-align:left; font-size:0.9em; line-height:1.5;\">\n                    <p><b><svg class=ic><use href=#i-strawberry></use></svg> Süper Çilek Çiftliği'ne Hoşgeldin!</b></p>\n                    <p>Amacın, küçük bir bahçeden başlayıp devasa bir sanayi imparatorluğu kurmak.</p>\n                    \n                    <hr style=\"border:0; border-top:1px dashed #ccc; margin:10px 0;\">\n                    \n                    <p><b><svg class=ic><use href=#i-gear></use></svg> OYUN MANTIĞI:</b></p>\n                    <ul style=\"padding-left:20px; margin:5px 0;\">\n                        <li><b>Ekim & Hasat:</b> Çilek ekerek sermaye yap.</li>\n                        <li><b>Tezgâh:</b> Altın ve XP kazanmanın en iyi yolu raflarını dolu tutmaktır.</li>\n                        <li><b>Tedarik Zinciri:</b> Basit ürünleri birleştir! \n                            <br><i>Örn: Çilek → Toz şeker → Meyve suyu</i></li>\n                        <li><b>Gezgin Tüccar:</b> Hammaddeleri (Süt, Un, Buz) sadece tüccardan ucuza alabilirsin. Stok yapmayı unutma!</li>\n                    </ul>\n\n                    <hr style=\"border:0; border-top:1px dashed #ccc; margin:10px 0;\">\n\n                    <p><b><svg class=ic><use href=#i-trophy></use></svg> NASIL KAZANIRIM?</b></p>\n                    <p>Oyunun nihai hedefi <b>\"Efsane\"</b> rütbesine (Rank 5) ulaşmak ve tüm fabrikaları son seviyeye getirmektir.</p>\n                    <p><i>İyi eğlenceler, Çilek Kralı!</i></p>\n                </div>\n            ")
showModal("Hakkında", content, diz(nes("text", "Anladım, Teşekkürler", "bg", "#2196f3")))
return Yok
}
val showAbout_f = Fn { a_ -> showAbout() }

fun fixQuestMobile(): Any? {
if (dogru(ob(GAME, "activeQuest"))) {
ata(ob(GAME, "activeQuest"), "current", ob(ob(GAME, "activeQuest"), "target"))
updateQuestUI()
showModal("Tamir Edildi", "Görev başarıyla tamamlandı sayıldı! Şimdi 'Ödülü Al' butonuna basabilirsin.", diz(nes("text", "Süper", "bg", "#4caf50")))
} else {
showModal("Hata", "Şu an aktif bir görev yok.", diz(nes("text", "Tamam", "bg", "#f44336")))
}
return Yok
}
val fixQuestMobile_f = Fn { a_ -> fixQuestMobile() }

fun getAlternativeReward(a0_: Any? = Yok): Any? {
var amount: Any? = a0_
var possibleItems: Any? = diz("jam", "strawberry_milk", "pie", "juice", "icecream", "candy", "flour", "milk", "sugar", "ice")
var pickedItem: Any? = ob(possibleItems, kotlin.math.floor((rastgele() * say(ob(possibleItems, "length")))))
var finalRewardKey: Any? = pickedItem
var finalAmount: Any? = amount
var productionMap: Any? = nes("jam", "jam_factory", "strawberry_milk", "milk_factory", "juice", "juice_bar", "pie", "bakery", "icecream", "icecream_shop", "candy", "candy_factory")
if (dogru(ob(productionMap, pickedItem))) {
var requiredBuilding: Any? = ob(productionMap, pickedItem)
if (!dogru(ob(ob(GAME, "producers"), requiredBuilding))) {
finalRewardKey = "seed"
finalAmount = kotlin.math.ceil((say(amount) * 2.0))
}
}
var reward: Any? = nes()
finalAmount = enb(1.0, kotlin.math.floor(say(finalAmount)))
ata(reward, finalRewardKey, finalAmount)
return reward
}
val getAlternativeReward_f = Fn { a_ -> getAlternativeReward(a_.al(0)) }

fun getCleanReward(): Any? {
var money: Any? = 8.0
var xp: Any? = 3.0
money = art(money, yuvarla((say(marketBase()) * 0.12)))
money = art(money, (say(ob(GAME, "rank")) * 3.0))
xp = art(xp, (say(ob(GAME, "rank")) * 1.0))
return nes("money", money, "xp", xp)
}
val getCleanReward_f = Fn { a_ -> getCleanReward() }
