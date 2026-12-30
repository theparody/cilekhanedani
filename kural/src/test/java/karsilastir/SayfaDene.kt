package karsilastir

import tr.com.febihub.cilek.dunya.*
import tr.com.febihub.cilek.kural.*
import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.sayfa.*
import java.io.File
import kotlin.math.max

/** Oyunu masaüstünde gerçek sayfasıyla açar; komut dosyasındaki adımları yapıp ekran görüntüsü alır. */
fun main(a: Array<String>) {
    System.setProperty("java.awt.headless", "true"); var an = a[1].toDouble(); Zaman.saat = { an }; val r = java.util.Random(7); Zaman.zar = { r.nextDouble() }; val gor = HashMap<String, Int>(); Zaman.hata = { val k = it.toString().take(200); if ((gor.merge(k, 1, Int::plus) ?: 0) < 2) { println("HATA $k"); it.stackTrace.take(7).forEach { q -> println("   $q") } } }
    val en = (System.getenv("EN") ?: "844").toDouble(); val boy = (System.getenv("BOY") ?: "390").toDouble(); val kat = (System.getenv("KAT") ?: "2").toDouble()
    val kayit = if (a[0] == "-") null else File(a[0]).readText(); val depo = HashMap<String, String>(); if (kayit != null) depo["cilekhanedani"] = kayit; val t0 = System.nanoTime(); fun ms() = (System.nanoTime() - t0) / 1000000
    Hazir.oku(File("app/src/main/assets/malz.bin").readBytes()); Sayfa.olcer = MasaCizici.Olc; Sayfa.resimBul = { MasaCizici.al(it)?.let { i -> i.width.toDouble() to i.height.toDouble() } }
    Tarayici.kur(File("3D/index.html").readText(), File("3D/stil.css").readText(), en, boy, ::islevBul); println("sayfa ${ms()} ms"); G_World.putAll(emptyMap()); Oyun.depo({ depo[it] }, { k, v -> depo[k] = v }, { depo.remove(it) }); kurallariKur(); store = Oyun.kasa; boyut(en, boy); dunyaVerisi(); G_World.putAll(dunyaYuzu() as Nes); println("veri ${ms()} ms"); resimci = { _, _, _ -> "yuz" }; sayfaKur()
    var kar = 0; fun yuru(sure: Double) { val t9 = System.nanoTime(); val k9 = kar; val b = an + sure; while (an < b) { an += 16; Zaman.ilerle(an); if (basladi) frame(.016, false); if (++kar % 6 == 0) Boya.ciz(BosCizici) }; if (sure > 900) println("kare ${(System.nanoTime() - t9) / 1000 / max(1, kar - k9)} us") }
    fun cek(ad: String) { val t = System.nanoTime(); val c = MasaCizici(en.toInt(), boy.toInt(), kat); Boya.ciz(c); javax.imageio.ImageIO.write(c.resim, "png", File("/tmp/k/ek/$ad.png")); println("$ad çizildi ${(System.nanoTime() - t) / 1000000} ms") }
    File("/tmp/k/ek").mkdirs(); for (s in File(a[2]).readLines()) { val p = s.split(' ', limit = 2); if (s.isBlank()) continue; try { when (p[0]) { "bekle" -> yuru(p[1].toDouble()); "cek" -> cek(p[1]); "tarla" -> { val i = p[1].toDouble(); val t = ob(ob(GAME, "farm"), i); fun d() = "durum=${yaz(ob(t, "state"))} tohum=${yaz(ob(ob(GAME, "inventory"), "seed"))} cilek=${yaz(ob(ob(GAME, "inventory"), "strawberry"))}"
 val e = d(); val q = project((say(ob(t, "cx")) + .5) * 2 - 32, .2, (say(ob(t, "cz")) + .5) * 2 - 32); val x = say(ob(q, "x")); val y = say(ob(q, "y")); val u = Sayfa.bas(1, x, y); yuru(80.0); Sayfa.birak(1, x, y, false); yuru(400.0); println("tarla $i (${x.toInt()},${y.toInt()}) ekran=$u: $e -> ${d()}") }; "sahne" -> sahneYaz(p[1]); "kay" -> { val q = p[1].split(" "); val x = q[0].toDouble(); var y = q[1].toDouble(); Sayfa.bas(1, x, y); repeat(12) { y -= q[2].toDouble() / 12; Sayfa.surukle(1, x, y); yuru(16.0) }; yuru(200.0); Sayfa.birak(1, x, y, false); println("kay: " + yaz(ob(Sayfa.bul("sheet-body"), "scrollTop"))) }; "para" -> ata(GAME, "money", p[1].toDouble()); "rozet" -> println("rozet: " + yaz(ob(ob(Sayfa.bul("btn-shop"), "dataset"), "n"))); "nerede" -> println("yer: " + yaz(ob(Sayfa.bul("sheet-body"), "scrollTop"))); "proje" -> { println("${yaz(genel("JSON.stringify", project(5.0, 1.0, 5.0)))} hdr ${yaz(hdrH)} cam ${yaz(genel("JSON.stringify", tr.com.febihub.cilek.dunya.cam))}") }; "js" -> Komut.yap(p[1], Sayfa.govde, Yok); "dok" -> { val c = MasaCizici(4, 4, 1.0); Boya.ciz(c); val q = Sayfa.govde.cagir("querySelector", arrayOf(p[1])) as? Oge; if (q == null) println("YOK ${p[1]}") else { Sayfa.yerBul(q); val x = q.ax + q.aw / 2; val y = q.ay + q.ah / 2; val h = Boya.vur(x, y); println("dokun ${p[1]} -> ${h?.ad}#${h?.id}.${h?.sinif}"); Sayfa.bas(1, x, y); yuru(60.0); Sayfa.birak(1, x, y, false) } }; "agac" -> { val q = Sayfa.govde.cagir("querySelector", arrayOf(p[1])) as? Oge; fun yz(o: Oge, d: Int) { Sayfa.yerBul(o); println("  ".repeat(d) + "${o.ad}#${o.id}.${o.sinif.joinToString(".")} [${"%.1f %.1f %.1f %.1f".format(o.ax, o.ay, o.w, o.h)}] ${o.stil?.display}"); for (c in o.ogeler()) yz(c, d + 1) }; val c = MasaCizici(4, 4, 1.0); Boya.ciz(c); q?.let { yz(it, 0) } } } } catch (e: Exception) { println("ADIM HATASI $s"); Zaman.hata.invoke(e) } }
}

