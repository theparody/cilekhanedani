// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

fun catFull(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var it: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
jobHit("sev")
ata(CT, "full", simdi())
cm(ob(G_World, "catRoom"), "hop")
playSystemBeep("coin")
sonra(Fn f861@{ a_ -> 
return@f861 catSay("miyav")
Yok }, 200.0)
haptic("high")
run {
var i: Any? = 0.0
d862@ while ((say(i) < 12.0)) {
val i_d862: Any? = i
sonra(Fn f863@{ a_ -> 
return@f863 ve(ob(CT, "on")) { heartAt(art(x, ((rastgele() - 0.5) * 170.0)), art(y, ((rastgele() - 0.5) * 90.0)), 1.0) }
Yok }, (say(i_d862) * 45.0))
i = say(i) + 1.0
}
}
if ((((simdi() - say(veya(ob(it, "pet")) { 0.0 })) > say(PET_MS)) && (say(veya(ob(it, "love")) { 0.0 }) < 150.0))) {
ata(it, "pet", simdi())
var n: Any? = (if ((say(ob(CT, "fav")) > 1.0)) 5.0 else 4.0)
catLove(it, n)
floatAt(nes("getBoundingClientRect", Fn f864@{ a_ -> 
return@f864 nes("left", ((say(ob(G_window, "innerWidth")) / 2.0) - 30.0), "top", enb(120.0, (say(y) - 80.0)))
Yok }), ("+" + yaz(n) + " sevgi"))
saveGame()
}
ata(CT, "fav", 0.0)
renderCat()
return Yok
}
val catFull_f = Fn { a_ -> catFull(a_.al(0), a_.al(1), a_.al(2)) }

fun heartAt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var big: Any? = a2_
var h: Any? = cm(G_document, "createElement", "i")
ata(h, "className", "cx-h")
var s: Any? = ((if (dogru(big)) 24.0 else 17.0) + (rastgele() * 12.0))
ata(ob(h, "style"), "cssText", ("left:" + yaz(x) + "px;top:" + yaz((say(y) - 20.0)) + "px;width:" + yaz(s) + "px;height:" + yaz(s) + "px;--dx:" + yaz(((rastgele() - 0.5) * 90.0)) + "px;color:" + yaz(ob(diz("#ff4f7b", "#ff7d9c", "#e2385f"), bit("|", (rastgele() * 3.0), 0.0)))))
ata(h, "innerHTML", HEART)
ata(h, "onanimationend", Fn f865@{ a_ -> 
return@f865 cm(h, "remove")
Yok })
cm(cm(G_document, "getElementById", "catx"), "appendChild", h)
return Yok
}
val heartAt_f = Fn { a_ -> heartAt(a_.al(0), a_.al(1), a_.al(2)) }

fun catJoy(): Any? {
var it: Any? = catOf(ob(CT, "id"))
if (!dogru(it)) {
return Yok
}
var w: Any? = (say(PET_MS) - (simdi() - say(veya(ob(it, "pet")) { 0.0 })))
var mx: Any? = (say(veya(ob(it, "love")) { 0.0 }) >= 150.0)
ata(ob(ob(G_World, "catRoom"), "st"), "joy", (if (dogru(ob(CT, "full"))) 1.0 else ob(CT, "joy")))
ata(ob(ob(G_World, "catRoom"), "st"), "hungry", !dogru(isFed(it)))
ata(ob(ob(G_World, "catRoom"), "st"), "okb", bellyOK())
ata(ob(cm(G_document, "getElementById", "cx-bar"), "style"), "width", (yaz((if (dogru(ob(CT, "full"))) 100.0 else (say(ob(CT, "joy")) * 100.0))) + "%"))
cm(ob(cm(G_document, "getElementById", "cx-joy"), "classList"), "toggle", "mad", catCross())
setHTML("cx-hint", (if ((say(ob(ob(ob(G_World, "catRoom"), "st"), "mad")) > 0.0)) (if (((simdi() - say(veya(ob(CT, "woke")) { 0.0 })) < 2400.0)) "Uykusunu böldün!" else (if (es(ob(ob(ob(G_World, "catRoom"), "st"), "mz"), "kuyruk")) "Kuyruğuna dokunma!" else "Önce başını okşa, mutlu olunca göbeğini açar")) else (if ((say(ob(ob(ob(G_World, "catRoom"), "st"), "sulk")) > 0.0)) "Sana küstü, biraz bekle" else (if (dogru(ob(CT, "full"))) "Keyfi yerine geldi" else (if ((say(ob(CT, "joy")) > 0.02)) (if (es(ob(ob(ob(G_World, "catRoom"), "st"), "act"), "sleep")) "Uykusunda mırıldanıyor" else (if (dogru(cm(ob(G_World, "catRoom"), "lying"))) "Göbeğini sevmene bayılıyor" else (if ((say(ob(CT, "joy")) >= 0.3)) "Keyfi yerinde, göbeğini de sev" else "Mırıldanıyor, devam et"))) else (if (dogru(ob(ACTT, ob(ob(ob(G_World, "catRoom"), "st"), "act")))) ob(ACTT, ob(ob(ob(G_World, "catRoom"), "st"), "act")) else (if (dogru(mx)) "Seni çok seviyor" else (if ((say(w) > 0.0)) ("Yeni sevgi " + yaz(dkT(w)) + " sonra") else "Parmağını tüylerinde gezdir"))))))))
return Yok
}
val catJoy_f = Fn { a_ -> catJoy() }

fun catLive(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
if (!dogru(ob(CT, "on"))) {
return Yok
}
simTick(dt)
if (dogru(ob(CT, "play"))) {
return purrSet(0.0)
}
var now: Any? = simdi()
var idle: Any? = ((say(now) - say(veya(ob(CT, "last")) { 0.0 })) > 350.0)
if (dogru(idle)) {
purrSet((if (dogru(ob(CT, "full"))) 0.6 else 0.0))
}
if ((dogru(ob(CT, "full")) && ((say(now) - say(ob(CT, "full"))) > 2200.0))) {
ata(CT, "full", 0.0)
ata(CT, "joy", 0.0)
} else {
if ((dogru(idle) && !dogru(ob(CT, "full")))) {
ata(CT, "joy", enb(0.0, (say(ob(CT, "joy")) - (say(dt) * 0.06))))
}
}
catJoy()
var it: Any? = catOf(ob(CT, "id"))
var S: Any? = ob(ob(G_World, "catRoom"), "st")
if ((((((((dogru(it) && dogru(idle)) && !dogru(catCross())) && (say(ob(S, "eat")) <= 0.0)) && (!es(ob(S, "act"), "sleep"))) && (!es(ob(S, "act"), "yawn"))) && (!es(ob(S, "act"), "beg"))) && (rastgele() < (say(dt) / (if (es(catTrait(it), 3.0)) 9.0 else (if (dogru(isFed(it))) 24.0 else 13.0)))))) {
if ((rastgele() < 0.7)) {
meow()
} else {
catSay("mrrp")
}
}
return Yok
}
val catLive_f = Fn { a_ -> catLive(a_.al(0)) }

fun catTab(a0_: Any? = Yok): Any? {
var t: Any? = a0_
if ((!es(t, "gorun"))) {
dropTry()
}
ata(CT, "tab", t)
playSystemBeep("click")
ata(cm(G_document, "getElementById", "cat-list"), "_h", null)
renderCat()
ata(cm(G_document, "getElementById", "cat-list"), "scrollTop", 0.0)
return Yok
}
val catTab_f = Fn { a_ -> catTab(a_.al(0)) }

