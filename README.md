# Çilek Hanedanı

3D çilek çiftliği oyunu ve Android uygulaması.

| Klasör | İçinde ne var |
|---|---|
| `3D/` | Oyunun kaynağı: `oyun.js` (kurallar, ekranlar), `dunya.js` (3D dünya), `stil.css`, `index.html`, `motor.js` (three.js) |
| `app/` | Android uygulaması. Oyunu Mozilla GeckoView ile çalıştırır, Android WebView kullanmaz |
| `surum-notlari/` | Releases'ta görünen notlar |
| `deneme/` | Sanal telefonda otomatik deneme |
| `eski-2d/` | Eski 2D sürüm |

## Yeni sürüm çıkarmak

1. `3D/` içindeki oyunu değiştir.
2. `gradle.properties` içinde `surumAdi` ve `surumKodu` değerlerini artır. `surumKodu` her seferinde büyümeli.
3. İstersen `surum-notlari/<surumAdi>.md` yaz.
4. `main`'e gönder. APK birkaç dakikada **Releases**'a gelir ve telefondakinin üstüne kurulur.

`applicationId` ve `app/cilek.keystore` değişmemeli; değişirse yeni APK eskisinin üstüne kurulmaz ve kayıt taşınmaz.

## Site dosyaları

`python3 3D/birlestir.py` komutu `cikti/tek/index.html` (tek dosya) ve `cikti/site/` (her biri 1 MB altında üç dosya) üretir.

## Kayıt

Uygulamada kayıt `files/kayit/kayit.json` dosyasındadır. Oyun her kaydettiğinde yazılır, motor güncellense de durur.
