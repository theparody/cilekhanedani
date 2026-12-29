package tr.com.febihub.cilek.motor

import android.content.res.AssetManager
import android.opengl.GLES30.*
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import android.util.Log
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.*

class Cizer(private val dosya: AssetManager, private val bilgi: (String) -> Unit) : GLSurfaceView.Renderer {
    val kamera = Kamera(); @Volatile var dokunuyor = false; @Volatile var sabit = false; private val isler = java.util.concurrent.ConcurrentLinkedQueue<() -> Unit>()
    private lateinit var s: Sahne; private val prog = HashMap<Int, Program>(); private val golgeProg = HashMap<Int, Program>(); private lateinit var gokP: Program
    private var gFbo = 0; private var gDoku = 0; private var son = 0L; private var t = 0f; private var kare = 0; private var sayac = 0; private var sure = 0f; private var cizim = 0; private var bosVao = 0
    private val gP = FloatArray(16); private val gG = FloatArray(16); private val gVP = FloatArray(16); private val gD = FloatArray(24); private val gunes = FloatArray(3).also { val l = sqrt(34f * 34 + 58 * 58 + 26 * 26); it[0] = -34 / l; it[1] = 58 / l; it[2] = 26 / l }
    companion object { const val GOLGE = 2048 }

    fun yap(f: () -> Unit) { isler.add(f) }

    override fun onSurfaceCreated(gl: GL10?, c: EGLConfig?) {
        val a = System.nanoTime(); prog.clear(); golgeProg.clear(); s = Sahne(dosya); gokP = Program(Golgelendirici.GOK_TEPE, Golgelendirici.GOK_PIKSEL); val o = IntArray(1)
        for (p in s.parcalar) { program(p.malzeme.cesit); golgeProgram(p.malzeme) } // oyun sırasında takılma olmasın diye hepsi baştan derlenir
        glGenVertexArrays(1, o, 0); bosVao = o[0]; glGenTextures(1, o, 0); gDoku = o[0]; glBindTexture(GL_TEXTURE_2D, gDoku); glTexImage2D(GL_TEXTURE_2D, 0, GL_DEPTH_COMPONENT24, GOLGE, GOLGE, 0, GL_DEPTH_COMPONENT, GL_UNSIGNED_INT, null)
        for ((k, v) in listOf(GL_TEXTURE_MIN_FILTER to GL_LINEAR, GL_TEXTURE_MAG_FILTER to GL_LINEAR, GL_TEXTURE_WRAP_S to GL_CLAMP_TO_EDGE, GL_TEXTURE_WRAP_T to GL_CLAMP_TO_EDGE, GL_TEXTURE_COMPARE_MODE to GL_COMPARE_REF_TO_TEXTURE, GL_TEXTURE_COMPARE_FUNC to GL_LEQUAL)) glTexParameteri(GL_TEXTURE_2D, k, v)
        glGenFramebuffers(1, o, 0); gFbo = o[0]; glBindFramebuffer(GL_FRAMEBUFFER, gFbo); glFramebufferTexture2D(GL_FRAMEBUFFER, GL_DEPTH_ATTACHMENT, GL_TEXTURE_2D, gDoku, 0); glDrawBuffers(1, intArrayOf(GL_NONE), 0); glReadBuffer(GL_NONE); glBindFramebuffer(GL_FRAMEBUFFER, 0)
        Log.i("Cilek", "YUKLENDI ${(System.nanoTime() - a) / 1000000} ms ${glGetString(GL_RENDERER)}"); son = 0; kare = 0
    }
    override fun onSurfaceChanged(gl: GL10?, w: Int, h: Int) { kamera.en = w; kamera.boy = h }

    private fun program(c: Int) = prog.getOrPut(c) { val b = Golgelendirici.bayraklar(c); Program(b + Golgelendirici.TEPE, b + Golgelendirici.PIKSEL) }
    private fun golgeProgram(m: Malzeme) = (if (m.alfaEsik > 0) 4 else 0).let { golgeProg.getOrPut(it) { val b = Golgelendirici.bayraklar(it); Program(b + Golgelendirici.GOLGE_TEPE, b + Golgelendirici.GOLGE_PIKSEL) } }

    override fun onDrawFrame(gl: GL10?) {
        val n = System.nanoTime(); val dt = if (son == 0L) .016f else ((n - son) / 1e9f); son = n; val d = min(dt, .08f); if (!sabit) t += d
        while (true) (isler.poll() ?: break)()
        if (sabit) kamera.hesapla() else kamera.adim(d, dokunuyor); cizim = 0
        if (kare++ % 2 == 0) golgeCiz(); ciz()
        if (kare == 3) Log.i("Cilek", "ILK KARE hata=${glGetError()} çizim=$cizim")
        sayac++; sure += dt; if (sure > 1f) { bilgi("${(sayac / sure).roundToInt()} kare/sn, $cizim çizim, ${kamera.en}x${kamera.boy}"); sayac = 0; sure = 0f }
    }

