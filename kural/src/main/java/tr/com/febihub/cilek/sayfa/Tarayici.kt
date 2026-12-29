package tr.com.febihub.cilek.sayfa

import tr.com.febihub.cilek.kural.*
import tr.com.febihub.cilek.uc.Yerli
import tr.com.febihub.cilek.uc.d
import kotlin.math.*

/** Oyun kodunun sayfadan beklediği adlar: belge, pencere, depo, 2D tuval. */
object Tarayici {
    var gizli = false; var titret: (LongArray) -> Unit = {}; var ses: Any? = null; var cikis: () -> Unit = {}
    private fun dinle(h: HashMap<String, ArrayList<Any?>>, a: Array<out Any?>) { h.getOrPut(yaz(a[0])) { ArrayList() }.add(a[1]) }
    val belge = object : Yerli {
        override fun al(k: String): Any? = when (k) { "body" -> Sayfa.govde; "documentElement" -> kokOge; "hidden" -> gizli; "activeElement" -> Sayfa.odak ?: Sayfa.govde; "fullscreenElement" -> kokOge; "visibilityState" -> if (gizli) "hidden" else "visible"; "readyState" -> "complete"; else -> Yok }
        override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "getElementById" -> Sayfa.bul(yaz(a[0])); "createElement" -> Oge(yaz(a[0]).lowercase()).also { if (it.ad == "canvas") it.onbellek = Tuval2D(300.0, 150.0) }; "createElementNS" -> Oge(yaz(a[1])); "createTextNode" -> Oge("#metin"); "querySelector", "querySelectorAll" -> Sayfa.govde.cagir(m, a); "addEventListener" -> { dinle(Sayfa.belgeDinle, a); Yok }; "removeEventListener" -> { Sayfa.belgeDinle[yaz(a[0])]?.remove(a[1]); Yok }; else -> super.cagir(m, a) }
        override fun koy(k: String, v: Any?) = true
    }
    private val kokOge = Oge("html")
    val pencere = object : Yerli { private val ek = Nes()
        override fun al(k: String): Any? = when (k) { "innerWidth" -> Sayfa.en; "innerHeight" -> Sayfa.boy; "devicePixelRatio" -> G_devicePixelRatio; "Capacitor" -> Yok; "AudioContext" -> ses ?: Fn { Bos }; "localStorage" -> G_window; else -> ek.al(k) }
        override fun koy(k: String, v: Any?): Boolean { ek[k] = v; return true }
        override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "addEventListener" -> { dinle(Sayfa.pencereDinle, a); Yok }; "removeEventListener" -> { Sayfa.pencereDinle[yaz(a[0])]?.remove(a[1]); Yok }; else -> super.cagir(m, a) } }
    /** Sayfayı kurar ve oyun kodunu ona bağlar. */
    fun kur(html: String, css: String, en: Double, boy: Double, islev: (String) -> Any?) { Sayfa.en = en; Sayfa.boy = boy; Sayfa.kur(html, css); G_document = belge; G_window = pencere; G_innerWidth = en; G_innerHeight = boy; G_navigator = nes("vibrate", Fn { a -> val v = a.al(0); titret(if (v is Dizi) LongArray(v.size) { say(v[it]).toLong() } else longArrayOf(say(v).toLong())); true }); G_location = nes("reload", Fn { cikis(); Yok }); G_screen = nes("orientation", nes("lock", Fn { Yok })); G_addEventListener = Fn { a -> dinle(Sayfa.pencereDinle, a); Yok }; Sayfa.adBul = islev; G_Image = { Oge("img") } }
    fun boyut(w: Double, h: Double) { Sayfa.boyut(w, h); G_innerWidth = w; G_innerHeight = h; olay(Sayfa.pencereDinle, "resize") }
    fun olay(h: HashMap<String, ArrayList<Any?>>, ad: String) { h[ad]?.toList()?.forEach { try { cal(it, nes("type", ad)) } catch (e: Exception) { Zaman.bildir(e) } } }
    fun gorunurluk(g: Boolean) { gizli = g; olay(Sayfa.belgeDinle, "visibilitychange") }
}

