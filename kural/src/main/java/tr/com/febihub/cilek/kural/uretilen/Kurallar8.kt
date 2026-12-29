// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun melTier(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (dogru(k)) ob(ob(KINDS, k), "kat") else 1.0)
}
val melTier_f = Fn { a_ -> melTier(a_.al(0)) }

fun melFound(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return !!dogru(ob(ob(ob(GAME, "mel"), "found"), k))
}
val melFound_f = Fn { a_ -> melFound(a_.al(0)) }

fun melChance(a0_: Any? = Yok): Any? {
var p: Any? = a0_
return enk(1.0, (0.5 + (0.25 * say(veya(ob(ob(ob(GAME, "mel"), "tr"), p)) { 0.0 }))))
}
val melChance_f = Fn { a_ -> melChance(a_.al(0)) }

fun melCost(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = enb(say((if (es(a, "cilek")) 1.0 else veya(ob(ob(KINDS, a), "kat")) { 1.0 })), say((if (es(b, "cilek")) 1.0 else veya(ob(ob(KINDS, b), "kat")) { 1.0 })))
return (yuvarla((((say(marketBase()) * 25.0) * us(3.0, (say(t) - 1.0))) / 10.0)) * 10.0)
}
val melCost_f = Fn { a_ -> melCost(a_.al(0), a_.al(1)) }

fun melMs(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var a: Any? = a0_
var b: Any? = a1_
var t: Any? = enb(say((if (es(a, "cilek")) 1.0 else veya(ob(ob(KINDS, a), "kat")) { 1.0 })), say((if (es(b, "cilek")) 1.0 else veya(ob(ob(KINDS, b), "kat")) { 1.0 })))
return (say(ob(diz(0.0, 90.0, 240.0, 480.0), t)) * 1000.0)
}
val melMs_f = Fn { a_ -> melMs(a_.al(0), a_.al(1)) }

fun melPool(): Any? {
return diz("cilek", Yay(cm(genel("Object.keys", KINDS), "filter", kindOpen_f)))
}
val melPool_f = Fn { a_ -> melPool() }

fun melInit(): Any? {
ata(GAME, "mel", genel("Object.assign", nes("found", nes(), "tr", nes(), "no", nes(), "on", null, "tot", 0.0), ob(GAME, "mel")))
ata(GAME, "seeds", veya(ob(GAME, "seeds")) { nes() })
ata(GAME, "stats", veya(ob(GAME, "stats")) { nes() })
d491@ for (e491 in yinele(MEL_ALL)) {
var k: Any? = e491
ata(ob(GAME, "inventory"), k, veya(ob(ob(GAME, "inventory"), k)) { 0.0 })
ata(ob(GAME, "seeds"), k, veya(ob(ob(GAME, "seeds"), k)) { 0.0 })
ata(ob(GAME, "stats"), ("k_" + yaz(k)), veya(ob(ob(GAME, "stats"), ("k_" + yaz(k)))) { 0.0 })
}
return Yok
}
val melInit_f = Fn { a_ -> melInit() }

fun fidReady(): Any? {
return ve(ve(ob(GAME, "mel")) { ob(ob(GAME, "mel"), "on") }) { (simdi() >= say(ob(ob(ob(GAME, "mel"), "on"), "e"))) }
}
val fidReady_f = Fn { a_ -> fidReady() }

fun openFid(): Any? {
ata(G_World, "focus", null)
switchView("fid")
return Yok
}
val openFid_f = Fn { a_ -> openFid() }

fun fidSlot(a0_: Any? = Yok): Any? {
var i: Any? = a0_
ata(FD, "slot", i)
ata(FD, (if (dogru(i)) "b" else "a"), "")
playSystemBeep("click")
renderFid()
return Yok
}
val fidSlot_f = Fn { a_ -> fidSlot(a_.al(0)) }

fun fidPick(a0_: Any? = Yok): Any? {
var k: Any? = a0_
if (kiyas("<", veya(ob(ob(GAME, "inventory"), bInv(k))) { 0.0 }, MEL_N)) {
playSystemBeep("error")
return toast(("<b>" + yaz(bName(k)) + " yetmiyor</b>Çaprazlamak için " + yaz(MEL_N) + " tane lazım"))
}
var o: Any? = (if (dogru(ob(FD, "slot"))) "a" else "b")
if (es(ob(FD, o), k)) {
playSystemBeep("error")
return toast("<b>Aynı çilek olmaz</b>İki farklı tür seç")
}
ata(FD, (if (dogru(ob(FD, "slot"))) "b" else "a"), k)
ata(FD, "slot", (if (!dogru(ob(FD, "a"))) 0.0 else (if (!dogru(ob(FD, "b"))) 1.0 else ob(FD, "slot"))))
playSystemBeep("plop")
renderFid()
return Yok
}
val fidPick_f = Fn { a_ -> fidPick(a_.al(0)) }

fun fidGo(): Any? {
var M: Any? = ob(GAME, "mel")
val p492: Any? = FD
var a: Any? = ob(p492, "a")
var b: Any? = ob(p492, "b")
if (((!dogru(a) || !dogru(b)) || dogru(ob(M, "on")))) {
return playSystemBeep("error")
}
var c: Any? = melCost(a, b)
if ((kiyas("<", ob(GAME, "money"), c) || dogru(cm(diz(a, b), "some", Fn f493@{ a_ -> 
var k: Any? = a_.al(0)
return@f493 kiyas("<", veya(ob(ob(GAME, "inventory"), bInv(k))) { 0.0 }, MEL_N)
Yok })))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
d494@ for (e494 in yinele(diz(a, b))) {
var k: Any? = e494
run { val o495 = ob(GAME, "inventory"); val o495k: Any? = bInv(k); ata(o495, o495k, say(ob(o495, o495k)) - (say(MEL_N))) }
}
var ms: Any? = melMs(a, b)
ata(M, "on", nes("a", a, "b", b, "ms", ms, "e", art(simdi(), ms), "r", rastgele()))
ata(FD, "a", ata(FD, "b", ""))
ata(FD, "slot", 0.0)
playSystemBeep("high")
jobHit("melez")
updateUI()
saveGame()
renderFid()
return Yok
}
val fidGo_f = Fn { a_ -> fidGo() }

fun fidOpen(): Any? {
var M: Any? = ob(GAME, "mel")
if (!dogru(fidReady())) {
return playSystemBeep("error")
}
val p496: Any? = ob(M, "on")
var a: Any? = ob(p496, "a")
var b: Any? = ob(p496, "b")
var r: Any? = ob(p496, "r")
var p: Any? = pairKey(a, b)
var k: Any? = melOf(a, b)
ata(M, "on", null)
arttir(M, "tot", 1.0, false)
var t: Any? = Yok
var h: Any? = Yok
var ic: Any? = Yok
var ok: Any? = false
var back: Any? = Yok
back = Fn f497@{ a_ -> 
var q: Any? = (if ((rastgele() < 0.5)) a else b)
if (es(q, "cilek")) {
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), 10.0))
return@f497 "10 çilek tohumu"
}
ata(ob(GAME, "seeds"), q, art(ob(ob(GAME, "seeds"), q), 3.0))
return@f497 ("3 " + yaz(ob(ob(KINDS, q), "name")) + " tohumu")
Yok }
if ((dogru(k) && (dogru(melFound(k)) || kiyas("<", r, melChance(p))))) {
var ilk: Any? = !dogru(melFound(k))
var n: Any? = (if (dogru(ilk)) 6.0 else 8.0)
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), n))
ata(ob(M, "found"), k, 1.0)
sil(ob(M, "tr"), p)
ok = true
ic = ob(ob(ITEMS_INFO, k), "icon")
t = (if (dogru(ilk)) "Yeni bir tür buldun" else "Filizler tuttu")
h = ("<b>" + yaz(ob(ob(KINDS, k), "name")) + "</b><p>" + yaz(ob(ob(KINDS, k), "desc")) + "</p><small>" + yaz(n) + " tohum kazandın" + (if (dogru(ilk)) ". Artık mağazadan da alabilirsin" else "") + "</small>")
if (dogru(ilk)) {
cm(G_World, "confetti")
addXP(yuvarla((500.0 * us(4.0, say(ob(ob(KINDS, k), "kat"))))))
var m: Any? = (yuvarla((((say(jobVal(2.0)) * say(ob(ob(KINDS, k), "kat"))) / 2.0) / 10.0)) * 10.0)
addMoney(m)
h = art(h, ("<div class=\"rk-g\">" + yaz(COIN) + "<div><small>Keşif ödülü</small><b>+" + yaz(fmtN(m)) + " altın</b></div></div>"))
if (dogru(cm(MEL_ALL, "every", melFound_f))) {
h = art(h, "<p><b>Bütün melezleri buldun. Zehra Nine görse gurur duyardı.</b></p>")
}
}
} else {
if (dogru(k)) {
ata(ob(M, "tr"), p, art(veya(ob(ob(M, "tr"), p)) { 0.0 }, 1.0))
ic = svgI("seed")
t = "Çok yaklaştın"
h = ("<b>Bu ikisi uyuşuyor!</b><p>Filiz bu kez tutmadı. Bir daha dene, şansın artık %" + yaz(yuvarla((say(melChance(p)) * 100.0))) + ".</p><small>" + yaz(cal(back)) + " geri geldi</small>")
} else {
ata(ob(M, "no"), p, 1.0)
ic = svgI("weed")
t = "Uyuşmadılar"
h = ("<b>" + yaz(bName(a)) + " ile " + yaz(bName(b)) + "</b><p>Bu ikisinden yeni tür çıkmıyor. Deftere not ettik.</p><small>" + yaz(cal(back)) + " geri geldi</small>")
}
}
playSystemBeep((if (dogru(ok)) "high" else "normal"))
updateUI()
saveGame()
showModal(t, ("<div class=\"fd-m " + (if (dogru(ok)) "ok" else "") + "\">" + yaz(ic) + yaz(h) + "</div>"), diz(nes("text", (if (dogru(ok)) "Harika" else "Tamam"), "bg", "#35a04c", "fn", Fn f498@{ a_ -> 
return@f498 renderFid()
Yok })))
return Yok
}
val fidOpen_f = Fn { a_ -> fidOpen() }

