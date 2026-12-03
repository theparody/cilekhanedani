package tr.com.febihub.cilek

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.State
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize

// ============================================================ CIFTLIK

@Composable
fun FarmHeader(h: Holder) {
    h.track()
    val g = h.game
    Column(Modifier.padding(bottom = 8.dp)) {
        Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Row(
                Modifier.clip(RoundedCornerShape(50)).background(Color.White).border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Ic("tool", 20.dp)
                Spacer(Modifier.width(4.dp))
                Txt(g.inv("tool").toString(), 15.sp, Brown, FontWeight.SemiBold)
            }
            Row(Modifier.weight(1f), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                Ic("farm", 26.dp)
                Spacer(Modifier.width(8.dp))
                Txt("Çiftlik Alanı", 22.sp, Brown, FontWeight.SemiBold)
            }
            Box(Modifier.clip(RoundedCornerShape(12.dp)).background(Color(0xFFE0E0E0)).padding(horizontal = 10.dp, vertical = 4.dp)) {
                Txt(g.totalCells().toString() + "/" + g.landRights, 13.sp, Color(0xFF555555))
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            val landOk = g.totalCells() < g.landRights
            Btn(onClick = { h.act { gm -> gm.buyLand() } }, modifier = Modifier.weight(1f), enabled = landOk && g.money >= g.landCost()) {
                BtnText("+ Arazi", 13.sp)
                if (landOk) Price(fmtShort(g.landCost()), "coin", Color.Unspecified, 13.sp) else BtnText("Limit", 12.sp)
            }
            val unitSeed = g.seedCost(1)
            Btn(
                onClick = { h.act { gm -> gm.buySeed() } },
                modifier = Modifier.weight(1f),
                enabled = g.money >= unitSeed,
                hold = { h.actB { gm -> gm.buySeed() } }
            ) {
                BtnText("+ Tohum", 13.sp)
                Price(fmtShort(unitSeed.toLong() * maxOf(1, g.buyAmount(unitSeed))), "coin", Color.Unspecified, 13.sp)
            }
            Btn(
                onClick = { h.act { gm -> gm.buyTool() } },
                modifier = Modifier.weight(1f),
                enabled = g.money >= Game.TOOL_COST,
                hold = { h.actB { gm -> gm.buyTool() } }
            ) {
                BtnText("+ Alet", 13.sp)
                Price(fmtShort(Game.TOOL_COST.toLong() * maxOf(1, g.buyAmount(Game.TOOL_COST))), "coin", Color.Unspecified, 13.sp)
            }
            if (g.sk("quick_buy") > 0) {
                Btn(onClick = {
                    h.act { gm -> gm.buyMode = when (gm.buyMode) { 1 -> 5; 5 -> 10; 10 -> 100; else -> 1 } }
                }, modifier = Modifier.width(50.dp), color = Color(0xFF333333)) {
                    BtnText(g.buyMode.toString() + "x", 13.sp)
                }
            }
        }
        if (g.sk("plant_all") > 0 || g.sk("harvest_all") > 0 || g.sk("clean_all") > 0) {
            Row(Modifier.padding(top = 6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (g.sk("plant_all") > 0) Btn(onClick = { h.act { gm -> gm.plantAll() } }, modifier = Modifier.weight(1f), color = Blue) { BtnText("Toplu Ekim", 12.sp) }
                if (g.sk("harvest_all") > 0) Btn(onClick = { h.act { gm -> gm.harvestAll() } }, modifier = Modifier.weight(1f), color = Blue) { BtnText("Toplu Hasat", 12.sp) }
                if (g.sk("clean_all") > 0) Btn(onClick = { h.act { gm -> gm.cleanAll() } }, modifier = Modifier.weight(1f), color = Blue) { BtnText("Toplu Temizlik", 12.sp) }
            }
        }
    }
}

@Composable
fun TileView(h: Holder, i: Int, pulse: State<Float>, onBounds: (Rect) -> Unit, onTap: () -> Unit) {
    h.track()
    val g = h.game
    if (i >= g.farm.size) return
    val t = g.farm[i]
    val bg = when (t.state) {
        1 -> Color(0xFF5D4037)
        3 -> Color(0xFF8D6E63)
        4 -> Color(0xFFA1887F)
        5 -> Color(0xFF00BCD4)
        else -> Color(0xFFEFEBE9)
    }
    Box(
        Modifier.aspectRatio(1f).clip(RoundedCornerShape(8.dp)).background(bg)
            .onGloballyPositioned { onBounds(Rect(it.positionInWindow(), it.size.toSize())) }
            .clickable { onTap() },
        contentAlignment = Alignment.Center
    ) {
        when (t.state) {
            1 -> Ic(t.hazard ?: "weed", 34.dp)
            3 -> Ic("seed", 30.dp)
            4 -> Ic("strawberry", 34.dp, Modifier.graphicsLayer { val sc = 1f + 0.12f * pulse.value; scaleX = sc; scaleY = sc })
            5 -> Txt(((t.cleanEnd - g.now).coerceAtLeast(0) / 1000 + 1).toString() + " sn", 12.sp, Color.White, FontWeight.SemiBold)
        }
        if (t.state == 4) Box(Modifier.matchParentSize().graphicsLayer { alpha = 0.22f * pulse.value }.background(Color.White))
        if (t.state == 3) {
            val total = g.growTime().toFloat()
            Bar(1f - ((t.readyAt - g.now).coerceAtLeast(0) / total), Green, Modifier.align(Alignment.BottomCenter).padding(5.dp), 4.dp)
        }
        val f = h.fx[i]
        if (f != null) Txt(f.first, 11.sp, Color(0xFFD32F2F), FontWeight.SemiBold, Modifier.align(Alignment.TopCenter), TextAlign.Center)
    }
}

@Composable
fun FarmScreen(h: Holder) {
    h.track()
    val g = h.game
    val bounds = remember { HashMap<Int, Rect>() }
    var origin by remember { mutableStateOf(Offset.Zero) }
    val seen = remember { HashSet<Int>() }
    var lastDrag by remember { mutableLongStateOf(0L) }

    fun hit(local: Offset) {
        val p = origin + local
        for ((idx, r) in bounds) {
            if (r.contains(p)) {
                if (seen.add(idx)) h.act { gm -> gm.tapTile(idx) }
                break
            }
        }
    }

    val pulse = rememberInfiniteTransition(label = "pulse").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(750, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "p"
    )
    val n = g.farm.size
    val rows = (n + 4) / 5
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(10.dp)) {
        FarmHeader(h)
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Color(0xFFBCAAA4)).padding(6.dp)
                .onGloballyPositioned { origin = it.positionInWindow() }
                .pointerInput(Unit) {
                    // Basili tutup kaydirarak ekim / temizlik / hasat
                    detectDragGesturesAfterLongPress(
                        onDragStart = { off -> seen.clear(); hit(off) },
                        onDrag = { change, _ -> change.consume(); hit(change.position) },
                        onDragEnd = { lastDrag = System.currentTimeMillis() },
                        onDragCancel = { lastDrag = System.currentTimeMillis() }
                    )
                },
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            for (r in 0 until rows) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    for (c in 0 until 5) {
                        val i = r * 5 + c
                        Box(Modifier.weight(1f)) {
                            if (i < n) {
                                TileView(
                                    h, i, pulse,
                                    onBounds = { rect -> bounds[i] = rect; if (i == 0) h.targets["tile0"] = rect },
                                    onTap = { if (System.currentTimeMillis() - lastDrag > 350) h.act { gm -> gm.tapTile(i) } }
                                )
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

// ============================================================ URETIM

fun buildIcon(b: Defs.Building): String = if (b.id == "jam_factory") "factory" else itemIcon(b.product)

@Composable
fun IngredientChip(id: String, need: Long, have: Long) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Ic(itemIcon(id), 18.dp)
        Spacer(Modifier.width(3.dp))
        Txt(need.toString(), 13.sp, if (have >= need) Brown else Red, FontWeight.SemiBold)
    }
}

@Composable
fun BuildingCard(h: Holder, b: Defs.Building) {
    h.track()
    val g = h.game
    val p = g.prods[b.id]
    CardBox(pad = 0.dp) {
        Box {
        Column {
        Row(
            Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(Color(0xFFFAFAFA), Color.White))).padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Ic(buildIcon(b), 28.dp)
            Spacer(Modifier.width(8.dp))
            Txt(b.name, 17.sp, Color(0xFF333333), FontWeight.SemiBold, Modifier.weight(1f))
            if (p != null) Badge("Sv. " + p.level, Color(0xFF333333))
            else Row(verticalAlignment = Alignment.CenterVertically) {
                Txt("Min: " + b.xp, 12.sp, Color(0xFF666666))
                Ic("star", 14.dp)
            }
        }
        Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFEEEEEE)))
        Column(Modifier.padding(15.dp)) {
        if (p == null) {
            val lock = g.buildLock(b)
            Txt(b.desc, 13.sp, Grey, FontWeight.Normal, Modifier.padding(top = 6.dp))
            Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                for (i in b.recipeKeys.indices) IngredientChip(b.recipeKeys[i], g.baseAmt(b, i).toLong(), g.inv(b.recipeKeys[i]))
                Txt("→ " + b.output, 13.sp, Grey)
                Ic(itemIcon(b.product), 18.dp)
            }
            val bi = b.buildItem
            val haveBi = if (bi != null) g.inv(bi) else 0L
            val hasBi = bi == null || haveBi >= b.buildAmt
            if (bi != null) {
                Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Txt("İlk inşa için gereken:", 13.sp, Grey)
                    IngredientChip(bi, b.buildAmt.toLong(), haveBi)
                    Txt("(stok: " + fmtShort(haveBi) + ")", 12.sp, Grey)
                }
            }
            if (lock != null) {
                Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Ic("lock", 18.dp)
                    Spacer(Modifier.width(6.dp))
                    Txt(lock, 13.sp, Red)
                }
            }
            Btn(
                onClick = { h.act { gm -> gm.build(b.id) } },
                modifier = Modifier.padding(top = 8.dp).fillMaxWidth(),
                enabled = lock == null && g.money >= b.cost && hasBi
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BtnText("İnşa Et  ")
                    Price(fmtShort(b.cost.toLong()), "coin", Color.Unspecified)
                }
            }
        } else {
            // depo
            Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Txt("Depo: " + p.storage + " / " + p.maxStorage, 14.sp, Brown, FontWeight.SemiBold, Modifier.weight(1f))
                Btn(onClick = { h.act { gm -> gm.collect(b.id) } }, enabled = p.storage > 0, color = Blue) { BtnText("Tedarik Et", 13.sp) }
            }
            // tarif
            Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                for (i in b.recipeKeys.indices) IngredientChip(b.recipeKeys[i], g.recipeCost(b, i).toLong(), g.inv(b.recipeKeys[i]))
                Txt("→ " + b.output, 13.sp, Grey)
                Ic(itemIcon(b.product), 18.dp)
            }
            // uret butonu / ilerleme
            if (p.upgrading) {
                Spacer(Modifier.height(70.dp))
            } else if (p.produceEnd > 0) {
                val left = p.produceEnd - g.now
                Txt("Üretiliyor... " + fmtTime(left), 14.sp, Green, FontWeight.SemiBold, Modifier.padding(top = 10.dp))
                Bar(1f - left.toFloat() / maxOf(1L, (b.baseTime)).toFloat(), Green, Modifier.padding(top = 4.dp))
            } else {
                var can = p.storage < p.maxStorage || p.autoCollect
                for (i in b.recipeKeys.indices) if (g.inv(b.recipeKeys[i]) < g.recipeCost(b, i)) can = false
                Btn(
                    onClick = { h.act { gm -> gm.startProduction(b.id, false) } },
                    modifier = Modifier.padding(top = 10.dp).fillMaxWidth(),
                    enabled = can
                ) { BtnText("ÜRET", 16.sp) }
            }
            // otomasyon
            if (p.level >= 10) {
                Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = p.auto, onCheckedChange = { h.act { gm -> gm.toggleAuto(b.id) } })
                    Spacer(Modifier.width(8.dp))
                    Txt("Oto Üretim", 13.sp)
                }
            }
            if (p.level >= 5) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = p.autoCollect, onCheckedChange = { h.act { gm -> gm.toggleAutoCollect(b.id) } })
                    Spacer(Modifier.width(8.dp))
                    Txt("Oto Tedarik", 13.sp)
                }
            }
            // yukseltme
            if (!p.upgrading) {
                Spacer(Modifier.height(10.dp))
                if (p.level < 10) {
                    val um = g.upMoney(b, p)
                    val ia = g.upItemAmt(b, p)
                    val ra = g.upRawAmt(b, p)
                    val afford = g.money >= um && g.inv(b.upItem) >= ia && g.inv(b.upRaw) >= ra
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Txt("Yükseltme:", 13.sp, Grey)
                        Price(fmtShort(um), "coin", if (g.money >= um) Brown else Red, 13.sp)
                        IngredientChip(b.upItem, ia, g.inv(b.upItem))
                        IngredientChip(b.upRaw, ra, g.inv(b.upRaw))
                    }
                    Btn(
                        onClick = { h.act { gm -> gm.startUpgrade(b.id, "level") } },
                        modifier = Modifier.padding(top = 6.dp).fillMaxWidth(),
                        enabled = afford && p.produceEnd == 0L,
                        color = Orange
                    ) { BtnText("YÜKSELT  (" + fmtTime(g.upgradeTime(b.id, p.level)) + ")", 14.sp) }
                } else {
                    Txt("Maksimum seviye", 13.sp, Green, FontWeight.SemiBold)
                }
                if (p.maxStorage < 50 && !p.autoCollect) {
                    val sc = g.storageCost(p)
                    Btn(
                        onClick = { h.act { gm -> gm.startUpgrade(b.id, "storage") } },
                        modifier = Modifier.padding(top = 6.dp).fillMaxWidth(),
                        enabled = g.money >= sc && p.produceEnd == 0L,
                        color = Color(0xFF8D6E63)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            BtnText("Depo Büyüt (+5)  ", 13.sp)
                            Price(fmtShort(sc), "coin", Color.Unspecified, 13.sp)
                        }
                    }
                }
            }
        }
        }
        }
        if (p != null && p.upgrading) {
            val left = p.upgradeEnd - g.now
            Column(
                Modifier.matchParentSize().background(Color(0xD9FFFFFF)).pointerInput(Unit) { detectTapGestures { } },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Ic("construct", 34.dp)
                Txt("Tadilat Sürüyor...", 17.sp, Color(0xFF333333), FontWeight.SemiBold, Modifier.padding(top = 4.dp))
                Bar(1f - left.toFloat() / maxOf(1L, p.upgradeTotal).toFloat(), Green, Modifier.fillMaxWidth(0.8f).padding(top = 10.dp), 10.dp)
                Txt(fmtTime(left), 15.sp, Color(0xFF333333), FontWeight.SemiBold, Modifier.padding(top = 6.dp))
            }
        }
        }
    }
}

