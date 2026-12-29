package tr.com.febihub.cilek.sayfa

import kotlin.math.*

/** Çizim boyası: düz renk ya da renk geçişi (yerleri çizim koordinatında). */
sealed class Firca
class DuzF(val renk: Int) : Firca()
class DogruF(val x0: Double, val y0: Double, val x1: Double, val y1: Double, val d: List<Durak>, val tekrar: Boolean) : Firca()
class DaireF(val cx: Double, val cy: Double, val rx: Double, val ry: Double, val d: List<Durak>) : Firca()
class KonikF(val cx: Double, val cy: Double, val aci: Double, val d: List<Durak>) : Firca()

/** Ekrana çizen katman. Android'de Canvas, denemelerde masaüstü çizicisi. */
interface Cizici {
    fun sakla(); fun geri(); fun tasi(x: Double, y: Double); fun olcekle(x: Double, y: Double); fun dondur(derece: Double)
    fun kes(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?); fun kesYol(y: Yol)
    /** Sonraki çizimler ayrı bir kâğıda gider; geri() ile saydamlık ve renk işlemi (4x5) uygulanıp yapıştırılır. */
    fun katman(saydam: Double, renkler: FloatArray?, tekRenk: Int?)
    fun kutu(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, f: Firca)
    fun halka(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, ix: Double, iy: Double, iw: Double, ih: Double, ir: DoubleArray?, renk: Int)
    /** Kutunun dışına düşen gölge; kutunun içi boyanmaz. ortulu: kutunun zemini nasılsa üstünü örtecek. */
    fun golge(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, g: Golge, ortulu: Boolean)
    fun icGolge(x: Double, y: Double, w: Double, h: Double, r: DoubleArray?, g: Golge)
    fun yol(y: Yol, dolgu: Firca?, cizgi: Firca?, kalin: Double, uc: Int, ek: Int, kesik: FloatArray?, kesikBas: Double, saydam: Double)
    fun yazi(s: String, x: Double, y: Double, kalin: Int, boy: Double, renk: Int, yatik: Boolean, ara: Double, bulanik: Double, cevre: Double)
    fun resim(ad: String, x: Double, y: Double, w: Double, h: Double, sx: Double, sy: Double, sw: Double, sh: Double)
}

