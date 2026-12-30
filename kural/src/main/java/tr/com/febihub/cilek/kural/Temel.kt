package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.FDizi
import tr.com.febihub.cilek.uc.Yerli
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Locale
import java.util.TreeSet
import kotlin.math.floor
import kotlin.math.pow

/*
 * HTML oyunundan çevrilen kuralların üzerinde çalıştığı değerler.
 * Sayılar Double, metinler String, nesneler Nes, listeler Dizi; "tanımsız" değer Yok'tur.
 */
object Yok { override fun toString() = "undefined" }
class JsHata(val deger: Any?) : RuntimeException(yaz(if (deger is Nes) deger["message"] else deger))
class Yay(val d: Any?)
class Oku(val f: Any?)

open class Nes : LinkedHashMap<String, Any?>() {
    /** Bulunmayan ad istendiğinde ne dönsün; verilmezse Yok. */
    var eksik: ((String) -> Any?)? = null
    fun al(k: String): Any? { val v = get(k); if (v == null && !containsKey(k)) return eksik?.invoke(k) ?: Yok; return if (v is Oku) cal(v.f) else v }
    fun adlar(): List<String> { if (keys.none { sayiMi(it) }) return keys.toList(); val (a, b) = keys.partition { sayiMi(it) }; return a.sortedBy { it.toLong() } + b }
    override fun equals(other: Any?) = this === other
    override fun hashCode() = System.identityHashCode(this)
}
class Dizi(c: Collection<Any?> = emptyList()) : ArrayList<Any?>(c) { val ek by lazy { Nes() }; override fun equals(other: Any?) = this === other; override fun hashCode() = System.identityHashCode(this) }
class Fn(val f: (Array<out Any?>) -> Any?) { val ek by lazy { Nes() }; fun cagir(vararg a: Any?): Any? = f(duz(a)) }
class Kume(b: Any? = Yok) { val s = LinkedHashSet<Any?>().also { if (b !== Yok) for (x in yinele(b)) it.add(x) } }
class Harita(b: Any? = Yok) { val m = LinkedHashMap<Any?, Any?>().also { if (b !== Yok) for (x in yinele(b)) it[sira(x, 0)] = sira(x, 1) } }
class Duzen(val p: String, val b: String) { val r = Regex(p, buildSet { if ('i' in b) add(RegexOption.IGNORE_CASE); if ('m' in b) add(RegexOption.MULTILINE); if ('s' in b) add(RegexOption.DOT_MATCHES_ALL) }) }

private fun sayiMi(s: String) = s.isNotEmpty() && s.length < 10 && s.all { it in '0'..'9' } && (s.length == 1 || s[0] != '0')
fun duz(a: Array<out Any?>): Array<out Any?> { if (a.none { it is Yay }) return a; val o = ArrayList<Any?>(); for (x in a) if (x is Yay) o.addAll(yinele(x.d)) else o.add(x); return o.toTypedArray() }
fun Array<out Any?>.al(i: Int): Any? = if (i < size) this[i] else Yok
fun kalan(a: Array<out Any?>, i: Int): Any? = Dizi(a.drop(i))
fun diz(vararg a: Any?): Any? = Dizi(duz(a).asList())
fun nes(vararg a: Any?): Any? = Nes().also { it.doldur(*a) }
fun Nes.doldur(vararg a: Any?): Any? { val o = this; var i = 0; while (i < a.size) { val k = a[i]; if (k is Yay) { if (k.d is Nes) for (q in k.d.adlar()) o[q] = k.d.al(q) else if (k.d is Dizi) k.d.forEachIndexed { j, x -> o[j.toString()] = x } } else o[k as String] = a[i + 1]; i += 2 }; return o }