@Composable
fun ProductionScreen(h: Holder) {
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { Title("factory", "Üretim Tesisleri") }
        items(Defs.BUILDINGS.size) { i -> BuildingCard(h, Defs.BUILDINGS[i]) }
    }
}

// ============================================================ BECERILER

fun skillText(s: Defs.Skill, lvl: Int): AnnotatedString = buildAnnotatedString {
    val vals = s.vals
    val idx = s.desc.indexOf("{v}")
    if (vals == null || idx < 0) {
        append(s.desc)
        return@buildAnnotatedString
    }
    append(s.desc.substring(0, idx))
    for (i in vals.indices) {
        if (i > 0) append(" / ")
        if (i + 1 == lvl) withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Blue)) { append(vals[i]) } else append(vals[i])
    }
    append(s.desc.substring(idx + 3))
}

@Composable
fun SkillCard(h: Holder, s: Defs.Skill) {
    h.track()
    val g = h.game
    val l = g.sk(s.id)
    val max = l >= s.maxLevel
    val cost = g.skillCost(s, l)
    val xpNeed = g.skillXp(s, l)
    CardBox {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Txt(s.name, 16.sp, Brown, FontWeight.SemiBold)
                    Spacer(Modifier.width(6.dp))
                    Badge("Lv." + l + "/" + s.maxLevel)
                }
                Text(
                    text = skillText(s, l), color = Grey, fontSize = 12.sp, fontFamily = Fredoka,
                    modifier = Modifier.padding(top = 2.dp, end = 8.dp)
                )
            }
            if (max) {
                Badge("Maksimum", Green)
            } else {
                Btn(
                    onClick = { h.act { gm -> gm.buySkill(s.id) } },
                    enabled = g.money >= cost && g.xp >= xpNeed,
                    color = Orange
                ) {
                    Price(fmtShort(cost), "coin", Color.Unspecified, 13.sp)
                    Price(fmtShort(xpNeed), "star", Color.Unspecified, 13.sp)
                }
            }
        }
    }
}

