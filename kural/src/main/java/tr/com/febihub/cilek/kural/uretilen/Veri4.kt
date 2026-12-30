// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri4() {
HINTS = diz(diz("arazi", "cemile", "Altınını araziye yatır, tarlan büyüsün. İlk 5 arazi hemen açık.", Fn f409@{ a_ -> 
return@f409 S_id("btn-shop")
Yok }, Fn f410@{ a_ -> 
return@f410 (((say(ob(GAME, "totalCells")) < 5.0) && kiyas(">=", ob(GAME, "money"), landCost)) && (say(ob(ob(GAME, "jobs"), "done")) >= 1.0))
Yok }), diz("fabrika", "cemile", "Reçel Fabrikası kurabilirsin! Tesis düğmesine dokun. Reçel, çilekten çok daha pahalıya satılır.", Fn f411@{ a_ -> 
return@f411 S_id("btn-build")
Yok }, Fn f412@{ a_ -> 
return@f412 ((!dogru(ob(ob(GAME, "producers"), "jam_factory")) && kiyas(">=", ob(GAME, "money"), ob(ob(BUILDINGS_DB, 0.0), "cost"))) && (say(ob(GAME, "xp")) >= 300.0))
Yok }), diz("uret", "cemile", "Fabrikan hazır! Turuncu oka dokun, çilekler reçel olsun.", Fn f413@{ a_ -> 
return@f413 cm(G_World, "makeEl", "jam_factory")
Yok }, Fn f414@{ a_ -> 
return@f414 ve(ob(ob(GAME, "producers"), "jam_factory")) { es(makeState("jam_factory"), "make") }
Yok }), diz("topla", "cemile", "Reçelin hazır. Üstündeki baloncuğa dokunup çantana al.", Fn f415@{ a_ -> 
return@f415 cm(G_World, "popEl", "jam_factory")
Yok }, Fn f416@{ a_ -> 
return@f416 ve(ob(ob(GAME, "producers"), "jam_factory")) { popState("jam_factory") }
Yok }), diz("recel", "cemile", "Reçeli de tezgâha koy. Boş rafa dokunup ürünü seçersin.", Fn f417@{ a_ -> 
return@f417 lblEl("market")
Yok }, Fn f418@{ a_ -> 
return@f418 ((say(ob(ob(GAME, "inventory"), "jam")) >= 3.0) && !dogru(cm(ob(ob(GAME, "stall"), "s"), "some", Fn f420@{ a_ -> 
var s: Any? = a_.al(0)
return@f420 (es(ob(s, "k"), "jam") && (say(ob(s, "n")) > 0.0))
Yok })))
Yok }), diz("canta", "cemile", "Topladığın her şey çantanda. Buradan bakabilirsin.", Fn f421@{ a_ -> 
return@f421 S_id("bag-chip")
Yok }, Fn f422@{ a_ -> 
return@f422 (say(ob(GAME, "harvestCount")) >= 15.0)
Yok }), diz("engel", "riza", "Taşa, ağaca, kütüğe dokun, baltanı alıp kaldır. Üstüne dokundukça daha hızlı vurursun.", null, Fn f423@{ a_ -> 
return@f423 ve(isMet("riza")) { (say(ob(ob(GAME, "stats"), "obstacles")) < 1.0) }
Yok }), diz("ekip", "riza", "Yalnız yorulma. Ekip düğmesinden yardımcı tut, senin yerine eksin toplasın.", Fn f424@{ a_ -> 
return@f424 S_id("btn-crew")
Yok }, Fn f425@{ a_ -> 
return@f425 ve((kiyas(">=", ob(GAME, "areaLvl"), HELPER_LEVEL) && !dogru(cm(genel("Object.values", ob(GAME, "helpers")), "some", Fn f427@{ a_ -> 
var v: Any? = a_.al(0)
return@f427 (say(v) > 0.0)
Yok })))) { cm(genel("Object.keys", HELPERS_DB), "some", Fn f428@{ a_ -> 
var t: Any? = a_.al(0)
return@f428 kiyas(">=", ob(GAME, "money"), helperCost(t))
Yok }) }
Yok }), diz("beceri", "cemile", "Bilgi Ağacında bir beceri seçebilirsin. Her basamakta iki yoldan biri senin.", Fn f429@{ a_ -> 
return@f429 lblEl("tree")
Yok }, Fn f430@{ a_ -> 
return@f430 cm(SK12, "some", Fn f431@{ a_ -> 
var n: Any? = a_.al(0)
return@f431 es(skState(n), "can")
Yok })
Yok }), diz("rutbe", "cemile", "Rütbe atlayabilirsin! Altınına dokun. Yeni rütbe yeni tesis demek.", Fn f432@{ a_ -> 
return@f432 S_id("money-container")
Yok }, Fn f433@{ a_ -> 
return@f433 rankUpReady()
Yok }), diz("yukselt", "riza", "Reçel Fabrikasını yükselt. Daha hızlı üretir, daha az malzeme harcar.", Fn f434@{ a_ -> 
return@f434 lblEl("jam_factory")
Yok }, Fn f435@{ a_ -> 
var d: Any? = ob(ob(GAME, "producers"), "jam_factory")
return@f435 ve(ve(ve(ve(ve(d) { es(ob(d, "level"), 1.0) }) { !dogru(ob(d, "upgrading")) }) { (say(ob(GAME, "money")) >= (say(upMoney(ob(BUILDINGS_DB, 0.0), 1.0)) * 1.5)) }) { (say(ob(ob(GAME, "inventory"), "jam")) >= 4.0) }) { (say(ob(ob(GAME, "inventory"), "strawberry")) >= 50.0) }
Yok }), diz("tezgahtar", "cemile", "Tezgâhtar tutarsan raflar sen yokken de dolar. Pazarda en altta.", Fn f436@{ a_ -> 
return@f436 lblEl("market")
Yok }, Fn f437@{ a_ -> 
return@f437 (((say(ob(GAME, "areaLvl")) >= 3.0) && !dogru(ob(ob(GAME, "stall"), "auto"))) && (say(ob(GAME, "money")) >= (say(AUTO_COST) * 1.6)))
Yok }), diz("yaris", "defne", "Haftalık köy yarışı başladı! Kaçıncı olduğuna bak.", Fn f438@{ a_ -> 
return@f438 S_id("btn-koy")
Yok }, Fn f439@{ a_ -> 
return@f439 ve(!!dogru(ob(GAME, "race"))) { raceOpen() }
Yok }), diz("tuccar", "cemile", "Gezgin tüccar uğramaya başladı. Süt, un, şeker ondan alınır.", Fn f440@{ a_ -> 
return@f440 lblEl("merchant")
Yok }, Fn f441@{ a_ -> 
return@f441 ve(cm(G_World, "merchantOpen")) { es(merchantState, "here") }
Yok }), diz("mutfak", "cemile", "Usta Mutfağını kurabilirsin. İki ürünü birleştirip çok pahalı tatlar yaparız.", Fn f442@{ a_ -> 
return@f442 S_id("btn-build")
Yok }, Fn f443@{ a_ -> 
return@f443 (((!dogru(countItem("mutfak")) && !dogru(itemBlock("mutfak"))) && kiyas(">=", ob(GAME, "money"), itemCost("mutfak"))) && !dogru(dishLock("tatli")))
Yok }), diz("fidanlik", "nuri", "Fidanlıkta iki çileği çaprazlayıp yeni tür bulabilirsin. Tesis bölümünde.", Fn f444@{ a_ -> 
return@f444 S_id("btn-build")
Yok }, Fn f445@{ a_ -> 
return@f445 ((!dogru(countItem("fidanlik")) && !dogru(itemBlock("fidanlik"))) && kiyas(">=", ob(GAME, "money"), itemCost("fidanlik")))
Yok }), diz("sefer", "nuri", "Kervanın hazır. Sefer düğmesinden şehirlere mal gönder.", Fn f446@{ a_ -> 
return@f446 S_id("btn-sefer")
Yok }, Fn f447@{ a_ -> 
return@f447 ve(seferOpen()) { (say(ob(GAME, "money")) >= 500000.0) }
Yok }))
CO = nes("h", null, "last", 0.0, "el", null)
OB_HIT = nes("cali", 4.0, "tas", 8.0, "kutuk", 10.0, "kalas", 12.0, "agac", 18.0, "kaya", 34.0, "hazine", 7.0)
YUZ = nes("sade", "Sade", "cil", "Çilli", "biyik", "Bıyık", "pala", "Pala bıyık", "sakal", "Sakal", "kirpik", "Kirpik")
BOY = diz("Kısa", "Orta", "Uzun")
YAPI = diz("İnce", "Orta", "Geniş")
MK = nes("on", false, "tab", "yuz", "yaw", 0.0, "cb", null)
layoutMode()
landSeen = 0.0
MEL_ALL = cm(genel("Object.keys", KINDS), "filter", Fn f488@{ a_ -> 
var k: Any? = a_.al(0)
return@f488 ob(ob(KINDS, k), "mel")
Yok })
MEL_N = 4.0
FD = nes("a", "", "b", "", "slot", 0.0)
d489@ for (e489 in yinele(MEL_ALL)) {
var k: Any? = e489
ata(ITEMS_INFO, k, nes("icon", ("<svg class=ic><use href=#i-b" + yaz(k) + "></use></svg>"), "name", ob(ob(KINDS, k), "name")))
}
FRIENDS_DB = nes("cemile", nes("name", "Cemile Teyze", "job", "Reçel ustası", "perk", "Reçel ve turta %5 pahalıya satılır", "gift", Fn f507@{ a_ -> 
ata(ob(GAME, "seeds"), "dag", art(ob(ob(GAME, "seeds"), "dag"), 15.0))
return@f507 "15 dağ çileği tohumu"
Yok }), "riza", nes("name", "Rıza Usta", "job", "Köyün marangozu", "perk", "Engeller %20 daha çabuk kalkar", "gift", Fn f508@{ a_ -> 
var m: Any? = (say(marketBase()) * 40.0)
addMoney(m)
return@f508 (yaz(fmtN(m)) + " altın")
Yok }), "defne", nes("name", "Defne", "job", "Kedi sevdalısı", "perk", "Güzellik puanı +10", "gift", Fn f509@{ a_ -> 
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), 12.0))
return@f509 "12 balık"
Yok }), "nuri", nes("name", "Balıkçı Nuri", "job", "Göletin eskisi", "perk", "Olta yemi iki kat çabuk dolar", "gift", Fn f510@{ a_ -> 
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), 15.0))
return@f510 "15 balık"
Yok }), "aylin", nes("name", "Aylin Öğretmen", "job", "Köy okulunun öğretmeni", "perk", "Kazandığın XP %3 artar", "gift", Fn f511@{ a_ -> 
ata(ob(GAME, "seeds"), "beyaz", art(ob(ob(GAME, "seeds"), "beyaz"), 15.0))
return@f511 "15 beyaz çilek tohumu"
Yok }))
STORY_INTRO = diz(diz("cemile", "Hoş geldin evladım. Demek Zehra'nın torunu sensin. Ben Cemile, ninenle kırk yıl reçel kaynattık."), diz("cemile", "Bu vadide eskiden her yıl Büyük Çilek Şenliği olurdu. Otuz yıldır yapılmıyor."), diz("cemile", "Şimdi Kerem Bey diye biri vadiyi satın alıp otel yapmak istiyor. Çiftlik ayakta kalırsa köy de ayakta kalır."), diz("ben", "Ninemin çiftliğini bırakmaya niyetim yok."), diz("cemile", "Aynı onun gibi konuştun. Köylüler ara sıra uğrar, bir şey ister. Gönüllerini hoş tut, bu vadiyi birlikte kurtarırız."))
SCENES = nes("cemile", diz(diz(diz("cemile", "Bu çileklerin kokusu ninenin çilekleri gibi. Yıllardır böylesini bulamamıştım."), diz("cemile", "Zehra her kavanozun altına bir not yazardı. Birkaçı hâlâ kilerimde.")), diz(diz("cemile", "Kavanozun altından çıkan notu getirdim."), diz("zehra", "\"Halil bugün de gelmedi. Şenlik onsuz olmuyor.\""), diz("ben", "Halil kim?"), diz("cemile", "Ninenin ortağıydı. Şenliği birlikte kurmuşlardı. Sonra araları açıldı, vadiden gitti.")), diz(diz("cemile", "Halil ile Zehra bir çilek yüzünden küstü. Altın gibi parlayan bir çilek."), diz("cemile", "İkisi de \"ben yetiştirdim\" dedi. O yıl şenlik kavgayla bitti, bir daha da yapılmadı.")), diz(diz("cemile", "Kilerin en arkasında bir kavanoz daha varmış. İçi reçel değil, tohum dolu."), diz("zehra", "\"Altın çileğin tohumu. Halil ile birlikte bulduk. Bir gün barışırsak yine ekeriz.\""), diz("cemile", "Demek ikisi birlikte bulmuş. Bu tohumlar artık senin. İyi bak onlara.")), diz(diz("cemile", "Altın çileği yeniden görmek nasipmiş. Zehra görseydi ağlardı."), diz("cemile", "Şenliği yeniden yapalım. Kazanlar benden, çilekler senden."))), "riza", diz(diz(diz("riza", "Selam. Çatıyı uzaktan gördüm, iyi durmuş. Otuz yıl önce ben çakmıştım o tahtaları."), diz("riza", "Bir ihtiyacın olursa seslen. Karşılığında çilek alırım, para istemem.")), diz(diz("riza", "Ormanı açarken eski direkler bulursan atma. Şenlik meydanının direkleri onlar."), diz("ben", "Meydan burada mıydı?"), diz("riza", "Tam pazarın olduğu yerde. Bütün vadi sığardı.")), diz(diz("riza", "Kerem Bey bana iş teklif etti. Otelin bütün ahşabını ben yapacakmışım."), diz("ben", "Kabul ettin mi?"), diz("riza", "Para iyiydi. Ama ninen bana ilk çekicimi vermişti. \"Hayır\" dedim, bir de çay ısmarladım.")), diz(diz("riza", "Sahneyi çizdim. Direkleri zımparaladım, sağlam hepsi."), diz("riza", "Ahşabın içinde iki isim kazılı çıktı: Zehra ve Halil. Silmeye elim varmadı.")), diz(diz("riza", "Sahne hazır, masalar hazır. Yalnız bir sandalye fazla yaptım."), diz("ben", "Kimin için?"), diz("riza", "Bilmem. Belki biri gelir."))), "defne", diz(diz(diz("defne", "Kedim yok, annem alerjik. O yüzden seninkileri seviyorum."), diz("defne", "Her gün uğrayabilir miyim? Söz, çilekleri ezmem.")), diz(diz("defne", "Kedilere balık verince kargaları kovalıyorlar. Gözümle gördüm!"), diz("defne", "Bir defter tutuyorum. Adı \"Vadinin Bütün Kedileri\". Şu an on dört sayfa.")), diz(diz("defne", "Otel yapılırsa kediler nereye gidecek?"), diz("ben", "Otel yapılmayacak."), diz("defne", "Söz mü? Deftere yazıyorum bak. Sözünü yazdım.")), diz(diz("defne", "Kerem Bey'i gördüm! Yolun kenarında durmuş, senin tarlaya bakıyordu."), diz("defne", "Üzgün gibiydi. Yanına bir kedi gitti, onu sevdi. Kötü biri kedi sever mi?")), diz(diz("defne", "Şenlik için kâğıt fener yaptım. Elli iki tane! Parmaklarım yapış yapış."), diz("defne", "Bir tanesinin üstüne \"Zehra Nine\" yazdım. Onu en yükseğe asalım."))), "nuri", diz(diz(diz("nuri", "Balık acele edeni sevmez. İbre yeşile gelince çek, önce değil."), diz("nuri", "Her mevsimin balığı başkadır, dördünü de görmeden usta olunmaz.")), diz(diz("nuri", "Göletin dibinde eski bir sandık var derlerdi. Kimse çıkaramadı."), diz("nuri", "Halil gitmeden önceki gece suya bir şey atmış. Dedikodu işte.")), diz(diz("nuri", "Oltama bir teneke kutu takıldı. İçinde ıslanmış bir fotoğraf."), diz("nuri", "Zehra ile Halil sahnede, ellerinde altın bir çilek. İkisi de gülüyor. Arkasında \"ortak emeğimiz\" yazıyor.")), diz(diz("nuri", "Fotoğrafı kuruttum. Halil'in kucağında bir çocuk var. Üç yaşında ya var ya yok."), diz("nuri", "Kaşları tanıdık geldi. Şu otelci Kerem'in kaşları."), diz("ben", "Kerem Bey, Halil'in torunu mu?")), diz(diz("nuri", "Kerem göletin başına geldi, fotoğrafı gösterdim. Uzun süre konuşmadı."), diz("nuri", "\"Dedem ölürken bu vadiyi geri al dedi\" diye mırıldandı. Meğer satın al dememiş çocuk, geri dön demiş."))), "aylin", diz(diz(diz("aylin", "Yine ben. Çocuklarla çileğin büyümesini yazıyoruz, örnek toplayabilir miyim?"), diz("aylin", "Bu yıl sınıfta on bir öğrencim var. Geçen yıl on beşti. Köy küçülüyor.")), diz(diz("aylin", "Okulun arşivinde eski şenlik afişlerini buldum."), diz("aylin", "Birinde \"Zehra ve Halil'in Altın Çileği\" yazıyor. İkisinin adı yan yana, aynı büyüklükte.")), diz(diz("aylin", "Vadinin tapusunu araştırdım. Burası yıllarca iki kişinin ortak malıymış."), diz("aylin", "Halil payını satmamış, Zehra'ya bırakmış. Yanında bir mektup: \"Bana değil toprağa küstüm sanmasın.\"")), diz(diz("aylin", "Mektubu Zehra Nine hiç görmemiş. Postaneden bizim okulun kutusuna düşmüş, otuz yıl orada beklemiş."), diz("ben", "Yani ikisi de barışmak istemiş."), diz("aylin", "Ve ikisi de karşıdakinin istemediğini sanmış.")), diz(diz("aylin", "Çocuklarla şenlik davetiyelerini yazdık. Komşu köyler de geliyor."), diz("aylin", "Bir davetiye boş kaldı. Kerem Bey'e yazalım mı, sen karar ver."))))
FINALE = diz(diz("aylin", "Bak şu kalabalığa. Okula iki yeni öğrenci yazıldı bugün."), diz("cemile", "Kazanlar kaynıyor, koku bütün vadiyi sardı."), diz("riza", "Sahne sağlam. Zıplayabilirsiniz."), diz("defne", "Zehra Nine'nin fenerini en yükseğe astım!"), diz("nuri", "Yolun başında biri var. Gelsem mi gelmesem mi diye duruyor."), diz("kerem", "Dedemin mektubunu okudum. Ben vadiyi geri almaya geldim sanıyordum. Meğer geri dönmem gerekiyormuş."), diz("kerem", "Otelden vazgeçtim. Yalnızca bir kez olsun altın çileği görmek istiyorum. İzin verirseniz."))
ENDINGS = nes("sofra", nes("btn", "Sofraya buyur et", "scene", diz(diz("ben", "Rıza Usta bir sandalye fazla yapmıştı. Galiba senin içinmiş."), diz("kerem", "Dedem hep anlatırdı. Demek kokusu böyleymiş."), diz("cemile", "Otur evladım. Soğumadan ye.")), "title", "Ortak Emek", "text", "Kerem Bey o gece sandalyesinden kalkmadı. Ertesi sabah kollarını sıvayıp tarlaya indi. Vadi yeniden iki ailenin oldu, sahnedeki iki isim bir daha hiç silinmedi. Büyük Çilek Şenliği o günden sonra her yıl yapıldı."), "yol", nes("btn", "Bir sepet ver, uğurla", "scene", diz(diz("ben", "Buyur, bir sepet altın çilek. Dedenin payı."), diz("kerem", "Teşekkür ederim. Fazlasını istemeye yüzüm yok."), diz("nuri", "Yol hep burada. Bir gün geri gelirsin.")), "title", "Dedenin Payı", "text", "Kerem Bey sepeti alıp sessizce yola çıktı. Otelin tabelası bir daha hiç dikilmedi. Her yıl şenlik gecesi köye isimsiz bir davetiye parası geldi, kimse kimden olduğunu sormadı. Fazla yapılan sandalye ise hep boş ve hep hazır bekledi."))
}