    private fun golgeCiz() {
        val r = (kamera.uzak * .62f).coerceIn(14f, 52f); val q = r * 2 / GOLGE * 8; val sx = (kamera.x / q).roundToInt() * q; val sz = (kamera.z / q).roundToInt() * q
        Matrix.orthoM(gP, 0, -r, r, -r, r, 5f, 170f); Matrix.setLookAtM(gG, 0, sx - 34, 58f, sz + 26, sx, 0f, sz, 0f, 1f, 0f); Matrix.multiplyMM(gVP, 0, gP, 0, gG, 0); duzlemler(gVP, gD)
        glBindFramebuffer(GL_FRAMEBUFFER, gFbo); glViewport(0, 0, GOLGE, GOLGE); glDepthMask(true); glEnable(GL_DEPTH_TEST); glDisable(GL_BLEND); glClear(GL_DEPTH_BUFFER_BIT); var o = -1
        for (p in s.parcalar) { if (!p.golgeVerir) continue; val m = p.malzeme; val g = golgeProgram(m); if (g.id != o) { o = g.id; glUseProgram(o); glUniformMatrix4fv(g.y("uVP"), 1, false, gVP, 0); glUniform1f(g.y("uT"), t); glUniform1i(g.y("uDoku"), 0) }
            glUniform1f(g.y("uR"), m.ruzgar); if (m.alfaEsik > 0) { glUniform1f(g.y("uEsik"), m.alfaEsik); bagla(0, m.doku) }; if (m.ciftYuz) glDisable(GL_CULL_FACE) else { glEnable(GL_CULL_FACE); glCullFace(GL_FRONT) }; parca(p, gD) }
        glCullFace(GL_BACK); glBindFramebuffer(GL_FRAMEBUFFER, 0)
    }

    private fun bagla(b: Int, d: Int) { glActiveTexture(GL_TEXTURE0 + b); glBindTexture(GL_TEXTURE_2D, if (d >= 0) s.dokular[d] else 0) }

    private fun ciz() {
        glViewport(0, 0, kamera.en, kamera.boy); glDepthMask(true); glClear(GL_COLOR_BUFFER_BIT or GL_DEPTH_BUFFER_BIT); glEnable(GL_DEPTH_TEST); glDepthFunc(GL_LEQUAL); var o = -1; var gokCizildi = false
        for (p in s.parcalar) {
            val m = p.malzeme; if (m.harman && !gokCizildi) { gokCiz(); gokCizildi = true; o = -1 }; if (m.saydam <= 0f || m.bulut) continue; val g = program(m.cesit); if (g.id != o) { o = g.id; ortak(g) }
            glUniform3fv(g.y("uRenk"), 1, m.renk, 0); glUniform3fv(g.y("uIsima"), 1, m.isima, 0); glUniform1f(g.y("uPuruz"), m.puruz); glUniform1f(g.y("uMetal"), m.metal); glUniform1f(g.y("uEsik"), m.alfaEsik); glUniform1f(g.y("uSaydam"), m.saydam); glUniform1f(g.y("uNG"), m.normalGuc); glUniform1f(g.y("uKarM"), m.kar); glUniform1f(g.y("uR"), m.ruzgar); glUniform1f(g.y("uMevK"), 0f)
            if (m.doku >= 0) bagla(0, m.doku); if (m.normalDoku >= 0) bagla(1, m.normalDoku); if (m.alfaDoku >= 0) bagla(2, m.alfaDoku)
            if (m.ciftYuz) glDisable(GL_CULL_FACE) else glEnable(GL_CULL_FACE); if (m.harman) { glEnable(GL_BLEND); glBlendFunc(GL_SRC_ALPHA, if (m.topla) GL_ONE else GL_ONE_MINUS_SRC_ALPHA) } else glDisable(GL_BLEND); glDepthMask(m.derinlikYaz); if (m.one) { glEnable(GL_POLYGON_OFFSET_FILL); glPolygonOffset(-2f, -2f) } else glDisable(GL_POLYGON_OFFSET_FILL)
            parca(p, kamera.duzlem)
        }
        if (!gokCizildi) gokCiz(); bulutCiz(); glDepthMask(true); glBindVertexArray(0)
    }

