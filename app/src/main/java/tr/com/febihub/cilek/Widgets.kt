package tr.com.febihub.cilek

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

val Cream = Color(0xFFEEF5E5)
val Brown = Color(0xFF5D4037)
val Green = Color(0xFF4CAF50)
val Orange = Color(0xFFFF9800)
val Blue = Color(0xFF2196F3)
val Red = Color(0xFFE53935)
val Purple = Color(0xFF673AB7)
val Grey = Color(0xFF8A8A8A)

/** Dugme icindeki yazi/fiyat rengi (etkin: beyaz, pasif: gri). */
val LocalTxtColor = compositionLocalOf { Brown }

fun darken(c: Color, f: Float = 0.78f): Color = Color(c.red * f, c.green * f, c.blue * f, c.alpha)

val Fredoka = FontFamily(
    Font(R.font.fredoka_regular, FontWeight.Normal),
    Font(R.font.fredoka_medium, FontWeight.Medium),
    Font(R.font.fredoka_semibold, FontWeight.SemiBold)
)

fun fmt(n: Long): String = String.format(Locale("tr", "TR"), "%,d", n)

fun fmtShort(n: Long): String = when {
    n >= 1_000_000 -> String.format(Locale("tr", "TR"), "%.1fM", n / 1_000_000.0).replace(",0M", "M")
    n >= 10_000 -> String.format(Locale("tr", "TR"), "%.1fK", n / 1000.0).replace(",0K", "K")
    else -> n.toString()
}

fun fmtTime(ms: Long): String {
    val s = (ms / 1000).coerceAtLeast(0)
    return "${s / 60}:${(s % 60).toString().padStart(2, '0')}"
}

fun itemIcon(id: String): String = when (id) {
    "strawberry_milk" -> "milkshake"
    else -> id
}

@Composable
fun Ic(name: String, size: Dp = 20.dp, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    val px = with(LocalDensity.current) { size.roundToPx() }
    val bmp = remember(name, px) { SvgIcons.get(ctx, name, px) }
    Image(bitmap = bmp, contentDescription = null, modifier = modifier.size(size))
}

@Composable
fun Txt(
    text: String,
    size: TextUnit = 14.sp,
    color: Color = Brown,
    weight: FontWeight = FontWeight.Medium,
    modifier: Modifier = Modifier,
    align: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE
) {
    Text(
        text = text, modifier = modifier, color = color, fontSize = size, fontWeight = weight,
        fontFamily = Fredoka, textAlign = align, maxLines = maxLines
    )
}

/** Sayi + ikon (ornegin fiyat). Renk verilmezse bulundugu dugmenin yazi rengini kullanir. */
@Composable
fun Price(amount: String, icon: String = "coin", color: Color = Color.Unspecified, size: TextUnit = 14.sp) {
    val c = if (color == Color.Unspecified) LocalTxtColor.current else color
    Row(verticalAlignment = Alignment.CenterVertically) {
        Txt(amount, size, c, FontWeight.SemiBold)
        Ic(icon, 16.dp, Modifier.padding(start = 2.dp))
    }
}

@Composable
fun Bar(progress: Float, color: Color = Green, modifier: Modifier = Modifier, height: Dp = 8.dp) {
    val p = progress.coerceIn(0f, 1f)
    Box(modifier.fillMaxWidth().height(height).clip(RoundedCornerShape(50)).background(Color(0x22000000))) {
        Box(Modifier.fillMaxHeight().fillMaxWidth(p).background(color))
    }
}

@Composable
fun CardBox(modifier: Modifier = Modifier, pad: Dp = 12.dp, content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        modifier.fillMaxWidth().shadow(3.dp, shape).clip(shape).background(Color.White)
            .border(1.dp, Color(0xFFF0F0F0), shape).padding(pad),
        content = content
    )
}

fun Modifier.holdRepeat(tick: () -> Boolean, onTap: () -> Unit): Modifier = this.pointerInput(Unit) {
    detectTapGestures(
        onPress = {
            coroutineScope {
                val job = launch {
                    delay(400)
                    var n = 0
                    while (tick()) {
                        n++
                        delay(maxOf(60L, 150L - n * 6L))
                    }
                }
                tryAwaitRelease()
                job.cancel()
            }
        },
        onLongPress = { },
        onTap = { onTap() }
    )
}

/** Web surumundeki gibi alt kenari golgeli ("3D") dugme. Pasifken acik gri. */
@Composable
fun Btn(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    color: Color = Green,
    hold: (() -> Boolean)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    val face = if (enabled) color else Color(0xFFE0E0E0)
    val edge = if (enabled) darken(color) else Color(0xFFCFCFCF)
    val base = modifier
        .padding(bottom = 3.dp)
        .drawBehind {
            drawRoundRect(
                color = edge,
                topLeft = Offset(0f, 3.dp.toPx()),
                size = size,
                cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
            )
        }
        .clip(shape)
        .background(face)
    val m = when {
        !enabled -> base
        hold != null -> base.holdRepeat(hold, onClick)
        else -> base.clickable(onClick = onClick)
    }
    Column(
        m.padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CompositionLocalProvider(LocalTxtColor provides (if (enabled) Color.White else Color(0xFF9E9E9E))) {
            content()
        }
    }
}

@Composable
fun BtnText(text: String, size: TextUnit = 14.sp) {
    Txt(text, size, LocalTxtColor.current, FontWeight.SemiBold, align = TextAlign.Center)
}

@Composable
fun Title(icon: String, text: String, modifier: Modifier = Modifier) {
    Row(
        modifier.fillMaxWidth().padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Ic(icon, 26.dp)
        Spacer(Modifier.width(8.dp))
        Txt(text, 22.sp, Brown, FontWeight.SemiBold)
    }
}

@Composable
fun Badge(text: String, color: Color = Blue) {
    Box(Modifier.clip(RoundedCornerShape(50)).background(color).padding(horizontal = 8.dp, vertical = 2.dp)) {
        Txt(text, 12.sp, Color.White, FontWeight.SemiBold)
    }
}
