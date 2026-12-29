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
üretim tesisleri (tarif, yükseltme, depo, oto üretim / oto tedarik), 25 beceri (4 kategori), siparişler,
gezgin tüccar (çağırma becerisi dahil), çeşitli görevler (kooperatif siparişi, tadilat, stok vb.) ve **görev değiştirme**,
açılış öğreticisi (karşılama, temizle, görevi aç, ödülü al, rütbe, ekim, hasat; atlanabilir), rütbeler, arazi limiti, zafer ekranı, çevrimdışı üretim, gerçek titreşim ve ses ayarı, otomatik kayıt.

## Web sürümünden farklar
- **Müzik yok** (web sürümünde vardı). Sadece kısa ses efektleri.
- Tohumun yokken karede açılan satın alma penceresi yok; mesaj çıkar ve alttaki "+ Tohum" kullanılır.
- Kayıtlar web sürümüyle **aktarılamaz**, ayrı bir kayıt biçimi kullanır.

## Öğretici
Yeni oyunda otomatik başlar. Eski kayıtlarda çıkmaz; görmek için Ayarlar > Oyunu Sıfırla.

## Kurallar (özet)
- **Tesis kurmak için rütbe gerekir** (Reçel Fabrikası hariç): Süt fabrikası Kalfa, Meyve sıkacağı ve Fırın Usta, Dondurmacı Toprak Ağası, Şekerci Çilek Kralı. Her tesis ayrıca belirli bir XP ister. Rütbe için tesis gerekmez, yalnızca altın ve XP; tek istisna Efsane (tüm tesisler Sv.10).
- **Tüccar** Kalfa rütbesinden sonra ve Tarihi Çilekli Süt tesisi kurulunca gelir.
- **Bina seviyesi en fazla 10.** Oto tedarik Sv.5'te, oto üretim Sv.10'da açılır.
- **İnşa bedelleri** 400.000 ile 2.000.000 altın arası; ilk inşa için bir önceki ürün de gerekir (Süt: 200 reçel, Meyve suyu: 150 çilekli süt, Fırın: 150 meyve suyu, Dondurmacı: 100 turta, Şekerci: 100 dondurma).
- **Oto tedarik** Sv.5'te görünür ama depo 50/50 olmadan açılmaz.
- **Çilek ihtiyacı çiftlikle büyür:** 5 arazide Reçel 8 çilek, 100 arazide 30 çilek (erken oyun hafif, geç oyun ağır). Sipariş miktarı tesis seviyesine bağlı (Sv.1: en fazla 4 reçel).
- Tariflerde çilek ihtiyacı artırıldı; seviye indirimi en fazla ~%40.
- Becerilerin yüzdeleri düşürüldü; altın ve XP maliyetleri artırıldı.

## Klasörler
- `app/src/main/java/.../Game.java` : tüm oyun kuralları. `Defs.java` : web sürümünden otomatik üretilen veri tabloları.
- `app/src/main/java/.../*.kt` : arayüz (Compose), ses, titreşim, kayıt.
- `app/src/main/res` : yazı tipleri (Fredoka), uygulama ikonu, açılış logosu.
- `tools/Sim.java` : motoru botla test eden simülasyon, `tools/TutTest.java` : öğretici adım testi, `tools/OrderTest.java` : sipariş/enflasyon testi, `tools/RulesTest.java` : rütbe/tesis/depo/beceri kuralları testi, `tools/EarlySim.java` : erken oyun dengesi ölçümü (JDK ile çalışır).

Uygulama kimliği: `tr.com.febihub.cilekhanedani` (`app/build.gradle.kts` içinde, yayınlamadan önce değiştirebilirsin).
Play Store için imzalı AAB gerekir (Android Studio > Build > Generate Signed Bundle).
