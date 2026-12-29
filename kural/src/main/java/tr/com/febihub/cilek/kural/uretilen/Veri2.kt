// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri2() {
RPG_TITLES = diz("Acemi Adımları", "İlk Hasat", "Toprakla Tanışma", "Çiftçinin Yolu", "Ticaretin Sırları", "Genişleme Vakti", "Bereketli Topraklar", "Sanayi Devrimi", "Ustalık Yolu", "Tatlı Hayat", "Büyük Hedefler", "Efsanevi Lezzetler", "Krallığa Doğru", "Zenginlik Rüyası", "Toprak Ağası")
QTXT = nes("harvest", diz(diz("Büyük Hasat", "{n} kez çilek hasat et."), diz("Bereket Zamanı", "Tarlalardan {n} hasat yap."), diz("Sepetler Dolsun", "{n} çilek topla.")), "plant", diz(diz("Ekim Vakti", "{n} adet tohum ek."), diz("Yeşil Başlangıç", "Toprağa {n} tohum bırak.")), "clean", diz(diz("Zararlı Mücadelesi", "{n} kez ot veya zararlı temizle."), diz("Bahar Temizliği", "Tarlada {n} temizlik yap.")), "money", diz(diz("Ticari Hedef", "{n} altın kazan."), diz("Kasa Doldur", "Toplamda {n} altın gelir elde et.")), "spend", diz(diz("Yatırım Yap", "Tohum veya alet için {n} altın harca."), diz("Stok Yenile", "{n} altınlık tohum/alet al.")), "order", diz(diz("Tezgâh Bereketi", "{n} ürün sat."), diz("Müşteri Memnuniyeti", "Köylüye {n} ürün sat.")), "merch", diz(diz("Pazarlıkçı", "Gezgin Tüccardan {n} kez alışveriş yap."), diz("Tüccar Dostluğu", "Tüccardan {n} ürün kalemi satın al.")), "xp", diz(diz("Tecrübe Kazan", "{n} XP kazan."), diz("Usta Yolu", "Toplam {n} XP topla.")), "skill", diz(diz("Kişisel Gelişim", "Bilgi Ağacı'ndan 1 geliştirme satın al.")), "land", diz(diz("Toprak Ağası", "Yeni bir arazi satın al.")))
merchantState = "away"
nextMerchantTime = (simdi() + 20000.0)
orderRefreshTime = 240.0
resetting = false
HAPTIC = nes("click", 6.0, "normal", 10.0, "hold", 14.0, "coin", 14.0, "error", diz(35.0, 40.0, 35.0), "high", diz(25.0, 60.0, 25.0))
NATIVE_H = nes("click", diz("impact", "LIGHT"), "normal", diz("impact", "LIGHT"), "hold", diz("impact", "MEDIUM"), "coin", diz("impact", "MEDIUM"), "error", diz("notification", "ERROR"), "high", diz("notification", "SUCCESS"))
lastBeep = nes()
SFX = nes("click", diz(diz(520.0, 0.0, 0.05, "sine", 0.5)), "normal", diz(diz(330.0, 0.0, 0.07, "triangle", 0.9), diz(494.0, 0.045, 0.08, "sine", 0.6)), "coin", diz(diz(988.0, 0.0, 0.07, "sine", 0.7), diz(1319.0, 0.06, 0.16, "sine", 0.7)), "high", diz(diz(523.0, 0.0, 0.12, "triangle", 0.8), diz(659.0, 0.08, 0.12, "triangle", 0.8), diz(784.0, 0.16, 0.14, "triangle", 0.8), diz(1047.0, 0.24, 0.28, "triangle", 0.8)), "error", diz(diz(220.0, 0.0, 0.1, "triangle", 1.0), diz(165.0, 0.09, 0.16, "triangle", 1.0)))
claimedAt = 0.0
uiDirty = false
uiPressed = false
COIN = "<svg class=ic><use href=#i-coin></use></svg>"
VALUE_MULT = nes("dag", 2.8, "beyaz", 5.0, "altin", 15.0, "balik", 1.5, "tavuk", 1.8, "strawberry", 1.2, "flour", 0.8, "milk", 1.5, "sugar", 0.5, "ice", 0.3, "seed", 0.4, "tool", 0.35)
UP_TIER = diz(1.0, 2.5, 5.0, 9.0, 15.0, 24.0)
MERCH = diz("flour", "milk", "sugar", "ice")
BIMG = nes()
QMAX = 10.0
JSIZE = diz("Kısa iş", "Orta iş", "Büyük hedef")
STAMPS = 5.0
JCD = 120000.0
JC = nes("hc", Fn f61@{ a_ -> 
return@f61 ob(GAME, "harvestCount")
Yok }, "land", Fn f62@{ a_ -> 
return@f62 ob(GAME, "totalCells")
Yok }, "rank", Fn f63@{ a_ -> 
return@f63 ob(GAME, "rank")
Yok }, "puan", Fn f64@{ a_ -> 
return@f64 kotlin.math.floor(say(beautyPoints()))
Yok }, "kalp", Fn f65@{ a_ -> 
return@f65 heartSum()
Yok }, "tur", Fn f66@{ a_ -> 
return@f66 say(ob(cm(FISH, "filter", Fn f67@{ a_ -> 
var f: Any? = a_.al(0)
return@f67 ve(ob(f, "kg")) { ob(ob(ob(GAME, "book"), "fish"), ob(f, "n")) }
Yok }), "length"))
Yok })
WANT = diz(diz("cemile", "Kızımın düğünü var", "Sofraya {x} lazım. Misafirler yola çıktı bile."), diz("cemile", "Komşuya ikram", "Yeni taşınan komşuya {x} götüreceğim."), diz("riza", "Ustaların molası", "Çatıda üç kişiyiz. Bize {x} iyi gelir."), diz("riza", "Köprü bitti", "Köprünün son çivisini çaktık. {x} ile kutlayalım."), diz("defne", "Gizli kulüp", "Kulüp toplantısı var, kimseye söyleme. {x} getirir misin?"), diz("defne", "Ağaç ev partisi", "Ağaç evde parti veriyorum. {x} olmadan olmaz."), diz("nuri", "Uzun gece", "Bu gece göldeyim. Yanıma {x} alayım."), diz("nuri", "Eski dostlar", "Balıkçı arkadaşlar gelecek. {x} hazırlar mısın?"), diz("aylin", "Okul gezisi", "Çocuklarla geziye çıkıyoruz. {x} lazım."), diz("aylin", "Yıl sonu gösterisi", "Gösteriden sonra ikram var. {x} yeter mi dersin?"))
FEAST = diz(diz("aylin", "Büyük kermes", "Okulun damı için kermes yapıyoruz. {x} bağışlar mısın?"), diz("cemile", "Köy sofrası", "Bütün köy aynı sofraya oturacak. {x} senden."), diz("riza", "Hasat gecesi", "Meydana masaları kurdum. {x} gelirse gece tamam."))
LIFE_LINES = nes("riza", nes("tamir", diz("Şu çiviyi de çakalım, tamamdır.", "Tahta dediğin kuru olacak.", "Bu kapı gıcırdıyor, yağlarım.", "Sağlam oldu, on yıl gider."), "ort", diz("Belim ağrıdı ama değdi.", "Bir çay olsa da içsek.", "Yapan el, yorulmaz derler.")), "defne", nes("oyun", diz("Yakalayamazsın ki beni!", "Hop, hop, hop!", "Pisi pisi, gel buraya!", "Bak, tek ayakta durabiliyorum!"), "ort", diz("Büyüyünce çilek çiftçisi olacağım.", "Bir tane çilek yesem fark eder misin?", "Ödevimi yaptım, gerçekten!")), "nuri", nes("olta", diz("Şşş, balık ürker.", "Sabreden derviş, balığı görmüş.", "Geldi geldi... kaçtı kerata.", "Bu gölde dev bir sazan var."), "ort", diz("Rüzgâr döndü, balık oynar bugün.", "Eskiden balıklar bu kadardı.", "Göl beni bekler.")), "cemile", nes("tat", diz("Mis gibi kokuyor buralar.", "Reçelin sırrı kısık ateştir.", "Şu çileklerin rengine bak hele.", "Bir kaşık daha şeker ister bu."), "ort", diz("Ninen görse çok sevinirdi.", "Üşütme kendini evladım.", "Akşama börek açacağım, uğra.")), "aylin", nes("oku", diz("Bir sayfa daha, sonra kalkarım.", "Çocuklar bu hikâyeyi çok sevecek.", "Çilek aslında bir meyve değilmiş, biliyor muydun?", "Ne güzel bir sessizlik."), "ort", diz("Yarın sınıfça buraya gelsek mi?", "Defne ödevini yaptı mı acaba?", "Bu manzarayı resmetmeli.")))
LIFE_SEA = diz(diz("Bahar gelmiş, her yer çiçek."), diz("Sıcak bastı, bir gölge bulayım."), diz("Yapraklar ne güzel düşüyor."), diz("Kar tutmuş, dikkat et kayma."))
PAINTS = nes("klasik", nes("name", "Klasik", "c", 0.0, "sw", diz("#b94a34", "#fff4e0", "#4a8f5a")), "lavanta", nes("name", "Lavanta", "c", 60000.0, "r", diz(8282030.0, 10124486.0), "w", 16183291.0, "d", 5980044.0, "a", diz(9069496.0, 13209552.0, 7309001.0), "f", 15260916.0, "sw", diz("#7e5fae", "#f6effb", "#5b3f8c")), "deniz", nes("name", "Deniz", "c", 150000.0, "r", diz(2911902.0, 4166584.0), "w", 16055037.0, "d", 2054790.0, "a", diz(3114680.0, 5223364.0, 2515087.0), "f", 16777215.0, "sw", diz("#2c6e9e", "#f4fafd", "#4fb3c4")), "orman", nes("name", "Orman", "c", 400000.0, "r", diz(4156218.0, 5931592.0), "w", 15985362.0, "d", 7029798.0, "a", diz(5016133.0, 11897404.0, 3107402.0), "f", 12159576.0, "sw", diz("#3f6b3a", "#f3ead2", "#6b4426")), "gunbatimi", nes("name", "Gün Batımı", "c", 1000000.0, "r", diz(14708796.0, 15242570.0), "w", 16769999.0, "d", 12072794.0, "a", diz(15226959.0, 15900733.0, 14239610.0), "f", 16767416.0, "sw", diz("#e0703c", "#ffe3cf", "#b8375a")), "gece", nes("name", "Gece Mavisi", "c", 3000000.0, "r", diz(2437212.0, 3621754.0), "w", 14673138.0, "d", 14725184.0, "a", diz(3095928.0, 14264634.0, 4865926.0), "f", 5595535.0, "sw", diz("#25305c", "#dfe4f2", "#e0b040")), "altin", nes("name", "Hanedan Altını", "c", 12000000.0, "r", diz(14262303.0, 15251772.0), "w", 16775920.0, "d", 10689594.0, "a", diz(14723103.0, 10689594.0, 15777866.0), "f", 15779920.0, "sw", diz("#d9a01f", "#fffaf0", "#a31c3a")))
PAINT_PART = nes("hepsi", "Hepsi", "ev", "Ev", "tesis", "Tesisler", "pazar", "Pazar", "cit", "Çitler")
PT = nes("part", "hepsi", "img", nes(), "on", 0.0)
RACE_CAT = nes("is", diz("Köy işi bitir", 25.0), "sat", diz("Tezgâhta ürün sat", 1.0), "el", diz("Elinle hasat et", 1.0), "pis", diz("Özel tat pişir", 6.0), "misafir", diz("Misafir ağırla, kamyon yükle", 20.0), "hayvan", diz("Balık tut, hayvan besle", 6.0))
RACE_DAY = diz("hepsi", "sat", "el", "is", "pis", "hayvan", "misafir")
RACERS = diz(diz("nuri", "Balıkçı Nuri", 0.62), diz("defne", "Defne", 0.34), diz("riza", "Rıza Usta", 0.88), diz("aylin", "Aylin Öğretmen", 0.5), diz("cemile", "Cemile Teyze", 1.02), diz("", "Muhtar Kâzım", 1.18), diz("", "Bakkal Fatma", 0.75), diz("", "Çoban Yusuf", 0.22), diz("", "Değirmenci Hasan", 0.42))
RACE_PRIZE = diz(5.0, 3.5, 2.5, 1.5, 1.5, 1.5, 0.8, 0.8, 0.8, 0.8)
RACE_GIFT = diz(diz("altin", 0.0), diz("sat"), diz("altin", 1.0), diz("tesis"))
CITY = nes("bursa", nes("n", "Bursa", "dn", "Bursa'dan", "x", 62.6, "y", 50.9, "lx", 6.0, "ly", 14.0, "c", 1000000.0, "dk", 10.0, "g", nes("jam", 40.0), "s", "Kestane Şekeri Kutusu", "b", "Tesisler %6 çabuk üretir"), "izmir", nes("n", "İzmir", "dn", "İzmir'den", "x", 31.5, "y", 90.7, "lx", 5.0, "ly", 11.0, "c", 2000000.0, "dk", 15.0, "g", nes("strawberry_milk", 40.0), "s", "Boyoz Tepsisi", "b", "Tezgâhta her şey %5 pahalı"), "ankara", nes("n", "Ankara", "dn", "Ankara'dan", "x", 127.4, "y", 56.7, "lx", 7.0, "ly", 3.0, "c", 3500000.0, "dk", 20.0, "g", nes("jam", 40.0, "juice", 40.0), "s", "Tiftik Atkı", "b", "Tarla yardımcıları %15 hızlı"), "antalya", nes("n", "Antalya", "dn", "Antalya'dan", "x", 92.3, "y", 122.6, "lx", 7.0, "ly", 4.0, "c", 6000000.0, "dk", 30.0, "g", nes("juice", 40.0, "icecream", 20.0), "s", "Portakal Fidanı", "b", "Çilek %8 çabuk büyür"), "trabzon", nes("n", "Trabzon", "dn", "Trabzon'dan", "x", 244.5, "y", 34.4, "lx", (-18.0), "ly", 15.0, "c", 9000000.0, "dk", 40.0, "g", nes("pie", 40.0), "s", "Bakır Kazan", "b", "Mutfak %20 çabuk pişirir"), "antep", nes("n", "Gaziantep", "dn", "Gaziantep'ten", "x", 204.9, "y", 121.1, "lx", (-20.0), "ly", (-8.0), "c", 13000000.0, "dk", 50.0, "g", nes("pie", 30.0, "candy", 40.0), "s", "Baklava Tepsisi", "b", "Özel tatlar %15 pahalı"), "konya", nes("n", "Konya", "dn", "Konya'dan", "x", 121.4, "y", 103.1, "lx", 7.0, "ly", 3.0, "c", 18000000.0, "dk", 60.0, "g", nes("tatli", 20.0, "icecream", 30.0), "s", "Çini Tabak", "b", "Kazandığın XP %10 artar"), "istanbul", nes("n", "İstanbul", "dn", "İstanbul'dan", "x", 61.6, "y", 30.8, "lx", 7.0, "ly", (-3.0), "c", 25000000.0, "dk", 90.0, "g", nes("dturta", 12.0, "tatli", 20.0, "candy", 40.0), "s", "Lale Vazosu", "b", "Tezgâhta her şey %10 pahalı"))
CIDS = genel("Object.keys", CITY)
YOL_SVG = "M11.1 40.5L16.2 16.9L27.4 9.7L44.5 10.1L47 20.3L62.4 27.7L83.8 28.6L102.6 24.1L118 14.6L136.8 9.7L165 7.9L169.3 17.3L186.4 25.4L201.8 30.4L222.3 33.8L244.5 32.2L259.9 29.9L275.3 20.9L292.4 22.5L308.7 29.3L312.9 51.8L330.9 61.9L323.2 91.1L329.2 112.5L321.5 119.9L290.7 119.9L266.8 120.8L232.6 129.4L206.9 129.8L193.2 127.1L190.7 140.6L183.8 148.5L177.8 138.4L183.8 125.3L173.6 132.1L157.3 127.1L145.4 140.6L126.5 144L112.9 133.4L90.6 125.3L86.4 138.8L65 137.9L47.9 129.8L33.3 122.6L30.8 106.9L17.1 93.4L25.7 82.1L22.2 70.9L12 66.4L13.7 54L32.5 45.7L58.1 46.1L68.4 38L54.7 32.6L35.9 33.8L23.1 45.7z"
SF = nes("id", "")
HOME = diz(185.0, 74.0)
DISH = nes("tatli", nes("name", "Reçelli Tatlı", "ing", nes("jam", 2.0, "strawberry_milk", 2.0), "sn", 60.0, "learn", 0.0), "serbet", nes("name", "Dağ Şerbeti", "ing", nes("juice", 3.0, "dag", 3.0), "sn", 90.0, "learn", 80000.0, "m", 1.7), "dturta", nes("name", "Dondurmalı Turta", "ing", nes("pie", 2.0, "icecream", 1.0), "sn", 150.0, "learn", 600000.0), "kadeh", nes("name", "Şekerli Kadeh", "ing", nes("icecream", 2.0, "candy", 3.0), "sn", 180.0, "learn", 1500000.0), "bpasta", nes("name", "Beyaz Pasta", "ing", nes("pie", 2.0, "beyaz", 4.0, "strawberry_milk", 3.0), "sn", 210.0, "learn", 3000000.0, "m", 2.6), "hpasta", nes("name", "Hanedan Pastası", "ing", nes("pie", 3.0, "icecream", 3.0, "candy", 4.0, "altin", 1.0), "sn", 300.0, "learn", 8000000.0, "m", 1.4), "mtart", nes("name", "Mercan Tartı", "ing", nes("pie", 2.0, "mercan", 4.0), "sn", 160.0, "learn", 1200000.0, "m", 1.7), "gkadeh", nes("name", "Gece Kadehi", "ing", nes("icecream", 2.0, "gece", 4.0), "sn", 220.0, "learn", 5000000.0, "m", 1.5))
DISH_IC = nes("tatli", "dtatli", "serbet", "dserbet", "dturta", "dturta", "kadeh", "dkadeh", "bpasta", "dbeyaz", "hpasta", "dhanedan", "mtart", "dmtart", "gkadeh", "dgkadeh")
POT_COST = diz(0.0, 400000.0, 4000000.0)
USTA_MAX = 5.0
CK = nes("g", null, "raf", 0.0)
d129@ for (e129 in anahtarlar(DISH)) {
var k: Any? = e129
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
}