fun renderFid(): Any? {
if (!dogru(viewOpen("fid"))) {
return Yok
}
var M: Any? = ob(GAME, "mel")
var on: Any? = ob(M, "on")
val p499: Any? = FD
var a: Any? = ob(p499, "a")
var b: Any? = ob(p499, "b")
var p: Any? = (if ((dogru(a) && dogru(b))) pairKey(a, b) else "")
var k: Any? = (if (dogru(p)) melOf(a, b) else "")
var known: Any? = ve(k) { melFound(k) }
var c: Any? = (if (dogru(p)) melCost(a, b) else 0.0)
var slot: Any? = Yok
slot = Fn f500@{ a_ -> 
var i: Any? = a_.al(0)
var q: Any? = ob(FD, (if (dogru(i)) "b" else "a"))
return@f500 ("<button class=\"fd-s " + (if (dogru(q)) "has" else "") + " " + (if ((es(ob(FD, "slot"), i) && !dogru(q))) "cur" else "") + "\" onclick=\"fidSlot(" + yaz(i) + ")\">" + (if (dogru(q)) (yaz(ob(ob(ITEMS_INFO, bInv(q)), "icon")) + ("<b>" + yaz(bName(q)) + "</b>")) else "<i>+</i><b>Çilek seç</b>") + "</button>")
Yok }
var top: Any? = Yok
top = (if (dogru(on)) ("<div class=\"fd-t\"><div class=\"fd-g " + (if (dogru(fidReady())) "ok" else "") + "\"><svg viewBox=\"0 0 80 80\"><circle cx=\"40\" cy=\"40\" r=\"35\"/><circle class=\"v\" id=\"fd-r\" cx=\"40\" cy=\"40\" r=\"35\" pathLength=\"100\"/></svg>" + yaz(svgI("seed")) + "</div><b>" + yaz(bName(ob(on, "a"))) + " ile " + yaz(bName(ob(on, "b"))) + "</b><small id=\"fd-c\"></small>" + (if (dogru(fidReady())) "<button class=\"pc-b\" onclick=\"fidOpen()\">Filize bak</button>" else "") + "</div>") else ("<div class=\"fd-t\"><div class=\"fd-p\">" + yaz(cal(slot, 0.0)) + "<em>x</em>" + yaz(cal(slot, 1.0)) + "</div><p>" + (if (!dogru(p)) ("İki farklı çilek seç, " + yaz(MEL_N) + " tanesi harcanır") else (if (dogru(known)) ("<b>" + yaz(ob(ob(KINDS, k), "name")) + "</b> çıkar, 8 tohum verir") else (if (dogru(ob(ob(M, "no"), p))) "Bunu denedin, uyuşmuyorlar" else (if (dogru(ob(ob(M, "tr"), p))) ("Bu ikisi uyuşuyor, şansın %" + yaz(yuvarla((say(melChance(p)) * 100.0)))) else "Henüz denenmedi, bakalım ne çıkacak")))) + "</p><button class=\"pc-b\" onclick=\"fidGo()\" " + (if (((dogru(p) && !dogru(ob(ob(M, "no"), p))) && kiyas(">=", ob(GAME, "money"), c))) "" else "disabled") + ">" + (if (dogru(p)) ("Çaprazla " + yaz(fmtN(c)) + yaz(COIN)) else "Çaprazla") + "</button></div>\n                <div class=\"fd-l\">" + yaz(cm(cm(melPool(), "map", Fn f501@{ a_ -> 
var q: Any? = a_.al(0)
var n: Any? = veya(ob(ob(GAME, "inventory"), bInv(q))) { 0.0 }
var used: Any? = (es(q, a) || es(q, b))
return@f501 ("<button class=\"" + (if (dogru(used)) "on" else "") + "\" onclick=\"fidPick('" + yaz(q) + "')\" " + (if (kiyas("<", n, MEL_N)) "disabled" else "") + ">" + yaz(ob(ob(ITEMS_INFO, bInv(q)), "icon")) + "<b>" + yaz(bName(q)) + "</b><small>" + yaz(fmtN(n)) + "</small></button>")
Yok }), "join", "")) + "</div>"))
setHTML("fid-list", ("" + yaz(top) + "<h3>Melez defteri " + yaz(say(ob(cm(MEL_ALL, "filter", melFound_f), "length"))) + "/" + yaz(say(ob(MEL_ALL, "length"))) + "</h3><div class=\"fd-b\">" + yaz(cm(cm(MEL_ALL, "map", Fn f502@{ a_ -> 
var q: Any? = a_.al(0)
var D: Any? = ob(KINDS, q)
var f: Any? = melFound(q)
var t: Any? = ob(ob(M, "tr"), pairKey_f.cagir(Yay(ob(D, "mel"))))
return@f502 ("<div class=\"" + (if (dogru(f)) "ok" else "") + "\"><span>" + yaz(ob(ob(ITEMS_INFO, q), "icon")) + "</span><div><b>" + yaz((if (dogru(f)) ob(D, "name") else "???")) + "</b>" + (if (dogru(f)) ("<small class=\"fd-e\">" + yaz(cm(cm(ob(D, "mel"), "map", Fn f503@{ a_ -> 
var x: Any? = a_.al(0)
return@f503 art(ob(ob(ITEMS_INFO, bInv(x)), "icon"), bName(x))
Yok }), "join", "<u>x</u>")) + "</small><small>" + yaz(cm(yaz(yuvarla((say(ob(D, "deger")) / 1.2))), "replace", ".", ",")) + " kat değerli, " + yaz(ob(ob(GAME, "seeds"), q)) + " tohum</small>") else ("<small>" + (if (dogru(t)) ("" + yaz(bName(ob(ob(D, "mel"), 0.0))) + " ile " + yaz(bName(ob(ob(D, "mel"), 1.0))) + " uyuşuyor, bir daha dene") else ("İpucu: " + yaz(ob(D, "ip")))) + "</small>")) + "</div></div>")
Yok }), "join", "")) + "</div>"))
fidTick()
return Yok
}
val renderFid_f = Fn { a_ -> renderFid() }

