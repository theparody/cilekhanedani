package tr.com.febihub.cilek

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.key
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.toSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.delay
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import kotlinx.coroutines.launch
import java.util.Random

class MainActivity : ComponentActivity() {
    private lateinit var holder: Holder

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Haptic.init(this)
        holder = Holder(this, Store.load(this))
        setContent { App(holder) }
    }

    override fun onPause() {
        super.onPause()
        Store.save(this, holder.game)
    }
}

/** Oyun motoru ile arayuz arasindaki kopru: yeniden cizim tetikler, ses/titresim/mesaj olaylarini isler. */
class Holder(val ctx: Context, var game: Game) {
    var rev by mutableIntStateOf(0)
    var toast by mutableStateOf<String?>(null)
    private var toastUntil = 0L
    val fx = mutableStateMapOf<Int, Pair<String, Long>>()
    private val lastSound = HashMap<String, Long>()
    /** Ogretici icin hedef bilesenlerin pencere koordinatlari ("tile0", "xp", "money"). */
    val targets = HashMap<String, Rect>()

    fun track(): Int = rev

    fun sync() {
        val now = System.currentTimeMillis()
        for (s in game.sfx) {
            val last = lastSound[s] ?: 0L
            if (now - last > 50) {
                lastSound[s] = now
                Sfx.play(s, game.sfxVol)
                if (game.haptic) Haptic.fire(s)
            }
        }
        game.sfx.clear()
        if (game.msgs.isNotEmpty()) {
            toast = game.msgs[game.msgs.size - 1]
            toastUntil = now + 2800
            game.msgs.clear()
        }
        for (e in game.fx) {
            val i = e.indexOf('|')
            if (i > 0) fx[e.substring(0, i).toInt()] = Pair(e.substring(i + 1), now + 1100)
        }
        game.fx.clear()
        if (toast != null && now > toastUntil) toast = null
        for (k in fx.keys.toList()) {
            val v = fx[k]
            if (v != null && v.second < now) fx.remove(k)
        }
        rev++
    }

    fun act(block: (Game) -> Unit) {
        block(game)
        sync()
    }

    fun actB(block: (Game) -> Boolean): Boolean {
        val r = block(game)
        sync()
        return r
    }

    /** Kayit metni: bir not uygulamasina yapistirilip saklanabilir, baska kuruluma yuklenebilir. */
    fun exportSave(): String = "CILEK1\n" + game.serialize()

    fun importSave(text: String): Boolean {
        val t = text.trim()
        if (!t.startsWith("CILEK1")) return false
        return try {
            val g = Game.load(t.substring(6).trim(), System.currentTimeMillis(), Random())
            game = g
            Store.save(ctx, g)
            g.msgs.add("Kayıt yüklendi.")
            sync()
            true
        } catch (e: Exception) {
            false
        }
    }

    fun reset() {
        Store.wipe(ctx)
        game = Game.newGame(System.currentTimeMillis(), Random())
        sync()
    }
}

@Composable
fun App(h: Holder) {
    var splash by remember { mutableStateOf(true) }
    var tab by remember { mutableIntStateOf(0) }
    var showEnd by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(1300)
        splash = false
    }
    LaunchedEffect(Unit) {
        var n = 0
        while (true) {
            h.game.tick(System.currentTimeMillis())
            h.sync()
            n++
            if (n % 40 == 0) Store.save(h.ctx, h.game)
            delay(250)
        }
    }
    BackHandler(enabled = tab != 0) { tab = 0 }

    MaterialTheme {
        Box(Modifier.fillMaxSize().background(Cream)) {
            Column(Modifier.fillMaxSize()) {
                GameHeader(h) { showEnd = true }
                Box(Modifier.weight(1f).fillMaxWidth()) {
                    key(tab) {
                        val a = remember { Animatable(0f) }
                        LaunchedEffect(Unit) { a.animateTo(1f, tween(300)) }
                        Box(Modifier.fillMaxSize().graphicsLayer { alpha = a.value; translationY = (1f - a.value) * 30f }) {
                            when (tab) {
                                0 -> FarmScreen(h)
                                1 -> ProductionScreen(h)
                                2 -> SkillsScreen(h)
                                3 -> OrdersScreen(h)
                                4 -> MerchantScreen(h)
                                else -> SettingsScreen(h) { showEnd = true }
                            }
                        }
                    }
                    val t = h.toast
                    if (t != null) {
                        Box(
                            Modifier.align(Alignment.BottomCenter).padding(16.dp)
                                .clip(RoundedCornerShape(14.dp)).background(Color(0xE6333333))
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) { Txt(t, 14.sp, Color.White, align = TextAlign.Center) }
                    }
                }
                BottomNav(h, tab) { tab = it }
            }
            TutorialLayer(h) { tab = 0 }
            TutorialWelcome(h, !splash)
            if (showEnd) EndScreen(h) { showEnd = false }
            if (splash) Splash()
        }
    }
}

