// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

@JvmField var EL: Any? = Yok

@JvmField var KC: Any? = Yok

@JvmField var SOLD: Any? = Yok

@JvmField var MADE: Any? = Yok

@JvmField var OPT: Any? = Yok

@JvmField var JS: Any? = Yok

@JvmField var BX: Any? = Yok

@JvmField var ATT: Any? = Yok

@JvmField var SEC: Any? = Yok

@JvmField var MIL: Any? = Yok

@JvmField var LOG: Any? = Yok

@JvmField var budget: Any? = Yok

@JvmField var crewT: Any? = Yok

@JvmField var INC: Any? = Yok

@JvmField var SP: Any? = Yok

@JvmField var src: Any? = Yok

@JvmField var lastM: Any? = Yok

@JvmField var XS: Any? = Yok

fun wrap(a0_: Any? = Yok, a1_: Any? = Yok): Any? {
var o: Any? = a0_
var f: Any? = a1_
var p: Any? = src
src = o
try {
return cal(f)
} finally {
src = p
}
return Yok
}
val wrap_f = Fn { a_ -> wrap(a_.al(0), a_.al(1)) }

fun T(): Any? {
var m: Any? = kotlin.math.floor((say(SEC) / 60.0))
return ((yaz(kotlin.math.floor((say(m) / 60.0))) + ":") + yaz(cm(yaz((say(m) % 60.0)), "padStart", 2.0, "0")))
}
val T_f = Fn { a_ -> T() }

fun mil(a0_: Any? = Yok): Any? {
var k: Any? = a0_
if (dogru(ob(MIL, k))) {
return Yok
}
ata(MIL, k, SEC)
cm(LOG, "push", (((((((((yaz(T()) + " ") + yaz(k)) + "  (altın ") + yaz(fmtN(ob(GAME, "money")))) + ", xp ") + yaz(fmtN(ob(GAME, "xp")))) + ", arazi ") + yaz(ob(GAME, "totalCells"))) + ")"))
return Yok
}
val mil_f = Fn { a_ -> mil(a_.al(0)) }

fun bot(): Any? {
SEC = say(SEC) + 1.0
var n: Any? = say(ob(LOG, "length"))
try {
step1()
} catch (h520: Exception) {
val e: Any? = hata(h520)
var k: Any? = cm(yaz(ob(e, "message")), "slice", 0.0, 300.0)
if (!dogru(ob(MIL, k))) {
ata(MIL, k, 1.0)
return ("HATA " + yaz(k))
}
}
return (if ((say(ob(LOG, "length")) > say(n))) cm(cm(LOG, "slice", n), "join", "\n") else "")
}
val bot_f = Fn { a_ -> bot() }

fun crewStep(): Any? {
d521@ for (e521 in anahtarlar(HELPERS_DB)) {
var t: Any? = e521
if (!dogru(helperOn(t))) {
continue@d521
}
var L: Any? = ob(ob(GAME, "helpers"), t)
var fast: Any? = art((1.0 + (0.1 * say(getSkillLevel("crew_speed")))), eff(t, "hizli"))
ata(crewT, t, art(ob(crewT, t), (say(fast) / (enb(0.35, (1.15 - (say(L) * 0.16))) + (2.6 / (3.0 + (say(L) * 1.1)))))))
d522@ while ((say(ob(crewT, t)) >= 1.0)) {
var i: Any? = Yok
i = cm(ob(GAME, "farm"), "findIndex", Fn f523@{ a_ -> 
var q: Any? = a_.al(0)
return@f523 (if (es(t, "ekici")) (es(ob(q, "state"), 2.0) && ((say(ob(ob(GAME, "inventory"), "seed")) > 0.0) || (say(ob(GAME, "money")) >= (say(getSeedCost(1.0)) * 5.0)))) else (if (es(t, "toplayici")) es(ob(q, "state"), 4.0) else es(ob(q, "state"), 1.0)))
Yok })
if ((say(i) < 0.0)) {
ata(crewT, t, 0.0)
break@d522
}
arttir(crewT, t, -1.0, false)
wrap((if (es(t, "temizlikci")) "temizlik" else "yardimci"), Fn f524@{ a_ -> 
return@f524 helperDo(t, i, true)
Yok })
}
}
return Yok
}
val crewStep_f = Fn { a_ -> crewStep() }