fun fidTick(): Any? {
if (!dogru(ob(GAME, "mel"))) {
return Yok
}
var on: Any? = ob(ob(GAME, "mel"), "on")
var rd: Any? = !!dogru(fidReady())
if ((es(ob(fidTick_f, "r"), false) && dogru(rd))) {
playSystemBeep("high")
if (!dogru(viewOpen("fid"))) {
toast("<b>Filiz hazır</b>Fidanlıkta ne çıktığına bak")
}
ata(fidTick_f, "r", true)
return renderFid()
}
ata(fidTick_f, "r", (if (dogru(on)) rd else Yok))
if ((!dogru(on) || !dogru(viewOpen("fid")))) {
return Yok
}
var v: Any? = cm(G_document, "getElementById", "fd-r")
var t: Any? = cm(G_document, "getElementById", "fd-c")
if (dogru(v)) {
ata(ob(v, "style"), "strokeDashoffset", enb(0.0, (((say(ob(on, "e")) - simdi()) / say(ob(on, "ms"))) * 100.0)))
}
if (dogru(t)) {
ata(t, "textContent", (if (dogru(rd)) "Filiz toprağı deldi!" else ("Filizleniyor, " + yaz(durT(enb(0.0, (say(ob(on, "e")) - simdi())))))))
}
return Yok
}
val fidTick_f = Fn { a_ -> fidTick() }

fun kindOpen(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var d: Any? = ob(KINDS, k)
if (dogru(ob(d, "mel"))) {
return !!(dogru(ob(GAME, "mel")) && dogru(ob(ob(ob(GAME, "mel"), "found"), k)))
}
if (((say(ob(ob(GAME, "seeds"), k)) > 0.0) || (say(ob(ob(GAME, "stats"), ("k_" + yaz(k)))) > 0.0))) {
return true
}
return (if (dogru(ob(d, "dost"))) (bit("|", say(ob(ob(GAME, "hearts"), ob(ob(d, "dost"), 0.0))), 0.0) >= say(ob(ob(d, "dost"), 1.0))) else kiyas(">=", ob(GAME, "areaLvl"), ob(d, "lvl")))
}
val kindOpen_f = Fn { a_ -> kindOpen(a_.al(0)) }

fun kindLock(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var d: Any? = ob(KINDS, k)
if (dogru(ob(d, "mel"))) {
return "Fidanlıkta bulunur"
}
return (if (dogru(ob(d, "dost"))) ("" + yaz(ob(ob(FRIENDS_DB, ob(ob(d, "dost"), 0.0)), "name")) + " ile " + yaz(ob(ob(d, "dost"), 1.0)) + " kalp") else ("Seviye " + yaz(ob(d, "lvl")) + " gerekli"))
}
val kindLock_f = Fn { a_ -> kindLock(a_.al(0)) }

fun kindCost(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return enb(5.0, (yuvarla(((say(marketBase()) * say(ob(ob(KINDS, k), "tohum"))) / 5.0)) * 5.0))
}
val kindCost_f = Fn { a_ -> kindCost(a_.al(0)) }

fun buyKind(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = (if (es(ob(GAME, "buyMode"), "max")) 1.0 else ob(GAME, "buyMode"))
var c: Any? = (say(kindCost(k)) * say(n))
if ((!dogru(kindOpen(k)) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), n))
trackQuest("spend", c)
playSystemBeep("coin")
if (!dogru(ob(GAME, "plantType"))) {
pickKind(k)
}
updateUI()
return Yok
}
val buyKind_f = Fn { a_ -> buyKind(a_.al(0)) }

fun seedPop(): Any? {
return ("<b>Ekilecek tohum</b>" + yaz(cm(cm(diz("", Yay(cm(genel("Object.keys", KINDS), "filter", Fn f504@{ a_ -> 
var k: Any? = a_.al(0)
return@f504 veya(!dogru(ob(ob(KINDS, k), "mel"))) { kindOpen(k) }
Yok }))), "map", Fn f505@{ a_ -> 
var k: Any? = a_.al(0)
var n: Any? = (if (dogru(k)) ob(ob(GAME, "seeds"), k) else ob(ob(GAME, "inventory"), "seed"))
var lk: Any? = ve(k) { !dogru(kindOpen(k)) }
return@f505 ("<button class=\"" + (if (es(veya(ob(GAME, "plantType")) { "" }, k)) "on" else "") + "\" " + (if ((dogru(lk) || (dogru(k) && !dogru(n)))) "disabled" else "") + " onclick=\"pickKind('" + yaz(k) + "')\">" + yaz(ob(ob(ITEMS_INFO, veya(k) { "strawberry" }), "icon")) + "<span>" + yaz((if (dogru(k)) ob(ob(KINDS, k), "name") else "Çilek")) + "<small>" + yaz((if (dogru(lk)) kindLock(k) else (yaz(n) + " tohum"))) + "</small></span></button>")
Yok }), "join", "")))
}
val seedPop_f = Fn { a_ -> seedPop() }

fun pickKind(a0_: Any? = Yok): Any? {
var k: Any? = a0_
ata(GAME, "plantType", veya(k) { null })
cm(ob(cm(G_document, "getElementById", "seed-pop"), "classList"), "remove", "open")
renderSeedChip()
return Yok
}
val pickKind_f = Fn { a_ -> pickKind(a_.al(0)) }

fun checkKind(): Any? {
var k: Any? = ob(GAME, "plantType")
if ((dogru(k) && !(say(ob(ob(GAME, "seeds"), k)) > 0.0))) {
ata(GAME, "plantType", null)
toast(("<b>" + yaz(ob(ob(KINDS, k), "name")) + " tohumu bitti</b>Normal çilek ekiliyor"))
renderSeedChip()
}
return ob(GAME, "plantType")
}
val checkKind_f = Fn { a_ -> checkKind() }

fun renderSeedChip(): Any? {
var k: Any? = ob(GAME, "plantType")
setHTML("bag-chip", ("" + yaz(svgI("bag")) + "<span>" + yaz(fmtN(ob(ob(GAME, "inventory"), "strawberry"))) + "</span>"))
setHTML("seed-chip", ("" + yaz((if (dogru(k)) ob(ob(ITEMS_INFO, k), "icon") else svgI("seed"))) + "<span>" + yaz(fmtN((if (dogru(k)) ob(ob(GAME, "seeds"), k) else ob(ob(GAME, "inventory"), "seed")))) + "</span>"))
return Yok
}
val renderSeedChip_f = Fn { a_ -> renderSeedChip() }

fun toggleSeedPop(): Any? {
playSystemBeep("click")
var e: Any? = cm(G_document, "getElementById", "seed-pop")
if (dogru(cm(ob(e, "classList"), "toggle", "open"))) {
setHTML("seed-pop", seedPop())
}
return Yok
}
val toggleSeedPop_f = Fn { a_ -> toggleSeedPop() }

fun kindRows(): Any? {
return ("<h3>Özel tohumlar</h3>" + yaz(cm(cm(genel("Object.keys", KINDS), "map", Fn f506@{ a_ -> 
var k: Any? = a_.al(0)
var d: Any? = ob(KINDS, k)
var op: Any? = kindOpen(k)
var n: Any? = (if (es(ob(GAME, "buyMode"), "max")) 1.0 else ob(GAME, "buyMode"))
var c: Any? = (say(kindCost(k)) * say(n))
return@f506 ("<div class=\"shop-item\"><span class=\"big\">" + yaz(ob(ob(ITEMS_INFO, k), "icon")) + "</span><div><b>" + yaz(ob(d, "name")) + "</b><span>" + yaz(ob(ob(GAME, "seeds"), k)) + " tohum, " + yaz(sureYaz((8000.0 * say(ob(d, "sure"))))) + "</span><small>" + yaz(ob(d, "desc")) + " Değeri " + yaz(cm(yaz((yuvarla(((say(ob(d, "deger")) / 1.2) * 10.0)) / 10.0)), "replace", ".", ",")) + " kat. " + yaz(ob(ob(SEASONS, ob(d, "mevsim")), "name")) + " mevsiminde +1 verir.</small></div><button class=\"buy\" onclick=\"buyKind('" + yaz(k) + "')\" " + (if ((!dogru(op) || kiyas("<", ob(GAME, "money"), c))) "disabled" else "") + ">" + yaz((if (dogru(op)) ("" + (if ((say(n) > 1.0)) (yaz(n) + " tane<br>") else "") + yaz(fmtN(c)) + yaz(COIN)) else kindLock(k))) + "</button></div>")
Yok }), "join", "")))
}
val kindRows_f = Fn { a_ -> kindRows() }