    private fun ortak(g: Program) {
        glUseProgram(g.id); glUniformMatrix4fv(g.y("uVP"), 1, false, kamera.vp, 0); glUniformMatrix4fv(g.y("uGVP"), 1, false, gVP, 0); glUniform1f(g.y("uT"), t); glUniform3fv(g.y("uGoz"), 1, kamera.goz, 0); glUniform3fv(g.y("uGunes"), 1, gunes, 0)
        glUniform3f(g.y("uGunesR"), 3.3f, .79129f * 3.3f, .50888f * 3.3f); glUniform3f(g.y("uUst"), .62396f * .55f, .79130f * .55f, .55f); glUniform3f(g.y("uAlt"), .19462f * .55f, .25415f * .55f, .06848f * .55f); glUniform3f(g.y("uSis"), .521f, .68669f, .7913f); glUniform2f(g.y("uSisM"), kamera.uzak + 38, kamera.uzak + 190)
        glUniform1f(g.y("uGokG"), .62f); glUniform1f(g.y("uGolgeB"), GOLGE.toFloat()); glUniform1f(g.y("uKar"), 0f); glUniform3f(g.y("uMevR"), 1f, 1f, 1f)
        glUniform1i(g.y("uDoku"), 0); glUniform1i(g.y("uNormal"), 1); glUniform1i(g.y("uAlfa"), 2); glUniform1i(g.y("uGolge"), 3); glUniform1i(g.y("uGok"), 4); glActiveTexture(GL_TEXTURE3); glBindTexture(GL_TEXTURE_2D, gDoku); glActiveTexture(GL_TEXTURE4); glBindTexture(GL_TEXTURE_CUBE_MAP, s.gok)
    }

    /** Çiftliğin üstünden süzülen bulut gölgeleri; yakına inince kaybolur. */
    private fun bulutCiz() {
        val p = s.parcalar.firstOrNull { it.malzeme.bulut } ?: return; val m = p.malzeme; val u = ((kamera.uzak - 17) / 13).coerceIn(0f, 1f); val a = .2f * u * u * (3 - 2 * u); if (a < .01f) return
        val g = program(m.cesit); ortak(g); glUniform3fv(g.y("uRenk"), 1, m.renk, 0); glUniform1f(g.y("uSaydam"), a); glUniform1f(g.y("uR"), 0f); bagla(2, m.alfaDoku)
        glUniform3f(g.y("uKay"), kamera.x, 0f, kamera.z + 1); glUniform3f(g.y("uDK"), kamera.x / 260 * 2.2f + t * .0045f, -kamera.z / 260 * 2.2f + t * .0018f, 1.2f)
        glDisable(GL_CULL_FACE); glDisable(GL_POLYGON_OFFSET_FILL); glDisable(GL_DEPTH_TEST); glEnable(GL_BLEND); glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA); glDepthMask(false); parca(p, kamera.duzlem); glEnable(GL_DEPTH_TEST)
        glUniform3f(g.y("uKay"), 0f, 0f, 0f); glUniform3f(g.y("uDK"), 0f, 0f, 0f)
    }

    private fun gokCiz() { glUseProgram(gokP.id); glUniformMatrix4fv(gokP.y("uTers"), 1, false, kamera.ters, 0); glDisable(GL_CULL_FACE); glDisable(GL_BLEND); glDepthMask(false); glBindVertexArray(bosVao); glDrawArrays(GL_TRIANGLES, 0, 3); cizim++ }

    private fun parca(p: Parca, d: FloatArray) {
        if (p.obekler.isEmpty()) { if (!gorunur(d, p.kutu)) return; glBindVertexArray(p.vao); glVertexAttrib3f(4, 1f, 0f, 0f); glVertexAttrib3f(5, 0f, 1f, 0f); glVertexAttrib3f(6, 0f, 0f, 1f); glVertexAttrib3f(7, 0f, 0f, 0f); glVertexAttrib3f(8, 1f, 1f, 1f); glDrawElements(GL_TRIANGLES, p.indis, p.tur, 0); cizim++; return }
        glBindVertexArray(p.vao); glBindBuffer(GL_ARRAY_BUFFER, p.ornekVbo); var i = 0
        while (i < p.obekler.size) { if (!gorunur(d, p.obekler[i].kutu)) { i++; continue }; val ilk = p.obekler[i].ilk; var n = 0; while (i < p.obekler.size && gorunur(d, p.obekler[i].kutu)) { n += p.obekler[i].adet; i++ }; s.ornekBagla(ilk); glDrawElementsInstanced(GL_TRIANGLES, p.indis, p.tur, 0, n); cizim++ }
    }
}
