#!/bin/bash
# Sanal telefonda deneme; .github/workflows/deneme.yml çağırır. Sonuçlar cikti/ içine yazılır.
P=tr.com.febihub.cilekhanedani; O=cikti; R=$O/sonuc.txt; : > $R
yaz() { echo "$1" | tee -a $R; echo "::notice title=deneme::$1"; }
cek() { adb exec-out screencap -p > $O/$1.png; }
bekle() { for _ in $(seq 1 60); do adb logcat -d -s Cilek | grep -q "OYUN HAZIR" && return 0; sleep 3; done; return 1; }
ac() { adb logcat -c; adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity >/dev/null; }
kayit() { adb shell run-as $P cat files/kayit/kayit.json 2>/dev/null; }
adb root >/dev/null 2>&1; sleep 3; adb wait-for-device
adb install -r $O/eski.apk; ac; sleep 6; cek 1-acilis
bekle && yaz "açıldı: $(adb logcat -d -s Cilek | grep -m1 'OYUN HAZIR' | sed 's/.*HAZIR //')" || yaz "AÇILMADI"
sleep 8; cek 2-oyun; for i in 1 2 3; do adb shell input tap 1200 540; sleep 3; done; cek 3-dokunus
sleep 12; adb shell input keyevent KEYCODE_HOME; sleep 4; A=$(kayit); yaz "kayıt: ${#A} karakter"
adb shell am force-stop $P; adb install -r $O/yeni.apk && yaz "üstüne kuruldu: $(adb shell dumpsys package $P | grep -m1 versionCode | xargs)"
B=$(kayit); [ -n "$A" ] && [ "$A" = "$B" ] && yaz "güncellemeden sonra kayıt aynı" || yaz "KAYIT FARKLI"
ac; bekle && yaz "yeni sürüm açıldı" || yaz "YENİ SÜRÜM AÇILMADI"; sleep 8; cek 4-guncel
adb shell input keyevent KEYCODE_BACK; sleep 3; cek 5-geri
adb logcat -d -s Cilek GeckoConsole AndroidRuntime Gecko GeckoRuntime | tail -400 > $O/gunluk.txt; adb shell dumpsys meminfo $P | head -40 > $O/bellek.txt
grep -E "OYUN HATASI|FATAL" $O/gunluk.txt | head -5 | while read -r l; do yaz "$l"; done
exit 0