// ---- dönüşümler ----
fun say(x: Any?): Double = when (x) { is Double -> x; is Boolean -> if (x) 1.0 else 0.0; null -> 0.0; is String -> x.trim().let { if (it.isEmpty()) 0.0 else it.toDoubleOrNull() ?: Double.NaN }; is Tarih -> x.ms; is Number -> x.toDouble(); is Dizi -> say(yaz(x)); else -> Double.NaN }
fun dogru(x: Any?): Boolean = when (x) { null, Yok -> false; is Boolean -> x; is Double -> x != 0.0 && !x.isNaN(); is String -> x.isNotEmpty(); else -> true }
fun sayiYaz(d: Double): String { if (d.isNaN()) return "NaN"; if (d.isInfinite()) return if (d > 0) "Infinity" else "-Infinity"; if (d == 0.0) return "0"; if (d == floor(d) && kotlin.math.abs(d) < 1e15) return d.toLong().toString(); val a = kotlin.math.abs(d); if (a >= 1e21 || a < 1e-6) { val (m, e) = d.toString().split("E").let { if (it.size == 2) it[0] to it[1].toInt() else BigDecimal(d.toString()).let { b -> val u = b.stripTrailingZeros(); val s = u.precision() - 1 - u.scale(); u.movePointLeft(s).toPlainString() to s } }; return m.removeSuffix(".0") + "e" + (if (e > 0) "+" else "") + e }; return BigDecimal(d.toString()).stripTrailingZeros().toPlainString() }
fun yaz(x: Any?): String = when (x) { is String -> x; is Double -> sayiYaz(x); null -> "null"; is Boolean -> x.toString(); Yok -> "undefined"; is Dizi -> x.joinToString(",") { if (it == null || it === Yok) "" else yaz(it) }; is Nes -> "[object Object]"; is Tarih -> x.toString(); else -> x.toString() }
fun art(a: Any?, b: Any?): Any? = if (a is Double && b is Double) a + b else if (a is String || b is String || a is Nes || b is Nes || a is Dizi || b is Dizi || a is Tarih || b is Tarih) yaz(a) + yaz(b) else say(a) + say(b)
fun es(a: Any?, b: Any?): Boolean = if (a is Double) b is Double && a.toDouble() == b.toDouble() else if (a is String || a is Boolean) a == b else a === b
fun benzer(a: Any?, b: Any?): Boolean { val x = a == null || a === Yok; val y = b == null || b === Yok; return if (x || y) x && y else if (a!!::class == b!!::class) es(a, b) else say(a) == say(b) }
fun kiyas(o: String, a: Any?, b: Any?): Boolean { if (a is String && b is String) { val c = a.compareTo(b); return when (o) { "<" -> c < 0; ">" -> c > 0; "<=" -> c <= 0; else -> c >= 0 } }; val x = say(a); val y = say(b); return when (o) { "<" -> x < y; ">" -> x > y; "<=" -> x <= y; else -> x >= y } }
fun turu(x: Any?) = when (x) { Yok -> "undefined"; is String -> "string"; is Double -> "number"; is Boolean -> "boolean"; is Fn -> "function"; else -> "object" }
fun yokMu(x: Any?) = x == null || x === Yok
inline fun ve(a: Any?, b: () -> Any?): Any? = if (dogru(a)) b() else a
inline fun veya(a: Any?, b: () -> Any?): Any? = if (dogru(a)) a else b()
inline fun yoksa(a: Any?, b: () -> Any?): Any? = if (a == null || a === Yok) b() else a
fun hata(e: Exception): Any? = if (e is JsHata) e.deger else { if (e !is IllegalStateException) Zaman.bildir(e); nes("message", e.toString()) }

// ---- sayılar ----
fun yuvarla(x: Double): Double { val f = floor(x); return if (x - f >= .5) f + 1 else f }
fun us(a: Double, b: Double) = a.pow(b); fun isaret(x: Double) = if (x > 0) 1.0 else if (x < 0) -1.0 else x
fun enb(a: Double, b: Double) = if (a.isNaN() || b.isNaN()) Double.NaN else kotlin.math.max(a, b); fun enk(a: Double, b: Double) = if (a.isNaN() || b.isNaN()) Double.NaN else kotlin.math.min(a, b)
fun enbL(vararg a: Any?): Double = duz(a).fold(Double.NEGATIVE_INFINITY) { x, y -> enb(x, say(y)) }; fun enkL(vararg a: Any?): Double = duz(a).fold(Double.POSITIVE_INFINITY) { x, y -> enk(x, say(y)) }
fun tamSayi(x: Any?, taban: Any?): Double { val t = say(taban).toInt(); val m = yaz(x).trim().lowercase().takeWhile { Character.digit(it, t) >= 0 }; return if (m.isEmpty()) Double.NaN else m.toLong(t).toDouble() }
fun tamSayi(x: Any?): Double = Regex("^\\s*[-+]?\\d+").find(yaz(x))?.value?.trim()?.toDouble() ?: Double.NaN
private fun i32(d: Double): Int = if (d.isNaN() || d.isInfinite()) 0 else d.toLong().toInt()
fun bit(o: String, a: Double, b: Double): Double { val x = i32(a); val y = i32(b); return when (o) { "|" -> x or y; "&" -> x and y; "^" -> x xor y; "<<" -> x shl (y and 31); ">>" -> x shr (y and 31); ">>>" -> return ((x.toLong() and 0xffffffffL) ushr (y and 31)).toDouble(); else -> error(o) }.toDouble() }