/** Kayıtlı 2D tuval: çizim komutları saklanır, sayfa çizilirken yeniden oynatılır. */
class Tuval2D(@JvmField var en: Double, @JvmField var boy: Double) {
    @JvmField var liste = ArrayList<(Cizici) -> Unit>(); val cagri by lazy { Cagri2D(this) }; val ad by lazy { "tuval:${++sayac}".also { hepsi[it] = this } }
    fun oynat(c: Cizici) { c.sakla(); var derin = 0; for (f in liste) f(c); while (derin-- > 0) c.geri(); c.geri() }
    companion object { private var sayac = 0; val hepsi = HashMap<String, Tuval2D>() }
}
class Gecis2D(val tur: Int, val p: DoubleArray) : Yerli { val d = ArrayList<Durak>(); override fun al(k: String): Any? = Yok; override fun cagir(m: String, a: Array<out Any?>): Any? { d.add(Durak(say(a[0]), Stil.renk(yaz(a[1])))); return Yok } }
class Cagri2D(val t: Tuval2D) : Yerli {
    private class Du(var dolgu: Any? = "#000", var cizgi: Any? = "#000", var kalin: Double = 1.0, var say: Double = 1.0, var uc: Int = 0, var ek: Int = 0, var kesik: FloatArray? = null, var yazi: String = "10px", var hiza: String = "start", var taban: String = "alphabetic", var kar: String = "source-over") { fun kop() = Du(dolgu, cizgi, kalin, say, uc, ek, kesik, yazi, hiza, taban, kar) }
    private var s = Du(); private val yigin = ArrayList<Du>(); private var yol = Yol()
    private fun ekle(f: (Cizici) -> Unit) { t.liste.add(f); Sayfa.boyaIste() }
    fun bastan() { while (yigin.isNotEmpty()) yigin.removeAt(yigin.size - 1); t.liste = ArrayList(); s = Du(); yol = Yol() }
    private fun sol(r: Int, k: Double) = if (k >= 1) r else (((r ushr 24) * k).roundToInt() shl 24) or (r and 0xFFFFFF)
    private fun firca(v: Any?): Firca = if (v is Gecis2D) { val d = v.d.map { Durak(it.yer, sol(it.renk, s.say)) }; if (v.tur == 0) DogruF(v.p[0], v.p[1], v.p[2], v.p[3], d, false) else { val r0 = v.p[2]; val r1 = v.p[5]; DaireF(v.p[3], v.p[4], r1, r1, d.map { Durak((r0 + (r1 - r0) * it.yer) / r1, it.renk) }) } } else DuzF(sol(Stil.renk(yaz(v)), s.say))
    override fun al(k: String): Any? = when (k) { "canvas" -> Yok; "fillStyle" -> s.dolgu; "strokeStyle" -> s.cizgi; "globalAlpha" -> s.say; "lineWidth" -> s.kalin; "font" -> s.yazi; else -> Yok }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "fillStyle" -> s.dolgu = v; "strokeStyle" -> s.cizgi = v; "lineWidth" -> s.kalin = say(v); "globalAlpha" -> s.say = say(v).coerceIn(0.0, 1.0); "lineCap" -> s.uc = when (v) { "round" -> 1; "square" -> 2; else -> 0 }; "lineJoin" -> s.ek = when (v) { "round" -> 1; "bevel" -> 2; else -> 0 }; "font" -> s.yazi = yaz(v); "textAlign" -> s.hiza = yaz(v); "textBaseline" -> s.taban = yaz(v); "globalCompositeOperation" -> s.kar = yaz(v) }; return true }
    private fun boya(dolu: Boolean) { val y = yol; val q = firca(if (dolu) s.dolgu else s.cizgi); val k = s.kalin; val u = s.uc; val e = s.ek; val z = s.kesik; if (dolu) ekle { it.yol(y, q, null, 0.0, 0, 0, null, 0.0, 1.0) } else ekle { it.yol(y, null, q, k, u, e, z, 0.0, 1.0) } }
    private fun yaziYaz(a: Array<out Any?>, dolu: Boolean) { val m = yaz(a[0]); val b = Regex("([\\d.]+)px").find(s.yazi)!!.groupValues[1].toDouble(); val kl = Regex("^\\s*(\\d+)\\s").find(s.yazi)?.groupValues?.get(1)?.toInt() ?: if ("bold" in s.yazi) 700 else 400; val e = Sayfa.olcer.en(m, kl, b); val x = d(a, 1) - when (s.hiza) { "center" -> e / 2; "right", "end" -> e; else -> 0.0 }; val y = d(a, 2) + when (s.taban) { "middle" -> b * .33; "top" -> b * .9; else -> 0.0 }; val r = sol(Stil.renk(yaz(if (dolu) s.dolgu else s.cizgi)), s.say); val c = if (dolu) 0.0 else s.kalin; ekle { it.yazi(m, x, y, kl, b, r, false, 0.0, 0.0, c) } }
    override fun cagir(m: String, a: Array<out Any?>): Any? { when (m) {
        "save" -> { yigin.add(s.kop()); ekle { it.sakla() } }; "restore" -> if (yigin.isNotEmpty()) { s = yigin.removeAt(yigin.size - 1); ekle { it.geri() } }; "translate" -> { val x = say(a[0]); val y = say(a[1]); ekle { it.tasi(x, y) } }; "scale" -> { val x = say(a[0]); val y = say(a[1]); ekle { it.olcekle(x, y) } }; "rotate" -> { val r = say(a[0]) * 180 / PI; ekle { it.dondur(r) } }
        "setTransform" -> { val k = say(a[0]); bastan(); ekle { it.olcekle(k, k) } }; "beginPath" -> yol = Yol(); "closePath" -> yol.kapat(); "moveTo" -> yol.git(say(a[0]), say(a[1])); "lineTo" -> if (yol.kn == 0) yol.git(say(a[0]), say(a[1])) else yol.ciz(say(a[0]), say(a[1])); "quadraticCurveTo" -> yol.kare(say(a[0]), say(a[1]), say(a[2]), say(a[3])); "bezierCurveTo" -> yol.kup(say(a[0]), say(a[1]), say(a[2]), say(a[3]), say(a[4]), say(a[5]))
        "arc" -> yol.yay(say(a[0]), say(a[1]), say(a[2]), say(a[2]), 0.0, say(a[3]), say(a[4]), dogru(a.al(5)), true); "ellipse" -> yol.yay(say(a[0]), say(a[1]), say(a[2]), say(a[3]), say(a[4]), say(a[5]), say(a[6]), dogru(a.al(7)), true); "rect" -> yol.dikdortgen(say(a[0]), say(a[1]), say(a[2]), say(a[3]), 0.0, 0.0); "roundRect" -> { val r = a.al(4).let { if (it is Dizi) say(it[0]) else d(a, 4) }; yol.dikdortgen(say(a[0]), say(a[1]), say(a[2]), say(a[3]), r, r) }
        "fill" -> { if (yol.kn > 0) boya(true) }; "stroke" -> { if (yol.kn > 0) boya(false) }; "clip" -> { val y = yol; ekle { it.kesYol(y) } }; "fillRect" -> { val e = yol; yol = Yol().apply { dikdortgen(say(a[0]), say(a[1]), say(a[2]), say(a[3]), 0.0, 0.0) }; boya(true); yol = e }; "strokeRect" -> { val e = yol; yol = Yol().apply { dikdortgen(say(a[0]), say(a[1]), say(a[2]), say(a[3]), 0.0, 0.0) }; boya(false); yol = e }; "clearRect" -> { val x = say(a[0]); if (x <= 0 && yigin.isEmpty()) { val ilk = t.liste.firstOrNull(); val e = s; t.liste = ArrayList(); if (ilk != null) t.liste.add(ilk); s = e } }
        "setLineDash" -> { val l = a[0] as Dizi; s.kesik = if (l.isEmpty()) null else FloatArray(if (l.size % 2 == 1) l.size * 2 else l.size) { say(l[it % l.size]).toFloat() } }; "createLinearGradient" -> return Gecis2D(0, DoubleArray(4) { say(a[it]) }); "createRadialGradient" -> return Gecis2D(1, DoubleArray(6) { say(a[it]) }); "fillText" -> yaziYaz(a, true); "strokeText" -> yaziYaz(a, false); "measureText" -> { val b = Regex("([\\d.]+)px").find(s.yazi)!!.groupValues[1].toDouble(); return nes("width", Sayfa.olcer.en(yaz(a[0]), 800, b)) }
        "drawImage" -> { val o = a[0]; val x = say(a[1]); val y = say(a[2]); val ad = if (o is Oge) (o.onbellek as? Tuval2D)?.ad ?: o.oz["src"] else if (o is Nes) yaz(o.al("src")) else null; if (ad != null) { val q = Sayfa.resimBoy(ad); if (q != null) { val w = d(a, 3, q.first); val h = d(a, 4, q.second); val k = s.say; ekle { c -> if (k < 1) c.katman(k, null, null); Boya.resimCiz(c, ad, x, y, w, h, 0.0, 0.0, q.first, q.second); if (k < 1) c.geri() } } } }
        else -> throw JsHata(nes("message", "tuval.$m yok")) }; return Yok }
}
