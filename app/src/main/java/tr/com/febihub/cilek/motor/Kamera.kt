package tr.com.febihub.cilek.motor

import android.opengl.Matrix
import kotlin.math.*

/** Web oyunundaki kameranın aynısı: yakınlaştıkça yatar, bırakınca kayarak durur. */
class Kamera {
    var x = 0f; var z = -1f; var hx = 0f; var hz = -1f; var uzak = 44f; var hUzak = 44f; var don = .38f; var hDon = .38f; var vx = 0f; var vz = 0f
    var en = 1; var boy = 1; val goz = FloatArray(3); val vp = FloatArray(16); val ters = FloatArray(16); private val g = FloatArray(16); private val p = FloatArray(16); val duzlem = FloatArray(24)
    companion object { const val EN_YAKIN = 11f; const val EN_UZAK = 92f }

    fun adim(dt: Float, dokunuyor: Boolean) {
        val k = 1 - exp(-dt * 9); if (!dokunuyor) { hx += vx * dt; hz += vz * dt; val f = exp(-dt * 5); vx *= f; vz *= f }
        hx = hx.coerceIn(-34f, 34f); hz = hz.coerceIn(-34f, 34f); x += (hx - x) * k; z += (hz - z) * k; uzak += (hUzak - uzak) * k; don += (hDon - don) * k; hesapla()
    }
    fun hesapla() {
        val t = ((uzak - EN_YAKIN) / (70f - EN_YAKIN)).coerceIn(0f, 1f); val egim = .62f + .38f * (t * t * (3 - 2 * t)); val c = cos(egim) * uzak
        goz[0] = x + sin(don) * c; goz[1] = sin(egim) * uzak; goz[2] = z + cos(don) * c; Matrix.setLookAtM(g, 0, goz[0], goz[1], goz[2], x, .4f, z, 0f, 1f, 0f); Matrix.perspectiveM(p, 0, 38f, en.toFloat() / boy, 1f, 700f); Matrix.multiplyMM(vp, 0, p, 0, g, 0); Matrix.invertM(ters, 0, vp, 0); duzlemler(vp, duzlem)
    }
    /** Ekran noktasının zemindeki yeri. */
    fun zemin(ex: Float, ey: Float): FloatArray? {
        val a = nokta(ex, ey, -1f); val b = nokta(ex, ey, 1f); val dy = b[1] - a[1]; if (abs(dy) < 1e-6) return null; val t = (.12f - a[1]) / dy; return if (t < 0) null else floatArrayOf(a[0] + (b[0] - a[0]) * t, a[2] + (b[2] - a[2]) * t)
    }
    private fun nokta(ex: Float, ey: Float, d: Float): FloatArray { val o = FloatArray(4); Matrix.multiplyMV(o, 0, ters, 0, floatArrayOf(ex / en * 2 - 1, 1 - ey / boy * 2, d, 1f), 0); return floatArrayOf(o[0] / o[3], o[1] / o[3], o[2] / o[3]) }
}

fun duzlemler(m: FloatArray, o: FloatArray) { for (i in 0..5) for (j in 0..3) { val s = if (i % 2 == 0) 1 else -1; o[i * 4 + j] = m[j * 4 + 3] + s * m[j * 4 + i / 2] } }
fun gorunur(d: FloatArray, k: FloatArray): Boolean { for (i in 0..5) { val a = d[i * 4]; val b = d[i * 4 + 1]; val c = d[i * 4 + 2]; if (a * (if (a > 0) k[3] else k[0]) + b * (if (b > 0) k[4] else k[1]) + c * (if (c > 0) k[5] else k[2]) + d[i * 4 + 3] < 0) return false }; return true }