@Composable
fun Splash() {
    Box(Modifier.fillMaxSize().background(Color(0xFFE4D4B8)).clickable(enabled = false) { }, contentAlignment = Alignment.Center) {
        Image(painterResource(R.drawable.logo), contentDescription = null, modifier = Modifier.fillMaxWidth(0.8f))
    }
}

@Composable
fun RewardRow(q: Game.Quest) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
        for (e in q.reward.entries) {
            val icon = when (e.key) {
                "money" -> "coin"
                "xp" -> "star"
                else -> itemIcon(e.key)
            }
            Price(fmtShort(e.value), icon)
        }
    }
}

class BelowProvider(private val rightAligned: Boolean) : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize
    ): IntOffset {
        val x = if (rightAligned) anchorBounds.right - popupContentSize.width else anchorBounds.left
        val maxX = maxOf(0, windowSize.width - popupContentSize.width)
        return IntOffset(x.coerceIn(0, maxX), anchorBounds.bottom + 24)
    }
}

@Composable
fun PanelBox(content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    val t = remember { Animatable(0f) }
    LaunchedEffect(Unit) { t.animateTo(1f, tween(200)) }
    Column(
        Modifier.graphicsLayer { alpha = t.value; translationY = (1f - t.value) * -28f }
            .width(290.dp).shadow(12.dp, shape).clip(shape).background(Color.White)
            .border(1.dp, Color(0xFFEEEEEE), shape).padding(15.dp),
        content = content
    )
}

@Composable
fun GameHeader(h: Holder, onEnd: () -> Unit) {
    h.track()
    val g = h.game
    var openMoney by remember { mutableStateOf(false) }
    var openQuest by remember { mutableStateOf(false) }
    val badge = RoundedCornerShape(12.dp)
    Column(Modifier.fillMaxWidth().shadow(4.dp).background(Color.White).padding(horizontal = 15.dp, vertical = 10.dp)) {
        Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Box {
                Row(
                    Modifier.onGloballyPositioned { h.targets["money"] = Rect(it.positionInWindow(), it.size.toSize()) }
                        .clip(badge).background(Color(0xFFFFF8E1)).border(1.dp, Color(0xFFFFECB3), badge)
                        .clickable { openMoney = true }.padding(horizontal = 8.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Ic("coin", 22.dp)
                    Spacer(Modifier.width(5.dp))
                    Txt(fmt(g.money), 18.sp, Color(0xFFFF8F00), FontWeight.SemiBold)
                }
                if (g.rankUpReady()) Box(Modifier.size(12.dp).align(Alignment.TopEnd).clip(CircleShape).background(Color.White).padding(2.dp).clip(CircleShape).background(Red))
                if (openMoney) {
                    Popup(
                        popupPositionProvider = BelowProvider(false),
                        onDismissRequest = { openMoney = false; h.act { gm -> if (gm.tutorialStep == 4) gm.tutorialStep = 5 } },
                        properties = PopupProperties(focusable = true)
                    ) { RankPanel(h, onEnd) { openMoney = false } }
                }
            }
            Box {
                Row(
                    Modifier.onGloballyPositioned { h.targets["xp"] = Rect(it.positionInWindow(), it.size.toSize()) }
                        .clip(badge).background(Color(0xFFF3E5F5)).border(1.dp, Color(0xFFE1BEE7), badge)
                        .clickable { openQuest = true; h.act { gm -> if (gm.tutorialStep == 2) gm.tutorialStep = 3 } }.padding(horizontal = 8.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Ic("star", 22.dp)
                    Spacer(Modifier.width(5.dp))
                    Txt(fmt(g.xp), 18.sp, Color(0xFF8E24AA), FontWeight.SemiBold)
                }
                if (g.questReady()) Box(Modifier.size(12.dp).align(Alignment.TopEnd).clip(CircleShape).background(Color.White).padding(2.dp).clip(CircleShape).background(Red))
                if (openQuest) {
                    Popup(
                        popupPositionProvider = BelowProvider(true),
                        onDismissRequest = { openQuest = false; h.act { gm -> if (gm.tutorialStep == 3) gm.tutorialStep = 2 } },
                        properties = PopupProperties(focusable = true)
                    ) { QuestPanel(h) { openQuest = false } }
                }
            }
        }
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFF0F0F0)))
        Spacer(Modifier.height(8.dp))
        InventoryBar(h)
    }
}

