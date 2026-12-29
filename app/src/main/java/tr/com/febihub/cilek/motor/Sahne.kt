package tr.com.febihub.cilek.motor

import android.content.res.AssetManager
import android.graphics.BitmapFactory
import android.opengl.GLES30.*
import java.nio.ByteBuffer
import java.nio.ByteOrder

class Malzeme(
    val renk: FloatArray, val puruz: Float, val metal: Float, val isima: FloatArray, val alfaEsik: Float, val saydam: Float, val normalGuc: Float,
    val kar: Float, val ruzgar: Float, val doku: Int, val normalDoku: Int, val alfaDoku: Int, private val bayrak: Int, val mevsim: Int,
) {
    val harman get() = bayrak and 2 != 0; val derinlikYaz get() = bayrak and 4 != 0; val ciftYuz get() = bayrak and 8 != 0; val topla get() = bayrak and 16 != 0; val one get() = bayrak and 32 != 0; val bulut get() = duz && alfaDoku >= 0; val duz get() = bayrak and 64 != 0; val yaprak get() = bayrak and 128 != 0
    /** Gölgelendirici çeşidi: yalnızca gereken hesap yapılır. */
    val cesit get() = (if (doku >= 0) 1 else 0) or (if (normalDoku >= 0) 2 else 0) or (if (alfaEsik > 0) 4 else 0) or (if (alfaDoku >= 0) 8 else 0) or (if (yaprak) 16 else 0) or (if (ciftYuz) 32 else 0) or (mevsim shl 6) or (if (kar > 0) 256 else 0) or (if (duz) 512 else 0)
}

class Obek(val ilk: Int, val adet: Int, val kutu: FloatArray)
class Parca(val malzeme: Malzeme, val golgeVerir: Boolean, val golgeAlir: Boolean, val sira: Int, val vao: Int, val ornekVbo: Int, val indis: Int, val tur: Int, val kutu: FloatArray, val obekler: Array<Obek>)

/** araclar/aktar.py'nin web oyunundan aldığı şekiller, dokular ve yerleşim. */
class Sahne(a: AssetManager) {
    val dokular: IntArray; val malzemeler: Array<Malzeme>; val parcalar: List<Parca>; val gok: Int; val govde = 32

    init {
        val b = ByteBuffer.wrap(a.open("sahne.bin").use { it.readBytes() }).order(ByteOrder.LITTLE_ENDIAN)
        val im = ByteArray(4); b.get(im); check(String(im) == "CLK1")
        dokular = IntArray(b.int) { val f = b.get().toInt(); val v = ByteArray(b.int); b.get(v); dokuYukle(v, f and 1 != 0, f and 2 != 0) }
        malzemeler = Array(b.int) {
            val f = FloatArray(16) { b.float }; val i = IntArray(3) { b.int }
            Malzeme(f.copyOfRange(0, 3), f[3], f[4], f.copyOfRange(5, 8), f[8], f[9], f[10], f[11], f[12], i[0], i[1], i[2], b.int, b.int)
        }
        parcalar = List(b.int) { parca(b) }.sortedWith(compareBy({ it.malzeme.harman }, { it.sira }, { it.malzeme.alfaEsik > 0 }, { it.malzeme.cesit }))
        gok = gokYukle(a.open("gok.bin").use { it.readBytes() })
    }

    private fun dilim(b: ByteBuffer, n: Int): ByteBuffer { val d = ByteBuffer.allocateDirect(n).order(ByteOrder.nativeOrder()); val s = b.slice(); s.limit(n); d.put(s); d.flip(); b.position(b.position() + n); return d }

