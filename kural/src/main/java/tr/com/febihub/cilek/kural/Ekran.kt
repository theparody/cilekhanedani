package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.Yerli

/** Kuralların ekrana ve 3D dünyaya seslendiği yer. Sayfa motoru ve Android tarafı bunları kendi karşılıklarıyla doldurur. */
object Ekran {
    var isleyici: ((String, Array<out Any?>) -> Any?)? = null
    fun cagir(ad: String, vararg a: Any?): Any? = isleyici?.invoke(ad, a) ?: when (ad) { "viewOpen" -> false; "later" -> sonra(a.al(0), a.al(1)); else -> Yok }
}
val G_World: Nes = Nes().apply { eksik = { Fn { Yok } } }; @JvmField var G_devicePixelRatio: Any? = 2.0
@JvmField var G_document: Any? = Bos; @JvmField var G_window: Any? = Bos; @JvmField var G_location: Any? = Bos; @JvmField var G_navigator: Any? = Bos; @JvmField var G_screen: Any? = Bos
val G_performance: Any? = nes("now", Fn { simdi() }); @JvmField var G_innerWidth: Any? = 844.0; @JvmField var G_innerHeight: Any? = 390.0; val G_Boolean: Any? = Fn { a -> dogru(a.al(0)) }
val G_matchMedia: Any? = Fn { nes("matches", true) }; @JvmField var G_addEventListener: Any? = Fn { Yok }; val G_Capacitor: Any? = Bos
val G_Array: Any? = Fn { a -> Dizi(List(say(a[0]).toInt()) { Yok }) }
/** new Image() ve new AudioContext() karşılıkları. */
var G_Image: () -> Any? = { Bos }; var G_ses: () -> Any? = { Bos }