// ---- üyeler ----
private fun anahtar(k: Any?) = if (k is String) k else yaz(k)
private fun sirasi(k: Any?): Int = if (k is Double) (if (k == floor(k) && k >= 0 && k < 1e9) k.toInt() else -1) else if (k is String && sayiMi(k)) k.toInt() else -1
fun ob(o: Any?, k: Any?): Any? = when (o) {
    is Yerli -> if (o is FDizi && k is Double) o.f[k.toInt()].toDouble() else o.al(anahtar(k))
    is Nes -> o.al(anahtar(k)); is Dizi -> if (k == "length") o.size.toDouble() else { val i = sirasi(k); if (i >= 0) (if (i < o.size) o[i] else Yok) else if (o.isEmpty() && k is Double) Yok else o.ek.al(anahtar(k)) }
    is String -> if (k == "length") o.length.toDouble() else { val i = sirasi(k); if (i in o.indices) o[i].toString() else Yok }
    is Fn -> o.ek.al(anahtar(k)); is Kume -> if (k == "size") o.s.size.toDouble() else Yok; is Harita -> if (k == "size") o.m.size.toDouble() else Yok
    null, Yok -> throw JsHata(nes("message", "Cannot read properties of ${yaz(o)} (reading '${yaz(k)}')")); else -> Yok
}
fun ata(o: Any?, k: Any?, v: Any?): Any? { when (o) {
    is Yerli -> if (o is FDizi && k is Double) o.f[k.toInt()] = say(v).toFloat() else o.koy(anahtar(k), v)
    is Nes -> { val a = anahtar(k); if (o[a] !is Oku) o[a] = v }
    is Dizi -> if (k == "length") { val n = say(v).toInt(); while (o.size > n) o.removeAt(o.size - 1); while (o.size < n) o.add(Yok) } else { val i = sirasi(k); if (i >= 0) { while (o.size <= i) o.add(Yok); o[i] = v } else o.ek[anahtar(k)] = v }
    is Fn -> o.ek[anahtar(k)] = v; null, Yok -> throw JsHata(nes("message", "Cannot set properties of ${yaz(o)} (setting '${yaz(k)}')")); else -> {}
}; return v }
fun arttir(o: Any?, k: Any?, d: Double, once: Boolean): Double { val e = say(ob(o, k)); ata(o, k, e + d); return if (once) e + d else e }
fun sil(o: Any?, k: Any?): Boolean { if (o is Nes) o.remove(anahtar(k)) else if (o is Yerli) o.sil(yaz(k)); return true }
fun varMi(k: String, o: Any?): Boolean = when (o) { is Nes -> o.containsKey(k); is Dizi -> sirasi(k).let { it >= 0 && it < o.size }; else -> false }
fun anahtarlar(o: Any?): List<Any?> = when (o) { is Nes -> o.adlar(); is Dizi -> o.indices.map { it.toString() }; else -> emptyList() }
fun yinele(o: Any?): List<Any?> = when (o) { is FDizi -> o.f.map { it.toDouble() }; is Dizi -> ArrayList(o); is Kume -> o.s.toList(); is Harita -> o.m.entries.map { diz(it.key, it.value) }; is String -> o.map { it.toString() }; is List<*> -> o; else -> throw JsHata(nes("message", "${yaz(o)} is not iterable")) }
fun sira(o: Any?, i: Int): Any? = if (o is Dizi) (if (i < o.size) o[i] else Yok) else yinele(o).let { if (i < it.size) it[i] else Yok }
fun bos(): Any? = Bos
/** Kurallarda kalan ekran öğesi erişimleri için etkisiz öğe. */
val Bos: Nes = Nes().apply { eksik = { k -> when (k) { "contains", "matches", "hasAttribute" -> Fn { false }; "querySelector" -> Fn { a -> yaz(a.al(0)).let { q -> if (".visible" in q || ".open" in q || "data-" in q || ":checked" in q) null else Bos } }; "closest", "getAttribute" -> Fn { null }; "querySelectorAll" -> Fn { diz() }; "getBoundingClientRect" -> Fn { nes("left", 0.0, "top", 0.0, "width", 1.0, "height", 1.0) }; "classList", "style", "dataset", "body", "documentElement", "firstChild", "parentNode" -> Bos; "offsetWidth", "offsetHeight", "scrollTop", "clientWidth", "clientHeight" -> 0.0; "hidden", "disabled", "checked" -> false; "value", "textContent", "innerHTML", "className" -> ""; else -> Fn { Bos } } } }