fun heartSum(): Any? {
return cm(genel("Object.keys", FRIENDS_DB), "reduce", Fn f512@{ a_ -> 
var a: Any? = a_.al(0)
var k: Any? = a_.al(1)
return@f512 art(a, bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0))
Yok }, 0.0)
}
val heartSum_f = Fn { a_ -> heartSum() }

fun perkOn(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0) >= 5.0)
}
val perkOn_f = Fn { a_ -> perkOn(a_.al(0)) }

fun visitTick(): Any? {
var now: Any? = simdi()
if ((dogru(busyTutorial()) || (say(ob(GAME, "harvestCount")) < 5.0))) {
return Yok
}
if (!dogru(ob(GAME, "visit"))) {
ata(GAME, "visit", nes("next", art(now, 15000.0)))
}
var v: Any? = ob(GAME, "visit")
if (dogru(ob(v, "who"))) {
if ((kiyas(">", now, ob(v, "until")) && !dogru(dlgOpen()))) {
ata(GAME, "visit", nes("next", art(now, VISIT_GAP), "last", ob(v, "who")))
}
return Yok
}
if (kiyas("<", now, ob(v, "next"))) {
return Yok
}
var met: Any? = cm(genel("Object.keys", FRIENDS_DB), "filter", isMet_f)
var rest: Any? = Yok
rest = cm(met, "filter", Fn f513@{ a_ -> 
var k: Any? = a_.al(0)
return@f513 !es(k, ob(v, "last"))
Yok })
var ids: Any? = (if (dogru(say(ob(rest, "length")))) rest else met)
var low: Any? = Yok
low = cm(ids, "filter", Fn f514@{ a_ -> 
var k: Any? = a_.al(0)
return@f514 ve((bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0) < 5.0)) { reqDone(k) }
Yok })
var from: Any? = (if (dogru(say(ob(low, "length")))) low else ids)
var min: Any? = Yok
min = enkL(Yay(cm(from, "map", Fn f515@{ a_ -> 
var k: Any? = a_.al(0)
return@f515 bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0)
Yok })))
var near: Any? = Yok
near = cm(from, "filter", Fn f516@{ a_ -> 
var k: Any? = a_.al(0)
return@f516 (bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0) <= say(art(min, 1.0)))
Yok })
var who: Any? = (if (es(heartSum(), 0.0)) "cemile" else ob(near, kotlin.math.floor((rastgele() * say(ob(near, "length"))))))
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), who)), 0.0)
var own: Any? = Yok
own = cm(cm(BUILDINGS_DB, "filter", Fn f517@{ a_ -> 
var b: Any? = a_.al(0)
return@f517 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f518@{ a_ -> 
var b: Any? = a_.al(0)
return@f518 ob(b, "product")
Yok })
var kinds: Any? = Yok
kinds = cm(genel("Object.keys", KINDS), "filter", Fn f519@{ a_ -> 
var k: Any? = a_.al(0)
return@f519 ve(kindOpen(k)) { ob(ob(GAME, "stats"), ("k_" + yaz(k))) }
Yok })
var pool: Any? = diz("strawberry", Yay(own), Yay(kinds))
if ((es(who, "nuri") || es(who, "defne"))) {
if (dogru(countItem("golet"))) {
cm(pool, "push", "balik")
}
}
var k: Any? = (if ((say(heartSum()) < 2.0)) "strawberry" else ob(pool, kotlin.math.floor((rastgele() * say(ob(pool, "length"))))))
var n: Any? = (if (es(k, "strawberry")) enk(120.0, yuvarla(((4.0 + (say(h) * 3.0)) + (say(ob(GAME, "totalCells")) * 0.4)))) else (if (es(k, "altin")) (1.0 + bit(">>", say(h), 1.0)) else art(2.0, h)))
var val_: Any? = (say((if (es(k, "balik")) (say(marketBase()) * 2.0) else itemValue(k))) * say(n))
ata(GAME, "visit", nes("who", who, "until", art(now, VISIT_STAY), "k", k, "n", n, "money", (yuvarla((((say(val_) * 1.1) * (if (dogru(getSkillLevel("famous"))) 1.4 else 1.0)) / 5.0)) * 5.0), "xp", kotlin.math.ceil((((say(val_) * 0.015) + kotlin.math.sqrt(say(val_))) + 8.0))))
playSystemBeep("normal")
saveGame()
return Yok
}
val visitTick_f = Fn { a_ -> visitTick() }

fun openVisit(): Any? {
var v: Any? = ob(GAME, "visit")
if ((!dogru(v) || !dogru(ob(v, "who")))) {
return Yok
}
playSystemBeep("click")
var ask: Any? = Yok
ask = Fn f520@{ a_ -> 
var have: Any? = veya(ob(ob(GAME, "inventory"), ob(v, "k"))) { 0.0 }
dialog(diz(diz(ob(v, "who"), ("" + yaz(ob(ASK, ob(v, "who"))) + "<div class=\"ask\">" + yaz(ob(ob(ITEMS_INFO, ob(v, "k")), "icon")) + "<b>" + yaz(ob(v, "n")) + " " + yaz(ob(ob(ITEMS_INFO, ob(v, "k")), "name")) + "</b><small><span id=\"ask-have\"></span> Karşılığı " + yaz(fmtN(ob(v, "money"))) + " altın, " + yaz(fmtN(ob(v, "xp"))) + " XP</small></div>"))), diz(nes("t", "Teslim et", "off", kiyas("<", have, ob(v, "n")), "fn", giveVisit_f), nes("t", "Sonra", "soft", true)))
ata(dlg, "ask", v)
askTick()
Yok }
if (!dogru(ob(ob(GAME, "flags"), "storyIntro"))) {
dialog(STORY_INTRO, null, Fn f521@{ a_ -> 
ata(ob(GAME, "flags"), "storyIntro", true)
cal(ask)
Yok })
} else {
cal(ask)
}
return Yok
}
val openVisit_f = Fn { a_ -> openVisit() }

fun askTick(): Any? {
var v: Any? = ve(dlg) { ob(dlg, "ask") }
var e: Any? = cm(G_document, "getElementById", "ask-have")
if ((!dogru(v) || !dogru(e))) {
return Yok
}
var have: Any? = veya(ob(ob(GAME, "inventory"), ob(v, "k"))) { 0.0 }
var ok: Any? = kiyas(">=", have, ob(v, "n"))
var t: Any? = (if (dogru(ok)) ("Elinde " + yaz(fmtN(have)) + ", yeterli.") else ("Elinde " + yaz(fmtN(have)) + ", " + yaz(fmtN((say(ob(v, "n")) - say(have)))) + " eksik."))
var b: Any? = cm(G_document, "querySelector", "#dlg .dbtn button")
if ((!es(ob(e, "textContent"), t))) {
ata(e, "textContent", t)
}
cm(ob(ob(ob(e, "parentElement"), "parentElement"), "classList"), "toggle", "ok", ok)
if (es(ob(b, "disabled"), ok)) {
ata(b, "disabled", !dogru(ok))
ata(ob(ob(dlg, "choices"), 0.0), "off", !dogru(ok))
if (dogru(ok)) {
playSystemBeep("high")
}
}
return Yok
}
val askTick_f = Fn { a_ -> askTick() }

fun giveVisit(): Any? {
var v: Any? = ob(GAME, "visit")
if (((!dogru(v) || !dogru(ob(v, "who"))) || kiyas("<", veya(ob(ob(GAME, "inventory"), ob(v, "k"))) { 0.0 }, ob(v, "n")))) {
return playSystemBeep("error")
}
var who: Any? = ob(v, "who")
var d: Any? = ob(FRIENDS_DB, who)
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), who)), 0.0)
ata(ob(GAME, "inventory"), ob(v, "k"), say(ob(ob(GAME, "inventory"), ob(v, "k"))) - (say(ob(v, "n"))))
addMoney(ob(v, "money"))
addXP(ob(v, "xp"))
ata(GAME, "visit", nes("next", art(simdi(), VISIT_GAP), "last", who))
arttir(ob(GAME, "stats"), "visits", 1.0, false)
raceHit("misafir")
trackQuest("sell_order", 8.0)
playSystemBeep("coin")
cm(G_World, "friendJoy", who)
if (((say(h) < 5.0) && !dogru(reqDone(who)))) {
var q: Any? = Yok
q = cm(heartReqs(who), "find", Fn f523@{ a_ -> 
var q: Any? = a_.al(0)
return@f523 kiyas("<", ob(q, "v"), ob(q, "n"))
Yok })
toast(("<b>" + yaz(ob(d, "name")) + " memnun kaldı</b>Sıradaki kalp için: " + yaz(ob(q, "t"))))
} else {
if ((say(h) < 5.0)) {
ata(ob(GAME, "hearts"), who, art(h, 1.0))
dialog(ob(ob(SCENES, who), h), null, Fn f524@{ a_ -> 
var t: Any? = ("<b>" + yaz(ob(d, "name")) + ": " + yaz(art(h, 1.0)) + " kalp</b>")
if (es(art(h, 1.0), 3.0)) {
t = art(t, ("Hediye: " + yaz(cm(d, "gift"))))
} else {
if (es(art(h, 1.0), 5.0)) {
t = art(t, ob(d, "perk"))
} else {
if ((es(who, "cemile") && es(art(h, 1.0), 4.0))) {
ata(ob(GAME, "seeds"), "altin", art(ob(ob(GAME, "seeds"), "altin"), 5.0))
t = art(t, "5 altın çilek tohumu verdi")
} else {
t = art(t, "Dostluğunuz ilerledi")
}
}
}
toast(t)
playSystemBeep("high")
updateUI()
saveGame()
if (es(heartSum(), 25.0)) {
toast("<b>Bütün köy yanında</b>Büyük Şenlik için Dostlar sayfasına bak")
}
Yok })
} else {
var g: Any? = ob(diz("dag", "beyaz", "altin"), kotlin.math.floor((rastgele() * 3.0)))
if (dogru(kindOpen(g))) {
ata(ob(GAME, "seeds"), g, art(ob(ob(GAME, "seeds"), g), 2.0))
toast(("<b>" + yaz(ob(d, "name")) + "</b>2 " + yaz(ob(ob(KINDS, g), "name")) + " tohumu hediye etti"))
}
}
}
updateUI()
saveGame()
return Yok
}
val giveVisit_f = Fn { a_ -> giveVisit() }

