// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun showFarmLevel(): Any? {
playSystemBeep("click")
var l: Any? = ob(GAME, "areaLvl")
var n: Any? = ob(FARM_AREAS, l)
var news: Any? = (if (dogru(n)) newsHTML(art(l, 1.0)) else "")
showModal(("<span class=\"lv-b\"><svg viewBox=\"0 0 100 96\"><path d=\"M50 3l14 29 32 4-23 22 6 32-29-16-29 16 6-32L4 36l32-4z\"/></svg><b>" + yaz(l) + "</b></span>Çiftlik Seviyesi"), ("<div class=\"lv\">" + yaz((if (dogru(n)) xpBar(ob(ob(FARM_AREAS, (say(l) - 1.0)), "xp"), ob(n, "xp")) else "<p class=\"lv-max\">En yüksek seviyedesin, haritanın tamamı senin.</p>")) + "<div class=\"lv-a\">" + yaz(miniMap(l)) + "<div><div class=\"now\"><small>Açık alan</small><b>" + yaz(cm(areaText(l), "replace", "x", " x ")) + "</b></div>" + (if (dogru(n)) ("<div class=\"nx\"><small>Seviye " + yaz(art(l, 1.0)) + "</small><b>" + yaz(cm(areaText(art(l, 1.0)), "replace", "x", " x ")) + "</b><em>Orman geri çekilir</em></div>") else "") + "</div></div>" + (if (dogru(news)) ("<h4>Seviye " + yaz(art(l, 1.0)) + " ile gelecekler</h4><div class=\"lv-n\">" + yaz(news) + "</div>") else "") + "<div class=\"lv-r\">" + yaz(cm(cm(FARM_AREAS, "map", Fn f783@{ a_ -> 
var a: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f783 ("<i class=\"" + (if (kiyas("<", art(i, 1.0), l)) "ok" else (if (es(art(i, 1.0), l)) "on" else "")) + "\">" + yaz(art(i, 1.0)) + "</i>")
Yok }), "join", "")) + "</div></div>"), diz(nes("text", "Tamam", "bg", "#35a04c")))
return Yok
}
val showFarmLevel_f = Fn { a_ -> showFarmLevel() }

fun showLandLimitInfo(): Any? {
playSystemBeep("click")
var m: Any? = getMaxLand()
var c: Any? = ob(GAME, "totalCells")
var free: Any? = enb(0.0, (say(m) - say(c)))
var nx: Any? = art(m, 5.0)
var can: Any? = ((say(free) > 0.0) && kiyas(">=", ob(GAME, "money"), landCost))
showModal("Arazilerin", ("<div class=\"lv\"><div class=\"ld-g\">" + yaz(cm(genel("Array.from", nes("length", 100.0), Fn f784@{ a_ -> 
var alt1: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f784 ("<i class=\"" + (if (kiyas("<", i, c)) "own" else (if (kiyas("<", i, m)) "free" else (if (kiyas("<", i, nx)) "next" else ""))) + "\"></i>")
Yok }), "join", "")) + "</div><div class=\"ld-c\"><div class=\"own\"><b>" + yaz(c) + "</b><small>Senin</small></div><div class=\"free\"><b>" + yaz(free) + "</b><small>Alabilirsin</small></div><div class=\"lock\"><b>" + yaz((100.0 - say(m))) + "</b><small>Kilitli</small></div></div>" + (if ((say(m) < 100.0)) ("<h4>Sıradaki 5 arazi hakkı</h4>" + yaz(xpBar((if ((say(m) <= 5.0)) 0.0 else landNeed(m)), landNeed(nx)))) else "<p class=\"lv-max\">Bütün arazi haklarını kazandın.</p>") + "</div>"), diz(nes("text", (if (dogru(free)) "Kapat" else "Tamam"), "bg", (if (dogru(free)) "#7c8a83" else "#35a04c")), Yay((if (dogru(free)) diz(nes("text", ("Arazi al " + yaz(fmtN(landCost))), "bg", (if (dogru(can)) "#35a04c" else "#a9b5ae"), "fn", Fn f785@{ a_ -> 
if (kiyas("<", ob(GAME, "money"), landCost)) {
playSystemBeep("error")
return@f785 toast("<b>Altın yetmiyor</b>Tezgâhta satış yapıp biriktir")
}
cm(G_World, "closeSheet")
cm(G_World, "startLand")
Yok })) else diz()))))
return Yok
}
val showLandLimitInfo_f = Fn { a_ -> showLandLimitInfo() }

fun isFree(): Any? {
return (((((((((!dogru(dlgOpen()) && !dogru(fish)) && !dogru(ob(CT, "on"))) && !dogru(ob(G_World, "placing"))) && !dogru(ob(G_World, "obSel"))) && !dogru(cm(ob(ob(G_document, "body"), "classList"), "contains", "sheet-open"))) && !dogru(cm(ob(ob(G_document, "body"), "classList"), "contains", "finale"))) && !dogru(cm(ob(cm(G_document, "getElementById", "custom-modal"), "classList"), "contains", "open"))) && !dogru(cm(G_document, "querySelector", ".header-dropdown.visible"))) && !dogru(busyTutorial()))
}
val isFree_f = Fn { a_ -> isFree() }

fun later(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("later", a0_, a1_)
val later_f = Fn { a_ -> later(a_.al(0), a_.al(1)) }

fun introTick(): Any? {
if (kiyas(">=", ob(GAME, "introLvl"), ob(GAME, "areaLvl"))) {
introT = 0.0
return Yok
}
var n: Any? = art(ob(GAME, "introLvl"), 1.0)
if (!dogru(ob(INTROS, n))) {
ata(GAME, "introLvl", n)
return Yok
}
if ((!dogru(isFree()) || dogru(guiding()))) {
return Yok
}
if (!dogru(introT)) {
introT = simdi()
return Yok
}
if (((simdi() - say(introT)) < 2600.0)) {
return Yok
}
introT = 0.0
ata(GAME, "introLvl", n)
dialog(ob(ob(INTROS, n), "s"), null, Fn f786@{ a_ -> 
var g: Any? = cm(ob(INTROS, n), "g")
toast(("<b>Yeni: " + yaz(ob(UNLOCKS, n)) + "</b>Hediye: " + yaz(g)))
updateUI()
saveGame()
Yok })
return Yok
}
val introTick_f = Fn { a_ -> introTick() }

fun findLetter(a0_: Any? = Yok): Any? {
var n: Any? = a0_
if (dogru(cm(ob(ob(GAME, "book"), "letters"), "includes", n))) {
return Yok
}
cm(ob(ob(GAME, "book"), "letters"), "push", n)
cm(ob(ob(GAME, "book"), "letters"), "sort", Fn f787@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f787 (say(a) - say(b))
Yok })
saveGame()
later(Fn f788@{ a_ -> 
playSystemBeep("high")
dialog(diz(ob(LETTERS, n)), null, Fn f789@{ a_ -> 
return@f789 toast(("<b>Kayıp mektup " + yaz(say(ob(ob(ob(GAME, "book"), "letters"), "length"))) + "/8</b>Koleksiyon defterine eklendi"))
Yok })
Yok }, 500.0)
return Yok
}
val findLetter_f = Fn { a_ -> findLetter(a_.al(0)) }

