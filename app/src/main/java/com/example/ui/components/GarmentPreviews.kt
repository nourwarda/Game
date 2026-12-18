package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.BagAccessory
import com.example.model.BottomStyle
import com.example.model.DressStyle
import com.example.model.HairStyle
import com.example.model.HeadAccessory
import com.example.model.JewelryAccessory
import com.example.model.ShoeStyle
import com.example.model.TopStyle
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun DressMiniPreview(dress: DressStyle, size: Dp = 44.dp) {
    val outline = Color(0xFF5A3348)
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        if (dress == DressStyle.NONE) {
            // Mix & match hanger icon
            drawArc(outline, 180f, 180f, false, Offset(w * 0.36f, h * 0.14f), Size(w * 0.28f, h * 0.24f), style = Stroke(2.4.dp.toPx()))
            val p = Path().apply {
                moveTo(w * 0.5f, h * 0.34f)
                lineTo(w * 0.16f, h * 0.72f)
                lineTo(w * 0.84f, h * 0.72f)
                close()
            }
            drawPath(p, color = Color(0xFFFFD8E6))
            drawPath(p, color = outline, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
            return@Canvas
        }
        val bodice = Path().apply {
            moveTo(w * 0.34f, h * 0.16f)
            lineTo(w * 0.66f, h * 0.16f)
            lineTo(w * 0.62f, h * 0.44f)
            lineTo(w * 0.38f, h * 0.44f)
            close()
        }
        val skirt = Path().apply {
            moveTo(w * 0.38f, h * 0.44f)
            lineTo(w * 0.62f, h * 0.44f)
            lineTo(w * 0.86f, h * 0.88f)
            quadraticTo(w * 0.5f, h * 0.94f, w * 0.14f, h * 0.88f)
            close()
        }
        drawPath(skirt, color = dress.primary)
        drawPath(skirt, color = outline, style = Stroke(1.8.dp.toPx(), join = StrokeJoin.Round))
        drawPath(bodice, color = dress.primary)
        drawPath(bodice, color = outline, style = Stroke(1.8.dp.toPx(), join = StrokeJoin.Round))
        drawRoundRect(dress.accent, Offset(w * 0.35f, h * 0.40f), Size(w * 0.30f, h * 0.10f), CornerRadius(4f, 4f))
        drawCircle(dress.accent, radius = w * 0.06f, center = Offset(w * 0.5f, h * 0.68f))
    }
}

@Composable
fun TopMiniPreview(top: TopStyle, size: Dp = 44.dp) {
    val outline = Color(0xFF5A3348)
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        drawCircle(top.primary, radius = w * 0.18f, center = Offset(w * 0.22f, h * 0.38f))
        drawCircle(outline, radius = w * 0.18f, center = Offset(w * 0.22f, h * 0.38f), style = Stroke(1.8.dp.toPx()))
        drawCircle(top.primary, radius = w * 0.18f, center = Offset(w * 0.78f, h * 0.38f))
        drawCircle(outline, radius = w * 0.18f, center = Offset(w * 0.78f, h * 0.38f), style = Stroke(1.8.dp.toPx()))
        drawRoundRect(top.primary, Offset(w * 0.26f, h * 0.22f), Size(w * 0.48f, h * 0.58f), CornerRadius(12f, 12f))
        drawRoundRect(outline, Offset(w * 0.26f, h * 0.22f), Size(w * 0.48f, h * 0.58f), CornerRadius(12f, 12f), style = Stroke(1.8.dp.toPx()))
        drawHeart(Offset(w * 0.5f, h * 0.50f), w * 0.12f, top.accent)
    }
}

@Composable
fun BottomMiniPreview(bottom: BottomStyle, size: Dp = 44.dp) {
    val outline = Color(0xFF5A3348)
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val path = if (bottom == BottomStyle.DENIM_SHORTS) {
            Path().apply {
                moveTo(w * 0.24f, h * 0.26f)
                lineTo(w * 0.76f, h * 0.26f)
                lineTo(w * 0.84f, h * 0.78f)
                lineTo(w * 0.56f, h * 0.78f)
                lineTo(w * 0.5f, h * 0.58f)
                lineTo(w * 0.44f, h * 0.78f)
                lineTo(w * 0.16f, h * 0.78f)
                close()
            }
        } else {
            Path().apply {
                moveTo(w * 0.28f, h * 0.24f)
                lineTo(w * 0.72f, h * 0.24f)
                lineTo(w * 0.88f, h * 0.80f)
                quadraticTo(w * 0.5f, h * 0.88f, w * 0.12f, h * 0.80f)
                close()
            }
        }
        drawPath(path, color = bottom.primary)
        drawPath(path, color = outline, style = Stroke(1.8.dp.toPx(), join = StrokeJoin.Round))
        drawLine(bottom.accent, Offset(w * 0.20f, h * 0.70f), Offset(w * 0.80f, h * 0.70f), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
    }
}