    private fun parca(b: ByteBuffer): Parca {
        val m = malzemeler[b.int]; val g = b.int; val sira = b.int; b.int; val nk = b.int; val ni = b.int; val v = IntArray(1); glGenVertexArrays(1, v, 0); glBindVertexArray(v[0])
        val t = IntArray(3); glGenBuffers(3, t, 0); glBindBuffer(GL_ARRAY_BUFFER, t[0]); glBufferData(GL_ARRAY_BUFFER, nk * govde, dilim(b, nk * govde), GL_STATIC_DRAW)
        glEnableVertexAttribArray(0); glVertexAttribPointer(0, 3, GL_FLOAT, false, govde, 0); glEnableVertexAttribArray(1); glVertexAttribPointer(1, 3, GL_BYTE, true, govde, 12)
        glEnableVertexAttribArray(2); glVertexAttribPointer(2, 2, GL_FLOAT, false, govde, 16); glEnableVertexAttribArray(3); glVertexAttribPointer(3, 3, GL_HALF_FLOAT, false, govde, 24)
        val kisa = nk < 65536; val boy = ni * if (kisa) 2 else 4; glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, t[1]); glBufferData(GL_ELEMENT_ARRAY_BUFFER, boy, dilim(b, boy), GL_STATIC_DRAW); if (kisa && ni % 2 == 1) b.short
        val kutu = FloatArray(6) { b.float }; val no = b.int; var ob = emptyArray<Obek>()
        if (no > 0) {
            glBindBuffer(GL_ARRAY_BUFFER, t[2]); glBufferData(GL_ARRAY_BUFFER, no * 60, dilim(b, no * 60), GL_STATIC_DRAW); for (k in 4..8) { glEnableVertexAttribArray(k); glVertexAttribDivisor(k, 1) }; ornekBagla(0)
            ob = Array(b.int) { Obek(b.int, b.int, FloatArray(6) { b.float }) }
        }
        glBindVertexArray(0); return Parca(m, g and 1 != 0, g and 2 != 0, sira, v[0], if (no > 0) t[2] else 0, ni, if (kisa) GL_UNSIGNED_SHORT else GL_UNSIGNED_INT, kutu, ob)
    }

    /** Örnek dizisinin istenen yerinden başlat: ekranda görünmeyen öbekler hiç çizilmez. */
    fun ornekBagla(ilk: Int) { for (k in 0..4) glVertexAttribPointer(4 + k, 3, GL_FLOAT, false, 60, ilk * 60 + k * 12) }

    private fun dokuYukle(v: ByteArray, srgb: Boolean, tekrar: Boolean): Int {
        val bm = BitmapFactory.decodeByteArray(v, 0, v.size, BitmapFactory.Options().apply { inPremultiplied = false; inScaled = false })!!; val p = ByteBuffer.allocateDirect(bm.byteCount); bm.copyPixelsToBuffer(p); p.flip()
        val t = IntArray(1); glGenTextures(1, t, 0); glBindTexture(GL_TEXTURE_2D, t[0]); glTexImage2D(GL_TEXTURE_2D, 0, if (srgb) GL_SRGB8_ALPHA8 else GL_RGBA8, bm.width, bm.height, 0, GL_RGBA, GL_UNSIGNED_BYTE, p); bm.recycle()
        glGenerateMipmap(GL_TEXTURE_2D); glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR_MIPMAP_LINEAR); val s = if (tekrar) GL_REPEAT else GL_CLAMP_TO_EDGE; glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, s); glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, s)
        if (glGetString(GL_EXTENSIONS)?.contains("texture_filter_anisotropic") == true) glTexParameterf(GL_TEXTURE_2D, 0x84FE, 4f)
        return t[0]
    }

    private fun gokYukle(v: ByteArray): Int {
        val d = ByteBuffer.allocateDirect(v.size).order(ByteOrder.nativeOrder()); d.put(v); val t = IntArray(1); glGenTextures(1, t, 0); glBindTexture(GL_TEXTURE_CUBE_MAP, t[0]); var o = 0
        for (l in 0..5) { val s = 128 shr l; for (y in 0..5) { d.position(o); glTexImage2D(GL_TEXTURE_CUBE_MAP_POSITIVE_X + y, l, GL_RGBA16F, s, s, 0, GL_RGBA, GL_HALF_FLOAT, d); o += s * s * 8 } }
        glTexParameteri(GL_TEXTURE_CUBE_MAP, GL_TEXTURE_MAX_LEVEL, 5); glTexParameteri(GL_TEXTURE_CUBE_MAP, GL_TEXTURE_MIN_FILTER, GL_LINEAR_MIPMAP_LINEAR); glTexParameteri(GL_TEXTURE_CUBE_MAP, GL_TEXTURE_MAG_FILTER, GL_LINEAR); return t[0]
    }
}