fun digFind(a0_: Any? = Yok): Any? {
var at: Any? = a0_
if ((say(ob(GAME, "areaLvl")) < 3.0)) {
return Yok
}
ata(ob(GAME, "book"), "luck", (bit("|", say(ob(ob(GAME, "book"), "luck")), 0.0) + 1.0))
var i: Any? = bit("|", say(ob(ob(GAME, "book"), "seq")), 0.0)
var more: Any? = (say(i) < say(ob(FIND_SEQ, "length")))
if ((rastgele() > (if (dogru(more)) (0.25 + (0.25 * say(ob(ob(GAME, "book"), "luck")))) else 0.3))) {
return Yok
}
if ((!dogru(more) && dogru(cm(ob(GAME, "obstacles"), "some", Fn f790@{ a_ -> 
var o: Any? = a_.al(0)
return@f790 es(ob(o, "t"), "hazine")
Yok })))) {
return Yok
}
ata(ob(GAME, "book"), "luck", 0.0)
var f: Any? = (if (dogru(more)) ob(FIND_SEQ, i) else "M")
if ((es(f, "M") && (say(ob(ob(GAME, "book"), "map")) >= 4.0))) {
return Yok
}
if (dogru(more)) {
ata(ob(GAME, "book"), "seq", art(i, 1.0))
}
if (es(ob(f, 0.0), "L")) {
return findLetter(say(cm(f, "slice", 1.0)))
}
arttir(ob(GAME, "book"), "map", 1.0, false)
floatAt(at, "Harita parçası")
toast(("<b>Harita parçası " + yaz(ob(ob(GAME, "book"), "map")) + "/4</b>" + (if ((say(ob(ob(GAME, "book"), "map")) < 4.0)) "Engellerin altına bakmaya devam et" else "Harita tamam, hazinenin yeri işaretlendi")))
if ((say(ob(ob(GAME, "book"), "map")) >= 4.0)) {
arttir(ob(GAME, "stats"), "maps", 1.0, false)
}
saveGame()
return Yok
}
val digFind_f = Fn { a_ -> digFind(a_.al(0)) }

fun treasureTick(): Any? {
if ((((say(ob(ob(GAME, "book"), "map")) >= 4.0) && !dogru(cm(ob(GAME, "obstacles"), "some", Fn f791@{ a_ -> 
var o: Any? = a_.al(0)
return@f791 es(ob(o, "t"), "hazine")
Yok }))) && dogru(cm(G_World, "addOb", "hazine")))) {
saveGame()
}
return Yok
}
val treasureTick_f = Fn { a_ -> treasureTick() }

fun openChest(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var at: Any? = a0_
var cx: Any? = a1_
var cz: Any? = a2_
var first: Any? = !dogru(ob(ob(GAME, "stats"), "treasure"))
var gold: Any? = (yuvarla(((say(marketBase()) * (if (dogru(first)) 150.0 else 60.0)) / 10.0)) * 10.0)
arttir(ob(GAME, "stats"), "treasure", 1.0, false)
ata(ob(GAME, "book"), "map", 0.0)
addMoney(gold)
ata(ob(GAME, "seeds"), "beyaz", art(ob(ob(GAME, "seeds"), "beyaz"), 5.0))
ata(ob(GAME, "seeds"), "dag", art(ob(ob(GAME, "seeds"), "dag"), 5.0))
cm(G_World, "confetti")
cm(G_World, "chest", cx, cz)
playSystemBeep("high")
saveGame()
var fin: Any? = Yok
fin = Fn f792@{ a_ -> 
return@f792 toast(("<b>Hazine bulundu</b>+" + yaz(cm(gold, "toLocaleString", "tr-TR")) + " altın, 5 dağ ve 5 beyaz çilek tohumu"))
Yok }
if (dogru(first)) {
cm(ob(ob(GAME, "book"), "letters"), "push", 8.0)
later(Fn f793@{ a_ -> 
return@f793 dialog(diz(diz("ben", "Sandığın içinde altınların üstünde bir kâğıt var."), ob(LETTERS, 8.0)), null, fin)
Yok }, 900.0)
} else {
cal(fin)
}
return Yok
}
val openChest_f = Fn { a_ -> openChest(a_.al(0), a_.al(1), a_.al(2)) }

fun renderBook(): Any? {
var B: Any? = ob(GAME, "book")
var cell: Any? = Yok
cell = Fn f806@{ a_ -> 
var ok: Any? = a_.al(0)
var pic: Any? = a_.al(1)
var t: Any? = a_.al(2)
var sub: Any? = a_.al(3)
return@f806 ("<div class=\"bk " + (if (dogru(ok)) "" else "no") + "\">" + yaz(pic) + "<b>" + yaz((if (dogru(ok)) t else "???")) + "</b><small>" + yaz(sub) + "</small></div>")
Yok }
var head: Any? = Yok
head = Fn f807@{ a_ -> 
var id: Any? = a_.al(0)
var S: Any? = ob(BOOK_SETS, id)
var a: Any? = cm(S, "all")
var h: Any? = cm(S, "have")
var got: Any? = ob(ob(B, "got"), id)
return@f807 ("<div class=\"bkh\"><h3>" + yaz(ob(S, "name")) + " " + yaz(h) + "/" + yaz(a) + "</h3>" + (if (dogru(got)) "<span>Ödül alındı</span>" else (if (kiyas(">=", h, a)) ("<button class=\"buy\" onclick=\"claimBook('" + yaz(id) + "')\">Ödülü al</button>") else ("<span>Ödül: " + yaz(ob(S, "rw")) + "</span>"))) + "</div>")
Yok }
var kg: Any? = Yok
kg = Fn f808@{ a_ -> 
var v: Any? = a_.al(0)
return@f808 (yaz(cm(yaz(v), "replace", ".", ",")) + " kg")
Yok }
var map: Any? = Yok
map = cm(cm(diz(0.0, 1.0, 2.0, 3.0), "map", Fn f809@{ a_ -> 
var i: Any? = a_.al(0)
return@f809 ("<path d=\"" + yaz(ob(diz("M2 2h46v14q8 4 0 8v24H34q-4-8-8 0H2z", "M52 2h46v46H74q-4-8-8 0H52V24q8-4 0-8z", "M2 52h24q4-8 8 0h14v14q8 4 0 8v24H2z", "M52 52h14q4-8 8 0h24v46H52V74q8-4 0-8z"), i)) + "\" fill=\"" + (if (kiyas("<", i, ob(B, "map"))) "#e8c98a" else "#d9ccb4") + "\" stroke=\"#8a5a30\" stroke-width=\"1.200\" opacity=\"" + yaz((if (kiyas("<", i, ob(B, "map"))) 1.0 else 0.45)) + "\"/>")
Yok }), "join", "")
setHTML("book-list", ((((((((((((((yaz(cal(head, "fish")) + "<div class=\"bkg\">") + yaz(cm(cm(cm(FISH, "filter", Fn f810@{ a_ -> 
var f: Any? = a_.al(0)
return@f810 ob(f, "kg")
Yok }), "map", Fn f811@{ a_ -> 
var f: Any? = a_.al(0)
var e: Any? = ob(ob(B, "fish"), ob(f, "n"))
return@f811 cal(cell, e, fishPic(f, !dogru(e)), ob(f, "n"), (if (dogru(e)) ("" + yaz(ob(e, "n")) + " adet, " + yaz(cal(kg, ob(e, "kg")))) else (if ((!es(ob(f, "s"), Yok))) (yaz(ob(ob(SEASONS, ob(f, "s")), "name")) + " balığı") else "Her mevsim")))
Yok }), "join", ""))) + "</div>") + yaz(cal(head, "berry"))) + "<div class=\"bkg\">") + yaz(cm(cm(diz("cilek", "dag", "beyaz", "altin"), "map", Fn f812@{ a_ -> 
var k: Any? = a_.al(0)
var e: Any? = ob(ob(B, "berry"), k)
var i: Any? = ob(ITEMS_INFO, (if (es(k, "cilek")) "strawberry" else k))
return@f812 cal(cell, e, ob(i, "icon"), ob(i, "name"), (if (dogru(e)) ("" + yaz(fmtN(ob(e, "n"))) + " hasat, en irisi " + yaz(ob(e, "g")) + " gr") else (if (dogru(ob(KINDS, k))) kindLock(k) else "Hasat et")))
Yok }), "join", ""))) + "</div>") + yaz(cal(head, "fest"))) + "<div class=\"bkg\">") + yaz(cm(cm(FESTS, "map", Fn f813@{ a_ -> 
var f: Any? = a_.al(0)
var i: Any? = a_.al(1)
var e: Any? = ob(ob(B, "fest"), i)
return@f813 cal(cell, ve(e) { ob(e, "w") }, svgI("trophy"), ob(f, "name"), (if (dogru(e)) ("" + yaz(ob(e, "w")) + " kupa, rekor " + yaz(fmtN(ob(e, "best"))) + " " + yaz(ob(f, "unit"))) else (yaz(ob(ob(SEASONS, i), "name")) + " sonunda")))
Yok }), "join", ""))) + "</div>") + yaz(cal(head, "let"))) + ("<div class=\"bkm\"><svg viewBox=\"0 0 100 100\">" + yaz(map) + (if ((say(ob(B, "map")) >= 4.0)) "<path d=\"M44 44l12 12M56 44l-12 12\" stroke=\"#c62828\" stroke-width=\"5\" stroke-linecap=\"round\"/>" else "") + "</svg><div><b>Hazine haritası " + yaz(ob(B, "map")) + "/4</b><small>" + (if ((say(ob(B, "map")) >= 4.0)) "Hazinenin yeri haritada işaretli, dokunup kaz." else "Mektuplar ve harita parçaları engellerin altından çıkar.") + " Bulunan hazine: " + yaz(ob(ob(GAME, "stats"), "treasure")) + "</small></div></div>")) + yaz(cm(cm(diz(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0), "map", Fn f814@{ a_ -> 
var n: Any? = a_.al(0)
return@f814 (if (dogru(cm(ob(B, "letters"), "includes", n))) ("<button class=\"letter\" onclick=\"dialog([LETTERS[" + yaz(n) + "]],null,()=>switchView('book'))\"><b>" + yaz(n) + ". mektup</b>" + yaz(cm(ob(ob(LETTERS, n), 1.0), "slice", 0.0, 46.0)) + "...</button>") else ("<div class=\"letter no\"><b>" + yaz(n) + ". mektup</b>" + (if (es(n, 7.0)) "Göletin dibinde bir yerde" else (if (es(n, 8.0)) "Hazine sandığında" else "Toprağın altında")) + "</div>"))
Yok }), "join", ""))))
return Yok
}
val renderBook_f = Fn { a_ -> renderBook() }

