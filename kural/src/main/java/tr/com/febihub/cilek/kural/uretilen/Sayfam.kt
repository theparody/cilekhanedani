// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

/** Komut yazılarındaki adların karşılığı. */
fun islevBul(ad: String): Any? = when (ad) {
"store" -> store
"GAME" -> GAME
"RANKS_DB" -> RANKS_DB
"nextLandXpCost" -> nextLandXpCost
"COSTS" -> COSTS
"landCost" -> landCost
"MERCHANT_XP_REQ" -> MERCHANT_XP_REQ
"SAVE_KEY" -> SAVE_KEY
"merchantBuyAmount" -> merchantBuyAmount
"ITEMS_INFO" -> ITEMS_INFO
"BUFFS" -> BUFFS
"BUFF_MS" -> BUFF_MS
"buffOn" -> buffOn_f
"SK12" -> SK12
"getSkillLevel" -> getSkillLevel_f
"SKILLS_OLD" -> SKILLS_OLD
"BUILDINGS_DB" -> BUILDINGS_DB
"RPG_TITLES" -> RPG_TITLES
"QTXT" -> QTXT
"qt" -> qt_f
"usableGoods" -> usableGoods_f
"mkReward" -> mkReward_f
"rehydrateQuest" -> rehydrateQuest_f
"syncQuest" -> syncQuest_f
"rerollHtml" -> rerollHtml_f
"rerollQuest" -> rerollQuest_f
"getNextQuest" -> getNextQuest_f
"merchantState" -> merchantState
"nextMerchantTime" -> nextMerchantTime
"tooltipTimeout" -> tooltipTimeout
"orderRefreshTime" -> orderRefreshTime
"audioCtx" -> audioCtx
"startMusicOnInteraction" -> startMusicOnInteraction_f
"init" -> init_f
"updateTutorial" -> updateTutorial_f
"pointToElement" -> pointToElement_f
"resetting" -> resetting
"saveGame" -> saveGame_f
"loadGame" -> loadGame_f
"autoSave" -> autoSave_f
"confirmReset" -> confirmReset_f
"resetGame" -> resetGame_f
"HAPTIC" -> HAPTIC
"NATIVE_H" -> NATIVE_H
"nativeHaptics" -> nativeHaptics_f
"hapticSupported" -> hapticSupported_f
"haptic" -> haptic_f
"lastBeep" -> lastBeep
"SFX" -> SFX
"playSystemBeep" -> playSystemBeep_f
"beepNow" -> beepNow_f
"updateSetting" -> updateSetting_f
"generateNewQuest" -> generateNewQuest_f
"trackQuest" -> trackQuest_f
"claimQuestReward" -> claimQuestReward_f
"claimedAt" -> claimedAt
"tapQuestLine" -> tapQuestLine_f
"toggleQuestDropdown" -> toggleQuestDropdown_f
"toggleMoneyDropdown" -> toggleMoneyDropdown_f
"updateQuestUI" -> updateQuestUI_f
"rankMissingReq" -> rankMissingReq_f
"rankUpReady" -> rankUpReady_f
"updateRankUI" -> updateRankUI_f
"showRankUp" -> showRankUp_f
"buyRank" -> buyRank_f
"createInventoryUI" -> createInventoryUI_f
"toggleBag" -> toggleBag_f
"bagTo" -> bagTo_f
"scrollInv" -> scrollInv_f
"showGlobalTooltip" -> showGlobalTooltip_f
"uiDirty" -> uiDirty
"uiPressed" -> uiPressed
"updateUI" -> updateUI_f
"renderPanels" -> renderPanels_f
"flushUI" -> flushUI_f
"getMaxLand" -> getMaxLand_f
"checkAndBuyLandRight" -> checkAndBuyLandRight_f
"toggleBuyMenu" -> toggleBuyMenu_f
"setBuyMode" -> setBuyMode_f
"COIN" -> COIN
"actBtn" -> actBtn_f
"fmtN" -> fmtN_f
"updateButtonStates" -> updateButtonStates_f
"checkNotifications" -> checkNotifications_f
"toggleNotify" -> toggleNotify_f
"buyLand" -> buyLand_f
"landYield" -> landYield_f
"seedCap" -> seedCap_f
"sikOn" -> sikOn_f
"seedBack" -> seedBack_f
"sellSeeds" -> sellSeeds_f
"buySeed" -> buySeed_f
"addMoney" -> addMoney_f
"addXP" -> addXP_f
"plantAll" -> plantAll_f
"harvestAll" -> harvestAll_f
"cleanAll" -> cleanAll_f
"setupNative" -> setupNative_f
"holdRepeat" -> holdRepeat_f
"setupMerchantHold" -> setupMerchantHold_f
"setupHoldControls" -> setupHoldControls_f
"createCell" -> createCell_f
"updateCellVisual" -> updateCellVisual_f
"handleCellClick" -> handleCellClick_f
"floatAt" -> floatAt_f
"setTileState" -> setTileState_f
"plantSeed" -> plantSeed_f
"checkAllBuildingsMaxed" -> checkAllBuildingsMaxed_f
"manualClean" -> manualClean_f
"finishCleaning" -> finishCleaning_f
"checkWeeds" -> checkWeeds_f
"getSeedCost" -> getSeedCost_f
"marketBase" -> marketBase_f
"VALUE_MULT" -> VALUE_MULT
"strawScale" -> strawScale_f
"refreshValueMult" -> refreshValueMult_f
"itemValue" -> itemValue_f
"getRecipeCost" -> getRecipeCost_f
"getUpgradeTime" -> getUpgradeTime_f
"formatTime" -> formatTime_f
"showBuildingInfo" -> showBuildingInfo_f
"UP_TIER" -> UP_TIER
"upMoney" -> upMoney_f
"upDisc" -> upDisc_f
"startUpgrade" -> startUpgrade_f
"updateUpgradeTimers" -> updateUpgradeTimers_f
"autoLoop" -> autoLoop_f
"secT" -> secT_f
"durT" -> durT_f
"depoAt" -> depoAt_f
"prodMs" -> prodMs_f
"discAt" -> discAt_f
"MERCH" -> MERCH
"needChip" -> needChip_f
"BIMG" -> BIMG
"bimg" -> bimg_f
"fillBimg" -> fillBimg_f
"upCard" -> upCard_f
"factoryHTML" -> factoryHTML_f
"upTap" -> upTap_f
"buildHTML" -> buildHTML_f
"renderBuildings" -> renderBuildings_f
"fxTick" -> fxTick_f
"prodAuto" -> prodAuto_f
"prodMiss" -> prodMiss_f
"depoFull" -> depoFull_f
"popState" -> popState_f
"makeState" -> makeState_f
"popKey" -> popKey_f
"makeKey" -> makeKey_f
"popRing" -> popRing_f
"popHTML" -> popHTML_f
"makeHTML" -> makeHTML_f
"popAria" -> popAria_f
"makeAria" -> makeAria_f
"needToast" -> needToast_f
"popTap" -> popTap_f
"makeTap" -> makeTap_f
"collectTap" -> collectTap_f
"produceTap" -> produceTap_f
"QMAX" -> QMAX
"batchN" -> batchN_f
"canMake" -> canMake_f
"setBatch" -> setBatch_f
"startBatch" -> startBatch_f
"addBatch" -> addBatch_f
"clearQ" -> clearQ_f
"qNext" -> qNext_f
"allList" -> allList_f
"allTap" -> allTap_f
"oldTill" -> oldTill_f
"tillNow" -> tillNow_f
"tillCost" -> tillCost_f
"inTutorialG" -> inTutorialG_f
"tillOn" -> tillOn_f
"tillState" -> tillState_f
"tillTap" -> tillTap_f
"tillUp" -> tillUp_f
"JSIZE" -> JSIZE
"STAMPS" -> STAMPS
"JCD" -> JCD
"jobsOn" -> jobsOn_f
"ownB" -> ownB_f
"jobVal" -> jobVal_f
"JC" -> JC
"jcount" -> jcount_f
"jobHit" -> jobHit_f
"jobRace" -> jobRace_f
"jobProg" -> jobProg_f
"jobDone" -> jobDone_f
"WANT" -> WANT
"FEAST" -> FEAST
"supText" -> supText_f
"pickR" -> pickR_f
"supJob" -> supJob_f
"jobPool" -> jobPool_f
"newJob" -> newJob_f
"jobsInit" -> jobsInit_f
"jobTick" -> jobTick_f
"rwText" -> rwText_f
"claimJob" -> claimJob_f
"skipJob" -> skipJob_f
"startRace" -> startRace_f
"goJob" -> goJob_f
"openBox" -> openBox_f
"takeBox" -> takeBox_f
"renderJobs" -> renderJobs_f
"lineJob" -> lineJob_f
"jobLine" -> jobLine_f
"openJobs" -> openJobs_f
"needOf" -> needOf_f
"nextGood" -> nextGood_f
"freeOf" -> freeOf_f
"shelfBack" -> shelfBack_f
"LIFE_LINES" -> LIFE_LINES
"LIFE_SEA" -> LIFE_SEA
"lifeLine" -> lifeLine_f
"lifeTap" -> lifeTap_f
"PAINTS" -> PAINTS
"PAINT_PART" -> PAINT_PART
"PT" -> PT
"paintInit" -> paintInit_f
"paintParts" -> paintParts_f
"paintOn" -> paintOn_f
"paintPart" -> paintPart_f
"paintUse" -> paintUse_f
"paintHTML" -> paintHTML_f
"RACE_CAT" -> RACE_CAT
"RACE_DAY" -> RACE_DAY
"RACERS" -> RACERS
"RACE_PRIZE" -> RACE_PRIZE
"weekStart" -> weekStart_f
"weekEnd" -> weekEnd_f
"raceOpen" -> raceOpen_f
"raceDay" -> raceDay_f
"raceNew" -> raceNew_f
"raceInit" -> raceInit_f
"raceHit" -> raceHit_f
"rivalPts" -> rivalPts_f
"raceRows" -> raceRows_f
"raceRank" -> raceRank_f
"raceGoals" -> raceGoals_f
"RACE_GIFT" -> RACE_GIFT
"raceTick" -> raceTick_f
"raceEnd" -> raceEnd_f
"raceTake" -> raceTake_f
"raceNote" -> raceNote_f
"renderRace" -> renderRace_f
"CITY" -> CITY
"CIDS" -> CIDS
"YOL_SVG" -> YOL_SVG
"SF" -> SF
"seferOn" -> seferOn_f
"seferAll" -> seferAll_f
"seferOpen" -> seferOpen_f
"HOME" -> HOME
"unAdd" -> unAdd_f
"seferCost" -> seferCost_f
"seferNext" -> seferNext_f
"seferInit" -> seferInit_f
"seferReady" -> seferReady_f
"seferPick" -> seferPick_f
"ldOf" -> ldOf_f
"ldLeft" -> ldLeft_f
"seferLoad" -> seferLoad_f
"seferGo" -> seferGo_f
"seferTake" -> seferTake_f
"renderSefer" -> renderSefer_f
"seferTick" -> seferTick_f
"DISH" -> DISH
"DISH_IC" -> DISH_IC
"POT_COST" -> POT_COST
"USTA_MAX" -> USTA_MAX
"CK" -> CK
"dishLv" -> dishLv_f
"dishMs" -> dishMs_f
"ustaCost" -> ustaCost_f
"ustaNeed" -> ustaNeed_f
"dishMiss" -> dishMiss_f
"dishLock" -> dishLock_f
"chefInit" -> chefInit_f
"openChef" -> openChef_f
"potReady" -> potReady_f
"chefReady" -> chefReady_f
"cookAsk" -> cookAsk_f
"cookStop" -> cookStop_f
"cookBack" -> cookBack_f
"potTake" -> potTake_f
"chefTakeAll" -> chefTakeAll_f
"chefId" -> chefId_f
"learnDish" -> learnDish_f
"ustaUp" -> ustaUp_f
"potBuy" -> potBuy_f
"renderChef" -> renderChef_f
"chefTick" -> chefTick_f
"PRICE" -> PRICE
"STALL_MAX" -> STALL_MAX
"SHELF_LV" -> SHELF_LV
"AUTO_COST" -> AUTO_COST
"HOT_MS" -> HOT_MS
"SV" -> SV
"stallLv" -> stallLv_f
"shelfCount" -> shelfCount_f
"smallK" -> smallK_f
"shelfCap" -> shelfCap_f
"hotBonus" -> hotBonus_f
"sellable" -> sellable_f
"hotNow" -> hotNow_f
"hotLeft" -> hotLeft_f
"unitPrice" -> unitPrice_f
"slowV" -> slowV_f
"lvBonus" -> lvBonus_f
"unitMs" -> unitMs_f
"unitXp" -> unitXp_f
"keepOf" -> keepOf_f
"stallRun" -> stallRun_f
"stallTick" -> stallTick_f
"wantOf" -> wantOf_f
"roomOf" -> roomOf_f
"askOf" -> askOf_f
"pickOf" -> pickOf_f
"shelfQty" -> shelfQty_f
"shelfFill" -> shelfFill_f
"fillAll" -> fillAll_f
"shelfPrice" -> shelfPrice_f
"shelfPick" -> shelfPick_f
"shelfSet" -> shelfSet_f
"hireSeller" -> hireSeller_f
"stallView" -> stallView_f
"stallSub" -> stallSub_f
"stallNote" -> stallNote_f
"perMin" -> perMin_f
"cutT" -> cutT_f
"renderStall" -> renderStall_f
"paintStall" -> paintStall_f
"stallInit" -> stallInit_f
"stallTell" -> stallTell_f
"OFF_MAX" -> OFF_MAX
"offlineRun" -> offlineRun_f
"offlineDo" -> offlineDo_f
"processOfflineProduction" -> processOfflineProduction_f
"gapCheck" -> gapCheck_f
"welcome" -> welcome_f
"roll0" -> roll0
"rollNum" -> rollNum_f
"lastTap" -> lastTap
"calm" -> calm_f
"coinFly" -> coinFly_f
"bigGain" -> bigGain_f
"combo" -> combo
"comboHit" -> comboHit_f
"v23Tick" -> v23Tick_f
"MRATIO" -> MRATIO
"MUSE" -> MUSE_f
"merchPer" -> merchPer_f
"merchSay" -> merchSay_f
"mShot" -> mShot
"merchHold" -> merchHold
"merchHero" -> merchHero_f
"berryN" -> berryN_f
"berryP" -> berryP_f
"berryQ" -> berryQ_f
"berryG" -> berryG_f
"berryBuy" -> berryBuy_f
"berrySell" -> berrySell_f
"berryHTML" -> berryHTML_f
"merchHTML" -> merchHTML_f
"merchGoods" -> merchGoods_f
"buildBuilding" -> buildBuilding_f
"startProduction" -> startProduction_f
"collectProduct" -> collectProduct_f
"neededMerchantGoods" -> neededMerchantGoods_f
"callMerchantCost" -> callMerchantCost_f
"callMerchant" -> callMerchant_f
"generateMerchantItems" -> generateMerchantItems_f
"renderMerchantItems" -> renderMerchantItems_f
"buyMerchItem" -> buyMerchItem_f
"toggleMerchantQty" -> toggleMerchantQty_f
"updateMerchantTimer" -> updateMerchantTimer_f
"updateOrderTimer" -> updateOrderTimer_f
"FLOOD_REF" -> FLOOD_REF
"stockFactor" -> stockFactor_f
"SKILL_COST_MULT" -> SKILL_COST_MULT
"SKILL_COST_GROWTH" -> SKILL_COST_GROWTH
"skillCostOf" -> skillCostOf_f
"renderOrders" -> renderOrders_f
"SHEET_TITLES" -> SHEET_TITLES
"openShop" -> openShop_f
"pickBuyMode" -> pickBuyMode_f
"renderShop" -> renderShop_f
"viewOpen" -> viewOpen_f
"switchView" -> switchView_f
"modalQ" -> modalQ
"showModal" -> showModal_f
"skillDesc" -> skillDesc_f
"SK_CAT" -> SK_CAT
"SK" -> SK
"skPrev" -> skPrev_f
"skHas" -> skHas_f
"skSwap" -> skSwap_f
"skState" -> skState_f
"skIcon" -> skIcon_f
"learnSkill" -> learnSkill_f
"renderSkills" -> renderSkills_f
"checkFarmLock" -> checkFarmLock_f
"getDynamicOrderTime" -> getDynamicOrderTime_f
"showEndScreen" -> showEndScreen_f
"closeEndScreen" -> closeEndScreen_f
"FARM_AREAS" -> FARM_AREAS
"farmLevelFor" -> farmLevelFor_f
"areaText" -> areaText_f
"toastQ" -> toastQ
"toastOn" -> toastOn
"toast" -> toast_f
"nextToast" -> nextToast_f
"checkFarmLevel" -> checkFarmLevel_f
"HELPERS_DB" -> HELPERS_DB
"HELPER_MAX" -> HELPER_MAX
"HELPER_LEVEL" -> HELPER_LEVEL
"digMs" -> digMs_f
"helperCost" -> helperCost_f
"hireHelper" -> hireHelper_f
"helperMode" -> helperMode
"curHelper" -> curHelper
"helperDo" -> helperDo_f
"ITEMS_DB" -> ITEMS_DB
"ITEM_LIMIT" -> ITEM_LIMIT
"countItem" -> countItem_f
"itemCost" -> itemCost_f
"itemBlock" -> itemBlock_f
"startItem" -> startItem_f
"buyItem" -> buyItem_f
"sellItem" -> sellItem_f
"tapItem" -> tapItem_f
"beautyPoints" -> beautyPoints_f
"beautyBonus" -> beautyBonus_f
"NEAR_NEED" -> NEAR_NEED
"nearBonus" -> nearBonus_f
"TRUCK_LEVEL" -> TRUCK_LEVEL
"TRUCK_STAY" -> TRUCK_STAY
"TRUCK_GAP" -> TRUCK_GAP
"truckTick" -> truckTick_f
"truckLoad" -> truckLoad_f
"truckLeave" -> truckLeave_f
"SEASON_MS" -> SEASON_MS
"SEASONS" -> SEASONS
"seasonIdx" -> seasonIdx_f
"seasonLeft" -> seasonLeft_f
"seasonPay" -> seasonPay_f
"seasonTick" -> seasonTick_f
"showSeasons" -> showSeasons_f
"RAIN_MS" -> RAIN_MS
"RAIN_GROW" -> RAIN_GROW
"weatherTick" -> weatherTick_f
"growMs" -> growMs_f
"rainNode" -> rainNode
"rainSound" -> rainSound_f
"ACH_DB" -> ACH_DB
"ACH_GOLD" -> ACH_GOLD
"ACH_XP" -> ACH_XP
"achReady" -> achReady_f
"claimAch" -> claimAch_f
"DAILY" -> DAILY
"dayKey" -> dayKey_f
"checkDaily" -> checkDaily_f
"whenFree" -> whenFree_f
"KINDS" -> KINDS
"G_JOBS" -> G_JOBS
"G_END" -> G_END
"guiding" -> guiding_f
"sheetOn" -> sheetOn_f
"\$id" -> S_id_f
"lblEl" -> lblEl_f
"G_DOT" -> G_DOT
"GUIDE" -> GUIDE
"HINTS" -> HINTS
"CO" -> CO
"guideInit" -> guideInit_f
"guideGo" -> guideGo_f
"guideEnd" -> guideEnd_f
"guideSkip" -> guideSkip_f
"hintDone" -> hintDone_f
"coachHide" -> coachHide_f
"coachShow" -> coachShow_f
"guideTick" -> guideTick_f
"OB_HIT" -> OB_HIT
"obNeed" -> obNeed_f
"obDone" -> obDone_f
"chop" -> chop_f
"catVoice" -> catVoice_f
"catMet" -> catMet_f
"YUZ" -> YUZ
"BOY" -> BOY
"YAPI" -> YAPI
"MK" -> MK
"hexC" -> hexC_f
"swRow" -> swRow_f
"chRow" -> chRow_f
"lookFix" -> lookFix_f
"openMaker" -> openMaker_f
"mkSet" -> mkSet_f
"mkTab" -> mkTab_f
"mkTurn" -> mkTurn_f
"mkRandom" -> mkRandom_f
"renderMaker" -> renderMaker_f
"mkDone" -> mkDone_f
"mePic" -> mePic_f
"layoutMode" -> layoutMode_f
"goWide" -> goWide_f
"stayTall" -> stayTall_f
"canBuildList" -> canBuildList_f
"canItemList" -> canItemList_f
"canLandN" -> canLandN_f
"badge" -> badge_f
"landSeen" -> landSeen
"notifyTick" -> notifyTick_f
"goalNow" -> goalNow_f
"setGoal" -> setGoal_f
"setRange" -> setRange_f
"setMute" -> setMute_f
"setGfx" -> setGfx_f
"setFull" -> setFull_f
"renderSet" -> renderSet_f
"MEL_ALL" -> MEL_ALL
"MEL_N" -> MEL_N
"FD" -> FD
"bInv" -> bInv_f
"bName" -> bName_f
"pairKey" -> pairKey_f
"melOf" -> melOf_f
"melTier" -> melTier_f
"melFound" -> melFound_f
"melChance" -> melChance_f
"melCost" -> melCost_f
"melMs" -> melMs_f
"melPool" -> melPool_f
"melInit" -> melInit_f
"fidReady" -> fidReady_f
"openFid" -> openFid_f
"fidSlot" -> fidSlot_f
"fidPick" -> fidPick_f
"fidGo" -> fidGo_f
"fidOpen" -> fidOpen_f
"renderFid" -> renderFid_f
"fidTick" -> fidTick_f
"kindOpen" -> kindOpen_f
"kindLock" -> kindLock_f
"kindCost" -> kindCost_f
"buyKind" -> buyKind_f
"seedPop" -> seedPop_f
"pickKind" -> pickKind_f
"checkKind" -> checkKind_f
"renderSeedChip" -> renderSeedChip_f
"toggleSeedPop" -> toggleSeedPop_f
"kindRows" -> kindRows_f
"FRIENDS_DB" -> FRIENDS_DB
"STORY_INTRO" -> STORY_INTRO
"SCENES" -> SCENES
"FINALE" -> FINALE
"ENDINGS" -> ENDINGS
"VISIT_GAP" -> VISIT_GAP
"VISIT_STAY" -> VISIT_STAY
"GOLD_NEED" -> GOLD_NEED
"heartSum" -> heartSum_f
"perkOn" -> perkOn_f
"visitTick" -> visitTick_f
"ASK" -> ASK
"openVisit" -> openVisit_f
"askTick" -> askTick_f
"giveVisit" -> giveVisit_f
"finaleReady" -> finaleReady_f
"startFinale" -> startFinale_f
"showFinale" -> showFinale_f
"closeFinale" -> closeFinale_f
"FACES" -> FACES
"WHO" -> WHO
"NOTES" -> NOTES
"face" -> face_f
"dlg" -> dlg
"dlgOpen" -> dlgOpen_f
"dialog" -> dialog_f
"showLine" -> showLine_f
"dlgNext" -> dlgNext_f
"dlgPick" -> dlgPick_f
"closeDlg" -> closeDlg_f
"readStory" -> readStory_f
"heartsHtml" -> heartsHtml_f
"renderFriends" -> renderFriends_f
"FEST_MS" -> FEST_MS
"FESTS" -> FESTS
"RIVALS" -> RIVALS
"festCycle" -> festCycle_f
"festOn" -> festOn_f
"festTick" -> festTick_f
"festTrack" -> festTrack_f
"festWeigh" -> festWeigh_f
"festRows" -> festRows_f
"festTable" -> festTable_f
"showFest" -> showFest_f
"festEnd" -> festEnd_f
"crowTick" -> crowTick_f
"crowAte" -> crowAte_f
"crowGone" -> crowGone_f
"caw" -> caw_f
"FED_MS" -> FED_MS
"isFed" -> isFed_f
"HEN_MS" -> HEN_MS
"HEN_MAX" -> HEN_MAX
"coops" -> coops_f
"henGrow" -> henGrow_f
"henTake" -> henTake_f
"henLeft" -> henLeft_f
"feedItem" -> feedItem_f
"henT" -> henT
"henTick" -> henTick_f
"BAIT_MAX" -> BAIT_MAX
"baitMs" -> baitMs_f
"baits" -> baits_f
"FISH" -> FISH
"PGAMES" -> PGAMES
"PICO" -> PICO
"fish" -> fish
"pnd" -> pnd_f
"clamp" -> clamp_f
"mix" -> mix_f
"rnd" -> rnd_f
"shade" -> shade_f
"mixHex" -> mixHex_f
"pickFish" -> pickFish_f
"logFish" -> logFish_f
"landFish" -> landFish_f
"PD" -> PD
"openFish" -> openFish_f
"closeFish" -> closeFish_f
"pondBack" -> pondBack_f
"pondSize" -> pondSize_f
"pondLoop" -> pondLoop_f
"pondMsg" -> pondMsg_f
"pondHead" -> pondHead_f
"pondHub" -> pondHub_f
"hubCards" -> hubCards_f
"pondPlay" -> pondPlay_f
"pondEnd" -> pondEnd_f
"FPIC" -> FPIC
"fishPic" -> fishPic_f
"fishArt" -> fishArt_f
"sideFish" -> sideFish_f
"SKY" -> SKY
"layer" -> layer_f
"skyArt" -> skyArt_f
"shadeRgb" -> shadeRgb_f
"waterArt" -> waterArt_f
"rays" -> rays_f
"weeds" -> weeds_f
"surf" -> surf_f
"sideScene" -> sideScene_f
"jetty" -> jetty_f
"rod" -> rod_f
"bobber" -> bobber_f
"big" -> big_f
"pop" -> pop_f
"splash" -> splash_f
"bubbles" -> bubbles_f
"fxStep" -> fxStep_f
"fxDraw" -> fxDraw_f
"gauge" -> gauge_f
"pondStep" -> pondStep_f
"pondDraw" -> pondDraw_f
"pondDown" -> pondDown_f
"pondUp" -> pondUp_f
"PGO" -> PGO
"busyTutorial" -> busyTutorial_f
"renderEvents" -> renderEvents_f
"mmssT" -> mmssT_f
"v8Init" -> v8Init_f
"v8Tick" -> v8Tick_f
"FRIEND_LVL" -> FRIEND_LVL
"isMet" -> isMet_f
"RQ" -> RQ
"HEART_REQ" -> HEART_REQ
"heartReqs" -> heartReqs_f
"reqDone" -> reqDone_f
"UNLOCKS" -> UNLOCKS
"INTROS" -> INTROS
"landNeed" -> landNeed_f
"NEWS_IC" -> NEWS_IC
"NFACE" -> NFACE
"newsHTML" -> newsHTML_f
"xpBar" -> xpBar_f
"miniMap" -> miniMap_f
"showFarmLevel" -> showFarmLevel_f
"showLandLimitInfo" -> showLandLimitInfo_f
"isFree" -> isFree_f
"later" -> later_f
"introT" -> introT
"introTick" -> introTick_f
"LETTERS" -> LETTERS
"FIND_SEQ" -> FIND_SEQ
"findLetter" -> findLetter_f
"digFind" -> digFind_f
"treasureTick" -> treasureTick_f
"openChest" -> openChest_f
"BOOK_SETS" -> BOOK_SETS
"renderBook" -> renderBook_f
"claimBook" -> claimBook_f
"WEAR" -> WEAR
"COLORS" -> COLORS
"SONGS" -> SONGS
"AU" -> AU
"isMusicPlaying" -> isMusicPlaying
"auInit" -> auInit_f
"hz" -> hz_f
"voice" -> voice_f
"drum" -> drum_f
"wantSong" -> wantSong_f
"songStep" -> songStep_f
"musicTick" -> musicTick_f
"startMusicLoop" -> startMusicLoop_f
"stopMusicLoop" -> stopMusicLoop_f
"chirp" -> chirp_f
"cricket" -> cricket_f
"owl" -> owl_f
"windOn" -> windOn_f
"ambTick" -> ambTick_f
"v9Init" -> v9Init_f
"v9Tick" -> v9Tick_f
"STAFF" -> STAFF
"ROLE" -> ROLE
"SFACE" -> SFACE
"staffFace" -> staffFace_f
"staffLock" -> staffLock_f
"hireStaff" -> hireStaff_f
"restStaff" -> restStaff_f
"staffRows" -> staffRows_f
"staffShop" -> staffShop_f
"helperOn" -> helperOn_f
"restHelper" -> restHelper_f
"crewCount" -> crewCount_f
"restAll" -> restAll_f
"crewBar" -> crewBar_f
"esc" -> esc_f
"COATS" -> COATS
"CAT_NAMES" -> CAT_NAMES
"CAT_FOOD" -> CAT_FOOD
"CAT_HEART" -> CAT_HEART
"CAT_PERK" -> CAT_PERK
"PET_MS" -> PET_MS
"CT" -> CT
"cats" -> cats_f
"catOf" -> catOf_f
"catHeart" -> catHeart_f
"catName" -> catName_f
"catFav" -> catFav_f
"catCoat" -> catCoat_f
"catEye" -> catEye_f
"catKey" -> catKey_f
"foodCost" -> foodCost_f
"catLove" -> catLove_f
"CSPOT" -> CSPOT
"catSpot" -> catSpot_f
"openCat" -> openCat_f
"closeCat" -> closeCat_f
"catLayout" -> catLayout_f
"bindCat" -> bindCat_f
"it0" -> it0_f
"rubCat" -> rubCat_f
"bellyOK" -> bellyOK_f
"catNo" -> catNo_f
"catCross" -> catCross_f
"catMad" -> catMad_f
"catFull" -> catFull_f
"heartAt" -> heartAt_f
"HEART" -> HEART
"catJoy" -> catJoy_f
"catLive" -> catLive_f
"catTab" -> catTab_f
"feedCat" -> feedCat_f
"nameCat" -> nameCat_f
"coatCat" -> coatCat_f
"callCat" -> callCat_f
"COATC" -> COATC
"renderCat" -> renderCat_f
"curveOf" -> curveOf_f
"NOISE" -> NOISE
"noiseBuf" -> noiseBuf_f
"vMeow" -> vMeow_f
"vNoise" -> vNoise_f
"A1" -> A1
"A2" -> A2
"VOICE" -> VOICE
"catTone" -> catTone_f
"sayT" -> sayT
"catSay" -> catSay_f
"meow" -> meow_f
"hiss" -> hiss_f
"purrBuf" -> purrBuf_f
"PR" -> PR
"purrSet" -> purrSet_f
"CTRAIT" -> CTRAIT
"CTRAITT" -> CTRAITT
"catTrait" -> catTrait_f
"ACTT" -> ACTT
"CACC" -> CACC
"ACC_ORD" -> ACC_ORD
"accOwn" -> accOwn_f
"accCat" -> accCat_f
"buyAcc" -> buyAcc_f
"dropTry" -> dropTry_f
"EYES" -> EYES
"eyeCat" -> eyeCat_f
"catSound" -> catSound_f
"NEED" -> NEED
"nd" -> nd_f
"needV" -> needV_f
"needAdd" -> needAdd_f
"needsHTML" -> needsHTML_f
"needTip" -> needTip_f
"CPLAY" -> CPLAY
"CPIC" -> CPIC
"oynaHTML" -> oynaHTML_f
"bakimHTML" -> bakimHTML_f
"catTool" -> catTool_f
"catTurn" -> catTurn_f
"catSleep" -> catSleep_f
"catWake" -> catWake_f
"LUL" -> LUL
"LBASS" -> LBASS
"LG" -> LG
"lullaby" -> lullaby_f
"catPlay" -> catPlay_f
"catPlayEnd" -> catPlayEnd_f
"catHud" -> catHud_f
"catEvt" -> catEvt_f
"brushRub" -> brushRub_f
"brushAt" -> brushAt_f
"simTick" -> simTick_f
"dkT" -> dkT_f
"catTick" -> catTick_f
"MASTER" -> MASTER
"MASTER_N" -> MASTER_N
"TRAIT" -> TRAIT
"BORN" -> BORN
"steps" -> steps_f
"workLvl" -> workLvl_f
"traits" -> traits_f
"eff" -> eff_f
"roll" -> roll_f
"workName" -> workName_f
"hired" -> hired_f
"needPick" -> needPick_f
"gainWork" -> gainWork_f
"openWorker" -> openWorker_f
"WK" -> WK
"workerPic" -> workerPic_f
"traitText" -> traitText_f
"pickTrait" -> pickTrait_f
"renderWorker" -> renderWorker_f
"masterChip" -> masterChip_f
"v14Init" -> v14Init_f
"v14Tick" -> v14Tick_f
"W" -> W
"TH" -> TH
"wearOpen" -> wearOpen_f
"openWear" -> openWear_f
"wearTab" -> wearTab_f
"wearTurn" -> wearTurn_f
"pickWear" -> pickWear_f
"dropWear" -> dropWear_f
"buyWear" -> buyWear_f
"setColor" -> setColor_f
"lookChanged" -> lookChanged_f
"thKey" -> thKey_f
"fillThumbs" -> fillThumbs_f
"renderWear" -> renderWear_f
"SOFT" -> SOFT
"v10Init" -> v10Init_f
"healQuest" -> healQuest_f
"setHTML" -> setHTML_f
"svgI" -> svgI_f
"SHOTS" -> SHOTS
"thumb" -> thumb_f
"shopRow" -> shopRow_f
"itemRow" -> itemRow_f
"CIMG" -> CIMG
"catImg" -> catImg_f
"puanT" -> puanT_f
"itemCard" -> itemCard_f
"grid" -> grid_f
"kindCards" -> kindCards_f
"fedBar" -> fedBar_f
"feedFrom" -> feedFrom_f
"animalHTML" -> animalHTML_f
"helperCard" -> helperCard_f
"decorHTML" -> decorHTML_f
"renderFarmShop" -> renderFarmShop_f
"renderQuestLine" -> renderQuestLine_f
"flying" -> flying
"flyBerry" -> flyBerry_f
"extrasInit" -> extrasInit_f
"extrasTick" -> extrasTick_f
"OBSTACLES_DB" -> OBSTACLES_DB
"OBSTACLE_WORKERS" -> OBSTACLE_WORKERS
"OBSTACLE_RESPAWN" -> OBSTACLE_RESPAWN
"OBSTACLE_LIMIT" -> OBSTACLE_LIMIT
"obstacleCost" -> obstacleCost_f
"obstacleBusy" -> obstacleBusy_f
"clearObstacle" -> clearObstacle_f
"obstacleTick" -> obstacleTick_f
"sureYaz" -> sureYaz_f
"renderObBar" -> renderObBar_f
"showWorldTips" -> showWorldTips_f
"showAbout" -> showAbout_f
"fixQuestMobile" -> fixQuestMobile_f
"TOOL_REPLACEMENT_ITEMS" -> TOOL_REPLACEMENT_ITEMS
"getAlternativeReward" -> getAlternativeReward_f
"getCleanReward" -> getCleanReward_f
else -> Yok }

