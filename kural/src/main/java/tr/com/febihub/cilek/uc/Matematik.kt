package tr.com.febihub.cilek.uc

import tr.com.febihub.cilek.kural.*
import kotlin.math.*

/** Çevrilen kodun ad ile eriştiği, kendisi düz Kotlin olan nesneler. */
interface Yerli { fun al(k: String): Any?; fun koy(k: String, v: Any?): Boolean = false
         fun sil(k: String) { koy(k, Yok) }
         fun cagir(m: String, a: Array<out Any?>): Any? = throw JsHata(nes("message", "${this::class.simpleName}.$m yok")) }
fun d(a: Array<out Any?>, i: Int, v: Double = 0.0): Double = if (i < a.size && a[i] !== Yok) say(a[i]) else v

class FDizi(val f: FloatArray) : Yerli {
    override fun al(k: String): Any? = if (k == "length") f.size.toDouble() else Yok
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "set" -> { val o = d(a, 1).toInt(); when (val x = a[0]) { is Dizi -> for (i in x.indices) f[o + i] = say(x[i]).toFloat(); is FDizi -> x.f.copyInto(f, o) }; Yok }; "subarray", "slice" -> FDizi(f.copyOfRange(d(a, 0).toInt(), d(a, 1, f.size.toDouble()).toInt())); "fill" -> { f.fill(say(a[0]).toFloat()); this }; else -> super.cagir(m, a) }
}
class V2(@JvmField var x: Double = 0.0, @JvmField var y: Double = 0.0) : Yerli {
    override fun al(k: String): Any? = when (k) { "x" -> x; "y" -> y; else -> Yok }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "x" -> x = say(v); "y" -> y = say(v); else -> return false }; return true }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "set" -> { x = say(a[0]); y = say(a[1]); this }; "clone" -> V2(x, y); "copy" -> { val o = a[0] as V2; x = o.x; y = o.y; this }; else -> super.cagir(m, a) }
}
class V3(@JvmField var x: Double = 0.0, @JvmField var y: Double = 0.0, @JvmField var z: Double = 0.0) : Yerli {
    fun set(a: Double, b: Double, c: Double): V3 { x = a; y = b; z = c; return this }
    fun copy(o: V3) = set(o.x, o.y, o.z)
         fun kop() = V3(x, y, z)
         fun boy() = sqrt(x * x + y * y + z * z)
         fun birim(): V3 { val l = boy().let { if (it == 0.0) 1.0 else it }; return set(x / l, y / l, z / l) }
    fun capraz(a: V3, b: V3) = set(a.y * b.z - a.z * b.y, a.z * b.x - a.x * b.z, a.x * b.y - a.y * b.x)
         fun nokta(o: V3) = x * o.x + y * o.y + z * o.z
         fun uzak2(o: V3): Double { val a = x - o.x; val b = y - o.y; val c = z - o.z; return a * a + b * b + c * c }
    fun carp(m: M4): V3 { val e = m.e; val w = 1 / (e[3] * x + e[7] * y + e[11] * z + e[15]); return set((e[0] * x + e[4] * y + e[8] * z + e[12]) * w, (e[1] * x + e[5] * y + e[9] * z + e[13]) * w, (e[2] * x + e[6] * y + e[10] * z + e[14]) * w) }
    fun yon(m: M4): V3 { val e = m.e; return set(e[0] * x + e[4] * y + e[8] * z, e[1] * x + e[5] * y + e[9] * z, e[2] * x + e[6] * y + e[10] * z).birim() }
    fun dondur(q: Q4): V3 { val tx = 2 * (q.y * z - q.z * y); val ty = 2 * (q.z * x - q.x * z); val tz = 2 * (q.x * y - q.y * x); return set(x + q.w * tx + q.y * tz - q.z * ty, y + q.w * ty + q.z * tx - q.x * tz, z + q.w * tz + q.x * ty - q.y * tx) }
    override fun al(k: String): Any? = when (k) { "x" -> x; "y" -> y; "z" -> z; else -> Yok }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "x" -> x = say(v); "y" -> y = say(v); "z" -> z = say(v); else -> return false }; return true }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) {
        "set" -> set(d(a, 0), d(a, 1), d(a, 2)); "setScalar" -> { val s = say(a[0]); set(s, s, s) }; "copy" -> copy(a[0] as V3); "clone" -> kop(); "length" -> boy(); "normalize" -> birim()
        "add" -> { val o = a[0] as V3; set(x + o.x, y + o.y, z + o.z) }; "sub" -> { val o = a[0] as V3; set(x - o.x, y - o.y, z - o.z) }; "multiplyScalar" -> { val s = say(a[0]); set(x * s, y * s, z * s) }; "divideScalar" -> { val s = say(a[0]); set(x / s, y / s, z / s) }; "addScaledVector" -> { val o = a[0] as V3; val s = say(a[1]); set(x + o.x * s, y + o.y * s, z + o.z * s) }
        "lerp" -> { val o = a[0] as V3; val s = say(a[1]); set(x + (o.x - x) * s, y + (o.y - y) * s, z + (o.z - z) * s) }; "dot" -> nokta(a[0] as V3); "distanceTo" -> sqrt(uzak2(a[0] as V3)); "crossVectors" -> capraz(a[0] as V3, a[1] as V3); "applyMatrix4" -> carp(a[0] as M4); "transformDirection" -> yon(a[0] as M4); "applyQuaternion" -> dondur(a[0] as Q4)
        "project" -> { val k = a[0] as Kamera3; carp(k.gorus).carp(k.izdusum) }; "fromBufferAttribute" -> { val o = a[0] as Oz; val i = say(a[1]).toInt() * o.n; set(o.f[i].toDouble(), o.f[i + 1].toDouble(), o.f[i + 2].toDouble()) }; else -> super.cagir(m, a)
    }
}
class Euler(x0: Double = 0.0, y0: Double = 0.0, z0: Double = 0.0, @JvmField var sirasi: String = "XYZ") : Yerli {
    @JvmField var x = x0; @JvmField var y = y0; @JvmField var z = z0; var degisti: (() -> Unit)? = null
    override fun al(k: String): Any? = when (k) { "x" -> x; "y" -> y; "z" -> z; "order" -> sirasi; else -> Yok }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "x" -> x = say(v); "y" -> y = say(v); "z" -> z = say(v); "order" -> sirasi = yaz(v); else -> return false }; degisti?.invoke(); return true }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "set" -> { x = d(a, 0); y = d(a, 1); z = d(a, 2); if (a.size > 3 && a[3] is String) sirasi = a[3] as String; degisti?.invoke(); this }; "copy" -> { val o = a[0] as Euler; x = o.x; y = o.y; z = o.z; sirasi = o.sirasi; degisti?.invoke(); this }; "clone" -> Euler(x, y, z, sirasi); else -> super.cagir(m, a) }
}
class Q4(@JvmField var x: Double = 0.0, @JvmField var y: Double = 0.0, @JvmField var z: Double = 0.0, @JvmField var w: Double = 1.0) : Yerli {
    var degisti: (() -> Unit)? = null
    fun set(a: Double, b: Double, c: Double, e: Double): Q4 { x = a; y = b; z = c; w = e; return this }
    fun euler(e: Euler): Q4 { val c1 = cos(e.x / 2); val c2 = cos(e.y / 2); val c3 = cos(e.z / 2); val s1 = sin(e.x / 2); val s2 = sin(e.y / 2); val s3 = sin(e.z / 2); return if (e.sirasi == "YXZ") set(s1 * c2 * c3 + c1 * s2 * s3, c1 * s2 * c3 - s1 * c2 * s3, c1 * c2 * s3 - s1 * s2 * c3, c1 * c2 * c3 + s1 * s2 * s3) else set(s1 * c2 * c3 + c1 * s2 * s3, c1 * s2 * c3 - s1 * c2 * s3, c1 * c2 * s3 + s1 * s2 * c3, c1 * c2 * c3 - s1 * s2 * s3) }
    fun matris(m: M4): Q4 { val e = m.e; val t = e[0] + e[5] + e[10]; return if (t > 0) { val s = .5 / sqrt(t + 1); set((e[6] - e[9]) * s, (e[8] - e[2]) * s, (e[1] - e[4]) * s, .25 / s) } else if (e[0] > e[5] && e[0] > e[10]) { val s = 2 * sqrt(1 + e[0] - e[5] - e[10]); set(.25 * s, (e[4] + e[1]) / s, (e[8] + e[2]) / s, (e[6] - e[9]) / s) } else if (e[5] > e[10]) { val s = 2 * sqrt(1 + e[5] - e[0] - e[10]); set((e[4] + e[1]) / s, .25 * s, (e[9] + e[6]) / s, (e[8] - e[2]) / s) } else { val s = 2 * sqrt(1 + e[10] - e[0] - e[5]); set((e[8] + e[2]) / s, (e[9] + e[6]) / s, .25 * s, (e[1] - e[4]) / s) } }
    override fun al(k: String): Any? = when (k) { "x" -> x; "y" -> y; "z" -> z; "w" -> w; else -> Yok }
    override fun cagir(m: String, a: Array<out Any?>): Any? { val r: Any? = when (m) { "setFromEuler" -> euler(a[0] as Euler); "setFromAxisAngle" -> { val v = a[0] as V3; val h = say(a[1]) / 2; val s = sin(h); set(v.x * s, v.y * s, v.z * s, cos(h)) }; "copy" -> { val o = a[0] as Q4; set(o.x, o.y, o.z, o.w) }; "identity" -> set(0.0, 0.0, 0.0, 1.0); "clone" -> return Q4(x, y, z, w); "invert" -> set(-x, -y, -z, w)
        "setFromUnitVectors" -> { val f = a[0] as V3; val t = a[1] as V3; var r = f.nokta(t) + 1; if (r < 1e-8) { r = 0.0; if (abs(f.x) > abs(f.z)) set(-f.y, f.x, 0.0, r) else set(0.0, -f.z, f.y, r) } else set(f.y * t.z - f.z * t.y, f.z * t.x - f.x * t.z, f.x * t.y - f.y * t.x, r); val l = sqrt(x * x + y * y + z * z + w * w); set(x / l, y / l, z / l, w / l) }
        "multiply" -> { val b = a[0] as Q4; set(x * b.w + w * b.x + y * b.z - z * b.y, y * b.w + w * b.y + z * b.x - x * b.z, z * b.w + w * b.z + x * b.y - y * b.x, w * b.w - x * b.x - y * b.y - z * b.z) }
        "slerp" -> { val b = a[0] as Q4; val t = say(a[1]); var c = x * b.x + y * b.y + z * b.z + w * b.w; val g = if (c < 0) -1.0 else 1.0; c = abs(c); val (p, q) = if (c > .9995) (1 - t) to t else { val th = acos(c); val s = sin(th); sin((1 - t) * th) / s to sin(t * th) / s }; set(x * p + b.x * g * q, y * p + b.y * g * q, z * p + b.z * g * q, w * p + b.w * g * q); val l = sqrt(x * x + y * y + z * z + w * w); set(x / l, y / l, z / l, w / l) }; else -> super.cagir(m, a) }; degisti?.invoke(); return r }
}
class M4 : Yerli {
    @JvmField val e = DoubleArray(16).also { it[0] = 1.0; it[5] = 1.0; it[10] = 1.0; it[15] = 1.0 }
    fun birim(): M4 { e.fill(0.0); e[0] = 1.0; e[5] = 1.0; e[10] = 1.0; e[15] = 1.0; return this }; fun copy(o: M4): M4 { o.e.copyInto(e); return this }
    fun kur(px: Double, py: Double, pz: Double, q: Q4, sx: Double, sy: Double, sz: Double): M4 { val x2 = q.x + q.x; val y2 = q.y + q.y; val z2 = q.z + q.z; val xx = q.x * x2; val xy = q.x * y2; val xz = q.x * z2; val yy = q.y * y2; val yz = q.y * z2; val zz = q.z * z2; val wx = q.w * x2; val wy = q.w * y2; val wz = q.w * z2
        e[0] = (1 - (yy + zz)) * sx; e[1] = (xy + wz) * sx; e[2] = (xz - wy) * sx; e[3] = 0.0; e[4] = (xy - wz) * sy; e[5] = (1 - (xx + zz)) * sy; e[6] = (yz + wx) * sy; e[7] = 0.0; e[8] = (xz + wy) * sz; e[9] = (yz - wx) * sz; e[10] = (1 - (xx + yy)) * sz; e[11] = 0.0; e[12] = px; e[13] = py; e[14] = pz; e[15] = 1.0; return this }
    fun carpim(a: M4, b: M4): M4 { val p = if (a === this) a.e.copyOf() else a.e; val q = if (b === this) b.e.copyOf() else b.e; for (c in 0..3) for (r in 0..3) e[c * 4 + r] = p[r] * q[c * 4] + p[4 + r] * q[c * 4 + 1] + p[8 + r] * q[c * 4 + 2] + p[12 + r] * q[c * 4 + 3]; return this }
    fun ters(): M4 { val m = e.copyOf(); val s = DoubleArray(6); val c = DoubleArray(6); s[0] = m[0] * m[5] - m[1] * m[4]; s[1] = m[0] * m[6] - m[2] * m[4]; s[2] = m[0] * m[7] - m[3] * m[4]; s[3] = m[1] * m[6] - m[2] * m[5]; s[4] = m[1] * m[7] - m[3] * m[5]; s[5] = m[2] * m[7] - m[3] * m[6]; c[0] = m[8] * m[13] - m[9] * m[12]; c[1] = m[8] * m[14] - m[10] * m[12]; c[2] = m[8] * m[15] - m[11] * m[12]; c[3] = m[9] * m[14] - m[10] * m[13]; c[4] = m[9] * m[15] - m[11] * m[13]; c[5] = m[10] * m[15] - m[11] * m[14]
        val d = s[0] * c[5] - s[1] * c[4] + s[2] * c[3] + s[3] * c[2] - s[4] * c[1] + s[5] * c[0]; if (d == 0.0) { e.fill(0.0); return this }; val k = 1 / d
        e[0] = (m[5] * c[5] - m[6] * c[4] + m[7] * c[3]) * k; e[1] = (-m[1] * c[5] + m[2] * c[4] - m[3] * c[3]) * k; e[2] = (m[13] * s[5] - m[14] * s[4] + m[15] * s[3]) * k; e[3] = (-m[9] * s[5] + m[10] * s[4] - m[11] * s[3]) * k; e[4] = (-m[4] * c[5] + m[6] * c[2] - m[7] * c[1]) * k; e[5] = (m[0] * c[5] - m[2] * c[2] + m[3] * c[1]) * k; e[6] = (-m[12] * s[5] + m[14] * s[2] - m[15] * s[1]) * k; e[7] = (m[8] * s[5] - m[10] * s[2] + m[11] * s[1]) * k
        e[8] = (m[4] * c[4] - m[5] * c[2] + m[7] * c[0]) * k; e[9] = (-m[0] * c[4] + m[1] * c[2] - m[3] * c[0]) * k; e[10] = (m[12] * s[4] - m[13] * s[2] + m[15] * s[0]) * k; e[11] = (-m[8] * s[4] + m[9] * s[2] - m[11] * s[0]) * k; e[12] = (-m[4] * c[3] + m[5] * c[1] - m[6] * c[0]) * k; e[13] = (m[0] * c[3] - m[1] * c[1] + m[2] * c[0]) * k; e[14] = (-m[12] * s[3] + m[13] * s[1] - m[14] * s[0]) * k; e[15] = (m[8] * s[3] - m[9] * s[1] + m[10] * s[0]) * k; return this }
    fun eksen(v: V3, t: Double): M4 { val c = cos(t); val s = sin(t); val k = 1 - c; val x = v.x; val y = v.y; val z = v.z; birim(); e[0] = k * x * x + c; e[4] = k * x * y - s * z; e[8] = k * x * z + s * y; e[1] = k * x * y + s * z; e[5] = k * y * y + c; e[9] = k * y * z - s * x; e[2] = k * x * z - s * y; e[6] = k * y * z + s * x; e[10] = k * z * z + c; return this }
    override fun al(k: String): Any? = when (k) { "elements" -> diz(*e.toTypedArray()); else -> Yok }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "compose" -> { val p = a[0] as V3; val s = a[2] as V3; kur(p.x, p.y, p.z, a[1] as Q4, s.x, s.y, s.z) }; "clone" -> M4().copy(this); "copy" -> copy(a[0] as M4); "multiply" -> carpim(this, a[0] as M4); "premultiply" -> carpim(a[0] as M4, this); "identity" -> birim(); "invert" -> ters()
        "makeRotationY" -> { val c = cos(say(a[0])); val s = sin(say(a[0])); birim(); e[0] = c; e[8] = s; e[2] = -s; e[10] = c; this }; "makeScale" -> { birim(); e[0] = say(a[0]); e[5] = say(a[1]); e[10] = say(a[2]); this }; "setPosition" -> { e[12] = say(a[0]); e[13] = say(a[1]); e[14] = say(a[2]); this }; else -> super.cagir(m, a) }
}
class Renk(@JvmField var r: Double = 1.0, @JvmField var g: Double = 1.0, @JvmField var b: Double = 1.0) : Yerli {
    companion object { private fun dog(c: Double) = if (c < .04045) c * .0773993808 else (c * .9478672986 + .0521327014).pow(2.4)
         private val T = DoubleArray(256) { dog(it / 255.0) }
        fun hex(h: Int) = Renk(T[h shr 16 and 255], T[h shr 8 and 255], T[h and 255])
        fun coz(v: Any?): Renk = when (v) { is Renk -> v; is Double -> hex(v.toInt()); is String -> hex(v.removePrefix("#").let { if (it.length == 3) it.map { c -> "$c$c" }.joinToString("") else it }.toInt(16)); else -> Renk() } }
    fun copy(o: Renk): Renk { r = o.r; g = o.g; b = o.b; return this }
    override fun al(k: String): Any? = when (k) { "r" -> r; "g" -> g; "b" -> b; else -> Yok }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "r" -> r = say(v); "g" -> g = say(v); "b" -> b = say(v); else -> return false }; return true }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "set", "setHex" -> copy(coz(a[0])); "copy" -> copy(a[0] as Renk); "clone" -> Renk(r, g, b); "setRGB" -> { r = say(a[0]); g = say(a[1]); b = say(a[2]); this }; "multiplyScalar" -> { val s = say(a[0]); r *= s; g *= s; b *= s; this }; "lerp" -> { val o = a[0] as Renk; val t = say(a[1]); r += (o.r - r) * t; g += (o.g - g) * t; b += (o.b - b) * t; this }; else -> super.cagir(m, a) }
}
class Kutu3 : Yerli {
    val min = V3(1e300, 1e300, 1e300); val max = V3(-1e300, -1e300, -1e300)
    fun ekle(x: Double, y: Double, z: Double) { if (x < min.x) min.x = x; if (y < min.y) min.y = y; if (z < min.z) min.z = z; if (x > max.x) max.x = x; if (y > max.y) max.y = y; if (z > max.z) max.z = z }
    fun nesne(o: Nesne): Kutu3 { min.set(1e300, 1e300, 1e300); max.set(-1e300, -1e300, -1e300); o.dunyaGuncelle(true); gez(o); return this }
    private val v = V3(); private fun gez(o: Nesne) { if (o is Orgu && o !is Ornekli) { val b = o.sekil.kutu(); for (i in 0..7) { v.set(if (i and 1 == 0) b.min.x else b.max.x, if (i and 2 == 0) b.min.y else b.max.y, if (i and 4 == 0) b.min.z else b.max.z).carp(o.dunya); ekle(v.x, v.y, v.z) } }; for (c in o.cocuk) gez(c) }
    override fun al(k: String): Any? = when (k) { "min" -> min; "max" -> max; else -> Yok }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "setFromObject" -> nesne(a[0] as Nesne); "getCenter" -> (a[0] as V3).set((min.x + max.x) / 2, (min.y + max.y) / 2, (min.z + max.z) / 2); "getSize" -> (a[0] as V3).set(max.x - min.x, max.y - min.y, max.z - min.z); "set" -> { min.copy(a[0] as V3); max.copy(a[1] as V3); this }; "clone" -> Kutu3().also { it.min.copy(min); it.max.copy(max) }; "copy" -> { min.copy((a[0] as Kutu3).min); max.copy((a[0] as Kutu3).max); this }; "expandByScalar" -> { val s = say(a[0]); min.set(min.x - s, min.y - s, min.z - s); max.set(max.x + s, max.y + s, max.z + s); this }; else -> super.cagir(m, a) }
}
class Duzlem3(val n: V3, val c: Double) : Yerli { override fun al(k: String): Any? = Yok
         override fun cagir(m: String, a: Array<out Any?>): Any? = if (m == "distanceToPoint") n.nokta(a[0] as V3) + c else super.cagir(m, a) }
