#!/bin/bash
# Sanal telefonda deneme; .github/workflows/deneme.yml çağırır. Sonuçlar cikti/ içine yazılır. Yazılımsal çizim yavaş olduğu için ekran 1200x540 yapılır.
P=tr.com.febihub.cilekhanedani; O=cikti; R=$O/sonuc.txt; : > $R; BAS=$SECONDS
adb() { timeout 60 /usr/bin/env adb "$@"; } # hiçbir komut denemeyi kilitlemesin
yaz() { echo "$1" | tee -a $R; echo "::notice title=deneme $((SECONDS-BAS))s::$1"; }
cek() { adb exec-out screencap -p > $O/$1.png; }
dokun() { adb shell input tap $1 $2; sleep ${3:-3}; }
bekle() { for _ in $(seq 1 50); do adb logcat -d -s Cilek | grep -q "OYUN HAZIR" && return 0; sleep 3; done; return 1; }
ac() { adb logcat -c; adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity >/dev/null; }
kayit() { adb shell run-as $P cat files/kayit/kayit.json 2>/dev/null; }
ozet() { python3 -c "
import json,sys
try: k=json.loads(json.loads(sys.stdin.read())['cilekhanedani'])
except Exception as e: print('okunamadı',e); sys.exit()
print('ad=%s altın=%s xp=%s tohum=%s eşya=%d' % ((k.get('look') or {}).get('ad'),round(k['money']),k['xp'],k['inventory']['seed'],len(k.get('items',[]))))"; }
adb shell settings put secure immersive_mode_confirmations confirmed; adb shell wm size 540x1200; adb shell wm density 210; adb shell logcat -G 8M; adb shell settings put global hide_error_dialogs 1
adb install -r $O/eski.apk 2>&1 | tail -1; ac
bekle && yaz "açıldı: $(adb logcat -d -s Cilek | grep -m1 'OYUN HAZIR' | sed 's/.*HAZIR //')" || yaz "AÇILMADI"
sleep 45; cek 1-ciftci; dokun 790 55 6; for h in F e r h a t; do adb shell input text $h; sleep 2; done; sleep 4; cek 2-ad
adb shell input keyevent KEYCODE_ENTER; sleep 6; cek 3-ad-bitti; dokun 860 490 25; cek 4-basladi
for i in 1 2 3 4; do dokun 680 465 5; done; cek 5-oyun
olay() { adb logcat -d -b events,main,system,crash | grep -E "am_anr|am_crash|am_kill|am_proc_died|ANR in|FATAL|Input dispatching|Cilek|has died|Reason:" | grep -iE "febihub|cilek|ANR|Reason" | cut -c1-330 > $O/olay-$1.txt; }
olay 1; adb shell dumpsys gfxinfo $P | head -30 > $O/cizim.txt; adb shell dumpsys meminfo $P | head -40 > $O/bellek.txt
adb shell input keyevent KEYCODE_HOME; sleep 15; adb shell am force-stop $P; sleep 2
A=$(kayit); yaz "kayıt: $(echo "$A" | ozet)"
adb install -r $O/yeni.apk 2>&1 | tail -1; yaz "üstüne kuruldu: $(adb shell dumpsys package $P | grep -m1 versionCode | xargs)"
B=$(kayit); [ -n "$A" ] && [ "$A" = "$B" ] && yaz "güncelleme kaydı değiştirmedi" || yaz "KAYIT FARKLI"
ac; bekle && yaz "yeni sürüm açıldı" || yaz "YENİ SÜRÜM AÇILMADI"; sleep 45; cek 6-guncel
adb shell input keyevent KEYCODE_BACK; sleep 6; cek 7-geri; adb shell input keyevent KEYCODE_HOME; sleep 10
yaz "yeni sürümden sonra kayıt: $(kayit | ozet)"
adb logcat -d -s Cilek GeckoConsole AndroidRuntime | tail -200 > $O/gunluk.txt
olay 2; grep -E "OYUN HATASI|FATAL|süreci kapandı" $O/gunluk.txt | head -5 | while read -r l; do yaz "$l"; done
exit 0