fun claimBook(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var S: Any? = ob(BOOK_SETS, id)
if ((dogru(ob(ob(ob(GAME, "book"), "got"), id)) || kiyas("<", cm(S, "have"), cm(S, "all")))) {
return Yok
}
ata(ob(ob(GAME, "book"), "got"), id, 1.0)
addMoney(ob(S, "gold"))
playSystemBeep("high")
toast(("<b>" + yaz(ob(S, "name")) + " tamamlandı</b>" + yaz(ob(S, "rw")) + " ve " + yaz(cm(ob(S, "gold"), "toLocaleString", "tr-TR")) + " altın"))
renderBook()
saveGame()
return Yok
}
val claimBook_f = Fn { a_ -> claimBook(a_.al(0)) }

fun auInit(): Any? {
if (dogru(ob(AU, "bus"))) {
return Yok
}
var A: Any? = audioCtx
ata(AU, "bus", cm(A, "createGain"))
ata(ob(ob(AU, "bus"), "gain"), "value", 0.0)
ata(AU, "comp", cm(A, "createDynamicsCompressor"))
ata(ob(ob(AU, "comp"), "threshold"), "value", (-16.0))
cm(ob(AU, "bus"), "connect", ob(AU, "comp"))
cm(ob(AU, "comp"), "connect", ob(A, "destination"))
var n: Any? = kotlin.math.floor((say(ob(A, "sampleRate")) * 1.7))
var ir: Any? = cm(A, "createBuffer", 2.0, n, ob(A, "sampleRate"))
run {
var c: Any? = 0.0
d822@ while ((say(c) < 2.0)) {
var d: Any? = cm(ir, "getChannelData", c)
run {
var i: Any? = 0.0
d823@ while (kiyas("<", i, n)) {
ata(d, i, (((rastgele() * 2.0) - 1.0) * us((1.0 - (say(i) / say(n))), 2.8)))
i = say(i) + 1.0
}
}
c = say(c) + 1.0
}
}
ata(AU, "rev", cm(A, "createConvolver"))
ata(ob(AU, "rev"), "buffer", ir)
ata(AU, "wet", cm(A, "createGain"))
ata(ob(ob(AU, "wet"), "gain"), "value", 0.22)
cm(ob(AU, "rev"), "connect", ob(AU, "wet"))
cm(ob(AU, "wet"), "connect", ob(AU, "bus"))
ata(AU, "amb", cm(A, "createGain"))
cm(ob(AU, "amb"), "connect", ob(A, "destination"))
return Yok
}
val auInit_f = Fn { a_ -> auInit() }

fun hz(a0_: Any? = Yok): Any? {
var m: Any? = a0_
return (440.0 * us(2.0, ((say(m) - 69.0) / 12.0)))
}
val hz_f = Fn { a_ -> hz(a_.al(0)) }

