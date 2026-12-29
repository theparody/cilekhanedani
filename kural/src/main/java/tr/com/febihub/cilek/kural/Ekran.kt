package tr.com.febihub.cilek.kural

/** Kuralların ekrana ve 3D dünyaya seslendiği yer. Android tarafı `isleyici` ve `G_World`'ü kendi karşılıklarıyla doldurur. */
object Ekran {
    var isleyici: ((String, Array<out Any?>) -> Any?)? = null
    fun cagir(ad: String, vararg a: Any?): Any? = isleyici?.invoke(ad, a) ?: when (ad) { "viewOpen" -> false; "later" -> sonra(a.al(0), a.al(1)); else -> Yok }
}
val G_World: Nes = Nes().apply { eksik = { Fn { Yok } } }; val G_devicePixelRatio: Any? = 2.0
val G_document: Nes = Bos; val G_window: Nes = Bos; val G_location: Nes = Bos; val G_navigator: Nes = Bos
val G_performance: Any? = nes("now", Fn { simdi() }); val G_innerWidth: Any? get() = 844.0; val G_innerHeight: Any? get() = 390.0; val G_Boolean: Any? = Fn { a -> dogru(a.al(0)) }
val G_matchMedia: Any? = Fn { nes("matches", true) }
val G_Array: Any? = Fn { a -> Dizi(List(say(a[0]).toInt()) { Yok }) }