class BelowCenter : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize
    ): IntOffset {
        val x = anchorBounds.center.x - popupContentSize.width / 2
        return IntOffset(x.coerceIn(0, maxOf(0, windowSize.width - popupContentSize.width)), anchorBounds.bottom + 12)
    }
}

@Composable
fun ItemChip(h: Holder, id: String) {
    h.track()
    val shape = RoundedCornerShape(50)
    var show by remember { mutableStateOf(false) }
    Box {
        Row(
            Modifier.shadow(2.dp, shape).clip(shape).background(Color.White).border(1.dp, Color(0xFFE0E0E0), shape)
                .clickable { show = true }
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Ic(itemIcon(id), 20.dp)
            Spacer(Modifier.width(6.dp))
            Txt(fmtShort(h.game.inv(id)), 15.sp, Color(0xFF444444), FontWeight.SemiBold)
        }
        if (show) {
            LaunchedEffect(Unit) {
                delay(1600)
                show = false
            }
            Popup(popupPositionProvider = BelowCenter(), onDismissRequest = { show = false }) {
                Box(Modifier.clip(RoundedCornerShape(10.dp)).background(Color(0xE6333333)).padding(horizontal = 12.dp, vertical = 6.dp)) {
                    Txt(Defs.itemName(id), 13.sp, Color.White, FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun ArrowBtn(icon: String, onClick: () -> Unit) {
    Box(
        Modifier.size(28.dp).clip(CircleShape).background(Color.White).border(1.dp, Color(0xFFEEEEEE), CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) { Ic(icon, 14.dp) }
}

@Composable
fun InventoryBar(h: Holder) {
    val state = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val ids = remember { Defs.ITEMS.map { it.id }.filter { it != "tool" } }
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Color(0xFFF8F9FA)).padding(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ArrowBtn("left") { scope.launch { state.animateScrollToItem(maxOf(0, state.firstVisibleItemIndex - 3)) } }
        LazyRow(Modifier.weight(1f), state = state, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(ids.size) { i -> ItemChip(h, ids[i]) }
        }
        ArrowBtn("right") { scope.launch { state.animateScrollToItem(minOf(ids.size - 1, state.firstVisibleItemIndex + 3)) } }
    }
}

@Composable
fun QuestPanel(h: Holder, onClose: () -> Unit) {
    h.track()
    val g = h.game
    val q = g.quest
    PanelBox {
        if (q == null) {
            Txt("Şu an görev yok.", 14.sp, Grey)
        } else {
            val ready = g.questReady()
            Txt(q.title.uppercase(), 12.sp, Color(0xFF999999), FontWeight.SemiBold)
            Txt(q.text, 17.sp, Color(0xFF333333), FontWeight.SemiBold, Modifier.padding(top = 4.dp))
            Txt(q.desc, 13.sp, Color(0xFF666666), FontWeight.Normal, Modifier.padding(top = 4.dp, bottom = 10.dp))
            Bar(q.current.toFloat() / q.target.toFloat(), Color(0xFF8E24AA), Modifier, 8.dp)
            Txt(fmt(q.current) + " / " + fmt(q.target), 12.sp, Grey, modifier = Modifier.padding(top = 4.dp))
            Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Txt("Ödül: ", 13.sp, Grey)
                RewardRow(q)
            }
            if (g.tutorialStep == 3 && ready) {
                Row(Modifier.fillMaxWidth().padding(top = 6.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Ic("handdown", 28.dp)
                    Spacer(Modifier.width(6.dp))
                    Txt("Ödülü Al!", 15.sp, Color(0xFFE65100), FontWeight.SemiBold)
                }
            }
            Btn(
                onClick = {
                    h.act { gm -> gm.claimQuest() }
                    if (h.game.tutorialStep == 4) onClose()
                },
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                enabled = ready
            ) { BtnText(if (ready) "ÖDÜLÜ AL" else "Devam Et...", 14.sp) }
            if (g.canReroll()) {
                val left = g.rerollLeftMs()
                Btn(
                    onClick = { h.act { gm -> gm.rerollQuest() } },
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    enabled = left == 0L,
                    color = Orange
                ) { BtnText(if (left == 0L) "Görevi Değiştir" else "Görevi Değiştir (" + fmtTime(left) + ")", 13.sp) }
            }
        }
    }
}

@Composable
fun RankPanel(h: Holder, onEnd: () -> Unit, close: () -> Unit) {
    h.track()
    val g = h.game
    val cur = Defs.RANKS[g.rank]
    val next: Defs.Rank? = if (g.rank < 5) Defs.RANKS[g.rank + 1] else null
    val lock = g.rankLock()
    val card = RoundedCornerShape(8.dp)
    PanelBox {
        if (g.tutorialStep == 4) {
            Txt("Rütben ve arazi bilgilerin burada. Devam etmek için panelin dışına dokun.", 13.sp, Color(0xFFE65100), FontWeight.SemiBold, Modifier.padding(bottom = 8.dp))
        }
        Column(
            Modifier.fillMaxWidth().clip(card).background(Color(0xFFFAFAFA)).border(1.dp, Color(0xFFEEEEEE), card).padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Txt(cur.name, 19.sp, Color(0xFFD84315), FontWeight.SemiBold)
            Txt("Siparişlerden %" + (cur.bonus * 100).toInt() + " daha fazla kazanç", 12.sp, Green, FontWeight.SemiBold)
        }
        if (next != null) {
            Txt("Sıradaki: " + next.name, 14.sp, Brown, FontWeight.SemiBold, Modifier.padding(top = 10.dp))
            Txt(next.desc, 12.sp, Grey)
            Row(Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Price(fmt(next.cost), "coin", if (g.money >= next.cost) Brown else Red)
                Price(fmt(next.xp), "star", if (g.xp >= next.xp) Brown else Red)
            }
            if (lock != null) Txt("Eksik: $lock", 12.sp, Red, modifier = Modifier.padding(top = 4.dp))
            Btn(
                onClick = {
                    h.act { gm -> gm.buyRank() }
                    if (h.game.rank >= 5) { close(); onEnd() }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                enabled = lock == null && g.money >= next.cost && g.xp >= next.xp,
                color = Orange
            ) { BtnText("Rütbe Atla", 14.sp) }
        }
        Txt("Arazi: " + g.totalCells() + " / " + g.landRights, 13.sp, Brown, modifier = Modifier.padding(top = 10.dp))
        val nl = g.nextLandXp()
        Txt(if (nl > 0) "Sonraki arazi limiti: " + fmt(nl) + " XP" else "Arazi limiti maksimumda", 12.sp, Grey)
    }
}

@Composable
fun TutorialWelcome(h: Holder, enabled: Boolean) {
    h.track()
    val g = h.game
    if (!enabled || g.tutorialStep != 0) return
    AlertDialog(
        onDismissRequest = { },
        title = { Txt("Hoşgeldin Çiftçi!", 22.sp, Brown, FontWeight.SemiBold) },
        text = {
            Column {
                Txt("Sana küçük bir çiftlik miras kaldı.", 14.sp)
                Txt("Kendi çilek imparatorluğunu kurmak için büyük fırsat.", 14.sp, modifier = Modifier.padding(top = 6.dp))
                Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Txt("Hadi işe koyulalım, parmağı takip et!", 14.sp)
                    Spacer(Modifier.width(4.dp))
                    Ic("handup", 22.dp)
                }
            }
        },
        confirmButton = { Btn(onClick = { h.act { gm -> gm.tutorialStep = 1 } }) { BtnText("Başlayalım") } },
        dismissButton = { TextButton(onClick = { h.act { gm -> gm.skipTutorial() } }) { Txt("Öğreticiyi Atla", 14.sp, Grey) } }
    )
}

@Composable
fun BlockerBox(x: Float, y: Float, w: Float, h: Float) {
    if (w <= 1f || h <= 1f) return
    val d = LocalDensity.current
    Box(
        Modifier.offset { IntOffset(x.toInt(), y.toInt()) }
            .size(with(d) { w.toDp() }, with(d) { h.toDp() })
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val e = awaitPointerEvent()
                        for (c in e.changes) c.consume()
                    }
                }
            }
    )
}

/** Ogretici: hedef disini karartir ve dokunusu engeller, hedefin altinda parmak + mesaj gosterir. */
@Composable
fun TutorialLayer(h: Holder, forceFarm: () -> Unit) {
    h.track()
    val g = h.game
    val step = g.tutorialStep
    LaunchedEffect(step) { if (step in 1..9) forceFarm() }
    if (step < 1 || step > 9) return
    val key: String? = when (step) {
        1, 5, 7 -> "tile0"
        2 -> "xp"
        4 -> "money"
        else -> null
    }
    if (key == null && step != 6) return
    val msg = when (step) {
        1 -> "Tarlayı Temizle"
        2 -> "Görevi Aç"
        4 -> "Rütbeni Gör"
        5 -> "Tohum Ek"
        7 -> "Hasat Et!"
        else -> ""
    }
    val target: Rect? = if (key != null) h.targets[key] else null
    var origin by remember { mutableStateOf(Offset.Zero) }
    var overlaySize by remember { mutableStateOf(IntSize.Zero) }
    val bounce = rememberInfiniteTransition(label = "tb").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(500), RepeatMode.Reverse),
        label = "tbf"
    )
    val dens = LocalDensity.current
    val screenW = LocalConfiguration.current.screenWidthDp * dens.density
    Box(
        Modifier.fillMaxSize()
            .onGloballyPositioned { origin = it.positionInWindow(); overlaySize = it.size }
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val path = Path()
            path.addRect(Rect(Offset.Zero, size))
            if (target != null) {
                val r = Rect(target.topLeft - origin, target.size).inflate(6f)
                path.addRoundRect(RoundRect(r, CornerRadius(24f, 24f)))
                path.fillType = PathFillType.EvenOdd
            }
            drawPath(path, Color(0xB3000000))
        }
        // Dokunmayi engelle: hedefin cevresindeki 4 bolge. Hedefin kendisi bos kalir, dokunus altindaki bilesene ulasir.
        if (target == null) {
            BlockerBox(0f, 0f, overlaySize.width.toFloat(), overlaySize.height.toFloat())
        } else {
            val hole = Rect(target.topLeft - origin, target.size).inflate(8f)
            val w = overlaySize.width.toFloat()
            val ht = overlaySize.height.toFloat()
            BlockerBox(0f, 0f, w, hole.top)
            BlockerBox(0f, hole.bottom, w, ht - hole.bottom)
            BlockerBox(0f, hole.top, hole.left, hole.height)
            BlockerBox(hole.right, hole.top, w - hole.right, hole.height)
        }
        // Takilma olursa cikis yolu
        Box(
            Modifier.align(Alignment.BottomCenter).padding(bottom = 96.dp)
                .clip(RoundedCornerShape(50)).background(Color(0xCC000000))
                .clickable { h.act { gm -> gm.skipTutorial() } }
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) { Txt("Öğreticiyi Atla", 13.sp, Color.White, FontWeight.SemiBold) }
        if (target != null) {
            val wDp = 210.dp
            val wPx = with(dens) { wDp.toPx() }
            val cx = target.center.x - origin.x
            val x = (cx - wPx / 2).coerceIn(8f, maxOf(8f, screenW - wPx - 8f))
            val y = target.bottom - origin.y + with(dens) { 6.dp.toPx() }
            val shift = cx - (x + wPx / 2)
            Column(
                Modifier.offset { IntOffset(x.toInt(), y.toInt()) }.width(wDp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Ic("handup", 36.dp, Modifier.offset { IntOffset(shift.toInt(), 0) }.graphicsLayer { translationY = bounce.value * 14f })
                Box(
                    Modifier.shadow(6.dp, RoundedCornerShape(12.dp)).clip(RoundedCornerShape(12.dp)).background(Color.White)
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) { Txt(msg, 16.sp, Color(0xFFE65100), FontWeight.SemiBold) }
            }
        }
        if (step == 6) {
            val t0 = g.farm[0]
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(
                    Modifier.clip(RoundedCornerShape(16.dp)).background(Color.White).padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Ic("hourglass", 40.dp)
                    Txt("Çilekler büyüyor...", 18.sp, Brown, FontWeight.SemiBold, Modifier.padding(top = 8.dp))
                    Txt(((t0.readyAt - g.now).coerceAtLeast(0) / 1000 + 1).toString() + " sn", 15.sp, Grey)
                }
            }
        }
    }
}

