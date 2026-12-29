// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri3() {
toastQ = diz()
toastOn = false
HELPERS_DB = nes("ekici", nes("name", "Ekici", "cost", 3000.0, "desc", "Boş ve temiz arazilere elindeki tohumları eker."), "toplayici", nes("name", "Toplayıcı", "cost", 4000.0, "desc", "Olgunlaşan çilekleri toplar."), "temizlikci", nes("name", "Temizlikçi", "cost", 2500.0, "desc", "Ot ve zararlıları senin yerine temizler."))
HELPER_MAX = 5.0
HELPER_LEVEL = 2.0
helperMode = false
curHelper = null
ITEMS_DB = nes("kovan", nes("grup", "hayvan", "name", "Arı Kovanı", "cost", 6000.0, "carp", 1.6, "max", 6.0, "lvl", 7.0, "size", diz(1.0, 1.0), "puan", 3.0, "alan", 3.0, "desc", "3 kare çevresindeki hasatlarda %15 ihtimalle +1 çilek."), "kumes", nes("grup", "hayvan", "name", "Tavuk Kümesi", "cost", 4000.0, "carp", 1.5, "max", 3.0, "lvl", 4.0, "size", diz(2.0, 2.0), "puan", 8.0, "alan", 4.0, "desc", "Balıkla besle: tavuk yetiştirir, 4 kare çevredeki otları temizler."), "kedievi", nes("grup", "hayvan", "name", "Kedi Evi", "cost", 3000.0, "carp", 1.5, "max", 3.0, "lvl", 3.0, "size", diz(2.0, 1.0), "puan", 7.0, "desc", "Kedine isim ver, sev, besle. Karnı tokken kargaları kovalar."), "golet", nes("grup", "sera", "name", "Balık Göleti", "cost", 9000.0, "max", 1.0, "lvl", 4.0, "size", diz(3.0, 3.0), "puan", 12.0, "desc", "Dört mini oyun. Balık tut, hayvanlarını besle."), "fidanlik", nes("grup", "sera", "name", "Fidanlık", "cost", 60000.0, "max", 1.0, "lvl", 7.0, "size", diz(2.0, 2.0), "puan", 10.0, "desc", "İki çileği çaprazla, yeni türler keşfet."), "mutfak", nes("grup", "sera", "name", "Usta Mutfağı", "cost", 40000.0, "max", 1.0, "lvl", 6.0, "size", diz(2.0, 2.0), "puan", 10.0, "desc", "Ürünlerini birleştirip özel tatlar pişir, tezgâhta çok pahalıya sat."), "korkuluk", nes("grup", "sera", "name", "Korkuluk", "cost", 1500.0, "carp", 1.3, "max", 12.0, "lvl", 3.0, "size", diz(1.0, 1.0), "puan", 2.0, "alan", 3.0, "desc", "3 kare çevresinde çilek %15 çabuk büyür, karga hiç konmaz."), "sera", nes("grup", "sera", "name", "Sera", "cost", 8000.0, "carp", 1.6, "max", 6.0, "lvl", 5.0, "size", diz(2.0, 2.0), "puan", 6.0, "alan", 3.0, "desc", "Kışın 3 kare çevresindeki tarlalar yavaşlamaz."), "yol", nes("grup", "sus", "name", "Taş Yol", "cost", 60.0, "size", diz(1.0, 1.0), "puan", 0.3, "chain", true), "cit", nes("grup", "sus", "name", "Çit", "cost", 80.0, "size", diz(1.0, 1.0), "puan", 0.4, "chain", true), "ciceklik", nes("grup", "sus", "name", "Çiçeklik", "cost", 250.0, "size", diz(1.0, 1.0), "puan", 1.5, "chain", true), "bank", nes("grup", "sus", "name", "Bank", "cost", 400.0, "size", diz(1.0, 1.0), "puan", 2.0), "lamba", nes("grup", "sus", "name", "Sokak Lambası", "cost", 600.0, "size", diz(1.0, 1.0), "puan", 2.5, "desc", "Geceleri çevresini aydınlatır."), "kupa", nes("grup", "sus", "name", "Altın Kupa", "cost", 0.0, "max", Oku(Fn f201@{ a_ -> 
return@f201 veya(ob(GAME, "cups")) { 0.0 }
Yok }), "size", diz(1.0, 1.0), "puan", 15.0, "desc", "Köy yarışını kazanana verilir."), "heykel", nes("grup", "sus", "name", "Altın Çilek Heykeli", "cost", 5000.0, "size", diz(1.0, 1.0), "puan", 10.0), "cesme", nes("grup", "sus", "name", "Çeşme", "cost", 12000.0, "size", diz(2.0, 2.0), "puan", 18.0))
ITEM_LIMIT = 150.0
NEAR_NEED = 6.0
TRUCK_LEVEL = 6.0
TRUCK_STAY = (5.0 * 60000.0)
TRUCK_GAP = (6.0 * 60000.0)
SEASON_MS = (12.0 * 60000.0)
SEASONS = diz(nes("name", "İlkbahar", "icon", "flower", "buyume", 0.85, "odeme", nes(), "txt", "Çilekler %15 hızlı büyür, sık yağmur yağar."), nes("name", "Yaz", "icon", "sun", "buyume", 1.0, "odeme", nes("icecream", 1.15, "juice", 1.15, "strawberry_milk", 1.15), "txt", "Dondurma, meyve suyu ve çilekli süt %15 pahalıya satılır."), nes("name", "Sonbahar", "icon", "leaf", "buyume", 1.0, "odeme", nes("hepsi", 1.08), "txt", "Hasat şenliği: her şey %8 pahalıya satılır."), nes("name", "Kış", "icon", "snow", "buyume", 1.5, "odeme", nes("jam", 1.2, "pie", 1.2), "txt", "Çilekler %50 yavaş büyür, sera çevresindekiler etkilenmez. Ot ve zararlı çıkmaz. Reçel ve turta %20 pahalıya satılır."))
RAIN_MS = 75000.0
RAIN_GROW = 0.7
rainNode = null
ACH_DB = diz(nes("id", "hasat", "name", "Çilek Avcısı", "txt", "{n} hasat yap", "val", Fn f215@{ a_ -> 
return@f215 veya(ob(GAME, "harvestCount")) { 0.0 }
Yok }, "n", diz(50.0, 500.0, 5000.0)), nes("id", "siparis", "name", "Pazarın Gözdesi", "txt", "{n} ürün sat", "val", Fn f216@{ a_ -> 
return@f216 kotlin.math.floor(say(veya(ob(ob(GAME, "stats"), "sold")) { 0.0 }))
Yok }, "n", diz(100.0, 2000.0, 15000.0)), nes("id", "engel", "name", "Yol Açan", "txt", "{n} engel kaldır", "val", Fn f217@{ a_ -> 
return@f217 ob(ob(GAME, "stats"), "obstacles")
Yok }, "n", diz(5.0, 25.0, 80.0)), nes("id", "arazi", "name", "Toprak Sevdalısı", "txt", "{n} arazin olsun", "val", Fn f218@{ a_ -> 
return@f218 ob(GAME, "totalCells")
Yok }, "n", diz(10.0, 40.0, 100.0)), nes("id", "tesis", "name", "Sanayici", "txt", "{n} tesis kur", "val", Fn f219@{ a_ -> 
return@f219 say(ob(genel("Object.keys", ob(GAME, "producers")), "length"))
Yok }, "n", diz(1.0, 3.0, 6.0)), nes("id", "seviye", "name", "Orman Bekçisi", "txt", "Çiftlik seviyesi {n} ol", "val", Fn f220@{ a_ -> 
return@f220 ob(GAME, "areaLvl")
Yok }, "n", diz(3.0, 6.0, 10.0)), nes("id", "kamyon", "name", "Nakliyeci", "txt", "{n} kamyon doldur", "val", Fn f221@{ a_ -> 
return@f221 ob(ob(GAME, "stats"), "trucks")
Yok }, "n", diz(1.0, 10.0, 40.0)), nes("id", "guzel", "name", "Bahçe Mimarı", "txt", "{n} güzellik puanına ulaş", "val", Fn f222@{ a_ -> 
return@f222 kotlin.math.floor(say(beautyPoints()))
Yok }, "n", diz(10.0, 40.0, 100.0)), nes("id", "mevsim", "name", "Dört Mevsim", "txt", "{n} mevsim geçir", "val", Fn f223@{ a_ -> 
return@f223 ob(ob(GAME, "stats"), "seasons")
Yok }, "n", diz(4.0, 12.0, 40.0)), nes("id", "karga", "name", "Korkusuz", "txt", "{n} karga kovala", "val", Fn f224@{ a_ -> 
return@f224 ob(ob(GAME, "stats"), "crows")
Yok }, "n", diz(10.0, 60.0, 250.0)), nes("id", "balik", "name", "Usta Balıkçı", "txt", "{n} balık tut", "val", Fn f225@{ a_ -> 
return@f225 ob(ob(GAME, "stats"), "fish")
Yok }, "n", diz(5.0, 40.0, 150.0)), nes("id", "senlik", "name", "Şenlik Birincisi", "txt", "{n} şenlik kazan", "val", Fn f226@{ a_ -> 
return@f226 ob(ob(GAME, "stats"), "fests")
Yok }, "n", diz(1.0, 5.0, 15.0)), nes("id", "melez", "name", "Melez Ustası", "txt", "{n} yeni çilek türü bul", "val", Fn f227@{ a_ -> 
return@f227 (if (dogru(ob(GAME, "mel"))) say(ob(genel("Object.keys", ob(ob(GAME, "mel"), "found")), "length")) else 0.0)
Yok }, "n", diz(1.0, 4.0, 7.0)), nes("id", "kupa", "name", "Yarış Şampiyonu", "txt", "Köy yarışında {n} kupa kazan", "val", Fn f228@{ a_ -> 
return@f228 bit("|", say(ob(GAME, "cups")), 0.0)
Yok }, "n", diz(1.0, 3.0, 8.0)), nes("id", "sefer", "name", "Çilek Yolu", "txt", "{n} sefer tamamla", "val", Fn f229@{ a_ -> 
return@f229 (if (dogru(ob(GAME, "sefer"))) ob(ob(GAME, "sefer"), "tot") else 0.0)
Yok }, "n", diz(1.0, 4.0, 8.0)), nes("id", "asci", "name", "Usta Aşçı", "txt", "{n} porsiyon özel tat pişir", "val", Fn f230@{ a_ -> 
return@f230 ob(ob(GAME, "chef"), "tot")
Yok }, "n", diz(6.0, 60.0, 250.0)), nes("id", "dost", "name", "Köyün Sevgilisi", "txt", "{n} dostluk kalbi topla", "val", Fn f231@{ a_ -> 
return@f231 heartSum()
Yok }, "n", diz(5.0, 15.0, 25.0)), nes("id", "ekip", "name", "İyi Patron", "txt", "Yardımcı seviyelerin toplamı {n} olsun", "val", Fn f232@{ a_ -> 
return@f232 cm(genel("Object.values", ob(GAME, "helpers")), "reduce", Fn f233@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f233 art(a, b)
Yok }, 0.0)
Yok }, "n", diz(1.0, 6.0, 15.0)))
ACH_GOLD = diz(200.0, 5000.0, 50000.0)
ACH_XP = diz(100.0, 800.0, 5000.0)
DAILY = diz(nes("m", 5.0), nes("m", 8.0, "seed", 5.0), nes("m", 15.0), nes("m", 16.0, "seed", 10.0), nes("m", 24.0), nes("m", 26.0, "seed", 20.0), nes("m", 55.0, "seed", 20.0))
KINDS = nes("dag", nes("name", "Dağ Çileği", "sure", 2.0, "deger", 2.8, "tohum", 0.7, "mevsim", 2.0, "lvl", 6.0, "desc", "Küçük ama kokulu."), "beyaz", nes("name", "Beyaz Çilek", "sure", 3.0, "deger", 5.0, "tohum", 1.3, "mevsim", 3.0, "lvl", 7.0, "desc", "Soğuğa dayanır, kışın yavaşlamaz."), "altin", nes("name", "Altın Çilek", "sure", 7.0, "deger", 15.0, "tohum", 4.0, "mevsim", 1.0, "dost", diz("cemile", 4.0), "desc", "Zehra Nine'nin efsane çileği."), "yaban", nes("name", "Yaban Yakutu", "sure", 3.0, "deger", 7.0, "tohum", 1.4, "mevsim", 2.0, "kat", 2.0, "mel", diz("cilek", "dag"), "ip", "Bahçe ile yamaç bir araya gelirse", "desc", "Dağın kokusu, bahçenin tadı."), "inci", nes("name", "Pembe İnci", "sure", 3.0, "deger", 10.0, "tohum", 2.0, "mevsim", 0.0, "kat", 2.0, "mel", diz("cilek", "beyaz"), "ip", "Kırmızı ile beyazın arası", "desc", "Şeker gibi tatlı, inci gibi parlak."), "ayaz", nes("name", "Ayaz Çileği", "sure", 4.0, "deger", 15.0, "tohum", 3.0, "mevsim", 3.0, "kat", 2.0, "mel", diz("dag", "beyaz"), "ip", "Soğuğu seven iki komşu", "desc", "Buz mavisi, kışın yavaşlamaz."), "mercan", nes("name", "Mercan Çileği", "sure", 5.0, "deger", 24.0, "tohum", 5.0, "mevsim", 1.0, "kat", 3.0, "mel", diz("yaban", "inci"), "ip", "İki genç melez tanışırsa", "desc", "Turuncu ile pembe arasında, yazın coşar."), "bal", nes("name", "Bal Çileği", "sure", 6.0, "deger", 36.0, "tohum", 7.0, "mevsim", 2.0, "kat", 3.0, "mel", diz("cilek", "altin"), "ip", "Altının yanına en sade olanı koy", "desc", "Bal gibi akar, arılar bayılır."), "gece", nes("name", "Gece Moru", "sure", 7.0, "deger", 52.0, "tohum", 10.0, "mevsim", 3.0, "kat", 3.0, "mel", diz("ayaz", "mercan"), "ip", "Buzun mavisi ile denizin turuncusu", "desc", "Koyu mor, ay ışığında parlar."), "hanedan", nes("name", "Hanedan Çileği", "sure", 10.0, "deger", 130.0, "tohum", 22.0, "mevsim", 1.0, "kat", 4.0, "mel", diz("altin", "gece"), "ip", "En parlak ile en karanlık", "desc", "Yalnız senin çiftliğinde yetişir."))
d240@ for (e240 in anahtarlar(KINDS)) {
var k: Any? = e240
if (dogru(ob(ob(KINDS, k), "mel"))) {
ata(VALUE_MULT, k, ob(ob(KINDS, k), "deger"))
}
}
G_JOBS = 8.0
G_END = 99.0
G_DOT = diz(0.0, 0.0, 1.0, 2.0, 3.0, 3.0, 4.0, 5.0, 6.0)
GUIDE = diz(nes("t", "", "on", Fn f241@{ a_ -> 
var story: Any? = Yok
story = Fn f242@{ a_ -> 
return@f242 dialog(STORY_INTRO, null, Fn f243@{ a_ -> 
ata(ob(GAME, "flags"), "storyIntro", true)
if (es(ob(GAME, "guide"), 0.0)) {
guideGo(1.0)
}
Yok })
Yok }
if (dogru(ob(ob(GAME, "flags"), "made"))) {
cal(story)
} else {
openMaker(story)
}
Yok }, "ok", Fn f244@{ a_ -> 
return@f244 false
Yok }), nes("t", "Şu tarlayı otlar basmış. Dokun, temizleyelim.", "at", Fn f245@{ a_ -> 
return@f245 cm(G_World, "cell", 0.0)
Yok }, "ok", Fn f246@{ a_ -> 
return@f246 !es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 1.0)
Yok }, "on", Fn f247@{ a_ -> 
return@f247 cm(G_World, "focusTile", 0.0)
Yok }), nes("t", "Tertemiz oldu. Bir daha dokun, tohum ek.", "at", Fn f248@{ a_ -> 
return@f248 cm(G_World, "cell", 0.0)
Yok }, "ok", Fn f249@{ a_ -> 
return@f249 (say(ob(ob(ob(GAME, "farm"), 0.0), "state")) > 2.0)
Yok }), nes("t", Fn f250@{ a_ -> 
return@f250 (if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 4.0)) "Oldu bile! Dokun, topla." else "Birkaç saniyede büyür. Bekleyelim.")
Yok }, "at", Fn f251@{ a_ -> 
return@f251 (if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 4.0)) cm(G_World, "cell", 0.0) else null)
Yok }, "ok", Fn f252@{ a_ -> 
return@f252 (say(ob(GAME, "harvestCount")) > 0.0)
Yok }), nes("t", "Ellerine sağlık! Al, 9 çilek de benden. Pazara dokun, satalım.", "at", Fn f253@{ a_ -> 
return@f253 lblEl("market")
Yok }, "on", Fn f254@{ a_ -> 
if (!dogru(ob(ob(GAME, "flags"), "gGift"))) {
ata(ob(GAME, "flags"), "gGift", 1.0)
ata(ob(GAME, "inventory"), "strawberry", art(ob(ob(GAME, "inventory"), "strawberry"), 9.0))
}
if (!dogru(ob(ob(ob(ob(GAME, "stall"), "s"), 0.0), "k"))) {
ata(ob(ob(ob(GAME, "stall"), "s"), 0.0), "k", "strawberry")
}
cm(G_World, "flyObj", "market")
updateUI()
Yok }, "ok", Fn f255@{ a_ -> 
return@f255 viewOpen("orders")
Yok }), nes("t", "Çileklerini rafa koy. Kaç tane olacağını sen seçersin.", "at", Fn f256@{ a_ -> 
return@f256 (if (dogru(viewOpen("orders"))) S_id("sg0") else lblEl("market"))
Yok }, "ok", Fn f257@{ a_ -> 
return@f257 ((say(ob(ob(ob(ob(GAME, "stall"), "s"), 0.0), "n")) > 0.0) || (say(ob(ob(GAME, "stall"), "cash")) > 0.0))
Yok }), nes("t", Fn f258@{ a_ -> 
return@f258 (if ((say(ob(ob(GAME, "stall"), "cash")) > 0.0)) "Satıldı! Altınlar kasada birikir. Topla." else "Köylü geliyor, biraz bekle.")
Yok }, "at", Fn f259@{ a_ -> 
return@f259 (if ((say(ob(ob(GAME, "stall"), "cash")) > 0.0)) (if (dogru(viewOpen("orders"))) S_id("cs-b") else lblEl("market")) else null)
Yok }, "ok", Fn f260@{ a_ -> 
return@f260 (say(veya(ob(ob(ob(GAME, "jobs"), "jc"), "kasa")) { 0.0 }) > 0.0)
Yok }), nes("t", Fn f261@{ a_ -> 
return@f261 (if (dogru(ob(G_World, "placing"))) "Çimende boş bir yere dokun, tarlan oraya kurulsun." else (if (dogru(viewOpen("shop"))) "Bu düğmeye dokun, araziyi al." else "Tek tarla yetmez. Malzemeye dokun, yeni arazi alalım."))
Yok }, "at", Fn f262@{ a_ -> 
return@f262 (if (dogru(ob(G_World, "placing"))) null else (if (dogru(viewOpen("shop"))) S_id("btn-land") else S_id("btn-shop")))
Yok }, "on", Fn f263@{ a_ -> 
cm(G_World, "closeSheet")
cm(G_World, "focusTile", 0.0)
if (kiyas("<", ob(GAME, "money"), landCost)) {
ata(GAME, "money", landCost)
}
updateUI()
Yok }, "ok", Fn f264@{ a_ -> 
return@f264 (say(ob(GAME, "totalCells")) > 1.0)
Yok }), nes("t", "Köylüler sana iş verir. Beş işi bitir, sandık aç. Şeride dokun, bak.", "at", Fn f265@{ a_ -> 
return@f265 S_id("quest-line")
Yok }, "on", Fn f266@{ a_ -> 
cm(G_World, "cancelPlace")
cm(G_World, "closeSheet")
Yok }, "ok", Fn f267@{ a_ -> 
return@f267 viewOpen("jobs")
Yok }))
HINTS = diz(diz("arazi", "cemile", "Altınını araziye yatır, tarlan büyüsün. İlk 5 arazi hemen açık.", Fn f268@{ a_ -> 
return@f268 S_id("btn-shop")
Yok }, Fn f269@{ a_ -> 
return@f269 (((say(ob(GAME, "totalCells")) < 5.0) && kiyas(">=", ob(GAME, "money"), landCost)) && (say(ob(ob(GAME, "jobs"), "done")) >= 1.0))
Yok }), diz("fabrika", "cemile", "Reçel Fabrikası kurabilirsin! Tesis düğmesine dokun. Reçel, çilekten çok daha pahalıya satılır.", Fn f270@{ a_ -> 
return@f270 S_id("btn-build")
Yok }, Fn f271@{ a_ -> 
return@f271 ((!dogru(ob(ob(GAME, "producers"), "jam_factory")) && kiyas(">=", ob(GAME, "money"), ob(ob(BUILDINGS_DB, 0.0), "cost"))) && (say(ob(GAME, "xp")) >= 300.0))
Yok }), diz("uret", "cemile", "Fabrikan hazır! Turuncu oka dokun, çilekler reçel olsun.", Fn f272@{ a_ -> 
return@f272 cm(G_World, "makeEl", "jam_factory")
Yok }, Fn f273@{ a_ -> 
return@f273 ve(ob(ob(GAME, "producers"), "jam_factory")) { es(makeState("jam_factory"), "make") }
Yok }), diz("topla", "cemile", "Reçelin hazır. Üstündeki baloncuğa dokunup çantana al.", Fn f274@{ a_ -> 
return@f274 cm(G_World, "popEl", "jam_factory")
Yok }, Fn f275@{ a_ -> 
return@f275 ve(ob(ob(GAME, "producers"), "jam_factory")) { popState("jam_factory") }
Yok }), diz("recel", "cemile", "Reçeli de tezgâha koy. Boş rafa dokunup ürünü seçersin.", Fn f276@{ a_ -> 
return@f276 lblEl("market")
Yok }, Fn f277@{ a_ -> 
return@f277 ((say(ob(ob(GAME, "inventory"), "jam")) >= 3.0) && !dogru(cm(ob(ob(GAME, "stall"), "s"), "some", Fn f279@{ a_ -> 
var s: Any? = a_.al(0)
return@f279 (es(ob(s, "k"), "jam") && (say(ob(s, "n")) > 0.0))
Yok })))
Yok }), diz("canta", "cemile", "Topladığın her şey çantanda. Buradan bakabilirsin.", Fn f280@{ a_ -> 
return@f280 S_id("bag-chip")
Yok }, Fn f281@{ a_ -> 
return@f281 (say(ob(GAME, "harvestCount")) >= 15.0)
Yok }), diz("engel", "riza", "Taşa, ağaca, kütüğe dokun, baltanı alıp kaldır. Üstüne dokundukça daha hızlı vurursun.", null, Fn f282@{ a_ -> 
return@f282 ve(isMet("riza")) { (say(ob(ob(GAME, "stats"), "obstacles")) < 1.0) }
Yok }), diz("ekip", "riza", "Yalnız yorulma. Ekip düğmesinden yardımcı tut, senin yerine eksin toplasın.", Fn f283@{ a_ -> 
return@f283 S_id("btn-crew")
Yok }, Fn f284@{ a_ -> 
return@f284 ve((kiyas(">=", ob(GAME, "areaLvl"), HELPER_LEVEL) && !dogru(cm(genel("Object.values", ob(GAME, "helpers")), "some", Fn f286@{ a_ -> 
var v: Any? = a_.al(0)
return@f286 (say(v) > 0.0)
Yok })))) { cm(genel("Object.keys", HELPERS_DB), "some", Fn f287@{ a_ -> 
var t: Any? = a_.al(0)
return@f287 kiyas(">=", ob(GAME, "money"), helperCost(t))
Yok }) }
Yok }), diz("beceri", "cemile", "Bilgi Ağacında bir beceri seçebilirsin. Her basamakta iki yoldan biri senin.", Fn f288@{ a_ -> 
return@f288 lblEl("tree")
Yok }, Fn f289@{ a_ -> 
return@f289 cm(SK12, "some", Fn f290@{ a_ -> 
var n: Any? = a_.al(0)
return@f290 es(skState(n), "can")
Yok })
Yok }), diz("rutbe", "cemile", "Rütbe atlayabilirsin! Altınına dokun. Yeni rütbe yeni tesis demek.", Fn f291@{ a_ -> 
return@f291 S_id("money-container")
Yok }, Fn f292@{ a_ -> 
return@f292 rankUpReady()
Yok }), diz("yukselt", "riza", "Reçel Fabrikasını yükselt. Daha hızlı üretir, daha az malzeme harcar.", Fn f293@{ a_ -> 
return@f293 lblEl("jam_factory")
Yok }, Fn f294@{ a_ -> 
var d: Any? = ob(ob(GAME, "producers"), "jam_factory")
return@f294 ve(ve(ve(ve(ve(d) { es(ob(d, "level"), 1.0) }) { !dogru(ob(d, "upgrading")) }) { (say(ob(GAME, "money")) >= (say(upMoney(ob(BUILDINGS_DB, 0.0), 1.0)) * 1.5)) }) { (say(ob(ob(GAME, "inventory"), "jam")) >= 4.0) }) { (say(ob(ob(GAME, "inventory"), "strawberry")) >= 50.0) }
Yok }), diz("tezgahtar", "cemile", "Tezgâhtar tutarsan raflar sen yokken de dolar. Pazarda en altta.", Fn f295@{ a_ -> 
return@f295 lblEl("market")
Yok }, Fn f296@{ a_ -> 
return@f296 (((say(ob(GAME, "areaLvl")) >= 3.0) && !dogru(ob(ob(GAME, "stall"), "auto"))) && (say(ob(GAME, "money")) >= (say(AUTO_COST) * 1.6)))
Yok }), diz("yaris", "defne", "Haftalık köy yarışı başladı! Kaçıncı olduğuna bak.", Fn f297@{ a_ -> 
return@f297 S_id("btn-koy")
Yok }, Fn f298@{ a_ -> 
return@f298 ve(!!dogru(ob(GAME, "race"))) { raceOpen() }
Yok }), diz("tuccar", "cemile", "Gezgin tüccar uğramaya başladı. Süt, un, şeker ondan alınır.", Fn f299@{ a_ -> 
return@f299 lblEl("merchant")
Yok }, Fn f300@{ a_ -> 
return@f300 ve(cm(G_World, "merchantOpen")) { es(merchantState, "here") }
Yok }), diz("mutfak", "cemile", "Usta Mutfağını kurabilirsin. İki ürünü birleştirip çok pahalı tatlar yaparız.", Fn f301@{ a_ -> 
return@f301 S_id("btn-build")
Yok }, Fn f302@{ a_ -> 
return@f302 (((!dogru(countItem("mutfak")) && !dogru(itemBlock("mutfak"))) && kiyas(">=", ob(GAME, "money"), itemCost("mutfak"))) && !dogru(dishLock("tatli")))
Yok }), diz("fidanlik", "nuri", "Fidanlıkta iki çileği çaprazlayıp yeni tür bulabilirsin. Tesis bölümünde.", Fn f303@{ a_ -> 
return@f303 S_id("btn-build")
Yok }, Fn f304@{ a_ -> 
return@f304 ((!dogru(countItem("fidanlik")) && !dogru(itemBlock("fidanlik"))) && kiyas(">=", ob(GAME, "money"), itemCost("fidanlik")))
Yok }), diz("sefer", "nuri", "Kervanın hazır. Sefer düğmesinden şehirlere mal gönder.", Fn f305@{ a_ -> 
return@f305 S_id("btn-sefer")
Yok }, Fn f306@{ a_ -> 
return@f306 ve(seferOpen()) { (say(ob(GAME, "money")) >= 500000.0) }
Yok }))
}
