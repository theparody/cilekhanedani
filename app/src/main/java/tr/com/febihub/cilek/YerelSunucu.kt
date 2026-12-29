package tr.com.febihub.cilek

import android.content.res.AssetManager
import android.util.Log
import java.io.BufferedInputStream
import java.io.InputStream
import java.io.OutputStream
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.security.SecureRandom
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.concurrent.thread

/**
 * Oyun dosyalarını motora verir ve oyunla uygulama arasında köprü kurar.
 * Yalnızca telefonun içinden (127.0.0.1) ulaşılır; adresteki rastgele anahtarı bilmeyen başka uygulama dosya okuyamaz, kayda dokunamaz.
 */
class YerelSunucu(private val dosyalar: AssetManager, private val kayit: KayitDeposu, private val istek: (String, String) -> Unit) {
    private val yuva = ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"))
    private val anahtar = ByteArray(18).also { SecureRandom().nextBytes(it) }.joinToString("") { "%02x".format(it) }
    private val dinleyenler = CopyOnWriteArrayList<OutputStream>()
    private var sonSira = -1L
    val kok = "http://127.0.0.1:${yuva.localPort}/$anahtar/"

    init {
        thread(isDaemon = true, name = "sunucu") {
            while (!yuva.isClosed) {
                val s = runCatching { yuva.accept() }.getOrNull() ?: break
                thread(isDaemon = true) { runCatching { karsila(s) }.onFailure { runCatching { s.close() } } }
            }
        }
    }

    /** Uygulamadan oyuna haber (geri tuşu). Dinleyen yoksa false. */
    fun duyur(olay: String): Boolean {
        var ulasti = false
        for (d in dinleyenler) runCatching { synchronized(d) { d.write("data: $olay\n\n".toByteArray()); d.flush() }; ulasti = true }.onFailure { dinleyenler.remove(d) }
        return ulasti
    }

    /** Geç kalan eski bir istek yeni kaydın üstüne yazmasın. */
    @Synchronized private fun kaydet(sira: Long, metin: String) { if (sira > sonSira) { kayit.yaz(metin); sonSira = sira } }

    private fun satir(g: InputStream): String {
        val b = StringBuilder(); while (true) { val c = g.read(); if (c < 0 || c == '\n'.code) break; if (c != '\r'.code) b.append(c.toChar()); check(b.length < 16384) }; return b.toString()
    }

    private fun karsila(s: Socket) {
        val g = BufferedInputStream(s.getInputStream()); val c = s.getOutputStream(); val ilk = satir(g).split(' '); var boy = 0
        while (true) { val h = satir(g); if (h.isEmpty()) break; if (h.startsWith("content-length:", true)) boy = h.substringAfter(':').trim().toInt() }
        if (ilk.size < 2 || boy < 0 || boy > 8_000_000) return s.close()
        val yol = ilk[1].substringBefore('?'); if (!yol.startsWith("/$anahtar/")) { cevap(c, 404, "text/plain", ByteArray(0)); return s.close() }
        val ad = yol.removePrefix("/$anahtar/").ifEmpty { "index.html" }
        if (ilk[0] == "POST") {
            val govde = ByteArray(boy); var n = 0; while (n < boy) { val k = g.read(govde, n, boy - n); if (k < 0) return s.close(); n += k }
            val metin = String(govde); val oldu = runCatching { if (ad == "kayit") kaydet(ilk[1].substringAfter("?n=", "0").toLong(), metin) else istek(ad, metin) }.onFailure { Log.e("Cilek", "$ad: ${it.message}") }.isSuccess
            cevap(c, if (oldu) 200 else 500, "text/plain", ByteArray(0)); return s.close()
        }
        if (ad == "olay") { // açık kalan kanal
            c.write("HTTP/1.1 200 OK\r\nContent-Type: text/event-stream\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n: \n\n".toByteArray()); c.flush(); dinleyenler.add(c)
            while (g.read() >= 0) Unit; dinleyenler.remove(c); return s.close()
        }
        val veri = when {
            ad == "yerel.js" -> synchronized(this) { sonSira = -1L; ("window.__KAYIT=" + (kayit.oku() ?: "null") + ";\n").toByteArray() + dosyalar.open("yerel/yerel.js").use { it.readBytes() } }
            ad.contains("..") -> null
            else -> runCatching { dosyalar.open("oyun/$ad").use { it.readBytes() } }.getOrNull()
        }
        if (veri == null) cevap(c, 404, "text/plain", ByteArray(0))
        else cevap(c, 200, tur(ad), if (ad == "index.html") String(veri).replaceFirst("<head>", "<head>\n<script src=\"yerel.js\"></script>").toByteArray() else veri)
        s.close()
    }

    private fun tur(ad: String) = when (ad.substringAfterLast('.')) {
        "html" -> "text/html; charset=utf-8"; "js" -> "text/javascript; charset=utf-8"; "css" -> "text/css; charset=utf-8"
        "webp" -> "image/webp"; "png" -> "image/png"; "woff2" -> "font/woff2"; else -> "application/octet-stream"
    }

    private fun cevap(c: OutputStream, kod: Int, tur: String, veri: ByteArray) {
        c.write("HTTP/1.1 $kod X\r\nContent-Type: $tur\r\nContent-Length: ${veri.size}\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n".toByteArray()); c.write(veri); c.flush()
    }
}