fun voice(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? {
var f: Any? = a0_
var t: Any? = a1_
var len: Any? = a2_
var vol: Any? = a3_
var type: Any? = a4_
var o: Any? = (if (a5_ === Yok) nes() else a5_)
var A: Any? = audioCtx
var os: Any? = cm(A, "createOscillator")
var g: Any? = cm(A, "createGain")
ata(os, "type", type)
ata(ob(os, "frequency"), "value", f)
if (dogru(ob(o, "det"))) {
ata(ob(os, "detune"), "value", ob(o, "det"))
}
cm(ob(g, "gain"), "setValueAtTime", 0.0, t)
cm(ob(g, "gain"), "linearRampToValueAtTime", vol, art(t, veya(ob(o, "a")) { 0.008 }))
if (dogru(ob(o, "hold"))) {
cm(ob(g, "gain"), "setValueAtTime", vol, art(t, (say(len) * 0.6)))
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.0, art(t, len))
} else {
cm(ob(g, "gain"), "exponentialRampToValueAtTime", ((say(vol) * 0.002) + 0.00001), art(t, len))
}
var out: Any? = g
if (dogru(ob(o, "lp"))) {
var q: Any? = cm(A, "createBiquadFilter")
ata(q, "type", "lowpass")
ata(ob(q, "frequency"), "value", ob(o, "lp"))
cm(g, "connect", q)
out = q
}
cm(os, "connect", g)
cm(out, "connect", ob(AU, "bus"))
if (dogru(ob(o, "rev"))) {
cm(out, "connect", ob(AU, "rev"))
}
cm(os, "start", t)
cm(os, "stop", art(art(t, len), 0.05))
return Yok
}
val voice_f = Fn { a_ -> voice(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun drum(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var t: Any? = a0_
var low: Any? = a1_
var A: Any? = audioCtx
var o: Any? = cm(A, "createOscillator")
var g: Any? = cm(A, "createGain")
cm(ob(o, "frequency"), "setValueAtTime", (if (dogru(low)) 130.0 else 420.0), t)
cm(ob(o, "frequency"), "exponentialRampToValueAtTime", (if (dogru(low)) 58.0 else 300.0), art(t, 0.1))
cm(ob(g, "gain"), "setValueAtTime", (if (dogru(low)) 0.3 else 0.09), t)
cm(ob(g, "gain"), "exponentialRampToValueAtTime", 0.001, art(t, (if (dogru(low)) 0.22 else 0.07)))
cm(o, "connect", g)
cm(g, "connect", ob(AU, "bus"))
cm(o, "start", t)
cm(o, "stop", art(t, 0.25))
return Yok
}
val drum_f = Fn { a_ -> drum(a_.al(0), a_.al(1)) }

fun wantSong(): Any? {
return (if ((dogru(cm(ob(ob(G_document, "body"), "classList"), "contains", "finale")) || dogru(festOn()))) 4.0 else seasonIdx())
}
val wantSong_f = Fn { a_ -> wantSong() }

fun songStep(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok): Any? {
var S: Any? = a0_
var i: Any? = a1_
var t: Any? = a2_
var dt: Any? = a3_
var dark: Any? = a4_
var rest: Any? = a5_
var bar: Any? = bit(">>", say(i), 3.0)
var q: Any? = bit("&", say(i), 7.0)
var c: Any? = ob(ob(S, "ch"), bar)
var n: Any? = ob(ob(S, "mel"), i)
if (((!es(n, null)) && !dogru(rest))) {
var f: Any? = hz(art(art(ob(S, "root"), 12.0), n))
var v: Any? = (if (dogru(dark)) 0.085 else 0.13)
if (dogru(ob(S, "bell"))) {
voice(f, t, 2.2, v, "sine", nes("rev", 1.0))
voice((say(f) * 2.76), t, 0.8, (say(v) * 0.22), "sine", nes("rev", 1.0))
} else {
voice(f, t, 0.95, v, "triangle", nes("rev", 1.0))
voice((say(f) * 2.0), t, 0.4, (say(v) * 0.28), "sine", nes("rev", 1.0))
}
}
if (!(dogru(dark) && dogru((say(q) % 2.0)))) {
voice(hz(art(ob(S, "root"), ob(c, ob(diz(0.0, 1.0, 2.0, 1.0, 0.0, 2.0, 1.0, 2.0), q)))), t, 0.5, (if (dogru(dark)) 0.035 else 0.05), "triangle", nes("lp", 1500.0, "rev", 1.0))
}
if ((es(q, 0.0) || es(q, 4.0))) {
voice(hz(art((say(ob(S, "root")) - 24.0), (if (dogru(q)) (say(ob(c, 2.0)) - (if ((say(ob(c, 2.0)) > 6.0)) 12.0 else 0.0)) else ob(c, 0.0)))), t, (say(dt) * 3.6), 0.15, "sine")
}
if (es(q, 0.0)) {
d824@ for (e824 in yinele(c)) {
var k: Any? = e824
d825@ for (e825 in yinele(diz((-7.0), 7.0))) {
var d: Any? = e825
voice(hz(art(ob(S, "root"), k)), t, (say(dt) * 8.2), 0.012, "sawtooth", nes("det", d, "lp", (if (dogru(dark)) 420.0 else 680.0), "a", (say(dt) * 2.0), "hold", 1.0, "rev", 1.0))
}
}
}
if (dogru(ob(S, "drum"))) {
if ((es(q, 0.0) || es(q, 3.0))) {
drum(t, 1.0)
}
if (((es(q, 2.0) || es(q, 5.0)) || es(q, 6.0))) {
drum(t, 0.0)
}
}
return Yok
}
val songStep_f = Fn { a_ -> songStep(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5)) }

fun musicTick(): Any? {
if ((!dogru(ob(AU, "on")) || (!es(ob(audioCtx, "state"), "running")))) {
return Yok
}
var v: Any? = ((say(ob(ob(GAME, "settings"), "musicVol")) / 100.0) * 0.85)
cm(ob(ob(AU, "bus"), "gain"), "setTargetAtTime", v, ob(audioCtx, "currentTime"), 0.15)
if (kiyas("<", ob(AU, "next"), ob(audioCtx, "currentTime"))) {
ata(AU, "next", art(ob(audioCtx, "currentTime"), 0.08))
}
d826@ while (kiyas("<", ob(AU, "next"), art(ob(audioCtx, "currentTime"), 0.45))) {
if (es((say(ob(AU, "step")) % 8.0), 0.0)) {
var w: Any? = wantSong()
if ((!es(w, ob(AU, "song")))) {
ata(AU, "song", w)
ata(AU, "step", 0.0)
ata(AU, "bar", 0.0)
}
}
var S: Any? = ob(SONGS, ob(AU, "song"))
var dt: Any? = (30.0 / say(ob(S, "bpm")))
songStep(S, ob(AU, "step"), ob(AU, "next"), dt, (say(cm(G_World, "night")) > 0.5), (es((say(ob(AU, "bar")) % 3.0), 2.0) && !dogru(ob(S, "drum"))))
ata(AU, "next", art(ob(AU, "next"), dt))
if ((arttir(AU, "step", 1.0, true) >= 64.0)) {
ata(AU, "step", 0.0)
arttir(AU, "bar", 1.0, false)
}
}
return Yok
}
val musicTick_f = Fn { a_ -> musicTick() }

fun startMusicLoop(): Any? {
auInit()
ata(AU, "on", true)
isMusicPlaying = true
if (!dogru(ob(AU, "t"))) {
ata(AU, "t", surekli(musicTick_f, 110.0))
}
return Yok
}
val startMusicLoop_f = Fn { a_ -> startMusicLoop() }

fun stopMusicLoop(): Any? {
ata(AU, "on", false)
isMusicPlaying = false
if (dogru(ob(AU, "bus"))) {
cm(ob(ob(AU, "bus"), "gain"), "setTargetAtTime", 0.0, ob(audioCtx, "currentTime"), 0.1)
}
return Yok
}
val stopMusicLoop_f = Fn { a_ -> stopMusicLoop() }

fun chirp(): Any? {
var A: Any? = audioCtx
var t0: Any? = art(ob(A, "currentTime"), 0.02)
var p: Any? = cm(A, "createStereoPanner")
var n: Any? = (2.0 + kotlin.math.floor((rastgele() * 5.0)))
var b: Any? = (2300.0 + (rastgele() * 2200.0))
var up: Any? = (rastgele() < 0.5)
ata(ob(p, "pan"), "value", ((rastgele() * 1.6) - 0.8))
cm(p, "connect", ob(AU, "amb"))
var vol: Any? = (0.02 + (rastgele() * 0.03))
var gap: Any? = (0.09 + (rastgele() * 0.09))
run {
var i: Any? = 0.0
d827@ while (kiyas("<", i, n)) {
var o: Any? = cm(A, "createOscillator")
var g: Any? = cm(A, "createGain")
var t: Any? = art(t0, (say(i) * say(gap)))
var f: Any? = (say(b) * (1.0 + ((say(i) % 2.0) * 0.16)))
cm(ob(o, "frequency"), "setValueAtTime", f, t)
cm(ob(o, "frequency"), "exponentialRampToValueAtTime", (say(f) * (if (dogru(up)) 1.35 else 0.72)), art(t, (say(gap) * 0.7)))
cm(ob(g, "gain"), "setValueAtTime", 0.0, t)
cm(ob(g, "gain"), "linearRampToValueAtTime", vol, art(t, 0.012))
cm(ob(g, "gain"), "exponentialRampToValueAtTime", 0.0004, art(t, (say(gap) * 0.85)))
cm(o, "connect", g)
cm(g, "connect", p)
cm(o, "start", t)
cm(o, "stop", art(t, gap))
i = say(i) + 1.0
}
}
return Yok
}
val chirp_f = Fn { a_ -> chirp() }

fun cricket(): Any? {
var A: Any? = audioCtx
var t0: Any? = art(ob(A, "currentTime"), 0.02)
var p: Any? = cm(A, "createStereoPanner")
var f: Any? = (4100.0 + (rastgele() * 500.0))
ata(ob(p, "pan"), "value", ((rastgele() * 1.8) - 0.9))
cm(p, "connect", ob(AU, "amb"))
run {
var i: Any? = 0.0
d828@ while ((say(i) < 3.0)) {
var o: Any? = cm(A, "createOscillator")
var g: Any? = cm(A, "createGain")
var t: Any? = art(t0, (say(i) * 0.055))
ata(ob(o, "frequency"), "value", f)
cm(ob(g, "gain"), "setValueAtTime", 0.0, t)
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.012, art(t, 0.01))
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.0, art(t, 0.042))
cm(o, "connect", g)
cm(g, "connect", p)
cm(o, "start", t)
cm(o, "stop", art(t, 0.05))
i = say(i) + 1.0
}
}
return Yok
}
val cricket_f = Fn { a_ -> cricket() }

fun owl(): Any? {
var A: Any? = audioCtx
var t0: Any? = art(ob(A, "currentTime"), 0.02)
d829@ for (e829 in yinele(diz(diz(0.0, 0.22), diz(0.4, 0.5)))) {
val p830: Any? = e829
var d: Any? = sira(p830, 0)
var l: Any? = sira(p830, 1)
var o: Any? = cm(A, "createOscillator")
var g: Any? = cm(A, "createGain")
cm(ob(o, "frequency"), "setValueAtTime", 390.0, art(t0, d))
cm(ob(o, "frequency"), "linearRampToValueAtTime", 345.0, art(art(t0, d), l))
cm(ob(g, "gain"), "setValueAtTime", 0.0, art(t0, d))
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.045, art(art(t0, d), 0.06))
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.0, art(art(t0, d), l))
cm(o, "connect", g)
cm(g, "connect", ob(AU, "amb"))
cm(g, "connect", ob(AU, "rev"))
cm(o, "start", art(t0, d))
cm(o, "stop", art(art(art(t0, d), l), 0.05))
}
return Yok
}
val owl_f = Fn { a_ -> owl() }

