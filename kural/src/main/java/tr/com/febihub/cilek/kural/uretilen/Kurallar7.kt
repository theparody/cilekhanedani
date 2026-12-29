// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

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

fun catMad(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("catMad", a0_, a1_, a2_)
val catMad_f = Fn { a_ -> catMad(a_.al(0), a_.al(1), a_.al(2)) }

fun catFull(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var it: Any? = a0_
var x: Any? = a1_
var y: Any? = a2_
jobHit("sev")
ata(CT, "full", simdi())
cm(ob(G_World, "catRoom"), "hop")
playSystemBeep("coin")
sonra(Fn f482@{ a_ -> 
return@f482 catSay("miyav")
Yok }, 200.0)
haptic("high")
run {
var i: Any? = 0.0
d483@ while ((say(i) < 12.0)) {
val i_d483: Any? = i
sonra(Fn f484@{ a_ -> 
return@f484 ve(ob(CT, "on")) { heartAt(art(x, ((rastgele() - 0.5) * 170.0)), art(y, ((rastgele() - 0.5) * 90.0)), 1.0) }
Yok }, (say(i_d483) * 45.0))
i = say(i) + 1.0
}
}
if ((((simdi() - say(veya(ob(it, "pet")) { 0.0 })) > say(PET_MS)) && (say(veya(ob(it, "love")) { 0.0 }) < 150.0))) {
ata(it, "pet", simdi())
var n: Any? = (if ((say(ob(CT, "fav")) > 1.0)) 5.0 else 4.0)
catLove(it, n)
floatAt(nes("getBoundingClientRect", Fn f485@{ a_ -> 
return@f485 nes("left", ((say(ob(G_window, "innerWidth")) / 2.0) - 30.0), "top", enb(120.0, (say(y) - 80.0)))
Yok }), ("+" + yaz(n) + " sevgi"))
saveGame()
}
ata(CT, "fav", 0.0)
renderCat()
return Yok
}
val catFull_f = Fn { a_ -> catFull(a_.al(0), a_.al(1), a_.al(2)) }

fun heartAt(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? = Ekran.cagir("heartAt", a0_, a1_, a2_)
val heartAt_f = Fn { a_ -> heartAt(a_.al(0), a_.al(1), a_.al(2)) }

fun catJoy(): Any? = Ekran.cagir("catJoy")
val catJoy_f = Fn { a_ -> catJoy() }

fun catLive(a0_: Any? = Yok): Any? = Ekran.cagir("catLive", a0_)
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
sonra(Fn f486@{ a_ -> 
return@f486 ve(ob(CT, "on")) { catSay("miyav") }
Yok }, 3300.0)
run {
var i: Any? = 1.0
d487@ while ((say(i) < 8.0)) {
val i_d487: Any? = i
sonra(Fn f488@{ a_ -> 
return@f488 ve(ob(CT, "on")) { catSay("ye") }
Yok }, (say(i_d487) * 300.0))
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

fun renderCat(): Any? = Ekran.cagir("renderCat")
val renderCat_f = Fn { a_ -> renderCat() }

fun curveOf(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? {
var p: Any? = a0_
var t: Any? = a1_
var dur: Any? = a2_
var pts: Any? = a3_
cm(p, "setValueAtTime", ob(ob(pts, 0.0), 1.0), t)
d489@ for (e489 in yinele(cm(pts, "slice", 1.0))) {
val p490: Any? = e489
var k: Any? = sira(p490, 0)
var v: Any? = sira(p490, 1)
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
var b: Any? = (cm(A, "createBuffer", 1.0, (say(ob(A, "sampleRate")) * 2.0), ob(A, "sampleRate"))).also { q491 -> NOISE = q491 }
var d: Any? = cm(b, "getChannelData", 0.0)
run {
var i: Any? = 0.0
d492@ while ((say(i) < say(ob(d, "length")))) {
ata(d, i, ((rastgele() * 2.0) - 1.0))
i = say(i) + 1.0
}
}
return b
}
val noiseBuf_f = Fn { a_ -> noiseBuf(a_.al(0)) }

fun vMeow(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok): Any? = Ekran.cagir("vMeow", a0_, a1_, a2_, a3_)
val vMeow_f = Fn { a_ -> vMeow(a_.al(0), a_.al(1), a_.al(2), a_.al(3)) }

fun vNoise(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok, a3_: Any? = Yok, a4_: Any? = Yok, a5_: Any? = Yok, a6_: Any? = Yok, a7_: Any? = Yok, a8_: Any? = Yok): Any? = Ekran.cagir("vNoise", a0_, a1_, a2_, a3_, a4_, a5_, a6_, a7_, a8_)
val vNoise_f = Fn { a_ -> vNoise(a_.al(0), a_.al(1), a_.al(2), a_.al(3), a_.al(4), a_.al(5), a_.al(6), a_.al(7), a_.al(8)) }

fun catTone(a0_: Any? = Yok): Any? {
var it: Any? = a0_
return (0.86 + ((((say(ob(it, "id")) * 37.0) % 100.0) / 100.0) * 0.34))
}
val catTone_f = Fn { a_ -> catTone(a_.al(0)) }

fun catSay(a0_: Any? = Yok): Any? = Ekran.cagir("catSay", a0_)
val catSay_f = Fn { a_ -> catSay(a_.al(0)) }

fun meow(): Any? = Ekran.cagir("meow")
val meow_f = Fn { a_ -> meow() }

fun hiss(): Any? {
catSay("tis")
if ((rastgele() < 0.5)) {
sonra(Fn f493@{ a_ -> 
return@f493 catSay("homur")
Yok }, 450.0)
}
return Yok
}
val hiss_f = Fn { a_ -> hiss() }

fun purrBuf(a0_: Any? = Yok): Any? = Ekran.cagir("purrBuf", a0_)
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
} catch (h494: Exception) {
val alt1: Any? = hata(h494)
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
sonra(Fn f495@{ a_ -> 
return@f495 catSay((if (es(i, 1.0)) "zil" else "mrrp"))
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
sonra(Fn f496@{ a_ -> 
return@f496 catSay("miyav")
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

fun catSound(): Any? = Ekran.cagir("catSound")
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
return cm(cm(NEED, "map", Fn f497@{ a_ -> 
val p498: Any? = a_.al(0)
var k: Any? = sira(p498, 0)
var ic: Any? = sira(p498, 1)
var n: Any? = sira(p498, 2)
var v: Any? = yuvarla(say(needV(it, k)))
return@f497 ("<button class=\"" + (if ((say(v) < 30.0)) "low" else "") + "\" style=\"--v:" + yaz(v) + "\" onclick=\"needTip('" + yaz(k) + "')\" aria-label=\"" + yaz(n) + " yüzde " + yaz(v) + "\">" + yaz(svgI(ic)) + "</button>")
Yok }), "join", "")
}
val needsHTML_f = Fn { a_ -> needsHTML(a_.al(0)) }

fun needTip(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var q: Any? = Yok
q = cm(NEED, "find", Fn f499@{ a_ -> 
var n: Any? = a_.al(0)
return@f499 es(ob(n, 0.0), k)
Yok })
var it: Any? = catOf(ob(CT, "id"))
playSystemBeep("click")
toast(("<b>" + yaz(ob(q, 2.0)) + " %" + yaz(yuvarla(say(needV(it, k)))) + "</b>" + yaz(ob(q, 3.0))))
return Yok
}
val needTip_f = Fn { a_ -> needTip(a_.al(0)) }

fun oynaHTML(a0_: Any? = Yok): Any? = Ekran.cagir("oynaHTML", a0_)
val oynaHTML_f = Fn { a_ -> oynaHTML(a_.al(0)) }

fun bakimHTML(a0_: Any? = Yok): Any? = Ekran.cagir("bakimHTML", a0_)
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

fun lullaby(a0_: Any? = Yok): Any? = Ekran.cagir("lullaby", a0_)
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
sonra(Fn f500@{ a_ -> 
return@f500 catSay("mrrp")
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

fun catHud(a0_: Any? = Yok): Any? = Ekran.cagir("catHud", a0_)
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
sonra(Fn f501@{ a_ -> 
return@f501 catSay("miyav")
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
ata(h, "onanimationend", Fn f502@{ a_ -> 
return@f502 cm(h, "remove")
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
d503@ for (e503 in yinele(cats())) {
var it: Any? = e503
if (((say(catHeart(it)) < 3.0) || !dogru(isFed(it)))) {
ata(it, "gift", 0.0)
continue@d503
}
if (!dogru(ob(it, "gift"))) {
ata(it, "gift", art(art(now, 420000.0), (rastgele() * 300000.0)))
}
if ((kiyas("<", now, ob(it, "gift")) || !dogru(isFree()))) {
continue@d503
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
return say(ob(cm(steps(k), "filter", Fn f504@{ a_ -> 
var n: Any? = a_.al(0)
return@f504 kiyas(">=", veya(ob(ob(GAME, "work"), k)) { 0.0 }, n)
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

fun renderWorker(): Any? = Ekran.cagir("renderWorker")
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

fun openWear(): Any? = Ekran.cagir("openWear")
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
val p505: Any? = ob(W, "pick")
var c: Any? = sira(p505, 0)
var k: Any? = sira(p505, 1)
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

fun fillThumbs(): Any? = Ekran.cagir("fillThumbs")
val fillThumbs_f = Fn { a_ -> fillThumbs() }

fun renderWear(): Any? = Ekran.cagir("renderWear")
val renderWear_f = Fn { a_ -> renderWear() }

fun v10Init(): Any? {
var old: Any? = nes("plant_all", 150000.0, "harvest_all", 250000.0, "clean_all", 200000.0)
var back: Any? = 0.0
d506@ for (e506 in anahtarlar(old)) {
var k: Any? = e506
if (dogru(ob(ob(GAME, "skills"), k))) {
back = art(back, ob(old, k))
sil(ob(GAME, "skills"), k)
}
}
if (dogru(back)) {
ata(GAME, "money", art(ob(GAME, "money"), back))
sonra(Fn f507@{ a_ -> 
return@f507 toast(("<b>Toplu beceriler kalktı</b>+" + yaz(cm(back, "toLocaleString", "tr-TR")) + " altın geri ödendi"))
Yok }, 4500.0)
}
d508@ for (e508 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e508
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

fun setHTML(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("setHTML", a0_, a1_)
val setHTML_f = Fn { a_ -> setHTML(a_.al(0), a_.al(1)) }

fun svgI(a0_: Any? = Yok): Any? {
var n: Any? = a0_
return ("<svg class=ic><use href=#i-" + yaz(n) + "></use></svg>")
}
val svgI_f = Fn { a_ -> svgI(a_.al(0)) }

fun thumb(a0_: Any? = Yok): Any? = Ekran.cagir("thumb", a0_)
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

fun itemCard(a0_: Any? = Yok): Any? = Ekran.cagir("itemCard", a0_)
val itemCard_f = Fn { a_ -> itemCard(a_.al(0)) }

fun grid(a0_: Any? = Yok): Any? {
var L: Any? = a0_
return ("<div class=\"pc-g\">" + yaz(cm(cm(L, "map", itemCard_f), "join", "")) + "</div>")
}
val grid_f = Fn { a_ -> grid(a_.al(0)) }

fun kindCards(): Any? = Ekran.cagir("kindCards")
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
it = cm(ob(GAME, "items"), "find", Fn f509@{ a_ -> 
var i: Any? = a_.al(0)
return@f509 es(ob(i, "id"), id)
Yok })
if (dogru(it)) {
feedItem(it, el)
renderFarmShop()
}
return Yok
}
val feedFrom_f = Fn { a_ -> feedFrom(a_.al(0), a_.al(1)) }

fun animalHTML(): Any? = Ekran.cagir("animalHTML")
val animalHTML_f = Fn { a_ -> animalHTML() }

fun helperCard(a0_: Any? = Yok): Any? = Ekran.cagir("helperCard", a0_)
val helperCard_f = Fn { a_ -> helperCard(a_.al(0)) }

fun decorHTML(): Any? = Ekran.cagir("decorHTML")
val decorHTML_f = Fn { a_ -> decorHTML() }

fun renderFarmShop(): Any? = Ekran.cagir("renderFarmShop")
val renderFarmShop_f = Fn { a_ -> renderFarmShop() }

fun renderQuestLine(): Any? = Ekran.cagir("renderQuestLine")
val renderQuestLine_f = Fn { a_ -> renderQuestLine() }

fun flyBerry(a0_: Any? = Yok, a1_: Any? = Yok): Any? = Ekran.cagir("flyBerry", a0_, a1_)
val flyBerry_f = Fn { a_ -> flyBerry(a_.al(0), a_.al(1)) }

fun extrasInit(): Any? {
ata(GAME, "stats", genel("Object.assign", nes("orders", 0.0, "trucks", 0.0, "obstacles", 0.0, "seasons", 0.0), ob(GAME, "stats")))
ata(GAME, "helpers", veya(ob(GAME, "helpers")) { nes() })
ata(GAME, "rest", veya(ob(GAME, "rest")) { nes() })
ata(GAME, "ach", veya(ob(GAME, "ach")) { nes() })
ata(GAME, "items", veya(ob(GAME, "items")) { diz() })
cm(ob(GAME, "items"), "forEach", Fn f510@{ a_ -> 
var i: Any? = a_.al(0)
if (es(ob(i, "t"), "kulube")) {
ata(i, "t", "kedievi")
}
Yok })
var cows: Any? = Yok
cows = say(ob(cm(ob(GAME, "items"), "filter", Fn f511@{ a_ -> 
var i: Any? = a_.al(0)
return@f511 es(ob(i, "t"), "inek")
Yok }), "length"))
if (dogru(cows)) {
var back: Any? = 0.0
run {
var i: Any? = 0.0
d512@ while (kiyas("<", i, cows)) {
back = art(back, (yuvarla(((15000.0 * us(1.8, say(i))) / 10.0)) * 10.0))
i = say(i) + 1.0
}
}
ata(GAME, "items", cm(ob(GAME, "items"), "filter", Fn f513@{ a_ -> 
var i: Any? = a_.al(0)
return@f513 !es(ob(i, "t"), "inek")
Yok }))
ata(GAME, "money", art(ob(GAME, "money"), back))
sonra(Fn f514@{ a_ -> 
return@f514 toast(("<b>İnekler emekli oldu</b>+" + yaz(cm(back, "toLocaleString", "tr-TR")) + " altın geri ödendi"))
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
cm(ob(cm(G_document, "getElementById", "btn-book"), "classList"), "toggle", "note", cm(genel("Object.keys", BOOK_SETS), "some", Fn f515@{ a_ -> 
var k: Any? = a_.al(0)
return@f515 (!dogru(ob(ob(ob(GAME, "book"), "got"), k)) && kiyas(">=", cm(ob(BOOK_SETS, k), "have"), cm(ob(BOOK_SETS, k), "all")))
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
return say(ob(cm(ob(GAME, "obstacles"), "filter", Fn f516@{ a_ -> 
var o: Any? = a_.al(0)
return@f516 ob(o, "end")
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
d517@ for (e517 in yinele(ob(GAME, "obstacles"))) {
var o: Any? = e517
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
d518@ while ((kiyas("<", i, OBSTACLE_LIMIT) && kiyas(">=", now, ob(GAME, "obsNext")))) {
val i_d518: Any? = i
ata(GAME, "obsNext", art(ob(GAME, "obsNext"), OBSTACLE_RESPAWN))
if ((say(ob(cm(ob(GAME, "obstacles"), "filter", Fn f519@{ a_ -> 
var o: Any? = a_.al(0)
return@f519 !es(ob(o, "t"), "hazine")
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

fun renderObBar(a0_: Any? = Yok): Any? = Ekran.cagir("renderObBar", a0_)
val renderObBar_f = Fn { a_ -> renderObBar(a_.al(0)) }

fun showWorldTips(a0_: Any? = Yok): Any? = Ekran.cagir("showWorldTips", a0_)
val showWorldTips_f = Fn { a_ -> showWorldTips(a_.al(0)) }

fun showAbout(): Any? = Ekran.cagir("showAbout")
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
