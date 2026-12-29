// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.dunya

import tr.com.febihub.cilek.uc.*
import tr.com.febihub.cilek.kural.*

/** Dünyanın kurallara açık yüzü. */
fun dunyaYuzu(): Any? = nes("flyObj", Fn f751@{ a_ -> 
var id: Any? = a_.al(0)
var o: Any? = ob(objs, id)
if (dogru(o)) {
flyTo(ob(o, "x"), art(ob(o, "z"), 2.0), (if (kiyas("<", W, H)) 40.0 else 30.0))
}
Yok }, "labelEl", Fn f752@{ a_ -> 
var id: Any? = a_.al(0)
return@f752 ve(ob(labels, id)) { ob(ob(labels, id), "e") }
Yok }, "merchantOpen", merchantOpen_f, "repaint", repaint_f, "paintShot", paintShot_f, "lifeSay", lifeSay_f, "undoPlace", undoPlace_f, "sale", sale_f, "spots", spots_f, "cartShot", cartShot_f, "catRoom", catRoom, "bump", bump_f, "celebrate", celebrate_f, "intro", intro_f, "popEl", Fn f753@{ a_ -> 
var id: Any? = a_.al(0)
return@f753 (if (((dogru(ob(labels, id)) && dogru(ob(ob(labels, id), "pop"))) && dogru(ob(ob(ob(labels, id), "pop"), "offsetParent")))) ob(ob(labels, id), "pop") else null)
Yok }, "makeEl", Fn f754@{ a_ -> 
var id: Any? = a_.al(0)
return@f754 ve(ob(labels, id)) { ob(ob(labels, id), "mk") }
Yok }, "treeShot", treeShot_f, "buildShot", buildShot_f, "catShot", catShot_f, "recoat", recoat_f, "catHappy", catHappy_f, "callCat", callCat_f, "staffShot", staffShot_f, "haul", haul_f, "wearShot", wearShot_f, "chest", chest_f, "farmerShot", farmerShot_f, "dressFarmer", dressFarmer_f, "night", Fn f755@{ a_ -> 
return@f755 night
Yok }, "face", faceShot_f, "crows", sendCrows_f, "crowCount", Fn f756@{ a_ -> 
return@f756 say(ob(cm(crowsA, "filter", Fn f757@{ a_ -> 
var c: Any? = a_.al(0)
return@f757 !es(ob(c, "st"), "out")
Yok }), "length"))
Yok }, "look", look_f, "finale", setFinale_f, "confetti", Fn f758@{ a_ -> 
var m: Any? = ob(objs, "market")
run {
var i: Any? = 0.0
d759@ while ((say(i) < 4.0)) {
val i_d759: Any? = i
sonra(Fn f760@{ a_ -> 
return@f760 firework(art(ob(m, "x"), rr((-6.0), 6.0)), rr(7.0, 11.0), art(ob(m, "z"), rr((-6.0), 2.0)), 44.0, 6.0)
Yok }, (say(i_d759) * 420.0))
i = say(i) + 1.0
}
}
Yok }, "friendJoy", Fn f761@{ a_ -> 
var id: Any? = a_.al(0)
if ((dogru(vis) && es(ob(vis, "id"), id))) {
ata(vis, "joy", 1.4)
}
Yok }, "inRange", inRange_f, "henTo", henTo_f, "shot", shot_f, "nearFields", nearFields_f, "nearItem", nearItem_f, "dropItem", dropItem_f, "removeSel", removeSel_f, "quiet", Fn f762@{ a_ -> 
var v: Any? = a_.al(0)
hush = v
Yok }, "expand", expand_f, "addOb", addOb_f, "removeOb", removeOb_f, "closeOb", closeOb_f, "obSel", Oku(Fn f763@{ a_ -> 
return@f763 obSel
Yok }), "obRect", Fn f764@{ a_ -> 
var o: Any? = a_.al(0)
val p765: Any? = obCenter(o)
var x: Any? = sira(p765, 0)
var z: Any? = sira(p765, 1)
var a: Any? = project(x, 1.2, z)
return@f764 nes("getBoundingClientRect", Fn f766@{ a_ -> 
return@f766 nes("left", (say(ob(a, "x")) - 30.0), "top", ob(a, "y"))
Yok })
Yok }, "refreshGrass", refreshGrass_f, "create", create_f, "load", load_f, "start", start_f, "tile", tile_f, "cell", cell_f, "addTile", addTile_f, "openObj", openObj_f, "closeSheet", closeSheet_f, "startLand", startLand_f, "startBuild", startBuild_f, "startEdit", startEdit_f, "startMove", startMove_f, "undoMove", undoMove_f, "toggleGroup", toggleGroup_f, "rotatePlace", rotatePlace_f, "confirmPlace", confirmPlace_f, "cancelPlace", cancelPlace_f, "setQuality", setQuality_f, "flyTo", flyTo_f, "notify", Fn f767@{ a_ -> 
var id: Any? = a_.al(0)
var on: Any? = a_.al(1)
ata(notif, id, on)
Yok }, "focus", Oku(Fn f768@{ a_ -> 
return@f768 focus
Yok }), "_", Yok, "placing", Oku(Fn f769@{ a_ -> 
return@f769 !!dogru(place)
Yok }), "setTutTile", Fn f770@{ a_ -> 
var v: Any? = a_.al(0)
tutTile = v
Yok }, "focusTile", Fn f771@{ a_ -> 
var i: Any? = a_.al(0)
var t: Any? = ob(ob(GAME, "farm"), i)
val p772: Any? = center(ob(t, "cx"), ob(t, "cz"), 1.0, 1.0)
var x: Any? = sira(p772, 0)
var z: Any? = sira(p772, 1)
flyTo(x, art(z, 0.6), (if (kiyas("<", W, H)) 26.0 else 22.0))
Yok }, "overview", Fn f773@{ a_ -> 
flyTo(2.0, 1.0, (if (kiyas("<", W, H)) 62.0 else 44.0))
Yok }, "dbg", nes("life", life, "actors", Fn f774@{ a_ -> 
return@f774 actors
Yok }, "staffG", staffG, "me", Fn f775@{ a_ -> 
return@f775 me
Yok }, "farmerTo", farmerTo_f, "crowsA", Fn f776@{ a_ -> 
return@f776 crowsA
Yok }, "vis", Fn f777@{ a_ -> 
return@f777 vis
Yok }, "stepSeason", stepSeason_f, "truckAt", Fn f778@{ a_ -> 
return@f778 diz(truckPh, truckX)
Yok }, "crew", crew, "actors", Fn f779@{ a_ -> 
return@f779 actors
Yok }, "M", M, "cam", cam, "openOb", openOb_f, "obCenter", obCenter_f, "scene", Fn f780@{ a_ -> 
return@f780 scene
Yok }, "objs", objs, "frame", frame_f, "project", project_f, "center", center_f, "place", Oku(Fn f781@{ a_ -> 
return@f781 place
Yok }), "stop", Fn f782@{ a_ -> 
running = false
Yok }, "info", Fn f783@{ a_ -> 
return@f783 ob(renderer, "info")
Yok }, "occ", occ))