fun windOn(a0_: Any? = Yok): Any? {
var on: Any? = a0_
var A: Any? = audioCtx
if ((dogru(on) && !dogru(ob(AU, "wind")))) {
var b: Any? = cm(A, "createBuffer", 1.0, (say(ob(A, "sampleRate")) * 4.0), ob(A, "sampleRate"))
var d: Any? = cm(b, "getChannelData", 0.0)
var y: Any? = 0.0
run {
var i: Any? = 0.0
d831@ while ((say(i) < say(ob(d, "length")))) {
y = art(y, ((((rastgele() * 2.0) - 1.0) - say(y)) * 0.08))
ata(d, i, (say(y) * 3.0))
i = say(i) + 1.0
}
}
var s: Any? = cm(A, "createBufferSource")
var f: Any? = cm(A, "createBiquadFilter")
var g: Any? = cm(A, "createGain")
var l: Any? = cm(A, "createOscillator")
var lg: Any? = cm(A, "createGain")
ata(s, "buffer", b)
ata(s, "loop", true)
ata(f, "type", "bandpass")
ata(ob(f, "frequency"), "value", 420.0)
ata(ob(f, "Q"), "value", 0.8)
ata(ob(l, "frequency"), "value", 0.11)
ata(ob(lg, "gain"), "value", 190.0)
cm(l, "connect", lg)
cm(lg, "connect", ob(f, "frequency"))
ata(ob(g, "gain"), "value", 0.0)
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.07, art(ob(A, "currentTime"), 3.0))
cm(s, "connect", f)
cm(f, "connect", g)
cm(g, "connect", ob(AU, "amb"))
cm(s, "start")
cm(l, "start")
ata(AU, "wind", nes("s", s, "l", l, "g", g))
} else {
if ((!dogru(on) && dogru(ob(AU, "wind")))) {
var w: Any? = ob(AU, "wind")
ata(AU, "wind", null)
cm(ob(ob(w, "g"), "gain"), "setTargetAtTime", 0.0, ob(A, "currentTime"), 0.8)
sonra(Fn f832@{ a_ -> 
cm(ob(w, "s"), "stop")
cm(ob(w, "l"), "stop")
Yok }, 4000.0)
}
}
return Yok
}
val windOn_f = Fn { a_ -> windOn(a_.al(0)) }

fun ambTick(): Any? {
if (((!es(ob(audioCtx, "state"), "running")) || dogru(ob(G_document, "hidden")))) {
return Yok
}
auInit()
var v: Any? = (say(ob(ob(GAME, "settings"), "ambVol")) / 100.0)
cm(ob(ob(AU, "amb"), "gain"), "setTargetAtTime", v, ob(audioCtx, "currentTime"), 0.1)
var kis: Any? = es(seasonIdx(), 3.0)
windOn(ve(kis) { (say(v) > 0.0) })
if ((say(v) <= 0.0)) {
return Yok
}
var n: Any? = cm(G_World, "night")
var rain: Any? = ve(ob(GAME, "weather")) { ob(ob(GAME, "weather"), "rain") }
if ((((say(n) < 0.4) && !dogru(kis)) && !dogru(rain))) {
if ((rastgele() < (if (es(seasonIdx(), 0.0)) 0.2 else 0.12))) {
chirp()
}
} else {
if (((say(n) > 0.5) && !dogru(kis))) {
if ((!dogru(rain) && (rastgele() < 0.75))) {
cricket()
}
if ((rastgele() < 0.012)) {
owl()
}
}
}
return Yok
}
val ambTick_f = Fn { a_ -> ambTick() }

fun v9Init(): Any? {
ata(GAME, "book", genel("Object.assign", nes("fish", nes(), "berry", nes(), "fest", nes(), "letters", diz(), "map", 0.0, "seq", 0.0, "luck", 0.0, "got", nes()), ob(GAME, "book")))
ata(GAME, "stats", genel("Object.assign", nes("treasure", 0.0, "maps", 0.0), ob(GAME, "stats")))
ata(GAME, "look", genel("Object.assign", nes("sapka", "hasir", "sac", "kisa", "aks", "yok", "kesim", "duz", "ust", 0.0, "alt", 0.0, "sacR", 0.0, "ten", 1.0), ob(GAME, "look")))
ata(GAME, "owned", veya(ob(GAME, "owned")) { diz() })
if (es(ob(ob(GAME, "settings"), "ambVol"), Yok)) {
ata(ob(GAME, "settings"), "ambVol", 50.0)
}
if (es(ob(GAME, "introLvl"), Yok)) {
ata(GAME, "introLvl", enbL(1.0, bit("|", say(ob(GAME, "areaLvl")), 0.0), farmLevelFor(ob(GAME, "xp"))))
d833@ for (e833 in yinele(diz("dag", "beyaz", "altin"))) {
var k: Any? = e833
if (dogru(ob(ob(GAME, "stats"), ("k_" + yaz(k))))) {
ata(ob(ob(GAME, "book"), "berry"), k, nes("n", ob(ob(GAME, "stats"), ("k_" + yaz(k))), "g", 0.0))
}
}
if (dogru(ob(GAME, "harvestCount"))) {
ata(ob(ob(GAME, "book"), "berry"), "cilek", nes("n", ob(GAME, "harvestCount"), "g", 0.0))
}
}
return Yok
}
val v9Init_f = Fn { a_ -> v9Init() }

fun v9Tick(): Any? {
introTick()
treasureTick()
if ((dogru(viewOpen("book")) && !dogru(uiPressed))) {
renderBook()
}
return Yok
}
val v9Tick_f = Fn { a_ -> v9Tick() }

fun staffFace(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
return veya(ob(SFACE, art(id, r))) { ata(SFACE, art(id, r), cm(G_World, "staffShot", id, r)) }
}
val staffFace_f = Fn { a_ -> staffFace(a_.al(0), a_.al(1)) }

fun staffLock(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var d: Any? = ob(ob(GAME, "producers"), id)
if (es(r, "p")) {
return (if ((say(ob(d, "level")) < 10.0)) ("Tesis Sv. 10 olmalı (şimdi " + yaz(ob(d, "level")) + ")") else "")
}
return (if ((say(ob(d, "level")) < 5.0)) ("Tesis Sv. 5 olmalı (şimdi " + yaz(ob(d, "level")) + ")") else "")
}
val staffLock_f = Fn { a_ -> staffLock(a_.al(0), a_.al(1)) }

fun hireStaff(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var d: Any? = ob(ob(GAME, "producers"), id)
var s: Any? = ob(ob(STAFF, id), r)
if ((((!dogru(d) || dogru(ob(ob(d, "staff"), r))) || dogru(staffLock(id, r))) || kiyas("<", ob(GAME, "money"), ob(s, "cost")))) {
return playSystemBeep("error")
}
addMoney((-say(ob(s, "cost"))))
ata(ob(d, "staff"), r, 1.0)
ata(d, ob(ob(ROLE, r), "key"), true)
if ((es(r, "t") && (say(ob(d, "storage")) > 0.0))) {
collectProduct(id)
}
playSystemBeep("high")
toast(("<b>" + yaz(ob(s, "name")) + " işe başladı</b>" + yaz(ob(cm(BUILDINGS_DB, "find", Fn f836@{ a_ -> 
var b: Any? = a_.al(0)
return@f836 es(ob(b, "id"), id)
Yok }), "name")) + ": " + yaz(ob(ob(ROLE, r), "name"))))
updateUI()
saveGame()
return Yok
}
val hireStaff_f = Fn { a_ -> hireStaff(a_.al(0), a_.al(1)) }

fun restStaff(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var id: Any? = a0_
var r: Any? = a1_
var d: Any? = ob(ob(GAME, "producers"), id)
var k: Any? = ob(ob(ROLE, r), "key")
if ((!dogru(d) || !dogru(ob(ob(d, "staff"), r)))) {
return Yok
}
ata(d, k, !dogru(ob(d, k)))
if (((es(r, "t") && dogru(ob(d, k))) && (say(ob(d, "storage")) > 0.0))) {
collectProduct(id)
}
playSystemBeep("click")
updateUI()
saveGame()
return Yok
}
val restStaff_f = Fn { a_ -> restStaff(a_.al(0), a_.al(1)) }

