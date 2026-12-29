package tr.com.febihub.cilek.uc

import tr.com.febihub.cilek.kural.*
import kotlin.math.*

/** Malzeme. Hazır dokulu olanlar ada göre aktarılan dosyadan gelir, gerisi burada verilen değerlerle çizilir. */
class Malz(val ad: String, val tur: String, o: Any?) : Yerli {
    @JvmField var renk = Renk(); @JvmField var isima = Renk(0.0, 0.0, 0.0); @JvmField var isimaGuc = 1.0; @JvmField var saydam = 1.0; @JvmField var puruz = 1.0; @JvmField var metal = 0.0; @JvmField var harman = false; @JvmField var derinlik = true; @JvmField var derinlikBak = true; @JvmField var yuz = 0; @JvmField var kose = false; @JvmField var topla = false; @JvmField var esik = 0.0; @JvmField var doku: Any? = null; @JvmField var gl: Any? = null; @JvmField var no = -1; private val ek = Nes()
    init { if (o is Nes) for (k in o.adlar()) koy(k, o.al(k)) }
    override fun al(k: String): Any? = when (k) { "color" -> renk; "emissive" -> isima; "emissiveIntensity" -> isimaGuc; "opacity" -> saydam; "roughness" -> puruz; "metalness" -> metal; "map" -> doku; "side" -> yuz.toDouble(); "isMaterial" -> true; "name" -> ad; else -> ek.al(k) }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "color" -> renk = Renk().copy(Renk.coz(v)); "emissive" -> isima = Renk().copy(Renk.coz(v)); "emissiveIntensity" -> isimaGuc = say(v); "opacity" -> saydam = say(v); "roughness" -> puruz = say(v); "metalness" -> metal = say(v); "transparent" -> harman = dogru(v); "depthWrite" -> derinlik = dogru(v); "depthTest" -> derinlikBak = dogru(v); "side" -> yuz = say(v).toInt(); "vertexColors" -> kose = dogru(v); "alphaTest" -> esik = say(v); "blending" -> topla = say(v) == 2.0; "map" -> doku = v; else -> ek[k] = v }; return true }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "clone" -> Malz(ad, tur, null).also { q -> q.renk = Renk().copy(renk); q.isima = Renk().copy(isima); q.isimaGuc = isimaGuc; q.saydam = saydam; q.puruz = puruz; q.metal = metal; q.harman = harman; q.derinlik = derinlik; q.derinlikBak = derinlikBak; q.yuz = yuz; q.kose = kose; q.topla = topla; q.esik = esik; q.doku = doku; q.no = no; q.ek.putAll(ek) }; "dispose" -> Yok; else -> super.cagir(m, a) }
}