@Composable
fun SkillsScreen(h: Holder) {
    val rows = remember {
        val out = ArrayList<Any>()
        for (cat in listOf("Çiftlik", "Üretim", "Ticaret", "Gelişim")) {
            out.add(cat)
            for (s in Defs.SKILLS.filter { it.cat == cat }.sortedBy { it.baseXP }) out.add(s)
        }
        out
    }
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item { Title("flower", "Beceriler") }
        items(rows.size) { i ->
            val r = rows[i]
            if (r is String) Txt(r.uppercase(), 13.sp, Brown, FontWeight.SemiBold, Modifier.padding(start = 4.dp, top = 10.dp))
            else if (r is Defs.Skill) SkillCard(h, r)
        }
    }
}

// ============================================================ SIPARISLER

@Composable
fun OrderCard(h: Holder, i: Int) {
    h.track()
    val g = h.game
    if (i >= g.orders.size) return
    val o = g.orders[i]
    val have = g.inv(o.type)
    val ready = have >= o.amount
    CardBox {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Ic(itemIcon(o.type), 34.dp)
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Txt(Defs.itemName(o.type) + " x" + o.amount, 16.sp, Brown, FontWeight.SemiBold)
                Txt("Stokta: " + have, 12.sp, if (ready) Green else Red)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Price(fmtShort(o.reward), "coin", when (o.deal) { "bad" -> Red; "good" -> Color(0xFF2E7D32); else -> Orange }, 14.sp)
                    Price(fmtShort(o.xp), "star", Purple, 14.sp)
                }
            }
            Btn(onClick = { h.act { gm -> gm.deliverOrder(i) } }, enabled = ready) { BtnText("Teslim Et", 13.sp) }
        }
    }
}