fun staffRows(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = ob(ob(GAME, "producers"), id)
return (("<div class=\"staff\">" + yaz(cm(cm(diz("t", "p"), "map", Fn f837@{ a_ -> 
var r: Any? = a_.al(0)
var s: Any? = ob(ob(STAFF, id), r)
var on: Any? = ob(ob(d, "staff"), r)
var lk: Any? = ve(!dogru(on)) { staffLock(id, r) }
var work: Any? = ob(d, ob(ob(ROLE, r), "key"))
return@f837 ("<div class=\"st " + (if (dogru(on)) "on" else "") + "\"><img alt=\"\" src=\"" + yaz(staffFace(id, r)) + "\"><div><b>" + yaz(ob(s, "name")) + "</b><i>" + yaz(ob(ob(ROLE, r), "name")) + "</i><small>" + yaz(veya(lk) { ob(ob(ROLE, r), "desc") }) + "</small>" + yaz(masterChip(((yaz(id) + "_") + yaz(r)))) + "</div>" + yaz((if (dogru(on)) ("<label class=\"switch\" aria-label=\"" + yaz(ob(s, "name")) + " çalışsın\"><input type=\"checkbox\" " + (if (dogru(work)) "checked" else "") + " onchange=\"restStaff('" + yaz(id) + "','" + yaz(r) + "')\"><span class=\"slider\"></span></label>") else (if (dogru(lk)) svgI("lock") else ("<button class=\"buy\" onclick=\"hireStaff('" + yaz(id) + "','" + yaz(r) + "')\" " + (if (kiyas("<", ob(GAME, "money"), ob(s, "cost"))) "disabled" else "") + ">İşe al<br>" + yaz(fmtN(ob(s, "cost"))) + yaz(COIN) + "</button>")))) + "</div>")
Yok }), "join", ""))) + "</div>")
}
val staffRows_f = Fn { a_ -> staffRows(a_.al(0)) }

fun staffShop(): Any? {
var L: Any? = Yok
L = cm(BUILDINGS_DB, "filter", Fn f838@{ a_ -> 
var b: Any? = a_.al(0)
return@f838 ob(ob(GAME, "producers"), ob(b, "id"))
Yok })
return ("<h3>Fabrika çalışanları</h3>" + yaz((if (dogru(say(ob(L, "length")))) cm(cm(L, "map", Fn f839@{ a_ -> 
var b: Any? = a_.al(0)
return@f839 ("<div class=\"stb\"><h4>" + yaz(ob(b, "icon")) + " " + yaz(ob(b, "name")) + "</h4>" + yaz(staffRows(ob(b, "id"))) + "</div>")
Yok }), "join", "") else "<p class=\"empty\">Tesis kurunca çalışanları burada görünür.</p>")))
}
val staffShop_f = Fn { a_ -> staffShop() }

fun helperOn(a0_: Any? = Yok): Any? {
var t: Any? = a0_
return ((bit("|", say(ob(ob(GAME, "helpers"), t)), 0.0) > 0.0) && !dogru(ob(ob(GAME, "rest"), t)))
}
val helperOn_f = Fn { a_ -> helperOn(a_.al(0)) }

fun restHelper(a0_: Any? = Yok): Any? {
var t: Any? = a0_
ata(ob(GAME, "rest"), t, !dogru(ob(ob(GAME, "rest"), t)))
playSystemBeep("click")
renderFarmShop()
saveGame()
return Yok
}
val restHelper_f = Fn { a_ -> restHelper(a_.al(0)) }

fun crewCount(): Any? {
var on: Any? = 0.0
var all: Any? = 0.0
d840@ for (e840 in anahtarlar(HELPERS_DB)) {
var t: Any? = e840
if ((say(ob(ob(GAME, "helpers"), t)) > 0.0)) {
all = say(all) + 1.0
if (dogru(helperOn(t))) {
on = say(on) + 1.0
}
}
}
d841@ for (e841 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e841
d842@ for (e842 in anahtarlar(ROLE)) {
var r: Any? = e842
if ((dogru(ob(ob(ob(GAME, "producers"), id), "staff")) && dogru(ob(ob(ob(ob(GAME, "producers"), id), "staff"), r)))) {
all = say(all) + 1.0
if (dogru(ob(ob(ob(GAME, "producers"), id), ob(ob(ROLE, r), "key")))) {
on = say(on) + 1.0
}
}
}
}
return diz(on, all)
}
val crewCount_f = Fn { a_ -> crewCount() }

fun restAll(): Any? {
var go: Any? = es(ob(crewCount(), 0.0), 0.0)
d843@ for (e843 in anahtarlar(HELPERS_DB)) {
var t: Any? = e843
ata(ob(GAME, "rest"), t, !dogru(go))
}
d844@ for (e844 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e844
d845@ for (e845 in anahtarlar(ROLE)) {
var r: Any? = e845
var d: Any? = ob(ob(GAME, "producers"), id)
if ((dogru(ob(d, "staff")) && dogru(ob(ob(d, "staff"), r)))) {
ata(d, ob(ob(ROLE, r), "key"), go)
if (((dogru(go) && es(r, "t")) && (say(ob(d, "storage")) > 0.0))) {
collectProduct(id)
}
}
}
}
playSystemBeep((if (dogru(go)) "high" else "click"))
toast((if (dogru(go)) "<b>Herkes işbaşında</b>Çalışanlar işe döndü" else "<b>Mola</b>Bütün çalışanlar durdu"))
updateUI()
renderFarmShop()
saveGame()
return Yok
}
val restAll_f = Fn { a_ -> restAll() }

fun crewBar(): Any? {
val p846: Any? = crewCount()
var on: Any? = sira(p846, 0)
var all: Any? = sira(p846, 1)
return (if (dogru(all)) ("<div class=\"crewbar\"><div><b>" + (if (dogru(on)) ("" + yaz(on) + " çalışan işbaşında") else "Herkes molada") + "</b><small>Toplam " + yaz(all) + " çalışan</small></div><button class=\"buy " + (if (dogru(on)) "stop" else "") + "\" onclick=\"restAll()\">" + (if (dogru(on)) "Hepsini durdur" else "Hepsini çalıştır") + "</button></div>") else "")
}
val crewBar_f = Fn { a_ -> crewBar() }

fun esc(a0_: Any? = Yok): Any? {
var s: Any? = a0_
return cm(yaz(s), "replace", Duzen("[&<>\"']", "g"), Fn f847@{ a_ -> 
var c: Any? = a_.al(0)
return@f847 (("&#" + yaz(cm(c, "charCodeAt", 0.0))) + ";")
Yok })
}
val esc_f = Fn { a_ -> esc(a_.al(0)) }

fun cats(): Any? {
return cm(ob(GAME, "items"), "filter", Fn f848@{ a_ -> 
var i: Any? = a_.al(0)
return@f848 es(ob(i, "t"), "kedievi")
Yok })
}
val cats_f = Fn { a_ -> cats() }

fun catOf(a0_: Any? = Yok): Any? {
var id: Any? = a0_
return cm(ob(GAME, "items"), "find", Fn f849@{ a_ -> 
var i: Any? = a_.al(0)
return@f849 es(ob(i, "id"), id)
Yok })
}
val catOf_f = Fn { a_ -> catOf(a_.al(0)) }

fun catHeart(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return say(ob(cm(CAT_HEART, "filter", Fn f850@{ a_ -> 
var n: Any? = a_.al(0)
return@f850 kiyas(">=", veya(ob(it, "love")) { 0.0 }, n)
Yok }), "length"))
}
val catHeart_f = Fn { a_ -> catHeart(a_.al(0)) }

fun catName(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return veya(ob(it, "name")) { ob(CAT_NAMES, (if (es(ob(it, "coat"), Yok)) (say(ob(it, "id")) % 3.0) else ob(it, "coat"))) }
}
val catName_f = Fn { a_ -> catName(a_.al(0)) }

fun catFav(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return ob(diz("balik", "tavuk", "sut"), (say(ob(it, "id")) % 3.0))
}
val catFav_f = Fn { a_ -> catFav(a_.al(0)) }

fun catCoat(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if (es(ob(it, "coat"), Yok)) (say(ob(it, "id")) % 3.0) else ob(it, "coat"))
}
val catCoat_f = Fn { a_ -> catCoat(a_.al(0)) }

