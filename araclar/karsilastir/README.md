# HTML ile Kotlin karşılaştırması

Aynı bot, aynı sanal saat ve aynı rastgele diziyle iki sürümü oynatır; her dakika kaydın tamamını karşılaştırır.

1. `cd araclar/karsilastir && npm i jsdom @sinonjs/fake-timers acorn`
2. Çevir: `EK=araclar/karsilastir/bot.js EK_CIKTI=kural/src/test/java/karsilastir/uretilen node araclar/cevir/cevir.js kural/src/main/java/tr/com/febihub/cilek/kural/uretilen`
3. HTML: `TZ=UTC SIM=$PWD/araclar/karsilastir/node_modules/ node araclar/karsilastir/html.js 240 1 /tmp/h.txt`
4. Kotlin: `TZ=UTC gradle -q :kural:karsilastir -Pa="240 1 /tmp/k.txt"`
5. `python3 araclar/karsilastir/fark.py /tmp/h.txt /tmp/k.txt`

`ARA=6` her yarım saatte 6 saat ara verir, `KAYIT=dosya.json` oyunu bir HTML kaydından başlatır.
