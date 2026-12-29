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
} catch (h989: Exception) {
val e: Any? = hata(h989)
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
d990@ for (e990 in anahtarlar(HELPERS_DB)) {
var t: Any? = e990
if (!dogru(helperOn(t))) {
continue@d990
}
var L: Any? = ob(ob(GAME, "helpers"), t)
var fast: Any? = art((1.0 + (0.1 * say(getSkillLevel("crew_speed")))), eff(t, "hizli"))
ata(crewT, t, art(ob(crewT, t), (say(fast) / (enb(0.35, (1.15 - (say(L) * 0.16))) + (2.6 / (3.0 + (say(L) * 1.1)))))))
d991@ while ((say(ob(crewT, t)) >= 1.0)) {
var i: Any? = Yok
i = cm(ob(GAME, "farm"), "findIndex", Fn f992@{ a_ -> 
var q: Any? = a_.al(0)
return@f992 (if (es(t, "ekici")) (es(ob(q, "state"), 2.0) && ((say(ob(ob(GAME, "inventory"), "seed")) > 0.0) || (say(ob(GAME, "money")) >= (say(getSeedCost(1.0)) * 5.0)))) else (if (es(t, "toplayici")) es(ob(q, "state"), 4.0) else es(ob(q, "state"), 1.0)))
Yok })
if ((say(i) < 0.0)) {
ata(crewT, t, 0.0)
break@d991
}
arttir(crewT, t, -1.0, false)
wrap((if (es(t, "temizlikci")) "temizlik" else "yardimci"), Fn f993@{ a_ -> 
return@f993 helperDo(t, i, true)
Yok })
}
}
return Yok
}
val crewStep_f = Fn { a_ -> crewStep() }

