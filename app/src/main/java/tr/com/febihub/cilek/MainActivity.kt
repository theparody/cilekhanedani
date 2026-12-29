package tr.com.febihub.cilek

import android.app.Activity
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.TextView
import tr.com.febihub.cilek.motor.Gorunum

class MainActivity : Activity() {
    private lateinit var g: Gorunum
    override fun onCreate(b: Bundle?) {
        super.onCreate(b); window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); val y = resources.displayMetrics.density; val hiz = TextView(this).apply { setTextColor(Color.WHITE); setBackgroundColor(0x99000000.toInt()); textSize = 13f; setPadding((10 * y).toInt(), (5 * y).toInt(), (10 * y).toInt(), (5 * y).toInt()) }
        g = Gorunum(this) { s -> runOnUiThread { hiz.text = s } }
        // karşılaştırma denemesi: kamerayı web'deki kareyle aynı yere sabitler
        intent.getFloatArrayExtra("kamera")?.let { k -> g.cizer.kamera.apply { x = k[0]; z = k[1]; uzak = k[2]; don = k[3] }; g.cizer.sabit = true; hiz.visibility = View.GONE }
        setContentView(FrameLayout(this).apply { addView(g); addView(hiz, FrameLayout.LayoutParams(-2, -2, Gravity.TOP or Gravity.END).apply { setMargins(0, (12 * y).toInt(), (40 * y).toInt(), 0) }) })
    }
    override fun onResume() { super.onResume(); g.onResume() }
    override fun onPause() { g.onPause(); super.onPause() }
    override fun onWindowFocusChanged(o: Boolean) {
        super.onWindowFocusChanged(o); if (!o) return
        if (Build.VERSION.SDK_INT >= 30) { @Suppress("DEPRECATION") window.setDecorFitsSystemWindows(false); window.insetsController?.apply { systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE; hide(WindowInsets.Type.systemBars()) } }
        else @Suppress("DEPRECATION") { window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION }
    }
}