fun cal(f: Any?, vararg a: Any?): Any? = if (f is Fn) f.f(duz(a)) else throw JsHata(nes("message", "${turu(f)} is not a function"))
fun cm(o: Any?, k: Any?, vararg a0: Any?): Any? { val a = duz(a0); if (k is Double) return cal(ob(o, k), *a); val m = anahtar(k); return when (o) {
    is Yerli -> o.cagir(m, a)
    is Nes -> { val f = o.al(m); if (f is Fn) f.f(a) else if (f === Yok && m == "hasOwnProperty") o.containsKey(yaz(a[0])) else throw JsHata(nes("message", "$m is not a function")) }
    is Dizi -> diziIs(o, m, a); is String -> metinIs(o, m, a); is Double -> sayiIs(o, m, a); is Tarih -> o.cagir(m, a)
    is Fn -> when (m) { "call" -> o.f(a.drop(1).toTypedArray()); "apply" -> o.f(yinele(a.al(1)).toTypedArray()); "bind" -> o; else -> cal(o.ek.al(m), *a) }
    is Kume -> when (m) { "has" -> a[0] in o.s; "add" -> { o.s.add(a[0]); o }; "delete" -> o.s.remove(a[0]); "clear" -> { o.s.clear(); Yok }; "forEach" -> { o.s.toList().forEach { cal(a[0], it) }; Yok }; else -> error(m) }
    is Harita -> when (m) { "has" -> o.m.containsKey(a[0]); "get" -> if (o.m.containsKey(a[0])) o.m[a[0]] else Yok; "set" -> { o.m[a[0]] = a[1]; o }; "delete" -> { val v = o.m.containsKey(a[0]); o.m.remove(a[0]); v }; "values" -> Dizi(o.m.values); "keys" -> Dizi(o.m.keys); "clear" -> { o.m.clear(); Yok }; else -> error(m) }
    is Duzen -> when (m) { "test" -> o.r.containsMatchIn(yaz(a[0])); else -> error(m) }
    is Boolean -> o.toString(); else -> throw JsHata(nes("message", "Cannot read properties of ${yaz(o)} (reading '$m')"))
} }

