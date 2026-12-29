package tr.com.febihub.cilek

import java.io.File

/**
 * Oyun kaydı: uygulamanın kendi dosyası. Motorun deposuna güvenilmez; motor ya da adres değişse de kayıt durur.
 * Yazma yarıda kesilirse eski kayıt bozulmaz: önce geçici dosyaya yazılır, sonra adı değiştirilir.
 */
class KayitDeposu(private val klasor: File) {
    private val asil get() = File(klasor, "kayit.json")
    private val yedek get() = File(klasor, "kayit.yedek.json")

    @Synchronized fun oku(): String? = listOf(asil, yedek).firstNotNullOfOrNull { f ->
        runCatching { f.readText() }.getOrNull()?.takeIf { it.startsWith("{") && it.endsWith("}") }
    }

    @Synchronized fun yaz(json: String) {
        require(json.startsWith("{") && json.endsWith("}")) { "kayıt eksik geldi" }
        klasor.mkdirs()
        val gecici = File(klasor, "kayit.yeni")
        gecici.outputStream().use { it.write(json.toByteArray()); it.fd.sync() }
        if (asil.exists()) { yedek.delete(); asil.renameTo(yedek) }
        check(gecici.renameTo(asil)) { "kayıt yazılamadı" }
    }
}