fun finaleReady(): Any? {
return ((say(heartSum()) >= 25.0) && kiyas(">=", veya(ob(ob(GAME, "inventory"), "altin")) { 0.0 }, GOLD_NEED))
}
val finaleReady_f = Fn { a_ -> finaleReady() }

fun startFinale(): Any? {
if (!dogru(finaleReady())) {
return playSystemBeep("error")
}
ata(ob(GAME, "inventory"), "altin", say(ob(ob(GAME, "inventory"), "altin")) - (say(GOLD_NEED)))
cm(G_World, "closeSheet")
cm(G_World, "finale", true)
playSystemBeep("high")
updateUI()
sonra(Fn f525@{ a_ -> 
return@f525 dialog(FINALE, cm(genel("Object.keys", ENDINGS), "map", Fn f526@{ a_ -> 
var e: Any? = a_.al(0)
return@f526 nes("t", ob(ob(ENDINGS, e), "btn"), "fn", Fn f527@{ a_ -> 
return@f527 dialog(ob(ob(ENDINGS, e), "scene"), null, Fn f528@{ a_ -> 
return@f528 showFinale(e)
Yok })
Yok })
Yok }))
Yok }, 1800.0)
return Yok
}
val startFinale_f = Fn { a_ -> startFinale() }

fun showFinale(a0_: Any? = Yok): Any? {
var e: Any? = a0_
ata(GAME, "ending", e)
ata(ob(GAME, "flags"), "storyDone", true)
saveGame()
var E: Any? = ob(ENDINGS, e)
var ms: Any? = (simdi() - say(veya(ob(GAME, "startedAt")) { simdi() }))
var h: Any? = kotlin.math.floor((say(ms) / 3600000.0))
var m: Any? = (kotlin.math.floor((say(ms) / 60000.0)) % 60.0)
ata(cm(G_document, "getElementById", "fin-box"), "innerHTML", ("<small>Çilek Hanedanı</small><h1>" + yaz(ob(E, "title")) + "</h1><p>" + yaz(ob(E, "text")) + "</p><div class=\"cast\">" + yaz(cm(cm(cm(genel("Object.keys", FRIENDS_DB), "concat", "kerem"), "map", Fn f529@{ a_ -> 
var k: Any? = a_.al(0)
return@f529 ("<figure><img alt=\"\" src=\"" + yaz(face(k)) + "\"><figcaption>" + yaz((if (es(k, "kerem")) "Kerem Bey" else ob(ob(FRIENDS_DB, k), "name"))) + "</figcaption></figure>")
Yok }), "join", "")) + "</div><p class=\"nums\">" + (if (dogru(h)) (yaz(h) + " saat ") else "") + yaz(m) + " dakika, " + yaz(cm(veya(ob(GAME, "harvestCount")) { 0.0 }, "toLocaleString", "tr-TR")) + " hasat, " + yaz(ob(ob(GAME, "stats"), "visits")) + " ziyaret</p><h2>Son</h2><button class=\"buy\" onclick=\"closeFinale()\">Çiftliğe Devam Et</button>"))
cm(ob(cm(G_document, "getElementById", "fin"), "classList"), "add", "open")
return Yok
}
val showFinale_f = Fn { a_ -> showFinale(a_.al(0)) }

fun closeFinale(): Any? {
cm(ob(cm(G_document, "getElementById", "fin"), "classList"), "remove", "open")
cm(G_World, "finale", false)
playSystemBeep("click")
toast("<b>Hikâye tamamlandı</b>Çiftlik senin, istediğin kadar oyna")
return Yok
}
val closeFinale_f = Fn { a_ -> closeFinale() }

fun face(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return veya(ob(FACES, k)) { ata(FACES, k, cm(G_World, "face", k)) }
}
val face_f = Fn { a_ -> face(a_.al(0)) }

fun dlgOpen(): Any? {
return !!dogru(dlg)
}
val dlgOpen_f = Fn { a_ -> dlgOpen() }

fun dialog(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var lines: Any? = a0_
var choices: Any? = a1_
var done: Any? = a2_
dlg = nes("lines", lines, "choices", choices, "done", done, "i", 0.0)
cm(ob(ob(G_document, "body"), "classList"), "add", "talking")
cm(G_World, "closeSheet")
showLine()
return Yok
}
val dialog_f = Fn { a_ -> dialog(a_.al(0), a_.al(1), a_.al(2)) }

fun showLine(): Any? {
val p530: Any? = ob(ob(dlg, "lines"), ob(dlg, "i"))
var w: Any? = sira(p530, 0)
var t: Any? = sira(p530, 1)
var last: Any? = es(ob(dlg, "i"), (say(ob(ob(dlg, "lines"), "length")) - 1.0))
var e: Any? = cm(G_document, "getElementById", "dlg")
ata(e, "className", ("open " + (if (dogru(cm(NOTES, "includes", w))) "note" else (if (es(w, "ben")) "me" else ""))))
ata(e, "innerHTML", ("" + (if (dogru(cm(NOTES, "includes", w))) "" else ("<img alt=\"\" src=\"" + yaz(face(w)) + "\">")) + "<div class=\"say\"><b>" + yaz(veya(ob(WHO, w)) { ob(ob(FRIENDS_DB, w), "name") }) + "</b><p>" + yaz(t) + "</p><div class=\"dbtn\">" + yaz((if ((dogru(last) && dogru(ob(dlg, "choices")))) cm(cm(ob(dlg, "choices"), "map", Fn f531@{ a_ -> 
var c: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f531 ("<button class=\"" + (if (dogru(ob(c, "soft"))) "soft" else "") + "\" " + (if (dogru(ob(c, "off"))) "disabled" else "") + " onclick=\"dlgPick(" + yaz(i) + ")\">" + yaz(ob(c, "t")) + "</button>")
Yok }), "join", "") else ("<button onclick=\"dlgNext()\">" + (if (dogru(last)) "Tamam" else "Devam") + "</button>"))) + "</div></div>"))
return Yok
}
val showLine_f = Fn { a_ -> showLine() }

