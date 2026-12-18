package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import com.example.model.BagAccessory
import com.example.model.BottomStyle
import com.example.model.DressStyle
import com.example.model.HeadAccessory
import com.example.model.JewelryAccessory
import com.example.model.OutfitState
import com.example.model.ShoeStyle
import com.example.model.TopStyle
import kotlin.math.cos
import kotlin.math.sin

internal fun DrawScope.drawOutfit(
    outfit: OutfitState,
    outlineColor: Color,
    twirlShift: Float,
) {
    if (outfit.dressStyle != DressStyle.NONE) {
        drawDress(outfit.dressStyle, outlineColor, twirlShift)
    } else {
        drawBottom(outfit.bottomStyle, outlineColor, twirlShift)
        drawTop(outfit.topStyle, outlineColor)
    }
}

private fun DrawScope.drawDress(
    dress: DressStyle,
    outlineColor: Color,
    twirlShift: Float,
) {
    val main = dress.primary
    val shade = lerp(main, Color(0xFF421C32), 0.22f)
    val accent = dress.accent
    val stroke = Stroke(width = 3f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val flare = when (dress) {
        DressStyle.ROYAL_HEART, DressStyle.STARLIGHT_TUTU -> 18f
        DressStyle.CLOUD_LOLITA, DressStyle.STRAWBERRY_RIBBON -> 12f
        else -> 8f
    } + twirlShift
    val hemY = when (dress) {
        DressStyle.ROYAL_HEART -> 408f
        DressStyle.PEACH_FAIRY -> 394f
        else -> 378f
    }

    // Puff sleeves
    drawOval(color = accent, topLeft = Offset(102f, 200f), size = Size(34f, 34f))
    drawOval(color = outlineColor, topLeft = Offset(102f, 200f), size = Size(34f, 34f), style = stroke)
    drawOval(color = accent, topLeft = Offset(184f, 200f), size = Size(34f, 34f))
    drawOval(color = outlineColor, topLeft = Offset(184f, 200f), size = Size(34f, 34f), style = stroke)

    // Bodice
    val bodice = Path().apply {
        moveTo(128f, 200f)
        lineTo(192f, 200f)
        cubicTo(196f, 232f, 192f, 260f, 188f, 276f)
        lineTo(132f, 276f)
        cubicTo(128f, 260f, 124f, 232f, 128f, 200f)
        close()
    }
    drawPath(bodice, brush = Brush.verticalGradient(listOf(lerp(main, Color.White, 0.14f), main), 200f, 276f))
    drawPath(bodice, color = outlineColor, style = stroke)

    // Skirt body
    val skirt = Path().apply {
        moveTo(132f, 274f)
        lineTo(188f, 274f)
        cubicTo(212f + flare, 314f, 230f + flare, 356f, 232f + flare, hemY)
        quadraticTo(198f, hemY + 12f, 160f, hemY + 6f)
        quadraticTo(122f, hemY + 12f, 88f - flare, hemY)
        cubicTo(90f - flare, 356f, 108f - flare, 314f, 132f, 274f)
        close()
    }
    drawPath(skirt, brush = Brush.verticalGradient(listOf(main, lerp(main, Color.White, 0.1f), shade), 274f, hemY + 12f))
    drawPath(skirt, color = outlineColor, style = stroke)

    // Scalloped lace hem trim
    val scallops = 7
    val leftX = 90f - flare
    val rightX = 230f + flare
    val step = (rightX - leftX) / scallops
    for (i in 0 until scallops) {
        val sx = leftX + i * step
        drawOval(
            color = accent,
            topLeft = Offset(sx + 1f, hemY - 6f),
            size = Size(step - 2f, 14f),
        )
        drawOval(
            color = outlineColor.copy(alpha = 0.7f),
            topLeft = Offset(sx + 1f, hemY - 6f),
            size = Size(step - 2f, 14f),
            style = Stroke(1.6f),
        )
    }

    // Sweet waist sash & bow
    drawRoundRect(
        color = accent,
        topLeft = Offset(128f, 266f),
        size = Size(64f, 15f),
        cornerRadius = CornerRadius(7f, 7f),
    )
    drawRoundRect(
        color = outlineColor,
        topLeft = Offset(128f, 266f),
        size = Size(64f, 15f),
        cornerRadius = CornerRadius(7f, 7f),
        style = Stroke(2.2f),
    )
    drawMiniBow(Offset(160f, 274f), size = 14f, color = if (dress == DressStyle.ROYAL_HEART) Color(0xFFFEDB7E) else lerp(main, Color.White, 0.35f), outlineColor = outlineColor)

    // Dress-specific charming details
    when (dress) {
        DressStyle.STRAWBERRY_RIBBON -> {
            drawMiniBow(Offset(160f, 222f), size = 10f, color = accent, outlineColor = outlineColor)
            // Soft apron panel
            val apron = Path().apply {
                moveTo(140f, 278f)
                lineTo(180f, 278f)
                cubicTo(192f, 318f, 198f, 344f, 196f, 366f)
                quadraticTo(160f, 374f, 124f, 366f)
                cubicTo(122f, 344f, 128f, 318f, 140f, 278f)
                close()
            }
            drawPath(apron, color = accent.copy(alpha = 0.88f))
            drawPath(apron, color = outlineColor.copy(alpha = 0.55f), style = Stroke(1.8f))
            // Tiny strawberry dots
            listOf(Offset(146f, 318f), Offset(174f, 326f), Offset(160f, 348f)).forEach { pt ->
                drawCircle(Color(0xFFEA4C84), radius = 4f, center = pt)
                drawCircle(Color(0xFF5DC49B), radius = 2f, center = Offset(pt.x, pt.y - 4f))
            }
        }
        DressStyle.STARLIGHT_TUTU -> {
            listOf(
                Offset(132f, 318f) to 7f,
                Offset(186f, 308f) to 6f,
                Offset(162f, 346f) to 8.5f,
                Offset(118f, 356f) to 5.5f,
                Offset(202f, 354f) to 6.5f,
            ).forEach { (pt, r) ->
                drawSparkleStar(pt, r, accent)
            }
            drawSparkleStar(Offset(160f, 232f), 8f, accent)
        }
        DressStyle.MINT_TEA -> {
            // Peter pan collar
            drawOval(color = accent, topLeft = Offset(138f, 196f), size = Size(22f, 14f))
            drawOval(color = accent, topLeft = Offset(160f, 196f), size = Size(22f, 14f))
            drawOval(color = outlineColor, topLeft = Offset(138f, 196f), size = Size(22f, 14f), style = Stroke(1.8f))
            drawOval(color = outlineColor, topLeft = Offset(160f, 196f), size = Size(22f, 14f), style = Stroke(1.8f))
            // Tiny daisies
            listOf(Offset(128f, 332f), Offset(192f, 326f), Offset(160f, 356f)).forEach { c ->
                drawCircle(Color.White, radius = 5.5f, center = c)
                drawCircle(Color(0xFFFEDB7E), radius = 2.6f, center = c)
            }
        }
        DressStyle.ROYAL_HEART -> {
            drawHeart(Offset(160f, 232f), 9f, accent)
            val swag = Path().apply {
                moveTo(106f, 334f)
                quadraticTo(160f, 356f, 214f, 334f)
            }
            drawPath(swag, color = accent, style = Stroke(width = 4f, cap = StrokeCap.Round))
            drawCircle(accent, radius = 4f, center = Offset(160f, 345f))
        }
        DressStyle.PEACH_FAIRY -> {
            // Diagonal petal layers
            listOf(120f, 150f, 180f).forEach { x ->
                drawOval(color = accent.copy(alpha = 0.72f), topLeft = Offset(x - 18f, 314f), size = Size(44f, 44f))
            }
            drawSparkleStar(Offset(160f, 228f), 7f, Color.White)
        }
        DressStyle.CLOUD_LOLITA -> {
            drawLine(color = accent, start = Offset(146f, 200f), end = Offset(146f, 266f), strokeWidth = 5f)
            drawLine(color = accent, start = Offset(174f, 200f), end = Offset(174f, 266f), strokeWidth = 5f)
            drawCircle(Color(0xFFFFA5C7), radius = 4f, center = Offset(160f, 218f))
            drawCircle(Color(0xFFFFA5C7), radius = 4f, center = Offset(160f, 236f))
            drawCircle(Color(0xFFFFA5C7), radius = 4f, center = Offset(160f, 254f))
        }
        DressStyle.BERRY_PINAFORE -> {
            // Subtle plaid stripes
            for (x in 118..202 step 20) {
                drawLine(accent.copy(alpha = 0.35f), Offset(x.toFloat(), 280f), Offset(x.toFloat(), hemY), strokeWidth = 3f)
            }
            for (y in 300..360 step 22) {
                drawLine(accent.copy(alpha = 0.35f), Offset(102f, y.toFloat()), Offset(218f, y.toFloat()), strokeWidth = 3f)
            }
            // Gold buttons on waist
            drawCircle(Color(0xFFFEDB7E), radius = 4f, center = Offset(146f, 274f))
            drawCircle(Color(0xFFFEDB7E), radius = 4f, center = Offset(174f, 274f))
        }
        DressStyle.NONE -> Unit
    }
}

private fun DrawScope.drawTop(top: TopStyle, outlineColor: Color) {
    val main = top.primary
    val accent = top.accent
    val stroke = Stroke(width = 2.8f, cap = StrokeCap.Round, join = StrokeJoin.Round)

    // Sleeves
    drawOval(color = main, topLeft = Offset(100f, 200f), size = Size(34f, 34f))
    drawOval(color = outlineColor, topLeft = Offset(100f, 200f), size = Size(34f, 34f), style = stroke)
    drawOval(color = main, topLeft = Offset(186f, 200f), size = Size(34f, 34f))
    drawOval(color = outlineColor, topLeft = Offset(186f, 200f), size = Size(34f, 34f), style = stroke)

    val torso = Path().apply {
        moveTo(126f, 198f)
        lineTo(194f, 198f)
        cubicTo(198f, 232f, 194f, 260f, 192f, 278f)
        lineTo(128f, 278f)
        cubicTo(126f, 260f, 122f, 232f, 126f, 198f)
        close()
    }
    drawPath(torso, brush = Brush.verticalGradient(listOf(lerp(main, Color.White, 0.16f), main), 198f, 278f))
    drawPath(torso, color = outlineColor, style = stroke)

    when (top) {
        TopStyle.PUFF_BLOUSE -> {
            drawMiniBow(Offset(160f, 212f), 9f, accent, outlineColor)
            drawCircle(accent, radius = 3.2f, center = Offset(160f, 234f))
            drawCircle(accent, radius = 3.2f, center = Offset(160f, 252f))
        }
        TopStyle.HEART_SWEATER -> drawHeart(Offset(160f, 238f), 14f, accent)
        TopStyle.SAILOR_TOP -> {
            val collar = Path().apply {
                moveTo(126f, 198f)
                lineTo(160f, 234f)
                lineTo(194f, 198f)
                close()
            }
            drawPath(collar, color = accent)
            drawPath(collar, color = outlineColor, style = Stroke(2.2f))
            drawMiniBow(Offset(160f, 224f), 9f, Color(0xFFEA4C84), outlineColor)
        }
        TopStyle.MINT_CARDI -> {
            drawLine(accent, Offset(160f, 200f), Offset(160f, 276f), strokeWidth = 10f)
            drawCircle(Color(0xFFFEDB7E), radius = 3.5f, center = Offset(160f, 226f))
            drawCircle(Color(0xFFFEDB7E), radius = 3.5f, center = Offset(160f, 248f))
        }
        TopStyle.LAVENDER_HOODIE -> {
            drawRoundRect(accent, Offset(138f, 248f), Size(44f, 22f), CornerRadius(9f, 9f))
            drawRoundRect(outlineColor.copy(alpha = 0.5f), Offset(138f, 248f), Size(44f, 22f), CornerRadius(9f, 9f), style = Stroke(1.8f))
            drawLine(accent, Offset(150f, 202f), Offset(150f, 224f), strokeWidth = 3f, cap = StrokeCap.Round)
            drawLine(accent, Offset(170f, 202f), Offset(170f, 224f), strokeWidth = 3f, cap = StrokeCap.Round)
        }
        TopStyle.STAR_CROP -> drawSparkleStar(Offset(160f, 238f), 14f, accent)
    }
}

private fun DrawScope.drawBottom(bottom: BottomStyle, outlineColor: Color, twirlShift: Float) {
    val main = bottom.primary
    val accent = bottom.accent
    val shade = lerp(main, Color(0xFF3E2133), 0.2f)
    val stroke = Stroke(width = 2.8f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val flare = 6f + twirlShift

    if (bottom == BottomStyle.DENIM_SHORTS) {
        val shorts = Path().apply {
            moveTo(128f, 274f)
            lineTo(192f, 274f)
            lineTo(202f, 344f)
            lineTo(168f, 346f)
            lineTo(160f, 324f)
            lineTo(152f, 346f)
            lineTo(118f, 344f)
            close()
        }
        drawPath(shorts, brush = Brush.verticalGradient(listOf(main, shade), 274f, 346f))
        drawPath(shorts, color = outlineColor, style = stroke)
        drawMiniBow(Offset(132f, 286f), 6.5f, accent, outlineColor)
        drawMiniBow(Offset(188f, 286f), 6.5f, accent, outlineColor)
        return
    }

    val skirt = Path().apply {
        moveTo(128f, 274f)
        lineTo(192f, 274f)
        cubicTo(208f + flare, 306f, 218f + flare, 336f, 222f + flare, 360f)
        quadraticTo(160f, 370f, 98f - flare, 360f)
        cubicTo(102f - flare, 336f, 112f - flare, 306f, 128f, 274f)
        close()
    }
    drawPath(skirt, brush = Brush.verticalGradient(listOf(main, shade), 274f, 366f))
    drawPath(skirt, color = outlineColor, style = stroke)

    when (bottom) {
        BottomStyle.PLEATED_PINK -> {
            listOf(136f, 152f, 168f, 184f).forEach { x ->
                drawLine(outlineColor.copy(alpha = 0.25f), Offset(x, 280f), Offset(x + (x - 160f) * 0.45f, 358f), strokeWidth = 2.2f)
            }
            drawLine(accent, Offset(104f, 350f), Offset(216f, 350f), strokeWidth = 5f, cap = StrokeCap.Round)
        }
        BottomStyle.TULLE_LILAC -> {
            drawOval(accent.copy(alpha = 0.55f), Offset(102f, 336f), Size(116f, 24f))
        }
        BottomStyle.STAR_NAVY -> {
            listOf(Offset(132f, 326f), Offset(188f, 322f), Offset(160f, 344f)).forEach { pt ->
                drawSparkleStar(pt, 7f, accent)
            }
        }
        BottomStyle.MINT_RUFFLE -> {
            drawOval(accent, Offset(102f, 346f), Size(116f, 16f))
            drawCircle(Color(0xFFFFD86B), radius = 3.5f, center = Offset(142f, 320f))
            drawCircle(Color(0xFFFFD86B), radius = 3.5f, center = Offset(178f, 328f))
        }
        BottomStyle.PEACH_SKIRT -> {
            drawLine(accent, Offset(112f, 320f), Offset(208f, 320f), strokeWidth = 5f, cap = StrokeCap.Round)
            drawLine(accent, Offset(102f, 346f), Offset(218f, 346f), strokeWidth = 5f, cap = StrokeCap.Round)
        }
        BottomStyle.DENIM_SHORTS -> Unit
    }
}

internal fun DrawScope.drawShoes(shoe: ShoeStyle, outlineColor: Color) {
    val main = shoe.primary
    val accent = shoe.accent
    val stroke = Stroke(width = 2.8f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val centers = listOf(137f, 183f)

    centers.forEachIndexed { idx, cx ->
        val sockTop = if (shoe == ShoeStyle.FLUFFY_BOOTS) 416f else 422f
        // Cute ankle sock
        drawRoundRect(
            color = if (shoe == ShoeStyle.FLUFFY_BOOTS) accent else Color(0xFFFFF8FA),
            topLeft = Offset(cx - 12f, sockTop),
            size = Size(24f, 26f),
            cornerRadius = CornerRadius(6f, 6f),
        )
        drawRoundRect(
            color = outlineColor,
            topLeft = Offset(cx - 12f, sockTop),
            size = Size(24f, 26f),
            cornerRadius = CornerRadius(6f, 6f),
            style = Stroke(2.2f),
        )

        // Shoe toe box
        val shoeHeight = if (shoe == ShoeStyle.FLUFFY_BOOTS) 32f else 22f
        val shoeTop = 442f - (shoeHeight - 22f)
        drawRoundRect(
            color = main,
            topLeft = Offset(cx - 17f, shoeTop),
            size = Size(34f, shoeHeight),
            cornerRadius = CornerRadius(12f, 12f),
        )
        drawRoundRect(
            color = outlineColor,
            topLeft = Offset(cx - 17f, shoeTop),
            size = Size(34f, shoeHeight),
            cornerRadius = CornerRadius(12f, 12f),
            style = stroke,
        )
        // Strap / highlight / detail
        when (shoe) {
            ShoeStyle.MARY_JANE_PINK, ShoeStyle.BALLET_RIBBON -> {
                drawLine(accent, Offset(cx - 12f, 444f), Offset(cx + 12f, 444f), strokeWidth = 3.5f, cap = StrokeCap.Round)
                drawCircle(accent, radius = 3.2f, center = Offset(cx + if (idx == 0) 6f else -6f, 444f))
            }
            ShoeStyle.CRYSTAL_HEELS -> {
                drawSparkleStar(Offset(cx, 451f), 5f, accent)
            }
            ShoeStyle.FLUFFY_BOOTS -> {
                drawRoundRect(accent, Offset(cx - 18f, 428f), Size(36f, 9f), CornerRadius(5f, 5f))
                drawRoundRect(outlineColor, Offset(cx - 18f, 428f), Size(36f, 9f), CornerRadius(5f, 5f), style = Stroke(1.8f))
            }
            ShoeStyle.PASTEL_SNEAKERS -> {
                drawRoundRect(accent, Offset(cx - 16f, 456f), Size(32f, 8f), CornerRadius(4f, 4f))
            }
            ShoeStyle.MINT_LOAFERS -> {
                drawRoundRect(accent, Offset(cx - 7f, 445f), Size(14f, 5f), CornerRadius(2.5f, 2.5f))
            }
        }
    }
}

internal fun DrawScope.drawHeadAccessory(head: HeadAccessory, outlineColor: Color) {
    when (head) {
        HeadAccessory.NONE -> Unit
        HeadAccessory.PINK_BOW -> {
            drawMiniBow(Offset(160f, 60f), size = 26f, color = Color(0xFFFA7BAE), outlineColor = outlineColor)
        }
        HeadAccessory.TIARA -> {
            val crown = Path().apply {
                moveTo(126f, 76f)
                lineTo(132f, 50f)
                lineTo(146f, 64f)
                lineTo(160f, 40f)
                lineTo(174f, 64f)
                lineTo(188f, 50f)
                lineTo(194f, 76f)
                quadraticTo(160f, 68f, 126f, 76f)
                close()
            }
            drawPath(crown, brush = Brush.verticalGradient(listOf(Color(0xFFFFF0A8), Color(0xFFF5B63A)), 40f, 76f))
            drawPath(crown, color = outlineColor, style = Stroke(2.5f, join = StrokeJoin.Round))
            drawCircle(Color(0xFFEA4C84), radius = 4.6f, center = Offset(160f, 58f))
            drawCircle(Color(0xFFA0E9FF), radius = 3.2f, center = Offset(137f, 64f))
            drawCircle(Color(0xFFA0E9FF), radius = 3.2f, center = Offset(183f, 64f))
        }
        HeadAccessory.FLOWER_CROWN -> {
            val blossoms = listOf(
                Offset(118f, 78f) to Color(0xFFFFB2CE),
                Offset(138f, 69f) to Color(0xFFFFF6C7),
                Offset(160f, 66f) to Color(0xFFFF93B8),
                Offset(182f, 69f) to Color(0xFFCBB1FF),
                Offset(202f, 78f) to Color(0xFFAEEEDD),
            )
            blossoms.forEach { (c, petalColor) ->
                for (i in 0..4) {
                    val ang = i * 72f * (Math.PI / 180.0)
                    val px = c.x + (cos(ang) * 6.5).toFloat()
                    val py = c.y + (sin(ang) * 6.5).toFloat()
                    drawCircle(petalColor, radius = 5.2f, center = Offset(px, py))
                    drawCircle(outlineColor.copy(alpha = 0.55f), radius = 5.2f, center = Offset(px, py), style = Stroke(1.3f))
                }
                drawCircle(Color(0xFFFEDB7E), radius = 3.8f, center = c)
            }
        }
        HeadAccessory.CAT_EARS -> {
            listOf(118f to -0.18f, 202f to 0.18f).forEach { (cx, tilt) ->
                val outer = Path().apply {
                    moveTo(cx - 14f, 76f)
                    cubicTo(cx - 22f + tilt * 24f, 22f, cx + tilt * 24f, 12f, cx + 10f + tilt * 24f, 18f)
                    cubicTo(cx + 22f + tilt * 20f, 28f, cx + 18f, 66f, cx + 12f, 76f)
                    close()
                }
                drawPath(outer, color = Color(0xFFFFF6F9))
                drawPath(outer, color = outlineColor, style = Stroke(2.6f, join = StrokeJoin.Round))
                val inner = Path().apply {
                    moveTo(cx - 6f, 68f)
                    cubicTo(cx - 10f + tilt * 18f, 34f, cx + 4f + tilt * 18f, 28f, cx + 8f + tilt * 12f, 68f)
                    close()
                }
                drawPath(inner, color = Color(0xFFFFB2CE))
            }
        }
        HeadAccessory.STAR_CLIPS -> {
            drawSparkleStar(Offset(118f, 94f), 11f, Color(0xFFFFDC73))
            drawSparkleStar(Offset(132f, 84f), 7f, Color(0xFFBCA5FF))
            drawSparkleStar(Offset(204f, 94f), 10f, Color(0xFFFFDC73))
        }
        HeadAccessory.BERET -> {
            val beret = Path().apply {
                moveTo(106f, 78f)
                cubicTo(116f, 44f, 186f, 36f, 214f, 70f)
                cubicTo(202f, 84f, 128f, 90f, 106f, 78f)
                close()
            }
            drawPath(beret, color = Color(0xFFFF9CC0))
            drawPath(beret, color = outlineColor, style = Stroke(2.6f, join = StrokeJoin.Round))
            // Pearls around rim
            listOf(128f, 146f, 164f, 182f).forEachIndexed { idx, x ->
                drawCircle(Color(0xFFFFFBF7), radius = 3.6f, center = Offset(x, 76f - idx * 1.5f))
            }
            drawCircle(Color(0xFFFF9CC0), radius = 6f, center = Offset(164f, 42f))
        }
    }
}

internal fun DrawScope.drawJewelry(jewelry: JewelryAccessory, outlineColor: Color) {
    when (jewelry) {
        JewelryAccessory.NONE -> Unit
        JewelryAccessory.PEARL_NECKLACE -> {
            for (i in 0..6) {
                val t = i / 6f
                val x = 136f + t * 48f
                val y = 198f + sin(t * Math.PI).toFloat() * 14f
                drawCircle(Color(0xFFFFFAF5), radius = 4.5f, center = Offset(x, y))
                drawCircle(outlineColor.copy(alpha = 0.55f), radius = 4.5f, center = Offset(x, y), style = Stroke(1.3f))
            }
        }
        JewelryAccessory.HEART_PENDANT -> {
            drawArc(
                color = Color(0xFFF3B73C),
                startAngle = 10f,
                sweepAngle = 160f,
                useCenter = false,
                topLeft = Offset(136f, 186f),
                size = Size(48f, 34f),
                style = Stroke(2.4f),
            )
            drawHeart(Offset(160f, 222f), 7f, Color(0xFFEA4C84))
        }
        JewelryAccessory.STAR_CHOKER -> {
            drawRoundRect(Color(0xFF5D538F), Offset(144f, 193f), Size(32f, 6f), CornerRadius(3f, 3f))
            drawSparkleStar(Offset(160f, 196f), 6.5f, Color(0xFFFFE184))
        }
        JewelryAccessory.FLOWER_CHOKER -> {
            listOf(145f, 160f, 175f).forEach { x ->
                drawCircle(Color.White, radius = 5f, center = Offset(x, 198f))
                drawCircle(Color(0xFFFEDB7E), radius = 2.4f, center = Offset(x, 198f))
            }
        }
        JewelryAccessory.HEART_EARRINGS -> {
            drawHeart(Offset(101f, 152f), 5.5f, Color(0xFFEA4C84))
            drawHeart(Offset(219f, 152f), 5.5f, Color(0xFFEA4C84))
            drawCircle(Color(0xFFF5B63A), radius = 2.5f, center = Offset(101f, 143f))
            drawCircle(Color(0xFFF5B63A), radius = 2.5f, center = Offset(219f, 143f))
        }
    }
}

internal fun DrawScope.drawBagAccessory(bag: BagAccessory, outlineColor: Color) {
    when (bag) {
        BagAccessory.NONE -> Unit
        BagAccessory.HEART_PURSE -> {
            drawArc(
                color = Color(0xFFF5B63A),
                startAngle = 190f,
                sweepAngle = 160f,
                useCenter = false,
                topLeft = Offset(224f, 286f),
                size = Size(24f, 26f),
                style = Stroke(2.4f),
            )
            drawHeart(Offset(236f, 318f), 19f, Color(0xFFFF6CA2))
            drawHeart(Offset(236f, 318f), 12f, Color(0xFFFFA5C7))
            drawMiniBow(Offset(236f, 306f), 7f, Color.White, outlineColor)
        }
        BagAccessory.BUNNY_BAG -> {
            drawOval(Color(0xFFFFF8FA), Offset(224f, 284f), Size(10f, 24f))
            drawOval(outlineColor, Offset(224f, 284f), Size(10f, 24f), style = Stroke(2.2f))
            drawOval(Color(0xFFFFF8FA), Offset(238f, 284f), Size(10f, 24f))
            drawOval(outlineColor, Offset(238f, 284f), Size(10f, 24f), style = Stroke(2.2f))
            drawOval(Color(0xFFFFF8FA), Offset(216f, 300f), Size(40f, 34f))
            drawOval(outlineColor, Offset(216f, 300f), Size(40f, 34f), style = Stroke(2.6f))
            drawCircle(Color(0xFF472936), radius = 2.4f, center = Offset(229f, 315f))
            drawCircle(Color(0xFF472936), radius = 2.4f, center = Offset(243f, 315f))
            drawCircle(Color(0xFFFF93B8), radius = 3.2f, center = Offset(225f, 321f))
            drawCircle(Color(0xFFFF93B8), radius = 3.2f, center = Offset(247f, 321f))
            drawCircle(Color(0xFFEA4C84), radius = 2.2f, center = Offset(236f, 319f))
        }
        BagAccessory.STAR_WAND -> {
            drawLine(
                color = Color(0xFFF5C14C),
                start = Offset(230f, 266f),
                end = Offset(246f, 348f),
                strokeWidth = 6f,
                cap = StrokeCap.Round,
            )
            drawLine(
                color = outlineColor,
                start = Offset(230f, 266f),
                end = Offset(246f, 348f),
                strokeWidth = 1.6f,
                cap = StrokeCap.Round,
            )
            drawSparkleStar(Offset(229f, 262f), 20f, Color(0xFFFFE57D))
            drawSparkleStar(Offset(229f, 262f), 9f, Color(0xFFFF88B5))
        }
        BagAccessory.FLOWER_BASKET -> {
            drawArc(
                color = Color(0xFFC99B6B),
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(220f, 290f),
                size = Size(32f, 28f),
                style = Stroke(3.2f),
            )
            drawRoundRect(Color(0xFFE7BF92), Offset(214f, 306f), Size(44f, 32f), CornerRadius(10f, 10f))
            drawRoundRect(outlineColor, Offset(214f, 306f), Size(44f, 32f), CornerRadius(10f, 10f), style = Stroke(2.4f))
            listOf(Offset(226f, 304f) to Color(0xFFFF9CC0), Offset(238f, 300f) to Color(0xFFFFF1A8), Offset(249f, 305f) to Color(0xFF9CE6CF)).forEach { (pt, col) ->
                drawCircle(col, radius = 6.5f, center = pt)
                drawCircle(Color.White, radius = 2.4f, center = pt)
            }
        }
    }
}

internal fun DrawScope.drawMiniBow(center: Offset, size: Float, color: Color, outlineColor: Color) {
    val left = Path().apply {
        moveTo(center.x, center.y)
        cubicTo(center.x - size * 1.1f, center.y - size * 0.9f, center.x - size * 1.2f, center.y + size * 0.8f, center.x, center.y + size * 0.15f)
        close()
    }
    val right = Path().apply {
        moveTo(center.x, center.y)
        cubicTo(center.x + size * 1.1f, center.y - size * 0.9f, center.x + size * 1.2f, center.y + size * 0.8f, center.x, center.y + size * 0.15f)
        close()
    }
    drawPath(left, color = color)
    drawPath(left, color = outlineColor, style = Stroke(2.1f, join = StrokeJoin.Round))
    drawPath(right, color = color)
    drawPath(right, color = outlineColor, style = Stroke(2.1f, join = StrokeJoin.Round))
    drawCircle(lerp(color, Color.White, 0.25f), radius = size * 0.28f, center = center)
    drawCircle(outlineColor, radius = size * 0.28f, center = center, style = Stroke(2f))
}

internal fun DrawScope.drawHeart(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y + radius * 0.78f)
        cubicTo(
            center.x - radius * 1.2f,
            center.y + radius * 0.1f,
            center.x - radius * 1.05f,
            center.y - radius * 0.85f,
            center.x,
            center.y - radius * 0.22f,
        )
        cubicTo(
            center.x + radius * 1.05f,
            center.y - radius * 0.85f,
            center.x + radius * 1.2f,
            center.y + radius * 0.1f,
            center.x,
            center.y + radius * 0.78f,
        )
        close()
    }
    drawPath(path, color = color)
}

internal fun DrawScope.drawSparkleStar(center: Offset, radius: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x + radius * 0.22f, center.y - radius * 0.22f, center.x + radius, center.y)
        quadraticTo(center.x + radius * 0.22f, center.y + radius * 0.22f, center.x, center.y + radius)
        quadraticTo(center.x - radius * 0.22f, center.y + radius * 0.22f, center.x - radius, center.y)
        quadraticTo(center.x - radius * 0.22f, center.y - radius * 0.22f, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
}
