package tr.com.febihub.cilek.motor

import android.annotation.SuppressLint
import android.content.Context
import android.opengl.GLSurfaceView
import android.view.MotionEvent
import javax.microedition.khronos.egl.EGL10
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.egl.EGLDisplay
import kotlin.math.*

@SuppressLint("ViewConstructor")
class Gorunum(c: Context, bilgi: (String) -> Unit) : GLSurfaceView(c) {
    val cizer = Cizer(c.assets, bilgi); private var oran = 1f; private var x0 = 0f; private var y0 = 0f; private var ex = 0f; private var ey = 0f; private var kaydi = false; private var son = 0L; private var pu = 0f; private var pa = 0f; private var px = 0f; private var py = 0f; private val esik = 9 * resources.displayMetrics.density

    init { setEGLContextClientVersion(3); setEGLConfigChooser(Secici); preserveEGLContextOnPause = true; setRenderer(cizer) }

    /** Çok yüksek çözünürlüklü ekranlarda en fazla 1080 satır çizilir; fark gözle görülmez, hız çok artar. */
    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) { super.onSizeChanged(w, h, ow, oh); if (h <= 0) return; oran = min(1f, 1080f / min(w, h)); holder.setFixedSize((w * oran).roundToInt(), (h * oran).roundToInt()) }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(e: MotionEvent): Boolean {
        val k = cizer.kamera; val x = e.x * oran; val y = e.y * oran
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> { x0 = e.x; y0 = e.y; ex = x; ey = y; kaydi = false; son = e.eventTime; cizer.dokunuyor = true; cizer.yap { k.vx = 0f; k.vz = 0f } }
            MotionEvent.ACTION_POINTER_DOWN -> { kaydi = true; ikiParmak(e) }
            MotionEvent.ACTION_MOVE -> if (e.pointerCount >= 2) { val u = pu; val a = pa; val ox = px; val oy = py; ikiParmak(e); var da = pa - a; if (da > PI) da -= 2 * PI.toFloat(); if (da < -PI) da += 2 * PI.toFloat(); val z = u / max(20f, pu); val mx = (ox - px) / resources.displayMetrics.density; val my = (oy - py) / resources.displayMetrics.density
                cizer.yap { k.hUzak = (k.hUzak * z).coerceIn(Kamera.EN_YAKIN, Kamera.EN_UZAK); k.hDon += da; val s = k.uzak * .0011f; val c = cos(k.don); val n = sin(k.don); k.hx += (mx * c + my * n) * s; k.hz += (-mx * n + my * c) * s }
            } else {
                if (!kaydi && hypot(e.x - x0, e.y - y0) < esik) return true; if (!kaydi) { kaydi = true; ex = x; ey = y; return true }; val ax = ex; val ay = ey; val q = max(8L, e.eventTime - son); son = e.eventTime; ex = x; ey = y
                cizer.yap { val a = k.zemin(ax, ay); val b = k.zemin(x, y); if (a != null && b != null) { var mx = a[0] - b[0]; var mz = a[1] - b[1]; val l = hypot(mx, mz); val m = k.uzak * .2f; if (l > m) { mx *= m / l; mz *= m / l }; k.hx += mx; k.hz += mz; k.x += mx * .75f; k.z += mz * .75f; k.vx += (mx / q * 1000 - k.vx) * .4f; k.vz += (mz / q * 1000 - k.vz) * .4f; k.hesapla() } }
            }
            MotionEvent.ACTION_POINTER_UP -> { val i = if (e.actionIndex == 0) 1 else 0; ex = e.getX(i) * oran; ey = e.getY(i) * oran; son = e.eventTime }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { val dur = e.eventTime - son > 90; cizer.yap { if (dur) { k.vx = 0f; k.vz = 0f } }; cizer.dokunuyor = false }
        }
        return true
    }
    private fun ikiParmak(e: MotionEvent) { val dx = e.getX(1) - e.getX(0); val dy = e.getY(1) - e.getY(0); pu = hypot(dx, dy); pa = atan2(dy, dx); px = (e.getX(0) + e.getX(1)) / 2; py = (e.getY(0) + e.getY(1)) / 2 }

    private object Secici : EGLConfigChooser {
        override fun chooseConfig(g: EGL10, d: EGLDisplay): EGLConfig {
            for (n in intArrayOf(4, 2, 0)) { val o = arrayOfNulls<EGLConfig>(1); val s = IntArray(1); if (g.eglChooseConfig(d, intArrayOf(EGL10.EGL_RENDERABLE_TYPE, 0x40, EGL10.EGL_RED_SIZE, 8, EGL10.EGL_GREEN_SIZE, 8, EGL10.EGL_BLUE_SIZE, 8, EGL10.EGL_DEPTH_SIZE, 24, EGL10.EGL_SAMPLE_BUFFERS, if (n > 0) 1 else 0, EGL10.EGL_SAMPLES, n, EGL10.EGL_NONE), o, 1, s) && s[0] > 0) return o[0]!! }
            error("uygun ekran ayarı yok")
        }
    }
}
