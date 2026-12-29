// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri7() {
AU = nes("on", false, "step", 0.0, "next", 0.0, "song", 0.0, "bar", 0.0)
isMusicPlaying = false
STAFF = nes("jam_factory", nes("t", nes("name", "Cevat", "cost", 4000.0, "o", nes("shirt", 11878970.0, "pants", 4147804.0, "hat", 14267498.0)), "p", nes("name", "Hatice", "cost", 15000.0, "o", nes("shirt", 15986920.0, "pants", 8010578.0, "hair", 5911328.0, "bun", 1.0, "apron", 14239338.0))), "milk_factory", nes("t", nes("name", "Yusuf", "cost", 40000.0, "o", nes("shirt", 6000580.0, "pants", 4866098.0, "hair", 2759186.0, "beard", 2759186.0)), "p", nes("name", "Gülsüm", "cost", 100000.0, "o", nes("shirt", 16169160.0, "pants", 4872826.0, "hair", 9062946.0, "tails", 1.0, "apron", 16777215.0))), "juice_bar", nes("t", nes("name", "Emre", "cost", 50000.0, "o", nes("shirt", 15764010.0, "pants", 3493995.0, "hair", 2038298.0, "skin", 13209442.0)), "p", nes("name", "Selin", "cost", 125000.0, "o", nes("shirt", 8042056.0, "pants", 5916210.0, "hair", 14263634.0, "long", 1.0, "apron", 16766042.0))), "bakery", nes("t", nes("name", "Kadir", "cost", 80000.0, "o", nes("shirt", 9071178.0, "pants", 4144966.0, "hat", 12169898.0)), "p", nes("name", "Osman Usta", "cost", 200000.0, "o", nes("shirt", 16777215.0, "pants", 5923952.0, "hair", 7031346.0, "beard", 7031346.0, "toque", 1.0, "apron", 15326400.0))), "icecream_shop", nes("t", nes("name", "Deniz", "cost", 200000.0, "o", nes("shirt", 5226680.0, "pants", 15787730.0, "hair", 11879215.0)), "p", nes("name", "Melis", "cost", 500000.0, "o", nes("shirt", 13214440.0, "pants", 5917306.0, "hair", 3810328.0, "bun", 1.0, "glass", 1.0, "apron", 16777215.0))), "candy_factory", nes("t", nes("name", "Hakan", "cost", 600000.0, "o", nes("shirt", 10108810.0, "pants", 3095370.0, "hat", 14711472.0)), "p", nes("name", "Şirin", "cost", 1500000.0, "o", nes("shirt", 16748469.0, "pants", 9060202.0, "hair", 14263634.0, "tails", 1.0, "apron", 16773366.0))))
ROLE = nes("t", nes("name", "Tedarikçi", "key", "autoCollect", "desc", "Çıkan ürünü çantana taşır, depo dolmaz."), "p", nes("name", "Üretimci", "key", "auto", "desc", "Malzeme oldukça üretimi kendisi başlatır."))
SFACE = nes()
COATS = diz("Sarman", "Gri tekir", "Kara", "Pamuk", "Krem", "Üç renk")
CAT_NAMES = diz("Tarçın", "Duman", "Zeytin", "Pamuk", "Bal", "Lokum")
CAT_FOOD = nes("sut", nes("name", "Süt", "ses", "sütü", "love", 4.0, "dk", 6.0, "icon", "milk"), "balik", nes("name", "Balık", "ses", "balığı", "love", 5.0, "dk", 10.0, "icon", "fish"), "tavuk", nes("name", "Tavuk", "ses", "tavuğu", "love", 7.0, "dk", 12.0, "icon", "drum"))
CAT_HEART = diz(10.0, 30.0, 60.0, 100.0, 150.0)
CAT_PERK = diz("Çağırınca yanına gelir", "Karnı daha uzun tok kalır", "Arada sana hediye getirir", "Kargaları daha uzaktan görür", "Karnı açken de karga kovalar, hediyesi ikiye katlanır")
PET_MS = 45000.0
CT = nes("id", 0.0)
CSPOT = nes("sirt", "sırtını", "bas", "başının üstünü", "cene", "çenesinin altını", "govde", "göğsünü")
HEART = "<svg viewBox=\"0 0 24 24\"><path d=\"M12 21C5 15.500 2 12 2 8a5 5 0 0 1 10-1.500A5 5 0 0 1 22 8c0 4-3 7.500-10 13z\" fill=\"currentColor\"/></svg>"
COATC = diz("#e8953f,#b5601c", "#a3a9af,#575e66", "#454147,#1d1b1f", "#ffffff,#ece4d6", "#f1ddb8,#d2b27e", "#fff 34%,#db863e 35% 67%,#3a3230 68%")
NOISE = null
A1 = diz(diz(0.0, 380.0), diz(0.35, 950.0), diz(0.7, 880.0), diz(1.0, 420.0))
A2 = diz(diz(0.0, 1000.0), diz(0.22, 2300.0), diz(0.55, 1550.0), diz(1.0, 850.0))
VOICE = nes("miyav", Fn f891@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
var k: Any? = a_.al(3)
var j: Any? = (0.94 + (rastgele() * 0.14))
var d: Any? = (0.55 + (rastgele() * 0.3))
vMeow(A, o, t, nes("d", d, "tone", (say(k) * say(j)), "v", 0.9, "f1", A1, "f2", A2, "p", (if ((rastgele() < 0.5)) diz(diz(0.0, 480.0), diz(0.25, 730.0), diz(0.6, 660.0), diz(1.0, 420.0)) else diz(diz(0.0, 560.0), diz(0.35, 640.0), diz(0.75, 800.0), diz(1.0, 690.0)))))
Yok }, "aglan", Fn f892@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
var k: Any? = a_.al(3)
return@f892 vMeow(A, o, t, nes("d", (1.0 + (rastgele() * 0.3)), "tone", k, "v", 0.9, "f1", A1, "f2", A2, "p", diz(diz(0.0, 520.0), diz(0.2, 800.0), diz(0.65, 860.0), diz(1.0, 470.0)), "e", diz(diz(0.1, 0.7), diz(0.3, 1.0), diz(0.8, 0.85), diz(1.0, 0.0))))
Yok }, "mik", Fn f893@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
var k: Any? = a_.al(3)
return@f893 vMeow(A, o, t, nes("d", 0.24, "tone", (say(k) * (1.0 + (rastgele() * 0.15))), "v", 0.75, "f1", diz(diz(0.0, 500.0), diz(0.5, 900.0), diz(1.0, 600.0)), "f2", diz(diz(0.0, 1700.0), diz(0.5, 2400.0), diz(1.0, 1800.0)), "p", diz(diz(0.0, 680.0), diz(0.5, 930.0), diz(1.0, 740.0))))
Yok }, "mrrp", Fn f894@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
var k: Any? = a_.al(3)
return@f894 vMeow(A, o, t, nes("d", 0.42, "tone", k, "v", 0.85, "trill", 27.0, "breath", 0.16, "f1", diz(diz(0.0, 420.0), diz(1.0, 800.0)), "f2", diz(diz(0.0, 1100.0), diz(1.0, 2100.0)), "p", diz(diz(0.0, 400.0), diz(0.6, 520.0), diz(1.0, 800.0))))
Yok }, "cik", Fn f895@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
var k: Any? = a_.al(3)
run {
var i: Any? = 0.0
var n: Any? = (4.0 + (rastgele() * 3.0))
d896@ while (kiyas("<", i, n)) {
vMeow(A, o, art(t, (say(i) * 0.115)), nes("d", 0.065, "tone", (say(k) * (1.0 + ((say(i) % 2.0) * 0.06))), "v", 0.7, "breath", 0.3, "f1", diz(diz(0.0, 900.0), diz(1.0, 700.0)), "f2", diz(diz(0.0, 2500.0), diz(1.0, 2000.0)), "p", diz(diz(0.0, 900.0), diz(1.0, 720.0))))
i = say(i) + 1.0
}
}
Yok }, "esne", Fn f897@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
var k: Any? = a_.al(3)
vMeow(A, o, art(t, 0.25), nes("d", 1.2, "tone", k, "v", 0.45, "breath", 0.5, "f1", diz(diz(0.0, 500.0), diz(0.4, 1050.0), diz(1.0, 450.0)), "f2", diz(diz(0.0, 1500.0), diz(0.4, 1700.0), diz(1.0, 900.0)), "p", diz(diz(0.0, 760.0), diz(0.4, 640.0), diz(1.0, 360.0))))
vNoise(A, o, t, 1.5, 1800.0, 700.0, 1.2, 0.5)
Yok }, "yala", Fn f898@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
return@f898 vNoise(A, o, t, 0.13, 2100.0, 3600.0, 1.6, 1.7)
Yok }, "horla", Fn f899@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
vNoise(A, o, t, 1.3, 420.0, 640.0, 1.4, 2.8, 24.0)
vNoise(A, o, art(t, 1.7), 1.2, 900.0, 500.0, 1.4, 1.1)
Yok }, "tara", Fn f900@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
return@f900 vNoise(A, o, t, 0.2, 1700.0, 3000.0, 0.9, 1.1)
Yok }, "pat", Fn f901@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
return@f901 vNoise(A, o, t, 0.11, 480.0, 260.0, 1.0, 3.0)
Yok }, "ye", Fn f902@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
vNoise(A, o, t, 0.07, 1500.0, 900.0, 1.2, 2.2)
vNoise(A, o, art(t, 0.09), 0.06, 2600.0, 1500.0, 1.5, 1.4)
Yok }, "tis", Fn f903@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
vNoise(A, o, t, 0.85, 5200.0, 3300.0, 0.7, 1.1)
vNoise(A, o, t, 0.5, 1900.0, 1300.0, 1.5, 0.4)
Yok }, "homur", Fn f904@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
var k: Any? = a_.al(3)
return@f904 vMeow(A, o, t, nes("d", 0.8, "tone", (say(k) * 0.42), "v", 0.8, "trill", 31.0, "breath", 0.35, "f1", diz(diz(0.0, 420.0), diz(1.0, 380.0)), "f2", diz(diz(0.0, 1100.0), diz(1.0, 900.0)), "p", diz(diz(0.0, 420.0), diz(0.5, 500.0), diz(1.0, 380.0))))
Yok }, "zil", Fn f905@{ a_ -> 
var A: Any? = a_.al(0)
var o: Any? = a_.al(1)
var t: Any? = a_.al(2)
d906@ for (e906 in yinele(diz(diz(2637.0, 0.3), diz(3951.0, 0.2), diz(5274.0, 0.1)))) {
val p907: Any? = e906
var f: Any? = sira(p907, 0)
var v: Any? = sira(p907, 1)
var s: Any? = cm(A, "createOscillator")
var g: Any? = cm(A, "createGain")
ata(ob(s, "frequency"), "value", (say(f) * (1.0 + (rastgele() * 0.01))))
cm(ob(g, "gain"), "setValueAtTime", v, t)
cm(ob(g, "gain"), "exponentialRampToValueAtTime", 0.001, art(t, 0.28))
cm(s, "connect", g)
cm(g, "connect", o)
cm(s, "start", t)
cm(s, "stop", art(t, 0.3))
}
Yok })
sayT = nes()
PR = null
CTRAIT = diz("Uykucu", "Oyuncu", "Meraklı", "Konuşkan")
CTRAITT = diz("Fırsat buldukça uyur", "Yumağının peşini bırakmaz", "Kelebekleri kovalar", "Her şeye miyavlar")
ACTT = nes("sleep", "Uyuyor, usulca okşa", "turn", "Sırtını okşa", "flop", "Yan yattı, keyfi yerinde", "sirt", "Göbeğini açtı, sevmeni bekliyor", "gez", "Odada geziniyor", "gerin", "Geriniyor", "groom", "Patisini temizliyor", "window", "Dışarıyı izliyor", "play", "Yumağıyla oynuyor", "fly", "Kelebek gördü", "yawn", "Esniyor", "tilt", "Seni dinliyor", "beg", "Acıktım diyor")
CACC = diz(diz("Takısız", 0.0), diz("Zilli tasma", 2000.0), diz("Papyon", 6000.0), diz("Çiçek tacı", 15000.0), diz("Çilek şapka", 40000.0), diz("Atkı", 10000.0), diz("Kral tacı", 250000.0))
ACC_ORD = diz(0.0, 1.0, 2.0, 5.0, 3.0, 4.0, 6.0)
EYES = diz(diz("Yeşil", "#9ccc4a"), diz("Kehribar", "#f0b52e"), diz("Mavi", "#4fb0e0"), diz("Bakır", "#cf7a30"), diz("Turkuaz", "#35c4ae"), diz("Gümüş", "#aab7c2"), diz("İki renk", "#4fb0e0 50%, #f0b52e 50%"))
NEED = diz(diz("karin", "fish", "Karnı", "Besle sekmesinden yemek ver"), diz("e", "bolt", "Enerjisi", "Uyuyunca dolar, oyun oynadıkça azalır"), diz("f", "paw", "Eğlencesi", "Oyna sekmesinden oyun seç"), diz("c", "broom", "Temizliği", "Bakım sekmesinden tüylerini tara"))
CPLAY = nes("lazer", nes("n", "Lazer", "d", "Işığı gezdir, yakalasın", "h", "Parmağını yerde gezdir", "u", "yakalama"), "tuy", nes("n", "Tüylü olta", "d", "Havada salla, zıplasın", "h", "Tüyü kaldır, zıplasın", "u", "kapma"), "top", nes("n", "Yumak at", "d", "Fırlat, getirsin", "h", "Yumağı ileri fırlat", "u", "getirme"), "kutu", nes("n", "Hangi kutuda", "d", "Saklansın, bul", "h", "Kediyi takip et", "u", "doğru"))
CPIC = nes("lazer", "<ellipse cx=\"44\" cy=\"40\" rx=\"15\" ry=\"5\" fill=\"#ff3b3b\" opacity=\".3\"/><ellipse cx=\"44\" cy=\"40\" rx=\"6\" ry=\"2.500\" fill=\"#ff2a2a\"/><path d=\"M14 12l30 28\" stroke=\"#ff4a4a\" stroke-width=\"2.500\"/><rect x=\"2\" y=\"2\" width=\"20\" height=\"9\" rx=\"4\" transform=\"rotate(40 8 8)\" fill=\"#4a5a66\"/>", "tuy", "<path d=\"M6 44L40 8\" stroke=\"#9a6a3a\" stroke-width=\"3.500\"/><path d=\"M40 8q12 6 8 16\" stroke=\"#fff\" stroke-width=\"1.500\" fill=\"none\"/><path d=\"M48 23c-9 4-10 15-5 22 7-4 11-14 5-22z\" fill=\"#ff5a7d\"/><path d=\"M48 23c9 2 13 11 10 19-8-2-13-10-10-19z\" fill=\"#ffc531\"/>", "top", "<circle cx=\"34\" cy=\"28\" r=\"16\" fill=\"#f0a53c\"/><path d=\"M19 24q16-10 30 0M19 32q15-10 30 2M26 14q12 12 6 30M40 13q-12 12-4 30\" stroke=\"#c97f1c\" stroke-width=\"2.200\" fill=\"none\"/><path d=\"M4 42q12 6 20-1\" stroke=\"#f0a53c\" stroke-width=\"2.500\" fill=\"none\"/>", "kutu", "<path d=\"M10 20h44v26H10z\" fill=\"#d3a266\"/><path d=\"M7 14h50v8H7z\" fill=\"#b98a50\"/><path d=\"M29 22h6v24h-6z\" fill=\"#e8c591\"/><path d=\"M18 14l4-11 7 7h7l6-7 4 11z\" fill=\"#8f959c\"/><circle cx=\"27\" cy=\"12\" r=\"1.800\" fill=\"#1c1c1c\"/><circle cx=\"38\" cy=\"12\" r=\"1.800\" fill=\"#1c1c1c\"/>")
LUL = diz(diz(0.0, 76.0), diz(0.5, 79.0), diz(1.0, 83.0), diz(2.0, 81.0), diz(2.5, 79.0), diz(3.0, 76.0), diz(4.0, 74.0), diz(4.5, 76.0), diz(5.0, 79.0), diz(6.0, 76.0), diz(8.0, 72.0), diz(8.5, 76.0), diz(9.0, 79.0), diz(10.0, 78.0), diz(10.5, 76.0), diz(11.0, 74.0), diz(12.0, 71.0), diz(12.5, 74.0), diz(13.0, 76.0), diz(14.0, 76.0))
LBASS = diz(diz(0.0, 52.0), diz(2.0, 57.0), diz(4.0, 50.0), diz(6.0, 52.0), diz(8.0, 48.0), diz(10.0, 50.0), diz(12.0, 47.0), diz(14.0, 52.0))
LG = null
MASTER = diz("Acemi", "Çırak", "Kalfa", "Usta", "Büyük Usta")
MASTER_N = nes("tarla", diz(0.0, 400.0, 2500.0, 9000.0, 25000.0), "temiz", diz(0.0, 40.0, 150.0, 400.0, 900.0), "fab", diz(0.0, 60.0, 250.0, 800.0, 2000.0))
TRAIT = nes("hizli", diz("Eli Çabuk", 4.0, "%{n} daha hızlı çalışır"), "tohum", diz("Tutumlu", 3.0, "%{n} ihtimalle tohum harcamadan eker"), "bereket", diz("Bereketli El", 3.0, "%{n} ihtimalle fazladan 1 çilek toplar"), "titiz", diz("Titiz", 12.0, "Temizlikte %{n} fazla altın bulur"), "merak", diz("Meraklı", 10.0, "İşinden %{n} fazla XP kazandırır"), "cift", diz("Becerikli", 1.5, "%{n} ihtimalle çift ürün çıkarır"), "idare", diz("İsraf Etmez", 2.0, "%{n} ihtimalle malzeme harcamaz"), "bahsis", diz("Güler Yüzlü", 3.0, "%{n} ihtimalle bahşiş alır"), "sans", diz("Şanslı", 3.0, "%{n} ihtimalle yolda tohum bulur"))
BORN = nes("ekici", diz("hizli", "tohum", "merak"), "toplayici", diz("hizli", "bereket", "merak"), "temizlikci", diz("hizli", "titiz", "merak"), "jam_factory_t", diz("bahsis", "sans", "merak"), "jam_factory_p", diz("cift", "hizli", "idare"), "milk_factory_t", diz("sans", "bahsis", "merak"), "milk_factory_p", diz("idare", "cift", "hizli"), "juice_bar_t", diz("merak", "bahsis", "sans"), "juice_bar_p", diz("hizli", "cift", "idare"), "bakery_t", diz("bahsis", "merak", "sans"), "bakery_p", diz("cift", "idare", "hizli"), "icecream_shop_t", diz("sans", "merak", "bahsis"), "icecream_shop_p", diz("hizli", "idare", "cift"), "candy_factory_t", diz("bahsis", "sans", "merak"), "candy_factory_p", diz("idare", "hizli", "cift"))
WK = nes("k", "")
W = nes("tab", "sapka", "pv", null, "pick", null, "yaw", 1.0)
TH = nes()
SOFT = diz("Yetersiz", "Eksik", "Depo Dolu", "Meşgul", "Eksik Ürün", "Depoyu Yükselt")
SHOTS = nes()
CIMG = nes()
flying = 0.0
OBSTACLES_DB = nes("cali", nes("name", "Çalı", "size", diz(1.0, 1.0), "sn", 15.0, "fiyat", 0.5, "xp", 3.0, "start", 11.0, "h", 1.1), "tas", nes("name", "Taş", "size", diz(1.0, 1.0), "sn", 30.0, "fiyat", 1.0, "xp", 6.0, "start", 9.0, "h", 0.9), "kutuk", nes("name", "Kütük", "size", diz(1.0, 1.0), "sn", 45.0, "fiyat", 1.2, "xp", 8.0, "start", 7.0, "h", 0.8), "kalas", nes("name", "Kalas Yığını", "size", diz(2.0, 1.0), "sn", 60.0, "fiyat", 1.6, "xp", 12.0, "start", 6.0, "h", 1.1), "agac", nes("name", "Ağaç", "size", diz(2.0, 2.0), "sn", 120.0, "fiyat", 3.0, "xp", 25.0, "start", 7.0, "h", 4.6), "kaya", nes("name", "Büyük Kaya", "size", diz(2.0, 2.0), "sn", 300.0, "fiyat", 6.0, "xp", 60.0, "start", 5.0, "h", 2.0), "hazine", nes("name", "Gömülü Hazine", "size", diz(1.0, 1.0), "sn", 25.0, "fiyat", 0.0, "xp", 150.0, "start", 0.0, "h", 1.2))
}
