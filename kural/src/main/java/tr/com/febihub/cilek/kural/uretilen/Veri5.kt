// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri5() {
ata(SFX, "nib", diz(diz(620.0, 0.0, 0.04, "sine", 0.4)))
ata(HAPTIC, "reel", 4.0)
ata(HAPTIC, "nib", 8.0)
fish = null
PD = nes("W", 0.0, "H", 0.0, "c", null, "inp", nes("d", false, "x", 0.0, "y", 0.0), "P", diz(), "tx", diz())
FPIC = nes()
SKY = diz(diz("#8fd3f4", "#eaf7ee", "#7fb77a", "#a9d18e"), diz("#6cc3f5", "#fff4d6", "#6fae5f", "#9ccb74"), diz("#f0b483", "#fdebc9", "#b9793f", "#dba15a"), diz("#a9c4da", "#f2f7fa", "#c5d5df", "#e6eef2"))
FRIEND_LVL = nes("cemile", 1.0, "riza", 2.0, "defne", 3.0, "nuri", 4.0, "aylin", 5.0)
RQ = nes("lvl", Fn f392@{ a_ -> 
var n: Any? = a_.al(0)
return@f392 nes("t", ("Çiftlik seviyesi " + yaz(n)), "v", ob(GAME, "areaLvl"), "n", n)
Yok }, "tesis", Fn f393@{ a_ -> 
var n: Any? = a_.al(0)
return@f393 nes("t", ("" + yaz(n) + " tesis kur"), "v", say(ob(genel("Object.keys", ob(GAME, "producers")), "length")), "n", n)
Yok }, "sv", Fn f394@{ a_ -> 
var id: Any? = a_.al(0)
var n: Any? = a_.al(1)
return@f394 nes("t", ("" + yaz(ob(cm(BUILDINGS_DB, "find", Fn f395@{ a_ -> 
var b: Any? = a_.al(0)
return@f395 es(ob(b, "id"), id)
Yok }), "name")) + " Sv. " + yaz(n)), "v", (if (dogru(ob(ob(GAME, "producers"), id))) ob(ob(ob(GAME, "producers"), id), "level") else 0.0), "n", n)
Yok }, "engel", Fn f396@{ a_ -> 
var n: Any? = a_.al(0)
return@f396 nes("t", ("" + yaz(n) + " engel kaldır"), "v", ob(ob(GAME, "stats"), "obstacles"), "n", n)
Yok }, "besle", Fn f397@{ a_ -> 
var n: Any? = a_.al(0)
return@f397 nes("t", ("Hayvanları " + yaz(n) + " kez besle"), "v", ob(ob(GAME, "stats"), "feeds"), "n", n)
Yok }, "karga", Fn f398@{ a_ -> 
var n: Any? = a_.al(0)
return@f398 nes("t", ("" + yaz(n) + " karga kovala"), "v", ob(ob(GAME, "stats"), "crows"), "n", n)
Yok }, "guzel", Fn f399@{ a_ -> 
var n: Any? = a_.al(0)
return@f399 nes("t", ("" + yaz(n) + " güzellik puanı"), "v", kotlin.math.floor(say(beautyPoints())), "n", n)
Yok }, "balik", Fn f400@{ a_ -> 
var n: Any? = a_.al(0)
return@f400 nes("t", ("" + yaz(n) + " balık tut"), "v", ob(ob(GAME, "stats"), "fish"), "n", n)
Yok }, "harita", Fn f401@{ a_ -> 
return@f401 nes("t", "Hazine haritasını tamamla", "v", (if ((dogru(ob(ob(GAME, "stats"), "treasure")) || dogru(ob(ob(GAME, "stats"), "maps")))) 4.0 else ob(ob(GAME, "book"), "map")), "n", 4.0)
Yok }, "hazine", Fn f402@{ a_ -> 
return@f402 nes("t", "Gömülü hazineyi bul", "v", ob(ob(GAME, "stats"), "treasure"), "n", 1.0)
Yok }, "mektup", Fn f403@{ a_ -> 
var n: Any? = a_.al(0)
return@f403 nes("t", ("" + yaz(n) + " kayıp mektup bul"), "v", say(ob(ob(ob(GAME, "book"), "letters"), "length")), "n", n)
Yok }, "mevsim", Fn f404@{ a_ -> 
var n: Any? = a_.al(0)
return@f404 nes("t", ("" + yaz(n) + " mevsim geçir"), "v", ob(ob(GAME, "stats"), "seasons"), "n", n)
Yok }, "altin", Fn f405@{ a_ -> 
var n: Any? = a_.al(0)
return@f405 nes("t", ("" + yaz(n) + " altın çilek yetiştir"), "v", ob(ob(GAME, "stats"), "k_altin"), "n", n)
Yok })
HEART_REQ = nes("cemile", diz(Fn f406@{ a_ -> 
return@f406 diz(cm(RQ, "lvl", 3.0))
Yok }, Fn f407@{ a_ -> 
return@f407 diz(cm(RQ, "lvl", 5.0), cm(RQ, "sv", "jam_factory", 5.0))
Yok }, Fn f408@{ a_ -> 
return@f408 diz(cm(RQ, "lvl", 7.0), cm(RQ, "tesis", 3.0))
Yok }, Fn f409@{ a_ -> 
return@f409 diz(cm(RQ, "lvl", 8.0), cm(RQ, "altin", 5.0))
Yok }), "riza", diz(Fn f410@{ a_ -> 
return@f410 diz(cm(RQ, "lvl", 4.0))
Yok }, Fn f411@{ a_ -> 
return@f411 diz(cm(RQ, "lvl", 6.0), cm(RQ, "engel", 20.0))
Yok }, Fn f412@{ a_ -> 
return@f412 diz(cm(RQ, "tesis", 4.0))
Yok }, Fn f413@{ a_ -> 
return@f413 diz(cm(RQ, "tesis", 6.0))
Yok }), "defne", diz(Fn f414@{ a_ -> 
return@f414 diz(cm(RQ, "lvl", 4.0), cm(RQ, "besle", 1.0))
Yok }, Fn f415@{ a_ -> 
return@f415 diz(cm(RQ, "lvl", 6.0), cm(RQ, "besle", 8.0))
Yok }, Fn f416@{ a_ -> 
return@f416 diz(cm(RQ, "lvl", 7.0), cm(RQ, "guzel", 40.0))
Yok }, Fn f417@{ a_ -> 
return@f417 diz(cm(RQ, "lvl", 8.0), cm(RQ, "karga", 20.0))
Yok }), "nuri", diz(Fn f418@{ a_ -> 
return@f418 diz(cm(RQ, "lvl", 5.0), cm(RQ, "balik", 3.0))
Yok }, Fn f419@{ a_ -> 
return@f419 diz(cm(RQ, "lvl", 6.0), cm(RQ, "balik", 8.0))
Yok }, Fn f420@{ a_ -> 
return@f420 diz(cm(RQ, "lvl", 7.0), cm(RQ, "harita"))
Yok }, Fn f421@{ a_ -> 
return@f421 diz(cm(RQ, "lvl", 8.0), cm(RQ, "hazine"))
Yok }), "aylin", diz(Fn f422@{ a_ -> 
return@f422 diz(cm(RQ, "lvl", 6.0))
Yok }, Fn f423@{ a_ -> 
return@f423 diz(cm(RQ, "lvl", 6.0), cm(RQ, "mektup", 3.0))
Yok }, Fn f424@{ a_ -> 
return@f424 diz(cm(RQ, "lvl", 7.0), cm(RQ, "mevsim", 8.0))
Yok }, Fn f425@{ a_ -> 
return@f425 diz(cm(RQ, "lvl", 8.0), cm(RQ, "mektup", 8.0))
Yok }))
UNLOCKS = nes("2", "Rıza Usta ve yardımcılar", "3", "Defne, kargalar, korkuluk, kedi evi ve kayıp mektuplar", "4", "Bereketli toprak (her hasatta 2 çilek), Balıkçı Nuri, balık göleti ve tavuk kümesi", "5", "Aylin Öğretmen, mevsim şenlikleri ve sera", "6", "Usta Mutfağı, Bereketli toprak (her hasatta 3 çilek), Dağ çileği ve kamyon siparişi", "7", "Fidanlık, beyaz çilek ve arı kovanı", "8", "Sefer kervanı, Bereketli toprak (her hasatta 4 çilek)", "9", "Üçüncü ocak", "10", "Altıncı raf")
INTROS = nes("2", nes("s", diz(diz("riza", "Kolay gelsin. Ben Rıza, köyün marangozuyum. Bu çiftliğin çatısını ben çakmıştım."), diz("riza", "Tek başına yetişemezsin bu kadar işe. Köyden sana yardımcı bulurum. Ekip düğmesine bak."), diz("riza", "Al şu parayı da, ilk yardımcının masrafına say.")), "g", Fn f427@{ a_ -> 
addMoney(400.0)
return@f427 "400 altın"
Yok }), "3", nes("s", diz(diz("defne", "Hey! Çileklerine kargalar göz koymuş, gördüm! Ben Defne."), diz("defne", "Dokunursan kaçarlar. Korkuluk da dikebilirsin. Ama en iyisi kedi, balık verince hepsini kovalar!"), diz("defne", "Bir de engellerin altına iyi bak. Zehra Nine toprağa bir şeyler gömermiş, dedem söyledi.")), "g", Fn f428@{ a_ -> 
addMoney(1500.0)
return@f428 "Korkuluk için 1.500 altın"
Yok }), "4", nes("s", diz(diz("nuri", "Selamünaleyküm. Bana Balıkçı Nuri derler. Bu vadinin göletini ninenle birlikte kazmıştık."), diz("nuri", "Yenisini kur, balığı benden. Tuttuğunu kediye ver, tavuğa ver, ikisi de işine yarar.")), "g", Fn f429@{ a_ -> 
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), 5.0))
return@f429 "5 balık"
Yok }), "5", nes("s", diz(diz("aylin", "Merhaba, ben Aylin. Köy okulunun öğretmeniyim."), diz("aylin", "Köylü eskiden her mevsimin sonunda küçük bir yarışma yaparmış. Onu yeniden başlatıyoruz, sen de katıl."), diz("aylin", "Bu arada kış sert geçer buralarda. Tarlalarının yanına bir sera iyi olur.")), "g", Fn f430@{ a_ -> 
ata(ob(GAME, "inventory"), "seed", art(ob(ob(GAME, "inventory"), "seed"), 20.0))
return@f430 "20 tohum"
Yok }), "6", nes("s", diz(diz("cemile", "Evladım, yukarı yamaçtan sana bir şey getirdim. Dağ çileği tohumu."), diz("cemile", "Küçüktür ama kokusu bütün odayı sarar. En çok sonbaharı sever."), diz("cemile", "Adın duyuldu artık. Şehirden kamyon da gelecekmiş, büyük sipariş isterlermiş.")), "g", Fn f431@{ a_ -> 
ata(ob(GAME, "seeds"), "dag", art(ob(ob(GAME, "seeds"), "dag"), 8.0))
return@f431 "8 dağ çileği tohumu"
Yok }), "7", nes("s", diz(diz("aylin", "Okulun eski dolabında ninenin kuru bitki defterini buldum. Arasında beyaz çilek tohumları vardı."), diz("zehra", "\"Beyazı kışa sakla. Herkes üşürken o tatlanır.\""), diz("aylin", "Yanına bir de arı kovanı koyarsan tarlaların şenlenir.")), "g", Fn f432@{ a_ -> 
ata(ob(GAME, "seeds"), "beyaz", art(ob(ob(GAME, "seeds"), "beyaz"), 8.0))
return@f432 "8 beyaz çilek tohumu"
Yok }), "8", nes("s", diz(diz("nuri", "Ninenin eski kervan arabasını ahırda buldum. Tekerleğini yağladım, yola hazır."), diz("nuri", "Sefer düğmesinden şehirlere mal gönder. Her şehir sana kalıcı bir şey kazandırır.")), "g", Fn f433@{ a_ -> 
addMoney(100000.0)
return@f433 "Yol masrafı için 100.000 altın"
Yok }), "9", nes("s", diz(diz("cemile", "Mutfağa bir ocak daha sığdırdık evladım. Üç tencere birden kaynar artık."), diz("cemile", "Köylü ustalık isteyen tatları da sormaya başladı. Rağbete bak, ona göre pişir.")), "g", Fn f434@{ a_ -> 
ata(ob(GAME, "seeds"), "altin", art(ob(ob(GAME, "seeds"), "altin"), 4.0))
return@f434 "4 altın çilek tohumu"
Yok }), "10", nes("s", diz(diz("riza", "Tezgâhına bir raf daha çaktım. Bundan sonrası için vadide tahta kalmadı!"), diz("cemile", "Zehra görseydi gözleri dolardı. Bu çiftlik artık vadinin en büyüğü.")), "g", Fn f435@{ a_ -> 
addMoney(1500000.0)
return@f435 "1.500.000 altın"
Yok }))
NEWS_IC = diz(diz("Rıza", "@riza"), diz("Defne", "@defne"), diz("Nuri", "@nuri"), diz("Aylin", "@aylin"), diz("yardımcı", "user"), diz("karga", "crow"), diz("korkuluk", "#korkuluk"), diz("kedi evi", "#kedievi"), diz("mektup", "scroll"), diz("gölet", "#golet"), diz("mutfağı", "#mutfak"), diz("ocak", "#mutfak"), diz("raf", "shop"), diz("sefer", "truck"), diz("fidanlık", "#fidanlik"), diz("kümes", "#kumes"), diz("şenlik", "tent"), diz("sera", "#sera"), diz("Dağ çileği", "bdag"), diz("kamyon", "truck"), diz("Beyaz", "bbeyaz"), diz("kovan", "#kovan"))
NFACE = nes()
introT = 0.0
LETTERS = nes("1", diz("zehra", "Halil, bu mektubu da gömüyorum. Postaya verecek cesaretim yok, toprağa var."), "2", diz("zehra", "Bugün senin tarlanda ot bitti. Yolmadım. Belki kızar da gelirsin diye bekledim. Gelmedin, ben yoldum."), "3", diz("zehra", "Altın çileği kim buldu diye sordular yine. Bu sefer \"Halil\" dedim. Kimse inanmadı. Sen olsan gülerdin."), "4", diz("zehra", "Rıza'ya ilk çekicini verdim. Eli sana benziyor, acele ediyor. Sabrı artık benden öğrenecek."), "5", diz("zehra", "Köyde bir bebek doğdu, adını Defne koydular. Şenliği hiç görmeden büyüyecek. Buna ikimizin de hakkı yoktu."), "6", diz("zehra", "Yazın torunum geldi. Çilekleri ezmeden topladı. Çiftliği ona bırakacağım Halil. Bizim yapamadığımızı belki o yapar."), "7", diz("halil", "Zehra, \"çileğin yarısı senin, yarısı benim\" dedim, yanlış dedim. Hepsi ikimizindi. Yüzüne söyleyemediğim için suya söylüyorum."), "8", diz("ikisi", "Hazine arıyorsan yanlış yeri kazdın. Hazine yukarıda, ayağının bastığı toprakta. Yine de emeğine sayalım diye biraz altın bıraktık. İlk şenliğin yılı."))
FIND_SEQ = diz("L1", "M", "L2", "M", "L3", "M", "L4", "M", "L5", "L6")
BOOK_SETS = nes("fish", nes("name", "Balıklar", "rw", "Balıkçı şapkası", "all", Fn f446@{ a_ -> 
return@f446 say(ob(cm(FISH, "filter", Fn f447@{ a_ -> 
var f: Any? = a_.al(0)
return@f447 ob(f, "kg")
Yok }), "length"))
Yok }, "have", Fn f448@{ a_ -> 
return@f448 say(ob(cm(FISH, "filter", Fn f449@{ a_ -> 
var f: Any? = a_.al(0)
return@f449 ve(ob(f, "kg")) { ob(ob(ob(GAME, "book"), "fish"), ob(f, "n")) }
Yok }), "length"))
Yok }, "gold", 25000.0), "berry", nes("name", "Çilekler", "rw", "Çilek bere", "all", Fn f450@{ a_ -> 
return@f450 4.0
Yok }, "have", Fn f451@{ a_ -> 
return@f451 say(ob(cm(diz("cilek", "dag", "beyaz", "altin"), "filter", Fn f452@{ a_ -> 
var k: Any? = a_.al(0)
return@f452 ob(ob(ob(GAME, "book"), "berry"), k)
Yok }), "length"))
Yok }, "gold", 25000.0), "fest", nes("name", "Şenlikler", "rw", "Altın taç", "all", Fn f453@{ a_ -> 
return@f453 4.0
Yok }, "have", Fn f454@{ a_ -> 
return@f454 say(ob(cm(diz(0.0, 1.0, 2.0, 3.0), "filter", Fn f455@{ a_ -> 
var k: Any? = a_.al(0)
return@f455 ve(ob(ob(ob(GAME, "book"), "fest"), k)) { ob(ob(ob(ob(GAME, "book"), "fest"), k), "w") }
Yok }), "length"))
Yok }, "gold", 50000.0), "let", nes("name", "Kayıp Mektuplar", "rw", "Zehra Nine'nin şalı", "all", Fn f456@{ a_ -> 
return@f456 8.0
Yok }, "have", Fn f457@{ a_ -> 
return@f457 say(ob(ob(ob(GAME, "book"), "letters"), "length"))
Yok }, "gold", 50000.0))
WEAR = nes("sapka", nes("name", "Şapka", "l", nes("hasir", diz("Hasır"), "yok", diz("Şapkasız"), "kasket", diz("Kasket", 1500.0), "bere", diz("Bere", 4000.0), "kovboy", diz("Kovboy", 15000.0), "cicek", diz("Çiçek tacı", "Defne ile 3 kalp", Fn f458@{ a_ -> 
return@f458 (bit("|", say(ob(ob(GAME, "hearts"), "defne")), 0.0) >= 3.0)
Yok }), "kova", diz("Balıkçı", "Balık defterini tamamla", Fn f459@{ a_ -> 
return@f459 ob(ob(ob(GAME, "book"), "got"), "fish")
Yok }), "cilek", diz("Çilek bere", "Çilek defterini tamamla", Fn f460@{ a_ -> 
return@f460 ob(ob(ob(GAME, "book"), "got"), "berry")
Yok }), "tac", diz("Altın taç", "Dört şenliği de kazan", Fn f461@{ a_ -> 
return@f461 ob(ob(ob(GAME, "book"), "got"), "fest")
Yok }))), "sac", nes("name", "Saç", "l", nes("kisa", diz("Kısa"), "uzun", diz("Uzun"), "topuz", diz("Topuz"), "orgu", diz("İki yandan"))), "aks", nes("name", "Aksesuar", "l", nes("yok", diz("Yok"), "gozluk", diz("Gözlük", 1200.0), "onluk", diz("Önlük", 2500.0), "atki", diz("Atkı", 4000.0), "sepet", diz("Sırt sepeti", 12000.0), "sal", diz("Zehra'nın şalı", "Bütün mektupları bul", Fn f462@{ a_ -> 
return@f462 ob(ob(ob(GAME, "book"), "got"), "let")
Yok }))), "kesim", nes("name", "Kıyafet", "l", nes("duz", diz("Gömlek"), "tulum", diz("Tulum", 5000.0), "yelek", diz("Yelek", 12000.0))))
COLORS = nes("ust", diz("Üst rengi", diz(14235198.0, 4161461.0, 6265418.0, 16758068.0, 15986920.0, 9068464.0, 14711450.0, 3095370.0)), "alt", diz("Alt rengi", diz(3493995.0, 5916210.0, 4869980.0, 4156242.0, 8010546.0, 14206106.0)), "sacR", diz("Saç rengi", diz(4861727.0, 2038298.0, 9062946.0, 14263634.0, 12169898.0, 11879215.0)), "ten", diz("Ten rengi", diz(15976096.0, 15316108.0, 13209442.0, 10118464.0, 7029808.0)))
SONGS = cm(diz(nes("bpm", 104.0, "root", 60.0, "bell", 0.0, "ch", diz(diz(0.0, 4.0, 7.0), diz((-5.0), (-1.0), 2.0), diz((-3.0), 0.0, 4.0), diz((-7.0), (-3.0), 0.0), diz(0.0, 4.0, 7.0), diz((-5.0), (-1.0), 2.0), diz((-7.0), (-3.0), 0.0), diz((-5.0), (-1.0), 2.0)), "mel", "7 . 4 7 12 . 11 . 11 . 7 . 14 . 11 . 12 . 9 12 16 . 14 . 12 . 9 . 5 . 7 9 7 . 4 7 12 . 16 . 14 . 11 . 7 . 11 14 12 . 9 . 17 . 16 14 14 . . . 11 . . ."), nes("bpm", 116.0, "root", 62.0, "bell", 0.0, "ch", diz(diz(0.0, 4.0, 7.0), diz((-5.0), (-1.0), 2.0), diz((-3.0), 0.0, 4.0), diz((-7.0), (-3.0), 0.0), diz(0.0, 4.0, 7.0), diz((-5.0), (-1.0), 2.0), diz((-7.0), (-3.0), 0.0), diz((-5.0), (-1.0), 2.0)), "mel", "4 4 . 7 . 9 7 . 2 . 7 . 2 . 7 . 9 9 . 12 . 16 12 . 9 . 5 . 4 . 0 . 4 4 . 7 . 9 7 . 11 . 14 . 11 . 7 . 5 . 9 . 12 . 9 . 11 . 14 . 7 . . ."), nes("bpm", 84.0, "root", 57.0, "bell", 0.0, "ch", diz(diz(0.0, 3.0, 7.0), diz((-4.0), 0.0, 3.0), diz(3.0, 7.0, 10.0), diz((-2.0), 2.0, 5.0), diz(0.0, 3.0, 7.0), diz(5.0, 8.0, 12.0), diz((-5.0), (-1.0), 2.0), diz(0.0, 3.0, 7.0)), "mel", "12 . . 10 . . 7 . 8 . . 7 . . 3 . 7 . . 10 . . 7 . 5 . . 2 . . 5 . 12 . . 14 . . 15 . 17 . . 12 . . 8 . 11 . . 7 . . 11 . 12 . . . . . . ."), nes("bpm", 72.0, "root", 64.0, "bell", 1.0, "ch", diz(diz(0.0, 3.0, 7.0), diz((-4.0), 0.0, 3.0), diz(3.0, 7.0, 10.0), diz((-2.0), 2.0, 5.0), diz(0.0, 3.0, 7.0), diz((-4.0), 0.0, 3.0), diz(5.0, 8.0, 12.0), diz((-5.0), (-1.0), 2.0)), "mel", "7 . . . 3 . 7 . 8 . . . 3 . . . 10 . . . 7 . 3 . 5 . . . 2 . . . 7 . . . 12 . 10 . 8 . . . 7 . 3 . 5 . . . 8 . 12 . 11 . . . . . . ."), nes("bpm", 128.0, "root", 62.0, "bell", 0.0, "drum", 1.0, "ch", diz(diz(0.0, 4.0, 7.0), diz(1.0, 5.0, 8.0), diz(0.0, 4.0, 7.0), diz((-2.0), 1.0, 5.0), diz(0.0, 4.0, 7.0), diz(1.0, 5.0, 8.0), diz((-2.0), 1.0, 5.0), diz(0.0, 4.0, 7.0)), "mel", "0 1 4 5 7 . 5 4 5 4 1 5 8 . 5 . 7 8 7 5 4 . 7 . 5 4 1 -2 1 . . . 12 . 10 8 7 . 8 7 8 7 5 4 5 . 8 . 5 4 1 4 5 7 5 1 4 1 0 4 0 . . .")), "map", Fn f463@{ a_ -> 
var s: Any? = a_.al(0)
return@f463 nes(Yay(s), null, "mel", cm(cm(ob(s, "mel"), "split", " "), "map", Fn f464@{ a_ -> 
var x: Any? = a_.al(0)
return@f464 (if (es(x, ".")) null else say(x))
Yok }))
Yok })
}
