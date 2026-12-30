package tr.com.febihub.cilek.ekran

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Picture
import android.opengl.GLSurfaceView
import android.util.Log
import android.view.MotionEvent
import android.view.View
import tr.com.febihub.cilek.dunya.*
import tr.com.febihub.cilek.kural.*
import tr.com.febihub.cilek.motor.Ressam
import tr.com.febihub.cilek.sayfa.*
import java.util.concurrent.ConcurrentLinkedQueue
import javax.microedition.khronos.egl.EGL10
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.egl.EGLDisplay
import javax.microedition.khronos.opengles.GL10
import kotlin.math.*

/** Kaydı saklayan yer. */
interface Depo { fun oku(k: String): String?; fun yaz(k: String, v: String); fun sil(k: String) }

/** Düğmeler, yazılar ve pencereler: sayfa motorunun son çizimini gösterir. */
class UstYuz(c: Context) : View(c) { @Volatile private var p: Picture? = null
    fun goster(q: Picture) { p = q; postInvalidateOnAnimation() }
    override fun onDraw(c: Canvas) { p?.let { c.drawPicture(it) } } }

/** Oyunun döngüsü: kurallar, dünya ve sayfa aynı iş parçacığında ilerler. */
@SuppressLint("ViewConstructor")
class OyunYuzu(c: Context, private val ust: UstYuz, private val depo: Depo, private val cikis: () -> Unit, private val klavye: (String?, Int, FloatArray?) -> Unit) : GLSurfaceView(c), GLSurfaceView.Renderer {
    private val kasa = Kasa(c.assets); private val ressam = Ressam(c.assets); private val cizici = TuvalCizici(kasa); private val yog = resources.displayMetrics.density; private val isler = ConcurrentLinkedQueue<() -> Unit>(); private var asama = 0; private var son = 0L; private var oran = 1f; private var sayKare = 0; private var saySure = 0f; private var boyaSure = 0L; private var boyaSay = 0; private var kuralSure = 0L; private var cizSure = 0L; var bilgi: ((String) -> Unit)? = null
    /** Yavaş sanal telefonda 3D'yi küçük çizmek için; telefonda hep 1. */
    var kucult = 1f
    init { setEGLContextClientVersion(3); setEGLConfigChooser(Secici); preserveEGLContextOnPause = true; setRenderer(this) }
    fun yap(f: () -> Unit) { isler.add(f) }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) { super.onSizeChanged(w, h, ow, oh); if (h <= 0) return; oran = min(1f, 1080f / min(w, h)) * kucult; holder.setFixedSize((w * oran).roundToInt(), (h * oran).roundToInt()); val a = w / yog.toDouble(); val b = h / yog.toDouble(); yap { if (asama == 0) { Sayfa.en = a; Sayfa.boy = b } else if (abs(Sayfa.en - a) > .5 || abs(Sayfa.boy - b) > .5) { Tarayici.boyut(a, b) } } }
    override fun onSurfaceCreated(gl: GL10?, e: EGLConfig?) { if (asama >= 2) { ressam.baslat(); android.opengl.GLES30.glDisable(android.opengl.GLES30.GL_DITHER) } }
    override fun onSurfaceChanged(gl: GL10?, w: Int, h: Int) { ressam.en = w; ressam.boy = h }

    override fun onDrawFrame(gl: GL10?) {
        val n = System.nanoTime(); val ham = if (son == 0L) .016 else (n - son) / 1e9; son = n
        try {
            while (true) (isler.poll() ?: break)()
            when (asama) {
                0 -> { if (Sayfa.en < 10) return; val t = System.nanoTime(); Zaman.hata = { h -> Log.e("Cilek", "HATA", h) }; Sayfa.olcer = Olcer { s, k, b -> kasa.en(s, k, b) }; Sayfa.resimBul = { ad -> kasa.resim(ad)?.let { it.width.toDouble() to it.height.toDouble() } }; Sayfa.klavye = { o -> klavyeAc(o) }; val a = context.assets; Tarayici.titret = { titret(it) }; Tarayici.cikis = cikis; Tarayici.kur(a.open("oyun.html").use { String(it.readBytes()) }, a.open("stil.css").use { String(it.readBytes()) }, Sayfa.en, Sayfa.boy, ::islevBul); boya(); asama = 1; for (k in intArrayOf(400, 700, 800, 850)) Log.i("Cilek", "OLCU $k ${kasa.en("Günlük", k, 1000.0)} ${kasa.en(" ", k, 1000.0)} ${kasa.en("n", k, 1000.0)} ${kasa.en("Günlük Ödül", k, 1000.0)}"); Log.i("Cilek", "SAYFA ${(System.nanoTime() - t) / 1000000} ms ${Sayfa.en}x${Sayfa.boy}") }
                1 -> { asama = 2; val t = System.nanoTime(); Hazir.oku(context.assets.open("malz.bin").use { it.readBytes() }); ressam.baslat(); val t1 = System.nanoTime(); Oyun.depo(depo::oku, depo::yaz, depo::sil); kurallariKur(); store = Oyun.kasa; dunyaVerisi(); G_World.putAll(dunyaYuzu() as Nes); G_devicePixelRatio = yog.toDouble(); sahneCiz = { s, k -> val u = System.nanoTime(); ressam.ciz(s, k, false, golgeSirasi); cizSure += System.nanoTime() - u }; resimci = { s, k, b -> kasa.koy(ressam.resimCek(s, k, b)) }; sayfaKur(); Log.i("Cilek", "VERI doku=${(t1 - t) / 1000000} ms kural=${(System.nanoTime() - t1) / 1000000} ms"); son = System.nanoTime() }
                else -> { val t = System.nanoTime(); val once = basladi; Zaman.ilerle(simdi()); if (!once && basladi) { Log.i("Cilek", "DUNYA ${(System.nanoTime() - t) / 1000000} ms"); son = System.nanoTime() }; Sayfa.adim(min(ham, .05)); if (!dongu(ham) && sayKare % 30 == 0) android.opengl.GLES30.glClear(android.opengl.GLES30.GL_COLOR_BUFFER_BIT); kuralSure += System.nanoTime() - t; if (Sayfa.boyaKirli || Boya.hareketli) boya() }
            }
        } catch (h: Throwable) { Log.e("Cilek", "KARE HATASI", h) }
        sayKare++; saySure += ham.toFloat(); if (saySure > 2f) { val s = "${(sayKare / saySure).roundToInt()} kare/sn, ${ressam.cizim} çizim, kural ${"%.1f".format((kuralSure - cizSure) / 1e6 / sayKare)} ms, 3D ${"%.1f".format(cizSure / 1e6 / sayKare)} ms, ekran ${"%.1f".format(boyaSure / 1e6 / max(1, boyaSay))} ms x$boyaSay"; Log.i("Cilek", s); bilgi?.invoke(s); sayKare = 0; saySure = 0f; boyaSure = 0; boyaSay = 0; kuralSure = 0; cizSure = 0 }
    }
    private fun boya() { val t = System.nanoTime(); Sayfa.boyaKirli = false; val p = Picture(); val c = p.beginRecording((Sayfa.en * yog).roundToInt(), (Sayfa.boy * yog).roundToInt()); c.scale(yog, yog); cizici.c = c; try { Boya.ciz(cizici) } finally { p.endRecording() }; ust.goster(p); boyaSure += System.nanoTime() - t; boyaSay++ }
    private fun klavyeAc(o: Oge?) { if (o == null) { klavye(null, 0, null); return }; klavye(yaz(o.al("value")), o.oz["maxlength"]?.toIntOrNull() ?: 100, null) }
    @Suppress("DEPRECATION") private fun titret(l: LongArray) { val v = context.getSystemService(Context.VIBRATOR_SERVICE) as android.os.Vibrator; try { v.vibrate(if (l.size == 1) android.os.VibrationEffect.createOneShot(max(1L, l[0]), android.os.VibrationEffect.DEFAULT_AMPLITUDE) else android.os.VibrationEffect.createWaveform(longArrayOf(0) + l, -1)) } catch (_: Exception) {} }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(e: MotionEvent): Boolean { when (e.actionMasked) {
        MotionEvent.ACTION_DOWN, MotionEvent.ACTION_POINTER_DOWN -> { val i = e.actionIndex; val id = e.getPointerId(i); val x = e.getX(i) / yog.toDouble(); val y = e.getY(i) / yog.toDouble(); yap { Sayfa.bas(id, x, y) } }
        MotionEvent.ACTION_MOVE -> for (i in 0 until e.pointerCount) { val id = e.getPointerId(i); val x = e.getX(i) / yog.toDouble(); val y = e.getY(i) / yog.toDouble(); yap { Sayfa.surukle(id, x, y) } }
        MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> { val i = e.actionIndex; val id = e.getPointerId(i); val x = e.getX(i) / yog.toDouble(); val y = e.getY(i) / yog.toDouble(); yap { Sayfa.birak(id, x, y, false) } }
        MotionEvent.ACTION_CANCEL -> for (i in 0 until e.pointerCount) { val id = e.getPointerId(i); val x = e.getX(i) / yog.toDouble(); val y = e.getY(i) / yog.toDouble(); yap { Sayfa.birak(id, x, y, true) } } }; return true }

    /** Geri tuşu: açık olanı kapatır; kapatacak bir şey yoksa oyundan çıkar. */
    fun geri() = yap { if (asama < 2 || !basladi) { cikis(); return@yap }
        fun acik(id: String) = Sayfa.bul(id)?.sinif?.contains("open") == true
        val dd = Sayfa.govde.gez { "header-dropdown" in it.sinif && "visible" in it.sinif }
        try { if (acik("endgame-screen")) closeEndScreen() else if (acik("custom-modal")) Unit else if (fish != null && fish !== Yok && dogru(fish)) closeFish() else if (acik("catx")) closeCat() else if (dd != null) cm(ob(dd, "classList"), "remove", "visible") else if (dogru(ob(G_World, "placing"))) cm(G_World, "cancelPlace") else if (acik("sheet")) cm(G_World, "closeSheet") else cikis() } catch (h: Exception) { Log.e("Cilek", "geri", h) } }
    fun gorunurluk(g: Boolean) = yap { if (asama >= 2 && basladi) { son = 0L; Tarayici.gorunurluk(g); if (g) saveGame() } }

    private object Secici : EGLConfigChooser { override fun chooseConfig(g: EGL10, d: EGLDisplay): EGLConfig { for (n in intArrayOf(4, 2, 0)) { val o = arrayOfNulls<EGLConfig>(1); val s = IntArray(1); if (g.eglChooseConfig(d, intArrayOf(EGL10.EGL_RENDERABLE_TYPE, 0x40, EGL10.EGL_RED_SIZE, 8, EGL10.EGL_GREEN_SIZE, 8, EGL10.EGL_BLUE_SIZE, 8, EGL10.EGL_DEPTH_SIZE, 24, EGL10.EGL_SAMPLE_BUFFERS, if (n > 0) 1 else 0, EGL10.EGL_SAMPLES, n, EGL10.EGL_NONE), o, 1, s) && s[0] > 0) return o[0]!! }; error("uygun ekran ayarı yok") } }
}