fun catEye(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (if (es(ob(it, "eye"), Yok)) ob(diz(0.0, 0.0, 1.0, 2.0, 0.0, 0.0), catCoat(it)) else ob(it, "eye"))
}
val catEye_f = Fn { a_ -> catEye(a_.al(0)) }

fun catKey(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (("cat" + yaz(catCoat(it))) + yaz(catEye(it)))
}
val catKey_f = Fn { a_ -> catKey(a_.al(0)) }

fun foodCost(a0_: Any? = Yok): Any? {
var f: Any? = a0_
return (if ((!es(f, "sut"))) 0.0 else enb(5.0, (yuvarla(((say(marketBase()) * (if (es(f, "sut")) 0.8 else 1.8)) / 5.0)) * 5.0)))
}
val foodCost_f = Fn { a_ -> foodCost(a_.al(0)) }

fun catLove(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var n: Any? = a1_
var a: Any? = catHeart(it)
ata(it, "love", enk(150.0, say(art(veya(ob(it, "love")) { 0.0 }, n))))
var b: Any? = catHeart(it)
if (kiyas(">", b, a)) {
playSystemBeep("high")
toast(("<b>" + yaz(esc(catName(it))) + ": " + yaz(b) + ". kalp</b>" + yaz(ob(CAT_PERK, (say(b) - 1.0)))))
}
return Yok
}
val catLove_f = Fn { a_ -> catLove(a_.al(0), a_.al(1)) }

fun catSpot(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return ob(diz("cene", "bas", "govde"), (((say(ob(it, "id")) * 7.0) + 1.0) % 3.0))
}
val catSpot_f = Fn { a_ -> catSpot(a_.al(0)) }

fun openCat(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var it: Any? = catOf(id)
if (!dogru(it)) {
return Yok
}
genel("Object.assign", CT, nes("id", id, "tab", "besle", "play", "", "tool", false, "poke", 0.0, "on", true, "joy", 0.0, "dist", 0.0, "fav", 0.0, "z", "", "full", 0.0))
playSystemBeep("click")
cm(G_World, "closeSheet")
cm(ob(ob(G_document, "body"), "classList"), "add", "catm")
cm(ob(cm(G_document, "getElementById", "catx"), "classList"), "add", "open")
cm(ob(G_World, "catRoom"), "open", catCoat(it), nes("acc", ob(it, "acc"), "eye", catEye(it), "trait", catTrait(it), "hungry", !dogru(isFed(it)), "need", nd(it), "sleep", !!dogru(ob(it, "slp"))))
renderCat()
catLayout()
ata(ob(G_World, "catRoom"), "onsize", catLayout_f)
catJoy()
bindCat()
if (es(ob(audioCtx, "state"), "suspended")) {
cm(audioCtx, "resume")
}
sonra(Fn f851@{ a_ -> 
if ((!dogru(ob(CT, "on")) || (!es(ob(CT, "id"), id)))) {
return@f851 Yok
}
var a: Any? = ob(ob(ob(G_World, "catRoom"), "st"), "act")
if ((es(a, "sit") || es(a, "tilt"))) {
cm(ob(G_World, "catRoom"), "meow")
catSay((if (dogru(isFed(it))) "mrrp" else "aglan"))
}
Yok }, 650.0)
return Yok
}
val openCat_f = Fn { a_ -> openCat(a_.al(0)) }

fun closeCat(): Any? {
if (!dogru(ob(CT, "on"))) {
return Yok
}
if (dogru(ob(CT, "play"))) {
ata(CT, "play", "")
cm(ob(cm(G_document, "getElementById", "catx"), "classList"), "remove", "play")
ata(cm(G_document, "getElementById", "cx-end"), "innerHTML", "")
}
nd(veya(catOf(ob(CT, "id"))) { nes() })
ata(CT, "on", false)
ata(CT, "tryA", 0.0)
lullaby(true)
var a: Any? = ob(G_document, "activeElement")
if ((dogru(a) && es(ob(a, "className"), "catname"))) {
cm(a, "blur")
}
purrSet(0.0)
cm(ob(G_World, "catRoom"), "close")
cm(ob(ob(G_document, "body"), "classList"), "remove", "catm")
cm(ob(cm(G_document, "getElementById", "catx"), "classList"), "remove", "open")
cm(G_World, "catHappy", catOf(ob(CT, "id")))
saveGame()
return Yok
}
val closeCat_f = Fn { a_ -> closeCat() }

fun catLayout(): Any? {
var p: Any? = cm(cm(G_document, "getElementById", "cx-pan"), "getBoundingClientRect")
var t: Any? = cm(cm(G_document, "getElementById", "cx-top"), "getBoundingClientRect")
cm(ob(ob(G_document, "body"), "style"), "setProperty", "--cxb", (yaz(((say(ob(G_window, "innerHeight")) - say(ob(p, "top"))) + 52.0)) + "px"))
if (dogru(cm(ob(ob(G_document, "body"), "classList"), "contains", "yt"))) {
return cm(ob(G_World, "catRoom"), "layout", (enk(say(ob(t, "bottom")), 150.0) - 6.0), (say(ob(G_window, "innerHeight")) - 50.0), ((say(ob(G_window, "innerWidth")) - say(ob(p, "left"))) / 2.0))
}
cm(ob(G_World, "catRoom"), "layout", (enk(say(ob(t, "bottom")), 150.0) + 4.0), enb(say(art(ob(t, "bottom"), 120.0)), (if ((say(ob(G_window, "innerWidth")) >= 900.0)) (say(ob(G_window, "innerHeight")) - 90.0) else (say(ob(p, "top")) - 52.0))))
return Yok
}
val catLayout_f = Fn { a_ -> catLayout() }

fun bindCat(): Any? {
if (dogru(ob(CT, "bound"))) {
return Yok
}
ata(CT, "bound", 1.0)
var e: Any? = cm(G_document, "getElementById", "cx-pad")
var d: Any? = false
var x: Any? = 0.0
var y: Any? = 0.0
cm(e, "addEventListener", "pointerdown", Fn f852@{ a_ -> 
var ev: Any? = a_.al(0)
cm(ev, "preventDefault")
if (dogru(ob(G_document, "activeElement"))) {
cm(ob(G_document, "activeElement"), "blur")
}
try {
cm(e, "setPointerCapture", ob(ev, "pointerId"))
} catch (h853: Exception) {
val alt1: Any? = hata(h853)
}
if (es(ob(audioCtx, "state"), "suspended")) {
cm(audioCtx, "resume")
}
d = true
x = ob(ev, "clientX")
y = ob(ev, "clientY")
if (dogru(ob(CT, "play"))) {
return@f852 cm(ob(G_World, "catRoom"), "ptr", "down", x, y)
}
if (dogru(ob(CT, "tool"))) {
brushAt(x, y, true)
}
if (dogru(cm(ob(G_World, "catRoom"), "yarn", x, y))) {
haptic("nib")
return@f852 Yok
}
var wasSleep: Any? = es(ob(ob(ob(G_World, "catRoom"), "st"), "act"), "sleep")
var z: Any? = cm(ob(G_World, "catRoom"), "touch", x, y, 0.0, 0.0)
ata(CT, "bad", 0.0)
if (dogru(catNo(z))) {
catMad(z, x, y)
} else {
if (((!dogru(z) && !dogru(ob(CT, "tool"))) && dogru(cm(ob(G_World, "catRoom"), "spin", "down")))) {
ata(CT, "spin", 1.0)
} else {
if ((dogru(z) && !dogru(catCross()))) {
if (dogru(wasSleep)) {
var n0: Any? = simdi()
ata(CT, "pokes", cm(veya(ob(CT, "pokes")) { diz() }, "filter", Fn f854@{ a_ -> 
var q: Any? = a_.al(0)
return@f854 ((say(n0) - say(q)) < 5000.0)
Yok }))
cm(ob(CT, "pokes"), "push", n0)
if ((say(ob(ob(CT, "pokes"), "length")) > 3.0)) {
ata(CT, "pokes", diz())
return@f852 catMad(z, x, y)
}
}
haptic("nib")
purrSet(0.5)
if ((!dogru(wasSleep) && (rastgele() < 0.55))) {
ata(ob(ob(G_World, "catRoom"), "st"), "meow", 0.35)
catSay((if ((rastgele() < 0.5)) "mik" else "mrrp"))
}
if (es(ob(it0(), "acc"), 1.0)) {
catSay("zil")
}
}
}
}
Yok })
cm(e, "addEventListener", "pointermove", Fn f855@{ a_ -> 
var ev: Any? = a_.al(0)
if (!dogru(d)) {
return@f855 Yok
}
var dx: Any? = (say(ob(ev, "clientX")) - say(x))
var dy: Any? = (say(ob(ev, "clientY")) - say(y))
x = ob(ev, "clientX")
y = ob(ev, "clientY")
if (dogru(ob(CT, "play"))) {
return@f855 cm(ob(G_World, "catRoom"), "ptr", "move", x, y)
}
if (dogru(ob(CT, "spin"))) {
cm(ob(G_World, "catRoom"), "spin", "move", dx)
return@f855 Yok
}
if (dogru(ob(CT, "tool"))) {
brushAt(x, y, true)
}
rubCat(x, y, dx, dy)
Yok })
d856@ for (e856 in yinele(diz("pointerup", "pointercancel", "lostpointercapture"))) {
var n: Any? = e856
cm(e, "addEventListener", n, Fn f857@{ a_ -> 
if ((dogru(d) && dogru(ob(CT, "play")))) {
cm(ob(G_World, "catRoom"), "ptr", "up", x, y)
}
if (dogru(ob(CT, "spin"))) {
ata(CT, "spin", 0.0)
cm(ob(G_World, "catRoom"), "spin", "up")
catSay("mrrp")
renderCat()
}
d = false
brushAt(0.0, 0.0, false)
Yok })
}
return Yok
}
val bindCat_f = Fn { a_ -> bindCat() }