private fun bas(x: Any?, n: Int, v: Int): Int { if (x === Yok) return v; val d = say(x); if (d.isNaN()) return 0; val i = if (d.isInfinite()) (if (d > 0) n else 0) else d.toInt(); return if (i < 0) kotlin.math.max(0, n + i) else kotlin.math.min(i, n) }
private fun diziIs(o: Dizi, m: String, a: Array<out Any?>): Any? {
    val f = a.al(0) as? Fn
    fun c(i: Int): Any? = (f ?: throw JsHata(nes("message", "$m: işlev bekleniyordu"))).f(arrayOf(o[i], i.toDouble(), o))
    return when (m) {
    "push" -> { o.addAll(a); o.size.toDouble() }; "pop" -> if (o.isEmpty()) Yok else o.removeAt(o.size - 1); "shift" -> if (o.isEmpty()) Yok else o.removeAt(0); "unshift" -> { o.addAll(0, a.asList()); o.size.toDouble() }
    "forEach" -> { val n = o.size; var i = 0; while (i < n && i < o.size) { c(i); i++ }; Yok }; "map" -> { val r = Dizi(); for (i in o.indices) r.add(c(i)); r }; "filter" -> { val r = Dizi(); var i = 0; while (i < o.size) { val x = o[i]; if (dogru(c(i))) r.add(x); i++ }; r }
    "find" -> { for (i in o.indices) { val x = o[i]; if (dogru(c(i))) return x }; Yok }; "findIndex" -> { for (i in o.indices) if (dogru(c(i))) return i.toDouble(); -1.0 }; "some" -> { for (i in o.indices) if (dogru(c(i))) return true; false }; "every" -> { for (i in o.indices) if (!dogru(c(i))) return false; true }
    "reduce" -> { var i = 0; var r = if (a.size > 1) a[1] else o[i++]; while (i < o.size) { r = f!!.f(arrayOf(r, o[i], i.toDouble(), o)); i++ }; r }
    "includes" -> o.any { es(it, a[0]) }; "indexOf" -> o.indexOfFirst { es(it, a[0]) }.toDouble(); "lastIndexOf" -> o.indexOfLast { es(it, a[0]) }.toDouble()
    "slice" -> { val s = bas(a.al(0), o.size, 0); val e = bas(a.al(1), o.size, o.size); if (s < e) Dizi(o.subList(s, e)) else Dizi() }
    "splice" -> { val s = bas(a.al(0), o.size, 0); val n = if (a.size < 2) o.size - s else say(a[1]).toInt().coerceIn(0, o.size - s); val r = Dizi(o.subList(s, s + n)); repeat(n) { o.removeAt(s) }; if (a.size > 2) o.addAll(s, a.drop(2)); r }
    "concat" -> Dizi(o).also { r -> for (x in a) if (x is Dizi) r.addAll(x) else r.add(x) }; "join" -> o.joinToString(if (a.al(0) === Yok) "," else yaz(a[0])) { if (it == null || it === Yok) "" else yaz(it) }; "reverse" -> { o.reverse(); o }; "fill" -> { for (i in o.indices) o[i] = a[0]; o }
    "sort" -> { siralaJs(o, f); o }; "flat" -> Dizi().also { r -> for (x in o) if (x is Dizi) r.addAll(x) else r.add(x) }; "flatMap" -> Dizi().also { r -> for (i in o.indices) { val x = c(i); if (x is Dizi) r.addAll(x) else r.add(x) } }; "at" -> { val i = say(a[0]).toInt().let { if (it < 0) o.size + it else it }; if (i in o.indices) o[i] else Yok }
    "keys" -> Dizi(o.indices.map { it.toDouble() }); "entries" -> Dizi(o.mapIndexed { i, x -> diz(i.toDouble(), x) }); "values" -> Dizi(o); "toString" -> yaz(o); else -> cal(o.ek.al(m), *a)
} }
/** Tarayıcıdaki sıralamayla aynı karşılaştırma sırası (rastgele karşılaştırmada da aynı sonuç). */
private fun siralaJs(o: Dizi, f: Fn?) {
    val c: (Any?, Any?) -> Double = if (f != null) { x, y -> say(f.f(arrayOf(x, y))).let { if (it.isNaN()) 0.0 else it } } else { x, y -> yaz(x).compareTo(yaz(y)).toDouble() }; val n = o.size; if (n < 2) return
    if (n >= 32) { val l = o.sortedWith { x, y -> c(x, y).let { if (it < 0) -1 else if (it > 0) 1 else 0 } }; for (i in 0 until n) o[i] = l[i]; return }
    var r = 2; if (c(o[1], o[0]) < 0) { while (r < n && c(o[r], o[r - 1]) < 0) r++; o.subList(0, r).reverse() } else while (r < n && c(o[r], o[r - 1]) >= 0) r++
    for (s in r until n) { val p = o[s]; var a = 0; var b = s; while (a < b) { val q = a + (b - a shr 1); if (c(p, o[q]) < 0) b = q else a = q + 1 }; for (i in s downTo a + 1) o[i] = o[i - 1]; o[a] = p }
}
private val TR = Locale("tr", "TR")
private fun metinIs(o: String, m: String, a: Array<out Any?>): Any? = when (m) {
    "slice" -> { val s = bas(a.al(0), o.length, 0); val e = bas(a.al(1), o.length, o.length); if (s < e) o.substring(s, e) else "" }; "substring", "substr" -> { val s = say(a[0]).toInt().coerceIn(0, o.length); val e = if (a.al(1) === Yok) o.length else (if (m == "substr") s + say(a[1]).toInt() else say(a[1]).toInt()).coerceIn(0, o.length); o.substring(kotlin.math.min(s, e), kotlin.math.max(s, e)) }
    "split" -> if (a.al(0) === Yok) diz(o) else if (a[0] == "") Dizi(o.map { it.toString() }) else if (a[0] is Duzen) Dizi(o.split((a[0] as Duzen).r)) else Dizi(o.split(yaz(a[0]))); "startsWith" -> o.startsWith(yaz(a[0])); "endsWith" -> o.endsWith(yaz(a[0])); "includes" -> yaz(a[0]) in o; "indexOf" -> o.indexOf(yaz(a[0])).toDouble(); "charAt" -> o.getOrNull(say(a.al(0)).toInt())?.toString() ?: ""; "charCodeAt" -> o.getOrNull(say(a.al(0)).toInt())?.code?.toDouble() ?: Double.NaN
    "toLowerCase" -> o.lowercase(Locale.ROOT); "toUpperCase" -> o.uppercase(Locale.ROOT); "toLocaleLowerCase" -> o.lowercase(TR); "toLocaleUpperCase" -> o.uppercase(TR); "trim" -> o.trim(); "padStart" -> o.padStart(say(a[0]).toInt(), yaz(a[1])[0]); "padEnd" -> o.padEnd(say(a[0]).toInt(), yaz(a[1])[0]); "repeat" -> o.repeat(say(a[0]).toInt()); "concat" -> o + a.joinToString("") { yaz(it) }; "toString" -> o; "localeCompare" -> o.compareTo(yaz(a[0])).toDouble()
    "replace", "replaceAll" -> { val y = a[1]; val d = a[0]; if (d is Duzen) { val g: (MatchResult) -> CharSequence = { r -> if (y is Fn) yaz(y.f(r.groupValues.toTypedArray())) else Regex("\\$([\\d&])").replace(yaz(y)) { q -> if (q.groupValues[1] == "&") r.value else r.groupValues.getOrElse(q.groupValues[1].toInt()) { "" } } }; if ('g' in d.b) d.r.replace(o, g) else d.r.find(o)?.let { o.replaceRange(it.range, g(it)) } ?: o } else { val v = if (y is Fn) yaz(y.f(arrayOf(d))) else yaz(y); if (m == "replaceAll") o.replace(yaz(d), v) else o.replaceFirst(yaz(d), v) } }
    "match" -> { val d = a[0] as Duzen; if ('g' in d.b) d.r.findAll(o).map { it.value }.toList().let { if (it.isEmpty()) null else Dizi(it) } else d.r.find(o)?.let { Dizi(it.groupValues) } }; "at" -> { val i = say(a[0]).toInt().let { if (it < 0) o.length + it else it }; o.getOrNull(i)?.toString() ?: Yok }; else -> error("metin.$m")
}
private fun sayiIs(o: Double, m: String, a: Array<out Any?>): Any? = when (m) {
    "toFixed" -> BigDecimal(o).setScale(if (a.isEmpty()) 0 else say(a[0]).toInt(), RoundingMode.HALF_UP).toPlainString(); "toString" -> if (a.isEmpty()) sayiYaz(o) else o.toLong().toString(say(a[0]).toInt()); "toLocaleString" -> { val s = sayiYaz(yuvarla(o * 1000) / 1000).split("."); val t = s[0].reversed().chunked(3).joinToString(".").reversed().replace("-.", "-"); if (s.size > 1) t + "," + s[1] else t }; else -> error("sayı.$m")
}
fun genel(ad: String, vararg a0: Any?): Any? { val a = duz(a0); return when (ad) {
    "Object.keys" -> Dizi(anahtarlar(a[0])); "Object.values" -> Dizi(if (a[0] is Dizi) a[0] as Dizi else (a[0] as Nes).let { o -> o.adlar().map { o.al(it) } }); "Object.entries" -> Dizi(anahtarlar(a[0]).map { diz(it, ob(a[0], it)) })
    "Object.assign" -> { for (x in a.drop(1)) for (k in anahtarlar(x)) ata(a[0], k, ob(x, k)); a[0] }; "Object.fromEntries" -> Nes().also { o -> for (x in yinele(a[0])) o[yaz(sira(x, 0))] = sira(x, 1) }; "Object.freeze" -> a[0]; "Array.isArray" -> a[0] is Dizi
    "Array.from" -> { val l = if (a[0] is Nes) List(say(ob(a[0], "length")).toInt()) { Yok } else yinele(a[0]); val f = a.al(1); Dizi(if (f is Fn) l.mapIndexed { i, x -> f.f(arrayOf(x, i.toDouble())) } else l) }
    "JSON.stringify" -> Json.yaz(a[0]); "JSON.parse" -> Json.oku(yaz(a[0])); "Number.isInteger" -> (a[0] as? Double)?.let { it == floor(it) && !it.isInfinite() } ?: false; "Number.isFinite" -> (a[0] as? Double)?.isFinite() ?: false; "Promise.resolve" -> Bos; else -> error(ad)
} }