fun reserve(): Any? {
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f525@{ a_ -> 
var b: Any? = a_.al(0)
return@f525 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
var r: Any? = ob(RANKS_DB, art(ob(GAME, "rank"), 1.0))
if ((dogru(r) && (say(ob(GAME, "xp")) >= (say(ob(r, "xp")) * 0.9)))) {
return ob(r, "cost")
}
if (((dogru(b) && kiyas(">=", ob(GAME, "rank"), ob(b, "rank"))) && (say(ob(GAME, "xp")) >= (say(ob(b, "xp")) * 0.9)))) {
return ob(b, "cost")
}
return 0.0
}
val reserve_f = Fn { a_ -> reserve() }

fun step1(): Any? {
crewStep()
d526@ for (e526 in yinele(ob(GAME, "items"))) {
var it: Any? = e526
if (es(ob(it, "t"), "kumes")) {

}
}
budget = enk(6.0, say(art(budget, (3.0 * say(ATT)))))
var now: Any? = simdi()
run {
var i: Any? = 0.0
d527@ while (((say(i) < say(ob(ob(GAME, "farm"), "length"))) && (say(budget) >= 1.0))) {
run gd527@{
val i_d527: Any? = i
var q: Any? = ob(ob(GAME, "farm"), i_d527)
if (((es(ob(q, "state"), 2.0) && (say(budget) >= 1.0)) && dogru(kindPick(i_d527)))) {
budget = say(budget) + -1.0
return@gd527
}
if ((es(ob(q, "state"), 4.0) && !(dogru(helperOn("toplayici")) && (say(ob(ob(GAME, "helpers"), "toplayici")) >= 3.0)))) {
wrap("hasat", Fn f528@{ a_ -> 
return@f528 handleCellClick(i_d527, EL)
Yok })
budget = say(budget) + -1.0
} else {
if ((es(ob(q, "state"), 2.0) && !((dogru(helperOn("ekici")) && (say(ob(ob(GAME, "helpers"), "ekici")) >= 3.0)) && (say(ob(ob(GAME, "inventory"), "seed")) > 0.0)))) {
if (dogru(kindPick(i_d527))) {
budget = say(budget) + -1.0
return@gd527
}
if (((say(ob(ob(GAME, "inventory"), "seed")) > 0.0) || kiyas(">", ob(GAME, "money"), getSeedCost(1.0)))) {
wrap("tohum", Fn f529@{ a_ -> 
return@f529 handleCellClick(i_d527, EL)
Yok })
budget = say(budget) + -1.0
}
} else {
if ((es(ob(q, "state"), 1.0) && !(dogru(helperOn("temizlikci")) && (say(ob(ob(GAME, "helpers"), "temizlikci")) >= 2.0)))) {
if (((say(ob(ob(GAME, "inventory"), "tool")) < 1.0) && (say(ob(GAME, "money")) > 60.0))) {
wrap("alet", Fn f530@{ a_ -> 
addMoney((-say(ob(COSTS, "TOOL"))))
arttir(ob(GAME, "inventory"), "tool", 1.0, false)
Yok })
}
wrap("temizlik", Fn f531@{ a_ -> 
return@f531 handleCellClick(i_d527, EL)
Yok })
budget = say(budget) + -1.0
}
}
}
}
i = say(i) + 1.0
}
}
if ((rastgele() > say(ATT))) {
return Yok
}
var G: Any? = ob(GAME, "money")
if ((es((say(SEC) % 20.0), 0.0) && dogru(tillOn()))) {
var S: Any? = ob(GAME, "stall")
var n: Any? = shelfCount()
d532@ while ((say(ob(ob(S, "s"), "length")) < say(n))) {
cm(ob(S, "s"), "push", nes("k", "", "n", 0.0, "p", 1.0, "a", 0.0))
}
var nb: Any? = Yok
nb = cm(BUILDINGS_DB, "find", Fn f533@{ a_ -> 
var b: Any? = a_.al(0)
return@f533 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
var res: Any? = Yok
res = Fn f534@{ a_ -> 
var k: Any? = a_.al(0)
return@f534 (if ((((dogru(nb) && es(ob(nb, "buildItem"), k)) && (say(ob(GAME, "money")) > (say(ob(nb, "cost")) * 0.4))) && (say(ob(GAME, "xp")) > (say(ob(nb, "xp")) * 0.7)))) ob(nb, "buildAmt") else 0.0)
Yok }
if (es((say(SEC) % 120.0), 0.0)) {
var want: Any? = Yok
want = cm(cm(cm(sellable(), "filter", Fn f535@{ a_ -> 
var k: Any? = a_.al(0)
return@f535 (!dogru(ob(KINDS, k)) && (kiyas(">", art(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, ob(veya(cm(ob(S, "s"), "find", Fn f537@{ a_ -> 
var s: Any? = a_.al(0)
return@f537 es(ob(s, "k"), k)
Yok })) { nes("n", 0.0) }, "n")), art(cal(res, k), 3.0))))
Yok }), "sort", Fn f538@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f538 ((say(unitPrice(b)) / say(unitMs(b))) - (say(unitPrice(a)) / say(unitMs(a))))
Yok }), "slice", 0.0, n)
cm(cm(ob(S, "s"), "slice", 0.0, n), "forEach", Fn f539@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((!dogru(ob(s, "k")) || ((say(ob(s, "n")) < 1.0) && !dogru(cm(want, "includes", ob(s, "k")))))) {
var w: Any? = Yok
w = cm(want, "find", Fn f540@{ a_ -> 
var k: Any? = a_.al(0)
return@f540 !dogru(cm(ob(S, "s"), "some", Fn f541@{ a_ -> 
var q: Any? = a_.al(0)
return@f541 es(ob(q, "k"), k)
Yok }))
Yok })
if (dogru(w)) {
ata(SV, "pick", i)
shelfSet(w)
}
}
Yok })
}
cm(cm(ob(S, "s"), "slice", 0.0, n), "forEach", Fn f542@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(ob(s, "k"))) {
return@f542 Yok
}
var h: Any? = freeOf(ob(s, "k"))
ata(s, "p", (if ((es(ob(s, "k"), hotNow()) || kiyas("<", art(ob(s, "n"), h), shelfCap(ob(s, "k"))))) 2.0 else (if ((say(h) > (say(shelfCap(ob(s, "k"))) * 2.0))) 0.0 else 1.0)))
if ((((say(h) - say(cal(res, ob(s, "k")))) > (if (es(ob(s, "k"), "strawberry")) 300.0 else 3.0)) && (say(ob(s, "n")) < (say(shelfCap(ob(s, "k"))) * 0.6)))) {
shelfFill(i, 1000000000.0)
}
Yok })
if (((!dogru(ob(S, "auto")) && (say(ob(GAME, "money")) > (say(AUTO_COST) * 4.0))) && (say(ob(GAME, "areaLvl")) >= 3.0))) {
wrap("tezgahtar", Fn f543@{ a_ -> 
return@f543 hireSeller()
Yok })
}
}
if ((dogru(jobsOn()) && es((say(SEC) % 4.0), 0.0))) {
run {
var i: Any? = 0.0
d544@ while ((say(i) < 3.0)) {
run gd544@{
val i_d544: Any? = i
var j: Any? = ob(ob(ob(GAME, "jobs"), "L"), i_d544)
if (!dogru(j)) {
return@gd544
}
if ((dogru(jobDone(j)) && (dogru(ob(j, "sup")) || dogru(ob(j, "ok"))))) {
wrap("gorev", Fn f545@{ a_ -> 
return@f545 claimJob(i_d544, null)
Yok })
mil(("İŞ " + yaz((if ((say(ob(ob(GAME, "jobs"), "done")) >= 10.0)) (kotlin.math.floor((say(ob(ob(GAME, "jobs"), "done")) / 10.0)) * 10.0) else (if ((say(ob(ob(GAME, "jobs"), "done")) > 0.0)) "ilk" else "?")))))
ata(JS, ob(cm(ob(j, "id"), "split", "_"), 0.0), art(veya(ob(JS, ob(cm(ob(j, "id"), "split", "_"), 0.0))) { 0.0 }, 1.0))
} else {
if (((dogru(ob(j, "race")) && !dogru(ob(j, "s"))) && es((say(SEC) % 40.0), 0.0))) {
ata(j, "s", simdi())
ata(j, "b", jcount(ob(j, "c")))
} else {
if ((es(ob(j, "c"), "seri") && es((say(SEC) % 60.0), 0.0))) {
ata(j, "m", art(veya(ob(j, "m")) { 0.0 }, 4.0))
} else {
if (((es(ob(j, "c"), "sev") || es(ob(j, "c"), "oyna")) && es((say(SEC) % 90.0), 0.0))) {
jobHit(ob(j, "c"))
} else {
if (!dogru(ob(j, "at"))) {
ata(j, "at", SEC)
} else {
if (((say(SEC) - say(ob(j, "at"))) > say(ob(diz(300.0, 600.0, 1500.0), i_d544)))) {
wrap("gorev", Fn f546@{ a_ -> 
return@f546 skipJob(i_d544)
Yok })
}
}
}
}
}
}
}
i = say(i) + 1.0
}
}
if (kiyas(">=", ob(ob(GAME, "jobs"), "st"), STAMPS)) {
openBox()
if (dogru(ob(ob(GAME, "jobs"), "box"))) {
var B: Any? = ob(ob(GAME, "jobs"), "box")
var k: Any? = kotlin.math.floor((rastgele() * say(ob(B, "length"))))
var q: Any? = ob(B, k)
ata(BX, ob(q, 0.0), art(veya(ob(BX, ob(q, 0.0))) { 0.0 }, 1.0))
var o: Any? = ob(G_document, "querySelector")
ata(G_document, "querySelector", Fn f547@{ a_ -> 
return@f547 nes("click", Fn f548@{ a_ -> Yok })
Yok })
try {
wrap("sandik", Fn f549@{ a_ -> 
return@f549 takeBox(k)
Yok })
} finally {
ata(G_document, "querySelector", o)
}
}
}
}
if ((dogru(ob(GAME, "activeQuest")) && kiyas(">=", ob(ob(GAME, "activeQuest"), "current"), ob(ob(GAME, "activeQuest"), "target")))) {
updateQuestUI()
wrap("gorev", Fn f550@{ a_ -> 
return@f550 claimQuestReward()
Yok })
} else {
if (es((say(SEC) % 5.0), 0.0)) {
updateQuestUI()
}
}
var res: Any? = reserve()
var free: Any? = (say(ob(GAME, "money")) - (say(res) * (if ((say(ob(GAME, "money")) > (say(res) * 0.35))) 1.0 else 0.0)))
if (dogru(rankUpReady())) {
wrap("rutbe", Fn f551@{ a_ -> 
var r: Any? = ob(GAME, "rank")
buyRank()
Yok })
if (dogru(ob(GAME, "rank"))) {
mil(("RÜTBE " + yaz(ob(ob(RANKS_DB, ob(GAME, "rank")), "name"))))
}
}
d552@ for (e552 in yinele(BUILDINGS_DB)) {
var b: Any? = e552
if (!dogru(ob(ob(GAME, "producers"), ob(b, "id")))) {
if ((((kiyas(">=", ob(GAME, "rank"), ob(b, "rank")) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp"))) && (!dogru(ob(b, "buildItem")) || kiyas(">=", ob(ob(GAME, "inventory"), ob(b, "buildItem")), ob(b, "buildAmt"))))) {
wrap("tesis", Fn f553@{ a_ -> 
return@f553 buildBuilding(ob(b, "id"), nes("cx", 1.0, "cz", 1.0, "r", 0.0))
Yok })
mil(("TESİS " + yaz(ob(b, "name"))))
}
break@d552
}
}
if ((kiyas("<", ob(GAME, "totalCells"), getMaxLand()) && (say(free) > (say(landCost) * 1.3)))) {
wrap("arazi", Fn f554@{ a_ -> 
var n: Any? = say(ob(ob(GAME, "farm"), "length"))
addMoney((-say(landCost)))
landCost = kotlin.math.floor((say(landCost) * 1.08))
arttir(GAME, "totalCells", 1.0, false)
cm(ob(GAME, "farm"), "push", nes("state", 1.0, "timestamp", now, "hazard", "weed", "cx", 1.0, "cz", 1.0))
Yok })
}
var own: Any? = Yok
own = cm(BUILDINGS_DB, "filter", Fn f555@{ a_ -> 
var b: Any? = a_.al(0)
return@f555 ob(ob(GAME, "producers"), ob(b, "id"))
Yok })
var nw: Any? = ob(own, (say(ob(own, "length")) - 1.0))
var hold: Any? = ve(ve(ve(nw) { (say(ob(own, "length")) > 1.0) }) { kiyas("<", ob(ob(GAME, "inventory"), ob(nw, "product")), keep(ob(nw, "product"))) }) { (say(ob(ob(GAME, "inventory"), "strawberry")) < ((say(getRecipeCost(ob(nw, "id"), "strawberry")) * 6.0) + 60.0)) }
d556@ for (e556 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e556
var d: Any? = ob(ob(GAME, "producers"), id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f557@{ a_ -> 
var x: Any? = a_.al(0)
return@f557 es(ob(x, "id"), id)
Yok })
if (dogru(ob(d, "upgrading"))) {
continue@d556
}
var want: Any? = keep(ob(b, "product"))
if (((dogru(hold) && (!es(id, ob(nw, "id")))) && (say(ob(ob(GAME, "inventory"), ob(b, "product"))) >= enk(say(want), 12.0)))) {
if (dogru(ob(d, "auto"))) {
ata(d, "auto", false)
}
continue@d556
}
var upOK: Any? = ((((say(ob(d, "level")) < 10.0) && (say(free) > (say(upDisc(upMoney(b, ob(d, "level")))) * 1.2))) && kiyas(">=", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "item")), upDisc((say(ob(ob(b, "upgrade"), "itemAmt")) * say(ob(d, "level")))))) && kiyas(">=", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "raw")), upDisc((say(ob(ob(b, "upgrade"), "rawAmt")) * say(ob(d, "level"))))))
if (((((!dogru(upOK) && !dogru(ob(d, "auto"))) && (say(ob(d, "produceEnd")) <= 0.0)) && kiyas("<", ob(d, "storage"), ob(d, "maxStorage"))) && kiyas("<", art(ob(ob(GAME, "inventory"), ob(b, "product")), ob(d, "storage")), want))) {
var ok: Any? = Yok
ok = cm(genel("Object.keys", ob(b, "baseRecipe")), "every", Fn f558@{ a_ -> 
var k: Any? = a_.al(0)
return@f558 kiyas(">=", ob(ob(GAME, "inventory"), k), art(getRecipeCost(id, k), (if (es(k, "strawberry")) strawKeep() else 0.0)))
Yok })
if (dogru(ok)) {
startProduction(id)
}
}
if ((dogru(ob(d, "auto")) && (say(ob(ob(GAME, "inventory"), ob(b, "product"))) > (say(want) * 2.0)))) {
ata(d, "auto", false)
} else {
if ((((!dogru(ob(d, "auto")) && dogru(ob(d, "staff"))) && dogru(ob(ob(d, "staff"), "p"))) && kiyas("<", ob(ob(GAME, "inventory"), ob(b, "product")), want))) {
ata(d, "auto", true)
}
}
if (((!dogru(ob(d, "autoCollect")) && (say(ob(d, "storage")) >= enk((say(ob(d, "maxStorage")) * 0.6), 4.0))) || (dogru(ob(d, "storage")) && es((say(SEC) % 20.0), 0.0)))) {
collectProduct(id)
}
if (((say(ob(d, "level")) < 10.0) && (say(ob(d, "produceEnd")) <= 0.0))) {
var c: Any? = upDisc(upMoney(b, ob(d, "level")))
var ia: Any? = upDisc((say(ob(ob(b, "upgrade"), "itemAmt")) * say(ob(d, "level"))))
var ra: Any? = upDisc((say(ob(ob(b, "upgrade"), "rawAmt")) * say(ob(d, "level"))))
if ((((say(free) > (say(c) * 1.2)) && kiyas(">=", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "item")), ia)) && kiyas(">=", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "raw")), ra))) {
wrap("yukseltme", Fn f559@{ a_ -> 
return@f559 startUpgrade(id, "level")
Yok })
}
} else {
if ((false && (say(free) > ((200.0 + (kotlin.math.floor((say(ob(d, "maxStorage")) / 5.0)) * 100.0)) * 3.0)))) {
if ((say(ob(d, "produceEnd")) <= 0.0)) {
wrap("yukseltme", Fn f560@{ a_ -> 
return@f560 startUpgrade(id, "storage")
Yok })
}
}
}
d561@ for (e561 in yinele(diz("t", "p"))) {
var r: Any? = e561
if ((((dogru(ob(d, "staff")) && !dogru(ob(ob(d, "staff"), r))) && !dogru(staffLock(id, r))) && (say(free) > (say(ob(ob(ob(STAFF, id), r), "cost")) * 1.2)))) {
wrap("eleman", Fn f562@{ a_ -> 
return@f562 hireStaff(id, r)
Yok })
mil(("ELEMAN " + yaz(ob(ob(ob(STAFF, id), r), "name"))))
}
}
}
if (es((say(SEC) % 11.0), 0.0)) {
d563@ for (e563 in anahtarlar(HELPERS_DB)) {
var t: Any? = e563
var c: Any? = helperCost(t)
if (((kiyas(">=", ob(GAME, "areaLvl"), HELPER_LEVEL) && (bit("|", say(ob(ob(GAME, "helpers"), t)), 0.0) < say(HELPER_MAX))) && (say(free) > (say(c) * 1.4)))) {
wrap("yardimci", Fn f564@{ a_ -> 
return@f564 hireHelper(t)
Yok })
mil(((("YARDIMCI " + yaz(t)) + " ") + yaz(ob(ob(GAME, "helpers"), t))))
break@d563
}
}
}
if (es((say(SEC) % 13.0), 0.0)) {
var n: Any? = Yok
n = ob(cm(cm(SK12, "filter", Fn f565@{ a_ -> 
var n: Any? = a_.al(0)
return@f565 es(skState(n), "can")
Yok }), "sort", Fn f566@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f566 (say(ob(a, "cost")) - say(ob(b, "cost")))
Yok }), 0.0)
if ((dogru(n) && (say(free) > (say(ob(n, "cost")) * 1.6)))) {
wrap("beceri", Fn f567@{ a_ -> 
return@f567 learnSkill(ob(n, "id"), (if ((say(OPT) < 0.0)) say((rastgele() < 0.5)) else OPT))
Yok })
mil(("BECERİ " + yaz(say(ob(cm(SK12, "filter", skHas_f), "length")))))
}
}
if (((es((say(SEC) % 10.0), 0.0) && dogru(seferOpen())) && es(turu(seferInit_f), "function"))) {
wrap("sefer", Fn f568@{ a_ -> 
var S: Any? = ob(GAME, "sefer")
if (dogru(seferReady())) {
var k: Any? = ob(ob(S, "on"), "k")
seferTake()
mil((("SEFER " + yaz(k)) + yaz(veya(ob(S, "un")) { "" })))
}
if (!dogru(ob(S, "on"))) {
var k: Any? = seferNext()
ata(SF, "id", k)
ata(S, "pin", k)
var C: Any? = ob(CITY, k)
if ((dogru(cm(genel("Object.keys", ob(C, "g")), "every", Fn f569@{ a_ -> 
var q: Any? = a_.al(0)
return@f569 !dogru(nextGood(q))
Yok })) && dogru(cm(genel("Object.keys", ob(C, "g")), "some", Fn f570@{ a_ -> 
var q: Any? = a_.al(0)
return@f570 ((say(ldLeft(k, q)) > 0.0) && (say(ob(ob(GAME, "inventory"), q)) > 0.0))
Yok })))) {
seferLoad(EL)
}
if (((say(free) > (say(seferCost(k)) * 1.2)) && dogru(cm(genel("Object.keys", ob(C, "g")), "every", Fn f571@{ a_ -> 
var q: Any? = a_.al(0)
return@f571 (say(ldLeft(k, q)) <= 0.0)
Yok })))) {
seferGo()
}
}
Yok })
}
if (es((say(SEC) % 30.0), 0.0)) {
wrap("boya", Fn f572@{ a_ -> 
d573@ for (e573 in anahtarlar(PAINTS)) {
var k: Any? = e573
if ((!dogru(ob(ob(ob(GAME, "paint"), "own"), k)) && (say(free) > (say(ob(ob(PAINTS, k), "c")) * 6.0)))) {
ata(PT, "part", "ev")
paintUse(k)
break@d573
}
}
Yok })
}
if (es((say(SEC) % 6.0), 0.0)) {
wrap("mutfak", Fn f574@{ a_ -> 
if (!dogru(countItem("mutfak"))) {
if ((!dogru(itemBlock("mutfak")) && (say(free) > (say(itemCost("mutfak")) * 2.0)))) {
buyItem("mutfak", nes("cx", 1.0, "cz", 1.0, "r", 0.0))
mil("MUTFAK")
}
return@f574 Yok
}
var C: Any? = ob(GAME, "chef")
run {
var i: Any? = (say(ob(ob(C, "p"), "length")) - 1.0)
d575@ while ((say(i) >= 0.0)) {
if (dogru(potReady(ob(ob(C, "p"), i)))) {
potTake(i, EL)
}
i = say(i) + -1.0
}
}
var L: Any? = Yok
L = cm(cm(genel("Object.keys", DISH), "filter", Fn f576@{ a_ -> 
var k: Any? = a_.al(0)
return@f576 ve(ob(ob(C, "known"), k)) { cm(genel("Object.keys", ob(ob(DISH, k), "ing")), "every", Fn f577@{ a_ -> 
var q: Any? = a_.al(0)
return@f577 kiyas(">=", ob(ob(GAME, "inventory"), q), art(art(ob(ob(ob(DISH, k), "ing"), q), needOf(q)), (if (dogru(ob(KINDS, q))) (if (es(q, "altin")) 10.0 else 2.0) else 4.0)))
Yok }) }
Yok }), "sort", Fn f578@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f578 ((say(itemValue(b)) / say(ob(ob(DISH, b), "sn"))) - (say(itemValue(a)) / say(ob(ob(DISH, a), "sn"))))
Yok })
if ((dogru(say(ob(L, "length"))) && (say(ob(ob(C, "p"), "length")) < say(ob(C, "pots"))))) {
ata(CK, "g", nes("k", ob(L, 0.0), "z", 0.5, "w", 0.075, "x", (if ((rastgele() < 0.5)) 0.5 else 0.4)))
cookStop()
ata(CK, "g", null)
ata(KC, ob(L, 0.0), art(veya(ob(KC, ob(L, 0.0))) { 0.0 }, 1.0))
}
d579@ for (e579 in anahtarlar(DISH)) {
var k: Any? = e579
if (((!dogru(ob(ob(C, "known"), k)) && !dogru(dishLock(k))) && (say(free) > (say(ob(ob(DISH, k), "learn")) * 1.4)))) {
learnDish(k)
mil(("TARİF " + yaz(ob(ob(DISH, k), "name"))))
} else {
if ((((dogru(ob(ob(C, "known"), k)) && (say(dishLv(k)) < 5.0)) && kiyas(">=", veya(ob(ob(C, "made"), k)) { 0.0 }, ustaNeed(k))) && (say(free) > (say(ustaCost(k)) * 2.5)))) {
ustaUp(k)
mil((("USTA " + yaz(k)) + yaz(dishLv(k))))
}
}
}
if ((dogru(ob(POT_COST, ob(C, "pots"))) && (say(free) > (say(ob(POT_COST, ob(C, "pots"))) * 2.0)))) {
potBuy()
mil(("OCAK " + yaz(ob(C, "pots"))))
}
Yok })
}
if ((es(merchantState, "here") && es((say(SEC) % 3.0), 0.0))) {
if (((say(ob(ob(GAME, "inventory"), "strawberry")) < 200.0) && ((say(berryN()) * say(berryP())) < (say(ob(GAME, "money")) * 0.1)))) {
wrap("cilekal", berryBuy_f)
}
if ((say(berryQ()) > 200.0)) {
wrap("ceksat", berrySell_f)
}
d580@ for (e580 in yinele(veya(ob(GAME, "activeMerchantItems")) { diz() })) {
var it: Any? = e580
var need: Any? = merchNeed(ob(it, "id"))
if (kiyas("<", ob(ob(GAME, "inventory"), ob(it, "id")), need)) {
var q: Any? = enk((say(need) - say(ob(ob(GAME, "inventory"), ob(it, "id")))), kotlin.math.floor(((say(ob(GAME, "money")) * 0.35) / say(ob(it, "unitPrice")))))
if ((say(q) > 0.0)) {
wrap("tuccar", Fn f581@{ a_ -> 
return@f581 buyMerchItem(ob(it, "id"), (say(ob(it, "unitPrice")) * say(q)), q)
Yok })
}
}
}
}
var v: Any? = ob(GAME, "visit")
if ((((dogru(v) && dogru(ob(v, "who"))) && kiyas(">=", ob(ob(GAME, "inventory"), ob(v, "k")), ob(v, "n"))) && es((say(SEC) % 4.0), 0.0))) {
wrap("ziyaret", Fn f582@{ a_ -> 
var h: Any? = heartSum()
giveVisit()
if (kiyas(">", heartSum(), h)) {
mil(("KALP " + yaz(heartSum())))
}
Yok })
}
if (((dogru(ob(GAME, "truck")) && dogru(ob(ob(GAME, "truck"), "on"))) && es((say(SEC) % 5.0), 0.0))) {
wrap("kamyon", Fn f583@{ a_ -> 
d584@ for (e584 in yinele(ob(ob(GAME, "truck"), "items"))) {
var i: Any? = e584
if ((kiyas("<", ob(i, "have"), ob(i, "n")) && (say(ob(ob(GAME, "inventory"), ob(i, "k"))) > 0.0))) {
truckLoad(ob(i, "k"))
}
}
Yok })
}
if (es((say(SEC) % 9.0), 0.0)) {
var busy: Any? = Yok
busy = say(ob(cm(ob(GAME, "obstacles"), "filter", Fn f585@{ a_ -> 
var o: Any? = a_.al(0)
return@f585 ob(o, "end")
Yok }), "length"))
if (kiyas("<", busy, OBSTACLE_WORKERS)) {
var o: Any? = Yok
o = ob(cm(cm(ob(GAME, "obstacles"), "filter", Fn f586@{ a_ -> 
var o: Any? = a_.al(0)
return@f586 !dogru(ob(o, "end"))
Yok }), "sort", Fn f587@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f587 (say(ob(ob(OBSTACLES_DB, ob(a, "t")), "sn")) - say(ob(ob(OBSTACLES_DB, ob(b, "t")), "sn")))
Yok }), 0.0)
if (dogru(o)) {
var c: Any? = obstacleCost(o)
if ((say(free) > (say(c) * 3.0))) {
wrap("engel", Fn f588@{ a_ -> 
addMoney((-say(c)))
ata(o, "ms", digMs(o))
ata(o, "end", art(now, ob(o, "ms")))
ata(o, "paid", c)
Yok })
}
}
}
}
if (es((say(SEC) % 30.0), 0.0)) {
d589@ for (e589 in yinele(diz("golet", "kedievi", "kumes", "korkuluk", "sera"))) {
var t: Any? = e589
if ((((dogru(ob(ITEMS_DB, t)) && !dogru(countItem(t))) && !dogru(itemBlock(t))) && (say(free) > (say(itemCost(t)) * 1.6)))) {
wrap("esya", Fn f590@{ a_ -> 
return@f590 buyItem(t, nes("cx", 1.0, "cz", 1.0, "r", 0.0))
Yok })
mil(("EŞYA " + yaz(t)))
break@d589
}
}
var need: Any? = Yok
need = cm(heartReqs("defne"), "find", Fn f591@{ a_ -> 
var q: Any? = a_.al(0)
return@f591 ve(cm(Duzen("güzellik", ""), "test", ob(q, "t"))) { kiyas("<", ob(q, "v"), ob(q, "n")) }
Yok })
if ((dogru(need) && (say(free) > (12000.0 * 2.0)))) {
wrap("esya", Fn f592@{ a_ -> 
return@f592 buyItem("cesme", nes("cx", 1.0, "cz", 1.0, "r", 0.0))
Yok })
}
d593@ for (e593 in yinele(ACH_DB)) {
var a: Any? = e593
if (dogru(achReady(a))) {
wrap("basarim", Fn f594@{ a_ -> 
return@f594 claimAch(ob(a, "id"))
Yok })
}
}
d595@ for (e595 in anahtarlar(BORN)) {
var k: Any? = e595
if (dogru(needPick(k))) {
ata(ob(GAME, "pick"), k, ob(ob(BORN, k), 1.0))
}
}
d596@ for (e596 in yinele(cats())) {
var c: Any? = e596
if (((say(ob(ob(GAME, "inventory"), "balik")) > 0.0) && !dogru(isFed(c)))) {
ata(CT, "id", ob(c, "id"))
feedCat("balik")
} else {
if ((!dogru(isFed(c)) && (say(ob(GAME, "money")) > (say(foodCost("sut")) * 8.0)))) {
ata(CT, "id", ob(c, "id"))
feedCat("sut")
}
}
}
}
if ((es((say(SEC) % 60.0), 0.0) && (say(tillNow()) > 0.0))) {
wrap("kasa", Fn f597@{ a_ -> 
return@f597 tillTap(null)
Yok })
if ((say(tillCost()) < (say(free) * 0.3))) {
wrap("kasaUp", Fn f598@{ a_ -> 
return@f598 tillUp()
Yok })
}
}
if (((dogru(countItem("golet")) && es((say(SEC) % 55.0), 0.0)) && (rastgele() < (say(ATT) * 0.7)))) {
if ((say(baits()) > 0.0)) {
arttir(ob(GAME, "bait"), "n", -1.0, false)
var f: Any? = pickFish(rastgele())
landFish(f)
if (dogru(ob(f, "box"))) {
findLetter(7.0)
}
}
}
if (((((((say(SEC) % 300.0) < 200.0) && dogru(crewT)) && (say(ob(GAME, "areaLvl")) >= 3.0)) && (!es(seasonIdx(), 3.0))) && es((say(SEC) % 200.0), 0.0))) {
ata(ob(GAME, "stats"), "crows", art(ob(ob(GAME, "stats"), "crows"), 2.0))
}
mil(("SEVİYE " + yaz(ata(GAME, "areaLvl", enb(say(ob(GAME, "areaLvl")), say(farmLevelFor(ob(GAME, "xp"))))))))
ata(GAME, "introLvl", ob(GAME, "areaLvl"))
if (dogru(kindOpen("altin"))) {
mil("ALTIN ÇİLEK açıldı")
}
if (dogru(finaleReady())) {
mil("SON: şenlik hazır")
}
return Yok
}
val step1_f = Fn { a_ -> step1() }

