bas 600 440 5; cek 2-odul
adb shell input swipe 700 300 500 250 600; sleep 4; cek 3-kaydir
bas 459 511 5; cek 4-tesis
bas 1100 40 4
bas 290 30 4; cek 5-mevsim
adb shell am force-stop $P; adb shell pm clear $P; sleep 2; adb shell am start -W -n $P/tr.com.febihub.cilek.MainActivity --ef kucult .3; sleep 20; cek 6-yeni
bas 850 37 3; adb shell input text Ferhat; sleep 3; cek 7-ad; adb shell input keyevent 66; sleep 3
bas 890 485 8; cek 8-basla
bas 600 300 4; cek 9-ogretici
