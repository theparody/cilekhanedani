bas 600 440 5; cek 2-odul
adb shell input swipe 700 300 500 250 600; sleep 6; cek 3-kaydir
bas 459 511 8; cek 4-tesis
bas 1100 40 6
bas 290 30 6; cek 5-mevsim
adb shell am force-stop $P; adb shell pm clear $P; adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity; sleep 25
bas 850 37 3; adb shell input text Ferhat; sleep 5; cek 6-ad; adb shell input keyevent 66; sleep 3
bas 890 485 10; cek 7-basla
bas 600 300 6; cek 8-ogretici