object Json {
    fun yaz(x: Any?): String = StringBuilder().also { y(x, it) }.toString()
    private fun y(x: Any?, b: StringBuilder) { when (x) { null, Yok, is Fn -> b.append("null"); is Boolean -> b.append(x); is Double -> b.append(if (x.isFinite()) sayiYaz(x) else "null"); is String -> m(x, b)
        is Dizi -> { b.append('['); x.forEachIndexed { i, v -> if (i > 0) b.append(','); y(v, b) }; b.append(']') }; is Nes -> { b.append('{'); var i = 0; for (k in x.adlar()) { val v = x.al(k); if (v === Yok || v is Fn) continue; if (i++ > 0) b.append(','); m(k, b); b.append(':'); y(v, b) }; b.append('}') }; else -> b.append("{}") } }
    private fun m(s: String, b: StringBuilder) { b.append('"'); for (c in s) when { c == '"' -> b.append("\\\""); c == '\\' -> b.append("\\\\"); c == '\n' -> b.append("\\n"); c == '\r' -> b.append("\\r"); c == '\t' -> b.append("\\t"); c < ' ' -> b.append("\\u%04x".format(c.code)); else -> b.append(c) }; b.append('"') }
    fun oku(s: String): Any? { var i = 0; fun bosluk() { while (i < s.length && s[i] <= ' ') i++ }; fun bekle(c: Char) { check(i < s.length && s[i] == c) { "bozuk kayıt: $i" }; i++ }
        fun metin(): String { bekle('"'); val b = StringBuilder(); while (s[i] != '"') { if (s[i] == '\\') { i++; when (val c = s[i]) { 'n' -> b.append('\n'); 't' -> b.append('\t'); 'r' -> b.append('\r'); 'b' -> b.append('\b'); 'f' -> b.append('\u000c'); 'u' -> { b.append(s.substring(i + 1, i + 5).toInt(16).toChar()); i += 4 }; else -> b.append(c) } } else b.append(s[i]); i++ }; i++; return b.toString() }
        fun deger(): Any? { bosluk(); return when (s[i]) { '{' -> { i++; val o = Nes(); bosluk(); if (s[i] == '}') i++ else while (true) { bosluk(); val k = metin(); bosluk(); bekle(':'); o[k] = deger(); bosluk(); if (s[i] == ',') i++ else { bekle('}'); break } }; o }; '[' -> { i++; val o = Dizi(); bosluk(); if (s[i] == ']') i++ else while (true) { o.add(deger()); bosluk(); if (s[i] == ',') i++ else { bekle(']'); break } }; o }; '"' -> metin(); 't' -> { i += 4; true }; 'f' -> { i += 5; false }; 'n' -> { i += 4; null }; else -> { val b = i; while (i < s.length && s[i] in "+-0123456789.eE") i++; s.substring(b, i).toDouble() } } }
        return deger().also { bosluk(); check(i == s.length) { "bozuk kayıt" } } }
}