fun sahneYaz(ad: String) { val s = scene as Nesne; s.dunyaGuncelle(true); File(ad).bufferedWriter().use { w -> fun g(n: Nesne) { if (!n.gorunur) return; val m = n as? Orgu; if (m != null) w.write("${n.tur}\t${(m.malz as? Malz)?.ad ?: "-"}\t${m.sekil.p.adet}\t${(n as? Ornekli)?.adet ?: 0}\t${n.dunya.e.joinToString(",") { "%.3f".format(java.util.Locale.ROOT, it) }}\t${m.sekil.kutu().let { b -> listOf(b.min.x, b.min.y, b.min.z, b.max.x, b.max.y, b.max.z).joinToString(",") { "%.3f".format(java.util.Locale.ROOT, it) } }}\n"); for (c in n.cocuk) g(c) }; g(s) } }

object BosCizici : Cizici { override fun sakla() {}
    override fun geri() {}
    override fun tasi(x: Double, y: Double) {}
    override fun olcekle(x: Double, y: Double) {}
    override fun dondur(derece: Double) {}
    override fun kes(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?) {}
    override fun kesYol(y: Yol) {}
    override fun katman(saydam: Double, renkler: FloatArray?, tekRenk: Int?) {}
    override fun kutu(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, f: Firca) {}
    override fun halka(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, ix: Double, iy: Double, iw: Double, ih: Double, ir: DoubleArray?, renk: Int) {}
    override fun golge(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, g: Golge, ortulu: Boolean) {}
    override fun icGolge(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, g: Golge) {}
    override fun yol(y: Yol, dolgu: Firca?, cizgi: Firca?, kalin: Double, uc: Int, ek: Int, kesik: FloatArray?, kesikBas: Double, saydam: Double) {}
    override fun yazi(s: String, x: Double, y: Double, kalin: Int, boy: Double, renk: Int, yatik: Boolean, ara: Double, bulanik: Double, cevre: Double) {}
    override fun resim(ad: String, x: Double, y: Double, w: Double, h: Double, sx: Double, sy: Double, sw: Double, sh: Double) {} }
