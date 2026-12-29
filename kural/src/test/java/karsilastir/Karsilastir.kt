package karsilastir

import tr.com.febihub.cilek.kural.*
import java.io.File

/** html.js ile aynı oyunu Kotlin kurallarıyla oynatır. */
fun main(a: Array<String>) {
    val dak = a[0].toInt(); val tohum = a[1].toLong(); val adim = a.getOrNull(3)?.toInt() ?: 60; var an = 1.8e12; var s = tohum * 7919.0; Zaman.saat = { an }; Zaman.zar = { val v = s * 1664525 + 1013904223; s = v - kotlin.math.floor(v / 4294967296.0) * 4294967296.0; s / 4294967296.0 }
    var hs = 0; Zaman.hata = { if (hs++ < 8) { println("KOTLIN HATA $it"); it.stackTrace.filter { q -> "Kurallar" in (q.fileName ?: "") || "Ek" in (q.fileName ?: "") }.take(4).forEach { q -> println("   $q") } } }
    val el = nes("dataset", nes(), "classList", nes("add", Fn { Yok }, "remove", Fn { Yok }, "toggle", Fn { Yok }, "contains", Fn { false }), "style", nes(), "getBoundingClientRect", Fn { nes("left", 0.0, "top", 0.0, "width", 1.0, "height", 1.0) }, "appendChild", Fn { Yok }, "isTile", 1.0); EL = el
    Ekran.isleyici = { ad, p -> when (ad) { "viewOpen", "dlgOpen" -> false; "later" -> { sonra(p.al(0), veya(p.al(1)) { 0.0 }); Yok }; "showModal" -> { val x = p.al(2).let { if (it is Dizi && it.isNotEmpty()) it[0] else Yok }; if (x is Nes && x.al("fn") is Fn) cal(x.al("fn")); Yok }
        "dialog" -> { val c = p.al(1); if (c is Dizi && c.isNotEmpty() && dogru(c[0])) { val f = if (c[0] is Dizi) sira(c[0], 1) else ob(c[0], "fn"); if (f is Fn) cal(f) }; if (dogru(p.al(2))) cal(p.al(2)); Yok }; else -> Yok } }
    val ekle = { t: String -> ata(GAME, "obSeq", say(veya(ob(GAME, "obSeq")) { 0.0 }) + 1); cm(ob(GAME, "obstacles"), "push", nes("id", ob(GAME, "obSeq"), "t", t, "cx", 1.0, "cz", 1.0, "r", 0.0)); true }
    G_World.putAll(nes("dbg", nes("me", Fn { null }, "farmerTo", Fn { Yok }, "cam", nes(), "actors", Fn { diz() }, "crowsA", Fn { diz() }, "vis", Fn { null }, "staffG", nes(), "scene", Fn { null }), "placing", false, "obSel", null, "focus", null, "night", Fn { 0.0 }, "nearItem", Fn { false }, "inRange", Fn { false }, "nearFields", Fn { 6.0 }, "crowCount", Fn { 0.0 }, "crows", Fn { 0.0 }, "cell", Fn { el }, "obRect", Fn { el }, "catRoom", nes("st", nes("eat", 0.0, "act", "", "turned", false), "on", false, "eat", Fn { Yok }, "close", Fn { Yok }, "open", Fn { Yok }, "hop", Fn { Yok }),
        "addOb", Fn { p -> ekle(yaz(p[0])) }, "removeOb", Fn { p -> cm(ob(GAME, "obstacles"), "splice", cm(ob(GAME, "obstacles"), "indexOf", p[0]), 1.0) }, "expand", Fn { listOf("cali", "tas", "kutuk", "kalas", "agac", "kaya", "cali", "tas").forEach { ekle(it) }; Yok },
        "load", Fn { ata(GAME, "world", veya(ob(GAME, "world")) { 1.0 }); ata(GAME, "areaLvl", veya(ob(GAME, "areaLvl")) { 1.0 }); val o = ob(GAME, "obstacles"); if (!(o is Dizi && o.isNotEmpty())) { ata(GAME, "obstacles", diz()); for ((t, n) in listOf("cali" to 3, "tas" to 2, "kutuk" to 2, "kalas" to 1, "agac" to 1)) repeat(n) { ekle(t) } }; Yok }) as Nes)
    val ilk = System.getenv("KAYIT"); val kayit = HashMap<String, String>(); if (ilk != null) kayit["cilekhanedani"] = File(ilk).readText(); val tik = { ms: Double -> Zaman.ilerle(an + ms) { an = it } }
    Oyun.kur({ kayit[it] }, { k, v -> kayit[k] = v }, { kayit.remove(it) }); tik(46.0); Oyun.baslat(); tik(54.0) // tarayıcıdaki açılış gecikmesi
    val ara = System.getenv("ARA")?.toDouble() ?: 0.0
    val ay = ob(GAME, "settings"); if (ilk == null) { ata(ay, "sfxVol", 0.0); ata(ay, "musicVol", 0.0); ata(GAME, "guide", 99.0); ata(GAME, "tutorialStep", 10.0); ata(GAME, "fixedQuestIndex", 6.0); ata(GAME, "activeQuest", null); generateNewQuest() }; s = tohum * 104729.0; ekKur()
    val t0 = System.nanoTime(); File(a[2]).bufferedWriter().use { f -> val yz = { f.write(sayiYaz(s) + "\t" + Json.yaz(GAME) + "\n") }; yz(); var h = 0
        for (i in 1..dak * 60) { tik(1000.0); val r = try { bot() } catch (e: Exception) { "HATA $e" }; if (r is String && "HATA" in r && h++ < 5) println("KOTLIN $i ${r.take(200)}"); if (i % adim == 0) yz(); if (ara > 0 && i % 1800 == 0) { ata(GAME, "lastSave", simdi()); val y = an + ara * 3600e3; Zaman.kaydir(y - an); an = y; processOfflineProduction(); yz() } } }
    println("KOTLIN bitti ${sayiYaz(yuvarla(say(ob(GAME, "money"))))} altın, ${yaz(ob(GAME, "xp"))} xp, ${(ob(GAME, "farm") as Dizi).size} tarla, ${(System.nanoTime() - t0) / 1000000} ms")
}