// ---- saat ve zamanlayıcılar ----
object Zaman {
    var saat: () -> Double = { System.currentTimeMillis().toDouble() }; var zar: () -> Double = Math::random; var hata: (Throwable) -> Unit = { it.printStackTrace() }
    private class Is(val no: Double, var an: Double, var kuyruk: Double, val ara: Double, val f: Any?, val a: Array<out Any?>)
    private val isler = TreeSet<Is>(compareBy<Is> { it.an }.thenBy { it.kuyruk }); private val harita = HashMap<Double, Is>(); private var sayac = 0.0; private var siradaki = 0.0; private var icinde = false
    fun bildir(e: Throwable) = hata(e)
    fun ekle(f: Any?, sure: Any?, tekrar: Boolean, a: Array<out Any?>): Double { var s = tamSayi(sure); if (s.isNaN() || s < 0) s = 0.0; if (s == 0.0) s = if (icinde) 1.0 else 0.0; val i = Is(++sayac, saat() + s, ++siradaki, if (tekrar) enb(1.0, s) else 0.0, f, a); isler.add(i); harita[i.no] = i; return i.no }
    fun cikar(no: Any?) { harita.remove(say(no))?.let { isler.remove(it) } }
    /** Saat dışarıdan ileri alındığında bekleyen işler de aynı kadar ötelenir. */
    fun kaydir(ms: Double) { val l = isler.toList(); isler.clear(); for (i in l) { i.an += ms; isler.add(i) } }
    fun temizle() { isler.clear(); harita.clear() }
    /** Vakti gelen işleri sırayla yapar. sanal verilirse saat her işin anına getirilir (denemeler için). */
    fun ilerle(son: Double, sanal: ((Double) -> Unit)? = null) { icinde = true; var n = 0; while (isler.isNotEmpty()) { val i = isler.first(); if (i.an > son) break; isler.remove(i); sanal?.invoke(i.an); if (i.ara > 0) { i.an = if (sanal != null) i.an + i.ara else enb(i.an + i.ara, son - i.ara); i.kuyruk = ++siradaki; isler.add(i) } else harita.remove(i.no); try { cal(i.f, *i.a) } catch (e: Exception) { hata(e) }; if (sanal == null && ++n > 2000) break }; sanal?.invoke(son); icinde = false }
}
fun simdi(): Double = floor(Zaman.saat()); fun rastgele(): Double = Zaman.zar()
/** requestAnimationFrame: işleve o anın zamanını verir. */
fun kareSonra(f: Any?): Any? = Zaman.ekle(Fn { cal(f, simdi()) }, 16.0, false, arrayOf())
fun sonra(f: Any?, s: Any? = 0.0, vararg a: Any?): Any? = Zaman.ekle(f, s, false, a); fun surekli(f: Any?, s: Any? = 0.0, vararg a: Any?): Any? = Zaman.ekle(f, s, true, a); fun iptal(n: Any? = Yok): Any? { Zaman.cikar(n); return Yok }
class Tarih(vararg a: Any?) {
    var ms: Double = if (a.isEmpty()) simdi() else if (a.size == 1) say(a[0]) else LocalDateTime.of(say(a[0]).toInt(), 1, 1, 0, 0).plusMonths(say(a[1]).toLong()).plusDays((if (a.size > 2) say(a[2]).toLong() else 1L) - 1).let { it.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli().toDouble() }
    private val t get() = Instant.ofEpochMilli(ms.toLong()).atZone(ZoneId.systemDefault())
    fun cagir(m: String, a: Array<out Any?>): Any? = when (m) { "getTime", "valueOf" -> ms; "getDay" -> (t.dayOfWeek.value % 7).toDouble(); "getDate" -> t.dayOfMonth.toDouble(); "getMonth" -> (t.monthValue - 1).toDouble(); "getFullYear" -> t.year.toDouble(); "getHours" -> t.hour.toDouble(); "getMinutes" -> t.minute.toDouble(); "getSeconds" -> t.second.toDouble()
        "setHours" -> { var q = t.toLocalDate().atStartOfDay().plusHours(say(a[0]).toLong()); q = q.plusMinutes(if (a.size > 1) say(a[1]).toLong() else t.minute.toLong()).plusSeconds(if (a.size > 2) say(a[2]).toLong() else t.second.toLong()); ms = q.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() + if (a.size > 3) say(a[3]) else ms % 1000; ms }
        "setDate" -> { ms = t.withDayOfMonth(1).plusDays(say(a[0]).toLong() - 1).toInstant().toEpochMilli().toDouble(); ms }; "toDateString" -> t.toLocalDate().toString(); else -> error("tarih.$m") }
    override fun toString() = t.toString()
}
