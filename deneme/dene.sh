#!/bin/bash
# Sanal telefonda deneme: hazır kayıtla açılış, ekranlar, sonra sıfırdan oyun.
P=tr.com.febihub.cilekhanedani.deneme; O=cikti; K=$(base64 -w0 deneme/kayit.json)
adb() { timeout 60 /usr/bin/env adb "$@"; }
cek() { adb exec-out screencap -p > $O/$1.png; }
bas() { adb shell input tap $1 $2; sleep ${3:-3}; }
adb shell settings put secure immersive_mode_confirmations confirmed; adb shell settings put global hide_error_dialogs 1; adb shell wm size 540x1200; adb shell wm density 180; adb shell settings put system accelerometer_rotation 0
adb install -r $O/oyun.apk; adb logcat -c
adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity --es kayit "$K" --ef kucult .3; sleep 3; cek 0-yukleme
for _ in $(seq 1 45); do adb logcat -d -s Cilek | grep -q "DUNYA" && break; sleep 2; done; sleep 14; cek 1-kayitli
source deneme/adimlar.sh
adb logcat -d -s Cilek AndroidRuntime DEBUG | tee $O/gunluk.txt | tail -40; exit 0