fun dlgNext(): Any? {
if (!dogru(dlg)) {
return Yok
}
playSystemBeep("click")
if ((arttir(dlg, "i", 1.0, true) < say(ob(ob(dlg, "lines"), "length")))) {
return showLine()
}
closeDlg()
return Yok
}
val dlgNext_f = Fn { a_ -> dlgNext() }

fun dlgPick(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var c: Any? = ob(ob(dlg, "choices"), i)
closeDlg(true)
playSystemBeep("click")
if (dogru(ob(c, "fn"))) {
cm(c, "fn")
}
return Yok
}
val dlgPick_f = Fn { a_ -> dlgPick(a_.al(0)) }

fun closeDlg(a0_: Any? = Yok): Any? {
var skip: Any? = a0_
var d: Any? = dlg
dlg = null
ata(cm(G_document, "getElementById", "dlg"), "className", "")
cm(ob(ob(G_document, "body"), "classList"), "remove", "talking")
if (((!dogru(skip) && dogru(d)) && dogru(ob(d, "done")))) {
cm(d, "done")
}
return Yok
}
val closeDlg_f = Fn { a_ -> closeDlg(a_.al(0)) }

fun readStory(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0)
dialog(cm((if (es(k, "cemile")) STORY_INTRO else diz()), "concat", Yay(cm(ob(SCENES, k), "slice", 0.0, h))), null, Fn f532@{ a_ -> 
switchView("dost")
Yok })
return Yok
}
val readStory_f = Fn { a_ -> readStory(a_.al(0)) }

fun heartsHtml(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return ("<span class=\"hearts\">" + yaz(cm(cm(diz(0.0, 1.0, 2.0, 3.0, 4.0), "map", Fn f533@{ a_ -> 
var i: Any? = a_.al(0)
return@f533 ("<svg viewBox=\"0 0 24 24\" class=\"" + (if (kiyas("<", i, n)) "on" else "") + "\"><path d=\"M12 21C5 15.500 2 12 2 8.200A5.200 5.200 0 0 1 12 6a5.200 5.200 0 0 1 10 2.200C22 12 19 15.500 12 21z\"/></svg>")
Yok }), "join", "")) + "</span>")
}
val heartsHtml_f = Fn { a_ -> heartsHtml(a_.al(0)) }

fun renderFriends(): Any? {
var s: Any? = heartSum()
var g: Any? = veya(ob(ob(GAME, "inventory"), "altin")) { 0.0 }
var end: Any? = ob(ob(GAME, "flags"), "storyDone")
setHTML("dost-list", (("<div class=\"beauty\"><b>" + yaz((if (dogru(end)) ob(ob(ENDINGS, ob(GAME, "ending")), "title") else "Büyük Çilek Şenliği")) + "</b>" + (if (dogru(end)) "Hikâye tamamlandı. Dostların uğramaya devam ediyor." else ("Bütün köyle dost ol ve " + yaz(GOLD_NEED) + " altın çilek yetiştir, otuz yıllık şenliği geri getir.")) + "<i><s style=\"width:" + yaz((say(s) * 4.0)) + "%\"></s></i><small>" + yaz(s) + "/25 kalp, " + yaz(enk(say(g), say(GOLD_NEED))) + "/" + yaz(GOLD_NEED) + " altın çilek</small><button class=\"buy fin-go\" onclick=\"startFinale()\" " + (if (dogru(finaleReady())) "" else "disabled") + ">" + (if (dogru(end)) "Şenliği Tekrar Yap" else "Şenliği Başlat") + "</button></div>") + yaz(cm(cm(genel("Object.keys", FRIENDS_DB), "map", Fn f534@{ a_ -> 
var k: Any? = a_.al(0)
var d: Any? = ob(FRIENDS_DB, k)
var h: Any? = bit("|", say(ob(ob(GAME, "hearts"), k)), 0.0)
if (!dogru(isMet(k))) {
return@f534 ("<div class=\"shop-item friend lock\"><img alt=\"\" src=\"" + yaz(face(k)) + "\"><div><b>Henüz tanışmadın</b><span>Çiftlik seviyesi " + yaz(ob(FRIEND_LVL, k)) + " olunca gelir</span></div></div>")
}
return@f534 ("<div class=\"shop-item friend\"><img alt=\"\" src=\"" + yaz(face(k)) + "\"><div><b>" + yaz(ob(d, "name")) + "</b><span>" + yaz(ob(d, "job")) + "</span>" + yaz(heartsHtml(h)) + "<small>" + yaz((if ((say(h) >= 5.0)) ob(d, "perk") else ("5 kalpte: " + yaz(ob(d, "perk"))))) + "</small>" + (if (((say(h) < 5.0) && dogru(isMet(k)))) ("<div class=\"reqs\">" + yaz(veya(cm(cm(heartReqs(k), "map", Fn f535@{ a_ -> 
var q: Any? = a_.al(0)
return@f535 ("<span class=\"" + (if (kiyas(">=", ob(q, "v"), ob(q, "n"))) "ok" else "") + "\">" + yaz(ob(q, "t")) + (if (kiyas(">=", ob(q, "v"), ob(q, "n"))) "" else (" (" + yaz(ob(q, "v")) + "/" + yaz(ob(q, "n")) + ")")) + "</span>")
Yok }), "join", "")) { "<span class=\"ok\">Bir sonraki ziyarette kalp verir</span>" }) + "</div>") else "") + "</div>" + (if (dogru(h)) ("<button class=\"buy\" onclick=\"readStory('" + yaz(k) + "')\">Hikâyesi</button>") else "") + "</div>")
Yok }), "join", ""))))
return Yok
}
val renderFriends_f = Fn { a_ -> renderFriends() }

fun festCycle(): Any? {
return kotlin.math.floor((enb(0.0, (simdi() - say(ob(GAME, "yearStart")))) / say(SEASON_MS)))
}
val festCycle_f = Fn { a_ -> festCycle() }

fun festOn(): Any? {
return ((!!dogru(ob(GAME, "fest")) && !dogru(ob(ob(GAME, "fest"), "done"))) && (simdi() < say(ob(ob(GAME, "fest"), "end"))))
}
val festOn_f = Fn { a_ -> festOn() }

fun festTick(): Any? {
var now: Any? = simdi()
var f: Any? = ob(GAME, "fest")
if (((dogru(f) && !dogru(ob(f, "done"))) && kiyas(">=", now, ob(f, "end")))) {
return festEnd()
}
if (((dogru(busyTutorial()) || (say(ob(GAME, "areaLvl")) < 5.0)) || (dogru(f) && !dogru(ob(f, "done"))))) {
return Yok
}
var c: Any? = festCycle()
var left: Any? = seasonLeft()
if (((kiyas(">", left, FEST_MS) || (say(left) < 40000.0)) || (dogru(f) && es(ob(f, "cyc"), c)))) {
return Yok
}
var kind: Any? = seasonIdx()
var D: Any? = ob(FESTS, kind)
ata(GAME, "fest", nes("cyc", c, "kind", kind, "end", (say(art(now, left)) - 1500.0), "start", now, "score", 0.0, "riv", cm(RIVALS, "map", Fn f541@{ a_ -> 
var n: Any? = a_.al(0)
return@f541 diz(n, enb(1.0, yuvarla(say(cm(D, "goal", ob(GAME, "totalCells"))))))
Yok })))
toast(("<b>Şenlik: " + yaz(ob(D, "name")) + "</b>" + yaz(ob(D, "txt"))))
playSystemBeep("high")
saveGame()
return Yok
}
val festTick_f = Fn { a_ -> festTick() }

