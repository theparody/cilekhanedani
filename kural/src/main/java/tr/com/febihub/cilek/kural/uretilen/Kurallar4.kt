// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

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
d179@ for (e179 in anahtarlar(ob(j, "sup"))) {
var k: Any? = e179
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
A = diz(diz("altin", m), Yay(cm(cm(genel("Object.keys", BUFFS), "filter", Fn f180@{ a_ -> 
var k: Any? = a_.al(0)
return@f180 veya(!es(k, "tesis")) { say(ob(ownB(), "length")) }
Yok }), "map", Fn f181@{ a_ -> 
var k: Any? = a_.al(0)
return@f181 diz(k)
Yok })))
if (dogru(say(ob(kd, "length")))) {
cm(A, "push", diz("kd", pickR(kd), 10.0))
}
ata(J, "box", cm(cm(A, "sort", Fn f182@{ a_ -> 
return@f182 (rastgele() - 0.5)
Yok }), "slice", 0.0, 3.0))
saveGame()
}
playSystemBeep("high")
showModal("Sandığı aç", ("<p>Birini seç, senin olsun.</p><div class=\"bx\">" + yaz(cm(cm(ob(J, "box"), "map", Fn f183@{ a_ -> 
var b: Any? = a_.al(0)
var i: Any? = a_.al(1)
var B: Any? = ob(BUFFS, ob(b, 0.0))
return@f183 ("<button onclick=\"takeBox(" + yaz(i) + ")\">" + yaz((if (dogru(B)) svgI(ob(B, 0.0)) else (if (es(ob(b, 0.0), "altin")) COIN else ob(ob(ITEMS_INFO, ob(b, 1.0)), "icon")))) + "<span><b>" + yaz((if (dogru(B)) ob(B, 1.0) else (if (es(ob(b, 0.0), "altin")) (yaz(fmtN(ob(b, 1.0))) + " altın") else ("" + yaz(ob(b, 2.0)) + " " + yaz(ob(ob(KINDS, ob(b, 1.0)), "name")) + " tohumu")))) + "</b><small>" + yaz((if (dogru(B)) ob(B, 2.0) else (if (es(ob(b, 0.0), "altin")) "Hemen kasana girer" else "Köyde zor bulunur"))) + "</small></span></button>")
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

fun renderJobs(): Any? {
if (!dogru(viewOpen("jobs"))) {
return Yok
}
var J: Any? = ob(GAME, "jobs")
var now: Any? = simdi()
if (!dogru(jobsOn())) {
return setHTML("jobs-list", "<p class=\"empty\">İlk görevleri bitirince köylüler de iş verecek.</p>")
}
var full: Any? = kiyas(">=", ob(J, "st"), STAMPS)
var bf: Any? = cm(genel("Object.keys", BUFFS), "filter", buffOn_f)
setHTML("jobs-list", (("<div class=\"jb-top " + (if (dogru(full)) "full" else "") + "\"><div class=\"jb-s\">" + yaz(cm(genel("Array.from", nes("length", STAMPS), Fn f184@{ a_ -> 
var alt1: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f184 ("<i class=\"" + (if (kiyas("<", i, ob(J, "st"))) "on" else "") + "\">" + (if (kiyas("<", i, ob(J, "st"))) "<svg viewBox=\"0 0 24 24\"><path d=\"M5 13l5 5 9-11\"/></svg>" else "") + "</i>")
Yok }), "join", "")) + "</div>" + yaz(svgI("chest")) + "<div class=\"jb-t\"><b>" + (if (dogru(full)) "Sandık hazır" else ("Sandığa " + yaz((say(STAMPS) - say(ob(J, "st")))) + " iş kaldı")) + "</b>" + (if (dogru(full)) "<button class=\"pc-b gold\" onclick=\"openBox()\">Aç</button>" else "<small>5 işte bir ödülünü kendin seçersin</small>") + "</div></div>" + yaz(cm(cm(bf, "map", Fn f185@{ a_ -> 
var k: Any? = a_.al(0)
return@f185 ("<div class=\"jb-b\">" + yaz(svgI(ob(ob(BUFFS, k), 0.0))) + "<b>" + yaz(ob(ob(BUFFS, k), 1.0)) + "</b><span>" + yaz(dkT((say(ob(ob(GAME, "buff"), k)) - say(now)))) + "</span></div>")
Yok }), "join", ""))) + yaz(cm(cm(ob(J, "L"), "map", Fn f186@{ a_ -> 
var j: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(j)) {
return@f186 ""
}
val p187: Any? = jobProg(j)
var a: Any? = sira(p187, 0)
var n: Any? = sira(p187, 1)
var ok: Any? = kiyas(">=", a, n)
var w: Any? = ve(ve(ob(j, "race")) { ob(j, "s") }) { !dogru(ok) }
var cd: Any? = (say(ob(ob(J, "cd"), i)) - say(now))
return@f186 ("<article class=\"jb z" + yaz(i) + " " + (if (dogru(ok)) "ok" else "") + "\"><div class=\"jb-h\"><img alt=\"\" src=\"" + yaz(face(ob(j, "who"))) + "\"><div><small>" + yaz(ob(JSIZE, i)) + ", " + yaz(ob(ob(FRIENDS_DB, ob(j, "who")), "name")) + "</small><b>" + yaz(ob(j, "t")) + "</b></div>" + (if ((dogru(ok) || dogru(w))) "" else ("<button class=\"jb-x\" onclick=\"skipJob(" + yaz(i) + ")\" " + (if ((say(cd) > 0.0)) "disabled" else "") + " aria-label=\"Bu işi değiştir\">" + yaz((if ((say(cd) > 0.0)) kotlin.math.ceil((say(cd) / 1000.0)) else svgI("refresh"))) + "</button>")) + "</div><p>" + yaz(ob(j, "d")) + "</p>" + (if (dogru(ob(j, "sup"))) ("<div class=\"jb-g\">" + yaz(cm(cm(genel("Object.keys", ob(j, "sup")), "map", Fn f188@{ a_ -> 
var k: Any? = a_.al(0)
return@f188 ("<span class=\"" + (if (kiyas(">=", ob(ob(GAME, "inventory"), k), ob(ob(j, "sup"), k))) "y" else "") + "\">" + yaz(ob(ob(ITEMS_INFO, k), "icon")) + yaz(fmtN(enk(say(ob(ob(j, "sup"), k)), say(veya(ob(ob(GAME, "inventory"), k)) { 0.0 })))) + "/" + yaz(ob(ob(j, "sup"), k)) + "</span>")
Yok }), "join", "")) + "</div>") else ("<div class=\"jb-p\"><i><s style=\"width:" + yaz(((say(a) / say(n)) * 100.0)) + "%\"></s></i><span>" + yaz(fmtN(a)) + "/" + yaz(fmtN(n)) + "</span></div>")) + "<div class=\"jb-f\"><div class=\"jb-r\"><span>" + yaz(COIN) + yaz(fmtN(ob(ob(j, "rw"), "money"))) + "</span><span>" + yaz(svgI("star")) + yaz(fmtN(ob(ob(j, "rw"), "xp"))) + "</span>" + (if (dogru(ob(ob(j, "rw"), "kd"))) ("<span>" + yaz(ob(ob(ITEMS_INFO, ob(ob(ob(j, "rw"), "kd"), 0.0)), "icon")) + yaz(ob(ob(ob(j, "rw"), "kd"), 1.0)) + "</span>") else "") + "</div>" + (if (dogru(ok)) ("<button class=\"pc-b\" onclick=\"claimJob(" + yaz(i) + ",this)\">" + (if (dogru(ob(j, "sup"))) "Teslim et" else "Ödülü al") + "</button>") else (if (dogru(ob(j, "race"))) (if (dogru(w)) ("<b class=\"jb-c\">" + yaz(enb(0.0, kotlin.math.ceil(((say(art(ob(j, "s"), (say(ob(j, "race")) * 1000.0))) - say(now)) / 1000.0)))) + " sn</b>") else ("<button class=\"pc-b gold\" onclick=\"startRace(" + yaz(i) + ")\">Başla</button>")) else (if (dogru(ob(j, "go"))) ("<button class=\"pc-b soft2\" onclick=\"goJob(" + yaz(i) + ")\">Git</button>") else ""))) + "</div></article>")
Yok }), "join", ""))))
return Yok
}
val renderJobs_f = Fn { a_ -> renderJobs() }

fun lineJob(): Any? {
var L: Any? = ob(ob(GAME, "jobs"), "L")
var b: Any? = Yok
b = cm(L, "findIndex", Fn f189@{ a_ -> 
var j: Any? = a_.al(0)
return@f189 ve(ve(ve(j) { ob(j, "race") }) { ob(j, "s") }) { !dogru(ob(j, "ok")) }
Yok })
if ((say(b) >= 0.0)) {
return b
}
b = cm(L, "findIndex", Fn f190@{ a_ -> 
var j: Any? = a_.al(0)
return@f190 ve(j) { jobDone(j) }
Yok })
if ((say(b) >= 0.0)) {
return b
}
if (kiyas(">=", ob(ob(GAME, "jobs"), "st"), STAMPS)) {
return (-1.0)
}
return enb(0.0, say(ob(ob(cm(cm(L, "map", Fn f191@{ a_ -> 
var j: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f191 diz((if (dogru(j)) ((say(ob(jobProg(j), 0.0)) / say(ob(jobProg(j), 1.0))) - (say(i) * 0.01)) else (-1.0)), i)
Yok }), "sort", Fn f192@{ a_ -> 
var x: Any? = a_.al(0)
var y: Any? = a_.al(1)
return@f192 (say(ob(y, 0.0)) - say(ob(x, 0.0)))
Yok }), 0.0), 1.0)))
}
val lineJob_f = Fn { a_ -> lineJob() }

fun jobLine(a0_: Any? = Yok): Any? {
var e: Any? = a0_
ata(ob(e, "style"), "display", "")
var J: Any? = ob(GAME, "jobs")
var i: Any? = lineJob()
var st: Any? = ("<em class=\"ql-s\">" + yaz(svgI("chest")) + yaz(enk(say(ob(J, "st")), say(STAMPS))) + "/" + yaz(STAMPS) + "</em>")
if ((say(i) < 0.0)) {
cm(ob(e, "classList"), "add", "ok")
return setHTML("quest-line", ("" + yaz(st) + "<span>Sandık seni bekliyor</span><b>Aç</b><s style=\"width:100%\"></s>"))
}
var j: Any? = ob(ob(J, "L"), i)
if (!dogru(j)) {
return Yok
}
val p193: Any? = jobProg(j)
var a: Any? = sira(p193, 0)
var n: Any? = sira(p193, 1)
var ok: Any? = kiyas(">=", a, n)
var w: Any? = ve(ve(ob(j, "race")) { ob(j, "s") }) { !dogru(ok) }
cm(ob(e, "classList"), "toggle", "ok", ok)
setHTML("quest-line", ("" + yaz(st) + "<span>" + yaz((if (dogru(ok)) ob(j, "t") else (if (dogru(ob(j, "sup"))) ("" + yaz(ob(cm(ob(ob(FRIENDS_DB, ob(j, "who")), "name"), "split", " "), 0.0)) + ": " + yaz(supText(ob(j, "sup")))) else ob(cm(cm(ob(j, "d"), "split", Duzen("(?<=\\.) ", "")), "sort", Fn f194@{ a_ -> 
var x: Any? = a_.al(0)
var y: Any? = a_.al(1)
return@f194 (say(cm(Duzen("\\d", ""), "test", y)) - say(cm(Duzen("\\d", ""), "test", x)))
Yok }), 0.0)))) + "</span><b>" + (if (dogru(ok)) (if (dogru(ob(j, "sup"))) "Teslim et" else "Ödülü al") else (if (dogru(w)) ("" + yaz(a) + "/" + yaz(n) + ", " + yaz(enb(0.0, kotlin.math.ceil(((say(art(ob(j, "s"), (say(ob(j, "race")) * 1000.0))) - simdi()) / 1000.0)))) + " sn") else ("" + yaz(fmtN(a)) + "/" + yaz(fmtN(n))))) + "</b><s style=\"width:" + yaz(((say(a) / say(n)) * 100.0)) + "%\"></s>"))
return Yok
}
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
d195@ for (e195 in yinele(ob(ob(GAME, "jobs"), "L"))) {
var j: Any? = e195
if (((dogru(j) && dogru(ob(j, "sup"))) && dogru(ob(ob(j, "sup"), k)))) {
n = art(n, ob(ob(j, "sup"), k))
}
}
}
var q: Any? = ob(GAME, "truck")
var v: Any? = ob(GAME, "visit")
if ((dogru(q) && dogru(ob(q, "on")))) {
d196@ for (e196 in yinele(ob(q, "items"))) {
var i: Any? = e196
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
b = cm(BUILDINGS_DB, "find", Fn f197@{ a_ -> 
var b: Any? = a_.al(0)
return@f197 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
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
b = cm(BUILDINGS_DB, "find", Fn f198@{ a_ -> 
var b: Any? = a_.al(0)
return@f198 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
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

fun lifeTap(a0_: Any? = Yok): Any? {
var id: Any? = a0_
var d: Any? = dayKey(Tarih())
ata(GAME, "lifeGift", veya(ob(GAME, "lifeGift")) { nes() })
playSystemBeep("normal")
if (es(ob(ob(GAME, "lifeGift"), id), d)) {
return cm(G_World, "lifeSay", id, lifeLine(id))
}
ata(ob(GAME, "lifeGift"), id, d)
var kd: Any? = cm(genel("Object.keys", KINDS), "filter", kindOpen_f)
var at: Any? = cm(G_document, "getElementById", "money-container")
var t: Any? = Yok
if ((dogru(say(ob(kd, "length"))) && (rastgele() < 0.5))) {
var k: Any? = pickR(kd)
ata(ob(GAME, "seeds"), k, art(ob(ob(GAME, "seeds"), k), 2.0))
t = ("2 " + yaz(ob(ob(KINDS, k), "name")) + " tohumu")
} else {
var m: Any? = (yuvarla(((say(jobVal(0.0)) * 0.5) / 10.0)) * 10.0)
addMoney(m)
t = ("" + yaz(fmtN(m)) + " altın")
coinFly(at, 5.0)
}
cm(G_World, "lifeSay", id, pickR(diz("Tam da seni arıyordum. Al, bu senin.", "Elim boş gelmedim, buyur.", "Bugünlük payın hazır.")))
toast(("<b>" + yaz(ob(ob(FRIENDS_DB, id), "name")) + " sana hediye verdi</b>+" + yaz(t) + ". Her gün bir kez verir"))
updateUI()
saveGame()
return Yok
}
val lifeTap_f = Fn { a_ -> lifeTap(a_.al(0)) }

fun paintInit(): Any? {
ata(GAME, "paint", genel("Object.assign", nes("own", nes("klasik", 1.0), "on", nes()), ob(GAME, "paint")))
return Yok
}
val paintInit_f = Fn { a_ -> paintInit() }

fun paintParts(): Any? {
return (if (es(ob(PT, "part"), "hepsi")) diz("ev", "tesis", "pazar", "cit") else diz(ob(PT, "part")))
}
val paintParts_f = Fn { a_ -> paintParts() }

fun paintOn(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return cm(paintParts(), "every", Fn f199@{ a_ -> 
var p: Any? = a_.al(0)
return@f199 es(veya(ob(ob(ob(GAME, "paint"), "on"), p)) { "klasik" }, k)
Yok })
}
val paintOn_f = Fn { a_ -> paintOn(a_.al(0)) }

fun paintPart(a0_: Any? = Yok): Any? {
var p: Any? = a0_
ata(PT, "part", p)
playSystemBeep("click")
renderFarmShop()
return Yok
}
val paintPart_f = Fn { a_ -> paintPart(a_.al(0)) }

fun paintUse(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var P: Any? = ob(GAME, "paint")
var D: Any? = ob(PAINTS, k)
if (!dogru(ob(ob(P, "own"), k))) {
if (kiyas("<", ob(GAME, "money"), ob(D, "c"))) {
return playSystemBeep("error")
}
addMoney((-say(ob(D, "c"))))
ata(ob(P, "own"), k, 1.0)
playSystemBeep("high")
toast(("<b>" + yaz(ob(D, "name")) + " senin oldu</b>İstediğin yere, istediğin kadar boyayabilirsin"))
} else {
playSystemBeep("normal")
}
d200@ for (e200 in yinele(paintParts())) {
var p: Any? = e200
if ((!es(veya(ob(ob(P, "on"), p)) { "klasik" }, k))) {
ata(ob(P, "on"), p, k)
cm(G_World, "repaint", p)
}
}
d201@ for (e201 in anahtarlar(BIMG)) {
var i: Any? = e201
sil(BIMG, i)
}
sil(SHOTS, "cit")
updateUI()
saveGame()
renderFarmShop()
return Yok
}
val paintUse_f = Fn { a_ -> paintUse(a_.al(0)) }

fun paintHTML(): Any? {
if (!dogru(ob(PT, "on"))) {
ata(PT, "on", 1.0)
var L: Any? = genel("Object.keys", PAINTS)
var f: Any? = Yok
f = Fn f202@{ a_ -> 
var k: Any? = Yok
k = cm(L, "find", Fn f203@{ a_ -> 
var q: Any? = a_.al(0)
return@f203 !dogru(ob(ob(PT, "img"), q))
Yok })
if (!dogru(k)) {
return@f202 Yok
}
if (dogru(viewOpen("decor"))) {
ata(ob(PT, "img"), k, cm(G_World, "paintShot", k))
if (!dogru(uiPressed)) {
renderFarmShop()
}
}
sonra(f, (if (dogru(viewOpen("decor"))) 60.0 else 900.0))
Yok }
sonra(f, 60.0)
}
return ("<h3>Çiftliğinin rengi</h3><div class=\"pn-t\">" + yaz(cm(cm(genel("Object.keys", PAINT_PART), "map", Fn f204@{ a_ -> 
var p: Any? = a_.al(0)
return@f204 ("<button aria-pressed=\"" + yaz(es(ob(PT, "part"), p)) + "\" onclick=\"paintPart('" + yaz(p) + "')\">" + yaz(ob(PAINT_PART, p)) + "</button>")
Yok }), "join", "")) + "</div><div class=\"pn-g\">" + yaz(cm(cm(genel("Object.keys", PAINTS), "map", Fn f205@{ a_ -> 
var k: Any? = a_.al(0)
var D: Any? = ob(PAINTS, k)
var own: Any? = ob(ob(ob(GAME, "paint"), "own"), k)
var on: Any? = paintOn(k)
return@f205 ("<div class=\"pn " + (if (dogru(on)) "on" else "") + "\"><div class=\"pn-i\">" + (if (dogru(ob(ob(PT, "img"), k))) ("<img alt=\"\" src=\"" + yaz(ob(ob(PT, "img"), k)) + "\">") else "") + "<span>" + yaz(cm(cm(ob(D, "sw"), "map", Fn f206@{ a_ -> 
var c: Any? = a_.al(0)
return@f206 ("<i style=\"background:" + yaz(c) + "\"></i>")
Yok }), "join", "")) + "</span></div><b>" + yaz(ob(D, "name")) + "</b><button class=\"pc-b " + (if (dogru(own)) "soft2" else "") + "\" onclick=\"paintUse('" + yaz(k) + "')\" " + (if ((dogru(on) || (!dogru(own) && kiyas("<", ob(GAME, "money"), ob(D, "c"))))) "disabled" else "") + ">" + yaz((if (dogru(on)) "Bu renk" else (if (dogru(own)) "Boya" else art(fmtN(ob(D, "c")), COIN)))) + "</button></div>")
Yok }), "join", "")) + "</div>")
}
val paintHTML_f = Fn { a_ -> paintHTML() }

fun weekStart(a0_: Any? = Yok): Any? {
var t: Any? = (if (a0_ === Yok) simdi() else a0_)
var d: Any? = Tarih(t)
cm(d, "setHours", 0.0, 0.0, 0.0, 0.0)
cm(d, "setDate", (say(cm(d, "getDate")) - (say(art(cm(d, "getDay"), 6.0)) % 7.0)))
return cm(d, "getTime")
}
val weekStart_f = Fn { a_ -> weekStart(a_.al(0)) }

fun weekEnd(a0_: Any? = Yok): Any? {
var s: Any? = a0_
var d: Any? = Tarih(s)
cm(d, "setDate", art(cm(d, "getDate"), 7.0))
return cm(d, "getTime")
}
val weekEnd_f = Fn { a_ -> weekEnd(a_.al(0)) }

fun raceOpen(): Any? {
return ve((say(ob(GAME, "areaLvl")) >= 3.0)) { jobsOn() }
}
val raceOpen_f = Fn { a_ -> raceOpen() }

fun raceDay(): Any? {
return ob(RACE_DAY, cm(Tarih(), "getDay"))
}
val raceDay_f = Fn { a_ -> raceDay() }

fun raceNew(a0_: Any? = Yok): Any? {
var S: Any? = a0_
var w: Any? = weekStart()
var t0: Any? = simdi()
var e: Any? = weekEnd(w)
var f: Any? = enb(0.12, enk(1.0, ((say(e) - say(t0)) / 604800000.0)))
return nes("w", w, "t0", t0, "e", e, "s", 0.0, "S", (yuvarla(((say(S) * say(f)) / 10.0)) * 10.0), "got", diz(), "sd", (rastgele() * 100.0))
}
val raceNew_f = Fn { a_ -> raceNew(a_.al(0)) }

fun raceInit(): Any? {
ata(GAME, "cups", veya(ob(GAME, "cups")) { 0.0 })
return Yok
}
val raceInit_f = Fn { a_ -> raceInit() }

fun raceHit(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var c: Any? = a0_
var n: Any? = (if (a1_ === Yok) 1.0 else a1_)
var R: Any? = ob(GAME, "race")
if (((!dogru(R) || !dogru(raceOpen())) || !(say(n) > 0.0))) {
return Yok
}
var d: Any? = raceDay()
ata(R, "s", art(ob(R, "s"), ((say(ob(ob(RACE_CAT, c), 1.0)) * say(n)) * (if ((es(d, c) || es(d, "hepsi"))) 2.0 else 1.0))))
return Yok
}
val raceHit_f = Fn { a_ -> raceHit(a_.al(0), a_.al(1)) }

fun rivalPts(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var R: Any? = a0_
var i: Any? = a1_
var now: Any? = (if (a2_ === Yok) simdi() else a2_)
var p: Any? = enb(0.0, enk(1.0, ((say(now) - say(ob(R, "t0"))) / (say(ob(R, "e")) - say(ob(R, "t0"))))))
var q: Any? = art(p, ((((kotlin.math.sin(say(art(((say(p) * 21.0) + (say(i) * 2.3)), ob(R, "sd")))) * 0.025) * (1.0 - say(p))) * say(p)) * 4.0))
return kotlin.math.floor((((say(ob(R, "S")) * say(ob(ob(RACERS, i), 2.0))) * (1.0 + (kotlin.math.sin((say(ob(R, "sd")) * say(art(i, 1.0)))) * 0.1))) * enb(0.0, say(q))))
}
val rivalPts_f = Fn { a_ -> rivalPts(a_.al(0), a_.al(1), a_.al(2)) }

fun raceRows(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var R: Any? = (if (a0_ === Yok) ob(GAME, "race") else a0_)
var now: Any? = a1_
return cm(diz(diz("ben", "Sen", kotlin.math.floor(say(ob(R, "s"))), 1.0), Yay(cm(RACERS, "map", Fn f207@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f207 diz(ob(r, 0.0), ob(r, 1.0), rivalPts(R, i, now))
Yok }))), "sort", Fn f208@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f208 veya((say(ob(b, 2.0)) - say(ob(a, 2.0)))) { (if (dogru(ob(b, 3.0))) 1.0 else (-1.0)) }
Yok })
}
val raceRows_f = Fn { a_ -> raceRows(a_.al(0), a_.al(1)) }

fun raceRank(a0_: Any? = Yok): Any? {
var R: Any? = a0_
return art(cm(raceRows(veya(R) { ob(GAME, "race") }), "findIndex", Fn f209@{ a_ -> 
var r: Any? = a_.al(0)
return@f209 ob(r, 3.0)
Yok }), 1.0)
}
val raceRank_f = Fn { a_ -> raceRank(a_.al(0)) }

fun raceGoals(a0_: Any? = Yok): Any? {
var R: Any? = a0_
return cm(diz(0.12, 0.35, 0.7, 1.1), "map", Fn f210@{ a_ -> 
var k: Any? = a_.al(0)
return@f210 enb(20.0, (yuvarla(((say(ob(R, "S")) * say(k)) / 10.0)) * 10.0))
Yok })
}
val raceGoals_f = Fn { a_ -> raceGoals(a_.al(0)) }

fun raceTick(): Any? {
if (!dogru(raceOpen())) {
return Yok
}
if (!dogru(ob(GAME, "race"))) {
ata(GAME, "race", raceNew(12000.0))
saveGame()
}
var R: Any? = ob(GAME, "race")
if ((simdi() >= say(ob(R, "e")))) {
var L: Any? = raceRows(R, ob(R, "e"))
var k: Any? = Yok
k = art(cm(L, "findIndex", Fn f211@{ a_ -> 
var r: Any? = a_.al(0)
return@f211 ob(r, 3.0)
Yok }), 1.0)
var s: Any? = kotlin.math.floor(say(ob(R, "s")))
ata(GAME, "race", raceNew(enb(3000.0, enk(60000.0, (if (dogru(s)) (say(s) * 1.05) else (say(ob(R, "S")) * 0.6))))))
ata(raceTick_f, "r", 0.0)
saveGame()
if ((say(s) > 0.0)) {
raceEnd(k, s, L)
}
return Yok
}
var r: Any? = raceRank()
if ((((dogru(ob(raceTick_f, "r")) && kiyas("<", r, ob(raceTick_f, "r"))) && (say(ob(R, "s")) > 20.0)) && !dogru(viewOpen("race")))) {
var L: Any? = raceRows()
var p: Any? = ob(L, r)
toast(("<b>" + yaz(r) + ". sıraya çıktın</b>" + (if (dogru(p)) (yaz(ob(p, 1.0)) + " arkanda kaldı") else "")))
playSystemBeep("high")
}
ata(raceTick_f, "r", r)
if ((dogru(viewOpen("race")) && !dogru(uiPressed))) {
renderRace()
}
return Yok
}
val raceTick_f = Fn { a_ -> raceTick() }

fun raceEnd(a0_: Any? = Yok, a1_: Any? = Yok, a2_: Any? = Yok): Any? {
var k: Any? = a0_
var s: Any? = a1_
var L: Any? = a2_
var m: Any? = (yuvarla(((say(jobVal(2.0)) * say(ob(RACE_PRIZE, (say(k) - 1.0)))) / 10.0)) * 10.0)
if (es(k, 1.0)) {
arttir(GAME, "cups", 1.0, false)
}
addMoney(m)
saveGame()
var pod: Any? = cm(L, "slice", 0.0, 3.0)
var face2: Any? = Yok
face2 = Fn f212@{ a_ -> 
var r: Any? = a_.al(0)
return@f212 (if (dogru(ob(r, 0.0))) ("<img alt=\"\" src=\"" + yaz(face(ob(r, 0.0))) + "\">") else ("<span class=\"rc-a\">" + yaz(ob(ob(r, 1.0), 0.0)) + "</span>"))
Yok }
whenFree(Fn f213@{ a_ -> 
if ((say(k) <= 3.0)) {
cm(G_World, "confetti")
}
showModal((if (es(k, 1.0)) "Yarışı sen kazandın" else ("Haftayı " + yaz(k) + ". bitirdin")), ("<div class=\"rc-e\"><div class=\"rc-p\">" + yaz(cm(cm(diz(1.0, 0.0, 2.0), "map", Fn f214@{ a_ -> 
var i: Any? = a_.al(0)
return@f214 ("<div class=\"p" + yaz(i) + " " + (if (dogru(ob(ob(pod, i), 3.0))) "me" else "") + "\">" + yaz(cal(face2, ob(pod, i))) + "<b>" + yaz(ob(ob(pod, i), 1.0)) + "</b><small>" + yaz(fmtN(ob(ob(pod, i), 2.0))) + " puan</small><i>" + yaz(art(i, 1.0)) + "</i></div>")
Yok }), "join", "")) + "</div><div class=\"rk-g\">" + yaz(COIN) + "<div><small>" + yaz(fmtN(s)) + " puan topladın</small><b>+" + yaz(fmtN(m)) + " altın</b></div></div>" + (if (es(k, 1.0)) ("<p>" + yaz(svgI("trophy")) + " Altın Kupa kazandın. Süs düğmesinden çiftliğine koyabilirsin.</p>") else "<p>Yeni yarış başladı. Bu hafta kupayı sen al.</p>") + "</div>"), diz(nes("text", "Yeni haftaya başla", "bg", "#35a04c")))
Yok })
return Yok
}
val raceEnd_f = Fn { a_ -> raceEnd(a_.al(0), a_.al(1), a_.al(2)) }

fun raceTake(a0_: Any? = Yok): Any? {
var i: Any? = a0_
var R: Any? = ob(GAME, "race")
var g: Any? = ob(raceGoals(R), i)
var q: Any? = ob(RACE_GIFT, i)
if ((dogru(cm(ob(R, "got"), "includes", i)) || kiyas("<", ob(R, "s"), g))) {
return playSystemBeep("error")
}
cm(ob(R, "got"), "push", i)
if (es(ob(q, 0.0), "altin")) {
var m: Any? = (yuvarla((say(jobVal((if (dogru(ob(q, 1.0))) 2.0 else 1.0))) / 10.0)) * 10.0)
addMoney(m)
toast(("<b>Yarış ödülü</b>+" + yaz(fmtN(m)) + " altın"))
} else {
ata(GAME, "buff", genel("Object.assign", nes(), ob(GAME, "buff"), nes(yaz(ob(q, 0.0)), art(enb(simdi(), say(veya(ob(veya(ob(GAME, "buff")) { nes() }, ob(q, 0.0))) { 0.0 })), BUFF_MS))))
toast(("<b>" + yaz(ob(ob(BUFFS, ob(q, 0.0)), 1.0)) + "</b>" + yaz(ob(ob(BUFFS, ob(q, 0.0)), 2.0))))
}
playSystemBeep("coin")
updateUI()
saveGame()
renderRace()
return Yok
}
val raceTake_f = Fn { a_ -> raceTake(a_.al(0)) }

fun raceNote(): Any? {
return ve(ve(!!dogru(ob(GAME, "race"))) { raceOpen() }) { cm(raceGoals(ob(GAME, "race")), "some", Fn f215@{ a_ -> 
var g: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f215 (kiyas(">=", ob(ob(GAME, "race"), "s"), g) && !dogru(cm(ob(ob(GAME, "race"), "got"), "includes", i)))
Yok }) }
}
val raceNote_f = Fn { a_ -> raceNote() }

fun renderRace(): Any? {
if (!dogru(viewOpen("race"))) {
return Yok
}
var R: Any? = ob(GAME, "race")
if ((!dogru(R) || !dogru(raceOpen()))) {
return setHTML("race-list", "<p class=\"empty\">Köy yarışı çiftlik 3. seviyeye gelince başlar.</p>")
}
var L: Any? = raceRows()
var k: Any? = Yok
k = art(cm(L, "findIndex", Fn f216@{ a_ -> 
var r: Any? = a_.al(0)
return@f216 ob(r, 3.0)
Yok }), 1.0)
var G: Any? = raceGoals(R)
var mx: Any? = ob(G, 3.0)
var d: Any? = raceDay()
var h: Any? = kotlin.math.floor(((say(ob(R, "e")) - simdi()) / 3600000.0))
var left: Any? = (if ((say(h) >= 24.0)) ("" + yaz(kotlin.math.floor((say(h) / 24.0))) + " gün " + yaz((say(h) % 24.0)) + " saat") else (if (dogru(h)) ("" + yaz(h) + " saat") else "Son saat"))
var up: Any? = ob(L, (say(k) - 2.0))
setHTML("race-list", ("<div class=\"rc-t\"><div class=\"rc-k\"><b>" + yaz(k) + "</b><small>sıra</small></div><div><b>" + yaz(fmtN(ob(R, "s"))) + " puan</b><small>" + (if (dogru(up)) ("" + yaz(ob(up, 1.0)) + " ile aranda " + yaz(fmtN(((say(ob(up, 2.0)) - kotlin.math.floor(say(ob(R, "s")))) + 1.0))) + " puan") else "Liderlik sende, bırakma") + "</small></div><em>" + yaz(left) + "</em></div>\n                <div class=\"rc-d\">" + yaz(svgI("star")) + "<span><b>Bugün iki kat puan</b>" + yaz((if (es(d, "hepsi")) "Pazar günü her şey iki kat" else ob(ob(RACE_CAT, d), 0.0))) + "</span></div>\n                <div class=\"rc-g\"><i><s style=\"width:" + yaz(enk(100.0, ((say(ob(R, "s")) / say(mx)) * 100.0))) + "%\"></s></i>" + yaz(cm(cm(G, "map", Fn f217@{ a_ -> 
var g: Any? = a_.al(0)
var i: Any? = a_.al(1)
var got: Any? = cm(ob(R, "got"), "includes", i)
var ok: Any? = kiyas(">=", ob(R, "s"), g)
return@f217 ("<button class=\"" + (if (dogru(got)) "got" else (if (dogru(ok)) "ok" else "")) + "\" style=\"left:" + yaz(((say(g) / say(mx)) * 100.0)) + "%\" onclick=\"raceTake(" + yaz(i) + ")\" " + (if ((dogru(ok) && !dogru(got))) "" else "disabled") + ">" + yaz((if (dogru(got)) "<svg viewBox=\"0 0 24 24\"><path d=\"M5 13l5 5 9-11\"/></svg>" else (if (es(ob(ob(RACE_GIFT, i), 0.0), "altin")) COIN else svgI(ob(ob(BUFFS, ob(ob(RACE_GIFT, i), 0.0)), 0.0))))) + "<small>" + yaz(fmtN(g)) + "</small></button>")
Yok }), "join", "")) + "</div>\n                <div class=\"rc-l\">" + yaz(cm(cm(L, "map", Fn f218@{ a_ -> 
var r: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f218 ("<div class=\"" + (if (dogru(ob(r, 3.0))) "me" else "") + "\"><i class=\"n" + yaz(i) + "\">" + yaz(art(i, 1.0)) + "</i>" + (if (dogru(ob(r, 0.0))) ("<img alt=\"\" src=\"" + yaz(face(ob(r, 0.0))) + "\">") else ("<span class=\"rc-a\">" + yaz(ob(ob(r, 1.0), 0.0)) + "</span>")) + "<b>" + yaz(ob(r, 1.0)) + "</b><span>" + yaz(fmtN(ob(r, 2.0))) + "</span></div>")
Yok }), "join", "")) + "</div>\n                <h3>Nasıl puan kazanırsın</h3><div class=\"rc-h\">" + yaz(cm(cm(genel("Object.keys", RACE_CAT), "map", Fn f219@{ a_ -> 
var c: Any? = a_.al(0)
return@f219 ("<div class=\"" + (if ((es(d, c) || es(d, "hepsi"))) "x2" else "") + "\"><b>+" + yaz((say(ob(ob(RACE_CAT, c), 1.0)) * (if ((es(d, c) || es(d, "hepsi"))) 2.0 else 1.0))) + "</b><span>" + yaz(ob(ob(RACE_CAT, c), 0.0)) + "</span></div>")
Yok }), "join", "")) + "</div><p class=\"shop-hint\">Yarış pazartesi başlar, pazar gecesi biter. Birinciye Altın Kupa verilir." + (if (dogru(ob(GAME, "cups"))) (" Şimdiye kadar " + yaz(ob(GAME, "cups")) + " kupa aldın.") else "") + "</p>"))
return Yok
}
val renderRace_f = Fn { a_ -> renderRace() }

fun seferOn(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (!!dogru(ob(GAME, "sefer")) && !!dogru(ob(ob(ob(GAME, "sefer"), "done"), k)))
}
val seferOn_f = Fn { a_ -> seferOn(a_.al(0)) }

fun seferAll(): Any? {
return cm(CIDS, "every", seferOn_f)
}
val seferAll_f = Fn { a_ -> seferAll() }

fun seferOpen(): Any? {
return (say(ob(GAME, "areaLvl")) >= 8.0)
}
val seferOpen_f = Fn { a_ -> seferOpen() }

fun unAdd(): Any? {
return (0.05 * say((if (dogru(ob(GAME, "sefer"))) ob(ob(GAME, "sefer"), "un") else 0.0)))
}
val unAdd_f = Fn { a_ -> unAdd() }

fun seferCost(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (if (dogru(seferOn(k))) (yuvarla(((20000000.0 * us(1.12, say(ob(ob(GAME, "sefer"), "un")))) / 1000000.0)) * 1000000.0) else ob(ob(CITY, k), "c"))
}
val seferCost_f = Fn { a_ -> seferCost(a_.al(0)) }

fun seferNext(): Any? {
return veya(cm(CIDS, "find", Fn f220@{ a_ -> 
var k: Any? = a_.al(0)
return@f220 !dogru(seferOn(k))
Yok })) { ob(CIDS, (say(ob(ob(GAME, "sefer"), "un")) % say(ob(CIDS, "length")))) }
}
val seferNext_f = Fn { a_ -> seferNext() }

fun seferInit(): Any? {
ata(GAME, "sefer", genel("Object.assign", nes("done", nes(), "on", null, "un", 0.0, "tot", 0.0, "pin", "", "ld", nes()), ob(GAME, "sefer")))
return Yok
}
val seferInit_f = Fn { a_ -> seferInit() }

fun seferReady(): Any? {
return ve(ob(ob(GAME, "sefer"), "on")) { (simdi() >= say(ob(ob(ob(GAME, "sefer"), "on"), "e"))) }
}
val seferReady_f = Fn { a_ -> seferReady() }

fun seferPick(a0_: Any? = Yok): Any? {
var k: Any? = a0_
ata(SF, "id", k)
playSystemBeep("click")
renderSefer()
return Yok
}
val seferPick_f = Fn { a_ -> seferPick(a_.al(0)) }

fun ldOf(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var q: Any? = a1_
return veya(ob(veya(ob(ob(ob(GAME, "sefer"), "ld"), k)) { nes() }, q)) { 0.0 }
}
val ldOf_f = Fn { a_ -> ldOf(a_.al(0), a_.al(1)) }

fun ldLeft(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var k: Any? = a0_
var q: Any? = a1_
return (say(ob(ob(ob(CITY, k), "g"), q)) - say(ldOf(k, q)))
}
val ldLeft_f = Fn { a_ -> ldLeft(a_.al(0), a_.al(1)) }

fun seferLoad(a0_: Any? = Yok): Any? {
var el: Any? = a0_
var S: Any? = ob(GAME, "sefer")
var k: Any? = ob(SF, "id")
var C: Any? = ob(CITY, k)
var t: Any? = 0.0
d221@ for (e221 in anahtarlar(ob(C, "g"))) {
var q: Any? = e221
var n: Any? = enk(say(ldLeft(k, q)), say(veya(ob(ob(GAME, "inventory"), q)) { 0.0 }))
if ((say(n) > 0.0)) {
ata(ob(GAME, "inventory"), q, say(ob(ob(GAME, "inventory"), q)) - (say(n)))
ata(ata(ob(S, "ld"), k, veya(ob(ob(S, "ld"), k)) { nes() }), q, art(ldOf(k, q), n))
t = art(t, n)
}
}
ata(S, "pin", k)
if (!dogru(t)) {
return playSystemBeep("error")
}
playSystemBeep("plop")
floatAt(el, ("" + yaz(fmtN(t)) + " mal yüklendi"))
updateUI()
saveGame()
renderSefer()
return Yok
}
val seferLoad_f = Fn { a_ -> seferLoad(a_.al(0)) }

fun seferGo(): Any? {
var S: Any? = ob(GAME, "sefer")
var C: Any? = ob(CITY, ob(SF, "id"))
var c: Any? = seferCost(ob(SF, "id"))
if (((dogru(ob(S, "on")) || kiyas("<", ob(GAME, "money"), c)) || dogru(cm(genel("Object.keys", ob(C, "g")), "some", Fn f222@{ a_ -> 
var q: Any? = a_.al(0)
return@f222 (say(ldLeft(ob(SF, "id"), q)) > 0.0)
Yok })))) {
return playSystemBeep("error")
}
addMoney((-say(c)))
sil(ob(S, "ld"), ob(SF, "id"))
var ms: Any? = (say(ob(C, "dk")) * 60000.0)
ata(S, "on", nes("k", ob(SF, "id"), "ms", ms, "e", art(simdi(), ms)))
ata(S, "pin", "")
playSystemBeep("high")
toast(("<b>Kervan " + yaz(ob(C, "n")) + " yolunda</b>" + yaz(ob(C, "dk")) + " dakika sonra döner, sen yokken de yol alır"))
updateUI()
saveGame()
renderSefer()
return Yok
}
val seferGo_f = Fn { a_ -> seferGo() }

fun seferTake(): Any? {
var S: Any? = ob(GAME, "sefer")
if (!dogru(seferReady())) {
return playSystemBeep("error")
}
var k: Any? = ob(ob(S, "on"), "k")
var C: Any? = ob(CITY, k)
var ilk: Any? = !dogru(ob(ob(S, "done"), k))
ata(S, "on", null)
arttir(S, "tot", 1.0, false)
ata(ob(S, "done"), k, art(veya(ob(ob(S, "done"), k)) { 0.0 }, 1.0))
if (!dogru(ilk)) {
arttir(S, "un", 1.0, false)
}
var x: Any? = yuvarla(((say(jobVal(2.0)) * 0.05) + 4000.0))
addXP(x)
cm(G_World, "confetti")
playSystemBeep("high")
ata(SF, "id", "")
saveGame()
updateUI()
showModal((if (dogru(ilk)) ("" + yaz(ob(C, "n")) + " seferi tamam") else "Ünün büyüdü"), ("<div class=\"sf-m\">" + yaz(svgI((if (dogru(ilk)) "chest" else "crown"))) + "<b>" + yaz((if (dogru(ilk)) ob(C, "s") else ("Ün " + yaz(ob(S, "un"))))) + "</b><p>" + yaz((if (dogru(ilk)) ob(C, "b") else ("Tezgâhta her şey kalıcı olarak toplam %" + yaz((say(ob(S, "un")) * 5.0)) + " daha pahalı"))) + "</p><small>+" + yaz(fmtN(x)) + " XP</small></div>" + (if ((dogru(ilk) && dogru(seferAll()))) "<p>Bütün şehirler senin çileğini tanıyor. Artık her sefer ününü bir artırır.</p>" else "")), diz(nes("text", "Devam et", "bg", "#35a04c", "fn", Fn f223@{ a_ -> 
return@f223 renderSefer()
Yok })))
return Yok
}
val seferTake_f = Fn { a_ -> seferTake() }

fun renderSefer(): Any? {
if (!dogru(viewOpen("sefer"))) {
return Yok
}
if (!dogru(seferOpen())) {
return setHTML("sefer-list", ("<div class=\"sf-l\">" + yaz(svgI("truck")) + "<b>Çilek Yolu</b><p>Çiftlik 8. seviyeye gelince kervanın yola çıkar. Sekiz şehre çileğini taşır, her birinden kalıcı bir kazanç getirirsin.</p></div>"))
}
var S: Any? = ob(GAME, "sefer")
var all: Any? = seferAll()
if (!dogru(ob(CITY, ob(SF, "id")))) {
ata(SF, "id", (if (dogru(ob(S, "on"))) ob(ob(S, "on"), "k") else seferNext()))
}
var k: Any? = ob(SF, "id")
var C: Any? = ob(CITY, k)
var idx: Any? = cm(CIDS, "indexOf", k)
var lock: Any? = ((!dogru(all) && !dogru(seferOn(k))) && kiyas(">", idx, cm(CIDS, "indexOf", seferNext())))
var again: Any? = ve(seferOn(k)) { !dogru(all) }
var c: Any? = seferCost(k)
var full: Any? = Yok
full = cm(genel("Object.keys", ob(C, "g")), "every", Fn f224@{ a_ -> 
var q: Any? = a_.al(0)
return@f224 (say(ldLeft(k, q)) <= 0.0)
Yok })
var ok: Any? = ve(kiyas(">=", ob(GAME, "money"), c)) { full }
var can: Any? = Yok
can = cm(genel("Object.keys", ob(C, "g")), "some", Fn f225@{ a_ -> 
var q: Any? = a_.al(0)
return@f225 ((say(ldLeft(k, q)) > 0.0) && (say(ob(ob(GAME, "inventory"), q)) > 0.0))
Yok })
var on: Any? = ob(S, "on")
var rd: Any? = seferReady()
var map: Any? = Yok
map = ("<svg class=\"sf-map\" viewBox=\"0 0 342 158\"><path class=\"ld\" d=\"" + yaz(YOL_SVG) + "\"/>" + (if (dogru(on)) ("<path class=\"rt\" d=\"M" + yaz(HOME) + "L" + yaz(ob(ob(CITY, ob(on, "k")), "x")) + " " + yaz(ob(ob(CITY, ob(on, "k")), "y")) + "\"/>") else "") + yaz(cm(cm(CIDS, "map", Fn f226@{ a_ -> 
var q: Any? = a_.al(0)
var i: Any? = a_.al(1)
var T: Any? = ob(CITY, q)
var d: Any? = seferOn(q)
var lk: Any? = ((!dogru(all) && !dogru(d)) && kiyas(">", i, cm(CIDS, "indexOf", seferNext())))
return@f226 ("<g class=\"ct " + (if (dogru(d)) "ok" else (if (dogru(lk)) "lk" else "nw")) + " " + (if (es(q, k)) "sel" else "") + "\" transform=\"translate(" + yaz(ob(T, "x")) + " " + yaz(ob(T, "y")) + ")\" onclick=\"seferPick('" + yaz(q) + "')\"><circle r=\"15\" fill=\"transparent\"/><circle class=\"d\" r=\"" + yaz((if (es(q, k)) 6.5 else 5.0)) + "\"/><text x=\"" + yaz(ob(T, "lx")) + "\" y=\"" + yaz(ob(T, "ly")) + "\">" + yaz(ob(T, "n")) + "</text></g>")
Yok }), "join", "")) + "<g class=\"ct\" transform=\"translate(" + yaz(HOME) + ")\"><circle r=\"6\" fill=\"#e5383f\" stroke=\"#fff\" stroke-width=\"2\"/><text x=\"9\" y=\"4\">Çiftliğin</text></g>" + (if (dogru(on)) "<g id=\"sf-c\"><circle r=\"6.500\" fill=\"#5b2a86\" stroke=\"#fff\" stroke-width=\"2\"/></g>" else "") + "</svg>")
var top: Any? = (if (dogru(on)) ("<div class=\"sf-r " + (if (dogru(rd)) "ok" else "") + "\">" + yaz(svgI("truck")) + "<div><b>" + (if (dogru(rd)) ("Kervan " + yaz(ob(ob(CITY, ob(on, "k")), "dn")) + " döndü") else ("Kervan " + yaz(ob(ob(CITY, ob(on, "k")), "n")) + " yolunda")) + "</b><small id=\"sf-t\"></small></div>" + (if (dogru(rd)) "<button class=\"pc-b\" onclick=\"seferTake()\">Karşıla</button>" else "") + "</div>") else "")
setHTML("sefer-list", ("" + yaz(map) + yaz(top) + "<div class=\"sf-k\"><div class=\"sf-h\"><div><b>" + yaz(ob(C, "n")) + "</b><small>" + yaz(ob(C, "dk")) + " dakika sürer</small></div><span class=\"" + (if (dogru(seferOn(k))) "ok" else "") + "\">" + (if (dogru(seferOn(k))) "Gidildi" else (if (dogru(lock)) "Sırada" else "Yeni")) + "</span></div><div class=\"sf-g\">" + yaz(svgI((if (dogru(all)) "crown" else "chest"))) + "<div><b>" + yaz((if (dogru(all)) ("Ün " + yaz(art(ob(S, "un"), 1.0))) else ob(C, "s"))) + "</b><small>" + yaz((if (dogru(all)) "Tezgâhta her şey %5 daha pahalı olur, hep böyle kalır" else ob(C, "b"))) + "</small></div></div>" + (if (dogru(again)) "<p class=\"ds-m\">Bu şehrin hediyesi sende. Sıradaki şehri seç.</p>" else (if (dogru(lock)) ("<p class=\"ds-m\">Önce " + yaz(ob(ob(CITY, seferNext()), "n")) + " seferini tamamla</p>") else ("<div class=\"ds-g\">" + yaz(cm(cm(genel("Object.keys", ob(C, "g")), "map", Fn f227@{ a_ -> 
var q: Any? = a_.al(0)
return@f227 ("<span class=\"" + (if ((say(ldLeft(k, q)) <= 0.0)) "y" else "") + "\">" + yaz(ob(ob(ITEMS_INFO, q), "icon")) + yaz(ldOf(k, q)) + "/" + yaz(ob(ob(C, "g"), q)) + "</span>")
Yok }), "join", "")) + "</div><div class=\"ds-f\">" + (if (dogru(full)) "" else ("<button class=\"pc-b " + (if (dogru(can)) "" else "soft2") + "\" onclick=\"seferLoad(this)\" " + (if (dogru(can)) "" else "disabled") + ">" + (if (dogru(can)) "Elindekini yükle" else "Elinde yok") + "</button>")) + "<button class=\"pc-b\" onclick=\"seferGo()\" " + (if ((dogru(ok) && !dogru(on))) "" else "disabled") + ">" + (if (dogru(on)) "Kervan yolda" else ("Yola çık " + yaz(fmtN(c)) + yaz(COIN))) + "</button></div>" + (if (dogru(full)) "" else "<p class=\"ds-m\">Parça parça yükleyebilirsin</p>")))) + "</div>\n                <h3>Şehirlerden gelenler</h3><div class=\"sf-s\">" + yaz(cm(cm(CIDS, "map", Fn f228@{ a_ -> 
var q: Any? = a_.al(0)
return@f228 ("<div class=\"" + (if (dogru(seferOn(q))) "ok" else "") + "\">" + yaz(svgI((if (dogru(seferOn(q))) "chest" else "lock"))) + "<span><b>" + yaz((if (dogru(seferOn(q))) ob(ob(CITY, q), "s") else ob(ob(CITY, q), "n"))) + "</b><small>" + yaz(ob(ob(CITY, q), "b")) + "</small></span></div>")
Yok }), "join", "")) + "</div>"))
seferTick()
return Yok
}
val renderSefer_f = Fn { a_ -> renderSefer() }

fun seferTick(): Any? {
if (!dogru(ob(GAME, "sefer"))) {
return Yok
}
var on: Any? = ob(ob(GAME, "sefer"), "on")
var rd: Any? = seferReady()
if ((es(ob(seferTick_f, "r"), false) && dogru(rd))) {
playSystemBeep("high")
if (!dogru(viewOpen("sefer"))) {
toast("<b>Kervan döndü</b>Sefer düğmesinden karşıla")
}
ata(seferTick_f, "r", true)
return renderSefer()
}
ata(seferTick_f, "r", !!dogru(rd))
if ((!dogru(on) || !dogru(viewOpen("sefer")))) {
return Yok
}
var p: Any? = enk(1.0, (1.0 - ((say(ob(on, "e")) - simdi()) / say(ob(on, "ms")))))
var q: Any? = (if ((say(p) < 0.5)) (say(p) * 2.0) else (2.0 - (say(p) * 2.0)))
var C: Any? = ob(CITY, ob(on, "k"))
var c: Any? = cm(G_document, "getElementById", "sf-c")
var t: Any? = cm(G_document, "getElementById", "sf-t")
if (dogru(c)) {
cm(c, "setAttribute", "transform", ("translate(" + yaz(art(ob(HOME, 0.0), ((say(ob(C, "x")) - say(ob(HOME, 0.0))) * say(q)))) + " " + yaz(art(ob(HOME, 1.0), ((say(ob(C, "y")) - say(ob(HOME, 1.0))) * say(q)))) + ")"))
}
if (dogru(t)) {
ata(t, "textContent", (if (dogru(rd)) "Hediyeler seni bekliyor" else ("" + (if ((say(p) < 0.5)) "Gidiyor" else "Dönüyor") + ", " + yaz(durT(enb(0.0, (say(ob(on, "e")) - simdi())))) + " kaldı")))
}
return Yok
}
val seferTick_f = Fn { a_ -> seferTick() }

fun dishLv(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return veya(ve(ob(GAME, "chef")) { ob(ob(ob(GAME, "chef"), "lv"), k) }) { 1.0 }
}
val dishLv_f = Fn { a_ -> dishLv(a_.al(0)) }

fun dishMs(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (((say(ob(ob(DISH, k), "sn")) * 1000.0) * (if (dogru(seferOn("trabzon"))) 0.8 else 1.0)) * us(0.92, (say(dishLv(k)) - 1.0)))
}
val dishMs_f = Fn { a_ -> dishMs(a_.al(0)) }

fun ustaCost(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (enb(40000.0, (say(ob(ob(DISH, k), "learn")) * 0.6)) * us(2.0, (say(dishLv(k)) - 1.0)))
}
val ustaCost_f = Fn { a_ -> ustaCost(a_.al(0)) }

fun ustaNeed(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return (say(dishLv(k)) * 4.0)
}
val ustaNeed_f = Fn { a_ -> ustaNeed(a_.al(0)) }

fun dishMiss(a0_: Any? = Yok): Any? {
var k: Any? = a0_
return cm(genel("Object.keys", ob(ob(DISH, k), "ing")), "filter", Fn f230@{ a_ -> 
var q: Any? = a_.al(0)
return@f230 kiyas("<", veya(ob(ob(GAME, "inventory"), q)) { 0.0 }, ob(ob(ob(DISH, k), "ing"), q))
Yok })
}
val dishMiss_f = Fn { a_ -> dishMiss(a_.al(0)) }

fun dishLock(a0_: Any? = Yok): Any? {
var k: Any? = a0_
d231@ for (e231 in anahtarlar(ob(ob(DISH, k), "ing"))) {
var q: Any? = e231
if (dogru(ob(KINDS, q))) {
if (!dogru(kindOpen(q))) {
return ob(ob(KINDS, q), "name")
}
} else {
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f232@{ a_ -> 
var b: Any? = a_.al(0)
return@f232 es(ob(b, "product"), q)
Yok })
if (!dogru(ob(ob(GAME, "producers"), ob(b, "id")))) {
return ob(b, "name")
}
}
}
return ""
}
val dishLock_f = Fn { a_ -> dishLock(a_.al(0)) }

fun chefInit(): Any? {
ata(GAME, "chef", genel("Object.assign", nes("p", diz(), "pots", 1.0, "known", nes("tatli", 1.0), "lv", nes(), "made", nes(), "tot", 0.0, "tam", 0.0), ob(GAME, "chef")))
d233@ for (e233 in anahtarlar(DISH)) {
var k: Any? = e233
ata(ob(GAME, "inventory"), k, veya(ob(ob(GAME, "inventory"), k)) { 0.0 })
}
return Yok
}
val chefInit_f = Fn { a_ -> chefInit() }

fun openChef(): Any? {
ata(CK, "g", null)
ata(G_World, "focus", null)
switchView("chef")
return Yok
}
val openChef_f = Fn { a_ -> openChef() }

fun potReady(a0_: Any? = Yok): Any? {
var p: Any? = a0_
return ve(p) { (simdi() >= say(ob(p, "end"))) }
}
val potReady_f = Fn { a_ -> potReady(a_.al(0)) }

fun chefReady(): Any? {
return cm(cm(ob(ob(GAME, "chef"), "p"), "filter", potReady_f), "reduce", Fn f234@{ a_ -> 
var a: Any? = a_.al(0)
var p: Any? = a_.al(1)
return@f234 art(a, ob(p, "n"))
Yok }, 0.0)
}
val chefReady_f = Fn { a_ -> chefReady() }

fun cookAsk(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var C: Any? = ob(GAME, "chef")
if ((!dogru(ob(ob(C, "known"), k)) || dogru(say(ob(dishMiss(k), "length"))))) {
return playSystemBeep("error")
}
if ((say(ob(ob(C, "p"), "length")) >= say(ob(C, "pots")))) {
playSystemBeep("error")
return toast("<b>Ocak boş değil</b>Pişenin bitmesini bekle ya da yeni ocak al")
}
var i: Any? = cm(genel("Object.keys", DISH), "indexOf", k)
ata(CK, "g", nes("k", k, "z", (0.22 + (rastgele() * 0.56)), "w", 0.075, "v", (1.55 + (say(i) * 0.16)), "t0", cm(G_performance, "now"), "x", 0.0))
playSystemBeep("click")
renderChef()
ata(cm(G_document, "getElementById", "sheet-body"), "scrollTop", 0.0)
iptal(ob(CK, "raf"))
var f: Any? = Yok
f = Fn f235@{ a_ -> 
var g: Any? = ob(CK, "g")
var n: Any? = cm(G_document, "getElementById", "kv-n")
if (((!dogru(g) || dogru(ob(g, "done"))) || !dogru(viewOpen("chef")))) {
return@f235 Yok
}
ata(g, "x", (0.5 - (0.5 * kotlin.math.cos((((say(cm(G_performance, "now")) - say(ob(g, "t0"))) / 1000.0) * say(ob(g, "v")))))))
if (dogru(n)) {
ata(ob(n, "style"), "left", (yaz((say(ob(g, "x")) * 100.0)) + "%"))
}
ata(CK, "raf", sonra(f, 16.0))
Yok }
cal(f)
return Yok
}
val cookAsk_f = Fn { a_ -> cookAsk(a_.al(0)) }
