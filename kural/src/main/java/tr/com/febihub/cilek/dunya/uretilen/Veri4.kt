// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

internal fun veri4() {
protos = nes()
actors = diz()
actProto = nes()
crew = nes()
wants = nes("ekici", Fn f541@{ a_ -> 
var t: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f541 ve(ve(es(ob(t, "state"), 2.0)) { veya(((say(ob(ob(GAME, "inventory"), "seed")) > 0.0) || (say(ob(GAME, "money")) >= (say(getSeedCost(1.0)) * 5.0)))) { ve(ob(GAME, "plantType")) { (say(ob(ob(GAME, "seeds"), ob(GAME, "plantType"))) > 0.0) } } }) { !dogru(cm(cleaning, "has", i)) }
Yok }, "toplayici", Fn f542@{ a_ -> 
var t: Any? = a_.al(0)
return@f542 (es(ob(t, "state"), 4.0) && !dogru(jobRace()))
Yok }, "temizlikci", Fn f543@{ a_ -> 
var t: Any? = a_.al(0)
return@f543 es(ob(t, "state"), 1.0)
Yok })
TRX = 9.0
truckX = 90.0
truckPh = "gone"
truckV = 0.0
truckW = diz()
truckBox = yeni("Box3")
night = 0.0
wet = 0.0
seaK = diz(1.0, 0.0, 0.0, 0.0)
cA = yeni("Color")
cB = yeni("Color")
DAY_MS = (10.0 * 60000.0)
FOLK = nes("cemile", nes("shirt", 10111594.0, "pants", 5914442.0, "hair", 12169898.0, "bun", 1.0, "apron", 16774108.0, "glass", 1.0), "riza", nes("shirt", 11888172.0, "pants", 4147797.0, "hair", 7169374.0, "beard", 8222062.0, "apron", 9071173.0), "defne", nes("shirt", 16758068.0, "pants", 4891591.0, "hair", 5910552.0, "tails", 1.0), "nuri", nes("shirt", 3108751.0, "pants", 4869946.0, "hat", 14205578.0, "beard", 14999768.0), "aylin", nes("shirt", 4165498.0, "pants", 3489882.0, "hair", 3021330.0, "long", 1.0, "glass", 1.0), "kerem", nes("shirt", 2896192.0, "pants", 2303795.0, "hair", 2103832.0, "tie", 1.0), "ben", nes("shirt", 14235198.0, "pants", 3493995.0, "hat", 15323018.0))
folk = nes()
vis = null
VX = 5.2
life = nes()
LIFE_OF = nes("riza", Fn f588@{ a_ -> 
var f: Any? = Yok
f = cm(cm(BUILDINGS_DB, "filter", Fn f589@{ a_ -> 
var b: Any? = a_.al(0)
return@f589 ob(ob(GAME, "producers"), ob(b, "id"))
Yok }), "map", Fn f590@{ a_ -> 
var b: Any? = a_.al(0)
return@f590 ob(b, "id")
Yok })
var up: Any? = Yok
up = cm(f, "filter", Fn f591@{ a_ -> 
var i: Any? = a_.al(0)
return@f591 ob(ob(ob(GAME, "producers"), i), "upgrading")
Yok })
return@f588 diz("tamir", (if (dogru(say(ob(up, "length")))) ob(up, 0.0) else ob(cm(f, "concat", "house"), bit("|", (rastgele() * (say(ob(f, "length")) + 1.0)), 0.0))))
Yok }, "defne", Fn f592@{ a_ -> 
var a: Any? = Yok
a = cm(cm(ob(GAME, "items"), "filter", Fn f593@{ a_ -> 
var i: Any? = a_.al(0)
return@f593 ((es(ob(i, "t"), "kedievi") || es(ob(i, "t"), "kumes")) || es(ob(i, "t"), "cesme"))
Yok }), "map", Fn f594@{ a_ -> 
var i: Any? = a_.al(0)
return@f594 ("it:" + yaz(ob(i, "id")))
Yok })
return@f592 (if (dogru(say(ob(a, "length")))) diz("oyun", ob(a, bit("|", (rastgele() * say(ob(a, "length"))), 0.0))) else diz("oyun", "tree"))
Yok }, "nuri", Fn f595@{ a_ -> 
var g: Any? = Yok
g = cm(ob(GAME, "items"), "find", Fn f596@{ a_ -> 
var i: Any? = a_.al(0)
return@f596 es(ob(i, "t"), "golet")
Yok })
return@f595 (if (dogru(g)) diz("olta", ("it:" + yaz(ob(g, "id")))) else diz("bak", "house"))
Yok }, "cemile", Fn f597@{ a_ -> 
var m: Any? = Yok
m = cm(ob(GAME, "items"), "find", Fn f598@{ a_ -> 
var i: Any? = a_.al(0)
return@f598 es(ob(i, "t"), "mutfak")
Yok })
var a: Any? = diz("market", Yay((if (dogru(ob(ob(GAME, "producers"), "jam_factory"))) diz("jam_factory") else diz())), Yay((if (dogru(m)) diz(("it:" + yaz(ob(m, "id")))) else diz())))
return@f597 diz("tat", ob(a, bit("|", (rastgele() * say(ob(a, "length"))), 0.0)))
Yok }, "aylin", Fn f599@{ a_ -> 
var a: Any? = Yok
a = cm(cm(cm(ob(GAME, "items"), "filter", Fn f600@{ a_ -> 
var i: Any? = a_.al(0)
return@f600 (((es(ob(i, "t"), "bank") || es(ob(i, "t"), "fidanlik")) || es(ob(i, "t"), "ciceklik")) || es(ob(i, "t"), "heykel"))
Yok }), "map", Fn f601@{ a_ -> 
var i: Any? = a_.al(0)
return@f601 ("it:" + yaz(ob(i, "id")))
Yok }), "concat", "tree")
return@f599 diz("oku", ob(a, bit("|", (rastgele() * say(ob(a, "length"))), 0.0)))
Yok })
PROP = nes("riza", Fn f602@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "cyl", 0.022, 0.026, 0.42, 10.0), ob(M, "wood"), 12618320.0, 0.24, 0.86, 0.42, 1.1)
cm(k, "add", cm(G, "box", 0.1, 0.1, 0.2, 0.02), ob(M, "metal"), 8226444.0, 0.24, 0.97, 0.6, 1.1)
Yok }, "nuri", Fn f603@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "cyl", 0.01, 0.026, 1.9, 10.0), ob(M, "wood"), 12157000.0, 0.16, 1.42, 1.0, 1.02)
cm(k, "add", cm(G, "cyl", 0.004, 0.004, 1.75, 5.0), ob(M, "paint"), 16777215.0, 0.16, 1.0, 1.82)
cm(k, "add", cm(G, "sph", 0.05, 12.0), ob(M, "paint"), 15022389.0, 0.16, 0.12, 1.82)
Yok }, "aylin", Fn f604@{ a_ -> 
var k: Any? = a_.al(0)
d605@ for (e605 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e605
cm(k, "add", cm(G, "box", 0.2, 0.02, 0.27, 0.008), ob(M, "cloth"), 16775920.0, (say(s) * 0.1), 0.99, 0.36, 0.55, 0.0, (say(s) * 0.2))
}
cm(k, "add", cm(G, "box", 0.42, 0.018, 0.3, 0.008), ob(M, "cloth"), 11680346.0, 0.0, 0.97, 0.352, 0.55)
Yok }, "cemile", Fn f606@{ a_ -> 
var k: Any? = a_.al(0)
cm(k, "add", cm(G, "lathe0", diz(diz(0.001, 0.0), diz(0.16, 0.0), diz(0.2, 0.13), diz(0.17, 0.14), diz(0.15, 0.04)), 20.0), ob(M, "wood"), 12618320.0, 0.0, 0.8, 0.36)
run {
var i: Any? = 0.0
d607@ while ((say(i) < 6.0)) {
cm(k, "add", berryGeo(9.0), ob(M, "berry"), 16777215.0, (kotlin.math.cos(say(i)) * 0.08), 0.93, (0.36 + (kotlin.math.sin(say(i)) * 0.08)), 0.0, i, 0.0, 0.065)
i = say(i) + 1.0
}
}
Yok })
TINT = null
ROOFS = diz(12143156.0, 9386796.0, 5210012.0, 13331002.0, 15228819.0)
AWN = diz(14235198.0, 4165450.0, 15047215.0, 13840197.0, 15024943.0, 15311419.0, 15891366.0)
crowsA = diz()
crowP = null
spD = diz()
fin = false
fwT = 0.0
me = null
bodyR = null
dig = null
box = null
staffG = nes()
GOODS_C = nes("jam_factory", 12720219.0, "milk_factory", 16165056.0, "juice_bar", 15764010.0, "bakery", 14723168.0, "icecream_shop", 15983600.0, "candy_factory", 16740261.0)
Q = nes("low", nes("pr", 1.0, "sh", 1024.0, "gr", 3500.0, "ev", 4.0), "mid", nes("pr", 1.5, "sh", 2048.0, "gr", 7000.0, "ev", 2.0), "high", nes("pr", 2.0, "sh", 2048.0, "gr", 12000.0, "ev", 1.0))
q = ob(Q, "mid")
qn = "mid"
auto = true
fpsN = 0.0
fpsT = 0.0
last = 0.0
fr = 0.0
running = true
saleT = 0.0
}