fun feedCat(a0_: Any? = Yok): Any? {
var f: Any? = a0_
var it: Any? = catOf(ob(CT, "id"))
var d: Any? = ob(CAT_FOOD, f)
var now: Any? = simdi()
var c: Any? = foodCost(f)
if ((!dogru(it) || (say(ob(ob(ob(G_World, "catRoom"), "st"), "eat")) > 0.0))) {
return Yok
}
var key: Any? = (if (es(f, "sut")) "milk" else f)
var stock: Any? = (say(ob(ob(GAME, "inventory"), key)) > 0.0)
if (((say(ob(it, "fed")) - say(now)) > (say(FED_MS) * 2.0))) {
playSystemBeep("error")
return toast(("<b>" + yaz(esc(catName(it))) + " çok tok</b>Biraz sonra yine yer"))
}
if ((!dogru(stock) && ((!es(f, "sut")) || kiyas("<", ob(GAME, "money"), c)))) {
return playSystemBeep("error")
}
if (dogru(stock)) {
arttir(ob(GAME, "inventory"), key, -1.0, false)
} else {
addMoney((-say(c)))
}
var fav: Any? = es(catFav(it), f)
ata(it, "fed", (enb(say(now), say(veya(ob(it, "fed")) { 0.0 })) + ((say(ob(d, "dk")) * 60000.0) * (if ((say(catHeart(it)) >= 2.0)) 1.3 else 1.0))))
arttir(ob(GAME, "stats"), "feeds", 1.0, false)
raceHit("hayvan")
ata(it, "seen", veya(ob(it, "seen")) { nes() })
var ilk: Any? = !dogru(ob(ob(it, "seen"), f))
ata(ob(it, "seen"), f, 1.0)
catLove(it, (if (dogru(fav)) (say(ob(d, "love")) * 2.0) else ob(d, "love")))
playSystemBeep("plop")
if (dogru(ob(it, "slp"))) {
ata(it, "slp", 0.0)
lullaby(true)
}
if (dogru(ob(ob(ob(G_World, "catRoom"), "st"), "turned"))) {
cm(ob(G_World, "catRoom"), "turnBack", false)
}
catSay("mrrp")
cm(ob(G_World, "catRoom"), "eat", f)
sonra(Fn f867@{ a_ -> 
return@f867 ve(ob(CT, "on")) { catSay("miyav") }
Yok }, 3300.0)
run {
var i: Any? = 1.0
d868@ while ((say(i) < 8.0)) {
val i_d868: Any? = i
sonra(Fn f869@{ a_ -> 
return@f869 ve(ob(CT, "on")) { catSay("ye") }
Yok }, (say(i_d868) * 300.0))
i = say(i) + 1.0
}
}
if ((dogru(fav) && dogru(ilk))) {
toast(("<b>" + yaz(esc(catName(it))) + " " + yaz(ob(d, "ses")) + " çok sever</b>Sevgisi iki kat artar"))
}
updateUI()
saveGame()
renderCat()
return Yok
}
val feedCat_f = Fn { a_ -> feedCat(a_.al(0)) }

fun nameCat(a0_: Any? = Yok): Any? {
var v: Any? = a0_
var it: Any? = catOf(ob(CT, "id"))
if (!dogru(it)) {
return Yok
}
v = cm(cm(yaz(v), "trim"), "slice", 0.0, 14.0)
if (dogru(v)) {
ata(it, "name", v)
}
saveGame()
setHTML("cx-name", esc(catName(it)))
return Yok
}
val nameCat_f = Fn { a_ -> nameCat(a_.al(0)) }

fun coatCat(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var it: Any? = catOf(ob(CT, "id"))
ata(it, "coat", i)
playSystemBeep("click")
cm(G_World, "recoat")
cm(ob(G_World, "catRoom"), "coat", i)
saveGame()
renderCat()
return Yok
}
val coatCat_f = Fn { a_ -> coatCat(a_.al(0)) }

fun callCat(): Any? {
var it: Any? = catOf(ob(CT, "id"))
closeCat()
cm(G_World, "callCat", it)
return Yok
}
val callCat_f = Fn { a_ -> callCat() }

fun renderCat(): Any? {
var it: Any? = catOf(ob(CT, "id"))
if ((!dogru(it) || !dogru(ob(CT, "on")))) {
return Yok
}
var h: Any? = catHeart(it)
var fed: Any? = isFed(it)
var left: Any? = enb(0.0, (say(ob(it, "fed")) - simdi()))
var next: Any? = ob(CAT_HEART, h)
var pk: Any? = catCoat(it)
var T: Any? = ob(CT, "tab")
setHTML("cx-name", esc(catName(it)))
setHTML("cx-hearts", (yaz(cm(cm(diz(0.0, 1.0, 2.0, 3.0, 4.0), "map", Fn f870@{ a_ -> 
var i: Any? = a_.al(0)
return@f870 ("<span class=\"" + (if (kiyas("<", i, h)) "on" else "") + "\">" + yaz(HEART) + "</span>")
Yok }), "join", "")) + ("<small>" + (if (dogru(next)) ("" + yaz(veya(ob(it, "love")) { 0.0 }) + "/" + yaz(next)) else "Tam") + "</small>")))
setHTML("cx-fed", (if (dogru(fed)) ("Tok<b>" + yaz(dkT(left)) + "</b>") else "Karnı<b>aç</b>"))
cm(ob(cm(G_document, "getElementById", "cx-fed"), "classList"), "toggle", "hungry", !dogru(fed))
setHTML("cx-snd", svgI("sound"))
cm(ob(cm(G_document, "getElementById", "cx-snd"), "classList"), "toggle", "off", !(say(ob(ob(GAME, "settings"), "sfxVol")) > 0.0))
cm(ob(cm(G_document, "getElementById", "cx-turn"), "classList"), "toggle", "on", !!dogru(ob(ob(ob(G_World, "catRoom"), "st"), "turned")))
setHTML("cx-tabs", cm(cm(diz(diz("besle", "Besle"), diz("oyna", "Oyna"), diz("bakim", "Bakım"), diz("gorun", "Görünüm"), diz("bag", "Bağınız")), "map", Fn f871@{ a_ -> 
val p872: Any? = a_.al(0)
var k: Any? = sira(p872, 0)
var n: Any? = sira(p872, 1)
return@f871 ("<button aria-pressed=\"" + yaz(es(T, k)) + "\" onclick=\"catTab('" + yaz(k) + "')\">" + yaz(n) + "</button>")
Yok }), "join", ""))
setHTML("cat-list", (if (es(T, "besle")) ("<div class=\"foods\">" + yaz(cm(cm(genel("Object.keys", CAT_FOOD), "map", Fn f873@{ a_ -> 
var f: Any? = a_.al(0)
var d: Any? = ob(CAT_FOOD, f)
var s: Any? = veya(ob(ob(GAME, "inventory"), (if (es(f, "sut")) "milk" else f))) { 0.0 }
var c: Any? = foodCost(f)
var dis: Any? = (if ((!es(f, "sut"))) !dogru(s) else (!dogru(s) && kiyas("<", ob(GAME, "money"), c)))
var fav: Any? = ve(ve(ob(it, "seen")) { ob(ob(it, "seen"), f) }) { es(catFav(it), f) }
return@f873 ("<div class=\"pc food " + (if (dogru(dis)) "lock" else "") + "\"><div class=\"pc-i ico\">" + yaz(svgI(ob(d, "icon"))) + (if (dogru(fav)) "<span class=\"pc-n\">En sevdiği</span>" else "") + "</div><b>" + yaz(ob(d, "name")) + "</b><small>" + yaz(ob(d, "dk")) + " dk tok, +" + yaz((if (dogru(fav)) (say(ob(d, "love")) * 2.0) else ob(d, "love"))) + " sevgi</small><button class=\"pc-b\" onclick=\"feedCat('" + yaz(f) + "')\" " + (if (dogru(dis)) "disabled" else "") + ">" + yaz((if (dogru(s)) ("Ver<i>" + yaz(fmtN(s)) + " tane var</i>") else (if (es(f, "balik")) "Yok<i>Gölden tut</i>" else (if (es(f, "tavuk")) ("Yok<i>" + (if (dogru(say(ob(coops(), "length")))) "Kümesten topla" else "Kümes kur") + "</i>") else art(fmtN(c), COIN))))) + "</button></div>")
Yok }), "join", "")) + "</div>") else (if (es(T, "oyna")) oynaHTML(it) else (if (es(T, "bakim")) bakimHTML(it) else (if (es(T, "gorun")) ("<label class=\"cx-l\">Adı<input class=\"catname\" maxlength=\"14\" value=\"" + yaz(esc(catName(it))) + "\" onchange=\"nameCat(this.value)\"></label><div class=\"coats\">" + yaz(cm(cm(COATS, "map", Fn f874@{ a_ -> 
var n: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f874 ("<button aria-pressed=\"" + yaz(es(pk, i)) + "\" onclick=\"coatCat(" + yaz(i) + ")\"><i style=\"background:linear-gradient(135deg," + yaz(ob(COATC, i)) + ")\"></i>" + yaz(n) + "</button>")
Yok }), "join", "")) + "</div><h4 class=\"cx-h4\">Göz rengi</h4><div class=\"eyes\">" + yaz(cm(cm(EYES, "map", Fn f875@{ a_ -> 
val p876: Any? = a_.al(0)
var n: Any? = sira(p876, 0)
var c: Any? = sira(p876, 1)
var i: Any? = a_.al(1)
return@f875 ("<button aria-pressed=\"" + yaz(es(catEye(it), i)) + "\" onclick=\"eyeCat(" + yaz(i) + ")\" aria-label=\"" + yaz(n) + "\"><i style=\"background:" + yaz((if (es(i, 6.0)) ("linear-gradient(90deg," + yaz(c) + ")") else c)) + "\"></i>" + yaz(n) + "</button>")
Yok }), "join", "")) + "</div><h4 class=\"cx-h4\">Kıyafet ve takı</h4>" + (if (dogru(ob(CT, "tryA"))) ("<div class=\"acb\"><span><b>" + yaz(ob(ob(CACC, ob(CT, "tryA")), 0.0)) + "</b><small>" + (if (kiyas(">=", ob(GAME, "money"), ob(ob(CACC, ob(CT, "tryA")), 1.0))) "Deniyor, yakıştı mı?" else ("" + yaz(fmtN((say(ob(ob(CACC, ob(CT, "tryA")), 1.0)) - say(ob(GAME, "money"))))) + " altın eksik")) + "</small></span><button class=\"pc-b\" onclick=\"buyAcc()\" " + (if (kiyas(">=", ob(GAME, "money"), ob(ob(CACC, ob(CT, "tryA")), 1.0))) "" else "disabled") + ">" + yaz(fmtN(ob(ob(CACC, ob(CT, "tryA")), 1.0))) + yaz(COIN) + "<i>Satın al</i></button></div>") else "") + "<div class=\"coats\">" + yaz(cm(cm(ACC_ORD, "map", Fn f877@{ a_ -> 
var i: Any? = a_.al(0)
var o: Any? = accOwn(i)
var on: Any? = (if (dogru(ob(CT, "tryA"))) es(ob(CT, "tryA"), i) else es(bit("|", say(ob(it, "acc")), 0.0), i))
return@f877 ("<button class=\"" + (if ((dogru(ob(CT, "tryA")) && es(ob(CT, "tryA"), i))) "try" else "") + "\" aria-pressed=\"" + yaz(on) + "\" onclick=\"accCat(" + yaz(i) + ")\">" + yaz(ob(ob(CACC, i), 0.0)) + "<small>" + yaz((if (!dogru(i)) "" else (if (dogru(o)) "Senin" else art(fmtN(ob(ob(CACC, i), 1.0)), COIN)))) + "</small></button>")
Yok }), "join", "")) + "</div>") else ("" + (if (dogru(h)) "<button class=\"pc-b cx-call\" onclick=\"callCat()\">Tarlaya, yanına çağır</button>" else "") + "<ul class=\"perks\">" + yaz(cm(cm(CAT_PERK, "map", Fn f878@{ a_ -> 
var p: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f878 ("<li class=\"" + (if (kiyas("<", i, h)) "on" else "") + "\">" + yaz(HEART) + "<div><b>" + yaz(art(i, 1.0)) + ". kalp</b>" + yaz(p) + "</div>" + (if (kiyas("<", i, h)) "" else ("<em>" + yaz(ob(CAT_HEART, i)) + "</em>")) + "</li>")
Yok }), "join", "")) + "</ul><p class=\"cx-n\"><b>Huyu: " + yaz(ob(CTRAIT, catTrait(it))) + ".</b> " + yaz(ob(CTRAITT, catTrait(it))) + ".</p><p class=\"cx-n\">" + (if (dogru(ob(it, "spot"))) ("" + yaz(esc(catName(it))) + " en çok " + yaz(ob(CSPOT, catSpot(it))) + " okşatmayı sever.") else "Bir yerini okşatmayı daha çok seviyor. Okşayarak bul.") + "</p>"))))))
return Yok
}
val renderCat_f = Fn { a_ -> renderCat() }

