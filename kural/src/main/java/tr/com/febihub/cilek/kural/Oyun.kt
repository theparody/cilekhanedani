package tr.com.febihub.cilek.kural

/** HTML oyunundaki açılış sırasının (init) ekransız karşılığı. */
object Oyun {
    var kasa: Any? = Yok
    /** Kaydın saklandığı yer. */
    fun depo(oku: (String) -> String?, yaz: (String, String) -> Unit, sil: (String) -> Unit) { kasa = nes("getItem", Fn { a -> oku(yaz(a[0])) }, "setItem", Fn { a -> yaz(yaz(a[0]), yaz(a[1])); Yok }, "removeItem", Fn { a -> sil(yaz(a[0])); Yok }) }
    /** Tabloları kurar. oku/yaz/sil: kaydın telefonda saklandığı yer. */
    fun kur(oku: (String) -> String?, yaz: (String, String) -> Unit, sil: (String) -> Unit) {
        kurallariKur(); store = nes("getItem", Fn { a -> oku(yaz(a[0])) }, "setItem", Fn { a -> yaz(yaz(a[0]), yaz(a[1])); Yok }, "removeItem", Fn { a -> sil(yaz(a[0])); Yok })
        surekli(askTick_f, 150.0); surekli(Fn { if (dogru(ob(GAME, "world"))) guideTick(); Yok }, 200.0); surekli(catLive_f, 100.0, .1)
    }
    /** Kaydı yükler, çevrimdışı geçen süreyi işler ve oyunun saatlerini başlatır. */
    fun baslat() {
        loadGame(); extrasInit(); melInit(); paintInit(); raceInit(); seferInit(); chefInit(); jobsInit(); val kasa = { ata(GAME, "till", genel("Object.assign", nes("t", veya(ob(GAME, "lastSave")) { simdi() }, "l", 1.0), ob(GAME, "till"))) }; kasa(); stallInit()
        ata(GAME, "catWear", veya(ob(GAME, "catWear")) { diz() }); for (i in yinele(ob(GAME, "items"))) if (es(ob(i, "t"), "kedievi") && dogru(ob(i, "acc")) && !dogru(cm(ob(GAME, "catWear"), "includes", ob(i, "acc")))) cm(ob(GAME, "catWear"), "push", ob(i, "acc")); v8Init(); v9Init(); v10Init(); v14Init()
        if (dogru(ob(GAME, "activeQuest"))) rehydrateQuest(ob(GAME, "activeQuest"))
        for (id in anahtarlar(ob(GAME, "producers"))) { val p = ob(ob(GAME, "producers"), id); ata(p, "level", enk(10.0, say(ob(p, "level")))); val d = veya(ob(p, "maxStorage")) { 5.0 }; ata(p, "maxStorage", enb(say(d), say(depoAt(ob(p, "level"))))); ata(p, "storage", enk(say(veya(ob(p, "storage")) { 0.0 }), say(ob(p, "maxStorage")))); if (say(ob(p, "level")) < 10) ata(p, "auto", false); if (say(ob(p, "level")) < 5) ata(p, "autoCollect", false) }
        if (!dogru(ob(GAME, "startedAt"))) ata(GAME, "startedAt", simdi())
        val tarla = ob(GAME, "farm") as Dizi; if (tarla.isEmpty()) { tarla.add(nes("state", 1.0, "timestamp", simdi(), "hazard", "weed")); ata(GAME, "totalCells", 1.0); ata(GAME, "tutorialStep", 0.0) }
        guideInit(); cm(G_World, "load"); val an = simdi(); processOfflineProduction(); val sinir = 20000 + say(getSkillLevel("auto_clean")) * 25000; var i = 0
        while (i < say(ob(GAME, "totalCells"))) {
            val n = i.toDouble(); if (i >= tarla.size || !dogru(tarla[i])) ata(tarla, n, nes("state", 1.0, "timestamp", simdi(), "hazard", "weed")); val t = tarla[i]; val gecen = an - say(ob(t, "timestamp"))
            when (say(ob(t, "state")).toInt()) {
                3 -> { val s = say(veya(ob(t, "grow")) { growMs(n) }); if (gecen >= s) ata(t, "state", 4.0) else sonra(Fn { if (es(ob(ob(ob(GAME, "farm"), n), "state"), 3.0)) setTileState(n, 4.0); Yok }, s - gecen) }
                5 -> manualClean(n, true)
                2 -> if (gecen > sinir && rastgele() < .6) { ata(t, "state", 1.0); ata(t, "hazard", listOf("weed", "lizard", "snake", "mosquito")[(rastgele() * 4).toInt()]); ata(t, "timestamp", an) }
            }; createCell(n); i++
        }
        val adim = say(ob(GAME, "tutorialStep")); if (!dogru(ob(GAME, "activeQuest")) && (adim >= 10 || adim in 0.0..2.0)) generateNewQuest(); if (!dogru(ob(GAME, "settings"))) ata(GAME, "settings", nes("musicVol", 50.0, "sfxVol", 50.0))
        surekli(updateMerchantTimer_f, 1000.0); surekli(checkWeeds_f, 5000.0); surekli(autoLoop_f, 100.0); surekli(updateOrderTimer_f, 1000.0); surekli(updateUpgradeTimers_f, 100.0); surekli(autoSave_f, 500.0); surekli(updateTutorial_f, 500.0); checkAndBuyLandRight(); if (es(ob(GAME, "buyMode"), "max")) ata(GAME, "buyMode", 100.0)
        sonra(checkDaily_f, 3600.0); extrasTick(); surekli(extrasTick_f, 500.0); checkFarmLevel(); surekli(checkFarmLevel_f, 500.0); obstacleTick(); surekli(obstacleTick_f, 500.0); surekli(ambTick_f, 450.0); ata(ob(GAME, "flags"), "tipsOb", true)
    }
}
