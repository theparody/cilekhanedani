# Çilek Hanedanı - Yerel Android Uygulaması

WebView yok. Arayüz **Kotlin + Jetpack Compose**, oyun kuralları **Java** (`Game.java`, Android'den bağımsız).
Ses ve titreşim cihazın kendi API'leriyle çalışır; ikonlar `assets/icons` altındaki SVG'lerden çizilir.

## Önemli not (dürüst durum)
Oyun motoru (`Game.java`) derlenip test edildi: kusursuz oynayan bir botla 12 saatlik simülasyonda hata çıkmadı,
tüm tesisler 20. seviyeye ve Efsane rütbesine ulaştı, kayıt gidiş-dönüşü doğru.
**Kotlin arayüz kodu ise henüz bir derleyiciden geçmedi** (geliştirme ortamında Kotlin/Android SDK yoktu).
İlk derlemede küçük bir hata çıkarsa hata metnini olduğu gibi gönder, düzeltilir.

## APK üretmek

### A) Bilgisayara bir şey kurmadan (GitHub)
1. github.com'da ücretsiz hesap aç, **private** bir depo oluştur.
2. Bu klasörün içindekileri (`.github` dahil) depoya yükle.
3. **Actions > Android APK > Run workflow**.
4. Bitince çalıştırma sayfasındaki **Artifacts** bölümünden `cilek-hanedani-debug-apk` dosyasını indir.
   Zip'ten `app-debug.apk` çıkar, telefona atıp kur. Hata verirse log'daki kırmızı satırları bana ilet.

### B) Android Studio ile
Android Studio'da klasörü aç (Open), Gradle senkronizasyonu bitince **Build > Build APK(s)** ya da telefonu bağlayıp ▶.

## Neler var
Çiftlik (ekim / hasat / temizlik, **basılı tutup kaydırarak toplu boyama**, tohum-alet butonlarında **basılı tutarak tekrarlı alım**),
üretim tesisleri (tarif, yükseltme, depo, oto üretim / oto tedarik), 26 beceri (4 kategori), siparişler,
gezgin tüccar (çağırma becerisi dahil), çeşitli görevler (kooperatif siparişi, tadilat, stok vb.) ve **görev değiştirme**,
açılış öğreticisi (karşılama, temizle, görevi aç, ödülü al, rütbe, ekim, hasat; atlanabilir), rütbeler, arazi limiti, zafer ekranı, çevrimdışı üretim, gerçek titreşim ve ses ayarı, otomatik kayıt.

## Web sürümünden farklar
- **Müzik yok** (web sürümünde vardı). Sadece kısa ses efektleri.
- Tohumun yokken karede açılan satın alma penceresi yok; mesaj çıkar ve alttaki "+ Tohum" kullanılır.
- Kayıtlar web sürümüyle **aktarılamaz**, ayrı bir kayıt biçimi kullanır.

## Öğretici
Yeni oyunda otomatik başlar. Eski kayıtlarda çıkmaz; görmek için Ayarlar > Oyunu Sıfırla.

## Klasörler
- `app/src/main/java/.../Game.java` : tüm oyun kuralları. `Defs.java` : web sürümünden otomatik üretilen veri tabloları.
- `app/src/main/java/.../*.kt` : arayüz (Compose), ses, titreşim, kayıt.
- `app/src/main/res` : yazı tipleri (Fredoka), uygulama ikonu, açılış logosu.
- `tools/Sim.java` : motoru botla test eden simülasyon, `tools/TutTest.java` : öğretici adım testi (JDK ile çalışır).

Uygulama kimliği: `tr.com.febihub.cilekhanedani` (`app/build.gradle.kts` içinde, yayınlamadan önce değiştirebilirsin).
Play Store için imzalı AAB gerekir (Android Studio > Build > Generate Signed Bundle).