fun keep(a0_: Any? = Yok): Any? {
var p: Any? = a0_
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f599@{ a_ -> 
var b: Any? = a_.al(0)
return@f599 es(ob(b, "product"), p)
Yok })
var o: Any? = Yok
o = cm(cm(ob(GAME, "orders"), "filter", Fn f600@{ a_ -> 
var o: Any? = a_.al(0)
return@f600 es(ob(o, "type"), p)
Yok }), "reduce", Fn f601@{ a_ -> 
var a: Any? = a_.al(0)
var o: Any? = a_.al(1)
return@f601 art(a, ob(o, "amount"))
Yok }, 0.0)
var n: Any? = art(o, 6.0)
var d: Any? = ob(ob(GAME, "producers"), ob(b, "id"))
if ((dogru(d) && (say(ob(d, "level")) < 10.0))) {
n = art(n, upDisc((say(ob(ob(b, "upgrade"), "itemAmt")) * say(ob(d, "level")))))
}
d602@ for (e602 in yinele(BUILDINGS_DB)) {
var c: Any? = e602
if (((!dogru(ob(ob(GAME, "producers"), ob(c, "id"))) && es(ob(c, "buildItem"), p)) && (say(ob(GAME, "xp")) > (say(ob(c, "xp")) * 0.4)))) {
n = art(n, ob(c, "buildAmt"))
}
var e: Any? = ob(ob(GAME, "producers"), ob(c, "id"))
if ((dogru(e) && dogru(ob(ob(c, "baseRecipe"), p)))) {
n = art(n, (say(getRecipeCost(ob(c, "id"), p)) * 6.0))
}
if (((dogru(e) && (say(ob(e, "level")) < 10.0)) && es(ob(ob(c, "upgrade"), "raw"), p))) {
n = art(n, upDisc((say(ob(ob(c, "upgrade"), "rawAmt")) * say(ob(e, "level")))))
}
}
return enk(say(art(n, (if ((dogru(ob(GAME, "visit")) && es(ob(ob(GAME, "visit"), "k"), p))) ob(ob(GAME, "visit"), "n") else 0.0))), 600.0)
}
val keep_f = Fn { a_ -> keep(a_.al(0)) }