fun it0(): Any? {
return veya(catOf(ob(CT, "id"))) { nes() }
}
val it0_f = Fn { a_ -> it0() }

fun rubCat(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var dx: Any? = a2_
var dy: Any? = a3_
var it: Any? = catOf(ob(CT, "id"))
var m: Any? = enk(140.0, kotlin.math.hypot(say(dx), say(dy)))
if (((!dogru(it) || (say(m) < 0.5)) || (say(ob(ob(ob(G_World, "catRoom"), "st"), "eat")) > 0.0))) {
return Yok
}
var z: Any? = cm(ob(G_World, "catRoom"), "touch", x, y, dx, dy)
if ((!dogru(z) || dogru(catCross()))) {
return Yok
}
if (dogru(catNo(z))) {
ata(CT, "bad", art(veya(ob(CT, "bad")) { 0.0 }, m))
if ((say(ob(CT, "bad")) > 34.0)) {
ata(CT, "bad", 0.0)
catMad(z, x, y)
}
return Yok
}
ata(CT, "pokes", diz())
if (dogru(ob(CT, "tool"))) {
brushRub(it, z, x, y, m)
}
var fav: Any? = ((es(z, catSpot(it)) || es(z, "sirt")) || es(z, "gobek"))
var k: Any? = (say(m) / enk(430.0, say(ob(G_window, "innerWidth"))))
ata(CT, "last", simdi())
purrSet(1.0)
if (!dogru(ob(CT, "full"))) {
ata(CT, "joy", enk(1.0, say(art(ob(CT, "joy"), (say(k) / (if (dogru(fav)) 2.8 else 4.5))))))
}
if (dogru(fav)) {
ata(CT, "fav", art(ob(CT, "fav"), k))
if (((((!es(z, "sirt")) && (!es(z, "gobek"))) && (say(ob(CT, "fav")) > 1.0)) && !dogru(ob(it, "spot")))) {
ata(it, "spot", 1.0)
toast(("<b>" + yaz(esc(catName(it))) + " " + yaz(ob(CSPOT, z)) + " okşatmayı çok sever</b>Keyfi daha hızlı yerine gelir"))
renderCat()
saveGame()
}
}
ata(CT, "dist", art(ob(CT, "dist"), m))
if ((say(ob(CT, "dist")) > (if (dogru(fav)) 55.0 else 85.0))) {
ata(CT, "dist", 0.0)
heartAt(x, y, fav)
haptic("reel")
if ((rastgele() < 0.07)) {
catSay("mrrp")
}
}
if (((say(ob(CT, "joy")) >= 1.0) && !dogru(ob(CT, "full")))) {
catFull(it, x, y)
}
catJoy()
return Yok
}
val rubCat_f = Fn { a_ -> rubCat(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun bellyOK(): Any? {
return veya(veya(cm(ob(G_World, "catRoom"), "lying")) { !!dogru(ob(CT, "full")) }) { (say(ob(CT, "joy")) >= 0.3) }
}
val bellyOK_f = Fn { a_ -> bellyOK() }

fun catNo(a0_: Any? = Yok): Any? {
var z: Any? = a0_
return (es(z, "kuyruk") || (es(z, "gobek") && !dogru(bellyOK())))
}
val catNo_f = Fn { a_ -> catNo(a_.al(0)) }

fun catCross(): Any? {
return ((say(ob(ob(ob(G_World, "catRoom"), "st"), "mad")) > 0.0) || (say(ob(ob(ob(G_World, "catRoom"), "st"), "sulk")) > 0.0))
}
val catCross_f = Fn { a_ -> catCross() }

fun catMad(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var z: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
if ((dogru(catCross()) || (say(ob(ob(ob(G_World, "catRoom"), "st"), "eat")) > 0.0))) {
return Yok
}
var it: Any? = catOf(ob(CT, "id"))
var now: Any? = simdi()
purrSet(0.0)
if (es(ob(ob(ob(G_World, "catRoom"), "st"), "act"), "sleep")) {
if (dogru(ob(CT, "waking"))) {
return Yok
}
ata(CT, "waking", 1.0)
ata(it, "slp", 0.0)
lullaby(true)
cm(ob(G_World, "catRoom"), "startle")
catSay("mik")
haptic("hold")
sonra(Fn f858@{ a_ -> 
ata(CT, "waking", 0.0)
if (!dogru(ob(CT, "on"))) {
return@f858 Yok
}
ata(CT, "woke", simdi())
cm(ob(G_World, "catRoom"), "setAct", "sit", 3.0)
catMad(z, x, y)
renderCat()
Yok }, 520.0)
return Yok
}
cm(ob(G_World, "catRoom"), "anger", z)
hiss()
haptic("error")
ata(CT, "joy", enb(0.0, (say(ob(CT, "joy")) - 0.4)))
ata(CT, "full", 0.0)
ata(CT, "mads", cm(veya(ob(CT, "mads")) { diz() }, "filter", Fn f859@{ a_ -> 
var t: Any? = a_.al(0)
return@f859 ((say(now) - say(t)) < 25000.0)
Yok }))
cm(ob(CT, "mads"), "push", now)
var f: Any? = cm(G_document, "createElement", "i")
ata(f, "className", "cx-mad")
ata(f, "textContent", (if (((say(now) - say(veya(ob(CT, "woke")) { 0.0 })) < 900.0)) "Uyandırdın!" else (if (es(z, "gobek")) "Pat!" else "Tıss!")))
ata(ob(f, "style"), "cssText", ("left:" + yaz(enb(50.0, enk((say(ob(G_window, "innerWidth")) - 50.0), say(x)))) + "px;top:" + yaz((say(y) - 30.0)) + "px"))
ata(f, "onanimationend", Fn f860@{ a_ -> 
return@f860 cm(f, "remove")
Yok })
cm(cm(G_document, "getElementById", "catx"), "appendChild", f)
if ((say(ob(ob(CT, "mads"), "length")) >= 3.0)) {
ata(CT, "mads", diz())
sonra(Fn f861@{ a_ -> 
if (!dogru(ob(CT, "on"))) {
return@f861 Yok
}
cm(ob(G_World, "catRoom"), "sulk", 6.0)
toast(("<b>" + yaz(esc(catName(it))) + " sana küstü</b>Biraz bekle, sonra başını okşa"))
Yok }, 1500.0)
}
catJoy()
return Yok
}
val catMad_f = Fn { a_ -> catMad(a_.al(0), a_.al(1), a_.al(2)) }