/** Çizgi yolu; SVG "d" yazısından da kurulur. */
class Yol { @JvmField var k = ByteArray(16); @JvmField var kn = 0; @JvmField var n = DoubleArray(32); @JvmField var nn = 0; @JvmField var ciftKural = false; @JvmField var onbellek: Any? = null
    private var x = 0.0; private var y = 0.0; private var bx = 0.0; private var by = 0.0
    private fun kom(c: Int, vararg v: Double) { if (kn == k.size) k = k.copyOf(kn * 2); k[kn++] = c.toByte(); while (nn + v.size > n.size) n = n.copyOf(n.size * 2); for (q in v) n[nn++] = q }
    fun git(a: Double, b: Double) { kom(0, a, b); x = a; y = b; bx = a; by = b }; fun ciz(a: Double, b: Double) { kom(1, a, b); x = a; y = b }; fun kare(a: Double, b: Double, c: Double, d: Double) { kom(2, a, b, c, d); x = c; y = d }; fun kup(a: Double, b: Double, c: Double, d: Double, e: Double, f: Double) { kom(3, a, b, c, d, e, f); x = e; y = f }; fun kapat() { kom(4); x = bx; y = by }
    fun elips(cx: Double, cy: Double, rx: Double, ry: Double) { val q = .5522847498; git(cx + rx, cy); kup(cx + rx, cy + ry * q, cx + rx * q, cy + ry, cx, cy + ry); kup(cx - rx * q, cy + ry, cx - rx, cy + ry * q, cx - rx, cy); kup(cx - rx, cy - ry * q, cx - rx * q, cy - ry, cx, cy - ry); kup(cx + rx * q, cy - ry, cx + rx, cy - ry * q, cx + rx, cy); kapat() }
    fun dikdortgen(a: Double, b: Double, w: Double, h: Double, r0: Double, r1: Double) { val rx = min(r0, w / 2); val ry = min(r1, h / 2); if (rx <= 0 || ry <= 0) { git(a, b); ciz(a + w, b); ciz(a + w, b + h); ciz(a, b + h); kapat(); return }; val p = 1 - .5522847498; git(a + rx, b); ciz(a + w - rx, b); kup(a + w - rx * p, b, a + w, b + ry * p, a + w, b + ry); ciz(a + w, b + h - ry); kup(a + w, b + h - ry * p, a + w - rx * p, b + h, a + w - rx, b + h); ciz(a + rx, b + h); kup(a + rx * p, b + h, a, b + h - ry * p, a, b + h - ry); ciz(a, b + ry); kup(a, b + ry * p, a + rx * p, b, a + rx, b); kapat() }
    /** Merkezden yay (canvas arc gibi). */
    fun yay(cx: Double, cy: Double, rx: Double, ry: Double, don: Double, a0: Double, a1: Double, ters: Boolean, bagla: Boolean) { var d = a1 - a0; val t = 2 * PI; if (!ters) { if (d >= t) d = t else { d %= t; if (d < 0) d += t } } else { if (d <= -t) d = -t else { d %= t; if (d > 0) d -= t } }; val c = cos(don); val s = sin(don)
        fun px(u: Double, v: Double) = cx + u * rx * c - v * ry * s
        fun py(u: Double, v: Double) = cy + u * rx * s + v * ry * c
        if (kn == 0 || !bagla) git(px(cos(a0), sin(a0)), py(cos(a0), sin(a0))) else ciz(px(cos(a0), sin(a0)), py(cos(a0), sin(a0))); if (abs(d) < 1e-9) return; val m = ceil(abs(d) / (PI / 2) - 1e-9).toInt().coerceAtLeast(1); val e = d / m; val q = 4.0 / 3 * tan(e / 4); var a = a0; repeat(m) { val z = a + e; val ca = cos(a); val sa = sin(a); val cz = cos(z); val sz = sin(z); kup(px(ca - q * sa, sa + q * ca), py(ca - q * sa, sa + q * ca), px(cz + q * sz, sz - q * cz), py(cz + q * sz, sz - q * cz), px(cz, sz), py(cz, sz)); a = z } }
    private fun svgYay(rx0: Double, ry0: Double, fi0: Double, buyuk: Boolean, yon: Boolean, x2: Double, y2: Double) { val x1 = x; val y1 = y; var rx = abs(rx0); var ry = abs(ry0); if (rx == 0.0 || ry == 0.0) { ciz(x2, y2); return }; if (x1 == x2 && y1 == y2) return; val fi = fi0 * PI / 180; val c = cos(fi); val s = sin(fi); val dx = (x1 - x2) / 2; val dy = (y1 - y2) / 2; val p = c * dx + s * dy; val q = -s * dx + c * dy; val l = p * p / (rx * rx) + q * q / (ry * ry); if (l > 1) { rx *= sqrt(l); ry *= sqrt(l) }; val z = sqrt(max(0.0, (rx * rx * ry * ry - rx * rx * q * q - ry * ry * p * p) / (rx * rx * q * q + ry * ry * p * p))) * if (buyuk == yon) -1 else 1; val cxp = z * rx * q / ry; val cyp = -z * ry * p / rx; val cx = c * cxp - s * cyp + (x1 + x2) / 2; val cy = s * cxp + c * cyp + (y1 + y2) / 2; val a0 = atan2((q - cyp) / ry, (p - cxp) / rx); val a1 = atan2((-q - cyp) / ry, (-p - cxp) / rx); val b0 = bx; val b1 = by; yay(cx, cy, rx, ry, fi, a0, a1, !yon, true); bx = b0; by = b1; x = x2; y = y2 }
    companion object { fun coz(s: String): Yol { val o = Yol(); var i = 0; val n = s.length; fun bos() { while (i < n && (s[i].isWhitespace() || s[i] == ',')) i++ }
        fun say(): Double { bos(); val a = i; if (i < n && (s[i] == '-' || s[i] == '+')) i++; var nok = false; while (i < n) { val c = s[i]; if (c.isDigit()) i++ else if (c == '.' && !nok) { nok = true; i++ } else if ((c == 'e' || c == 'E') && i > a) { i++; if (i < n && (s[i] == '-' || s[i] == '+')) i++ } else break }; if (i == a) { i++; return 0.0 }; return s.substring(a, i).toDoubleOrNull() ?: 0.0 }
        fun bay(): Boolean { bos(); return i < n && s[i++] == '1' }; fun var1(): Boolean { bos(); return i < n && (s[i].isDigit() || s[i] == '-' || s[i] == '.' || s[i] == '+') }
        var c = 'M'; var kx = 0.0; var ky = 0.0; var son = ' '; while (true) { bos(); if (i >= n) break; if (s[i].isLetter()) c = s[i++]; val r = c.isLowerCase(); val ox = if (r) o.x else 0.0; val oy = if (r) o.y else 0.0; val u = c.uppercaseChar()
            when (u) { 'Z' -> { o.kapat(); son = 'Z'; if (var1()) break; continue }; 'M' -> { val a = say() + ox; val b = say() + oy; o.git(a, b); c = if (r) 'l' else 'L' }; 'L' -> { val a = say() + ox; o.ciz(a, say() + oy) }; 'H' -> o.ciz(say() + ox, o.y); 'V' -> o.ciz(o.x, say() + oy); 'C' -> { val a = say() + ox; val b = say() + oy; kx = say() + ox; ky = say() + oy; val e = say() + ox; val f = say() + oy; o.kup(a, b, kx, ky, e, f) }
                'S' -> { val a = if (son == 'C' || son == 'S') 2 * o.x - kx else o.x; val b = if (son == 'C' || son == 'S') 2 * o.y - ky else o.y; kx = say() + ox; ky = say() + oy; val e = say() + ox; val f = say() + oy; o.kup(a, b, kx, ky, e, f) }; 'Q' -> { kx = say() + ox; ky = say() + oy; val e = say() + ox; val f = say() + oy; o.kare(kx, ky, e, f) }; 'T' -> { val v = son == 'Q' || son == 'T'; kx = if (v) 2 * o.x - kx else o.x; ky = if (v) 2 * o.y - ky else o.y; val e = say() + ox; val f = say() + oy; o.kare(kx, ky, e, f) }
                'A' -> { val a = say(); val b = say(); val f = say(); val l = bay(); val w = bay(); val e = say() + ox; val g = say() + oy; o.svgYay(a, b, f, l, w, e, g) }; else -> return o }; son = u }; return o } }
}