/** Sayfa açılırken bir kez çalışan bağlantılar ve açılış. */
fun sayfaKur() {
cm(G_document, "addEventListener", "pointerdown", Fn f46@{ a_ -> 
var e: Any? = a_.al(0)
var b: Any? = cm(G_document, "getElementById", "bag")
if (((dogru(b) && dogru(cm(ob(b, "classList"), "contains", "open"))) && !dogru(cm(ob(e, "target"), "closest", "#bag, #bag-chip")))) {
cm(ob(b, "classList"), "remove", "open")
}
Yok }, true)
surekli(fxTick_f, 90.0)
cm(G_window, "addEventListener", "pointerdown", Fn f292@{ a_ -> 
var e: Any? = a_.al(0)
ata(lastTap, "x", ob(e, "clientX"))
ata(lastTap, "y", ob(e, "clientY"))
ata(lastTap, "t", simdi())
Yok }, true)
cal(G_addEventListener, "resize", layoutMode_f)
surekli(askTick_f, 150.0)
run {
var t: Any? = Yok
t = surekli(Fn f522@{ a_ -> 
if ((((dogru(ob(GAME, "world")) && dogru(cm(G_document, "getElementById", "me-pic"))) && dogru(ob(G_World, "dbg"))) && dogru(cm(ob(G_World, "dbg"), "me")))) {
iptal(t)
mePic()
}
Yok }, 300.0)
}
surekli(Fn f523@{ a_ -> 
if ((dogru(ob(GAME, "world")) && dogru(S_id("coach")))) {
guideTick()
}
Yok }, 200.0)
cm(G_window, "addEventListener", "keydown", Fn f612@{ a_ -> 
var e: Any? = a_.al(0)
if (!dogru(fish)) {
return@f612 Yok
}
if ((((es(ob(e, "code"), "Space") && !dogru(ob(e, "repeat"))) && (!es(ob(fish, "k"), "hub"))) && (!es(ob(fish, "st"), "end")))) {
cm(e, "preventDefault")
ata(ob(PD, "inp"), "d", true)
pondDown()
}
Yok })
cm(G_window, "addEventListener", "keyup", Fn f613@{ a_ -> 
var e: Any? = a_.al(0)
if (((dogru(fish) && es(ob(e, "code"), "Space")) && dogru(ob(ob(PD, "inp"), "d")))) {
ata(ob(PD, "inp"), "d", false)
pondUp()
}
Yok })
cm(G_document, "addEventListener", "visibilitychange", Fn f834@{ a_ -> 
try {
if (dogru(ob(G_document, "hidden"))) {
cm(audioCtx, "suspend")
saveGame()
} else {
cm(audioCtx, "resume")
}
} catch (h835: Exception) {
val alt1: Any? = hata(h835)
}
Yok })
surekli(Fn f867@{ a_ -> 
return@f867 catLive(0.1)
Yok }, 100.0)
cm(cm(G_document, "getElementById", "sheet"), "addEventListener", "pointerdown", Fn f979@{ a_ -> 
uiPressed = true
Yok })
cm(diz("pointerup", "pointercancel"), "forEach", Fn f980@{ a_ -> 
var ev: Any? = a_.al(0)
return@f980 cm(G_window, "addEventListener", ev, Fn f981@{ a_ -> 
return@f981 sonra(Fn f982@{ a_ -> 
uiPressed = false
if (dogru(ob(renderPanels_f, "late"))) {
ata(renderPanels_f, "late", false)
renderPanels()
}
Yok }, 40.0)
Yok })
Yok })
kareSonra(Fn f983@{ a_ -> 
return@f983 sonra(Fn f984@{ a_ -> 
try {
cm(G_World, "create")
} catch (h985: Exception) {
val e: Any? = hata(h985)
Yok
ata(cm(G_document, "querySelector", ".loading-text"), "textContent", "Bu cihaz 3D görüntüyü açamadı.")
return@f984 Yok
}
init()
cm(G_World, "start", ob(ob(GAME, "settings"), "gfx"))
setupHoldControls()
setupMerchantHold()
setupNative()
cm(G_document, "addEventListener", "pointerdown", Fn f986@{ a_ -> 
var e: Any? = a_.al(0)
if (!dogru(cm(ob(e, "target"), "closest", "#seed-pop, #seed-chip"))) {
cm(ob(cm(G_document, "getElementById", "seed-pop"), "classList"), "remove", "open")
}
Yok })
if (dogru(ob(store, "off"))) {
sonra(Fn f987@{ a_ -> 
return@f987 toast("<b>Burada kayıt tutulamıyor</b>İlerlemen için oyunu tarayıcıda aç")
Yok }, 5000.0)
}
sonra(checkDaily_f, 3600.0)
extrasTick()
surekli(extrasTick_f, 500.0)
checkFarmLevel()
surekli(checkFarmLevel_f, 500.0)
obstacleTick()
surekli(obstacleTick_f, 500.0)
surekli(ambTick_f, 450.0)
if (false) {
sonra(Fn f988@{ a_ -> 
return@f988 showModal("Haritada Engeller Var", "<p>Çiftliğin çevresinde taş, ağaç, kütük ve kalaslar var. Bunların üstüne arazi veya tesis kuramazsın.</p><p>Engele dokun, çiftçin kaldırsın. Yer açılır, XP kazanırsın ve bazen altın çıkar.</p>")
Yok }, 3200.0)
}
ata(ob(GAME, "flags"), "tipsOb", true)
Yok }, 30.0)
Yok })
}