fun festTrack(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var act: Any? = a0_
var n: Any? = a1_
var f: Any? = ob(GAME, "fest")
if (!dogru(festOn())) {
return Yok
}
var a: Any? = ob(ob(FESTS, ob(f, "kind")), "act")
if ((es(a, "produce") && !dogru(say(ob(genel("Object.keys", ob(GAME, "producers")), "length"))))) {
a = "harvest_strawberry"
}
if (es(a, act)) {
ata(f, "score", art(ob(f, "score"), n))
}
return Yok
}
val festTrack_f = Fn { a_ -> festTrack(a_.al(0), a_.al(1)) }

fun festWeigh(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var kind: Any? = a0_
var el: Any? = a1_
var g: Any? = yuvarla(((17.0 + (40.0 * us(rastgele(), 2.4))) + (if (dogru(kind)) (3.0 + (rastgele() * 4.0)) else 0.0)))
var b: Any? = veya(ob(ob(ob(GAME, "book"), "berry"), veya(kind) { "cilek" })) { ata(ob(ob(GAME, "book"), "berry"), veya(kind) { "cilek" }, nes("n", 0.0, "g", 0.0)) }
var f: Any? = ob(GAME, "fest")
arttir(b, "n", 1.0, false)
if (kiyas(">", g, ob(b, "g"))) {
ata(b, "g", g)
}
if (((dogru(festOn()) && es(ob(ob(FESTS, ob(f, "kind")), "act"), "iri")) && kiyas(">", g, ob(f, "score")))) {
ata(f, "score", g)
floatAt(el, (yaz(g) + " gram"))
}
return Yok
}
val festWeigh_f = Fn { a_ -> festWeigh(a_.al(0), a_.al(1)) }

fun festRows(a0_: Any? = Yok): Any? {
var now: Any? = (if (a0_ === Yok) simdi() else a0_)
var f: Any? = ob(GAME, "fest")
var p: Any? = enk(1.0, ((say(now) - say(ob(f, "start"))) / (say(ob(f, "end")) - say(ob(f, "start")))))
return cm(diz(diz("Sen", ob(f, "score"), 1.0), Yay(cm(ob(f, "riv"), "map", Fn f542@{ a_ -> 
val p543: Any? = a_.al(0)
var n: Any? = sira(p543, 0)
var g: Any? = sira(p543, 1)
var i: Any? = a_.al(1)
return@f542 diz(n, yuvarla((if (es(ob(ob(FESTS, ob(f, "kind")), "act"), "iri")) (say(g) * enk(1.0, (0.55 + (say(p) * 0.6)))) else (say(g) * say(p)))), 0.0)
Yok }))), "sort", Fn f544@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f544 veya((say(ob(b, 1.0)) - say(ob(a, 1.0)))) { (say(ob(b, 2.0)) - say(ob(a, 2.0))) }
Yok })
}
val festRows_f = Fn { a_ -> festRows(a_.al(0)) }

fun festTable(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var rows: Any? = a0_
var unit: Any? = a1_
return ("<div class=\"rank\">" + yaz(cm(cm(rows, "map", Fn f545@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f545 ("<div class=\"" + (if (dogru(ob(r, 2.0))) "me" else "") + "\"><b>" + yaz(art(i, 1.0)) + "</b><span>" + yaz(ob(r, 0.0)) + "</span><em>" + yaz(cm(ob(r, 1.0), "toLocaleString", "tr-TR")) + " " + yaz(unit) + "</em></div>")
Yok }), "join", "")) + "</div>")
}
val festTable_f = Fn { a_ -> festTable(a_.al(0), a_.al(1)) }

fun showFest(): Any? {
playSystemBeep("click")
var f: Any? = ob(GAME, "fest")
if (!dogru(festOn())) {
return Yok
}
var D: Any? = ob(FESTS, ob(f, "kind"))
showModal(ob(D, "name"), ("<p>" + yaz(ob(D, "txt")) + "</p>" + yaz(festTable(festRows(), ob(D, "unit"))) + "<p>Kalan süre: <b>" + yaz(sureYaz((say(ob(f, "end")) - simdi()))) + "</b></p>"))
return Yok
}
val showFest_f = Fn { a_ -> showFest() }

fun festEnd(): Any? {
var f: Any? = ob(GAME, "fest")
ata(f, "done", true)
var D: Any? = ob(FESTS, ob(f, "kind"))
if (!dogru(ob(f, "score"))) {
toast(("<b>" + yaz(ob(D, "name")) + " bitti</b>Bu sefer katılmadın"))
return saveGame()
}
var rows: Any? = festRows(ob(f, "end"))
var r: Any? = Yok
r = cm(rows, "findIndex", Fn f546@{ a_ -> 
var x: Any? = a_.al(0)
return@f546 ob(x, 2.0)
Yok })
var gold: Any? = (yuvarla(((say(marketBase()) * say(ob(diz(40.0, 20.0, 10.0, 4.0), r))) / 10.0)) * 10.0)
var ex: Any? = ""
run {
var b: Any? = veya(ob(ob(ob(GAME, "book"), "fest"), ob(f, "kind"))) { ata(ob(ob(GAME, "book"), "fest"), ob(f, "kind"), nes("w", 0.0, "best", 0.0)) }
if (es(r, 0.0)) {
arttir(b, "w", 1.0, false)
}
if (kiyas(">", ob(f, "score"), ob(b, "best"))) {
ata(b, "best", ob(f, "score"))
}
}
if (es(r, 0.0)) {
arttir(ob(GAME, "stats"), "fests", 1.0, false)
var k: Any? = (if (dogru(kindOpen("beyaz"))) "beyaz" else "dag")
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), 10.0))
ex = (" ve 10 " + yaz(ob(ob(KINDS, k), "name")) + " tohumu")
}
addMoney(gold)
addXP(yuvarla((say(gold) / 4.0)))
saveGame()
whenFree(Fn f547@{ a_ -> 
playSystemBeep("high")
if (es(r, 0.0)) {
cm(G_World, "confetti")
}
showModal((if (es(r, 0.0)) "Şenliği Kazandın" else ("Şenlikte " + yaz(art(r, 1.0)) + ". oldun")), (yaz(festTable(rows, ob(D, "unit"))) + ("<p>Ödülün: <b>" + yaz(cm(gold, "toLocaleString", "tr-TR")) + " altın</b>" + yaz(ex) + "</p>")))
Yok })
return Yok
}
val festEnd_f = Fn { a_ -> festEnd() }

fun crowTick(): Any? {
var now: Any? = simdi()
if ((((dogru(busyTutorial()) || (say(ob(GAME, "areaLvl")) < 3.0)) || es(seasonIdx(), 3.0)) || dogru(ob(G_World, "placing")))) {
return Yok
}
if (!dogru(ob(GAME, "crowNext"))) {
ata(GAME, "crowNext", art(now, 120000.0))
}
if (kiyas("<", now, ob(GAME, "crowNext"))) {
return Yok
}
var n: Any? = cm(G_World, "crows", enk(6.0, (2.0 + kotlin.math.floor((say(ob(GAME, "totalCells")) / 12.0)))))
ata(GAME, "crowNext", art(now, (if (dogru(n)) (200000.0 + (rastgele() * 140000.0)) else 20000.0)))
if (dogru(n)) {
toast("<b>Kargalar geldi</b>Dokunup kovala, yoksa olgun çilekleri yerler")
caw()
}
return Yok
}
val crowTick_f = Fn { a_ -> crowTick() }

fun crowAte(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var t: Any? = ob(ob(GAME, "farm"), i)
if ((!dogru(t) || (!es(ob(t, "state"), 4.0)))) {
return Yok
}
helperMode = true
setTileState(i, 2.0)
helperMode = false
floatAt(cm(G_World, "cell", i), "Karga yedi")
updateUI()
return Yok
}
val crowAte_f = Fn { a_ -> crowAte(a_.al(0)) }

fun crowGone(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var by: Any? = a0_
var el: Any? = a1_
arttir(ob(GAME, "stats"), "crows", 1.0, false)
var x: Any? = art(4.0, ob(GAME, "areaLvl"))
if (es(by, "sen")) {
addXP(x)
floatAt(el, ("+" + yaz(x) + " XP"))
} else {
floatAt(el, "Kedi kovaladı")
}
caw()
updateUI()
return Yok
}
val crowGone_f = Fn { a_ -> crowGone(a_.al(0), a_.al(1)) }