fun reserve(): Any? {
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f994@{ a_ -> 
var b: Any? = a_.al(0)
return@f994 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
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
d995@ for (e995 in yinele(ob(GAME, "items"))) {
var it: Any? = e995
if (es(ob(it, "t"), "kumes")) {

}
}
budget = enk(6.0, say(art(budget, (3.0 * say(ATT)))))
var now: Any? = simdi()
run {
var i: Any? = 0.0
d996@ while (((say(i) < say(ob(ob(GAME, "farm"), "length"))) && (say(budget) >= 1.0))) {
run gd996@{
val i_d996: Any? = i
var q: Any? = ob(ob(GAME, "farm"), i_d996)
if (((es(ob(q, "state"), 2.0) && (say(budget) >= 1.0)) && dogru(kindPick(i_d996)))) {
budget = say(budget) + -1.0
return@gd996
}
if ((es(ob(q, "state"), 4.0) && !(dogru(helperOn("toplayici")) && (say(ob(ob(GAME, "helpers"), "toplayici")) >= 3.0)))) {
wrap("hasat", Fn f997@{ a_ -> 
return@f997 handleCellClick(i_d996, EL)
Yok })
budget = say(budget) + -1.0
} else {
if ((es(ob(q, "state"), 2.0) && !((dogru(helperOn("ekici")) && (say(ob(ob(GAME, "helpers"), "ekici")) >= 3.0)) && (say(ob(ob(GAME, "inventory"), "seed")) > 0.0)))) {
if (dogru(kindPick(i_d996))) {
budget = say(budget) + -1.0
return@gd996
}
if (((say(ob(ob(GAME, "inventory"), "seed")) > 0.0) || kiyas(">", ob(GAME, "money"), getSeedCost(1.0)))) {
wrap("tohum", Fn f998@{ a_ -> 
return@f998 handleCellClick(i_d996, EL)
Yok })
budget = say(budget) + -1.0
}
} else {
if ((es(ob(q, "state"), 1.0) && !(dogru(helperOn("temizlikci")) && (say(ob(ob(GAME, "helpers"), "temizlikci")) >= 2.0)))) {
if (((say(ob(ob(GAME, "inventory"), "tool")) < 1.0) && (say(ob(GAME, "money")) > 60.0))) {
wrap("alet", Fn f999@{ a_ -> 
addMoney((-say(ob(COSTS, "TOOL"))))
arttir(ob(GAME, "inventory"), "tool", 1.0, false)
Yok })
}
wrap("temizlik", Fn f1000@{ a_ -> 
return@f1000 handleCellClick(i_d996, EL)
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
d1001@ while ((say(ob(ob(S, "s"), "length")) < say(n))) {
cm(ob(S, "s"), "push", nes("k", "", "n", 0.0, "p", 1.0, "a", 0.0))
}
var nb: Any? = Yok
nb = cm(BUILDINGS_DB, "find", Fn f1002@{ a_ -> 
var b: Any? = a_.al(0)
return@f1002 !dogru(ob(ob(GAME, "producers"), ob(b, "id")))
Yok })
var res: Any? = Yok
res = Fn f1003@{ a_ -> 
var k: Any? = a_.al(0)
return@f1003 (if ((((dogru(nb) && es(ob(nb, "buildItem"), k)) && (say(ob(GAME, "money")) > (say(ob(nb, "cost")) * 0.4))) && (say(ob(GAME, "xp")) > (say(ob(nb, "xp")) * 0.7)))) ob(nb, "buildAmt") else 0.0)
Yok }
if (es((say(SEC) % 120.0), 0.0)) {
var want: Any? = Yok
want = cm(cm(cm(sellable(), "filter", Fn f1004@{ a_ -> 
var k: Any? = a_.al(0)
return@f1004 (!dogru(ob(KINDS, k)) && (kiyas(">", art(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, ob(veya(cm(ob(S, "s"), "find", Fn f1006@{ a_ -> 
var s: Any? = a_.al(0)
return@f1006 es(ob(s, "k"), k)
Yok })) { nes("n", 0.0) }, "n")), art(cal(res, k), 3.0))))
Yok }), "sort", Fn f1007@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f1007 ((say(unitPrice(b)) / say(unitMs(b))) - (say(unitPrice(a)) / say(unitMs(a))))
Yok }), "slice", 0.0, n)
cm(cm(ob(S, "s"), "slice", 0.0, n), "forEach", Fn f1008@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if ((!dogru(ob(s, "k")) || ((say(ob(s, "n")) < 1.0) && !dogru(cm(want, "includes", ob(s, "k")))))) {
var w: Any? = Yok
w = cm(want, "find", Fn f1009@{ a_ -> 
var k: Any? = a_.al(0)
return@f1009 !dogru(cm(ob(S, "s"), "some", Fn f1010@{ a_ -> 
var q: Any? = a_.al(0)
return@f1010 es(ob(q, "k"), k)
Yok }))
Yok })
if (dogru(w)) {
ata(SV, "pick", i)
shelfSet(w)
}
}
Yok })
}
cm(cm(ob(S, "s"), "slice", 0.0, n), "forEach", Fn f1011@{ a_ -> 
var s: Any? = a_.al(0)
var i: Any? = a_.al(1)
if (!dogru(ob(s, "k"))) {
return@f1011 Yok
}
var h: Any? = freeOf(ob(s, "k"))
ata(s, "p", (if ((es(ob(s, "k"), hotNow()) || kiyas("<", art(ob(s, "n"), h), shelfCap(ob(s, "k"))))) 2.0 else (if ((say(h) > (say(shelfCap(ob(s, "k"))) * 2.0))) 0.0 else 1.0)))
if ((((say(h) - say(cal(res, ob(s, "k")))) > (if (es(ob(s, "k"), "strawberry")) 300.0 else 3.0)) && (say(ob(s, "n")) < (say(shelfCap(ob(s, "k"))) * 0.6)))) {
shelfFill(i, 1000000000.0)
}
Yok })
if (((!dogru(ob(S, "auto")) && (say(ob(GAME, "money")) > (say(AUTO_COST) * 4.0))) && (say(ob(GAME, "areaLvl")) >= 3.0))) {
wrap("tezgahtar", Fn f1012@{ a_ -> 
return@f1012 hireSeller()
Yok })
}
}
if ((dogru(jobsOn()) && es((say(SEC) % 4.0), 0.0))) {
run {
var i: Any? = 0.0
d1013@ while ((say(i) < 3.0)) {
run gd1013@{
val i_d1013: Any? = i
var j: Any? = ob(ob(ob(GAME, "jobs"), "L"), i_d1013)
if (!dogru(j)) {
return@gd1013
}
if ((dogru(jobDone(j)) && (dogru(ob(j, "sup")) || dogru(ob(j, "ok"))))) {
wrap("gorev", Fn f1014@{ a_ -> 
return@f1014 claimJob(i_d1013, null)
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
if (((say(SEC) - say(ob(j, "at"))) > say(ob(diz(300.0, 600.0, 1500.0), i_d1013)))) {
wrap("gorev", Fn f1015@{ a_ -> 
return@f1015 skipJob(i_d1013)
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
ata(G_document, "querySelector", Fn f1016@{ a_ -> 
return@f1016 nes("click", Fn f1017@{ a_ -> Yok })
Yok })
try {
wrap("sandik", Fn f1018@{ a_ -> 
return@f1018 takeBox(k)
Yok })
} finally {
ata(G_document, "querySelector", o)
}
}
}
}
if ((dogru(ob(GAME, "activeQuest")) && kiyas(">=", ob(ob(GAME, "activeQuest"), "current"), ob(ob(GAME, "activeQuest"), "target")))) {
updateQuestUI()
wrap("gorev", Fn f1019@{ a_ -> 
return@f1019 claimQuestReward()
Yok })
} else {
if (es((say(SEC) % 5.0), 0.0)) {
updateQuestUI()
}
}
var res: Any? = reserve()
var free: Any? = (say(ob(GAME, "money")) - (say(res) * (if ((say(ob(GAME, "money")) > (say(res) * 0.35))) 1.0 else 0.0)))
if (dogru(rankUpReady())) {
wrap("rutbe", Fn f1020@{ a_ -> 
var r: Any? = ob(GAME, "rank")
buyRank()
Yok })
if (dogru(ob(GAME, "rank"))) {
mil(("RÜTBE " + yaz(ob(ob(RANKS_DB, ob(GAME, "rank")), "name"))))
}
}
d1021@ for (e1021 in yinele(BUILDINGS_DB)) {
var b: Any? = e1021
if (!dogru(ob(ob(GAME, "producers"), ob(b, "id")))) {
if ((((kiyas(">=", ob(GAME, "rank"), ob(b, "rank")) && kiyas(">=", ob(GAME, "money"), ob(b, "cost"))) && kiyas(">=", ob(GAME, "xp"), ob(b, "xp"))) && (!dogru(ob(b, "buildItem")) || kiyas(">=", ob(ob(GAME, "inventory"), ob(b, "buildItem")), ob(b, "buildAmt"))))) {
wrap("tesis", Fn f1022@{ a_ -> 
return@f1022 buildBuilding(ob(b, "id"), nes("cx", 1.0, "cz", 1.0, "r", 0.0))
Yok })
mil(("TESİS " + yaz(ob(b, "name"))))
}
break@d1021
}
}
if ((kiyas("<", ob(GAME, "totalCells"), getMaxLand()) && (say(free) > (say(landCost) * 1.3)))) {
wrap("arazi", Fn f1023@{ a_ -> 
var n: Any? = say(ob(ob(GAME, "farm"), "length"))
addMoney((-say(landCost)))
landCost = kotlin.math.floor((say(landCost) * 1.08))
arttir(GAME, "totalCells", 1.0, false)
cm(ob(GAME, "farm"), "push", nes("state", 1.0, "timestamp", now, "hazard", "weed", "cx", 1.0, "cz", 1.0))
Yok })
}
var own: Any? = Yok
own = cm(BUILDINGS_DB, "filter", Fn f1024@{ a_ -> 
var b: Any? = a_.al(0)
return@f1024 ob(ob(GAME, "producers"), ob(b, "id"))
Yok })
var nw: Any? = ob(own, (say(ob(own, "length")) - 1.0))
var hold: Any? = ve(ve(ve(nw) { (say(ob(own, "length")) > 1.0) }) { kiyas("<", ob(ob(GAME, "inventory"), ob(nw, "product")), keep(ob(nw, "product"))) }) { (say(ob(ob(GAME, "inventory"), "strawberry")) < ((say(getRecipeCost(ob(nw, "id"), "strawberry")) * 6.0) + 60.0)) }
d1025@ for (e1025 in anahtarlar(ob(GAME, "producers"))) {
var id: Any? = e1025
var d: Any? = ob(ob(GAME, "producers"), id)
var b: Any? = Yok
b = cm(BUILDINGS_DB, "find", Fn f1026@{ a_ -> 
var x: Any? = a_.al(0)
return@f1026 es(ob(x, "id"), id)
Yok })
if (dogru(ob(d, "upgrading"))) {
continue@d1025
}
var want: Any? = keep(ob(b, "product"))
if (((dogru(hold) && (!es(id, ob(nw, "id")))) && (say(ob(ob(GAME, "inventory"), ob(b, "product"))) >= enk(say(want), 12.0)))) {
if (dogru(ob(d, "auto"))) {
ata(d, "auto", false)
}
continue@d1025
}
var upOK: Any? = ((((say(ob(d, "level")) < 10.0) && (say(free) > (say(upDisc(upMoney(b, ob(d, "level")))) * 1.2))) && kiyas(">=", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "item")), upDisc((say(ob(ob(b, "upgrade"), "itemAmt")) * say(ob(d, "level")))))) && kiyas(">=", ob(ob(GAME, "inventory"), ob(ob(b, "upgrade"), "raw")), upDisc((say(ob(ob(b, "upgrade"), "rawAmt")) * say(ob(d, "level"))))))
if (((((!dogru(upOK) && !dogru(ob(d, "auto"))) && (say(ob(d, "produceEnd")) <= 0.0)) && kiyas("<", ob(d, "storage"), ob(d, "maxStorage"))) && kiyas("<", art(ob(ob(GAME, "inventory"), ob(b, "product")), ob(d, "storage")), want))) {
var ok: Any? = Yok
ok = cm(genel("Object.keys", ob(b, "baseRecipe")), "every", Fn f1027@{ a_ -> 
var k: Any? = a_.al(0)
return@f1027 kiyas(">=", ob(ob(GAME, "inventory"), k), art(getRecipeCost(id, k), (if (es(k, "strawberry")) strawKeep() else 0.0)))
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
wrap("yukseltme", Fn f1028@{ a_ -> 
return@f1028 startUpgrade(id, "level")
Yok })
}
} else {
if ((false && (say(free) > ((200.0 + (kotlin.math.floor((say(ob(d, "maxStorage")) / 5.0)) * 100.0)) * 3.0)))) {
if ((say(ob(d, "produceEnd")) <= 0.0)) {
wrap("yukseltme", Fn f1029@{ a_ -> 
return@f1029 startUpgrade(id, "storage")
Yok })
}
}
}
d1030@ for (e1030 in yinele(diz("t", "p"))) {
var r: Any? = e1030
if ((((dogru(ob(d, "staff")) && !dogru(ob(ob(d, "staff"), r))) && !dogru(staffLock(id, r))) && (say(free) > (say(ob(ob(ob(STAFF, id), r), "cost")) * 1.2)))) {
wrap("eleman", Fn f1031@{ a_ -> 
return@f1031 hireStaff(id, r)
Yok })
mil(("ELEMAN " + yaz(ob(ob(ob(STAFF, id), r), "name"))))
}
}
}
if (es((say(SEC) % 11.0), 0.0)) {
d1032@ for (e1032 in anahtarlar(HELPERS_DB)) {
var t: Any? = e1032
var c: Any? = helperCost(t)
if (((kiyas(">=", ob(GAME, "areaLvl"), HELPER_LEVEL) && (bit("|", say(ob(ob(GAME, "helpers"), t)), 0.0) < say(HELPER_MAX))) && (say(free) > (say(c) * 1.4)))) {
wrap("yardimci", Fn f1033@{ a_ -> 
return@f1033 hireHelper(t)
Yok })
mil(((("YARDIMCI " + yaz(t)) + " ") + yaz(ob(ob(GAME, "helpers"), t))))
break@d1032
}
}
}
if (es((say(SEC) % 13.0), 0.0)) {
var n: Any? = Yok
n = ob(cm(cm(SK12, "filter", Fn f1034@{ a_ -> 
var n: Any? = a_.al(0)
return@f1034 es(skState(n), "can")
Yok }), "sort", Fn f1035@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f1035 (say(ob(a, "cost")) - say(ob(b, "cost")))
Yok }), 0.0)
if ((dogru(n) && (say(free) > (say(ob(n, "cost")) * 1.6)))) {
wrap("beceri", Fn f1036@{ a_ -> 
return@f1036 learnSkill(ob(n, "id"), (if ((say(OPT) < 0.0)) say((rastgele() < 0.5)) else OPT))
Yok })
mil(("BECERİ " + yaz(say(ob(cm(SK12, "filter", skHas_f), "length")))))
}
}
if (((es((say(SEC) % 10.0), 0.0) && dogru(seferOpen())) && es(turu(seferInit_f), "function"))) {
wrap("sefer", Fn f1037@{ a_ -> 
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
if ((dogru(cm(genel("Object.keys", ob(C, "g")), "every", Fn f1038@{ a_ -> 
var q: Any? = a_.al(0)
return@f1038 !dogru(nextGood(q))
Yok })) && dogru(cm(genel("Object.keys", ob(C, "g")), "some", Fn f1039@{ a_ -> 
var q: Any? = a_.al(0)
return@f1039 ((say(ldLeft(k, q)) > 0.0) && (say(ob(ob(GAME, "inventory"), q)) > 0.0))
Yok })))) {
seferLoad(EL)
}
if (((say(free) > (say(seferCost(k)) * 1.2)) && dogru(cm(genel("Object.keys", ob(C, "g")), "every", Fn f1040@{ a_ -> 
var q: Any? = a_.al(0)
return@f1040 (say(ldLeft(k, q)) <= 0.0)
Yok })))) {
seferGo()
}
}
Yok })
}
if (es((say(SEC) % 30.0), 0.0)) {
wrap("boya", Fn f1041@{ a_ -> 
d1042@ for (e1042 in anahtarlar(PAINTS)) {
var k: Any? = e1042
if ((!dogru(ob(ob(ob(GAME, "paint"), "own"), k)) && (say(free) > (say(ob(ob(PAINTS, k), "c")) * 6.0)))) {
ata(PT, "part", "ev")
paintUse(k)
break@d1042
}
}
Yok })
}
if (es((say(SEC) % 6.0), 0.0)) {
wrap("mutfak", Fn f1043@{ a_ -> 
if (!dogru(countItem("mutfak"))) {
if ((!dogru(itemBlock("mutfak")) && (say(free) > (say(itemCost("mutfak")) * 2.0)))) {
buyItem("mutfak", nes("cx", 1.0, "cz", 1.0, "r", 0.0))
mil("MUTFAK")
}
return@f1043 Yok
}
var C: Any? = ob(GAME, "chef")
run {
var i: Any? = (say(ob(ob(C, "p"), "length")) - 1.0)
d1044@ while ((say(i) >= 0.0)) {
if (dogru(potReady(ob(ob(C, "p"), i)))) {
potTake(i, EL)
}
i = say(i) + -1.0
}
}
var L: Any? = Yok
L = cm(cm(genel("Object.keys", DISH), "filter", Fn f1045@{ a_ -> 
var k: Any? = a_.al(0)
return@f1045 ve(ob(ob(C, "known"), k)) { cm(genel("Object.keys", ob(ob(DISH, k), "ing")), "every", Fn f1046@{ a_ -> 
var q: Any? = a_.al(0)
return@f1046 kiyas(">=", ob(ob(GAME, "inventory"), q), art(art(ob(ob(ob(DISH, k), "ing"), q), needOf(q)), (if (dogru(ob(KINDS, q))) (if (es(q, "altin")) 10.0 else 2.0) else 4.0)))
Yok }) }
Yok }), "sort", Fn f1047@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f1047 ((say(itemValue(b)) / say(ob(ob(DISH, b), "sn"))) - (say(itemValue(a)) / say(ob(ob(DISH, a), "sn"))))
Yok })
if ((dogru(say(ob(L, "length"))) && (say(ob(ob(C, "p"), "length")) < say(ob(C, "pots"))))) {
ata(CK, "g", nes("k", ob(L, 0.0), "z", 0.5, "w", 0.075, "x", (if ((rastgele() < 0.5)) 0.5 else 0.4)))
cookStop()
ata(CK, "g", null)
ata(KC, ob(L, 0.0), art(veya(ob(KC, ob(L, 0.0))) { 0.0 }, 1.0))
}
d1048@ for (e1048 in anahtarlar(DISH)) {
var k: Any? = e1048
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
d1049@ for (e1049 in yinele(veya(ob(GAME, "activeMerchantItems")) { diz() })) {
var it: Any? = e1049
var need: Any? = merchNeed(ob(it, "id"))
if (kiyas("<", ob(ob(GAME, "inventory"), ob(it, "id")), need)) {
var q: Any? = enk((say(need) - say(ob(ob(GAME, "inventory"), ob(it, "id")))), kotlin.math.floor(((say(ob(GAME, "money")) * 0.35) / say(ob(it, "unitPrice")))))
if ((say(q) > 0.0)) {
wrap("tuccar", Fn f1050@{ a_ -> 
return@f1050 buyMerchItem(ob(it, "id"), (say(ob(it, "unitPrice")) * say(q)), q)
Yok })
}
}
}
}
var v: Any? = ob(GAME, "visit")
if ((((dogru(v) && dogru(ob(v, "who"))) && kiyas(">=", ob(ob(GAME, "inventory"), ob(v, "k")), ob(v, "n"))) && es((say(SEC) % 4.0), 0.0))) {
wrap("ziyaret", Fn f1051@{ a_ -> 
var h: Any? = heartSum()
giveVisit()
if (kiyas(">", heartSum(), h)) {
mil(("KALP " + yaz(heartSum())))
}
Yok })
}
if (((dogru(ob(GAME, "truck")) && dogru(ob(ob(GAME, "truck"), "on"))) && es((say(SEC) % 5.0), 0.0))) {
wrap("kamyon", Fn f1052@{ a_ -> 
d1053@ for (e1053 in yinele(ob(ob(GAME, "truck"), "items"))) {
var i: Any? = e1053
if ((kiyas("<", ob(i, "have"), ob(i, "n")) && (say(ob(ob(GAME, "inventory"), ob(i, "k"))) > 0.0))) {
truckLoad(ob(i, "k"))
}
}
Yok })
}
if (es((say(SEC) % 9.0), 0.0)) {
var busy: Any? = Yok
busy = say(ob(cm(ob(GAME, "obstacles"), "filter", Fn f1054@{ a_ -> 
var o: Any? = a_.al(0)
return@f1054 ob(o, "end")
Yok }), "length"))
if (kiyas("<", busy, OBSTACLE_WORKERS)) {
var o: Any? = Yok
o = ob(cm(cm(ob(GAME, "obstacles"), "filter", Fn f1055@{ a_ -> 
var o: Any? = a_.al(0)
return@f1055 !dogru(ob(o, "end"))
Yok }), "sort", Fn f1056@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f1056 (say(ob(ob(OBSTACLES_DB, ob(a, "t")), "sn")) - say(ob(ob(OBSTACLES_DB, ob(b, "t")), "sn")))
Yok }), 0.0)
if (dogru(o)) {
var c: Any? = obstacleCost(o)
if ((say(free) > (say(c) * 3.0))) {
wrap("engel", Fn f1057@{ a_ -> 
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
d1058@ for (e1058 in yinele(diz("golet", "kedievi", "kumes", "korkuluk", "sera"))) {
var t: Any? = e1058
if ((((dogru(ob(ITEMS_DB, t)) && !dogru(countItem(t))) && !dogru(itemBlock(t))) && (say(free) > (say(itemCost(t)) * 1.6)))) {
wrap("esya", Fn f1059@{ a_ -> 
return@f1059 buyItem(t, nes("cx", 1.0, "cz", 1.0, "r", 0.0))
Yok })
mil(("EŞYA " + yaz(t)))
break@d1058
}
}
var need: Any? = Yok
need = cm(heartReqs("defne"), "find", Fn f1060@{ a_ -> 
var q: Any? = a_.al(0)
return@f1060 ve(cm(Duzen("güzellik", ""), "test", ob(q, "t"))) { kiyas("<", ob(q, "v"), ob(q, "n")) }
Yok })
if ((dogru(need) && (say(free) > (12000.0 * 2.0)))) {
wrap("esya", Fn f1061@{ a_ -> 
return@f1061 buyItem("cesme", nes("cx", 1.0, "cz", 1.0, "r", 0.0))
Yok })
}
d1062@ for (e1062 in yinele(ACH_DB)) {
var a: Any? = e1062
if (dogru(achReady(a))) {
wrap("basarim", Fn f1063@{ a_ -> 
return@f1063 claimAch(ob(a, "id"))
Yok })
}
}
d1064@ for (e1064 in anahtarlar(BORN)) {
var k: Any? = e1064
if (dogru(needPick(k))) {
ata(ob(GAME, "pick"), k, ob(ob(BORN, k), 1.0))
}
}
d1065@ for (e1065 in yinele(cats())) {
var c: Any? = e1065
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
wrap("kasa", Fn f1066@{ a_ -> 
return@f1066 tillTap(null)
Yok })
if ((say(tillCost()) < (say(free) * 0.3))) {
wrap("kasaUp", Fn f1067@{ a_ -> 
return@f1067 tillUp()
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
b = cm(BUILDINGS_DB, "find", Fn f1068@{ a_ -> 
var b: Any? = a_.al(0)
return@f1068 es(ob(b, "product"), p)
Yok })
var o: Any? = Yok
o = cm(cm(ob(GAME, "orders"), "filter", Fn f1069@{ a_ -> 
var o: Any? = a_.al(0)
return@f1069 es(ob(o, "type"), p)
Yok }), "reduce", Fn f1070@{ a_ -> 
var a: Any? = a_.al(0)
var o: Any? = a_.al(1)
return@f1070 art(a, ob(o, "amount"))
Yok }, 0.0)
var n: Any? = art(o, 6.0)
var d: Any? = ob(ob(GAME, "producers"), ob(b, "id"))
if ((dogru(d) && (say(ob(d, "level")) < 10.0))) {
n = art(n, upDisc((say(ob(ob(b, "upgrade"), "itemAmt")) * say(ob(d, "level")))))
}
d1071@ for (e1071 in yinele(BUILDINGS_DB)) {
var c: Any? = e1071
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
return enk((say(ob(ob(GAME, "inventory"), "strawberry")) * 0.3), say(cm(cm(ob(GAME, "orders"), "filter", Fn f1072@{ a_ -> 
var o: Any? = a_.al(0)
return@f1072 es(ob(o, "type"), "strawberry")
Yok }), "reduce", Fn f1073@{ a_ -> 
var a: Any? = a_.al(0)
var o: Any? = a_.al(1)
return@f1073 art(a, ob(o, "amount"))
Yok }, 0.0)))
}
val strawKeep_f = Fn { a_ -> strawKeep() }

fun merchNeed(a0_: Any? = Yok): Any? {
var k: Any? = a0_
var n: Any? = 0.0
d1074@ for (e1074 in yinele(BUILDINGS_DB)) {
var b: Any? = e1074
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
d1075@ for (e1075 in yinele(diz("altin", "beyaz", "dag"))) {
var k: Any? = e1075
if (!dogru(kindOpen(k))) {
continue@d1075
}
var need: Any? = (if (es(k, "altin")) (14.0 - say(veya(ob(ob(GAME, "inventory"), "altin")) { 0.0 })) else 4.0)
var grow: Any? = Yok
grow = say(ob(cm(ob(GAME, "farm"), "filter", Fn f1076@{ a_ -> 
var q: Any? = a_.al(0)
return@f1076 (es(ob(q, "state"), 3.0) && es(ob(q, "kind"), k))
Yok }), "length"))
if ((kiyas("<", art(veya(ob(ob(GAME, "inventory"), k)) { 0.0 }, grow), art(need, (if (es(k, "altin")) 0.0 else 0.0))) && kiyas("<", grow, need))) {
var c: Any? = yuvarla((say(getSeedCost(1.0)) * say(ob(ob(KINDS, k), "tohum"))))
if ((say(ob(ob(GAME, "seeds"), k)) <= 0.0)) {
if ((say(ob(GAME, "money")) < (say(c) * 3.0))) {
continue@d1075
}
wrap("tohum", Fn f1077@{ a_ -> 
return@f1077 addMoney((-say(c)))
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
return ((((((((((((((((((((((((((((((((((((((((((((("İŞLER " + yaz(ob(ob(GAME, "jobs"), "done"))) + " ") + yaz(genel("JSON.stringify", JS))) + " SANDIK ") + yaz(genel("JSON.stringify", BX))) + " TOHUM ") + yaz(ob(ob(GAME, "inventory"), "seed"))) + " AĞAÇ ") + yaz(genel("JSON.stringify", ob(GAME, "sk")))) + "\n") + yaz(T())) + " seviye ") + yaz(ob(GAME, "areaLvl"))) + " rütbe ") + yaz(ob(GAME, "rank"))) + " altın ") + yaz(fmtN(ob(GAME, "money")))) + " xp ") + yaz(fmtN(ob(GAME, "xp")))) + " arazi ") + yaz(ob(GAME, "totalCells"))) + " kalp ") + yaz(genel("JSON.stringify", ob(GAME, "hearts")))) + "\nTESİS ") + yaz(genel("JSON.stringify", genel("Object.fromEntries", cm(genel("Object.entries", ob(GAME, "producers")), "map", Fn f1078@{ a_ -> 
val p1079: Any? = a_.al(0)
var k: Any? = sira(p1079, 0)
var d: Any? = sira(p1079, 1)
return@f1078 diz(k, ob(d, "level"))
Yok }))))) + "\nGELİR ") + yaz(genel("JSON.stringify", genel("Object.fromEntries", cm(genel("Object.entries", INC), "map", Fn f1080@{ a_ -> 
val p1081: Any? = a_.al(0)
var k: Any? = sira(p1081, 0)
var v: Any? = sira(p1081, 1)
return@f1080 diz(k, yuvarla(say(v)))
Yok }))))) + "\nXP ") + yaz(genel("JSON.stringify", XS))) + "\nGİDER ") + yaz(genel("JSON.stringify", genel("Object.fromEntries", cm(genel("Object.entries", SP), "map", Fn f1082@{ a_ -> 
val p1083: Any? = a_.al(0)
var k: Any? = sira(p1083, 0)
var v: Any? = sira(p1083, 1)
return@f1082 diz(k, yuvarla(say(v)))
Yok }))))) + "\nŞART ") + yaz(cm(cm(genel("Object.keys", FRIENDS_DB), "map", Fn f1084@{ a_ -> 
var k: Any? = a_.al(0)
return@f1084 ((yaz(k) + ":") + yaz(cm(cm(heartReqs(k), "filter", Fn f1085@{ a_ -> 
var q: Any? = a_.al(0)
return@f1085 kiyas("<", ob(q, "v"), ob(q, "n"))
Yok }), "map", Fn f1086@{ a_ -> 
var q: Any? = a_.al(0)
return@f1086 ((((yaz(ob(q, "t")) + " ") + yaz(ob(q, "v"))) + "/") + yaz(ob(q, "n")))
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