open class Nesne : Yerli {
    @JvmField val konum = V3(); @JvmField val donus = Euler(); @JvmField val olcek = V3(1.0, 1.0, 1.0); private var dq: Q4? = null; @JvmField val yerel = M4(); @JvmField val dunya = M4(); @JvmField val cocuk = ArrayList<Nesne>(); @JvmField var ust: Nesne? = null; @JvmField var gorunur = true; @JvmField var golgeVer = false; @JvmField var golgeAl = false; @JvmField var sira = 0; @JvmField var kirp = true; private val ek = Nes(); private var cn: Dizi? = null
    open val tur get() = "Object3D"
    fun kat(): M4 { val q = dq ?: Q.euler(donus); return yerel.kur(konum.x, konum.y, konum.z, q, olcek.x, olcek.y, olcek.z) }
    /** z yanlışsa görünmeyen dallar atlanır. */
    open fun dunyaGuncelle(z: Boolean = false) { if (!z && !gorunur) return; kat(); val u = ust; if (u == null) dunya.copy(yerel) else dunya.carpim(u.dunya, yerel); for (c in cocuk) c.dunyaGuncelle(z) }
    fun ustten() { ust?.ustten(); kat(); val u = ust; if (u == null) dunya.copy(yerel) else dunya.carpim(u.dunya, yerel) }
    fun ekle(o: Nesne) { o.ust?.cocuk?.remove(o); o.ust = this; cocuk.add(o); surum++ }; fun gez(f: (Nesne) -> Unit) { f(this); for (c in cocuk.toList()) c.gez(f) }
    override fun al(k: String): Any? = when (k) { "position" -> konum; "rotation" -> donus; "scale" -> olcek; "visible" -> gorunur; "children" -> Dizi(cocuk); "parent" -> ust; "matrixWorld" -> dunya; "matrix" -> yerel; "renderOrder" -> sira.toDouble(); "castShadow" -> golgeVer; "receiveShadow" -> golgeAl; "type" -> tur; "is$tur" -> true
        "quaternion" -> dq ?: Q4().euler(donus).also { q -> dq = q; donus.degisti = { q.euler(donus) } }; "userData" -> ek.getOrPut("userData") { Nes() }; else -> ek.al(k) }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "visible" -> { val g = dogru(v); if (g != gorunur) { gorunur = g; surum++ } }; "renderOrder" -> sira = say(v).toInt(); "castShadow" -> golgeVer = dogru(v); "receiveShadow" -> golgeAl = dogru(v); "frustumCulled" -> kirp = dogru(v); else -> ek[k] = v }; return true }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "add" -> { for (x in a) if (x is Nesne) ekle(x); this }; "remove" -> { for (x in a) if (x is Nesne && cocuk.remove(x)) { x.ust = null; surum++ }; this }; "traverse" -> { gez { cal(a[0], it) }; Yok }; "updateMatrixWorld" -> { ustten(); dunyaGuncelle(true); Yok }; "getWorldPosition" -> { ustten(); (a[0] as V3).set(dunya.e[12], dunya.e[13], dunya.e[14]) }; "worldToLocal" -> { ustten(); (a[0] as V3).carp(M4().copy(dunya).ters()) }; "localToWorld" -> { ustten(); (a[0] as V3).carp(dunya) }
        "clear" -> { for (c in cocuk) c.ust = null; cocuk.clear(); surum++; this }; "clone" -> kop(); "rotateY" -> { donus.koy("y", donus.y + say(a[0])); this }; "lookAt" -> { val h = if (a[0] is V3) a[0] as V3 else V3(say(a[0]), say(a[1]), say(a[2])); bak(h); Yok }; else -> { val f = ek.al(m); if (f is Fn) f.f(a) else super.cagir(m, a) } }
    open fun bos0(): Nesne = Nesne(); fun kop(): Nesne { val o = bos0(); o.konum.copy(konum); o.donus.cagir("copy", arrayOf(donus)); o.olcek.copy(olcek); o.gorunur = gorunur; o.golgeVer = golgeVer; o.golgeAl = golgeAl; o.sira = sira; (ek["userData"] as? Nes)?.let { u -> o.ek["userData"] = Nes().also { it.putAll(u) } }; for (c in cocuk) o.ekle(c.kop()); return o }
    fun bak(h: V3) { val z = if (this is Kamera3) V3(konum.x - h.x, konum.y - h.y, konum.z - h.z) else V3(h.x - konum.x, h.y - konum.y, h.z - konum.z); if (z.boy() == 0.0) z.z = 1.0; z.birim(); val x = V3().capraz(V3(0.0, 1.0, 0.0), z); if (x.boy() == 0.0) { z.x += 1e-4; z.birim(); x.capraz(V3(0.0, 1.0, 0.0), z) }; x.birim(); val y = V3().capraz(z, x); val m = M4(); m.e[0] = x.x; m.e[1] = x.y; m.e[2] = x.z; m.e[4] = y.x; m.e[5] = y.y; m.e[6] = y.z; m.e[8] = z.x; m.e[9] = z.y; m.e[10] = z.z; (al("quaternion") as Q4).matris(m) }
    companion object { private val Q = Q4(); /** Sahne ağacı değiştikçe artar; çizer listeyi yeniler. */ @JvmField var surum = 0 }
}
class Grup : Nesne() { override val tur get() = "Group"; override fun bos0() = Grup() }
class Sahne3 : Nesne() { override val tur get() = "Scene" }
open class Orgu(@JvmField var sekil: Sekil, @JvmField var malz: Any?) : Nesne() {
    override val tur get() = "Mesh"; override fun bos0(): Nesne = Orgu(sekil, malz)
    override fun al(k: String): Any? = when (k) { "geometry" -> sekil; "material" -> malz; else -> super.al(k) }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "geometry" -> { sekil = v as Sekil; surum++ }; "material" -> { malz = v; surum++ }; else -> return super.koy(k, v) }; return true }
}
class Cizgi(s: Sekil, m: Any?, private val t: String) : Orgu(s, m) { override val tur get() = t; override fun bos0() = Cizgi(sekil, malz, t) }
class Pul(m: Any?) : Orgu(PUL, m) { override val tur get() = "Sprite"; override fun bos0() = Pul(malz); companion object { val PUL = Sekiller.duzlem(1.0, 1.0, 1, 1) } }
/** Aynı şeklin çok sayıda kopyası: ağaç, çimen, çilek. */
class Ornekli(s: Sekil, mz: Any?, @JvmField val n: Int) : Orgu(s, mz) {
    @JvmField val m = FloatArray(n * 16); @JvmField var c: FloatArray? = null; @JvmField var adet = n; @JvmField var mKirli = true; @JvmField var cKirli = true; override val tur get() = "InstancedMesh"
    private val mi = object : Yerli { override fun al(k: String): Any? = if (k == "count") n.toDouble() else if (k == "array") FDizi(m) else Yok
         override fun koy(k: String, v: Any?): Boolean { mKirli = true; return true } }; private val ci = object : Yerli { override fun al(k: String): Any? = Yok
         override fun koy(k: String, v: Any?): Boolean { cKirli = true; return true } }
    fun koyM(i: Int, a: M4) { val o = i * 16; for (k in 0..15) m[o + k] = a.e[k].toFloat() }
    fun koyC(i: Int, r: Renk) { val f = c ?: FloatArray(n * 3) { 1f }.also { c = it }; f[i * 3] = r.r.toFloat(); f[i * 3 + 1] = r.g.toFloat(); f[i * 3 + 2] = r.b.toFloat(); cKirli = true }
    override fun al(k: String): Any? = when (k) { "count" -> adet.toDouble(); "instanceMatrix" -> mi; "instanceColor" -> if (c == null) null else ci; "isMesh" -> true; else -> super.al(k) }
    override fun koy(k: String, v: Any?): Boolean { if (k == "count") { adet = say(v).toInt(); return true }; return super.koy(k, v) }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "setMatrixAt" -> { koyM(say(a[0]).toInt(), a[1] as M4); mKirli = true; Yok }; "setColorAt" -> { koyC(say(a[0]).toInt(), a[1] as Renk); Yok }; "getMatrixAt" -> { val o = say(a[0]).toInt() * 16; for (k in 0..15) (a[1] as M4).e[k] = this.m[o + k].toDouble(); Yok }; else -> super.cagir(m, a) }
}
class Isik(override val tur: String, r: Any?, @JvmField val alt: Renk, @JvmField var guc: Double) : Nesne() {
    @JvmField val renk = Renk().copy(Renk.coz(r)); val hedef = Nesne(); val golge = nes("camera", object : Yerli { val n = Nes(); override fun al(k: String): Any? = n.al(k)
         override fun koy(k: String, v: Any?): Boolean { n[k] = v; return true }; override fun cagir(m: String, a: Array<out Any?>): Any? = Yok }, "mapSize", V2(512.0, 512.0), "bias", 0.0, "normalBias", 0.0, "radius", 1.0, "map", null)
    override fun al(k: String): Any? = when (k) { "color" -> renk; "groundColor" -> alt; "intensity" -> guc; "target" -> hedef; "shadow" -> golge; "isLight" -> true; else -> super.al(k) }
    override fun koy(k: String, v: Any?): Boolean { if (k == "intensity") { guc = say(v); return true }; return super.koy(k, v) }
}
class Kamera3(var fov: Double, var oran: Double, val yakin: Double, val uzak: Double) : Nesne() {
    val izdusum = M4(); val gorus = M4(); private var ox = 0.0; private var oy = 0.0; private var ow = 0.0; private var oh = 0.0; override val tur get() = "PerspectiveCamera"
    init { izdusumGuncelle() }
    fun izdusumGuncelle() { var t = yakin * tan(fov * PI / 360); var h = 2 * t; var w = oran * h; var l = -.5 * w; if (ow > 0) { l += ox * w / ow; t -= oy * h / oh }; val r = l + w; val b = t - h; val e = izdusum.birim().e; e[0] = 2 * yakin / (r - l); e[8] = (r + l) / (r - l); e[5] = 2 * yakin / (t - b); e[9] = (t + b) / (t - b); e[10] = -(uzak + yakin) / (uzak - yakin); e[11] = -1.0; e[14] = -2 * uzak * yakin / (uzak - yakin); e[15] = 0.0 }
    override fun dunyaGuncelle(z: Boolean) { super.dunyaGuncelle(z); gorus.copy(dunya).ters() }
    override fun al(k: String): Any? = when (k) { "fov" -> fov; "aspect" -> oran; "matrixWorldInverse" -> gorus; "projectionMatrix" -> izdusum; else -> super.al(k) }
    override fun koy(k: String, v: Any?): Boolean { when (k) { "fov" -> fov = say(v); "aspect" -> oran = say(v); else -> return super.koy(k, v) }; return true }
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "updateProjectionMatrix" -> { izdusumGuncelle(); Yok }; "setViewOffset" -> { ow = say(a[0]); oh = say(a[1]); ox = say(a[2]); oy = say(a[3]); izdusumGuncelle(); Yok }; else -> super.cagir(m, a) }
}
class Sis(r: Any?, var yakin: Double, var uzak: Double) : Yerli { val renk = Renk().copy(Renk.coz(r)); override fun al(k: String): Any? = when (k) { "color" -> renk; "near" -> yakin; "far" -> uzak; else -> Yok }
         override fun koy(k: String, v: Any?): Boolean { when (k) { "near" -> yakin = say(v); "far" -> uzak = say(v) }; return true } }

