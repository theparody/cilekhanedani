# Çilek Hanedanı

| Klasör | İçinde ne var |
|---|---|
| `3D/` | Oyunun HTML sürümü (v10.1). Kotlin sürümü yalnızca bunu örnek alır. `python3 3D/birlestir.py` site dosyalarını üretir |
| `app/` | Saf Kotlin Android sürümü (OpenGL ES 3.0, WebView veya tarayıcı motoru yok) |
| `kural/` | Oyun kuralları, ekonomi ve kayıt. `uretilen/` klasörü `3D/oyun.js`'ten otomatik çevrilir, elle değiştirilmez |
| `araclar/` | Şekilleri aktaran betikler, kuralları Kotlin'e çeviren araç (`cevir`) ve iki sürümü karşılaştıran deneme (`karsilastir`) |
| `deneme/` | Sanal telefonda otomatik deneme |
| `eski-2d/` | Eski 2D Android sürümü |

## Kotlin sürümünde durum

- [x] 3D motor: ışık, gölge, malzemeler, rüzgâr, gökyüzü, bulut gölgesi, kamera ve parmak hareketleri
- [x] Oyun kuralları, ekonomi, kayıt (HTML ile birebir aynı sonuç; kayıt biçimi de aynı)
- [ ] Kuralların 3D dünyaya bağlanması: tarla, tesis, dokunma
- [ ] Canlılar ve animasyonlar
- [ ] Ekranlar ve öğretici
- [ ] Mini oyunlar, kedi, ses ve müzik
