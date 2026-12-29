#!/bin/bash
# Sanal telefonda motor denemesi: web karesiyle aynı açı, sonra serbest gezinme.
P=tr.com.febihub.cilekhanedani.deneme; O=cikti
adb() { timeout 60 /usr/bin/env adb "$@"; }
cek() { adb exec-out screencap -p > $O/$1.png; }
adb shell settings put secure immersive_mode_confirmations confirmed; adb shell settings put global hide_error_dialogs 1; adb shell wm size 540x1200; adb shell wm density 210
adb install -r $O/oyun.apk; adb logcat -c
adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity --efa kamera 0,-1,62.17799,-0.119932
for _ in $(seq 1 40); do adb logcat -d -s Cilek | grep -q "ILK KARE" && break; sleep 2; done; sleep 8; cek 1-ayni-aci
adb shell am force-stop $P; adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity --efa kamera 2,2,18,0.38; sleep 25; cek 2-yakin
adb shell am force-stop $P; adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity; sleep 25; cek 3-serbest
adb shell input swipe 800 300 500 250 600; sleep 6; cek 4-kaydir
adb logcat -d -s Cilek AndroidRuntime | tee $O/gunluk.txt | tail -20; exit 0