fun strawKeep(): Any? {
return enk((say(ob(ob(GAME, "inventory"), "strawberry")) * 0.3), say(cm(cm(ob(GAME, "orders"), "filter", Fn f603@{ a_ -> 
var o: Any? = a_.al(0)
return@f603 es(ob(o, "type"), "strawberry")
Yok }), "reduce", Fn f604@{ a_ -> 
var a: Any? = a_.al(0)
var o: Any? = a_.al(1)
return@f604 art(a, ob(o, "amount"))
Yok }, 0.0)))
}
val strawKeep_f = Fn { a_ -> strawKeep() }

fun merchNeed(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = 0.0
d605@ for (e605 in yinele(BUILDINGS_DB)) {
var b: Any? = e605
var d: Any? = ob(ob(GAME, "producers"), ob(b, "id"))
if ((dogru(d) && dogru(ob(ob(b, "baseRecipe"), k)))) {
n = art(n, (say(getRecipeCost(ob(b, "id"), k)) * say(art(12.0, keep(ob(b, "product"))))))
}
}
return enk(say(n), 3000.0)
}
val merchNeed_f = Fn { a_ -> merchNeed(a_.al(0)) }

fun kindPick(a0_: Any? = Yok): Any? {
var i: Any? = a0_
d606@ for (e606 in yinele(diz("altin", "beyaz", "dag"))) {
var k: Any? = e606
if (!dogru(kindOpen(k))) {
continue@d606
}
var need: Any? = (if (es(k, "altin")) (14.0 - say(veya(ob(ob(GAME, "inventory"), "altin")) { 0.0 })) else 4.0)
var grow: Any? = Yok
grow = say(ob(cm(ob(GAME, "farm"), "filter", Fn f607@{ a_ -> 
var q: Any? = a_.al(0)
return@f607 (es(ob(q, "state"), 3.0) && es(ob(q, "kind"), k))
Yok }), "length"))
if ((kiyas("<", art(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, grow), art(need, (if (es(k, "altin")) 0.0 else 0.0))) && kiyas("<", grow, need))) {
var c: Any? = yuvarla((say(getSeedCost(1.0)) * say(ob(ob(KINDS, k), "tohum"))))
if ((say(ob(ob(GAME, "seeds"), k)) <= 0.0)) {
if ((say(ob(GAME, "money")) < (say(c) * 3.0))) {
continue@d606
}
wrap("tohum", Fn f608@{ a_ -> 
return@f608 addMoney((-say(c)))
Yok })
ata(ob(GAME, "seeds"), k, art(veya(ob(ob(GAME, "seeds"), k)) { 0.0 }, 1.0))
}
arttir(ob(GAME, "seeds"), k, -1.0, false)
plantSeed(i, k)
return true
}
}
return false
}
val kindPick_f = Fn { a_ -> kindPick(a_.al(0)) }