@Composable
fun ShoeMiniPreview(shoe: ShoeStyle, size: Dp = 44.dp) {
    val outline = Color(0xFF5A3348)
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val left = Offset(w * 0.12f, h * 0.46f)
        drawRoundRect(shoe.primary, left, Size(w * 0.76f, h * 0.34f), CornerRadius(14f, 14f))
        drawRoundRect(outline, left, Size(w * 0.76f, h * 0.34f), CornerRadius(14f, 14f), style = Stroke(1.8.dp.toPx()))
        drawRoundRect(shoe.accent, Offset(w * 0.28f, h * 0.40f), Size(w * 0.32f, h * 0.12f), CornerRadius(6f, 6f))
    }
}

@Composable
fun HairMiniPreview(style: HairStyle, hairColor: Color, size: Dp = 44.dp) {
    val outline = Color(0xFF5A3348)
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        when (style) {
            HairStyle.TWIN_TAILS -> {
                drawOval(hairColor, Offset(w * 0.04f, h * 0.26f), Size(w * 0.28f, h * 0.56f))
                drawOval(hairColor, Offset(w * 0.68f, h * 0.26f), Size(w * 0.28f, h * 0.56f))
            }
            HairStyle.HIGH_BUN -> {
                drawCircle(hairColor, radius = w * 0.19f, center = Offset(w * 0.5f, h * 0.20f))
                drawCircle(outline, radius = w * 0.19f, center = Offset(w * 0.5f, h * 0.20f), style = Stroke(1.5.dp.toPx()))
            }
            HairStyle.FAIRY_LONG, HairStyle.PRINCESS_WAVES -> {
                drawRoundRect(hairColor, Offset(w * 0.16f, h * 0.22f), Size(w * 0.68f, h * 0.68f), CornerRadius(16f, 16f))
            }
            HairStyle.CURLY_PUFFS -> {
                drawCircle(hairColor, radius = w * 0.18f, center = Offset(w * 0.18f, h * 0.38f))
                drawCircle(hairColor, radius = w * 0.18f, center = Offset(w * 0.82f, h * 0.38f))
            }
            else -> Unit
        }
        drawCircle(hairColor, radius = w * 0.30f, center = Offset(w * 0.5f, h * 0.44f))
        drawCircle(outline, radius = w * 0.30f, center = Offset(w * 0.5f, h * 0.44f), style = Stroke(1.6.dp.toPx()))
        drawCircle(Color(0xFFFFEAD9), radius = w * 0.21f, center = Offset(w * 0.5f, h * 0.52f))
        drawArc(hairColor, 185f, 170f, true, Offset(w * 0.24f, h * 0.24f), Size(w * 0.52f, h * 0.36f))
    }
}