/** Aynı malzemeli parçaları tek çizimde toplayan yapı kiti (HTML'deki Kit). */
class Kit : Yerli {
    private val parcalar = LinkedHashMap<Any?, ArrayList<Sekil>>(); private var m = M4()
    override fun al(k: String): Any? = if (k == "parts") Harita().also { h -> for ((a, b) in parcalar) h.m[a] = Dizi(b) } else Yok
    override fun cagir(m: String, a: Array<out Any?>): Any? = when (m) {
        "add" -> { val g = a[0] as Sekil; duzelt(g); boya(g, renkSec?.invoke(a.al(2)) ?: a.al(2)); val sx = d(a, 9, 1.0); g.uygula(M4().kur(d(a, 3), d(a, 4), d(a, 5), Q4().euler(Euler(d(a, 6), d(a, 7), d(a, 8), "YXZ")), sx, d(a, 10, sx), d(a, 11, sx)).let { it.carpim(this.m, it) }); parcalar.getOrPut(a[1]) { ArrayList() }.add(g); this }
        "at" -> { val e = this.m; val r = M4().cagir("makeRotationY", arrayOf(a[3])) as M4; r.cagir("setPosition", arrayOf(a[0], a[1], a[2])); this.m = M4().carpim(e, r); cal(a[4], this); this.m = e; this }
        "geo" -> Sekiller.birlestir(parcalar[a[0]]!!)
        "build" -> { val g = Grup(); val golge = a.isEmpty() || a[0] === Yok || dogru(a[0]); for ((mt, l) in parcalar) { val o = Orgu(Sekiller.birlestir(l), mt); val ad = (mt as? Malz)?.ad; o.golgeVer = golge && ad != "clear" && ad != "clear2" && ad != "pool"; o.golgeAl = true; if (ad == "pool") o.sira = 2; g.ekle(o) }; g }; else -> super.cagir(m, a) }
    companion object { /** Boyama seçimine göre rengi değiştiren işlev (tintOf). */ var renkSec: ((Any?) -> Any?)? = null
        fun duzelt(g: Sekil): Sekil { if (g.sira == null) g.sira = Oz(FloatArray(g.p.adet) { it.toFloat() }, 1); if ("uv" !in g.oz) g.oz["uv"] = Oz(FloatArray(g.p.adet * 2), 2); g.oz.keys.retainAll(setOf("position", "normal", "uv", "color")); return g }
        fun boya(g: Sekil, c: Any?): Sekil { if ("color" in g.oz) return g; val r = Renk.coz(if (c === Yok) 16777215.0 else c); val f = FloatArray(g.p.adet * 3); for (i in f.indices step 3) { f[i] = r.r.toFloat(); f[i + 1] = r.g.toFloat(); f[i + 2] = r.b.toFloat() }; g.oz["color"] = Oz(f, 3); return g }
        fun kutuDoku(g: Sekil, s: Double): Sekil { val p = g.p.f; val n = g.oz["normal"]!!.f; val u = FloatArray(g.p.adet * 2); for (i in 0 until g.p.adet) { val ax = abs(n[i * 3]); val ay = abs(n[i * 3 + 1]); val az = abs(n[i * 3 + 2]); val (a, b) = if (ay > ax && ay > az) p[i * 3] to p[i * 3 + 2] else if (ax > az) p[i * 3 + 2] to p[i * 3 + 1] else p[i * 3] to p[i * 3 + 1]; u[i * 2] = (a * s).toFloat(); u[i * 2 + 1] = (b * s).toFloat() }; g.oz["uv"] = Oz(u, 2); return g } }
}