fun curveOf(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var p: Any? = a0_
var t: Any? = a1_
var dur: Any? = a2_
var pts: Any? = a3_
cm(p, "setValueAtTime", ob(ob(pts, 0.0), 1.0), t)
d879@ for (e879 in yinele(cm(pts, "slice", 1.0))) {
val p880: Any? = e879
var k: Any? = sira(p880, 0)
var v: Any? = sira(p880, 1)
cm(p, "linearRampToValueAtTime", v, art(t, (say(k) * say(dur))))
}
return Yok
}
val curveOf_f = Fn { a_ -> curveOf(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun noiseBuf(a0_: Any? = Yok): Any? {
var A: Any? = a0_
if ((dogru(NOISE) && es(ob(NOISE, "sampleRate"), ob(A, "sampleRate")))) {
return NOISE
}
var b: Any? = (cm(A, "createBuffer", 1.0, (say(ob(A, "sampleRate")) * 2.0), ob(A, "sampleRate"))).also { q881 -> NOISE = q881 }
var d: Any? = cm(b, "getChannelData", 0.0)
run {
var i: Any? = 0.0
d882@ while ((say(i) < say(ob(d, "length")))) {
ata(d, i, ((rastgele() * 2.0) - 1.0))
i = say(i) + 1.0
}
}
return b
}
val noiseBuf_f = Fn { a_ -> noiseBuf(a_.al(0)) }

fun vMeow(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var A: Any? = a0_
var out: Any? = a1_
var t: Any? = a2_
var o: Any? = a3_
var s: Any? = cm(A, "createOscillator")
var s2: Any? = cm(A, "createOscillator")
var src: Any? = cm(A, "createGain")
var env: Any? = cm(A, "createGain")
var vb: Any? = cm(A, "createOscillator")
var vg: Any? = cm(A, "createGain")
ata(s, "type", "sawtooth")
ata(s2, "type", "triangle")
var P: Any? = Yok
P = cm(ob(o, "p"), "map", Fn f883@{ a_ -> 
val p884: Any? = a_.al(0)
var k: Any? = sira(p884, 0)
var v: Any? = sira(p884, 1)
return@f883 diz(k, (say(v) * say(ob(o, "tone"))))
Yok })
curveOf(ob(s, "frequency"), t, ob(o, "d"), P)
curveOf(ob(s2, "frequency"), t, ob(o, "d"), P)
ata(ob(vb, "frequency"), "value", veya(ob(o, "trill")) { 6.5 })
ata(ob(vg, "gain"), "value", (if (dogru(ob(o, "trill"))) 60.0 else 9.0))
cm(vb, "connect", vg)
cm(vg, "connect", ob(s, "frequency"))
cm(vg, "connect", ob(s2, "frequency"))
cm(s, "connect", src)
cm(s2, "connect", src)
var n: Any? = cm(A, "createBufferSource")
var ng: Any? = cm(A, "createGain")
ata(n, "buffer", noiseBuf(A))
ata(n, "loop", true)
ata(ob(ng, "gain"), "value", veya(ob(o, "breath")) { 0.1 })
cm(n, "connect", ng)
cm(ng, "connect", src)
d885@ for (e885 in yinele(diz(diz(ob(o, "f1"), 5.0, 1.0), diz(ob(o, "f2"), 7.0, 0.75), diz(diz(diz(0.0, 3100.0), diz(1.0, 3400.0)), 8.0, 0.22)))) {
val p886: Any? = e885
var pts: Any? = sira(p886, 0)
var q: Any? = sira(p886, 1)
var g: Any? = sira(p886, 2)
var f: Any? = cm(A, "createBiquadFilter")
var fg: Any? = cm(A, "createGain")
ata(f, "type", "bandpass")
ata(ob(f, "Q"), "value", q)
curveOf(ob(f, "frequency"), t, ob(o, "d"), pts)
ata(ob(fg, "gain"), "value", g)
cm(src, "connect", f)
cm(f, "connect", fg)
cm(fg, "connect", env)
}
var dry: Any? = cm(A, "createGain")
ata(ob(dry, "gain"), "value", 0.07)
cm(src, "connect", dry)
cm(dry, "connect", env)
cm(ob(env, "gain"), "setValueAtTime", 0.0, t)
d887@ for (e887 in yinele(veya(ob(o, "e")) { diz(diz(0.12, 0.8), diz(0.35, 1.0), diz(0.7, 0.75), diz(1.0, 0.0)) })) {
val p888: Any? = e887
var k: Any? = sira(p888, 0)
var v: Any? = sira(p888, 1)
cm(ob(env, "gain"), "linearRampToValueAtTime", (say(v) * say(ob(o, "v"))), art(t, (say(k) * say(ob(o, "d")))))
}
cm(env, "connect", out)
d889@ for (e889 in yinele(diz(s, s2, vb, n))) {
var x: Any? = e889
cm(x, "start", t)
cm(x, "stop", art(art(t, ob(o, "d")), 0.03))
}
return Yok
}
val vMeow_f = Fn { a_ -> vMeow(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun vNoise(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok, a8_: Any? = Yok): Any? {
var A: Any? = a0_
var out: Any? = a1_
var t: Any? = a2_
var d: Any? = a3_
var f0: Any? = a4_
var f1: Any? = a5_
var q: Any? = a6_
var v: Any? = a7_
var am: Any? = a8_
var n: Any? = cm(A, "createBufferSource")
var f: Any? = cm(A, "createBiquadFilter")
var g: Any? = cm(A, "createGain")
ata(n, "buffer", noiseBuf(A))
ata(n, "loop", true)
ata(ob(n, "playbackRate"), "value", (0.9 + (rastgele() * 0.2)))
ata(f, "type", "bandpass")
ata(ob(f, "Q"), "value", q)
cm(ob(f, "frequency"), "setValueAtTime", f0, t)
cm(ob(f, "frequency"), "linearRampToValueAtTime", f1, art(t, d))
cm(ob(g, "gain"), "setValueAtTime", 0.0, t)
cm(ob(g, "gain"), "linearRampToValueAtTime", v, art(t, (say(d) * 0.3)))
cm(ob(g, "gain"), "linearRampToValueAtTime", 0.0, art(t, d))
cm(n, "connect", f)
cm(f, "connect", g)
if (dogru(am)) {
var m: Any? = cm(A, "createGain")
var o: Any? = cm(A, "createOscillator")
var og: Any? = cm(A, "createGain")
ata(ob(m, "gain"), "value", 0.5)
ata(ob(og, "gain"), "value", 0.5)
ata(ob(o, "frequency"), "value", am)
cm(o, "connect", og)
cm(og, "connect", ob(m, "gain"))
cm(g, "connect", m)
cm(m, "connect", out)
cm(o, "start", t)
cm(o, "stop", art(t, d))
} else {
cm(g, "connect", out)
}
cm(n, "start", t, rastgele())
cm(n, "stop", art(art(t, d), 0.02))
return Yok
}
val vNoise_f = Fn { a_ -> vNoise(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7), a_.al(8)) }

fun catTone(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (0.86 + ((((say(ob(it, "id")) * 37.0) % 100.0) / 100.0) * 0.34))
}
val catTone_f = Fn { a_ -> catTone(a_.al(0)) }

fun catSay(a0_: Any? = Yok): Any? {
var k: Any? = a0_
try {
var it: Any? = catOf(ob(CT, "id"))
var now: Any? = simdi()
if ((((((!dogru(it) || !dogru(ob(CT, "on"))) || !dogru(ob(VOICE, k))) || (say(ob(ob(GAME, "settings"), "sfxVol")) <= 0.0)) || (!es(ob(audioCtx, "state"), "running"))) || ((say(now) - say(veya(ob(sayT, k)) { 0.0 })) < 90.0))) {
return Yok
}
ata(sayT, k, now)
var g: Any? = cm(audioCtx, "createGain")
ata(ob(g, "gain"), "value", ((say(ob(ob(GAME, "settings"), "sfxVol")) / 100.0) * 0.42))
cm(g, "connect", ob(audioCtx, "destination"))
cm(VOICE, k, audioCtx, g, art(ob(audioCtx, "currentTime"), 0.01), catTone(it))
} catch (h907: Exception) {
val alt1: Any? = hata(h907)
}
return Yok
}
val catSay_f = Fn { a_ -> catSay(a_.al(0)) }

fun meow(): Any? {
cm(ob(G_World, "catRoom"), "meow")
catSay("miyav")
return Yok
}
val meow_f = Fn { a_ -> meow() }

fun hiss(): Any? {
catSay("tis")
if ((rastgele() < 0.5)) {
sonra(Fn f908@{ a_ -> 
return@f908 catSay("homur")
Yok }, 450.0)
}
return Yok
}
val hiss_f = Fn { a_ -> hiss() }

fun purrBuf(a0_: Any? = Yok): Any? {
var A: Any? = a0_
var R: Any? = ob(A, "sampleRate")
var n: Any? = kotlin.math.floor((say(R) * 2.4))
var b: Any? = cm(A, "createBuffer", 1.0, n, R)
var d: Any? = cm(b, "getChannelData", 0.0)
var l1: Any? = 0.0
var l2: Any? = 0.0
var h: Any? = 0.0
run {
var i: Any? = 0.0
d909@ while (kiyas("<", i, n)) {
var t: Any? = (say(i) / say(R))
var inh: Any? = (say(t) < 1.1)
var br: Any? = us(kotlin.math.sin((Math.PI * (if (dogru(inh)) (say(t) / 1.1) else ((say(t) - 1.1) / 1.3)))), 0.5)
var hz: Any? = (if (dogru(inh)) 27.0 else 24.0)
var ph: Any? = ((say(t) * say(hz)) % 1.0)
var pl: Any? = kotlin.math.exp(((-say(ph)) * 7.0))
var c: Any? = (if (dogru(inh)) 0.16 else 0.1)
var x: Any? = (((rastgele() * 2.0) - 1.0) * say(pl))
l1 = art(l1, ((say(x) - say(l1)) * say(c)))
l2 = art(l2, ((say(l1) - say(l2)) * say(c)))
h = art(h, ((say(l2) - say(h)) * 0.02))
var body: Any? = (((kotlin.math.sin(((6.2832 * (if (dogru(inh)) 270.0 else 215.0)) * say(t))) * say(pl)) * 0.22) + ((kotlin.math.sin(((6.2832 * (if (dogru(inh)) 410.0 else 330.0)) * say(t))) * say(pl)) * 0.12))
ata(d, i, ((say(art(((say(l2) - say(h)) * 3.4), body)) * say(br)) * (if (dogru(inh)) 0.85 else 1.0)))
i = say(i) + 1.0
}
}
var m: Any? = 0.0
d910@ for (e910 in yinele(d)) {
var v: Any? = e910
m = enb(say(m), kotlin.math.abs(say(v)))
}
run {
var i: Any? = 0.0
d911@ while (kiyas("<", i, n)) {
ata(d, i, say(ob(d, i)) / (say(m)))
i = say(i) + 1.0
}
}
return b
}
val purrBuf_f = Fn { a_ -> purrBuf(a_.al(0)) }

fun purrSet(a0_: Any? = Yok): Any? {
var v: Any? = a0_
try {
if (!dogru(PR)) {
if ((!dogru(v) || (!es(ob(audioCtx, "state"), "running")))) {
return Yok
}
var s: Any? = cm(audioCtx, "createBufferSource")
var m: Any? = cm(audioCtx, "createGain")
ata(s, "buffer", purrBuf(audioCtx))
ata(s, "loop", true)
ata(ob(s, "playbackRate"), "value", 0.95)
ata(ob(m, "gain"), "value", 0.0)
cm(s, "connect", m)
cm(m, "connect", ob(audioCtx, "destination"))
cm(s, "start")
PR = nes("m", m, "v", 0.0)
}
var t: Any? = (((say(v) * say(ob(ob(GAME, "settings"), "sfxVol"))) / 100.0) * 0.5)
if ((!es(ob(PR, "v"), t))) {
ata(PR, "v", t)
cm(ob(ob(PR, "m"), "gain"), "setTargetAtTime", t, ob(audioCtx, "currentTime"), 0.18)
}
} catch (h912: Exception) {
val alt1: Any? = hata(h912)
}
return Yok
}
val purrSet_f = Fn { a_ -> purrSet(a_.al(0)) }

fun catTrait(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (((say(ob(it, "id")) * 5.0) + 1.0) % 4.0)
}
val catTrait_f = Fn { a_ -> catTrait(a_.al(0)) }

fun accOwn(a0_: Any? = Yok): Any? {
var i: Any? = a0_
return veya(!dogru(i)) { cm(veya(ob(GAME, "catWear")) { ata(GAME, "catWear", diz()) }, "includes", i) }
}
val accOwn_f = Fn { a_ -> accOwn(a_.al(0)) }

fun accCat(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var it: Any? = catOf(ob(CT, "id"))
playSystemBeep("click")
cm(ob(G_World, "catRoom"), "acc", i)
cm(ob(G_World, "catRoom"), "hop")
sonra(Fn f913@{ a_ -> 
return@f913 catSay((if (es(i, 1.0)) "zil" else "mrrp"))
Yok }, 120.0)
if (dogru(accOwn(i))) {
ata(it, "acc", i)
ata(CT, "tryA", 0.0)
saveGame()
} else {
ata(CT, "tryA", i)
}
renderCat()
return Yok
}
val accCat_f = Fn { a_ -> accCat(a_.al(0)) }

fun buyAcc(): Any? {
var it: Any? = catOf(ob(CT, "id"))
var i: Any? = ob(CT, "tryA")
var c: Any? = ve(i) { ob(ob(CACC, i), 1.0) }
if ((!dogru(i) || kiyas("<", ob(GAME, "money"), c))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
cm(ob(GAME, "catWear"), "push", i)
ata(it, "acc", i)
ata(CT, "tryA", 0.0)
playSystemBeep("coin")
haptic("high")
sonra(Fn f914@{ a_ -> 
return@f914 catSay("miyav")
Yok }, 200.0)
toast(("<b>" + yaz(ob(ob(CACC, i), 0.0)) + " artık senin</b>Bütün kedilerin takabilir"))
saveGame()
renderCat()
return Yok
}
val buyAcc_f = Fn { a_ -> buyAcc() }

fun dropTry(): Any? {
if (!dogru(ob(CT, "tryA"))) {
return Yok
}
ata(CT, "tryA", 0.0)
var it: Any? = catOf(ob(CT, "id"))
if ((dogru(it) && dogru(ob(CT, "on")))) {
cm(ob(G_World, "catRoom"), "acc", bit("|", say(ob(it, "acc")), 0.0))
}
return Yok
}
val dropTry_f = Fn { a_ -> dropTry() }

fun eyeCat(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var it: Any? = catOf(ob(CT, "id"))
ata(it, "eye", i)
playSystemBeep("click")
cm(ob(G_World, "catRoom"), "eyes", i)
cm(G_World, "recoat")
cm(ob(G_World, "catRoom"), "hop")
saveGame()
renderCat()
return Yok
}
val eyeCat_f = Fn { a_ -> eyeCat(a_.al(0)) }

fun catSound(): Any? {
var on: Any? = (say(ob(ob(GAME, "settings"), "sfxVol")) > 0.0)
if (dogru(on)) {
ata(CT, "vol", ob(ob(GAME, "settings"), "sfxVol"))
}
updateSetting("sfx", (if (dogru(on)) 0.0 else veya(ob(CT, "vol")) { 60.0 }))
ata(ob(GAME, "settings"), "sfxVol", (if (dogru(on)) 0.0 else veya(ob(CT, "vol")) { 60.0 }))
if (es(ob(audioCtx, "state"), "suspended")) {
cm(audioCtx, "resume")
}
if (dogru(on)) {
purrSet(0.0)
} else {
sonra(Fn f915@{ a_ -> 
return@f915 catSay("miyav")
Yok }, 150.0)
}
saveGame()
renderCat()
return Yok
}
val catSound_f = Fn { a_ -> catSound() }

fun nd(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var now: Any? = simdi()
var n: Any? = veya(ob(it, "nd")) { ata(it, "nd", nes("e", 80.0, "f", 55.0, "c", 75.0, "t", now, "r", nes())) }
var m: Any? = enk(720.0, ((say(now) - say(ob(n, "t"))) / 60000.0))
ata(n, "t", now)
if ((say(m) <= 0.0)) {
return n
}
var live: Any? = ve(ve(ob(CT, "on")) { es(ob(CT, "id"), ob(it, "id")) }) { (say(m) < 1.0) }
var sl: Any? = ob(it, "slp")
ata(n, "e", (if (dogru(sl)) enk(100.0, say(art(ob(n, "e"), (say(m) * 18.0)))) else (if (dogru(live)) enb(4.0, (say(ob(n, "e")) - (say(m) * 0.8))) else enk(90.0, say(art(ob(n, "e"), (say(m) * 0.8)))))))
ata(n, "f", enb(12.0, (say(ob(n, "f")) - (say(m) * (if (dogru(sl)) 0.1 else 0.45)))))
ata(n, "c", enb(12.0, (say(ob(n, "c")) - (say(m) * 0.22))))
if (((dogru(sl) && !dogru(live)) && (say(ob(n, "e")) >= 100.0))) {
ata(it, "slp", 0.0)
}
return n
}
val nd_f = Fn { a_ -> nd(a_.al(0)) }

fun needV(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var it: Any? = a0_
var k: Any? = a1_
return (if (es(k, "karin")) enk(100.0, ((enb(0.0, (say(ob(it, "fed")) - simdi())) / say(FED_MS)) * 100.0)) else ob(nd(it), k))
}
val needV_f = Fn { a_ -> needV(a_.al(0), a_.al(1)) }

fun needAdd(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var it: Any? = a0_
var k: Any? = a1_
var v: Any? = a2_
var n: Any? = nd(it)
var o: Any? = ob(n, k)
ata(n, k, enb(0.0, enk(100.0, say(art(ob(n, k), v)))))
if ((((say(o) < 95.0) && (say(ob(n, k)) >= 95.0)) && ((simdi() - say(veya(ob(ob(n, "r"), k)) { 0.0 })) > (15.0 * 60000.0)))) {
ata(ob(n, "r"), k, simdi())
catLove(it, 3.0)
toast(("<b>" + yaz(esc(catName(it))) + " çok mutlu</b>" + yaz(ob(nes("f", "Oyuna doydu", "c", "Tüyleri pırıl pırıl", "e", "Uykusunu aldı"), k)) + ", +3 sevgi"))
}
return Yok
}
val needAdd_f = Fn { a_ -> needAdd(a_.al(0), a_.al(1), a_.al(2)) }

fun needsHTML(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return cm(cm(NEED, "map", Fn f916@{ a_ -> 
val p917: Any? = a_.al(0)
var k: Any? = sira(p917, 0)
var ic: Any? = sira(p917, 1)
var n: Any? = sira(p917, 2)
var v: Any? = yuvarla(say(needV(it, k)))
return@f916 ("<button class=\"" + (if ((say(v) < 30.0)) "low" else "") + "\" style=\"--v:" + yaz(v) + "\" onclick=\"needTip('" + yaz(k) + "')\" aria-label=\"" + yaz(n) + " yüzde " + yaz(v) + "\">" + yaz(svgI(ic)) + "</button>")
Yok }), "join", "")
}
val needsHTML_f = Fn { a_ -> needsHTML(a_.al(0)) }

fun needTip(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var q: Any? = Yok
q = cm(NEED, "find", Fn f918@{ a_ -> 
var n: Any? = a_.al(0)
return@f918 es(ob(n, 0.0), k)
Yok })
var it: Any? = catOf(ob(CT, "id"))
playSystemBeep("click")
toast(("<b>" + yaz(ob(q, 2.0)) + " %" + yaz(yuvarla(say(needV(it, k)))) + "</b>" + yaz(ob(q, 3.0))))
return Yok
}
val needTip_f = Fn { a_ -> needTip(a_.al(0)) }

fun oynaHTML(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var t: Any? = (say(ob(nd(it), "e")) < 14.0)
return ("<div class=\"cg\">" + yaz(cm(cm(genel("Object.keys", CPLAY), "map", Fn f919@{ a_ -> 
var k: Any? = a_.al(0)
var g: Any? = ob(CPLAY, k)
var r: Any? = ob(veya(ob(it, "rec")) { nes() }, k)
return@f919 ("<button onclick=\"catPlay('" + yaz(k) + "')\" " + (if (dogru(t)) "disabled" else "") + "><svg viewBox=\"0 0 64 50\" class=\"" + yaz(k) + "\">" + yaz(ob(CPIC, k)) + "</svg><span><b>" + yaz(ob(g, "n")) + "</b><small>" + yaz((if (dogru(t)) "Çok yorgun" else ob(g, "d"))) + "</small>" + (if (dogru(r)) ("<em>Rekor " + yaz(r) + "</em>") else "") + "</span></button>")
Yok }), "join", "")) + "</div>")
}
val oynaHTML_f = Fn { a_ -> oynaHTML(a_.al(0)) }

fun bakimHTML(a0_: Any? = Yok): Any? {
var it: Any? = a0_
var n: Any? = nd(it)
var s: Any? = ob(it, "slp")
var B: Any? = Yok
B = Fn f920@{ a_ -> 
var ic: Any? = a_.al(0)
var b: Any? = a_.al(1)
var d: Any? = a_.al(2)
var fn: Any? = a_.al(3)
var on: Any? = a_.al(4)
var dis: Any? = a_.al(5)
return@f920 ("<button class=\"" + (if (dogru(on)) "on" else "") + "\" onclick=\"" + yaz(fn) + "\" " + (if (dogru(dis)) "disabled" else "") + ">" + yaz(ic) + "<span><b>" + yaz(b) + "</b><small>" + yaz(d) + "</small></span></button>")
Yok }
return ("<div class=\"cb\">" + yaz(cal(B, "<svg viewBox=\"0 0 48 48\"><rect x=\"6\" y=\"6\" width=\"36\" height=\"13\" rx=\"6\" fill=\"#d9576d\"/><path d=\"M10 19v14M16 19v17M22 19v18M28 19v18M34 19v17M39 19v14\" stroke=\"#8a5a30\" stroke-width=\"3\" stroke-linecap=\"round\"/></svg>", (if (dogru(ob(CT, "tool"))) "Tarağı bırak" else "Tüylerini tara"), (if (dogru(ob(CT, "tool"))) "Tarağı tüylerinde gezdir" else ("Temizlik %" + yaz(yuvarla(say(ob(n, "c")))) + ", " + yaz(ob(diz("bahar tüyü", "yaz tüyü, kısa", "tüyleri kalınlaşıyor", "kış kürkü, kabarık"), seasonIdx())))), "catTool()", ob(CT, "tool"), s)) + yaz(cal(B, svgI("note"), (if (dogru(s)) "Uyandır" else "Ninniyle uyut"), (if (dogru(s)) ("Dinleniyor, enerji %" + yaz(yuvarla(say(ob(n, "e"))))) else (if ((say(ob(n, "e")) > 85.0)) "Hiç uykusu yok" else ("Enerji %" + yaz(yuvarla(say(ob(n, "e"))))))), (if (dogru(s)) "catWake()" else "catSleep()"), s, (!dogru(s) && (say(ob(n, "e")) > 85.0)))) + "</div>")
}
val bakimHTML_f = Fn { a_ -> bakimHTML(a_.al(0)) }

fun catTool(): Any? {
var it: Any? = catOf(ob(CT, "id"))
ata(CT, "tool", !dogru(ob(CT, "tool")))
playSystemBeep("click")
if ((dogru(ob(CT, "tool")) && !dogru(ob(ob(ob(G_World, "catRoom"), "st"), "turned")))) {
cm(ob(G_World, "catRoom"), "turnBack", true)
} else {
if (!dogru(ob(CT, "tool"))) {
cm(ob(G_World, "catRoom"), "turnBack", false)
}
}
renderCat()
return Yok
}
val catTool_f = Fn { a_ -> catTool() }

fun catTurn(): Any? {
var it: Any? = catOf(ob(CT, "id"))
if ((dogru(ob(it, "slp")) || es(ob(ob(ob(G_World, "catRoom"), "st"), "act"), "sleep"))) {
return toast(("<b>" + yaz(esc(catName(it))) + " uyuyor</b>Uyanınca döner"))
}
if ((dogru(catCross()) || (say(ob(ob(ob(G_World, "catRoom"), "st"), "eat")) > 0.0))) {
return Yok
}
var v: Any? = !dogru(ob(ob(ob(G_World, "catRoom"), "st"), "turned"))
ata(CT, "tool", false)
playSystemBeep("click")
catSay("mrrp")
cm(ob(G_World, "catRoom"), "turnBack", v)
renderCat()
return Yok
}
val catTurn_f = Fn { a_ -> catTurn() }

fun catSleep(): Any? {
var it: Any? = catOf(ob(CT, "id"))
ata(CT, "tool", false)
ata(it, "slp", 1.0)
cm(ob(G_World, "catRoom"), "sleep")
lullaby()
renderCat()
saveGame()
return Yok
}
val catSleep_f = Fn { a_ -> catSleep() }

fun catWake(a0_: Any? = Yok): Any? {
var soft: Any? = (if (a0_ === Yok) true else a0_)
var it: Any? = catOf(ob(CT, "id"))
if (!dogru(it)) {
return Yok
}
ata(it, "slp", 0.0)
lullaby(true)
if (dogru(soft)) {
cm(ob(G_World, "catRoom"), "wake")
}
renderCat()
saveGame()
return Yok
}
val catWake_f = Fn { a_ -> catWake(a_.al(0)) }

fun lullaby(a0_: Any? = Yok): Any? {
var stop: Any? = a0_
try {
if (dogru(LG)) {
var g: Any? = LG
LG = null
cm(ob(g, "gain"), "setTargetAtTime", 0.0, ob(audioCtx, "currentTime"), 0.3)
}
if (((dogru(stop) || (say(ob(ob(GAME, "settings"), "sfxVol")) <= 0.0)) || (!es(ob(audioCtx, "state"), "running")))) {
return Yok
}
var A: Any? = audioCtx
var g: Any? = (cm(A, "createGain")).also { q921 -> LG = q921 }
ata(ob(g, "gain"), "value", ((say(ob(ob(GAME, "settings"), "sfxVol")) / 100.0) * 0.16))
cm(g, "connect", ob(A, "destination"))
var N: Any? = Yok
N = Fn f922@{ a_ -> 
var t: Any? = a_.al(0)
var m: Any? = a_.al(1)
var v: Any? = a_.al(2)
var d: Any? = a_.al(3)
d923@ for (e923 in yinele(diz(diz(1.0, 1.0), diz(3.01, 0.22)))) {
val p924: Any? = e923
var k: Any? = sira(p924, 0)
var q: Any? = sira(p924, 1)
var o: Any? = cm(A, "createOscillator")
var e: Any? = cm(A, "createGain")
ata(ob(o, "frequency"), "value", ((440.0 * us(2.0, ((say(m) - 69.0) / 12.0))) * say(k)))
cm(ob(e, "gain"), "setValueAtTime", 0.0, t)
cm(ob(e, "gain"), "linearRampToValueAtTime", (say(v) * say(q)), art(t, 0.008))
cm(ob(e, "gain"), "exponentialRampToValueAtTime", 0.0008, art(t, (say(d) / say(k))))
cm(o, "connect", e)
cm(e, "connect", g)
cm(o, "start", t)
cm(o, "stop", art(t, d))
}
Yok }
var B: Any? = 0.62
var t0: Any? = art(ob(A, "currentTime"), 0.15)
run {
var r: Any? = 0.0
d925@ while ((say(r) < 2.0)) {
d926@ for (e926 in yinele(LUL)) {
val p927: Any? = e926
var b: Any? = sira(p927, 0)
var m: Any? = sira(p927, 1)
cal(N, art(t0, (say(art(b, (say(r) * 16.0))) * say(B))), m, 0.8, 1.7)
}
d928@ for (e928 in yinele(LBASS)) {
val p929: Any? = e928
var b: Any? = sira(p929, 0)
var m: Any? = sira(p929, 1)
cal(N, art(t0, (say(art(b, (say(r) * 16.0))) * say(B))), art(m, 12.0), 0.4, 2.2)
}
r = say(r) + 1.0
}
}
} catch (h930: Exception) {
val alt1: Any? = hata(h930)
}
return Yok
}
val lullaby_f = Fn { a_ -> lullaby(a_.al(0)) }

fun catPlay(a0_: Any? = Yok): Any? {
var k: Any? = a0_
jobHit("oyna")
dropTry()
var it: Any? = catOf(ob(CT, "id"))
var n: Any? = nd(it)
if ((say(ob(n, "e")) < 14.0)) {
return toast(("<b>" + yaz(esc(catName(it))) + " çok yorgun</b>Önce biraz uyusun"))
}
if (dogru(ob(it, "slp"))) {
catWake(false)
}
ata(CT, "tool", false)
ata(CT, "play", k)
ata(CT, "pres", null)
playSystemBeep("click")
purrSet(0.0)
ata(ob(ob(G_World, "catRoom"), "st"), "turned", false)
ata(ob(ob(G_World, "catRoom"), "st"), "tired", (say(ob(n, "e")) < 35.0))
cm(ob(G_World, "catRoom"), "play", k)
cm(ob(cm(G_document, "getElementById", "catx"), "classList"), "add", "play")
catHud()
sonra(Fn f931@{ a_ -> 
return@f931 catSay("mrrp")
Yok }, 300.0)
return Yok
}
val catPlay_f = Fn { a_ -> catPlay(a_.al(0)) }

fun catPlayEnd(): Any? {
playSystemBeep("click")
ata(CT, "play", "")
cm(ob(G_World, "catRoom"), "stopPlay")
cm(ob(cm(G_document, "getElementById", "catx"), "classList"), "remove", "play")
ata(cm(G_document, "getElementById", "cx-end"), "innerHTML", "")
ata(CT, "tab", "oyna")
renderCat()
sonra(catLayout_f, 16.0)
return Yok
}
val catPlayEnd_f = Fn { a_ -> catPlayEnd() }

fun catHud(a0_: Any? = Yok): Any? {
var msg: Any? = a0_
var G: Any? = ob(ob(G_World, "catRoom"), "G")
if ((!dogru(G) || !dogru(ob(CT, "play")))) {
return Yok
}
var g: Any? = ob(CPLAY, ob(CT, "play"))
setHTML("cx-pn", ("<b>" + yaz(ob(G, "n")) + "</b><small>" + yaz(ob(g, "u")) + "</small>"))
setHTML("cx-pt", (if ((((say(ob(G, "left")) > 0.0) || es(ob(CT, "play"), "lazer")) || es(ob(CT, "play"), "tuy"))) ("<i><s style=\"width:" + yaz(enb(0.0, ((say(ob(G, "left")) / 30.0) * 100.0))) + "%\"></s></i>") else ("<em>" + (if (es(ob(CT, "play"), "top")) ("Atış " + yaz(enk(say(ob(G, "max")), say(ob(G, "th")))) + "/" + yaz(ob(G, "max"))) else ("Tur " + yaz(enk(say(ob(G, "max")), say(art(ob(G, "r"), 1.0)))) + "/" + yaz(ob(G, "max")))) + "</em>")))
setHTML("cx-ph", (if (dogru(ob(G, "done"))) "" else cm(("<span>" + yaz((if (es(ob(G, "k"), "kutu")) veya(ob(nes("mix", "Gözünü ayırma", "pick", "Hangi kutuda? Dokun", "show", (if (dogru(ob(G, "ok"))) "Buldun!" else "Orada değilmiş")), ob(G, "s"))) { ob(g, "h") } else (if (((say(ob(G, "t")) > 5.0) && dogru(ob(G, "n")))) "" else ob(g, "h")))) + "</span>"), "replace", "<span></span>", "")))
return Yok
}
val catHud_f = Fn { a_ -> catHud(a_.al(0)) }

fun catEvt(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var e: Any? = a0_
var n: Any? = a1_
var it: Any? = catOf(ob(CT, "id"))
if ((!dogru(it) || !dogru(ob(CT, "play")))) {
return Yok
}
if (es(e, "catch")) {
playSystemBeep("coin")
haptic("hold")
needAdd(it, "f", 4.0)
if ((rastgele() < 0.45)) {
catSay((if ((rastgele() < 0.5)) "mik" else "cik"))
}
var b: Any? = cm(G_document, "getElementById", "cx-pn")
cm(ob(b, "classList"), "remove", "hit")
ob(b, "offsetWidth")
cm(ob(b, "classList"), "add", "hit")
}
if ((es(e, "miss") && (rastgele() < 0.3))) {
catSay("mik")
}
if (es(e, "pick")) {
playSystemBeep("normal")
}
if (es(e, "end")) {
var g: Any? = ob(CPLAY, ob(CT, "play"))
var rec: Any? = kiyas(">", n, veya(ob(veya(ob(it, "rec")) { nes() }, ob(CT, "play"))) { 0.0 })
var now: Any? = simdi()
var n0: Any? = nd(it)
var good: Any? = (say(n) >= (if (es(ob(CT, "play"), "kutu")) 3.0 else (if (es(ob(CT, "play"), "top")) 4.0 else 5.0)))
var ok: Any? = ve(ve(good) { ((say(now) - say(veya(ob(it, "pg")) { 0.0 })) > 120000.0) }) { (say(veya(ob(it, "love")) { 0.0 }) < 150.0) }
ata(it, "rec", veya(ob(it, "rec")) { nes() })
if (dogru(rec)) {
ata(ob(it, "rec"), ob(CT, "play"), n)
}
needAdd(it, "f", 14.0)
needAdd(it, "e", (-13.0))
needAdd(it, "c", (-3.0))
if (dogru(ok)) {
ata(it, "pg", now)
catLove(it, 5.0)
}
ata(ob(ob(G_World, "catRoom"), "st"), "tired", (say(ob(n0, "e")) < 35.0))
playSystemBeep("high")
sonra(Fn f932@{ a_ -> 
return@f932 catSay("miyav")
Yok }, 250.0)
saveGame()
ata(cm(G_document, "getElementById", "cx-end"), "innerHTML", ("<div class=\"pd-res win\"><b>" + yaz(n) + " " + yaz(ob(g, "u")) + "</b><p>" + (if (dogru(rec)) "Yeni rekor! " else "") + (if (dogru(ok)) "+5 sevgi. " else "") + "Eğlencesi %" + yaz(yuvarla(say(ob(n0, "f")))) + ", enerjisi %" + yaz(yuvarla(say(ob(n0, "e")))) + "</p><div class=\"pd-b\"><button class=\"pc-b soft\" onclick=\"catPlayEnd()\">Bitir</button><button class=\"pc-b\" onclick=\"document.getElementById('cx-end').innerHTML='';catPlay('" + yaz(ob(CT, "play")) + "')\" " + (if ((say(ob(n0, "e")) < 14.0)) "disabled" else "") + ">" + (if ((say(ob(n0, "e")) < 14.0)) "Çok yoruldu" else "Tekrar oyna") + "</button></div></div>"))
}
return Yok
}
val catEvt_f = Fn { a_ -> catEvt(a_.al(0), a_.al(1)) }

fun brushRub(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok): Any? {
var it: Any? = a0_
var z: Any? = a1_
var x: Any? = a2_
var y: Any? = a3_
var m: Any? = a4_
var n: Any? = nd(it)
ata(CT, "br", art(veya(ob(CT, "br")) { 0.0 }, m))
if ((say(ob(CT, "br")) < 46.0)) {
return Yok
}
ata(CT, "br", 0.0)
catSay("tara")
haptic("nib")
if ((say(ob(n, "c")) >= 100.0)) {
return Yok
}
needAdd(it, "c", (if (es(z, "sirt")) 2.6 else 1.7))
var h: Any? = cm(G_document, "createElement", "i")
ata(h, "className", "cx-hair")
ata(ob(h, "style"), "cssText", ("left:" + yaz(x) + "px;top:" + yaz(y) + "px;--dx:" + yaz(((rastgele() - 0.5) * 120.0)) + "px;--r:" + yaz((rastgele() * 360.0)) + "deg;color:" + yaz(ob(cm(ob(COATC, catCoat(it)), "split", Duzen("[ ,]", "")), 0.0))))
ata(h, "innerHTML", "<svg viewBox=\"0 0 24 24\"><path d=\"M3 14c5-9 9 5 13-3 2-4 4-4 5-3M5 19c4-6 8 2 13-4\" stroke=\"currentColor\" stroke-width=\"2.200\" fill=\"none\" stroke-linecap=\"round\"/></svg>")
ata(h, "onanimationend", Fn f933@{ a_ -> 
return@f933 cm(h, "remove")
Yok })
cm(cm(G_document, "getElementById", "catx"), "appendChild", h)
return Yok
}
val brushRub_f = Fn { a_ -> brushRub(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4)) }

fun brushAt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var x: Any? = a0_
var y: Any? = a1_
var on: Any? = a2_
var e: Any? = cm(G_document, "getElementById", "cx-brush")
ata(ob(e, "style"), "display", (if ((dogru(ob(CT, "tool")) && dogru(on))) "block" else "none"))
ata(ob(e, "style"), "transform", ("translate(" + yaz((say(x) - 34.0)) + "px," + yaz((say(y) - 54.0)) + "px)"))
return Yok
}
val brushAt_f = Fn { a_ -> brushAt(a_.al(0), a_.al(1), a_.al(2)) }

fun simTick(a0_: Any? = Yok): Any? {
var dt: Any? = a0_
var it: Any? = catOf(ob(CT, "id"))
if ((!dogru(it) || !dogru(ob(CT, "on")))) {
return Yok
}
var n: Any? = nd(it)
var S: Any? = ob(ob(G_World, "catRoom"), "st")
ata(S, "need", n)
if (!dogru(ob(CT, "play"))) {
setHTML("cx-nd", needsHTML(it))
cm(ob(cm(G_document, "getElementById", "catx"), "classList"), "toggle", "night", !!dogru(ob(it, "slp")))
if ((((es(ob(S, "act"), "sleep") && !dogru(ob(it, "slp"))) && (say(ob(S, "at")) > 6.0)) && (say(ob(n, "e")) < 70.0))) {
ata(it, "slp", 1.0)
ata(S, "ad", 1000000000.0)
renderCat()
}
if ((dogru(ob(it, "slp")) && (say(ob(n, "e")) >= 100.0))) {
needAdd(it, "e", 0.0)
catWake()
toast(("<b>" + yaz(esc(catName(it))) + " uykusunu aldı</b>Oynamaya hazır"))
}
} else {
catHud()
}
return Yok
}
val simTick_f = Fn { a_ -> simTick(a_.al(0)) }

fun dkT(a0_: Any? = Yok): Any? {
var ms: Any? = a0_
var s: Any? = kotlin.math.ceil((say(ms) / 1000.0))
return (if ((say(s) >= 60.0)) (yaz(kotlin.math.ceil((say(s) / 60.0))) + " dk") else (yaz(s) + " sn"))
}
val dkT_f = Fn { a_ -> dkT(a_.al(0)) }

fun catTick(): Any? {
var now: Any? = simdi()
d934@ for (e934 in yinele(cats())) {
var it: Any? = e934
if (((say(catHeart(it)) < 3.0) || !dogru(isFed(it)))) {
ata(it, "gift", 0.0)
continue@d934
}
if (!dogru(ob(it, "gift"))) {
ata(it, "gift", art(art(now, 420000.0), (rastgele() * 300000.0)))
}
if ((kiyas("<", now, ob(it, "gift")) || !dogru(isFree()))) {
continue@d934
}
ata(it, "gift", 0.0)
var x: Any? = (if ((say(catHeart(it)) >= 5.0)) 2.0 else 1.0)
var r: Any? = rastgele()
var t: Any? = Yok
if ((say(r) < 0.5)) {
var m: Any? = ((yuvarla(((say(marketBase()) * 5.0) / 5.0)) * 5.0) * say(x))
addMoney(m)
t = (yaz(cm(m, "toLocaleString", "tr-TR")) + " altın")
} else {
if ((say(r) < 0.8)) {
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), (8.0 * say(x))))
t = (yaz((8.0 * say(x))) + " tohum")
} else {
var m: Any? = ((say(marketBase()) * 8.0) * say(x))
addMoney(m)
t = (yaz(cm(m, "toLocaleString", "tr-TR")) + " altın")
}
}
cm(G_World, "catHappy", it)
playSystemBeep("coin")
toast(("<b>" + yaz(esc(catName(it))) + " sana hediye getirdi</b>" + yaz(t)))
updateUI()
saveGame()
}
return Yok
}
val catTick_f = Fn { a_ -> catTick() }

