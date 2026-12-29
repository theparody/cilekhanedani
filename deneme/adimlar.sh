adb shell input swipe 700 300 500 250 600; sleep 5; cek 2-kaydir
bas 459 511 4; cek 3-tesis
bas 600 100 2
adb shell am force-stop $P; adb shell pm clear $P; adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity; sleep 30; cek 5-yeni
bas 600 300 4; cek 6-yeni2