@Composable
fun BottomNav(h: Holder, tab: Int, onTab: (Int) -> Unit) {
    h.track()
    val g = h.game
    val tabs = listOf("Çiftlik" to "farm", "Üretim" to "factory", "Beceri" to "flower", "Sipariş" to "scroll", "Tüccar" to "merchant", "Ayarlar" to "gear")
    val prodDot = Defs.BUILDINGS.any { b ->
        val p = g.prods[b.id]
        (p != null && p.storage > 0) || (p == null && g.buildLock(b) == null && g.money >= b.cost)
    }
    val skillDot = Defs.SKILLS.any { s ->
        val l = g.sk(s.id)
        l < s.maxLevel && g.money >= g.skillCost(s, l) && g.xp >= g.skillXp(s, l)
    }
    val orderDot = g.orders.any { o -> g.inv(o.type) >= o.amount }
    val merchDot = g.merchantState == "here" && g.merchantItems.isNotEmpty()
    val dots = booleanArrayOf(false, prodDot, skillDot, orderDot, merchDot, false)
    Row(Modifier.fillMaxWidth().shadow(8.dp).background(Color.White).padding(vertical = 6.dp)) {
        tabs.forEachIndexed { i, pair ->
            Column(Modifier.weight(1f).clickable { onTab(i) }, horizontalAlignment = Alignment.CenterHorizontally) {
                Box {
                    Ic(pair.second, 26.dp)
                    if (dots[i]) Box(Modifier.size(13.dp).align(Alignment.TopEnd).clip(CircleShape).background(Color.White).padding(2.dp).clip(CircleShape).background(Red))
                }
                Txt(pair.first, 11.sp, if (tab == i) Green else Grey, if (tab == i) FontWeight.SemiBold else FontWeight.Medium)
            }
        }
    }
}