/** `new T.X(...)` karşılığı. */
fun yeni(ad: String, vararg a0: Any?): Any? { val a = duz(a0); fun n(i: Int, v: Double) = d(a, i, v)
         fun k(i: Int, v: Int) = d(a, i, v.toDouble()).toInt()
         fun ns(i: Int): Nes = a.al(i) as? Nes ?: Nes()
    return when (ad) { "Vector3" -> V3(d(a, 0), d(a, 1), d(a, 2)); "Vector2" -> V2(d(a, 0), d(a, 1)); "Matrix4" -> M4(); "Quaternion" -> Q4(); "Euler" -> Euler(d(a, 0), d(a, 1), d(a, 2), if (a.al(3) is String) a[3] as String else "XYZ"); "Color" -> if (a.isEmpty()) Renk() else if (a.size > 1) Renk(say(a[0]), say(a[1]), say(a[2])) else Renk().copy(Renk.coz(a[0])); "Box3" -> Kutu3().also { if (a.size > 1) { it.min.copy(a[0] as V3); it.max.copy(a[1] as V3) } }
        "Group" -> Grup(); "Object3D" -> Nesne(); "Scene" -> Sahne3(); "Mesh" -> Orgu(a[0] as Sekil, a[1]); "InstancedMesh" -> Ornekli(a[0] as Sekil, a[1], say(a[2]).toInt()); "LineSegments", "Points" -> Cizgi(a[0] as Sekil, a[1], ad); "Sprite" -> Pul(a[0]); "Raycaster" -> Isin(); "Plane" -> Duzlem3(a[0] as V3, say(a[1])); "PerspectiveCamera" -> Kamera3(say(a[0]), say(a[1]), say(a[2]), say(a[3])); "Fog" -> Sis(a[0], say(a[1]), say(a[2]))
        "DirectionalLight" -> Isik(ad, a[0], Renk(), n(1, 1.0)); "HemisphereLight" -> Isik(ad, a[0], Renk().copy(Renk.coz(a[1])), n(2, 1.0)); "MeshStandardMaterial", "MeshBasicMaterial", "SpriteMaterial", "LineBasicMaterial", "ShaderMaterial" -> Malz("", ad, a.al(0))
        "BufferGeometry", "InstancedBufferGeometry" -> Sekil(); "BufferAttribute", "Float32BufferAttribute" -> Oz(when (val x = a[0]) { is FDizi -> x.f; is Dizi -> FloatArray(x.size) { say(x[it]).toFloat() }; else -> FloatArray(0) }, say(a[1]).toInt()); "SphereGeometry" -> Sekiller.kure(n(0, 1.0), n(1, 32.0), n(2, 16.0), n(3, 0.0), n(4, PI * 2), n(5, 0.0), n(6, PI)); "PlaneGeometry" -> Sekiller.duzlem(n(0, 1.0), n(1, 1.0), k(2, 1), k(3, 1)); "BoxGeometry" -> Sekiller.kutu(n(0, 1.0), n(1, 1.0), n(2, 1.0), k(3, 1), k(4, 1), k(5, 1)); "RoundedBoxGeometry" -> Sekiller.yuvarlakKutu(n(0, 1.0), n(1, 1.0), n(2, 1.0), k(3, 2), n(4, .1))
        "CylinderGeometry" -> Sekiller.silindir(n(0, 1.0), n(1, 1.0), n(2, 1.0), n(3, 32.0), k(4, 1), dogru(a.al(5)), n(6, 0.0), n(7, PI * 2)); "ConeGeometry" -> Sekiller.silindir(0.0, n(0, 1.0), n(1, 1.0), n(2, 32.0), k(3, 1), dogru(a.al(4)), n(5, 0.0), n(6, PI * 2)); "CapsuleGeometry" -> Sekiller.kapsul(n(0, 1.0), n(1, 1.0), k(2, 4), k(3, 8), k(4, 1)); "TorusGeometry" -> Sekiller.simit(n(0, 1.0), n(1, .4), k(2, 12), k(3, 48), n(4, PI * 2)); "LatheGeometry" -> Sekiller.torna((a[0] as Dizi).map { it as V2 }, k(1, 12)); "TubeGeometry" -> Sekiller.boru(a[0] as Egri, k(1, 64), n(2, 1.0), k(3, 8)); "CircleGeometry" -> Sekiller.daire(n(0, 1.0), k(1, 32), n(2, 0.0), n(3, PI * 2)); "ShapeGeometry" -> Sekiller.bicim(a[0] as Bicim, k(1, 12)); "ExtrudeGeometry" -> ns(1).let { Sekiller.kalin(a[0] as Bicim, say(it.al("depth")), it.al("curveSegments").let { c -> if (c === Yok) 12 else say(c).toInt() }) }
        "Shape" -> Bicim(); "CatmullRomCurve3" -> Catmull((a[0] as Dizi).map { it as V3 }); "SplineCurve" -> Spline2((a[0] as Dizi).map { it as V2 }); "QuadraticBezierCurve3" -> Bezier3(a[0] as V3, a[1] as V3, a[2] as V3); "Kit" -> Kit(); "Float32Array", "Uint32Array", "Uint8Array", "Uint16Array" -> FDizi(if (a[0] is Double) FloatArray(say(a[0]).toInt()) else when (val x = a[0]) { is Dizi -> FloatArray(x.size) { say(x[it]).toFloat() }; is FDizi -> x.f.copyOf(); else -> FloatArray(0) }); else -> Bos } }
val G_THREE: Nes = Nes().apply { put("DoubleSide", 2.0); put("BackSide", 1.0); put("FrontSide", 0.0); put("AdditiveBlending", 2.0); put("SRGBColorSpace", "srgb"); put("RepeatWrapping", 1000.0); put("mergeGeometries", Fn { a -> Sekiller.birlestir((a[0] as Dizi).map { it as Sekil }) }); put("mergeVertices", Fn { a -> Sekiller.kaynastir(a[0] as Sekil) }); eksik = { ad -> Fn { a -> yeni(ad, *a) } } }