fun steps(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (es(k, "temizlikci")) ob(MASTER_N, "temiz") else (if (dogru(ob(HELPERS_DB, k))) ob(MASTER_N, "tarla") else ob(MASTER_N, "fab")))
}
val steps_f = Fn { a_ -> steps(a_.al(0)) }

fun workLvl(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return say(ob(cm(steps(k), "filter", Fn f935@{ a_ -> 
var n: Any? = a_.al(0)
return@f935 kiyas(">=", veya(ob(ob(GAME, "work"), k)) { 0.0 }, n)
Yok }), "length"))
}
val workLvl_f = Fn { a_ -> workLvl(a_.al(0)) }

fun traits(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return diz(ob(ob(BORN, k), 0.0), Yay((if (dogru(ob(ob(GAME, "pick"), k))) diz(ob(ob(GAME, "pick"), k)) else diz())))
}
val traits_f = Fn { a_ -> traits(a_.al(0)) }

fun eff(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var t: Any? = a1_
return (if (((dogru(ob(GAME, "work")) && dogru(ob(BORN, k))) && dogru(cm(traits(k), "includes", t)))) ((say(ob(ob(TRAIT, t), 1.0)) * say(workLvl(k))) / 100.0) else 0.0)
}
val eff_f = Fn { a_ -> eff(a_.al(0), a_.al(1)) }