fun report(): Any? {
return ((((((((((((((((((((((((((((((((((((((((((((("İŞLER " + yaz(ob(ob(GAME, "jobs"), "done"))) + " ") + yaz(genel("JSON.stringify", JS))) + " SANDIK ") + yaz(genel("JSON.stringify", BX))) + " TOHUM ") + yaz(ob(ob(GAME, "inventory"), "seed"))) + " AĞAÇ ") + yaz(genel("JSON.stringify", ob(GAME, "sk")))) + "\n") + yaz(T())) + " seviye ") + yaz(ob(GAME, "areaLvl"))) + " rütbe ") + yaz(ob(GAME, "rank"))) + " altın ") + yaz(fmtN(ob(GAME, "money")))) + " xp ") + yaz(fmtN(ob(GAME, "xp")))) + " arazi ") + yaz(ob(GAME, "totalCells"))) + " kalp ") + yaz(genel("JSON.stringify", ob(GAME, "hearts")))) + "\nTESİS ") + yaz(genel("JSON.stringify", genel("Object.fromEntries", cm(genel("Object.entries", ob(GAME, "producers")), "map", Fn f609@{ a_ -> 
val p610: Any? = a_.al(0)
var k: Any? = sira(p610, 0)
var d: Any? = sira(p610, 1)
return@f609 diz(k, ob(d, "level"))
Yok }))))) + "\nGELİR ") + yaz(genel("JSON.stringify", genel("Object.fromEntries", cm(genel("Object.entries", INC), "map", Fn f611@{ a_ -> 
val p612: Any? = a_.al(0)
var k: Any? = sira(p612, 0)
var v: Any? = sira(p612, 1)
return@f611 diz(k, yuvarla(say(v)))
Yok }))))) + "\nXP ") + yaz(genel("JSON.stringify", XS))) + "\nGİDER ") + yaz(genel("JSON.stringify", genel("Object.fromEntries", cm(genel("Object.entries", SP), "map", Fn f613@{ a_ -> 
val p614: Any? = a_.al(0)
var k: Any? = sira(p614, 0)
var v: Any? = sira(p614, 1)
return@f613 diz(k, yuvarla(say(v)))
Yok }))))) + "\nŞART ") + yaz(cm(cm(genel("Object.keys", FRIENDS_DB), "map", Fn f615@{ a_ -> 
var k: Any? = a_.al(0)
return@f615 ((yaz(k) + ":") + yaz(cm(cm(heartReqs(k), "filter", Fn f616@{ a_ -> 
var q: Any? = a_.al(0)
return@f616 kiyas("<", ob(q, "v"), ob(q, "n"))
Yok }), "map", Fn f617@{ a_ -> 
var q: Any? = a_.al(0)
return@f617 ((((yaz(ob(q, "t")) + " ") + yaz(ob(q, "v"))) + "/") + yaz(ob(q, "n")))
Yok })))
Yok }), "join", " | "))) + "\nSTOK ") + yaz(genel("JSON.stringify", ob(GAME, "inventory")))) + "\nİŞ ") + yaz(genel("JSON.stringify", ob(GAME, "work")))) + "\nMEKTUP ") + yaz(say(ob(ob(ob(GAME, "book"), "letters"), "length")))) + " harita ") + yaz(ob(ob(GAME, "book"), "map"))) + " engel ") + yaz(ob(ob(GAME, "stats"), "obstacles"))) + " balık ") + yaz(ob(ob(GAME, "stats"), "fish")))
}
val report_f = Fn { a_ -> report() }

fun ekKur() {
KC = nes()
SOLD = nes()
MADE = nes()
OPT = (-1.0)
JS = nes()
BX = nes()
ATT = 0.75
SEC = 0.0
MIL = nes()
LOG = diz()
budget = 0.0
crewT = nes("ekici", 0.0, "toplayici", 0.0, "temizlikci", 0.0)
INC = nes("siparis", 0.0, "gorev", 0.0, "temizlik", 0.0, "ziyaret", 0.0, "kamyon", 0.0, "basarim", 0.0, "diger", 0.0)
SP = nes()
src = "diger"
lastM = 0.0
XS = nes()
}
