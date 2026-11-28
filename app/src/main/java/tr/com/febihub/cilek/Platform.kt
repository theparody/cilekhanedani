package tr.com.febihub.cilek

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import com.caverock.androidsvg.SVG
import java.util.Random
import java.util.concurrent.Executors
import kotlin.math.PI
import kotlin.math.sin

/** assets/icons altindaki SVG dosyalarini bitmap'e cevirir (onbellekli). */
object SvgIcons {
    private val cache = HashMap<String, ImageBitmap>()

    fun get(ctx: Context, name: String, px: Int): ImageBitmap = cache.getOrPut("$name@$px") {
        val bmp = Bitmap.createBitmap(px, px, Bitmap.Config.ARGB_8888)
        try {
            val svg = SVG.getFromAsset(ctx.assets, "icons/$name.svg")
            svg.setDocumentWidth(px.toFloat())
            svg.setDocumentHeight(px.toFloat())
            svg.renderToCanvas(Canvas(bmp))
        } catch (e: Exception) {
            // ikon yuklenemezse bos kalir
        }
        bmp.asImageBitmap()
    }
}

/** Kisa sentetik ses efektleri (dosya gerektirmez). */
object Sfx {
    private val exec = Executors.newCachedThreadPool()
    private const val RATE = 22050
    private val patterns: Map<String, List<Pair<Int, Int>>> = mapOf(
        "click" to listOf(800 to 25),
        "normal" to listOf(520 to 45),
        "coin" to listOf(880 to 50, 1320 to 70),
        "error" to listOf(200 to 110, 150 to 120),
        "high" to listOf(660 to 70, 880 to 70, 1100 to 110)
    )

    fun play(name: String, vol: Int) {
        if (vol <= 0) return
        val p = patterns[name] ?: patterns.getValue("normal")
        exec.execute {
            try {
                var total = 0
                for (pair in p) total += pair.second * RATE / 1000
                val data = ShortArray(total)
                var pos = 0
                for (pair in p) {
                    val f = pair.first
                    val n = pair.second * RATE / 1000
                    for (i in 0 until n) {
                        val env = 1.0 - i.toDouble() / n
                        val v = sin(2.0 * PI * f * i / RATE) * env * 12000.0 * (vol / 100.0)
                        data[pos++] = v.toInt().toShort()
                    }
                }
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(data.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
                track.write(data, 0, data.size)
                track.play()
                Thread.sleep(total * 1000L / RATE + 80)
                track.release()
            } catch (e: Exception) {
                // ses calinamazsa oyun etkilenmez
            }
        }
    }
}

/** Gercek cihaz titresimi. */
object Haptic {
    private var vib: Vibrator? = null

    @Suppress("DEPRECATION")
    fun init(ctx: Context) {
        vib = ctx.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    }

    fun supported(): Boolean = vib?.hasVibrator() == true

    @Suppress("DEPRECATION")
    fun fire(type: String) {
        val v = vib ?: return
        val pattern: LongArray = when (type) {
            "click" -> longArrayOf(0, 6)
            "coin" -> longArrayOf(0, 14)
            "error" -> longArrayOf(0, 35, 40, 35)
            "high" -> longArrayOf(0, 25, 60, 25)
            else -> longArrayOf(0, 10)
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) v.vibrate(VibrationEffect.createWaveform(pattern, -1))
            else v.vibrate(pattern, -1)
        } catch (e: Exception) {
            // titresim yoksa sessizce gec
        }
    }
}

/** Kayit: SharedPreferences. Bozuk kayit silinmez, yedegi alinir. */
object Store {
    private const val FILE = "save"
    private const val KEY = "data"

    fun load(ctx: Context): Game {
        val sp = ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        val d = sp.getString(KEY, null)
        val now = System.currentTimeMillis()
        if (d == null) return Game.newGame(now, Random())
        return try {
            Game.load(d, now, Random())
        } catch (e: Exception) {
            sp.edit().putString("backup", d).apply()
            Game.newGame(now, Random())
        }
    }

    fun save(ctx: Context, g: Game) {
        ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString(KEY, g.serialize()).apply()
    }

    fun wipe(ctx: Context) {
        ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().remove(KEY).apply()
    }
}