fun caw(): Any? {
try {
if (((say(ob(ob(GAME, "settings"), "sfxVol")) <= 0.0) || (!es(ob(audioCtx, "state"), "running")))) {
return Yok
}
var t: Any? = ob(audioCtx, "currentTime")
var v: Any? = ((say(ob(ob(GAME, "settings"), "sfxVol")) / 100.0) * 0.05)
d548@ for (e548 in yinele(diz(0.0, 0.22))) {
var d: Any? = e548
var o: Any? = cm(audioCtx, "createOscillator")
var g: Any? = cm(audioCtx, "createGain")
var f: Any? = cm(audioCtx, "createBiquadFilter")
ata(o, "type", "sawtooth")
cm(ob(o, "frequency"), "setValueAtTime", 560.0, art(t, d))
cm(ob(o, "frequency"), "linearRampToValueAtTime", 390.0, art(art(t, d), 0.15))
ata(f, "type", "bandpass")
ata(ob(f, "frequency"), "value", 1100.0)
cm(ob(g, "gain"), "setValueAtTime", 0.0, art(t, d))
cm(ob(g, "gain"), "linearRampToValueAtTime", v, art(art(t, d), 0.02))
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.0, art(art(t, d), 0.16))
cm(o, "connect", f)
cm(f, "connect", g)
cm(g, "connect", ob(audioCtx, "destination"))
cm(o, "start", art(t, d))
cm(o, "stop", art(art(t, d), 0.18))
}
} catch (h549: Exception) {
val alt1: Any? = hata(h549)
}
return Yok
}
val caw_f = Fn { a_ -> caw() }

fun isFed(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (say(veya(ob(it, "fed")) { 0.0 }) > simdi())
}
val isFed_f = Fn { a_ -> isFed(a_.al(0)) }

fun coops(): Any? {
return cm(ob(GAME, "items"), "filter", Fn f550@{ a_ -> 
var i: Any? = a_.al(0)
return@f550 es(ob(i, "t"), "kumes")
Yok })
}
val coops_f = Fn { a_ -> coops() }

fun henGrow(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var now: Any? = simdi()
var end: Any? = enk(say(now), say(veya(ob(it, "fed")) { 0.0 }))
var from: Any? = veya(ob(it, "ht")) { now }
ata(it, "ht", now)
if (es(ob(it, "hs"), Yok)) {
ata(it, "hs", 0.0)
ata(it, "hg", 0.0)
}
if (kiyas(">=", ob(it, "hs"), HEN_MAX)) {
ata(it, "hg", 0.0)
return Yok
}
if (kiyas(">", end, from)) {
ata(it, "hg", art(ob(it, "hg"), (say(end) - say(from))))
}
d551@ while ((kiyas(">=", ob(it, "hg"), HEN_MS) && kiyas("<", ob(it, "hs"), HEN_MAX))) {
ata(it, "hg", say(ob(it, "hg")) - (say(HEN_MS)))
arttir(it, "hs", 1.0, false)
}
return Yok
}
val henGrow_f = Fn { a_ -> henGrow(a_.al(0)) }

fun henTake(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var el: Any? = a1_
if ((!dogru(it) || !(say(ob(it, "hs")) > 0.0))) {
return Yok
}
var n: Any? = ob(it, "hs")
ata(it, "hs", 0.0)
ata(ob(GAME, "inventory"), "tavuk", art(veya(ob(ob(GAME, "inventory"), "tavuk")) { 0.0 }, n))
playSystemBeep("coin")
run {
var i: Any? = 0.0
d552@ while (kiyas("<", i, n)) {
val i_d552: Any? = i
sonra(Fn f553@{ a_ -> 
return@f553 flyBerry(el, "tavuk")
Yok }, (say(i_d552) * 80.0))
i = say(i) + 1.0
}
}
floatAt(el, ("+" + yaz(n) + " tavuk"))
updateUI()
saveGame()
renderFarmShop()
return Yok
}
val henTake_f = Fn { a_ -> henTake(a_.al(0), a_.al(1)) }

fun henLeft(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if ((dogru(isFed(it)) && kiyas("<", ob(it, "hs"), HEN_MAX))) (say(HEN_MS) - say(veya(ob(it, "hg")) { 0.0 })) else 0.0)
}
val henLeft_f = Fn { a_ -> henLeft(a_.al(0)) }

fun feedItem(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var at: Any? = a1_
var now: Any? = simdi()
if ((dogru(isFed(it)) && ((say(ob(it, "fed")) - say(now)) > (say(FED_MS) * 2.0)))) {
playSystemBeep("click")
return floatAt(at, "Karnı tok")
}
if (!(say(ob(ob(GAME, "inventory"), "balik")) > 0.0)) {
playSystemBeep("error")
return floatAt(at, (if (dogru(countItem("golet"))) "Balık lazım, gölete git" else "Balık lazım"))
}
if (es(ob(it, "t"), "kumes")) {
henGrow(it)
}
arttir(ob(GAME, "inventory"), "balik", -1.0, false)
ata(it, "fed", art(enb(say(now), say(veya(ob(it, "fed")) { 0.0 })), FED_MS))
arttir(ob(GAME, "stats"), "feeds", 1.0, false)
raceHit("hayvan")
playSystemBeep("coin")
floatAt(at, (if (es(ob(it, "t"), "kedievi")) "Miyav, teşekkürler" else "Gıt gıt, afiyetle"))
updateUI()
saveGame()
return Yok
}
val feedItem_f = Fn { a_ -> feedItem(a_.al(0), a_.al(1)) }

fun henTick(): Any? {
var now: Any? = simdi()
cm(coops(), "forEach", henGrow_f)
if (kiyas("<", now, henT)) {
return Yok
}
henT = art(now, 12000.0)
d554@ for (e554 in yinele(ob(GAME, "items"))) {
var it: Any? = e554
if ((es(ob(it, "t"), "kumes") && dogru(isFed(it)))) {
var i: Any? = Yok
i = cm(ob(GAME, "farm"), "findIndex", Fn f555@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f555 ve(es(ob(t, "state"), 1.0)) { cm(G_World, "inRange", it, i) }
Yok })
if ((say(i) < 0.0)) {
continue@d554
}
cm(G_World, "henTo", it, i)
sonra(Fn f556@{ a_ -> 
if ((dogru(ob(ob(GAME, "farm"), i)) && es(ob(ob(ob(GAME, "farm"), i), "state"), 1.0))) {
helperDo("temizlikci", i)
floatAt(cm(G_World, "cell", i), "Tavuk temizledi")
}
Yok }, 2600.0)
}
}
return Yok
}
val henTick_f = Fn { a_ -> henTick() }

fun baitMs(): Any? {
return (if (dogru(perkOn("nuri"))) 45000.0 else 90000.0)
}
val baitMs_f = Fn { a_ -> baitMs() }

fun baits(): Any? {
var b: Any? = veya(ob(GAME, "bait")) { ata(GAME, "bait", nes("n", BAIT_MAX, "t", simdi())) }
var now: Any? = simdi()
var g: Any? = kotlin.math.floor(((say(now) - say(ob(b, "t"))) / say(baitMs())))
if ((say(g) > 0.0)) {
ata(b, "n", enk(say(BAIT_MAX), say(art(ob(b, "n"), g))))
ata(b, "t", art(ob(b, "t"), (say(g) * say(baitMs()))))
}
if (kiyas(">=", ob(b, "n"), BAIT_MAX)) {
ata(b, "t", now)
}
return ob(b, "n")
}
val baits_f = Fn { a_ -> baits() }

fun pnd(): Any? {
return ata(GAME, "pond", genel("Object.assign", nes("net", 0.0, "deep", 0.0, "skip", 0.0, "at", 0.0), ob(GAME, "pond")))
}
val pnd_f = Fn { a_ -> pnd() }

fun clamp(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var v: Any? = a0_
var a: Any? = a1_
var b: Any? = a2_
return (if (kiyas("<", v, a)) a else (if (kiyas(">", v, b)) b else v))
}
val clamp_f = Fn { a_ -> clamp(a_.al(0), a_.al(1), a_.al(2)) }
