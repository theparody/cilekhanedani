// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri3() {
DISH_IC = nes("tatli", "dtatli", "serbet", "dserbet", "dturta", "dturta", "kadeh", "dkadeh", "bpasta", "dbeyaz", "hpasta", "dhanedan", "mtart", "dmtart", "gkadeh", "dgkadeh")
POT_COST = diz(0.0, 400000.0, 4000000.0)
USTA_MAX = 5.0
CK = nes("g", null, "raf", 0.0)
d229@ for (e229 in anahtarlar(DISH)) {
var k: Any? = e229
ata(ITEMS_INFO, k, nes("icon", ("<svg class=ic><use href=#i-" + yaz(ob(DISH_IC, k)) + "></use></svg>"), "name", ob(ob(DISH, k), "name")))
}
PRICE = diz(diz("Ucuz", 0.8, 1.3), diz("Normal", 1.0, 1.0), diz("Pahalı", 1.3, 0.7))
STALL_MAX = 10.0
SHELF_LV = diz(1.0, 1.0, 3.0, 5.0, 7.0, 10.0)
AUTO_COST = 5000.0
HOT_MS = (12.0 * 60000.0)
SV = nes("pick", (-1.0))
OFF_MAX = (8.0 * 3600000.0)
roll0 = nes()
lastTap = nes("x", 0.0, "y", 0.0, "t", 0.0)
combo = nes("n", 0.0, "t", 0.0)
MRATIO = nes("flour", 0.8, "sugar", 0.5, "milk", 1.5, "ice", 0.3)
mShot = ""
merchHold = false
FLOOD_REF = nes("dag", 60.0, "beyaz", 40.0, "altin", 20.0, "strawberry", 250.0, "jam", 40.0, "strawberry_milk", 30.0, "juice", 30.0, "pie", 20.0, "icecream", 15.0, "candy", 20.0)
SKILL_COST_MULT = 3.0
SKILL_COST_GROWTH = 1.8
SHEET_TITLES = nes("shop", "Malzeme", "crew", "Ekip", "hayvan", "Hayvanlar", "decor", "Süsler", "ach", "Başarımlar", "dost", "Köy", "book", "Çiftlik Defteri", "race", "Köy", "sefer", "Çilek Yolu", "jobs", "İşler", "chef", "Usta Mutfağı", "fid", "Fidanlık", "wear", "Gardırop", "cat", "Kedi", "worker", "Çalışan", "truck", "Kamyon", "production", "Tesisler", "skills", "Bilgi Ağacı", "orders", "Tezgâhın", "merchant", "Gezgin Tüccar", "settings", "Çiftlik Evi")
modalQ = diz()
SK_CAT = nes("Çiftlik", diz("#2f9148", "#dff2df", "farm"), "Üretim", diz("#c8691a", "#fdebd3", "factory"), "Ticaret", diz("#2476b3", "#dcedf9", "coin"))
SK = nes("img", "")
FARM_AREAS = diz(nes("xp", 0.0, "alan", diz(9.0, 10.0, 23.0, 27.0)), nes("xp", 500.0, "alan", diz(8.0, 9.0, 24.0, 27.0)), nes("xp", 2000.0, "alan", diz(7.0, 8.0, 25.0, 27.0)), nes("xp", 6000.0, "alan", diz(6.0, 7.0, 26.0, 27.0)), nes("xp", 15000.0, "alan", diz(5.0, 6.0, 27.0, 28.0)), nes("xp", 32000.0, "alan", diz(4.0, 5.0, 28.0, 28.0)), nes("xp", 65000.0, "alan", diz(3.0, 4.0, 29.0, 29.0)), nes("xp", 120000.0, "alan", diz(2.0, 3.0, 30.0, 30.0)), nes("xp", 220000.0, "alan", diz(1.0, 1.0, 31.0, 31.0)), nes("xp", 400000.0, "alan", diz(0.0, 0.0, 32.0, 32.0)))
toastQ = diz()
toastOn = false
HELPERS_DB = nes("ekici", nes("name", "Ekici", "cost", 3000.0, "desc", "Boş ve temiz arazilere elindeki tohumları eker."), "toplayici", nes("name", "Toplayıcı", "cost", 4000.0, "desc", "Olgunlaşan çilekleri toplar."), "temizlikci", nes("name", "Temizlikçi", "cost", 2500.0, "desc", "Ot ve zararlıları senin yerine temizler."))
HELPER_MAX = 5.0
HELPER_LEVEL = 2.0
helperMode = false
curHelper = null
ITEMS_DB = nes("kovan", nes("grup", "hayvan", "name", "Arı Kovanı", "cost", 6000.0, "carp", 1.6, "max", 6.0, "lvl", 7.0, "size", diz(1.0, 1.0), "puan", 3.0, "alan", 3.0, "desc", "3 kare çevresindeki hasatlarda %15 ihtimalle +1 çilek."), "kumes", nes("grup", "hayvan", "name", "Tavuk Kümesi", "cost", 4000.0, "carp", 1.5, "max", 3.0, "lvl", 4.0, "size", diz(2.0, 2.0), "puan", 8.0, "alan", 4.0, "desc", "Balıkla besle: tavuk yetiştirir, 4 kare çevredeki otları temizler."), "kedievi", nes("grup", "hayvan", "name", "Kedi Evi", "cost", 3000.0, "carp", 1.5, "max", 3.0, "lvl", 3.0, "size", diz(2.0, 1.0), "puan", 7.0, "desc", "Kedine isim ver, sev, besle. Karnı tokken kargaları kovalar."), "golet", nes("grup", "sera", "name", "Balık Göleti", "cost", 9000.0, "max", 1.0, "lvl", 4.0, "size", diz(3.0, 3.0), "puan", 12.0, "desc", "Dört mini oyun. Balık tut, hayvanlarını besle."), "fidanlik", nes("grup", "sera", "name", "Fidanlık", "cost", 60000.0, "max", 1.0, "lvl", 7.0, "size", diz(2.0, 2.0), "puan", 10.0, "desc", "İki çileği çaprazla, yeni türler keşfet."), "mutfak", nes("grup", "sera", "name", "Usta Mutfağı", "cost", 40000.0, "max", 1.0, "lvl", 6.0, "size", diz(2.0, 2.0), "puan", 10.0, "desc", "Ürünlerini birleştirip özel tatlar pişir, tezgâhta çok pahalıya sat."), "korkuluk", nes("grup", "sera", "name", "Korkuluk", "cost", 1500.0, "carp", 1.3, "max", 12.0, "lvl", 3.0, "size", diz(1.0, 1.0), "puan", 2.0, "alan", 3.0, "desc", "3 kare çevresinde çilek %15 çabuk büyür, karga hiç konmaz."), "sera", nes("grup", "sera", "name", "Sera", "cost", 8000.0, "carp", 1.6, "max", 6.0, "lvl", 5.0, "size", diz(2.0, 2.0), "puan", 6.0, "alan", 3.0, "desc", "Kışın 3 kare çevresindeki tarlalar yavaşlamaz."), "yol", nes("grup", "sus", "name", "Taş Yol", "cost", 60.0, "size", diz(1.0, 1.0), "puan", 0.3, "chain", true), "cit", nes("grup", "sus", "name", "Çit", "cost", 80.0, "size", diz(1.0, 1.0), "puan", 0.4, "chain", true), "ciceklik", nes("grup", "sus", "name", "Çiçeklik", "cost", 250.0, "size", diz(1.0, 1.0), "puan", 1.5, "chain", true), "bank", nes("grup", "sus", "name", "Bank", "cost", 400.0, "size", diz(1.0, 1.0), "puan", 2.0), "lamba", nes("grup", "sus", "name", "Sokak Lambası", "cost", 600.0, "size", diz(1.0, 1.0), "puan", 2.5, "desc", "Geceleri çevresini aydınlatır."), "kupa", nes("grup", "sus", "name", "Altın Kupa", "cost", 0.0, "max", Oku(Fn f342@{ a_ -> 
return@f342 veya(ob(GAME, "cups")) { 0.0 }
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
ACH_DB = diz(nes("id", "hasat", "name", "Çilek Avcısı", "txt", "{n} hasat yap", "val", Fn f356@{ a_ -> 
return@f356 veya(ob(GAME, "harvestCount")) { 0.0 }
Yok }, "n", diz(50.0, 500.0, 5000.0)), nes("id", "siparis", "name", "Pazarın Gözdesi", "txt", "{n} ürün sat", "val", Fn f357@{ a_ -> 
return@f357 kotlin.math.floor(say(veya(ob(ob(GAME, "stats"), "sold")) { 0.0 }))
Yok }, "n", diz(100.0, 2000.0, 15000.0)), nes("id", "engel", "name", "Yol Açan", "txt", "{n} engel kaldır", "val", Fn f358@{ a_ -> 
return@f358 ob(ob(GAME, "stats"), "obstacles")
Yok }, "n", diz(5.0, 25.0, 80.0)), nes("id", "arazi", "name", "Toprak Sevdalısı", "txt", "{n} arazin olsun", "val", Fn f359@{ a_ -> 
return@f359 ob(GAME, "totalCells")
Yok }, "n", diz(10.0, 40.0, 100.0)), nes("id", "tesis", "name", "Sanayici", "txt", "{n} tesis kur", "val", Fn f360@{ a_ -> 
return@f360 say(ob(genel("Object.keys", ob(GAME, "producers")), "length"))
Yok }, "n", diz(1.0, 3.0, 6.0)), nes("id", "seviye", "name", "Orman Bekçisi", "txt", "Çiftlik seviyesi {n} ol", "val", Fn f361@{ a_ -> 
return@f361 ob(GAME, "areaLvl")
Yok }, "n", diz(3.0, 6.0, 10.0)), nes("id", "kamyon", "name", "Nakliyeci", "txt", "{n} kamyon doldur", "val", Fn f362@{ a_ -> 
return@f362 ob(ob(GAME, "stats"), "trucks")
Yok }, "n", diz(1.0, 10.0, 40.0)), nes("id", "guzel", "name", "Bahçe Mimarı", "txt", "{n} güzellik puanına ulaş", "val", Fn f363@{ a_ -> 
return@f363 kotlin.math.floor(say(beautyPoints()))
Yok }, "n", diz(10.0, 40.0, 100.0)), nes("id", "mevsim", "name", "Dört Mevsim", "txt", "{n} mevsim geçir", "val", Fn f364@{ a_ -> 
return@f364 ob(ob(GAME, "stats"), "seasons")
Yok }, "n", diz(4.0, 12.0, 40.0)), nes("id", "karga", "name", "Korkusuz", "txt", "{n} karga kovala", "val", Fn f365@{ a_ -> 
return@f365 ob(ob(GAME, "stats"), "crows")
Yok }, "n", diz(10.0, 60.0, 250.0)), nes("id", "balik", "name", "Usta Balıkçı", "txt", "{n} balık tut", "val", Fn f366@{ a_ -> 
return@f366 ob(ob(GAME, "stats"), "fish")
Yok }, "n", diz(5.0, 40.0, 150.0)), nes("id", "senlik", "name", "Şenlik Birincisi", "txt", "{n} şenlik kazan", "val", Fn f367@{ a_ -> 
return@f367 ob(ob(GAME, "stats"), "fests")
Yok }, "n", diz(1.0, 5.0, 15.0)), nes("id", "melez", "name", "Melez Ustası", "txt", "{n} yeni çilek türü bul", "val", Fn f368@{ a_ -> 
return@f368 (if (dogru(ob(GAME, "mel"))) say(ob(genel("Object.keys", ob(ob(GAME, "mel"), "found")), "length")) else 0.0)
Yok }, "n", diz(1.0, 4.0, 7.0)), nes("id", "kupa", "name", "Yarış Şampiyonu", "txt", "Köy yarışında {n} kupa kazan", "val", Fn f369@{ a_ -> 
return@f369 bit("|", say(ob(GAME, "cups")), 0.0)
Yok }, "n", diz(1.0, 3.0, 8.0)), nes("id", "sefer", "name", "Çilek Yolu", "txt", "{n} sefer tamamla", "val", Fn f370@{ a_ -> 
return@f370 (if (dogru(ob(GAME, "sefer"))) ob(ob(GAME, "sefer"), "tot") else 0.0)
Yok }, "n", diz(1.0, 4.0, 8.0)), nes("id", "asci", "name", "Usta Aşçı", "txt", "{n} porsiyon özel tat pişir", "val", Fn f371@{ a_ -> 
return@f371 ob(ob(GAME, "chef"), "tot")
Yok }, "n", diz(6.0, 60.0, 250.0)), nes("id", "dost", "name", "Köyün Sevgilisi", "txt", "{n} dostluk kalbi topla", "val", Fn f372@{ a_ -> 
return@f372 heartSum()
Yok }, "n", diz(5.0, 15.0, 25.0)), nes("id", "ekip", "name", "İyi Patron", "txt", "Yardımcı seviyelerin toplamı {n} olsun", "val", Fn f373@{ a_ -> 
return@f373 cm(genel("Object.values", ob(GAME, "helpers")), "reduce", Fn f374@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f374 art(a, b)
Yok }, 0.0)
Yok }, "n", diz(1.0, 6.0, 15.0)))
ACH_GOLD = diz(200.0, 5000.0, 50000.0)
ACH_XP = diz(100.0, 800.0, 5000.0)
DAILY = diz(nes("m", 5.0), nes("m", 8.0, "seed", 5.0), nes("m", 15.0), nes("m", 16.0, "seed", 10.0), nes("m", 24.0), nes("m", 26.0, "seed", 20.0), nes("m", 55.0, "seed", 20.0))
KINDS = nes("dag", nes("name", "Dağ Çileği", "sure", 2.0, "deger", 2.8, "tohum", 0.7, "mevsim", 2.0, "lvl", 6.0, "desc", "Küçük ama kokulu."), "beyaz", nes("name", "Beyaz Çilek", "sure", 3.0, "deger", 5.0, "tohum", 1.3, "mevsim", 3.0, "lvl", 7.0, "desc", "Soğuğa dayanır, kışın yavaşlamaz."), "altin", nes("name", "Altın Çilek", "sure", 7.0, "deger", 15.0, "tohum", 4.0, "mevsim", 1.0, "dost", diz("cemile", 4.0), "desc", "Zehra Nine'nin efsane çileği."), "yaban", nes("name", "Yaban Yakutu", "sure", 3.0, "deger", 7.0, "tohum", 1.4, "mevsim", 2.0, "kat", 2.0, "mel", diz("cilek", "dag"), "ip", "Bahçe ile yamaç bir araya gelirse", "desc", "Dağın kokusu, bahçenin tadı."), "inci", nes("name", "Pembe İnci", "sure", 3.0, "deger", 10.0, "tohum", 2.0, "mevsim", 0.0, "kat", 2.0, "mel", diz("cilek", "beyaz"), "ip", "Kırmızı ile beyazın arası", "desc", "Şeker gibi tatlı, inci gibi parlak."), "ayaz", nes("name", "Ayaz Çileği", "sure", 4.0, "deger", 15.0, "tohum", 3.0, "mevsim", 3.0, "kat", 2.0, "mel", diz("dag", "beyaz"), "ip", "Soğuğu seven iki komşu", "desc", "Buz mavisi, kışın yavaşlamaz."), "mercan", nes("name", "Mercan Çileği", "sure", 5.0, "deger", 24.0, "tohum", 5.0, "mevsim", 1.0, "kat", 3.0, "mel", diz("yaban", "inci"), "ip", "İki genç melez tanışırsa", "desc", "Turuncu ile pembe arasında, yazın coşar."), "bal", nes("name", "Bal Çileği", "sure", 6.0, "deger", 36.0, "tohum", 7.0, "mevsim", 2.0, "kat", 3.0, "mel", diz("cilek", "altin"), "ip", "Altının yanına en sade olanı koy", "desc", "Bal gibi akar, arılar bayılır."), "gece", nes("name", "Gece Moru", "sure", 7.0, "deger", 52.0, "tohum", 10.0, "mevsim", 3.0, "kat", 3.0, "mel", diz("ayaz", "mercan"), "ip", "Buzun mavisi ile denizin turuncusu", "desc", "Koyu mor, ay ışığında parlar."), "hanedan", nes("name", "Hanedan Çileği", "sure", 10.0, "deger", 130.0, "tohum", 22.0, "mevsim", 1.0, "kat", 4.0, "mel", diz("altin", "gece"), "ip", "En parlak ile en karanlık", "desc", "Yalnız senin çiftliğinde yetişir."))
d381@ for (e381 in anahtarlar(KINDS)) {
var k: Any? = e381
if (dogru(ob(ob(KINDS, k), "mel"))) {
ata(VALUE_MULT, k, ob(ob(KINDS, k), "deger"))
}
}
G_JOBS = 8.0
G_END = 99.0
G_DOT = diz(0.0, 0.0, 1.0, 2.0, 3.0, 3.0, 4.0, 5.0, 6.0)
GUIDE = diz(nes("t", "", "on", Fn f382@{ a_ -> 
var story: Any? = Yok
story = Fn f383@{ a_ -> 
return@f383 dialog(STORY_INTRO, null, Fn f384@{ a_ -> 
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
Yok }, "ok", Fn f385@{ a_ -> 
return@f385 false
Yok }), nes("t", "Şu tarlayı otlar basmış. Dokun, temizleyelim.", "at", Fn f386@{ a_ -> 
return@f386 cm(G_World, "cell", 0.0)
Yok }, "ok", Fn f387@{ a_ -> 
return@f387 !es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 1.0)
Yok }, "on", Fn f388@{ a_ -> 
return@f388 cm(G_World, "focusTile", 0.0)
Yok }), nes("t", "Tertemiz oldu. Bir daha dokun, tohum ek.", "at", Fn f389@{ a_ -> 
return@f389 cm(G_World, "cell", 0.0)
Yok }, "ok", Fn f390@{ a_ -> 
return@f390 (say(ob(ob(ob(GAME, "farm"), 0.0), "state")) > 2.0)
Yok }), nes("t", Fn f391@{ a_ -> 
return@f391 (if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 4.0)) "Oldu bile! Dokun, topla." else "Birkaç saniyede büyür. Bekleyelim.")
Yok }, "at", Fn f392@{ a_ -> 
return@f392 (if (es(ob(ob(ob(GAME, "farm"), 0.0), "state"), 4.0)) cm(G_World, "cell", 0.0) else null)
Yok }, "ok", Fn f393@{ a_ -> 
return@f393 (say(ob(GAME, "harvestCount")) > 0.0)
Yok }), nes("t", "Ellerine sağlık! Al, 9 çilek de benden. Pazara dokun, satalım.", "at", Fn f394@{ a_ -> 
return@f394 lblEl("market")
Yok }, "on", Fn f395@{ a_ -> 
if (!dogru(ob(ob(GAME, "flags"), "gGift"))) {
ata(ob(GAME, "flags"), "gGift", 1.0)
ata(ob(GAME, "inventory"), "strawberry", art(ob(ob(GAME, "inventory"), "strawberry"), 9.0))
}
if (!dogru(ob(ob(ob(ob(GAME, "stall"), "s"), 0.0), "k"))) {
ata(ob(ob(ob(GAME, "stall"), "s"), 0.0), "k", "strawberry")
}
cm(G_World, "flyObj", "market")
updateUI()
Yok }, "ok", Fn f396@{ a_ -> 
return@f396 viewOpen("orders")
Yok }), nes("t", "Çileklerini rafa koy. Kaç tane olacağını sen seçersin.", "at", Fn f397@{ a_ -> 
return@f397 (if (dogru(viewOpen("orders"))) S_id("sg0") else lblEl("market"))
Yok }, "ok", Fn f398@{ a_ -> 
return@f398 ((say(ob(ob(ob(ob(GAME, "stall"), "s"), 0.0), "n")) > 0.0) || (say(ob(ob(GAME, "stall"), "cash")) > 0.0))
Yok }), nes("t", Fn f399@{ a_ -> 
return@f399 (if ((say(ob(ob(GAME, "stall"), "cash")) > 0.0)) "Satıldı! Altınlar kasada birikir. Topla." else "Köylü geliyor, biraz bekle.")
Yok }, "at", Fn f400@{ a_ -> 
return@f400 (if ((say(ob(ob(GAME, "stall"), "cash")) > 0.0)) (if (dogru(viewOpen("orders"))) S_id("cs-b") else lblEl("market")) else null)
Yok }, "ok", Fn f401@{ a_ -> 
return@f401 (say(veya(ob(ob(ob(GAME, "jobs"), "jc"), "kasa")) { 0.0 }) > 0.0)
Yok }), nes("t", Fn f402@{ a_ -> 
return@f402 (if (dogru(ob(G_World, "placing"))) "Çimende boş bir yere dokun, tarlan oraya kurulsun." else (if (dogru(viewOpen("shop"))) "Bu düğmeye dokun, araziyi al." else "Tek tarla yetmez. Malzemeye dokun, yeni arazi alalım."))
Yok }, "at", Fn f403@{ a_ -> 
return@f403 (if (dogru(ob(G_World, "placing"))) null else (if (dogru(viewOpen("shop"))) S_id("btn-land") else S_id("btn-shop")))
Yok }, "on", Fn f404@{ a_ -> 
cm(G_World, "closeSheet")
cm(G_World, "focusTile", 0.0)
if (kiyas("<", ob(GAME, "money"), landCost)) {
ata(GAME, "money", landCost)
}
updateUI()
Yok }, "ok", Fn f405@{ a_ -> 
return@f405 (say(ob(GAME, "totalCells")) > 1.0)
Yok }), nes("t", "Köylüler sana iş verir. Beş işi bitir, sandık aç. Şeride dokun, bak.", "at", Fn f406@{ a_ -> 
return@f406 S_id("quest-line")
Yok }, "on", Fn f407@{ a_ -> 
cm(G_World, "cancelPlace")
cm(G_World, "closeSheet")
Yok }, "ok", Fn f408@{ a_ -> 
return@f408 viewOpen("jobs")
Yok }))
}