fun roll(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var t: Any? = a1_
return (rastgele() < say(eff(k, t)))
}
val roll_f = Fn { a_ -> roll(a_.al(0), a_.al(1)) }

fun workName(a0_: Any? = Yok): Any? {
var k: Any? = a0_
if (dogru(ob(HELPERS_DB, k))) {
return ob(ob(HELPERS_DB, k), "name")
}
var r: Any? = cm(k, "slice", (-1.0))
return ob(ob(ob(STAFF, cm(k, "slice", 0.0, (-2.0))), r), "name")
}
val workName_f = Fn { a_ -> workName(a_.al(0)) }

fun hired(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (dogru(ob(HELPERS_DB, k))) (bit("|", say(ob(ob(GAME, "helpers"), k)), 0.0) > 0.0) else !!((dogru(ob(ob(GAME, "producers"), cm(k, "slice", 0.0, (-2.0)))) && dogru(ob(ob(ob(GAME, "producers"), cm(k, "slice", 0.0, (-2.0))), "staff"))) && dogru(ob(ob(ob(ob(GAME, "producers"), cm(k, "slice", 0.0, (-2.0))), "staff"), cm(k, "slice", (-1.0))))))
}
val hired_f = Fn { a_ -> hired(a_.al(0)) }

fun needPick(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return ve(ve(hired(k)) { (say(workLvl(k)) >= 3.0) }) { !dogru(ob(ob(GAME, "pick"), k)) }
}
val needPick_f = Fn { a_ -> needPick(a_.al(0)) }