@Composable
fun EndScreen(h: Holder, onClose: () -> Unit) {
    val g = h.game
    var lv = 0
    for (p in g.prods.values) lv += p.level
    val ms = System.currentTimeMillis() - g.startedAt
    val hours = ms / 3600000
    val mins = (ms / 60000) % 60
    var confirm by remember { mutableStateOf(false) }
    Dialog(onDismissRequest = { g.endShown = true; onClose() }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(
            Modifier.fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFFFFD54F), Color(0xFFFF8A65), Color(0xFF8E24AA))))
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Color(0xF2FFFFFF)).padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(painterResource(R.drawable.logo), contentDescription = null, modifier = Modifier.size(150.dp))
                Txt("EFSANE ÇİFTÇİ", 22.sp, Color(0xFFD84315), FontWeight.SemiBold)
                Txt("Tüm tesisler zirvede. Krallığın tamamlandı!", 14.sp, Grey, align = TextAlign.Center, modifier = Modifier.padding(vertical = 8.dp))
                val rows = listOf(
                    "Oynama süresi" to (if (hours > 0) "$hours sa $mins dk" else "$mins dk"),
                    "Toplam hasat" to fmt(g.harvestCount),
                    "Arazi" to g.totalCells().toString(),
                    "Tesis seviyeleri toplamı" to lv.toString(),
                    "Tamamlanan görev" to g.questIndex.toString(),
                    "Kasa" to fmt(g.money),
                    "Tecrübe" to fmt(g.xp)
                )
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFFFAF6F0)).padding(horizontal = 14.dp, vertical = 6.dp)) {
                    for (r in rows) {
                        Row(Modifier.fillMaxWidth().padding(vertical = 5.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Txt(r.first, 14.sp, Grey)
                            Txt(r.second, 14.sp, Brown, FontWeight.SemiBold)
                        }
                    }
                }
                Btn(onClick = { g.endShown = true; onClose() }, modifier = Modifier.fillMaxWidth().padding(top = 14.dp)) { BtnText("Krallığa Devam Et", 16.sp) }
                Btn(onClick = { confirm = true }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp), color = Grey) { BtnText("Yeni Oyuna Başla", 14.sp) }
            }
        }
    }
    if (confirm) {
        AlertDialog(
            onDismissRequest = { confirm = false },
            title = { Txt("Yeni oyun?", 20.sp, Brown, FontWeight.SemiBold) },
            text = { Txt("Tüm ilerlemen silinecek. Bu işlem geri alınamaz.", 14.sp) },
            confirmButton = { Btn(onClick = { confirm = false; onClose(); h.reset() }, color = Red) { BtnText("Sil ve Başla") } },
            dismissButton = { TextButton(onClick = { confirm = false }) { Txt("Vazgeç", 14.sp, Grey) } }
        )
    }
}
