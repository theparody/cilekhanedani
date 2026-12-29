package tr.com.febihub.cilek

import android.app.Activity
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.window.OnBackInvokedDispatcher
import org.mozilla.geckoview.AllowOrDeny
import org.mozilla.geckoview.ContentBlocking
import org.mozilla.geckoview.GeckoResult
import org.mozilla.geckoview.GeckoRuntime
import org.mozilla.geckoview.GeckoRuntimeSettings
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.GeckoView
import java.io.File

/** Oyunu tam ekran ve yatay çalıştırır. Android WebView kullanılmaz; motor APK'nın içindedir. */
class MainActivity : Activity() {
    companion object { private var motor: GeckoRuntime? = null; private const val ETIKET = "Cilek" }

    private lateinit var gorunum: GeckoView
    private lateinit var sunucu: YerelSunucu
    private var oturum: GeckoSession? = null
    private var cokme = 0

    override fun onCreate(durum: Bundle?) {
        super.onCreate(durum)
        sunucu = YerelSunucu(assets, KayitDeposu(File(filesDir, "kayit"))) { ad, metin -> runOnUiThread { oyundan(ad, metin) } }
        gorunum = GeckoView(this); gorunum.coverUntilFirstPaint(getColor(R.color.acilis)); setContentView(gorunum)
        if (Build.VERSION.SDK_INT >= 33) onBackInvokedDispatcher.registerOnBackInvokedCallback(OnBackInvokedDispatcher.PRIORITY_DEFAULT) { geri() }
        val m = motor ?: GeckoRuntime.create(applicationContext, GeckoRuntimeSettings.Builder()
            .javaScriptEnabled(true).consoleOutput(true).aboutConfigEnabled(false).remoteDebuggingEnabled(false)
            .automaticFontSizeAdjustment(false).fontInflation(false)
            .contentBlocking(ContentBlocking.Settings.Builder().safeBrowsing(ContentBlocking.SafeBrowsing.NONE).antiTracking(ContentBlocking.AntiTracking.NONE).build())
            .build()).also { motor = it }
        ac(m)
    }

    private fun ac(m: GeckoRuntime) {
        val o = GeckoSession(); oturum = o
        o.contentDelegate = object : GeckoSession.ContentDelegate {
            override fun onCrash(session: GeckoSession) = yenidenAc(m)
            override fun onKill(session: GeckoSession) = yenidenAc(m)
        }
        o.navigationDelegate = object : GeckoSession.NavigationDelegate {
            override fun onLoadRequest(session: GeckoSession, request: GeckoSession.NavigationDelegate.LoadRequest): GeckoResult<AllowOrDeny>? =
                if (request.uri.startsWith(sunucu.kok)) GeckoResult.allow() else GeckoResult.deny()
        }
        o.permissionDelegate = object : GeckoSession.PermissionDelegate {
            override fun onContentPermissionRequest(session: GeckoSession, perm: GeckoSession.PermissionDelegate.ContentPermission): GeckoResult<Int>? {
                val ses = perm.permission == GeckoSession.PermissionDelegate.PERMISSION_AUTOPLAY_AUDIBLE || perm.permission == GeckoSession.PermissionDelegate.PERMISSION_AUTOPLAY_INAUDIBLE
                return GeckoResult.fromValue(if (ses) GeckoSession.PermissionDelegate.ContentPermission.VALUE_ALLOW else GeckoSession.PermissionDelegate.ContentPermission.VALUE_DENY)
            }
        }
        o.open(m); gorunum.setSession(o); o.loadUri(sunucu.kok)
    }

    private fun yenidenAc(m: GeckoRuntime) { // bellek azalınca sistem oyun sürecini kapatabilir; kayıt dosyada
        Log.w(ETIKET, "oyun süreci kapandı"); if (++cokme > 5) return finish()
        gorunum.releaseSession(); oturum?.close(); ac(m)
    }

    private fun oyundan(ad: String, metin: String) {
        when (ad) {
            "titre" -> titret(metin.split(',').mapNotNull { it.trim().toLongOrNull()?.coerceIn(0, 2000) })
            "cik" -> moveTaskToBack(true)
            "hazir" -> { cokme = 0; Log.i(ETIKET, "OYUN HAZIR $metin") }
            "hata" -> Log.e(ETIKET, "OYUN HATASI $metin")
        }
    }

    @Suppress("DEPRECATION")
    private fun titret(sure: List<Long>) {
        if (sure.isEmpty()) return; val v = getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator ?: return
        runCatching { v.vibrate(if (sure.size == 1) VibrationEffect.createOneShot(sure[0].coerceAtLeast(1), VibrationEffect.DEFAULT_AMPLITUDE) else VibrationEffect.createWaveform((listOf(0L) + sure).toLongArray(), -1)) }
    }

    /** Geri tuşu önce oyundaki açık pencereyi kapatır; açık pencere yoksa oyun arka plana gider. */
    private fun geri() { if (!sunucu.duyur("geri")) moveTaskToBack(true) }
    @Deprecated("Android 13 öncesi") override fun onBackPressed() = geri()

    override fun onStart() { super.onStart(); oturum?.setActive(true) }
    override fun onStop() { oturum?.setActive(false); super.onStop() }

    override fun onWindowFocusChanged(odak: Boolean) {
        super.onWindowFocusChanged(odak); if (!odak) return
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false)
            window.insetsController?.apply { systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE; hide(WindowInsets.Type.systemBars()) }
        } else @Suppress("DEPRECATION") {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        }
    }
}