fun gainWork(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = (if (a1_ === Yok) 1.0 else a1_)
var a: Any? = workLvl(k)
ata(ob(GAME, "work"), k, art(veya(ob(ob(GAME, "work"), k)) { 0.0 }, n))
var b: Any? = workLvl(k)
if (kiyas(">", b, a)) {
toast(("<b>" + yaz(workName(k)) + " artık " + yaz(ob(MASTER, (say(b) - 1.0))) + "</b>" + (if (dogru(needPick(k))) "Ona yeni bir özellik seç" else "Özelliği güçlendi")))
}
return Yok
}
val gainWork_f = Fn { a_ -> gainWork(a_.al(0), a_.al(1)) }

fun openWorker(a0_: Any? = Yok): Any? {
var k: Any? = a0_
ata(WK, "k", k)
ata(WK, "back", ob(G_World, "focus"))
playSystemBeep("click")
ata(G_World, "focus", null)
switchView("worker")
renderWorker()
return Yok
}
val openWorker_f = Fn { a_ -> openWorker(a_.al(0)) }

fun workerPic(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (dogru(ob(HELPERS_DB, k))) thumb(k) else ("<img alt=\"\" src=\"" + yaz(staffFace(cm(k, "slice", 0.0, (-2.0)), cm(k, "slice", (-1.0)))) + "\">"))
}
val workerPic_f = Fn { a_ -> workerPic(a_.al(0)) }