@Composable
fun AccessoryMiniPreview(
    head: HeadAccessory? = null,
    jewelry: JewelryAccessory? = null,
    bag: BagAccessory? = null,
    size: Dp = 40.dp,
) {
    val outline = Color(0xFF5A3348)
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val c = Offset(w / 2f, h / 2f)
        when {
            head == HeadAccessory.PINK_BOW -> drawMiniBow(c, w * 0.28f, Color(0xFFFA7BAE), outline)
            head == HeadAccessory.TIARA -> drawSparkleStar(c, w * 0.34f, Color(0xFFF5B63A))
            head == HeadAccessory.FLOWER_CROWN -> {
                drawCircle(Color(0xFFFFB2CE), radius = w * 0.22f, center = Offset(w * 0.36f, h * 0.5f))
                drawCircle(Color(0xFFCBB1FF), radius = w * 0.22f, center = Offset(w * 0.64f, h * 0.5f))
                drawCircle(Color(0xFFFEDB7E), radius = w * 0.12f, center = c)
            }
            head == HeadAccessory.CAT_EARS -> {
                drawOval(Color(0xFFFFD8E8), Offset(w * 0.22f, h * 0.16f), Size(w * 0.22f, h * 0.64f))
                drawOval(outline, Offset(w * 0.22f, h * 0.16f), Size(w * 0.22f, h * 0.64f), style = Stroke(1.6.dp.toPx()))
                drawOval(Color(0xFFFFD8E8), Offset(w * 0.56f, h * 0.16f), Size(w * 0.22f, h * 0.64f))
                drawOval(outline, Offset(w * 0.56f, h * 0.16f), Size(w * 0.22f, h * 0.64f), style = Stroke(1.6.dp.toPx()))
            }
            head == HeadAccessory.STAR_CLIPS -> drawSparkleStar(c, w * 0.34f, Color(0xFFFFDC73))
            head == HeadAccessory.BERET -> {
                drawOval(Color(0xFFFF9CC0), Offset(w * 0.14f, h * 0.32f), Size(w * 0.72f, h * 0.42f))
                drawOval(outline, Offset(w * 0.14f, h * 0.32f), Size(w * 0.72f, h * 0.42f), style = Stroke(1.6.dp.toPx()))
            }
            jewelry == JewelryAccessory.PEARL_NECKLACE -> {
                drawCircle(Color(0xFFFFFAF5), radius = w * 0.28f, center = c, style = Stroke(5.dp.toPx()))
                drawCircle(outline.copy(alpha = 0.4f), radius = w * 0.28f, center = c, style = Stroke(1.dp.toPx()))
            }
            jewelry == JewelryAccessory.HEART_PENDANT || jewelry == JewelryAccessory.HEART_EARRINGS -> {
                drawHeart(c, w * 0.28f, Color(0xFFEA4C84))
            }
            jewelry == JewelryAccessory.STAR_CHOKER -> drawSparkleStar(c, w * 0.32f, Color(0xFFFFE184))
            jewelry == JewelryAccessory.FLOWER_CHOKER -> {
                drawCircle(Color(0xFFFFFFFF), radius = w * 0.26f, center = c)
                drawCircle(Color(0xFFFEDB7E), radius = w * 0.11f, center = c)
            }
            bag == BagAccessory.HEART_PURSE -> drawHeart(c, w * 0.30f, Color(0xFFFF6CA2))
            bag == BagAccessory.BUNNY_BAG -> {
                drawCircle(Color(0xFFFFF8FA), radius = w * 0.28f, center = Offset(w * 0.5f, h * 0.58f))
                drawCircle(outline, radius = w * 0.28f, center = Offset(w * 0.5f, h * 0.58f), style = Stroke(1.6.dp.toPx()))
                drawOval(Color(0xFFFFF8FA), Offset(w * 0.30f, h * 0.14f), Size(w * 0.16f, h * 0.34f))
                drawOval(Color(0xFFFFF8FA), Offset(w * 0.54f, h * 0.14f), Size(w * 0.16f, h * 0.34f))
            }
            bag == BagAccessory.STAR_WAND -> {
                drawLine(Color(0xFFF5C14C), Offset(w * 0.32f, h * 0.82f), Offset(w * 0.62f, h * 0.28f), strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                drawSparkleStar(Offset(w * 0.62f, h * 0.28f), w * 0.22f, Color(0xFFFFE57D))
            }
            bag == BagAccessory.FLOWER_BASKET -> {
                drawRoundRect(Color(0xFFE7BF92), Offset(w * 0.18f, h * 0.42f), Size(w * 0.64f, h * 0.42f), CornerRadius(8f, 8f))
                drawCircle(Color(0xFFFF9CC0), radius = w * 0.12f, center = Offset(w * 0.4f, h * 0.38f))
                drawCircle(Color(0xFF9CE6CF), radius = w * 0.12f, center = Offset(w * 0.6f, h * 0.38f))
            }
            else -> {
                drawCircle(Color(0xFFE8CAD7), radius = w * 0.26f, center = c, style = Stroke(2.dp.toPx()))
                drawLine(Color(0xFFE8CAD7), Offset(w * 0.34f, h * 0.34f), Offset(w * 0.66f, h * 0.66f), strokeWidth = 2.dp.toPx())
            }
        }
    }
}

private data class SparkleParticle(
    val angle: Float,
    val speed: Float,
    val size: Float,
    val color: Color,
    val isHeart: Boolean,
)

@Composable
fun SparkleBurstLayer(
    burstKey: Int,
    modifier: Modifier = Modifier,
    originFraction: Offset = Offset(0.5f, 0.42f),
    confettiMode: Boolean = false,
) {
    if (burstKey == 0) return
    val progress = remember(burstKey) { Animatable(0f) }
    val particles = remember(burstKey) {
        val rng = Random(burstKey * 9973)
        val palette = listOf(
            Color(0xFFEA4C84),
            Color(0xFFFFB6CE),
            Color(0xFFFFDC6E),
            Color(0xFFB594F9),
            Color(0xFF6FD2B5),
            Color(0xFFFFFFFF),
        )
        List(if (confettiMode) 36 else 18) { i ->
            SparkleParticle(
                angle = (i.toFloat() / (if (confettiMode) 36f else 18f)) * (Math.PI * 2f).toFloat() + rng.nextFloat() * 0.4f,
                speed = if (confettiMode) 140f + rng.nextFloat() * 240f else 65f + rng.nextFloat() * 140f,
                size = 6f + rng.nextFloat() * 10f,
                color = palette[rng.nextInt(palette.size)],
                isHeart = rng.nextBoolean(),
            )
        }
    }

    LaunchedEffect(burstKey) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = if (confettiMode) 1400 else 780, easing = LinearEasing),
        )
    }

    val p = progress.value
    if (p >= 0.99f) return

    Canvas(modifier = modifier.fillMaxSize()) {
        val origin = Offset(size.width * originFraction.x, size.height * originFraction.y)
        val alpha = (1f - p).coerceIn(0f, 1f)
        particles.forEach { pt ->
            val dist = pt.speed * p
            val gravity = if (confettiMode) p * p * 260f else p * p * 60f
            val x = origin.x + cos(pt.angle) * dist
            val y = origin.y + sin(pt.angle) * dist + gravity
            val drawSize = pt.size * (1f - p * 0.35f) * density / 2.2f
            if (pt.isHeart) {
                drawHeart(Offset(x, y), drawSize, pt.color.copy(alpha = alpha))
            } else {
                drawSparkleStar(Offset(x, y), drawSize * 1.15f, pt.color.copy(alpha = alpha))
            }
        }
    }
}
