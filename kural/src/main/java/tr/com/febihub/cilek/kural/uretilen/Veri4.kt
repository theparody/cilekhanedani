// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri4() {
CO = nes("h", null, "last", 0.0, "el", null)
OB_HIT = nes("cali", 4.0, "tas", 8.0, "kutuk", 10.0, "kalas", 12.0, "agac", 18.0, "kaya", 34.0, "hazine", 7.0)
YUZ = nes("sade", "Sade", "cil", "Çilli", "biyik", "Bıyık", "pala", "Pala bıyık", "sakal", "Sakal", "kirpik", "Kirpik")
BOY = diz("Kısa", "Orta", "Uzun")
YAPI = diz("İnce", "Orta", "Geniş")
MK = nes("on", false, "tab", "yuz", "yaw", 0.0, "cb", null)
layoutMode()
MEL_ALL = cm(genel("Object.keys", KINDS), "filter", Fn f332@{ a_ -> 
var k: Any? = a_.al(0)
return@f332 ob(ob(KINDS, k), "mel")
Yok })
MEL_N = 4.0
FD = nes("a", "", "b", "", "slot", 0.0)
d333@ for (e333 in yinele(MEL_ALL)) {
var k: Any? = e333
ata(ITEMS_INFO, k, nes("icon", ("<svg class=ic><use href=#i-b" + yaz(k) + "></use></svg>"), "name", ob(ob(KINDS, k), "name")))
}
FRIENDS_DB = nes("cemile", nes("name", "Cemile Teyze", "job", "Reçel ustası", "perk", "Reçel ve turta %5 pahalıya satılır", "gift", Fn f343@{ a_ -> 
ata(ob(GAME, "seeds"), "dag", art(ob(ob(GAME, "seeds"), "dag"), 15.0))
return@f343 "15 dağ çileği tohumu"
Yok }), "riza", nes("name", "Rıza Usta", "job", "Köyün marangozu", "perk", "Engeller %20 daha çabuk kalkar", "gift", Fn f344@{ a_ -> 
var m: Any? = (say(marketBase()) * 40.0)
addMoney(m)
return@f344 (yaz(fmtN(m)) + " altın")
Yok }), "defne", nes("name", "Defne", "job", "Kedi sevdalısı", "perk", "Güzellik puanı +10", "gift", Fn f345@{ a_ -> 
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), 12.0))
return@f345 "12 balık"
Yok }), "nuri", nes("name", "Balıkçı Nuri", "job", "Göletin eskisi", "perk", "Olta yemi iki kat çabuk dolar", "gift", Fn f346@{ a_ -> 
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), 15.0))
return@f346 "15 balık"
Yok }), "aylin", nes("name", "Aylin Öğretmen", "job", "Köy okulunun öğretmeni", "perk", "Kazandığın XP %3 artar", "gift", Fn f347@{ a_ -> 
ata(ob(GAME, "seeds"), "beyaz", art(ob(ob(GAME, "seeds"), "beyaz"), 15.0))
return@f347 "15 beyaz çilek tohumu"
Yok }))
STORY_INTRO = diz(diz("cemile", "Hoş geldin evladım. Demek Zehra'nın torunu sensin. Ben Cemile, ninenle kırk yıl reçel kaynattık."), diz("cemile", "Bu vadide eskiden her yıl Büyük Çilek Şenliği olurdu. Otuz yıldır yapılmıyor."), diz("cemile", "Şimdi Kerem Bey diye biri vadiyi satın alıp otel yapmak istiyor. Çiftlik ayakta kalırsa köy de ayakta kalır."), diz("ben", "Ninemin çiftliğini bırakmaya niyetim yok."), diz("cemile", "Aynı onun gibi konuştun. Köylüler ara sıra uğrar, bir şey ister. Gönüllerini hoş tut, bu vadiyi birlikte kurtarırız."))
SCENES = nes("cemile", diz(diz(diz("cemile", "Bu çileklerin kokusu ninenin çilekleri gibi. Yıllardır böylesini bulamamıştım."), diz("cemile", "Zehra her kavanozun altına bir not yazardı. Birkaçı hâlâ kilerimde.")), diz(diz("cemile", "Kavanozun altından çıkan notu getirdim."), diz("zehra", "\"Halil bugün de gelmedi. Şenlik onsuz olmuyor.\""), diz("ben", "Halil kim?"), diz("cemile", "Ninenin ortağıydı. Şenliği birlikte kurmuşlardı. Sonra araları açıldı, vadiden gitti.")), diz(diz("cemile", "Halil ile Zehra bir çilek yüzünden küstü. Altın gibi parlayan bir çilek."), diz("cemile", "İkisi de \"ben yetiştirdim\" dedi. O yıl şenlik kavgayla bitti, bir daha da yapılmadı.")), diz(diz("cemile", "Kilerin en arkasında bir kavanoz daha varmış. İçi reçel değil, tohum dolu."), diz("zehra", "\"Altın çileğin tohumu. Halil ile birlikte bulduk. Bir gün barışırsak yine ekeriz.\""), diz("cemile", "Demek ikisi birlikte bulmuş. Bu tohumlar artık senin. İyi bak onlara.")), diz(diz("cemile", "Altın çileği yeniden görmek nasipmiş. Zehra görseydi ağlardı."), diz("cemile", "Şenliği yeniden yapalım. Kazanlar benden, çilekler senden."))), "riza", diz(diz(diz("riza", "Selam. Çatıyı uzaktan gördüm, iyi durmuş. Otuz yıl önce ben çakmıştım o tahtaları."), diz("riza", "Bir ihtiyacın olursa seslen. Karşılığında çilek alırım, para istemem.")), diz(diz("riza", "Ormanı açarken eski direkler bulursan atma. Şenlik meydanının direkleri onlar."), diz("ben", "Meydan burada mıydı?"), diz("riza", "Tam pazarın olduğu yerde. Bütün vadi sığardı.")), diz(diz("riza", "Kerem Bey bana iş teklif etti. Otelin bütün ahşabını ben yapacakmışım."), diz("ben", "Kabul ettin mi?"), diz("riza", "Para iyiydi. Ama ninen bana ilk çekicimi vermişti. \"Hayır\" dedim, bir de çay ısmarladım.")), diz(diz("riza", "Sahneyi çizdim. Direkleri zımparaladım, sağlam hepsi."), diz("riza", "Ahşabın içinde iki isim kazılı çıktı: Zehra ve Halil. Silmeye elim varmadı.")), diz(diz("riza", "Sahne hazır, masalar hazır. Yalnız bir sandalye fazla yaptım."), diz("ben", "Kimin için?"), diz("riza", "Bilmem. Belki biri gelir."))), "defne", diz(diz(diz("defne", "Kedim yok, annem alerjik. O yüzden seninkileri seviyorum."), diz("defne", "Her gün uğrayabilir miyim? Söz, çilekleri ezmem.")), diz(diz("defne", "Kedilere balık verince kargaları kovalıyorlar. Gözümle gördüm!"), diz("defne", "Bir defter tutuyorum. Adı \"Vadinin Bütün Kedileri\". Şu an on dört sayfa.")), diz(diz("defne", "Otel yapılırsa kediler nereye gidecek?"), diz("ben", "Otel yapılmayacak."), diz("defne", "Söz mü? Deftere yazıyorum bak. Sözünü yazdım.")), diz(diz("defne", "Kerem Bey'i gördüm! Yolun kenarında durmuş, senin tarlaya bakıyordu."), diz("defne", "Üzgün gibiydi. Yanına bir kedi gitti, onu sevdi. Kötü biri kedi sever mi?")), diz(diz("defne", "Şenlik için kâğıt fener yaptım. Elli iki tane! Parmaklarım yapış yapış."), diz("defne", "Bir tanesinin üstüne \"Zehra Nine\" yazdım. Onu en yükseğe asalım."))), "nuri", diz(diz(diz("nuri", "Balık acele edeni sevmez. İbre yeşile gelince çek, önce değil."), diz("nuri", "Her mevsimin balığı başkadır, dördünü de görmeden usta olunmaz.")), diz(diz("nuri", "Göletin dibinde eski bir sandık var derlerdi. Kimse çıkaramadı."), diz("nuri", "Halil gitmeden önceki gece suya bir şey atmış. Dedikodu işte.")), diz(diz("nuri", "Oltama bir teneke kutu takıldı. İçinde ıslanmış bir fotoğraf."), diz("nuri", "Zehra ile Halil sahnede, ellerinde altın bir çilek. İkisi de gülüyor. Arkasında \"ortak emeğimiz\" yazıyor.")), diz(diz("nuri", "Fotoğrafı kuruttum. Halil'in kucağında bir çocuk var. Üç yaşında ya var ya yok."), diz("nuri", "Kaşları tanıdık geldi. Şu otelci Kerem'in kaşları."), diz("ben", "Kerem Bey, Halil'in torunu mu?")), diz(diz("nuri", "Kerem göletin başına geldi, fotoğrafı gösterdim. Uzun süre konuşmadı."), diz("nuri", "\"Dedem ölürken bu vadiyi geri al dedi\" diye mırıldandı. Meğer satın al dememiş çocuk, geri dön demiş."))), "aylin", diz(diz(diz("aylin", "Yine ben. Çocuklarla çileğin büyümesini yazıyoruz, örnek toplayabilir miyim?"), diz("aylin", "Bu yıl sınıfta on bir öğrencim var. Geçen yıl on beşti. Köy küçülüyor.")), diz(diz("aylin", "Okulun arşivinde eski şenlik afişlerini buldum."), diz("aylin", "Birinde \"Zehra ve Halil'in Altın Çileği\" yazıyor. İkisinin adı yan yana, aynı büyüklükte.")), diz(diz("aylin", "Vadinin tapusunu araştırdım. Burası yıllarca iki kişinin ortak malıymış."), diz("aylin", "Halil payını satmamış, Zehra'ya bırakmış. Yanında bir mektup: \"Bana değil toprağa küstüm sanmasın.\"")), diz(diz("aylin", "Mektubu Zehra Nine hiç görmemiş. Postaneden bizim okulun kutusuna düşmüş, otuz yıl orada beklemiş."), diz("ben", "Yani ikisi de barışmak istemiş."), diz("aylin", "Ve ikisi de karşıdakinin istemediğini sanmış.")), diz(diz("aylin", "Çocuklarla şenlik davetiyelerini yazdık. Komşu köyler de geliyor."), diz("aylin", "Bir davetiye boş kaldı. Kerem Bey'e yazalım mı, sen karar ver."))))
FINALE = diz(diz("aylin", "Bak şu kalabalığa. Okula iki yeni öğrenci yazıldı bugün."), diz("cemile", "Kazanlar kaynıyor, koku bütün vadiyi sardı."), diz("riza", "Sahne sağlam. Zıplayabilirsiniz."), diz("defne", "Zehra Nine'nin fenerini en yükseğe astım!"), diz("nuri", "Yolun başında biri var. Gelsem mi gelmesem mi diye duruyor."), diz("kerem", "Dedemin mektubunu okudum. Ben vadiyi geri almaya geldim sanıyordum. Meğer geri dönmem gerekiyormuş."), diz("kerem", "Otelden vazgeçtim. Yalnızca bir kez olsun altın çileği görmek istiyorum. İzin verirseniz."))
ENDINGS = nes("sofra", nes("btn", "Sofraya buyur et", "scene", diz(diz("ben", "Rıza Usta bir sandalye fazla yapmıştı. Galiba senin içinmiş."), diz("kerem", "Dedem hep anlatırdı. Demek kokusu böyleymiş."), diz("cemile", "Otur evladım. Soğumadan ye.")), "title", "Ortak Emek", "text", "Kerem Bey o gece sandalyesinden kalkmadı. Ertesi sabah kollarını sıvayıp tarlaya indi. Vadi yeniden iki ailenin oldu, sahnedeki iki isim bir daha hiç silinmedi. Büyük Çilek Şenliği o günden sonra her yıl yapıldı."), "yol", nes("btn", "Bir sepet ver, uğurla", "scene", diz(diz("ben", "Buyur, bir sepet altın çilek. Dedenin payı."), diz("kerem", "Teşekkür ederim. Fazlasını istemeye yüzüm yok."), diz("nuri", "Yol hep burada. Bir gün geri gelirsin.")), "title", "Dedenin Payı", "text", "Kerem Bey sepeti alıp sessizce yola çıktı. Otelin tabelası bir daha hiç dikilmedi. Her yıl şenlik gecesi köye isimsiz bir davetiye parası geldi, kimse kimden olduğunu sormadı. Fazla yapılan sandalye ise hep boş ve hep hazır bekledi."))
VISIT_GAP = 130000.0
VISIT_STAY = 240000.0
GOLD_NEED = 10.0
ASK = nes("cemile", "Kazan ocakta bekliyor. Şunları bana getirebilir misin?", "riza", "Bugün çok çalıştım, şunlar iyi gelirdi.", "defne", "Şunlardan alabilir miyim? Harçlığım var!", "nuri", "Göle dönmeden şunları alayım diyorum.", "aylin", "Okulda çocuklara ikram edeceğim, yardımcı olur musun?")
FACES = nes()
WHO = nes("kerem", "Kerem Bey", "ben", "Sen", "zehra", "Zehra Nine'nin notu", "halil", "Halil'in notu", "ikisi", "Zehra ve Halil")
NOTES = diz("zehra", "halil", "ikisi")
dlg = null
FEST_MS = 180000.0
FESTS = diz(nes("name", "Ekim Yarışı", "txt", "Süre bitene kadar en çok tohumu sen ek.", "act", "plant_seed", "unit", "tohum", "goal", Fn f365@{ a_ -> 
var c: Any? = a_.al(0)
return@f365 (say(c) * (1.3 + (rastgele() * 1.7)))
Yok }), nes("name", "En İri Çilek", "txt", "Hasat ettikçe çileklerin tartılır, en irisi yarışır.", "act", "iri", "unit", "gram", "goal", Fn f366@{ a_ -> 
return@f366 (44.0 + (rastgele() * 13.0))
Yok }), nes("name", "Üretim Şenliği", "txt", "Tesislerinde en çok ürünü sen üret. Tesisin yoksa hasat sayılır.", "act", "produce", "unit", "ürün", "goal", Fn f367@{ a_ -> 
var n: Any? = genel("Object.values", ob(GAME, "producers"))
return@f367 (if (dogru(say(ob(n, "length")))) (say(cm(n, "reduce", Fn f368@{ a_ -> 
var a: Any? = a_.al(0)
var p: Any? = a_.al(1)
return@f368 art(art(a, 3.0), ob(p, "level"))
Yok }, 0.0)) * (0.8 + rastgele())) else (say(ob(GAME, "totalCells")) * (1.0 + (rastgele() * 1.5))))
Yok }), nes("name", "Kış Pazarı", "txt", "Tezgâhında en çok ürünü sen sat. Köylüler ve kamyon da sayılır.", "act", "sell_order", "unit", "satış", "goal", Fn f369@{ a_ -> 
return@f369 (18.0 + (rastgele() * 40.0))
Yok }))
RIVALS = diz("Komşu Hatice", "Değirmenci Osman", "Yukarı Köy Ekibi")
FED_MS = (10.0 * 60000.0)
HEN_MS = (4.0 * 60000.0)
HEN_MAX = 4.0
henT = 0.0
BAIT_MAX = 10.0
FISH = diz(nes("n", "Sazan", "w", 40.0, "b", 1.0, "v", 1.0, "d", 0.0, "h", 0.44, "kg", diz(0.8, 4.0), "c", "#c79443"), nes("n", "Kızılkanat", "w", 24.0, "b", 1.0, "v", 1.1, "d", 0.0, "h", 0.46, "fin", "#e2472f", "kg", diz(0.2, 0.9), "c", "#c9a08a"), nes("n", "Turna", "w", 10.0, "b", 3.0, "v", 1.6, "d", 30.0, "h", 0.25, "dots", "#dfe8a8", "kg", diz(1.5, 7.0), "c", "#5f8a4a"), nes("n", "Dere Alası", "w", 22.0, "b", 2.0, "v", 1.3, "d", 12.0, "h", 0.33, "dots", "#c8432f", "s", 0.0, "kg", diz(0.3, 1.6), "c", "#8fa88f"), nes("n", "Tatlı Su Levreği", "w", 22.0, "b", 2.0, "v", 1.35, "d", 12.0, "h", 0.42, "bars", 1.0, "fin", "#e0692f", "s", 1.0, "kg", diz(0.4, 2.0), "c", "#8aa653"), nes("n", "Yayın", "w", 22.0, "b", 3.0, "v", 1.45, "d", 12.0, "h", 0.32, "whisk", 1.0, "s", 2.0, "kg", diz(3.0, 18.0), "c", "#6c7480"), nes("n", "Göl Alası", "w", 22.0, "b", 2.0, "v", 1.4, "d", 12.0, "h", 0.35, "dots", "#4c607c", "s", 3.0, "kg", diz(0.6, 3.5), "c", "#9db4cd"), nes("n", "Altın Balık", "w", 4.0, "b", 1.0, "v", 1.7, "d", 44.0, "h", 0.5, "big", 1.0, "gold", 25.0, "kg", diz(0.1, 0.3), "c", "#f5a623"), nes("n", "Eski Çizme", "w", 7.0, "b", 0.0, "v", 0.8, "tool", 5.0))
PGAMES = nes("olta", nes("n", "Olta", "d", "Vurunca çek, misinayı koparma", "bait", 1.0, "need", 0.0), "tas", nes("n", "Taş Sektir", "d", "Suya değdiği an dokun", "bait", 0.0, "need", 0.0), "kepce", nes("n", "Kepçe", "d", "25 saniyede yakalayabildiğin kadar", "bait", 2.0, "need", 3.0), "derin", nes("n", "Derin Olta", "d", "Dibe in, dönerken balıkları topla", "bait", 3.0, "need", 8.0))
PICO = nes("olta", "<path d=\"M8 40C14 18 30 7 46 6\" stroke=\"#8a5a30\" stroke-width=\"3.500\" fill=\"none\"/><path d=\"M46 6v24\" stroke=\"#5b6f78\" stroke-width=\"1.500\"/><circle cx=\"46\" cy=\"33\" r=\"5.500\" fill=\"#fff\"/><path d=\"M40.500 33a5.500 5.500 0 0 1 11 0z\" fill=\"#e53935\"/><path d=\"M28 44q9-5 18 0t18 0\" stroke=\"#fff\" stroke-width=\"3\" fill=\"none\"/>", "tas", "<path d=\"M6 40q10-22 20 0 7-15 15 0 5-9 9 0\" stroke=\"#fff\" stroke-width=\"2.500\" stroke-dasharray=\"4 4\" fill=\"none\"/><ellipse cx=\"52\" cy=\"26\" rx=\"8\" ry=\"4.500\" fill=\"#6f7a80\"/><ellipse cx=\"50\" cy=\"24.500\" rx=\"4\" ry=\"1.500\" fill=\"#a9b4b9\"/><ellipse cx=\"26\" cy=\"42\" rx=\"8\" ry=\"2.500\" fill=\"none\" stroke=\"#fff\" stroke-width=\"2\"/>", "kepce", "<path d=\"M36 26L56 6\" stroke=\"#8a5a30\" stroke-width=\"4.500\"/><circle cx=\"25\" cy=\"30\" r=\"15\" fill=\"#ffffff66\" stroke=\"#c9862f\" stroke-width=\"4\"/><path d=\"M15 24l20 12M14 32l14 11M22 17l16 9M20 42l15-22M13 35l14-19M29 43l9-14\" stroke=\"#fff\" stroke-width=\"1.300\"/><path d=\"M17 31c4-6 11-6 14-1l4-3v7l-4-2c-4 5-10 5-14-1z\" fill=\"#f0862a\"/>", "derin", "<path d=\"M32 0v30\" stroke=\"#fff\" stroke-width=\"2\"/><path d=\"M32 28v10a7 7 0 1 1-14 0l4 3\" stroke=\"#e4eaed\" stroke-width=\"3.500\" fill=\"none\"/><path d=\"M42 20c3-4 8-4 10-1l4-3v7l-4-2c-3 4-7 4-10-1zM6 14c3-4 8-4 10-1l4-3v7l-4-2c-3 4-7 4-10-1z\" fill=\"#ffcf4a\"/>")
ata(SFX, "plop", diz(diz(460.0, 0.0, 0.05, "sine", 0.8), diz(190.0, 0.04, 0.14, "sine", 0.9)))
ata(SFX, "reel", diz(diz(1500.0, 0.0, 0.012, "square", 0.12)))
ata(SFX, "skip", diz(diz(760.0, 0.0, 0.05, "sine", 0.8), diz(380.0, 0.03, 0.12, "sine", 0.5)))
}