class Isin : Yerli {
    val o = V3(); val y = V3()
    override fun al(k: String): Any? = when (k) { "ray" -> this; "origin" -> o; "direction" -> y; else -> Yok }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) {
        "setFromCamera" -> { val n = a[0] as V2; val k = a[1] as Kamera3; val i = M4().carpim(k.izdusum, k.gorus).ters(); o.copy(k.konum); y.set(n.x, n.y, .5).carp(i); y.set(y.x - o.x, y.y - o.y, y.z - o.z).birim(); Yok }
        "intersectPlane" -> { val p = a[0] as Duzlem3; val dn = p.n.nokta(y); val t = if (dn == 0.0) -1.0 else -(o.nokta(p.n) + p.c) / dn; if (t < 0) null else (a[1] as V3).set(o.x + y.x * t, o.y + y.y * t, o.z + y.z * t) }
        "distanceSqToPoint" -> { val p = a[0] as V3; val t = (p.x - o.x) * y.x + (p.y - o.y) * y.y + (p.z - o.z) * y.z; if (t < 0) o.uzak2(p) else { val b = o.x + y.x * t - p.x; val c = o.y + y.y * t - p.y; val e = o.z + y.z * t - p.z; b * b + c * c + e * e } }
        "intersectBox" -> { val b = a[0] as Kutu3; var t0 = -1e300; var t1 = 1e300; for ((s, q) in listOf(Triple(o.x, b.min.x, b.max.x) to y.x, Triple(o.y, b.min.y, b.max.y) to y.y, Triple(o.z, b.min.z, b.max.z) to y.z)) { val i = 1 / q; var p = (s.second - s.first) * i; var r = (s.third - s.first) * i; if (p > r) { val w = p; p = r; r = w }; if (p > t0) t0 = p; if (r < t1) t1 = r }; if (t0 > t1 || t1 < 0) null else { val t = if (t0 >= 0) t0 else t1; (a[1] as V3).set(o.x + y.x * t, o.y + y.y * t, o.z + y.z * t) } }
        else -> super.cagir(m, a) }
}