@Composable
fun OrdersHeader(h: Holder) {
    h.track()
    val g = h.game
    Row(Modifier.fillMaxWidth().padding(bottom = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Ic("scroll", 26.dp)
                Spacer(Modifier.width(8.dp))
                Txt("Siparişler", 22.sp, Brown, FontWeight.SemiBold)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Ic("hourglass", 16.dp)
                Spacer(Modifier.width(4.dp))
                Txt("Yenilenme: " + fmtTime(g.orderRefreshAt - g.now), 13.sp, Grey)
            }
        }
        if (g.refreshesLeft > 0) {
            Btn(onClick = { h.act { gm -> gm.forceRefreshOrders() } }, color = Blue) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Ic("refresh", 16.dp)
                    Spacer(Modifier.width(4.dp))
                    BtnText("Yenile (" + g.refreshesLeft + ")", 13.sp)
                }
            }
        }
    }
}

@Composable
fun OrdersScreen(h: Holder) {
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        h.track()
        item { OrdersHeader(h) }
        items(h.game.orders.size) { i -> OrderCard(h, i) }
    }
}

// ============================================================ TUCCAR

@Composable
fun MerchantScreen(h: Holder) {
    h.track()
    val g = h.game
    var qty by remember { mutableIntStateOf(1) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Title("merchant", "Gezgin Tüccar")
        if (!g.merchantUnlocked()) {
            CardBox {
                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Ic("lock", 56.dp)
                    Txt("Tüccar seninle görüşmek istemiyor", 16.sp, Brown, FontWeight.SemiBold, Modifier.padding(top = 8.dp), TextAlign.Center)
                    Txt("Gereken: Kalfa rütbesi ve Tarihi Çilekli Süt tesisi", 13.sp, Grey, align = TextAlign.Center)
                    Txt("Şu an rütben: " + Defs.RANKS[g.rank].name, 13.sp, Grey)
                }
            }
            return@Column
        }
        val here = g.merchantState == "here"
        CardBox {
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Ic("merchant", 72.dp)
                Txt(if (here) "Tüccar burada!" else "Tüccar uzun bir yolculukta...", 17.sp, Brown, FontWeight.SemiBold, Modifier.padding(top = 6.dp))
                Box(Modifier.padding(top = 6.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFFFF3E0)).padding(horizontal = 14.dp, vertical = 4.dp)) {
                    Txt(fmtTime(g.nextMerchantTime - g.now), 24.sp, Color(0xFFE65100), FontWeight.SemiBold)
                }
                if (!here) {
                    if (g.sk("merchant_call") > 0) {
                        val c = g.callMerchantCost()
                        Btn(
                            onClick = { h.act { gm -> gm.callMerchant() } },
                            modifier = Modifier.padding(top = 10.dp),
                            enabled = g.money >= c && g.nextMerchantTime - g.now > 15000,
                            color = Orange
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                BtnText("Tüccarı Çağır  ")
                                Price(fmtShort(c), "coin", Color.Unspecified)
                            }
                        }
                    } else {
                        Txt("Beceriler sekmesindeki Tüccar Çağrısı ile tüccarı hemen çağırabilirsin.", 12.sp, Grey, FontWeight.Normal, Modifier.padding(top = 8.dp), TextAlign.Center)
                    }
                }
            }
        }
        if (here && g.merchantItems.isNotEmpty()) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                for (q in listOf(1, 5, 10, 100)) {
                    Btn(
                        onClick = { qty = q },
                        modifier = Modifier.weight(1f),
                        color = if (qty == q) Green else Color(0xFFBDBDBD)
                    ) { BtnText(q.toString() + "x", 14.sp) }
                }
            }
            for (m in g.merchantItems) {
                val q = qty
                val total = m.price.toLong() * q
                CardBox {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Ic(itemIcon(m.id), 36.dp)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Txt(Defs.itemName(m.id), 16.sp, Brown, FontWeight.SemiBold)
                            Txt("Stokta: " + g.inv(m.id), 12.sp, Grey)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Price(m.price.toString(), "coin", Orange, 13.sp)
                                Txt(" / adet", 12.sp, Grey)
                            }
                        }
                        Btn(
                            onClick = { h.act { gm -> gm.buyMerch(m.id, q) } },
                            enabled = g.money >= total,
                            hold = { h.actB { gm -> gm.buyMerch(m.id, q) } }
                        ) {
                            BtnText("Al x" + q, 13.sp)
                            Price(fmtShort(total), "coin", Color.Unspecified, 12.sp)
                        }
                    }
                }
            }
        } else if (here) {
            Txt("Şu an işine yarayacak bir malı yok. Yeni tesis kurunca burada görünecek.", 14.sp, Grey, FontWeight.Normal, Modifier.fillMaxWidth().padding(20.dp), TextAlign.Center)
        }
    }
}

