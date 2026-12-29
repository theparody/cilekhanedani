// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.
@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")
package tr.com.febihub.cilek.kural

import tr.com.febihub.cilek.uc.*

internal fun veri5() {
VISIT_GAP = 130000.0
VISIT_STAY = 240000.0
GOLD_NEED = 10.0
ASK = nes("cemile", "Kazan ocakta bekliyor. Şunları bana getirebilir misin?", "riza", "Bugün çok çalıştım, şunlar iyi gelirdi.", "defne", "Şunlardan alabilir miyim? Harçlığım var!", "nuri", "Göle dönmeden şunları alayım diyorum.", "aylin", "Okulda çocuklara ikram edeceğim, yardımcı olur musun?")
FACES = nes()
WHO = nes("kerem", "Kerem Bey", "ben", "Sen", "zehra", "Zehra Nine'nin notu", "halil", "Halil'in notu", "ikisi", "Zehra ve Halil")
NOTES = diz("zehra", "halil", "ikisi")
dlg = null
FEST_MS = 180000.0
FESTS = diz(nes("name", "Ekim Yarışı", "txt", "Süre bitene kadar en çok tohumu sen ek.", "act", "plant_seed", "unit", "tohum", "goal", Fn f536@{ a_ -> 
var c: Any? = a_.al(0)
return@f536 (say(c) * (1.3 + (rastgele() * 1.7)))
Yok }), nes("name", "En İri Çilek", "txt", "Hasat ettikçe çileklerin tartılır, en irisi yarışır.", "act", "iri", "unit", "gram", "goal", Fn f537@{ a_ -> 
return@f537 (44.0 + (rastgele() * 13.0))
Yok }), nes("name", "Üretim Şenliği", "txt", "Tesislerinde en çok ürünü sen üret. Tesisin yoksa hasat sayılır.", "act", "produce", "unit", "ürün", "goal", Fn f538@{ a_ -> 
var n: Any? = genel("Object.values", ob(GAME, "producers"))
return@f538 (if (dogru(say(ob(n, "length")))) (say(cm(n, "reduce", Fn f539@{ a_ -> 
var a: Any? = a_.al(0)
var p: Any? = a_.al(1)
return@f539 art(art(a, 3.0), ob(p, "level"))
Yok }, 0.0)) * (0.8 + rastgele())) else (say(ob(GAME, "totalCells")) * (1.0 + (rastgele() * 1.5))))
Yok }), nes("name", "Kış Pazarı", "txt", "Tezgâhında en çok ürünü sen sat. Köylüler ve kamyon da sayılır.", "act", "sell_order", "unit", "satış", "goal", Fn f540@{ a_ -> 
return@f540 (18.0 + (rastgele() * 40.0))
Yok }))
RIVALS = diz("Komşu Hatice", "Değirmenci Osman", "Yukarı Köy Ekibi")
FED_MS = (10.0 * 60000.0)
HEN_MS = (4.0 * 60000.0)
HEN_MAX = 4.0
henT = 0.0
BAIT_MAX = 10.0
FISH = diz(nes("n", "Sazan", "w", 40.0, "b", 1.0, "v", 1.0, "d", 0.0, "h", 0.44, "kg", diz(0.8, 4.0), "c", "#c79443"), nes("n", "Kızılkanat", "w", 24.0, "b", 1.0, "v", 1.1, "d", 0.0, "h", 0.46, "fin", "#e2472f", "kg", diz(0.2, 0.9), "c", "#c9a08a"), nes("n", "Turna", "w", 10.0, "b", 3.0, "v", 1.6, "d", 30.0, "h", 0.25, "dots", "#dfe8a8", "kg", diz(1.5, 7.0), "c", "#5f8a4a"), nes("n", "Dere Alası", "w", 22.0, "b", 2.0, "v", 1.3, "d", 12.0, "h", 0.33, "dots", "#c8432f", "s", 0.0, "kg", diz(0.3, 1.6), "c", "#8fa88f"), nes("n", "Tatlı Su Levreği", "w", 22.0, "b", 2.0, "v", 1.35, "d", 12.0, "h", 0.42, "bars", 1.0, "fin", "#e0692f", "s", 1.0, "kg", diz(0.4, 2.0), "c", "#8aa653"), nes("n", "Yayın", "w", 22.0, "b", 3.0, "v", 1.45, "d", 12.0, "h", 0.32, "whisk", 1.0, "s", 2.0, "kg", diz(3.0, 18.0), "c", "#6c7480"), nes("n", "Göl Alası", "w", 22.0, "b", 2.0, "v", 1.4, "d", 12.0, "h", 0.35, "dots", "#4c607c", "s", 3.0, "kg", diz(0.6, 3.5), "c", "#9db4cd"), nes("n", "Altın Balık", "w", 4.0, "b", 1.0, "v", 1.7, "d", 44.0, "h", 0.5, "big", 1.0, "gold", 25.0, "kg", diz(0.1, 0.3), "c", "#f5a623"), nes("n", "Eski Çizme", "w", 7.0, "b", 0.0, "v", 0.8, "tool", 5.0))
PGAMES = nes("olta", nes("n", "Olta", "d", "Vurunca çek, misinayı koparma", "bait", 1.0, "need", 0.0), "tas", nes("n", "Taş Sektir", "d", "Suya değdiği an dokun", "bait", 0.0, "need", 0.0), "kepce", nes("n", "Kepçe", "d", "25 saniyede yakalayabildiğin kadar", "bait", 2.0, "need", 3.0), "derin", nes("n", "Derin Olta", "d", "Dibe in, dönerken balıkları topla", "bait", 3.0, "need", 8.0))
PICO = nes("olta", "<path d=\"M8 40C14 18 30 7 46 6\" stroke=\"#8a5a30\" stroke-width=\"3.500\" fill=\"none\"/><path d=\"M46 6v24\" stroke=\"#5b6f78\" stroke-width=\"1.500\"/><circle cx=\"46\" cy=\"33\" r=\"5.500\" fill=\"#fff\"/><path d=\"M40.500 33a5.500 5.500 0 0 1 11 0z\" fill=\"#e53935\"/><path d=\"M28 44q9-5 18 0t18 0\" stroke=\"#fff\" stroke-width=\"3\" fill=\"none\"/>", "tas", "<path d=\"M6 40q10-22 20 0 7-15 15 0 5-9 9 0\" stroke=\"#fff\" stroke-width=\"2.500\" stroke-dasharray=\"4 4\" fill=\"none\"/><ellipse cx=\"52\" cy=\"26\" rx=\"8\" ry=\"4.500\" fill=\"#6f7a80\"/><ellipse cx=\"50\" cy=\"24.500\" rx=\"4\" ry=\"1.500\" fill=\"#a9b4b9\"/><ellipse cx=\"26\" cy=\"42\" rx=\"8\" ry=\"2.500\" fill=\"none\" stroke=\"#fff\" stroke-width=\"2\"/>", "kepce", "<path d=\"M36 26L56 6\" stroke=\"#8a5a30\" stroke-width=\"4.500\"/><circle cx=\"25\" cy=\"30\" r=\"15\" fill=\"#ffffff66\" stroke=\"#c9862f\" stroke-width=\"4\"/><path d=\"M15 24l20 12M14 32l14 11M22 17l16 9M20 42l15-22M13 35l14-19M29 43l9-14\" stroke=\"#fff\" stroke-width=\"1.300\"/><path d=\"M17 31c4-6 11-6 14-1l4-3v7l-4-2c-4 5-10 5-14-1z\" fill=\"#f0862a\"/>", "derin", "<path d=\"M32 0v30\" stroke=\"#fff\" stroke-width=\"2\"/><path d=\"M32 28v10a7 7 0 1 1-14 0l4 3\" stroke=\"#e4eaed\" stroke-width=\"3.500\" fill=\"none\"/><path d=\"M42 20c3-4 8-4 10-1l4-3v7l-4-2c-3 4-7 4-10-1zM6 14c3-4 8-4 10-1l4-3v7l-4-2c-3 4-7 4-10-1z\" fill=\"#ffcf4a\"/>")
ata(SFX, "plop", diz(diz(460.0, 0.0, 0.05, "sine", 0.8), diz(190.0, 0.04, 0.14, "sine", 0.9)))
ata(SFX, "reel", diz(diz(1500.0, 0.0, 0.012, "square", 0.12)))
ata(SFX, "skip", diz(diz(760.0, 0.0, 0.05, "sine", 0.8), diz(380.0, 0.03, 0.12, "sine", 0.5)))
ata(SFX, "nib", diz(diz(620.0, 0.0, 0.04, "sine", 0.4)))
ata(HAPTIC, "reel", 4.0)
ata(HAPTIC, "nib", 8.0)
fish = null
PD = nes("W", 0.0, "H", 0.0, "c", null, "inp", nes("d", false, "x", 0.0, "y", 0.0), "P", diz(), "tx", diz())
FPIC = nes()
SKY = diz(diz("#8fd3f4", "#eaf7ee", "#7fb77a", "#a9d18e"), diz("#6cc3f5", "#fff4d6", "#6fae5f", "#9ccb74"), diz("#f0b483", "#fdebc9", "#b9793f", "#dba15a"), diz("#a9c4da", "#f2f7fa", "#c5d5df", "#e6eef2"))
PGO = nes("hub", nes("step", Fn f613@{ a_ -> 
var dt: Any? = a_.al(0)
d614@ for (e614 in yinele(ob(fish, "fs"))) {
var f: Any? = e614
ata(f, "x", art(ob(f, "x"), (say(ob(f, "v")) * say(dt))))
if ((say(ob(f, "x")) > 1.2)) {
ata(f, "v", (-kotlin.math.abs(say(ob(f, "v")))))
}
if ((say(ob(f, "x")) < (-0.2))) {
ata(f, "v", kotlin.math.abs(say(ob(f, "v"))))
}
}
if ((!es(kotlin.math.floor(say(ob(fish, "t"))), ob(fish, "sec")))) {
ata(fish, "sec", kotlin.math.floor(say(ob(fish, "t"))))
hubCards()
}
Yok }, "draw", Fn f615@{ a_ -> 
var c: Any? = a_.al(0)
var S: Any? = yuvarla((say(ob(PD, "H")) * 0.36))
sideScene(c, S)
d616@ for (e616 in yinele(ob(fish, "fs"))) {
var f: Any? = e616
sideFish(c, ob(f, "f"), (say(ob(f, "x")) * say(ob(PD, "W"))), art(art(S, 34.0), (say(ob(f, "y")) * 60.0)), 62.0, isaret(say(ob(f, "v"))), art((say(ob(fish, "t")) * 6.0), ob(f, "p")), 0.92)
}
surf(c, S)
var bx: Any? = (say(ob(PD, "W")) * 0.76)
var by: Any? = art(S, (kotlin.math.sin((say(ob(fish, "t")) * 2.0)) * 2.5))
rod(c, S, 0.0, bx, (say(by) - 14.0))
bobber(c, bx, by)
fxDraw(c)
Yok }), "olta", run { val bu617 = Nes(); bu617.doldur("S", Fn f618@{ a_ -> 
return@f618 yuvarla((say(ob(PD, "H")) * 0.42))
Yok }, "x", Fn f619@{ a_ -> 
var p: Any? = a_.al(0)
return@f619 mix((say(ob(PD, "W")) * 0.48), (say(ob(PD, "W")) * 0.89), p)
Yok }, "start", Fn f620@{ a_ -> 
fish = nes("k", "olta", "st", "aim", "t", 0.0, "sc", 0.0, "p", 0.0, "bend", 0.0, "sh", cm(diz(0.08, 0.5, 0.92), "map", Fn f621@{ a_ -> 
var p: Any? = a_.al(0)
return@f621 nes("p", p, "f", pickFish(p), "d", rnd(0.0, 6.0), "y", rnd(56.0, 130.0))
Yok }))
pondHead("Olta", "Uzaktaki gölgeler daha nadir")
pondMsg("Basılı tut, işaret bir gölgenin üstündeyken bırak")
Yok }, "down", Fn f622@{ a_ -> 
var o: Any? = fish
if (es(ob(o, "st"), "aim")) {
ata(o, "hold", ob(o, "t"))
} else {
if (es(ob(o, "st"), "wait")) {
if (es(ob(o, "ph"), "bite")) {
return@f622 cm(bu617, "hook")
}
if (es(ob(o, "ph"), "nib")) {
arttir(o, "sc", 1.0, false)
playSystemBeep("error")
splash(ob(o, "bx"), cm(bu617, "S"), 6.0, 80.0)
if ((say(ob(o, "sc")) > 1.0)) {
return@f622 cm(bu617, "lose", "Balık ürktü", "Küçük kıpırtılara aldırma, şamandıra iyice batınca dokun.")
}
ata(o, "ph", "gone")
ata(o, "pt", 0.0)
pondMsg("Erken oldu. Şamandıra iyice batsın")
}
}
}
Yok }, "up", Fn f623@{ a_ -> 
var o: Any? = fish
if (((!es(ob(o, "st"), "aim")) || es(ob(o, "hold"), Yok))) {
return@f623 Yok
}
if ((say(baits()) < 1.0)) {
return@f623 pondHub()
}
arttir(ob(GAME, "bait"), "n", -1.0, false)
setHTML("pd-chip", ("Yem " + yaz(ob(ob(GAME, "bait"), "n")) + "/" + yaz(BAIT_MAX)))
ata(o, "st", "fly")
ata(o, "ft", 0.0)
ata(o, "bx", cm(bu617, "x", ob(o, "p")))
playSystemBeep("normal")
pondMsg("")
ata(o, "s", ob(cm(cm(ob(o, "sh"), "slice"), "sort", Fn f624@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
return@f624 (kotlin.math.abs((say(ob(a, "p")) - say(ob(o, "p")))) - kotlin.math.abs((say(ob(b, "p")) - say(ob(o, "p")))))
Yok }), 0.0))
ata(o, "near", (kotlin.math.abs((say(ob(ob(o, "s"), "p")) - say(ob(o, "p")))) < 0.13))
ata(o, "fx", cm(bu617, "x", ob(ob(o, "s"), "p")))
ata(o, "fy", art(cm(bu617, "S"), ob(ob(o, "s"), "y")))
Yok }, "hook", Fn f625@{ a_ -> 
var o: Any? = fish
genel("Object.assign", o, nes("st", "reel", "pr", 0.0, "ten", 0.3, "run", 0.0, "nx", 1.1, "slack", 0.0, "tk", 0.0, "x0", ob(o, "bx")))
haptic("hold")
playSystemBeep("coin")
splash(ob(o, "bx"), cm(bu617, "S"), 18.0, 200.0)
pop("Yakaladın", ob(o, "bx"), (say(cm(bu617, "S")) - 50.0), "#ffe27a", 28.0)
pondMsg("Basılı tut ve sar")
Yok }, "lose", Fn f626@{ a_ -> 
var t: Any? = a_.al(0)
var s: Any? = a_.al(1)
pondEnd(nes("t", t, "s", s))
Yok }, "step", Fn f627@{ a_ -> 
var dt: Any? = a_.al(0)
var o: Any? = fish
var S: Any? = cm(bu617, "S")
d628@ for (e628 in yinele(ob(o, "sh"))) {
var s: Any? = e628
ata(s, "d", art(ob(s, "d"), dt))
}
if (es(ob(o, "st"), "aim")) {
ata(o, "p", (if (es(ob(o, "hold"), Yok)) 0.0 else (0.5 - (0.5 * kotlin.math.cos(((say(ob(o, "t")) - say(ob(o, "hold"))) * 2.3))))))
}
if (es(ob(o, "st"), "fly")) {
ata(o, "ft", art(ob(o, "ft"), (say(dt) / 0.6)))
if ((say(ob(o, "ft")) >= 1.0)) {
ata(o, "st", "wait")
ata(o, "ph", "come")
ata(o, "pt", 0.0)
ata(o, "n", kotlin.math.floor(say(rnd(0.0, 3.0))))
splash(ob(o, "bx"), S)
playSystemBeep("plop")
pondMsg("Şamandıra iyice batınca dokun")
}
}
if (es(ob(o, "st"), "wait")) {
ata(o, "pt", art(ob(o, "pt"), dt))
var ty: Any? = art(S, 38.0)
var side: Any? = (if (kiyas(">", ob(o, "fx"), ob(o, "bx"))) 1.0 else (-1.0))
ata(o, "side", veya(ob(o, "side")) { side })
var tx: Any? = art(ob(o, "bx"), (say(ob(o, "side")) * 34.0))
var go: Any? = Yok
go = Fn f629@{ a_ -> 
var x: Any? = a_.al(0)
var y: Any? = a_.al(1)
var v: Any? = a_.al(2)
var dx: Any? = (say(x) - say(ob(o, "fx")))
var dy: Any? = (say(y) - say(ob(o, "fy")))
var d: Any? = kotlin.math.hypot(say(dx), say(dy))
if ((say(d) < 3.0)) {
return@f629 true
}
var k: Any? = enk(1.0, ((say(v) * say(dt)) / say(d)))
ata(o, "fx", art(ob(o, "fx"), (say(dx) * say(k))))
ata(o, "fy", art(ob(o, "fy"), (say(dy) * say(k))))
return@f629 false
Yok }
if (es(ob(o, "ph"), "come")) {
if (dogru(cal(go, tx, ty, (if (dogru(ob(o, "near"))) 95.0 else 48.0)))) {
ata(o, "ph", "nib")
ata(o, "pt", 0.0)
ata(o, "gap", rnd(0.5, 1.1))
}
} else {
if (es(ob(o, "ph"), "nib")) {
if (kiyas(">", ob(o, "pt"), ob(o, "gap"))) {
if ((arttir(o, "n", -1.0, false) > 0.0)) {
ata(o, "dip", 0.3)
ata(o, "pt", 0.0)
ata(o, "gap", rnd(0.7, 1.4))
playSystemBeep("nib")
cm(ob(PD, "P"), "push", nes("x", ob(o, "bx"), "y", S, "ring", 1.0, "t", 0.3, "l", 0.8))
} else {
ata(o, "ph", "bite")
ata(o, "pt", 0.0)
playSystemBeep("plop")
haptic("high")
splash(ob(o, "bx"), S, 8.0, 110.0)
}
}
} else {
if (es(ob(o, "ph"), "bite")) {
if ((say(ob(o, "pt")) > (if ((say(ob(ob(ob(o, "s"), "f"), "v")) > 1.5)) 0.8 else 1.0))) {
arttir(o, "sc", 1.0, false)
if ((say(ob(o, "sc")) > 1.0)) {
return@f627 cm(bu617, "lose", "Balık kaçtı", "Şamandıra batar batmaz dokun.")
}
ata(o, "ph", "gone")
ata(o, "pt", 0.0)
pondMsg("Kaçırdın, geri geliyor")
}
} else {
if (dogru(cal(go, art(ob(o, "bx"), (say(ob(o, "side")) * 130.0)), art(S, 110.0), 130.0))) {
ata(o, "ph", "come")
ata(o, "n", kotlin.math.floor(say(rnd(0.0, 2.0))))
}
}
}
}
ata(o, "dip", enb(0.0, (say(veya(ob(o, "dip")) { 0.0 }) - say(dt))))
}
if (es(ob(o, "st"), "reel")) {
var f: Any? = ob(ob(o, "s"), "f")
var h: Any? = ob(ob(PD, "inp"), "d")
ata(o, "nx", say(ob(o, "nx")) - (say(dt)))
if ((say(ob(o, "run")) > 0.0)) {
ata(o, "run", say(ob(o, "run")) - (say(dt)))
if ((say(ob(o, "run")) <= 0.0)) {
ata(o, "nx", (say(rnd(1.1, 2.3)) / kotlin.math.sqrt(say(ob(f, "v")))))
pondMsg("Basılı tut ve sar")
}
} else {
if ((say(ob(o, "nx")) <= 0.0)) {
ata(o, "run", (say(rnd(0.8, 1.2)) * kotlin.math.sqrt(say(ob(f, "v")))))
haptic("hold")
splash(cm(bu617, "fxp"), S, 14.0, 170.0)
playSystemBeep("plop")
pondMsg("Çırpınıyor, parmağını kaldır", "warn")
}
}
if (dogru(h)) {
if ((say(ob(o, "run")) > 0.0)) {
ata(o, "ten", art(ob(o, "ten"), ((say(dt) * 0.75) * kotlin.math.sqrt(say(ob(f, "v"))))))
ata(o, "pr", art(ob(o, "pr"), (say(dt) * 0.05)))
} else {
ata(o, "ten", art(ob(o, "ten"), (say(dt) * 0.2)))
ata(o, "pr", art(ob(o, "pr"), ((say(dt) * 0.235) / (0.65 + (0.35 * say(ob(f, "v")))))))
}
if ((say(ata(o, "tk", say(ob(o, "tk")) - (say(dt)))) < 0.0)) {
ata(o, "tk", 0.11)
playSystemBeep("reel")
}
} else {
ata(o, "ten", say(ob(o, "ten")) - ((say(dt) * 0.7)))
if ((say(ob(o, "run")) > 0.0)) {
ata(o, "pr", enb(0.0, (say(ob(o, "pr")) - (say(dt) * 0.05))))
}
}
ata(o, "ten", enb(0.0, say(ob(o, "ten"))))
ata(o, "slack", (if (((say(ob(o, "ten")) < 0.03) && !(say(ob(o, "run")) > 0.0))) art(ob(o, "slack"), dt) else 0.0))
if ((say(ob(o, "slack")) > 1.2)) {
pondMsg("Misina gevşedi, sar", "warn")
}
if ((say(ob(o, "ten")) >= 1.0)) {
splash(cm(bu617, "fxp"), S, 10.0)
return@f627 cm(bu617, "lose", "Misina koptu", "Balık çırpınırken parmağını kaldır, sakinleşince sar.")
}
if ((say(ob(o, "slack")) > 3.0)) {
return@f627 cm(bu617, "lose", "Balık kancadan kurtuldu", "Misinayı uzun süre gevşek bırakma.")
}
if ((say(ob(o, "pr")) >= 1.0)) {
ata(o, "st", "land")
ata(o, "ft", 0.0)
splash(cm(bu617, "fxp"), S, 24.0, 240.0)
playSystemBeep("coin")
pondMsg("")
}
}
if (es(ob(o, "st"), "land")) {
ata(o, "ft", art(ob(o, "ft"), (say(dt) / 0.75)))
if ((say(ob(o, "ft")) >= 1.0)) {
var r: Any? = landFish(ob(ob(o, "s"), "f"))
ata(o, "done", 1.0)
pondEnd(nes("win", 1.0, "pic", fishPic(ob(ob(o, "s"), "f")), "tag", (if (dogru(ob(r, "neu"))) "Yeni tür" else (if (dogru(ob(r, "rec"))) "Yeni rekor" else "")), "t", ob(r, "t"), "s", ob(r, "s"), "box", ob(ob(ob(o, "s"), "f"), "box")))
}
}
ata(o, "bend", art(ob(o, "bend"), (((if (es(ob(o, "st"), "reel")) (0.25 + (say(ob(o, "ten")) * 0.75)) else (if (es(ob(o, "st"), "land")) 0.5 else 0.0)) - say(ob(o, "bend"))) * enk(1.0, (say(dt) * 9.0)))))
Yok }, "fxp", Fn f630@{ a_ -> 
var o: Any? = fish
return@f630 art(mix(ob(o, "x0"), (say(ob(PD, "W")) * 0.44), ob(o, "pr")), (if ((say(ob(o, "run")) > 0.0)) (kotlin.math.sin((say(ob(o, "t")) * 22.0)) * 9.0) else 0.0))
Yok }, "draw", Fn f631@{ a_ -> 
var c: Any? = a_.al(0)
var o: Any? = fish
var S: Any? = cm(bu617, "S")
var W: Any? = ob(PD, "W")
sideScene(c, S)
var len: Any? = Yok
len = Fn f632@{ a_ -> 
var f: Any? = a_.al(0)
return@f632 (if (dogru(ob(f, "kg"))) (46.0 + enk(44.0, (kotlin.math.sqrt(say(ob(ob(f, "kg"), 1.0))) * 13.0))) else 40.0)
Yok }
d633@ for (e633 in yinele(ob(o, "sh"))) {
var s: Any? = e633
if ((es(ob(o, "st"), "aim") || (!es(s, ob(o, "s"))))) {
var x: Any? = art(cm(bu617, "x", ob(s, "p")), (kotlin.math.sin((say(ob(s, "d")) * 0.5)) * 16.0))
var dir: Any? = (if ((kotlin.math.cos((say(ob(s, "d")) * 0.5)) > 0.0)) 1.0 else (-1.0))
sideFish(c, ob(s, "f"), x, art(S, ob(s, "y")), cal(len, ob(s, "f")), dir, (say(ob(s, "d")) * 5.0), 0.55, "#0b3c55")
}
}
var tx: Any? = Yok
var ty: Any? = Yok
var bob: Any? = 1.0
if (es(ob(o, "st"), "aim")) {
tx = Yok
} else {
if (es(ob(o, "st"), "fly")) {
var t: Any? = ob(o, "ft")
tx = mix((say(W) * 0.38), ob(o, "bx"), t)
ty = ((say(S) - (120.0 * (1.0 - say(t)))) - (kotlin.math.sin((say(t) * Math.PI)) * 70.0))
} else {
if (es(ob(o, "st"), "wait")) {
tx = ob(o, "bx")
ty = art(art(art(S, (kotlin.math.sin((say(ob(o, "t")) * 2.4)) * 2.5)), (if (dogru(ob(o, "dip"))) (kotlin.math.sin(((say(ob(o, "dip")) / 0.3) * Math.PI)) * 7.0) else 0.0)), (if (es(ob(o, "ph"), "bite")) 26.0 else 0.0))
} else {
if (es(ob(o, "st"), "reel")) {
tx = cm(bu617, "fxp")
ty = ((say(art(S, 46.0)) - (say(ob(o, "pr")) * 18.0)) + (if ((say(ob(o, "run")) > 0.0)) (kotlin.math.sin((say(ob(o, "t")) * 17.0)) * 8.0) else (kotlin.math.sin((say(ob(o, "t")) * 3.0)) * 4.0)))
bob = 0.0
} else {
if (es(ob(o, "st"), "land")) {
tx = mix((say(W) * 0.44), (say(W) * 0.5), ob(o, "ft"))
ty = (say(art(S, 28.0)) - (kotlin.math.sin((say(ob(o, "ft")) * 2.2)) * 150.0))
bob = 0.0
}
}
}
}
}
if (es(ob(o, "st"), "wait")) {
sideFish(c, ob(ob(o, "s"), "f"), ob(o, "fx"), ob(o, "fy"), cal(len, ob(ob(o, "s"), "f")), (if (es(ob(o, "ph"), "gone")) ob(o, "side") else (-say(ob(o, "side")))), (say(ob(o, "t")) * 8.0), 0.8, "#0b3c55")
}
if (es(ob(o, "st"), "reel")) {
sideFish(c, ob(ob(o, "s"), "f"), art(tx, (say(cal(len, ob(ob(o, "s"), "f"))) * 0.42)), art(ty, 5.0), (say(cal(len, ob(ob(o, "s"), "f"))) * 1.1), (-1.0), (say(ob(o, "t")) * (if ((say(ob(o, "run")) > 0.0)) 26.0 else 9.0)))
}
surf(c, S)
if (es(ob(o, "st"), "end")) {
rod(c, S, 0.0)
} else {
rod(c, S, ob(o, "bend"), tx, (if ((dogru(bob) && (!es(ty, Yok)))) (say(ty) - 14.0) else ty))
}
if (es(ob(o, "st"), "land")) {
cm(c, "save")
cm(c, "translate", tx, art(ty, 34.0))
cm(c, "rotate", ((-1.2) + (kotlin.math.sin((say(ob(o, "t")) * 18.0)) * 0.2)))
fishArt(c, ob(ob(o, "s"), "f"), (say(cal(len, ob(ob(o, "s"), "f"))) * 1.35), (say(ob(o, "t")) * 22.0))
cm(c, "restore")
}
if (((!es(tx, Yok)) && dogru(bob))) {
bobber(c, tx, ty)
}
if (es(ob(o, "st"), "aim")) {
var x: Any? = cm(bu617, "x", ob(o, "p"))
var hit: Any? = Yok
hit = cm(ob(o, "sh"), "some", Fn f634@{ a_ -> 
var s: Any? = a_.al(0)
return@f634 (kotlin.math.abs((say(ob(s, "p")) - say(ob(o, "p")))) < 0.13)
Yok })
ata(c, "strokeStyle", (if ((dogru(hit) && (!es(ob(o, "hold"), Yok)))) "#ffe27a" else "#fff"))
ata(c, "lineWidth", 3.5)
cm(c, "beginPath")
cm(c, "ellipse", x, S, 25.0, 8.0, 0.0, 0.0, 7.0)
cm(c, "stroke")
cm(c, "setLineDash", diz(5.0, 7.0))
ata(c, "lineWidth", 2.0)
cm(c, "beginPath")
cm(c, "moveTo", x, art(S, 10.0))
cm(c, "lineTo", x, art(S, 140.0))
cm(c, "stroke")
cm(c, "setLineDash", diz())
}
fxDraw(c)
if ((es(ob(o, "st"), "wait") && es(ob(o, "ph"), "bite"))) {
big(c, "Şimdi!", ob(o, "bx"), ((say(S) - 54.0) - (kotlin.math.sin((say(ob(o, "t")) * 20.0)) * 4.0)), 38.0, "#ffe27a")
}
if (es(ob(o, "st"), "reel")) {
var w: Any? = enk(320.0, (say(W) - 60.0))
var x: Any? = ((say(W) - say(w)) / 2.0)
var y: Any? = (say(ob(PD, "H")) - 74.0)
gauge(c, x, y, w, 22.0, ob(o, "ten"), (if ((say(ob(o, "ten")) > 0.72)) "#ff4d3d" else (if ((say(ob(o, "ten")) > 0.5)) "#ffb52e" else "#5fd06a")), "Misina gerginliği")
gauge(c, x, (say(y) - 62.0), w, 14.0, ob(o, "pr"), "#ffe27a", "Kıyıya")
}
Yok }); bu617 }, "kepce", run { val bu635 = Nes(); bu635.doldur("start", Fn f636@{ a_ -> 
fish = nes("k", "kepce", "st", "play", "t", 0.0, "left", 25.0, "pts", 0.0, "fs", diz(), "sp", 0.0, "net", null, "pads", genel("Array.from", nes("length", 7.0), Fn f637@{ a_ -> 
var alt1: Any? = a_.al(0)
var i: Any? = a_.al(1)
return@f637 nes("x", (((say(i) * 0.37) + 0.08) % 1.0), "y", (0.16 + (((say(i) * 0.53) % 1.0) * 0.7)), "r", rnd(24.0, 38.0), "a", rnd(0.0, 6.0))
Yok }), "swipes", 0.0)
run {
var i: Any? = 0.0
d638@ while ((say(i) < 6.0)) {
cm(bu635, "add", true)
i = say(i) + 1.0
}
}
pondHead("Kepçe", "Altın balık 3 puan, kurbağa 3 saniye götürür")
pondMsg("Balıkların üstüne dokun")
Yok }, "add", Fn f639@{ a_ -> 
var any: Any? = a_.al(0)
val p640: Any? = PD
var W: Any? = ob(p640, "W")
var H: Any? = ob(p640, "H")
var r: Any? = rastgele()
var ty: Any? = (if ((say(r) < 0.09)) "gold" else (if ((say(r) < 0.23)) "frog" else "koi"))
var sd: Any? = (if ((rastgele() < 0.5)) 0.0 else 1.0)
var x: Any? = (if (dogru(any)) (say(rnd(0.1, 0.9)) * say(W)) else (if (dogru(sd)) art(W, 40.0) else (-40.0)))
var y: Any? = (say(rnd(0.2, 0.88)) * say(H))
cm(ob(fish, "fs"), "push", nes("ty", ty, "x", x, "y", y, "a", art((if (dogru(sd)) Math.PI else 0.0), rnd((-0.5), 0.5)), "v", (if (es(ty, "gold")) 150.0 else (if (es(ty, "frog")) 38.0 else rnd(48.0, 95.0))), "p", rnd(0.0, 6.0), "c", ob(diz("#f0782a", "#e8503a", "#f2efe6", "#5f86a8", "#8a6bb0"), kotlin.math.floor(say(rnd(0.0, 5.0)))), "c2", ob(diz("#fff3df", "#ffd9a0", "#f0782a", "#cfe3f0", "#ecdcf7"), kotlin.math.floor(say(rnd(0.0, 5.0)))), "fear", 0.0))
Yok }, "down", Fn f641@{ a_ -> 
var x: Any? = a_.al(0)
var y: Any? = a_.al(1)
var o: Any? = fish
if ((((!es(ob(o, "st"), "play")) || dogru(ob(o, "net"))) || (say(y) < 80.0))) {
return@f641 Yok
}
ata(o, "net", nes("x", x, "y", y, "t", 0.0))
pondMsg("")
Yok }, "step", Fn f642@{ a_ -> 
var dt: Any? = a_.al(0)
var o: Any? = fish
if ((!es(ob(o, "st"), "play"))) {
return@f642 Yok
}
ata(o, "left", say(ob(o, "left")) - (say(dt)))
ata(o, "sp", say(ob(o, "sp")) - (say(dt)))
if (((say(ob(o, "sp")) <= 0.0) && (say(ob(ob(o, "fs"), "length")) < 11.0))) {
ata(o, "sp", 0.5)
cm(bu635, "add")
}
d643@ for (e643 in yinele(ob(o, "fs"))) {
var f: Any? = e643
ata(f, "fear", enb(0.0, (say(ob(f, "fear")) - say(dt))))
ata(f, "p", art(ob(f, "p"), (say(dt) * (if (dogru(ob(f, "fear"))) 18.0 else 9.0))))
ata(f, "a", art(ob(f, "a"), ((kotlin.math.sin(say(art((say(ob(f, "p")) * 0.23), ob(f, "v")))) * say(dt)) * 0.9)))
var v: Any? = (say(ob(f, "v")) * (if (dogru(ob(f, "fear"))) 2.1 else 1.0))
ata(f, "x", art(ob(f, "x"), ((kotlin.math.cos(say(ob(f, "a"))) * say(v)) * say(dt))))
ata(f, "y", art(ob(f, "y"), ((kotlin.math.sin(say(ob(f, "a"))) * say(v)) * say(dt))))
if ((((say(ob(f, "y")) < 130.0) && (kotlin.math.sin(say(ob(f, "a"))) < 0.0)) || ((say(ob(f, "y")) > (say(ob(PD, "H")) - 50.0)) && (kotlin.math.sin(say(ob(f, "a"))) > 0.0)))) {
ata(f, "a", (-say(ob(f, "a"))))
}
}
ata(o, "fs", cm(ob(o, "fs"), "filter", Fn f644@{ a_ -> 
var f: Any? = a_.al(0)
return@f644 ((say(ob(f, "x")) > (-60.0)) && kiyas("<", ob(f, "x"), art(ob(PD, "W"), 60.0)))
Yok }))
var n: Any? = ob(o, "net")
if (dogru(n)) {
var was: Any? = ob(n, "t")
ata(n, "t", art(ob(n, "t"), dt))
if (((say(was) < 0.13) && (say(ob(n, "t")) >= 0.13))) {
splash(ob(n, "x"), ob(n, "y"), 9.0, 90.0)
var got: Any? = Yok
got = cm(ob(o, "fs"), "filter", Fn f645@{ a_ -> 
var f: Any? = a_.al(0)
return@f645 (kotlin.math.hypot((say(ob(f, "x")) - say(ob(n, "x"))), (say(ob(f, "y")) - say(ob(n, "y")))) < 46.0)
Yok })
ata(n, "got", got)
ata(o, "fs", cm(ob(o, "fs"), "filter", Fn f646@{ a_ -> 
var f: Any? = a_.al(0)
return@f646 !dogru(cm(got, "includes", f))
Yok }))
var frog: Any? = Yok
frog = cm(got, "some", Fn f647@{ a_ -> 
var f: Any? = a_.al(0)
return@f647 es(ob(f, "ty"), "frog")
Yok })
var p: Any? = Yok
p = cm(got, "reduce", Fn f648@{ a_ -> 
var a: Any? = a_.al(0)
var f: Any? = a_.al(1)
return@f648 art(a, (if (es(ob(f, "ty"), "gold")) 3.0 else (if (es(ob(f, "ty"), "koi")) 1.0 else 0.0)))
Yok }, 0.0)
var ex: Any? = (if (((dogru(p) && (say(ob(got, "length")) > 1.0)) && !dogru(frog))) (say(ob(got, "length")) - 1.0) else 0.0)
if (dogru(frog)) {
ata(o, "left", say(ob(o, "left")) - (3.0))
pop("-3 sn", ob(n, "x"), (say(ob(n, "y")) - 40.0), "#ff9c8f")
playSystemBeep("error")
}
if (dogru(p)) {
ata(o, "pts", art(ob(o, "pts"), art(p, ex)))
pop((if (dogru(ex)) ("" + yaz(say(ob(got, "length"))) + " birden +" + yaz(art(p, ex))) else ("+" + yaz(p))), ob(n, "x"), (say(ob(n, "y")) - (if (dogru(frog)) 70.0 else 40.0)), (if ((say(p) >= 3.0)) "#ffe27a" else "#fff"), (if (dogru(ex)) 28.0 else 24.0))
playSystemBeep("coin")
}
if (!dogru(say(ob(got, "length")))) {
playSystemBeep("plop")
d649@ for (e649 in yinele(ob(o, "fs"))) {
var f: Any? = e649
if ((kotlin.math.hypot((say(ob(f, "x")) - say(ob(n, "x"))), (say(ob(f, "y")) - say(ob(n, "y")))) < 130.0)) {
ata(f, "fear", 1.0)
ata(f, "a", kotlin.math.atan2((say(ob(f, "y")) - say(ob(n, "y"))), (say(ob(f, "x")) - say(ob(n, "x")))))
}
}
}
}
if ((say(ob(n, "t")) > 0.42)) {
ata(o, "net", null)
}
}
if ((say(ob(o, "left")) <= 0.0)) {
ata(o, "left", 0.0)
var b: Any? = enk(4.0, kotlin.math.floor((say(ob(o, "pts")) / 5.0)))
var R: Any? = pnd()
var rec: Any? = kiyas(">", ob(o, "pts"), ob(R, "net"))
if (dogru(rec)) {
ata(R, "net", ob(o, "pts"))
}
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), b))
ata(ob(GAME, "stats"), "fish", art(ob(ob(GAME, "stats"), "fish"), b))
addXP(art(5.0, ob(o, "pts")))
pondEnd(nes("win", (say(ob(o, "pts")) > 4.0), "t", ("" + yaz(ob(o, "pts")) + " puan"), "tag", (if (dogru(rec)) "Yeni rekor" else ""), "pic", (if (dogru(b)) ("<span class=\"pd-n\">" + yaz(cm(svgI("fish"), "repeat", b)) + "</span>") else ""), "s", (if (dogru(b)) ("+" + yaz(b) + " balık kazandın" + (if ((say(b) < 4.0)) (". " + yaz((say(art(b, 1.0)) * 5.0)) + " puanda bir balık daha") else ", en yüksek ödül")) else "Her 5 puan bir balık kazandırır.")))
}
Yok }, "draw", Fn f650@{ a_ -> 
var c: Any? = a_.al(0)
var o: Any? = fish
val p651: Any? = PD
var W: Any? = ob(p651, "W")
var H: Any? = ob(p651, "H")
cm(c, "drawImage", layer("top", W, H, Fn f652@{ a_ -> 
var c: Any? = a_.al(0)
var W: Any? = a_.al(1)
var H: Any? = a_.al(2)
var g: Any? = cm(c, "createRadialGradient", (say(W) / 2.0), (say(H) * 0.5), 40.0, (say(W) / 2.0), (say(H) * 0.5), (say(H) * 0.62))
cm(g, "addColorStop", 0.0, "#2f9bb8")
cm(g, "addColorStop", 0.7, "#3fb0bf")
cm(g, "addColorStop", 1.0, "#8fd3c0")
ata(c, "fillStyle", g)
cm(c, "fillRect", 0.0, 0.0, W, H)
run {
var i: Any? = 0.0
d653@ while ((say(i) < 46.0)) {
ata(c, "fillStyle", ("rgba(20,80,100," + yaz((0.06 + ((say(i) % 3.0) * 0.03))) + ")"))
cm(c, "beginPath")
cm(c, "ellipse", ((say(i) * 71.0) % say(W)), ((say(i) * 137.0) % say(H)), (9.0 + ((say(i) % 5.0) * 4.0)), (6.0 + ((say(i) % 4.0) * 3.0)), i, 0.0, 7.0)
cm(c, "fill")
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d654@ while ((say(i) < 44.0)) {
var e: Any? = (say(i) % 4.0)
var t: Any? = (((say(i) * 61.0) % 100.0) / 100.0)
var x: Any? = (if ((say(e) < 2.0)) (if (dogru(e)) W else 0.0) else (say(t) * say(W)))
var y: Any? = (if ((say(e) < 2.0)) (say(t) * say(H)) else (if (es(e, 2.0)) H else 74.0))
ata(c, "fillStyle", ob(diz("#a9b0ad", "#c3c6bd", "#8d9794"), (say(i) % 3.0)))
cm(c, "beginPath")
cm(c, "ellipse", x, y, (20.0 + ((say(i) % 3.0) * 6.0)), (15.0 + ((say(i) % 4.0) * 4.0)), i, 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "rgba(255,255,255,.25)")
cm(c, "beginPath")
cm(c, "ellipse", (say(x) - 4.0), (say(y) - 5.0), 9.0, 5.0, i, 0.0, 7.0)
cm(c, "fill")
i = say(i) + 1.0
}
}
Yok }), 0.0, 0.0, W, H)
ata(c, "strokeStyle", "rgba(255,255,255,.13)")
ata(c, "lineWidth", 3.0)
run {
var i: Any? = 0.0
d655@ while ((say(i) < 9.0)) {
var x: Any? = ((say(i) * 113.0) % say(W))
var y: Any? = (((say(i) * 191.0) + (say(ob(o, "t")) * 9.0)) % say(H))
cm(c, "beginPath")
cm(c, "arc", x, y, (26.0 + ((say(i) % 3.0) * 10.0)), art((say(ob(o, "t")) * 0.3), i), art(art((say(ob(o, "t")) * 0.3), i), 1.4))
cm(c, "stroke")
i = say(i) + 1.0
}
}
d656@ for (e656 in yinele(ob(o, "fs"))) {
var f: Any? = e656
cm(bu635, "top", c, f)
}
d657@ for (e657 in yinele(ob(o, "pads"))) {
var p: Any? = e657
cm(bu635, "pad", c, (say(ob(p, "x")) * say(W)), (say(ob(p, "y")) * say(H)), ob(p, "r"), art(ob(p, "a"), (kotlin.math.sin(say(art((say(ob(o, "t")) * 0.5), ob(p, "a")))) * 0.1)))
}
fxDraw(c, 0.9)
var n: Any? = ob(o, "net")
if (dogru(n)) {
var k: Any? = (if ((say(ob(n, "t")) < 0.13)) (say(ob(n, "t")) / 0.13) else 1.0)
var up: Any? = (if ((say(ob(n, "t")) > 0.2)) ((say(ob(n, "t")) - 0.2) / 0.22) else 0.0)
cm(c, "save")
cm(c, "translate", art(art(ob(n, "x"), ((1.0 - say(k)) * 60.0)), (say(up) * 40.0)), (say(art(ob(n, "y"), ((1.0 - say(k)) * 80.0))) - (say(up) * 50.0)))
ata(c, "globalAlpha", (1.0 - (say(up) * 0.8)))
cm(c, "scale", ((1.0 + ((1.0 - say(k)) * 0.4)) + (say(up) * 0.3)), ((1.0 + ((1.0 - say(k)) * 0.4)) + (say(up) * 0.3)))
ata(c, "strokeStyle", "#8a5a30")
ata(c, "lineWidth", 9.0)
ata(c, "lineCap", "round")
cm(c, "beginPath")
cm(c, "moveTo", 30.0, 34.0)
cm(c, "lineTo", 120.0, 150.0)
cm(c, "stroke")
ata(c, "fillStyle", "rgba(255,255,255,.25)")
cm(c, "beginPath")
cm(c, "arc", 0.0, 0.0, 44.0, 0.0, 7.0)
cm(c, "fill")
cm(c, "save")
cm(c, "clip")
ata(c, "strokeStyle", "rgba(255,255,255,.75)")
ata(c, "lineWidth", 1.3)
run {
var i: Any? = (-44.0)
d658@ while ((say(i) < 90.0)) {
cm(c, "beginPath")
cm(c, "moveTo", (say(i) - 44.0), (-44.0))
cm(c, "lineTo", art(i, 44.0), 44.0)
cm(c, "moveTo", art(i, 44.0), (-44.0))
cm(c, "lineTo", (say(i) - 44.0), 44.0)
cm(c, "stroke")
i = art(i, 11.0)
}
}
cm(c, "restore")
if (dogru(ob(n, "got"))) {
d659@ for (e659 in yinele(ob(n, "got"))) {
var f: Any? = e659
cm(bu635, "top", c, nes(Yay(f), null, "x", ((say(ob(f, "x")) - say(ob(n, "x"))) * 0.5), "y", ((say(ob(f, "y")) - say(ob(n, "y"))) * 0.5), "p", (say(ob(o, "t")) * 30.0)))
}
}
ata(c, "strokeStyle", "#d9983f")
ata(c, "lineWidth", 7.0)
cm(c, "beginPath")
cm(c, "arc", 0.0, 0.0, 44.0, 0.0, 7.0)
cm(c, "stroke")
cm(c, "restore")
}
if (es(ob(o, "st"), "play")) {
gauge(c, 24.0, 96.0, (say(W) - 48.0), 14.0, (say(ob(o, "left")) / 25.0), (if ((say(ob(o, "left")) < 6.0)) "#ff4d3d" else "#ffe27a"))
big(c, yaz(ob(o, "pts")), (say(W) / 2.0), 142.0, 44.0)
}
Yok }, "pad", Fn f660@{ a_ -> 
var c: Any? = a_.al(0)
var x: Any? = a_.al(1)
var y: Any? = a_.al(2)
var r: Any? = a_.al(3)
var a: Any? = a_.al(4)
cm(c, "save")
cm(c, "translate", x, y)
ata(c, "fillStyle", "rgba(10,50,70,.25)")
cm(c, "beginPath")
cm(c, "arc", 4.0, 7.0, r, 0.0, 7.0)
cm(c, "fill")
cm(c, "rotate", a)
ata(c, "fillStyle", "#4f9f57")
cm(c, "beginPath")
cm(c, "moveTo", 0.0, 0.0)
cm(c, "arc", 0.0, 0.0, r, 0.25, 6.03)
cm(c, "closePath")
cm(c, "fill")
ata(c, "strokeStyle", "#7cc27a")
ata(c, "lineWidth", 1.6)
run {
var i: Any? = 0.0
d661@ while ((say(i) < 7.0)) {
cm(c, "beginPath")
cm(c, "moveTo", 0.0, 0.0)
cm(c, "lineTo", ((kotlin.math.cos((0.7 + (say(i) * 0.8))) * say(r)) * 0.85), ((kotlin.math.sin((0.7 + (say(i) * 0.8))) * say(r)) * 0.85))
cm(c, "stroke")
i = say(i) + 1.0
}
}
if ((say(r) > 32.0)) {
d662@ for (e662 in yinele(diz(diz(7.0, 0.4, "#f5a9c6"), diz(5.0, 0.24, "#fdd9e6")))) {
val p663: Any? = e662
var n: Any? = sira(p663, 0)
var k: Any? = sira(p663, 1)
var col: Any? = sira(p663, 2)
ata(c, "fillStyle", col)
run {
var i: Any? = 0.0
d664@ while (kiyas("<", i, n)) {
cm(c, "save")
cm(c, "rotate", ((say(i) / say(n)) * 6.283))
cm(c, "beginPath")
cm(c, "ellipse", ((say(r) * say(k)) * 0.7), 0.0, ((say(r) * say(k)) * 0.7), (say(r) * 0.13), 0.0, 0.0, 7.0)
cm(c, "fill")
cm(c, "restore")
i = say(i) + 1.0
}
}
}
}
cm(c, "restore")
Yok }, "top", Fn f665@{ a_ -> 
var c: Any? = a_.al(0)
var f: Any? = a_.al(1)
cm(c, "save")
cm(c, "translate", ob(f, "x"), ob(f, "y"))
cm(c, "rotate", ob(f, "a"))
if (es(ob(f, "ty"), "frog")) {
var k: Any? = enb(0.0, kotlin.math.sin((say(ob(f, "p")) * 0.7)))
ata(c, "strokeStyle", "#3f8a3a")
ata(c, "lineWidth", 6.0)
ata(c, "lineCap", "round")
d666@ for (e666 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e666
cm(c, "beginPath")
cm(c, "moveTo", (-10.0), (say(s) * 9.0))
cm(c, "lineTo", ((-20.0) - (say(k) * 8.0)), (say(s) * (20.0 - (say(k) * 8.0))))
cm(c, "lineTo", ((-30.0) - (say(k) * 12.0)), (say(s) * (12.0 - (say(k) * 3.0))))
cm(c, "moveTo", 9.0, (say(s) * 9.0))
cm(c, "lineTo", 17.0, (say(s) * 17.0))
cm(c, "stroke")
}
ata(c, "fillStyle", "#5cb04f")
cm(c, "beginPath")
cm(c, "ellipse", 0.0, 0.0, 19.0, 14.0, 0.0, 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "#7fcb6d")
cm(c, "beginPath")
cm(c, "ellipse", (-3.0), 0.0, 11.0, 6.0, 0.0, 0.0, 7.0)
cm(c, "fill")
d667@ for (e667 in yinele(diz((-1.0), 1.0))) {
var s: Any? = e667
ata(c, "fillStyle", "#fff")
cm(c, "beginPath")
cm(c, "arc", 13.0, (say(s) * 8.0), 5.0, 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "#1b1b1b")
cm(c, "beginPath")
cm(c, "arc", 15.0, (say(s) * 8.0), 2.6, 0.0, 7.0)
cm(c, "fill")
}
return@f665 cm(c, "restore")
}
var G: Any? = es(ob(f, "ty"), "gold")
var w: Any? = (kotlin.math.sin(say(ob(f, "p"))) * 6.0)
var s: Any? = (if (dogru(G)) 0.85 else 1.05)
cm(c, "scale", s, s)
ata(c, "fillStyle", "rgba(10,50,70,.22)")
cm(c, "beginPath")
cm(c, "ellipse", 2.0, 9.0, 25.0, 9.0, 0.0, 0.0, 7.0)
cm(c, "fill")
if (dogru(G)) {
ata(c, "fillStyle", ("rgba(255,226,122," + yaz((0.28 + (kotlin.math.sin(say(ob(f, "p"))) * 0.1))) + ")"))
cm(c, "beginPath")
cm(c, "arc", 0.0, 0.0, 34.0, 0.0, 7.0)
cm(c, "fill")
}
var a: Any? = (if (dogru(G)) "#f7b21c" else ob(f, "c"))
var b: Any? = (if (dogru(G)) "#fff0b0" else ob(f, "c2"))
ata(c, "fillStyle", b)
d668@ for (e668 in yinele(diz((-1.0), 1.0))) {
var q: Any? = e668
cm(c, "beginPath")
cm(c, "ellipse", 7.0, (say(q) * 11.0), 9.0, 4.0, (say(q) * 0.9), 0.0, 7.0)
cm(c, "fill")
}
cm(c, "beginPath")
cm(c, "moveTo", (-18.0), 0.0)
cm(c, "quadraticCurveTo", (-32.0), (say(w) - 9.0), (-40.0), ((say(w) * 1.7) - 9.0))
cm(c, "quadraticCurveTo", (-33.0), (say(w) * 1.4), (-40.0), ((say(w) * 1.7) + 9.0))
cm(c, "quadraticCurveTo", (-32.0), art(w, 9.0), (-18.0), 0.0)
cm(c, "fill")
ata(c, "fillStyle", a)
cm(c, "beginPath")
cm(c, "moveTo", 27.0, 0.0)
cm(c, "bezierCurveTo", 20.0, (-14.0), (-4.0), (-12.0), (-24.0), (say(w) * 0.5))
cm(c, "bezierCurveTo", (-4.0), 12.0, 20.0, 14.0, 27.0, 0.0)
cm(c, "fill")
ata(c, "fillStyle", b)
cm(c, "beginPath")
cm(c, "ellipse", 2.0, (-2.0), 8.0, 4.5, 0.4, 0.0, 7.0)
cm(c, "fill")
cm(c, "beginPath")
cm(c, "ellipse", (-11.0), 2.0, 4.0, 3.0, 0.0, 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "#1b1b1b")
d669@ for (e669 in yinele(diz((-1.0), 1.0))) {
var q: Any? = e669
cm(c, "beginPath")
cm(c, "arc", 18.0, (say(q) * 6.0), 2.3, 0.0, 7.0)
cm(c, "fill")
}
cm(c, "restore")
Yok }); bu635 }, "derin", run { val bu670 = Nes(); bu670.doldur("M", 24.0, "MAX", 60.0, "S", 0.0, "start", Fn f671@{ a_ -> 
var o: Any? = (nes("k", "derin", "st", "down", "t", 0.0, "y", 30.0, "x", (say(ob(PD, "W")) / 2.0), "got", diz(), "es", diz(), "cam", ((-say(ob(PD, "H"))) * 0.42), "v", 60.0, "inv", 0.0, "max", 0.0)).also { q672 -> fish = q672 }
var M: Any? = ob(bu670, "M")
ata(ob(PD, "inp"), "x", (say(ob(PD, "W")) / 2.0))
run {
var y: Any? = 280.0
d673@ while ((say(y) < (say(art(ob(bu670, "MAX"), 6.0)) * say(M)))) {
run gd673@{
val y_d673: Any? = y
var d: Any? = (say(y_d673) / say(M))
if (((say(d) > 9.0) && (rastgele() < 0.17))) {
cm(ob(o, "es"), "push", nes("log", 1.0, "x", (say(rnd(0.15, 0.85)) * say(ob(PD, "W"))), "y", y_d673, "v", rnd((-26.0), 26.0), "p", rnd(0.0, 6.0), "r", 30.0))
return@gd673
}
var L: Any? = Yok
L = cm(FISH, "filter", Fn f674@{ a_ -> 
var f: Any? = a_.al(0)
return@f674 ve(ve(ob(f, "kg")) { kiyas("<=", ob(f, "d"), d) }) { (es(ob(f, "s"), Yok) || es(ob(f, "s"), seasonIdx())) }
Yok })
var W: Any? = Yok
W = Fn f675@{ a_ -> 
var f: Any? = a_.al(0)
return@f675 (say(ob(f, "w")) * (if (dogru(ob(f, "d"))) (1.0 + (say(d) / 24.0)) else (1.0 - (say(d) / 90.0))))
Yok }
var r: Any? = Yok
r = (rastgele() * say(cm(L, "reduce", Fn f676@{ a_ -> 
var a: Any? = a_.al(0)
var f: Any? = a_.al(1)
return@f676 art(a, cal(W, f))
Yok }, 0.0)))
var f: Any? = ob(L, 0.0)
d677@ for (e677 in yinele(L)) {
var q: Any? = e677
if (kiyas("<", r, cal(W, q))) {
f = q
break@d677
}
r = say(r) - (say(cal(W, q)))
}
var len: Any? = (44.0 + enk(40.0, (kotlin.math.sqrt(say(ob(ob(f, "kg"), 1.0))) * 11.0)))
cm(ob(o, "es"), "push", nes("f", f, "len", len, "x", (say(rnd(0.1, 0.9)) * say(ob(PD, "W"))), "y", y_d673, "v", ((say(rnd(30.0, 62.0)) * say(ob(f, "v"))) * (if ((rastgele() < 0.5)) (-1.0) else 1.0)), "p", rnd(0.0, 6.0)))
}
y = art(y, rnd(74.0, 108.0))
}
}
if ((rastgele() < 0.4)) {
cm(ob(o, "es"), "push", nes("f", nes("n", "Sandık", "chest", 1.0), "len", 54.0, "x", (say(rnd(0.2, 0.8)) * say(ob(PD, "W"))), "y", ((say(ob(bu670, "MAX")) - 2.0) * say(M)), "v", 0.0, "p", 0.0))
}
pondHead("Derin Olta", "Kütüğe çarparsan son balığın düşer")
pondMsg("Parmağını kaydır, inerken balıklardan kaç")
Yok }, "turn", Fn f678@{ a_ -> 
var o: Any? = fish
ata(o, "st", "up")
ata(o, "max", yuvarla((say(ob(o, "y")) / say(ob(bu670, "M")))))
ata(o, "v", (-30.0))
haptic("hold")
pondMsg((if ((say(ob(ob(o, "got"), "length")) < 5.0)) "Şimdi topla, en fazla 5 balık" else ""))
Yok }, "step", Fn f679@{ a_ -> 
var dt: Any? = a_.al(0)
var o: Any? = fish
if (((!es(ob(o, "st"), "down")) && (!es(ob(o, "st"), "up")))) {
return@f679 Yok
}
var M: Any? = ob(bu670, "M")
var dn: Any? = es(ob(o, "st"), "down")
ata(o, "inv", enb(0.0, (say(ob(o, "inv")) - say(dt))))
ata(o, "x", art(ob(o, "x"), ((say(clamp(ob(ob(PD, "inp"), "x"), 20.0, (say(ob(PD, "W")) - 20.0))) - say(ob(o, "x"))) * enk(1.0, (say(dt) * 11.0)))))
ata(o, "v", art(ob(o, "v"), (((if (dogru(dn)) 225.0 else (-185.0)) - say(ob(o, "v"))) * enk(1.0, (say(dt) * 2.2)))))
ata(o, "y", art(ob(o, "y"), (say(ob(o, "v")) * say(dt))))
ata(o, "cam", art(ob(o, "cam"), (((say(ob(o, "y")) - (say(ob(PD, "H")) * (if (dogru(dn)) 0.4 else 0.58))) - say(ob(o, "cam"))) * enk(1.0, (say(dt) * 5.0)))))
if ((rastgele() < (say(dt) * 3.0))) {
bubbles(ob(o, "x"), ((say(ob(o, "y")) - say(ob(o, "cam"))) - 10.0), 1.0)
}
if (((say(ob(o, "t")) > 2.6) && dogru(dn))) {
pondMsg("")
}
d680@ for (e680 in yinele(ob(o, "es"))) {
var e: Any? = e680
ata(e, "p", art(ob(e, "p"), (say(dt) * 7.0)))
ata(e, "x", art(ob(e, "x"), (say(ob(e, "v")) * say(dt))))
if ((((say(ob(e, "x")) < 26.0) && (say(ob(e, "v")) < 0.0)) || ((say(ob(e, "x")) > (say(ob(PD, "W")) - 26.0)) && (say(ob(e, "v")) > 0.0)))) {
ata(e, "v", (-say(ob(e, "v"))))
}
}
d681@ for (e681 in yinele(ob(o, "es"))) {
var e: Any? = e681
var hw: Any? = (if (dogru(ob(e, "log"))) 32.0 else (say(ob(e, "len")) * (if (dogru(dn)) 0.3 else 0.46)))
var hh: Any? = (if (dogru(ob(e, "log"))) 15.0 else enb(13.0, ((say(ob(e, "len")) * say(veya(ob(ob(e, "f"), "h")) { 0.8 })) * 0.5)))
if (((((kotlin.math.abs((say(ob(e, "x")) - say(ob(o, "x")))) > say(art(hw, 9.0))) || (kotlin.math.abs((say(ob(e, "y")) - say(ob(o, "y")))) > say(art(hh, 9.0)))) || (say(ob(o, "inv")) > 0.0)) || (kotlin.math.abs((say(ob(e, "y")) - say(ob(o, "cam")))) > 2000.0))) {
continue@d681
}
if (dogru(ob(e, "log"))) {
ata(o, "inv", 1.0)
playSystemBeep("error")
var l: Any? = cm(ob(o, "got"), "pop")
pop((if (dogru(l)) "Balık düştü" else "Kütük"), ob(o, "x"), ((say(ob(o, "y")) - say(ob(o, "cam"))) - 40.0), "#ff9c8f")
if (dogru(dn)) {
cm(bu670, "turn")
}
continue@d681
}
if ((say(ob(ob(o, "got"), "length")) >= 5.0)) {
continue@d681
}
if (dogru(dn)) {
cm(bu670, "turn")
}
ata(e, "gone", 1.0)
cm(ob(o, "got"), "push", e)
playSystemBeep("coin")
pop(ob(ob(e, "f"), "n"), ob(o, "x"), ((say(ob(o, "y")) - say(ob(o, "cam"))) - 44.0), (if ((dogru(ob(ob(e, "f"), "gold")) || dogru(ob(ob(e, "f"), "chest")))) "#ffe27a" else "#fff"), 22.0)
if (es(say(ob(ob(o, "got"), "length")), 5.0)) {
pondMsg("Kanca doldu, kütüklerden kaç")
}
ata(o, "inv", 0.12)
}
ata(o, "es", cm(ob(o, "es"), "filter", Fn f682@{ a_ -> 
var e: Any? = a_.al(0)
return@f682 !dogru(ob(e, "gone"))
Yok }))
if ((es(ob(o, "st"), "down") && (say(ob(o, "y")) >= (say(ob(bu670, "MAX")) * say(M))))) {
ata(o, "y", (say(ob(bu670, "MAX")) * say(M)))
cm(bu670, "turn")
}
if ((es(ob(o, "st"), "up") && (say(ob(o, "y")) <= 6.0))) {
cm(bu670, "finish")
}
Yok }, "finish", Fn f683@{ a_ -> 
var o: Any? = fish
var R: Any? = pnd()
var rec: Any? = kiyas(">", ob(o, "max"), ob(R, "deep"))
if (dogru(rec)) {
ata(R, "deep", ob(o, "max"))
}
var gold: Any? = 0.0
var neu: Any? = 0.0
var n: Any? = 0.0
var pics: Any? = diz()
d684@ for (e684 in yinele(ob(o, "got"))) {
var e: Any? = e684
if (dogru(ob(ob(e, "f"), "chest"))) {
var g: Any? = (say(marketBase()) * 12.0)
addMoney(g)
gold = art(gold, g)
} else {
var r: Any? = logFish(ob(e, "f"))
n = say(n) + 1.0
gold = art(gold, ob(r, "gold"))
if (dogru(ob(r, "neu"))) {
neu = say(neu) + 1.0
}
}
cm(pics, "push", fishPic(ob(e, "f")))
}
ata(ob(GAME, "inventory"), "balik", art(ob(ob(GAME, "inventory"), "balik"), n))
addXP((5.0 + (say(ob(ob(o, "got"), "length")) * 5.0)))
splash(ob(o, "x"), (-say(ob(o, "cam"))), 20.0, 200.0)
var names: Any? = Yok
names = cm(diz(Yay(Kume(cm(cm(ob(o, "got"), "filter", Fn f685@{ a_ -> 
var e: Any? = a_.al(0)
return@f685 !dogru(ob(ob(e, "f"), "chest"))
Yok }), "map", Fn f686@{ a_ -> 
var e: Any? = a_.al(0)
return@f686 ob(ob(e, "f"), "n")
Yok })))), "join", ", ")
pondEnd(nes("win", say(ob(ob(o, "got"), "length")), "t", ("" + yaz(ob(o, "max")) + " metreye indin"), "tag", (if (dogru(neu)) "Yeni tür" else (if (dogru(rec)) "Yeni rekor" else "")), "pic", (if (dogru(say(ob(pics, "length")))) ("<span class=\"pd-many\">" + yaz(cm(pics, "join", "")) + "</span>") else ""), "s", (if (dogru(say(ob(ob(o, "got"), "length")))) cm(cm(diz((if (dogru(n)) ("+" + yaz(n) + " balık (" + yaz(names) + ")") else ""), (if (dogru(gold)) ("+" + yaz(fmtN(gold)) + " altın") else "")), "filter", G_Boolean), "join", ", ") else "Dönüş yolunda balıkların üstünden geç.")))
Yok }, "draw", Fn f687@{ a_ -> 
var c: Any? = a_.al(0)
var o: Any? = fish
val p688: Any? = PD
var W: Any? = ob(p688, "W")
var H: Any? = ob(p688, "H")
var M: Any? = ob(bu670, "M")
var top: Any? = (-say(ob(o, "cam")))
var d: Any? = clamp((say(ob(o, "cam")) / (say(ob(bu670, "MAX")) * say(M))), 0.0, 1.0)
var g: Any? = cm(c, "createLinearGradient", 0.0, 0.0, 0.0, H)
cm(g, "addColorStop", 0.0, mixHex("#4fb4cd", "#0d3a5c", clamp((say(d) * 1.5), 0.0, 1.0)))
cm(g, "addColorStop", 1.0, mixHex("#1f7fa3", "#051c33", clamp(((say(d) * 1.3) + 0.1), 0.0, 1.0)))
ata(c, "fillStyle", g)
cm(c, "fillRect", 0.0, 0.0, W, H)
if ((say(d) < 0.45)) {
ata(c, "globalAlpha", (1.0 - (say(d) / 0.45)))
rays(c, enb(0.0, say(top)), H)
ata(c, "globalAlpha", 1.0)
}
run {
var i: Any? = 0.0
d689@ while ((say(i) < 16.0)) {
var y: Any? = ((say(art(art((((say(i) * 211.0) - (say(ob(o, "cam")) * 0.6)) % say(art(H, 80.0))), H), 80.0)) % say(art(H, 80.0))) - 40.0)
var s: Any? = (say(i) % 2.0)
ata(c, "fillStyle", "rgba(0,20,40,.22)")
cm(c, "beginPath")
cm(c, "ellipse", (if (dogru(s)) art(W, 6.0) else (-6.0)), y, (30.0 + ((say(i) % 4.0) * 12.0)), (46.0 + ((say(i) % 3.0) * 14.0)), 0.0, 0.0, 7.0)
cm(c, "fill")
i = say(i) + 1.0
}
}
if ((say(top) > 0.0)) {
cm(c, "save")
cm(c, "translate", 0.0, (say(top) - (say(H) * 0.64)))
cm(c, "drawImage", layer("dsky", W, (say(H) * 0.64), skyArt_f), 0.0, 0.0, W, (say(H) * 0.64))
cm(c, "restore")
surf(c, top)
}
var by: Any? = ((say(art(ob(bu670, "MAX"), 3.0)) * say(M)) - say(ob(o, "cam")))
if (kiyas("<", by, art(H, 60.0))) {
ata(c, "fillStyle", "#0a2636")
cm(c, "beginPath")
cm(c, "moveTo", 0.0, H)
run {
var x: Any? = 0.0
d690@ while (kiyas("<=", x, W)) {
cm(c, "lineTo", x, art(by, (kotlin.math.sin((say(x) * 0.03)) * 9.0)))
x = art(x, 8.0)
}
}
cm(c, "lineTo", W, H)
cm(c, "fill")
}
ata(c, "fillStyle", "rgba(255,255,255,.55)")
ata(c, "textAlign", "left")
ata(c, "font", "800 13px Nunito, sans-serif")
run {
var m: Any? = 10.0
d691@ while (kiyas("<=", m, ob(bu670, "MAX"))) {
var y: Any? = ((say(m) * say(M)) - say(ob(o, "cam")))
if (((say(y) > 80.0) && kiyas("<", y, H))) {
cm(c, "fillRect", 0.0, y, 12.0, 2.0)
cm(c, "fillText", (yaz(m) + " m"), 17.0, art(y, 5.0))
}
m = art(m, 10.0)
}
}
if ((say(d) > 0.3)) {
var L: Any? = cm(c, "createRadialGradient", ob(o, "x"), (say(ob(o, "y")) - say(ob(o, "cam"))), 10.0, ob(o, "x"), (say(ob(o, "y")) - say(ob(o, "cam"))), 190.0)
cm(L, "addColorStop", 0.0, ("rgba(190,235,255," + yaz(((say(d) - 0.3) * 0.5)) + ")"))
cm(L, "addColorStop", 1.0, "rgba(190,235,255,0)")
ata(c, "fillStyle", L)
cm(c, "fillRect", 0.0, 0.0, W, H)
}
d692@ for (e692 in yinele(ob(o, "es"))) {
var e: Any? = e692
var y: Any? = (say(ob(e, "y")) - say(ob(o, "cam")))
if (((say(y) < (-60.0)) || kiyas(">", y, art(H, 60.0)))) {
continue@d692
}
if (dogru(ob(e, "log"))) {
cm(c, "save")
cm(c, "translate", ob(e, "x"), y)
cm(c, "rotate", (kotlin.math.sin((say(ob(e, "p")) * 0.2)) * 0.12))
ata(c, "fillStyle", "#6b4526")
cm(c, "beginPath")
cm(c, "roundRect", (-38.0), (-13.0), 76.0, 26.0, 12.0)
cm(c, "fill")
ata(c, "strokeStyle", "#4c2f18")
ata(c, "lineWidth", 2.0)
d693@ for (e693 in yinele(diz((-5.0), 4.0))) {
var q: Any? = e693
cm(c, "beginPath")
cm(c, "moveTo", (-26.0), q)
cm(c, "lineTo", 18.0, q)
cm(c, "stroke")
}
ata(c, "fillStyle", "#d9ab74")
cm(c, "beginPath")
cm(c, "ellipse", 31.0, 0.0, 8.0, 12.0, 0.0, 0.0, 7.0)
cm(c, "fill")
ata(c, "strokeStyle", "#a87842")
cm(c, "beginPath")
cm(c, "ellipse", 31.0, 0.0, 4.0, 6.0, 0.0, 0.0, 7.0)
cm(c, "stroke")
cm(c, "restore")
} else {
sideFish(c, ob(e, "f"), ob(e, "x"), y, ob(e, "len"), (if ((say(ob(e, "v")) < 0.0)) (-1.0) else 1.0), ob(e, "p"))
}
}
var hy: Any? = (say(ob(o, "y")) - say(ob(o, "cam")))
ata(c, "strokeStyle", "rgba(255,255,255,.8)")
ata(c, "lineWidth", 1.6)
cm(c, "beginPath")
cm(c, "moveTo", (say(W) / 2.0), enb(0.0, say(top)))
cm(c, "quadraticCurveTo", mix((say(W) / 2.0), ob(o, "x"), 0.7), (say(hy) * 0.5), ob(o, "x"), (say(hy) - 16.0))
cm(c, "stroke")
cm(ob(o, "got"), "forEach", Fn f694@{ a_ -> 
var e: Any? = a_.al(0)
var i: Any? = a_.al(1)
cm(c, "save")
cm(c, "translate", art(ob(o, "x"), ((say(i) - ((say(ob(ob(o, "got"), "length")) - 1.0) / 2.0)) * 13.0)), art(hy, 18.0))
cm(c, "rotate", (((-1.57) + ((say(i) - ((say(ob(ob(o, "got"), "length")) - 1.0) / 2.0)) * 0.3)) + (kotlin.math.sin(say(art((say(ob(o, "t")) * 9.0), i))) * 0.08)))
cm(c, "translate", ((-say(ob(e, "len"))) * 0.36), 0.0)
fishArt(c, ob(e, "f"), (say(ob(e, "len")) * 0.85), art((say(ob(o, "t")) * 14.0), i))
cm(c, "restore")
Yok })
ata(c, "globalAlpha", (if (((say(ob(o, "inv")) > 0.2) && (kotlin.math.sin((say(ob(o, "t")) * 40.0)) > 0.0))) 0.4 else 1.0))
ata(c, "strokeStyle", "#eef3f5")
ata(c, "lineWidth", 4.5)
ata(c, "lineCap", "round")
cm(c, "beginPath")
cm(c, "moveTo", ob(o, "x"), (say(hy) - 16.0))
cm(c, "lineTo", ob(o, "x"), art(hy, 4.0))
cm(c, "arc", (say(ob(o, "x")) - 8.0), art(hy, 4.0), 8.0, 0.0, 2.7)
cm(c, "stroke")
ata(c, "globalAlpha", 1.0)
fxDraw(c)
if ((!es(ob(o, "st"), "end"))) {
big(c, ("" + yaz(enb(0.0, yuvarla((say(ob(o, "y")) / say(M))))) + " m"), (say(W) / 2.0), 112.0, 36.0)
if (es(ob(o, "st"), "up")) {
run {
var i: Any? = 0.0
d695@ while ((say(i) < 5.0)) {
ata(c, "fillStyle", (if ((say(i) < say(ob(ob(o, "got"), "length")))) "#ffe27a" else "rgba(255,255,255,.3)"))
cm(c, "beginPath")
cm(c, "arc", ((say(W) / 2.0) + ((say(i) - 2.0) * 24.0)), 144.0, 8.0, 0.0, 7.0)
cm(c, "fill")
i = say(i) + 1.0
}
}
}
}
Yok }); bu670 }, "tas", run { val bu696 = Nes(); bu696.doldur("S", Fn f697@{ a_ -> 
return@f697 yuvarla((say(ob(PD, "H")) * 0.56))
Yok }, "start", Fn f698@{ a_ -> 
fish = nes("k", "tas", "st", "ready", "t", 0.0, "n", 0.0, "m", 0.0, "wx", 0.0, "cam", 0.0, "tp", false, "pf", 0.0, "rings", diz())
var ms: Any? = (120000.0 - (simdi() - say(ob(pnd(), "at"))))
pondHead("Taş Sektir", (if ((say(ms) > 0.0)) ("Altın ödülü " + yaz(sureYaz(ms)) + " sonra, rekor her zaman") else "Altın ödülü hazır"))
pondMsg("Atmak için dokun")
Yok }, "win", Fn f699@{ a_ -> 
return@f699 enb(0.085, (0.17 - (say(ob(fish, "n")) * 0.006)))
Yok }, "fly", Fn f700@{ a_ -> 
var q: Any? = a_.al(0)
var o: Any? = fish
ata(o, "T", enb(0.5, (1.05 * us(0.955, say(ob(o, "n"))))))
ata(o, "h", ((95.0 * enb(0.4, us(0.95, say(ob(o, "n"))))) * (if (dogru(q)) 1.12 else 1.0)))
ata(o, "dx", (165.0 + (if (dogru(q)) 28.0 else 0.0)))
ata(o, "x0", ob(o, "wx"))
ata(o, "ft", 0.0)
ata(o, "tp", null)
Yok }, "down", Fn f701@{ a_ -> 
var o: Any? = fish
if (es(ob(o, "st"), "ready")) {
ata(o, "st", "fly")
cm(bu696, "fly")
ata(o, "T", 0.95)
ata(o, "ft", 0.3)
playSystemBeep("normal")
return@f701 pondMsg("Halka taşa değdiği an dokun")
}
if (((!es(ob(o, "st"), "fly")) || (!es(ob(o, "tp"), null)))) {
return@f701 Yok
}
var e: Any? = (say(ob(o, "ft")) - say(ob(o, "T")))
if ((say(e) < (-0.42))) {
return@f701 Yok
}
ata(o, "tp", kotlin.math.abs(say(e)))
if ((say(e) >= 0.0)) {
cm(bu696, "touch")
} else {
if (kiyas(">", ob(o, "tp"), cm(bu696, "win"))) {
pop("Erken", (say(ob(PD, "W")) * 0.36), (say(cm(bu696, "S")) - 90.0), "#ff9c8f")
}
}
Yok }, "touch", Fn f702@{ a_ -> 
var o: Any? = fish
var S: Any? = cm(bu696, "S")
var W: Any? = cm(bu696, "win")
if ((es(ob(o, "tp"), null) || kiyas(">", ob(o, "tp"), W))) {
ata(o, "st", "sink")
ata(o, "ft", 0.0)
splash((say(ob(PD, "W")) * 0.36), S, 20.0, 170.0)
playSystemBeep("plop")
return@f702 Yok
}
var q: Any? = (say(ob(o, "tp")) < (say(W) * 0.42))
arttir(o, "n", 1.0, false)
ata(o, "pf", (if (dogru(q)) art(ob(o, "pf"), 1.0) else 0.0))
ata(o, "m", art(ob(o, "m"), art(rnd(2.6, 3.4), (if (dogru(q)) 1.2 else 0.0))))
ata(o, "wx", art(ob(o, "x0"), ob(o, "dx")))
cm(ob(o, "rings"), "push", nes("x", ob(o, "wx"), "t", 0.0))
splash((say(ob(PD, "W")) * 0.36), S, (if (dogru(q)) 16.0 else 9.0), (if (dogru(q)) 170.0 else 110.0))
playSystemBeep((if (dogru(q)) "coin" else "skip"))
pop((if (dogru(q)) (if ((say(ob(o, "pf")) > 1.0)) ("Tam isabet x" + yaz(ob(o, "pf"))) else "Tam isabet") else "Güzel"), (say(ob(PD, "W")) * 0.36), (say(S) - 96.0), (if (dogru(q)) "#ffe27a" else "#fff"))
pondMsg("")
cm(bu696, "fly", q)
Yok }, "step", Fn f703@{ a_ -> 
var dt: Any? = a_.al(0)
var o: Any? = fish
d704@ for (e704 in yinele(ob(o, "rings"))) {
var r: Any? = e704
ata(r, "t", art(ob(r, "t"), dt))
}
ata(o, "rings", cm(ob(o, "rings"), "filter", Fn f705@{ a_ -> 
var r: Any? = a_.al(0)
return@f705 (say(ob(r, "t")) < 2.4)
Yok }))
if (es(ob(o, "st"), "fly")) {
ata(o, "ft", art(ob(o, "ft"), dt))
var k: Any? = enk(1.0, (say(ob(o, "ft")) / say(ob(o, "T"))))
ata(o, "wx", art(ob(o, "x0"), (say(ob(o, "dx")) * say(k))))
if (kiyas(">=", ob(o, "ft"), ob(o, "T"))) {
if ((!es(ob(o, "tp"), null))) {
cm(bu696, "touch")
} else {
if (kiyas(">=", ob(o, "ft"), art(ob(o, "T"), enk(0.11, say(cm(bu696, "win")))))) {
cm(bu696, "touch")
}
}
}
}
ata(o, "cam", art(ob(o, "cam"), ((say(ob(o, "wx")) - say(ob(o, "cam"))) * enk(1.0, (say(dt) * 12.0)))))
if (es(ob(o, "st"), "sink")) {
ata(o, "ft", art(ob(o, "ft"), dt))
if ((say(ob(o, "ft")) > 0.8)) {
var R: Any? = pnd()
var rec: Any? = kiyas(">", ob(o, "n"), ob(R, "skip"))
var pay: Any? = ((say(ob(o, "n")) > 0.0) && ((simdi() - say(ob(R, "at"))) >= 120000.0))
if (dogru(rec)) {
ata(R, "skip", ob(o, "n"))
}
var s: Any? = ("" + yaz(yuvarla(say(ob(o, "m")))) + " metre gitti")
if (dogru(pay)) {
var g: Any? = yuvarla(((say(marketBase()) * 0.5) * enk(12.0, say(ob(o, "n")))))
ata(R, "at", simdi())
addMoney(g)
addXP((say(ob(o, "n")) * 2.0))
s = art(s, (", +" + yaz(fmtN(g)) + " altın"))
}
pondEnd(nes("win", (say(ob(o, "n")) > 2.0), "t", (if (dogru(ob(o, "n"))) ("" + yaz(ob(o, "n")) + " kez sekti") else "Taş battı"), "tag", "", "s", (if ((dogru(rec) && dogru(ob(o, "n")))) (yaz(s) + ". Yeni rekor!") else s)))
}
}
Yok }, "draw", Fn f706@{ a_ -> 
var c: Any? = a_.al(0)
var o: Any? = fish
var S: Any? = cm(bu696, "S")
val p707: Any? = PD
var W: Any? = ob(p707, "W")
var H: Any? = ob(p707, "H")
var sx: Any? = (say(W) * 0.36)
var wrap: Any? = Yok
wrap = Fn f708@{ a_ -> 
var v: Any? = a_.al(0)
var w: Any? = a_.al(1)
return@f708 (say(art((say(v) % say(w)), w)) % say(w))
Yok }
var sk: Any? = layer("tsky", W, S, skyArt_f)
var ox: Any? = cal(wrap, (say(ob(o, "cam")) * 0.16), W)
cm(c, "drawImage", sk, (-say(ox)), 0.0, W, S)
cm(c, "drawImage", sk, ((say(W) - say(ox)) - 0.5), 0.0, W, S)
cm(c, "drawImage", layer("twat", W, (say(H) - say(S)), Fn f709@{ a_ -> 
var c: Any? = a_.al(0)
var W: Any? = a_.al(1)
var h: Any? = a_.al(2)
var g: Any? = cm(c, "createLinearGradient", 0.0, 0.0, 0.0, h)
cm(g, "addColorStop", 0.0, "#8fd6e2")
cm(g, "addColorStop", 0.3, "#47aac6")
cm(g, "addColorStop", 1.0, "#1b6f95")
ata(c, "fillStyle", g)
cm(c, "fillRect", 0.0, 0.0, W, h)
Yok }), 0.0, S, W, (say(H) - say(S)))
run {
var i: Any? = 0.0
d710@ while ((say(i) < 26.0)) {
var z: Any? = (say(i) / 26.0)
var y: Any? = art(art(S, 8.0), ((say(z) * say(z)) * (say(H) - say(S))))
var x: Any? = (say(cal(wrap, ((say(i) * 173.0) - (say(ob(o, "cam")) * (0.4 + (say(z) * 1.3)))), art(W, 160.0))) - 80.0)
ata(c, "fillStyle", ("rgba(255,255,255," + yaz((0.2 + (say(z) * 0.1))) + ")"))
cm(c, "beginPath")
cm(c, "ellipse", x, y, (16.0 + (say(z) * 46.0)), (1.5 + (say(z) * 3.0)), 0.0, 0.0, 7.0)
cm(c, "fill")
i = say(i) + 1.0
}
}
run {
var i: Any? = 0.0
d711@ while ((say(i) < 4.0)) {
val i_d711: Any? = i
var x: Any? = (say(cal(wrap, (((say(i_d711) * 260.0) + 60.0) - (say(ob(o, "cam")) * 1.35)), 1040.0)) - 120.0)
cm(ob(ob(PGO, "kepce"), "pad"), "call", 0.0, nes("__proto__", null, "save", Fn f712@{ a_ -> 
cm(c, "save")
Yok }, "restore", Fn f713@{ a_ -> 
cm(c, "restore")
Yok }, "translate", Fn f714@{ a_ -> 
var a: Any? = a_.al(0)
var b: Any? = a_.al(1)
cm(c, "translate", a, b)
cm(c, "scale", 1.0, 0.36)
Yok }, "rotate", Fn f715@{ a_ -> 
var a: Any? = a_.al(0)
cm(c, "rotate", a)
Yok }, "beginPath", Fn f716@{ a_ -> 
cm(c, "beginPath")
Yok }, "arc", Fn f717@{ a_ -> 
var a: Any? = kalan(a_, 0)
cm(c, "arc", Yay(a))
Yok }, "moveTo", Fn f718@{ a_ -> 
var a: Any? = kalan(a_, 0)
cm(c, "moveTo", Yay(a))
Yok }, "lineTo", Fn f719@{ a_ -> 
var a: Any? = kalan(a_, 0)
cm(c, "lineTo", Yay(a))
Yok }, "closePath", Fn f720@{ a_ -> 
cm(c, "closePath")
Yok }, "fill", Fn f721@{ a_ -> 
cm(c, "fill")
Yok }, "stroke", Fn f722@{ a_ -> 
cm(c, "stroke")
Yok }, "ellipse", Fn f723@{ a_ -> 
var a: Any? = kalan(a_, 0)
cm(c, "ellipse", Yay(a))
Yok }, "_", Yok, "_", Yok, "_", Yok), x, art(S, ((say(H) - say(S)) * (0.4 + ((say(i_d711) % 2.0) * 0.28)))), (34.0 + ((say(i_d711) % 3.0) * 12.0)), i_d711)
i = say(i) + 1.0
}
}
d724@ for (e724 in yinele(ob(o, "rings"))) {
var r: Any? = e724
ata(c, "strokeStyle", ("rgba(255,255,255," + yaz((0.7 * (1.0 - (say(ob(r, "t")) / 2.4)))) + ")"))
ata(c, "lineWidth", 3.0)
d725@ for (e725 in yinele(diz(1.0, 0.55))) {
var k: Any? = e725
cm(c, "beginPath")
cm(c, "ellipse", (say(art(sx, ob(r, "x"))) - say(ob(o, "cam"))), art(S, 40.0), ((14.0 + (say(ob(r, "t")) * 42.0)) * say(k)), (((14.0 + (say(ob(r, "t")) * 42.0)) * say(k)) * 0.3), 0.0, 0.0, 7.0)
cm(c, "stroke")
}
}
var G: Any? = art(S, 40.0)
if (es(ob(o, "st"), "fly")) {
var lx: Any? = (say(art(art(sx, ob(o, "x0")), ob(o, "dx"))) - say(ob(o, "cam")))
var r: Any? = (enb(0.0, (say(ob(o, "T")) - say(ob(o, "ft")))) / say(ob(o, "T")))
var hot: Any? = (kotlin.math.abs((say(ob(o, "ft")) - say(ob(o, "T")))) < say(cm(bu696, "win")))
ata(c, "strokeStyle", (if (dogru(hot)) "#ffe27a" else "#fff"))
ata(c, "lineWidth", (if (dogru(hot)) 6.0 else 4.0))
cm(c, "beginPath")
cm(c, "ellipse", lx, G, (22.0 + (say(r) * 78.0)), ((22.0 + (say(r) * 78.0)) * 0.34), 0.0, 0.0, 7.0)
cm(c, "stroke")
ata(c, "fillStyle", (if (dogru(hot)) "rgba(255,226,122,.55)" else "rgba(255,255,255,.28)"))
cm(c, "beginPath")
cm(c, "ellipse", lx, G, 22.0, 7.5, 0.0, 0.0, 7.0)
cm(c, "fill")
}
var y: Any? = (say(G) - 60.0)
var x: Any? = sx
if (es(ob(o, "st"), "fly")) {
var k: Any? = enk(1.0, (say(ob(o, "ft")) / say(ob(o, "T"))))
y = ((say(G) - 6.0) - (((4.0 * say(ob(o, "h"))) * say(k)) * (1.0 - say(k))))
x = (say(art(sx, ob(o, "wx"))) - say(ob(o, "cam")))
} else {
if (es(ob(o, "st"), "sink")) {
y = art(G, (say(ob(o, "ft")) * 50.0))
}
}
if ((!es(ob(o, "st"), "end"))) {
if ((!es(ob(o, "st"), "sink"))) {
ata(c, "fillStyle", "rgba(10,50,70,.28)")
cm(c, "beginPath")
cm(c, "ellipse", x, G, 15.0, 4.0, 0.0, 0.0, 7.0)
cm(c, "fill")
}
cm(c, "save")
ata(c, "globalAlpha", (if (es(ob(o, "st"), "sink")) clamp((1.0 - (say(ob(o, "ft")) * 1.6)), 0.0, 1.0) else 1.0))
cm(c, "translate", x, y)
cm(c, "rotate", ((-0.12) + (kotlin.math.sin((say(ob(o, "t")) * 24.0)) * 0.07)))
ata(c, "fillStyle", "#5d686e")
cm(c, "beginPath")
cm(c, "ellipse", 0.0, 2.0, 19.0, 9.0, 0.0, 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "#8b979d")
cm(c, "beginPath")
cm(c, "ellipse", 0.0, (-1.0), 18.0, 7.0, 0.0, 0.0, 7.0)
cm(c, "fill")
ata(c, "fillStyle", "#b6c0c5")
cm(c, "beginPath")
cm(c, "ellipse", (-5.0), (-3.0), 8.0, 2.4, (-0.1), 0.0, 7.0)
cm(c, "fill")
cm(c, "restore")
}
fxDraw(c)
if ((!es(ob(o, "st"), "end"))) {
big(c, yaz(ob(o, "n")), (say(W) / 2.0), 140.0, 64.0)
big(c, ("" + yaz(yuvarla(say(ob(o, "m")))) + " m"), (say(W) / 2.0), 186.0, 20.0, "#dff5ff")
}
Yok }); bu696 })
}
