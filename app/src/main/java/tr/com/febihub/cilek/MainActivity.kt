package tr.com.febihub.cilek

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.InputType
import android.text.TextWatcher
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.FrameLayout
import tr.com.febihub.cilek.ekran.*
import tr.com.febihub.cilek.sayfa.Sayfa
import java.io.File

class MainActivity : Activity() {
    private lateinit var oyun: OyunYuzu; private lateinit var yazi: EditText; private var kendim = false

    /** Kayıt bir dosyada durur; yazma yarıda kalsa bile eski kayıt bozulmaz. */
    private inner class Dosya : Depo { private val d = File(filesDir, "kayit").also { it.mkdirs() }; private fun f(k: String) = File(d, k.filter { it.isLetterOrDigit() || it == '_' } + ".txt")
        override fun oku(k: String): String? = f(k).let { if (it.exists()) it.readText() else null }
        override fun yaz(k: String, v: String) { val t = File(d, f(k).name + ".yeni"); t.writeText(v); if (!t.renameTo(f(k))) f(k).writeText(v) }
        override fun sil(k: String) { f(k).delete() } }

    override fun onCreate(b: Bundle?) {
        super.onCreate(b); window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); val ust = UstYuz(this)
        yazi = EditText(this).apply { alpha = 0f; isSingleLine = true; imeOptions = EditorInfo.IME_ACTION_DONE or EditorInfo.IME_FLAG_NO_EXTRACT_UI or EditorInfo.IME_FLAG_NO_FULLSCREEN; inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_WORDS or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS; setOnEditorActionListener { _, _, _ -> oyun.yap { Sayfa.odakla(null) }; true }
            addTextChangedListener(object : TextWatcher { override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}; override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}; override fun afterTextChanged(s: Editable?) { if (!kendim) { val m = s.toString(); oyun.yap { Sayfa.yazildi(m) } } } }) }
        oyun = OyunYuzu(this, ust, Dosya(), { runOnUiThread { finishAndRemoveTask(); android.os.Process.killProcess(android.os.Process.myPid()) } }) { m, boy, _ -> runOnUiThread { klavye(m, boy) } }
        if (packageName.endsWith(".deneme")) oyun.kucult = intent.getFloatExtra("kucult", 1f)
        setContentView(FrameLayout(this).apply { addView(yazi, FrameLayout.LayoutParams(10, 10)); addView(oyun); addView(ust) })
        // yalnızca deneme sürümünde: sanal telefonda hazır kayıtla açmak için
        if (packageName.endsWith(".deneme")) intent.getStringExtra("kayit")?.let { k -> Dosya().yaz("cilekhanedani", String(android.util.Base64.decode(k, 0))) }
    }
    private fun klavye(m: String?, boy: Int) { val k = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager; if (m == null) { k.hideSoftInputFromWindow(yazi.windowToken, 0); yazi.clearFocus(); return }; kendim = true; yazi.filters = arrayOf(InputFilter.LengthFilter(boy)); yazi.setText(m); yazi.setSelection(yazi.text.length); kendim = false; yazi.requestFocus(); k.showSoftInput(yazi, 0) }
    @Deprecated("Eski geri tuşu; her sürümde çalışır") override fun onBackPressed() { oyun.geri() }
    override fun onResume() { super.onResume(); oyun.onResume(); oyun.gorunurluk(false) }
    override fun onPause() { oyun.gorunurluk(true); val b = java.util.concurrent.CountDownLatch(1); oyun.yap { b.countDown() }; b.await(400, java.util.concurrent.TimeUnit.MILLISECONDS); oyun.onPause(); super.onPause() }
    override fun onWindowFocusChanged(o: Boolean) {
        super.onWindowFocusChanged(o); if (!o) return
        if (Build.VERSION.SDK_INT >= 30) { @Suppress("DEPRECATION") window.setDecorFitsSystemWindows(false); window.insetsController?.apply { systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE; hide(WindowInsets.Type.systemBars()) } }
        else @Suppress("DEPRECATION") { window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION }
    }
}
