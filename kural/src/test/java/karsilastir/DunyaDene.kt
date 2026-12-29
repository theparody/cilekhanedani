package karsilastir

import tr.com.febihub.cilek.dunya.*
import tr.com.febihub.cilek.kural.*
import tr.com.febihub.cilek.uc.*
import java.io.File

/** Dünyayı bir kayıttan kurar, birkaç kare oynatır ve sahne ağacını yazar (HTML ile karşılaştırmak için). */
fun main(a: Array<String>) {
    var an = a[2].toDouble(); Zaman.saat = { an }; Zaman.zar = { .5 }; Zaman.hata = { println("HATA $it"); it.stackTrace.take(9).forEach { q -> println("   $q") } }; Hazir.oku(File("app/src/main/assets/malz.bin").readBytes()); val kayit = File(a[0]).readText(); val t0 = System.nanoTime(); fun ms() = (System.nanoTime() - t0) / 1000000
    (G_document as Nes)["getElementById"] = Fn { p -> if (p[0] == "scene") Tuval else Bos }; Oyun.kur({ if (it == "cilekhanedani") kayit else null }, { _, _ -> }, {}); boyut(1200.0, 540.0); dunyaVerisi(); G_World.putAll(dunyaYuzu() as Nes); println("veri ${ms()} ms"); create(); println("kuruldu ${ms()} ms"); Oyun.baslat(); start(Yok); println("yüklendi ${ms()} ms")
    for (i in 0 until 60) { an += 16; Zaman.ilerle(an); frame(.016, true) }; println("60 kare ${ms()} ms"); val t1 = System.nanoTime(); for (i in 0 until 300) { an += 16; Zaman.ilerle(an); frame(.016, true) }; println("kare başı ${(System.nanoTime() - t1) / 300 / 1000} mikrosaniye")
    val s = scene as Nesne; s.dunyaGuncelle(true); File(a[1]).bufferedWriter().use { w -> fun g(n: Nesne, der: Int) { if (!n.gorunur) return; val m = n as? Orgu; if (m != null) w.write("${n.tur}\t${(m.malz as? Malz)?.ad ?: "-"}\t${m.sekil.p.adet}\t${(n as? Ornekli)?.adet ?: 0}\t${n.dunya.e.joinToString(",") { "%.3f".format(java.util.Locale.ROOT, it) }}\t${m.sekil.kutu().let { b -> listOf(b.min.x, b.min.y, b.min.z, b.max.x, b.max.y, b.max.z).joinToString(",") { "%.3f".format(java.util.Locale.ROOT, it) } }}\n"); for (c in n.cocuk) g(c, der + 1) }; g(s, 0) }
}