// ============================================================ AYARLAR

@Composable
fun SettingsScreen(h: Holder, onEnd: () -> Unit) {
    h.track()
    val g = h.game
    var confirm by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Title("gear", "Ayarlar")
        CardBox {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Ic("sound", 22.dp)
                Spacer(Modifier.width(8.dp))
                Txt("Sistem Sesi", 15.sp, Brown, FontWeight.SemiBold, Modifier.weight(1f))
                Txt("%" + g.sfxVol, 14.sp, Grey)
            }
            Slider(
                value = g.sfxVol.toFloat(),
                onValueChange = { v -> g.sfxVol = v.toInt(); h.sync() },
                onValueChangeFinished = { g.sfx.add("coin"); h.sync() },
                valueRange = 0f..100f
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Ic("vibrate", 22.dp)
                Spacer(Modifier.width(8.dp))
                Txt("Titreşim", 15.sp, Brown, FontWeight.SemiBold, Modifier.weight(1f))
                Switch(
                    checked = g.haptic && Haptic.supported(),
                    onCheckedChange = { v -> g.haptic = v; if (v) Haptic.fire("high"); h.sync() },
                    enabled = Haptic.supported()
                )
            }
            if (!Haptic.supported()) Txt("Bu cihaz titreşimi desteklemiyor.", 12.sp, Grey)
        }
        val ctx = LocalContext.current
        CardBox {
            Txt("Kayıt", 15.sp, Brown, FontWeight.SemiBold)
            Txt("Uygulamayı silmeden ya da telefon değiştirmeden önce kaydını kopyalayıp bir not uygulamasına yapıştır. Yeni kurulumda Yapıştır ile geri yükleyebilirsin.", 12.sp, Grey, FontWeight.Normal, Modifier.padding(top = 4.dp, bottom = 8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Btn(
                    onClick = {
                        val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        cm.setPrimaryClip(ClipData.newPlainText("cilek-kayit", h.exportSave()))
                        g.msgs.add("Kayıt panoya kopyalandı.")
                        h.sync()
                    },
                    modifier = Modifier.weight(1f)
                ) { BtnText("Kaydı Kopyala", 13.sp) }
                Btn(
                    onClick = {
                        val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val txt = cm.primaryClip?.getItemAt(0)?.text?.toString() ?: ""
                        if (!h.importSave(txt)) {
                            g.msgs.add("Panoda geçerli bir kayıt yok.")
                            h.sync()
                        }
                    },
                    modifier = Modifier.weight(1f),
                    color = Orange
                ) { BtnText("Kaydı Yapıştır", 13.sp) }
            }
        }
        if (g.rank >= 5) {
            Btn(onClick = onEnd, modifier = Modifier.fillMaxWidth(), color = Orange) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Ic("trophy", 20.dp)
                    Spacer(Modifier.width(6.dp))
                    BtnText("Zafer Ekranı")
                }
            }
        }
        CardBox {
            Txt("Çilek Hanedanı", 16.sp, Brown, FontWeight.SemiBold)
            Txt("Sürüm 2.0.0 (yerel Android)", 12.sp, Grey)
            Txt("© 2025 febihub.com.tr", 12.sp, Grey, FontWeight.Normal, Modifier.padding(top = 6.dp))
        }
        Btn(onClick = { confirm = true }, modifier = Modifier.fillMaxWidth(), color = Red) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(26.dp).clip(RoundedCornerShape(7.dp)).background(Color.White), contentAlignment = Alignment.Center) { Ic("trash", 18.dp) }
                Spacer(Modifier.width(6.dp))
                BtnText("Oyunu Sıfırla")
            }
        }
    }
    if (confirm) {
        AlertDialog(
            onDismissRequest = { confirm = false },
            title = { Txt("Oyunu sıfırla?", 20.sp, Brown, FontWeight.SemiBold) },
            text = { Txt("Tüm ilerlemen silinecek. Bu işlem geri alınamaz.", 14.sp) },
            confirmButton = { Btn(onClick = { confirm = false; h.reset() }, color = Red) { BtnText("Sil") } },
            dismissButton = { TextButton(onClick = { confirm = false }) { Txt("Vazgeç", 14.sp, Grey) } }
        )
    }
}
