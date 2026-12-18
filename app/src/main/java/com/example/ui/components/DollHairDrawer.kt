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
import com.example.model.HairStyle

internal fun DrawScope.drawHairBack(
    style: HairStyle,
    hairColor: Color,
    hairShade: Color,
    outlineColor: Color,
    sway: Float,
) {
    val deep = lerp(hairShade, Color(0xFF2B1321), 0.25f)
    val backBrush = Brush.verticalGradient(
        colors = listOf(hairColor, hairShade, deep),
        startY = 60f,
        endY = 310f,
    )
    val stroke = Stroke(width = 3.2f, cap = StrokeCap.Round, join = StrokeJoin.Round)

    when (style) {
        HairStyle.PRINCESS_WAVES -> {
            val back = Path().apply {
                moveTo(96f, 112f)
                cubicTo(72f, 165f, 70f + sway, 232f, 82f + sway * 1.4f, 276f)
                cubicTo(98f + sway, 290f, 122f, 286f, 134f, 274f)
                lineTo(186f, 274f)
                cubicTo(198f, 286f, 222f + sway, 290f, 238f + sway * 1.4f, 276f)
                cubicTo(250f + sway, 232f, 248f, 165f, 224f, 112f)
                close()
            }
            drawPath(back, brush = backBrush)
            drawPath(back, color = outlineColor, style = stroke)
            // Soft inner wave lines
            val waveLine = Path().apply {
                moveTo(98f, 198f)
                cubicTo(90f + sway * 0.5f, 222f, 108f + sway, 246f, 102f + sway * 1.2f, 270f)
                moveTo(222f, 198f)
                cubicTo(230f + sway * 0.5f, 222f, 212f + sway, 246f, 218f + sway * 1.2f, 270f)
            }
            drawPath(waveLine, color = deep.copy(alpha = 0.28f), style = Stroke(width = 2.6f, cap = StrokeCap.Round))
        }

        HairStyle.TWIN_TAILS -> {
            // Left tail
            val leftTail = Path().apply {
                moveTo(106f, 108f)
                cubicTo(62f, 112f, 44f + sway, 178f, 52f + sway * 1.6f, 248f)
                cubicTo(68f + sway, 260f, 88f + sway * 0.8f, 248f, 94f + sway * 0.6f, 224f)
                cubicTo(98f, 192f, 94f, 148f, 112f, 126f)
                close()
            }
            drawPath(leftTail, brush = backBrush)
            drawPath(leftTail, color = outlineColor, style = stroke)
            // Right tail
            val rightTail = Path().apply {
                moveTo(214f, 108f)
                cubicTo(258f, 112f, 276f + sway, 178f, 268f + sway * 1.6f, 248f)
                cubicTo(252f + sway, 260f, 232f + sway * 0.8f, 248f, 226f + sway * 0.6f, 224f)
                cubicTo(222f, 192f, 226f, 148f, 208f, 126f)
                close()
            }
            drawPath(rightTail, brush = backBrush)
            drawPath(rightTail, color = outlineColor, style = stroke)
            // Cute ribbon ties
            val tieColor = Color(0xFFFF9EC2)
            drawCircle(tieColor, radius = 10f, center = Offset(102f, 116f))
            drawCircle(outlineColor, radius = 10f, center = Offset(102f, 116f), style = Stroke(2.4f))
            drawCircle(tieColor, radius = 10f, center = Offset(218f, 116f))
            drawCircle(outlineColor, radius = 10f, center = Offset(218f, 116f), style = Stroke(2.4f))
        }

        HairStyle.SWEET_BOB -> {
            val bob = Path().apply {
                moveTo(94f, 116f)
                cubicTo(86f, 152f, 88f, 188f, 104f, 198f)
                quadraticTo(160f, 206f, 216f, 198f)
                cubicTo(232f, 188f, 234f, 152f, 226f, 116f)
                close()
            }
            drawPath(bob, brush = backBrush)
            drawPath(bob, color = outlineColor, style = stroke)
        }

        HairStyle.HIGH_BUN -> {
            // Top voluminous bun
            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(lerp(hairColor, Color.White, 0.2f), hairColor, hairShade),
                    center = Offset(150f, 52f),
                    radius = 44f,
                ),
                topLeft = Offset(120f, 30f),
                size = Size(80f, 62f),
            )
            drawOval(
                color = outlineColor,
                topLeft = Offset(120f, 30f),
                size = Size(80f, 62f),
                style = stroke,
            )
            // Bun shine arc
            drawArc(
                color = Color.White.copy(alpha = 0.42f),
                startAngle = 205f,
                sweepAngle = 70f,
                useCenter = false,
                topLeft = Offset(132f, 39f),
                size = Size(54f, 34f),
                style = Stroke(width = 6f, cap = StrokeCap.Round),
            )
            // Soft neck wrap
            val back = Path().apply {
                moveTo(100f, 118f)
                cubicTo(94f, 148f, 104f, 178f, 128f, 182f)
                lineTo(192f, 182f)
                cubicTo(216f, 178f, 226f, 148f, 220f, 118f)
                close()
            }
            drawPath(back, brush = backBrush)
            drawPath(back, color = outlineColor, style = stroke)
            // Scrunchie
            drawRoundRect(
                color = Color(0xFFFFB4CE),
                topLeft = Offset(134f, 74f),
                size = Size(52f, 14f),
                cornerRadius = CornerRadius(7f, 7f),
            )
            drawRoundRect(
                color = outlineColor,
                topLeft = Offset(134f, 74f),
                size = Size(52f, 14f),
                cornerRadius = CornerRadius(7f, 7f),
                style = Stroke(2.4f),
            )
        }

        HairStyle.SIDE_PONY -> {
            val pony = Path().apply {
                moveTo(206f, 96f)
                cubicTo(248f, 88f, 272f + sway, 148f, 256f + sway * 1.5f, 244f)
                cubicTo(240f + sway, 260f, 218f + sway, 248f, 216f + sway * 0.7f, 214f)
                cubicTo(222f, 174f, 216f, 134f, 200f, 112f)
                close()
            }
            drawPath(pony, brush = backBrush)
            drawPath(pony, color = outlineColor, style = stroke)
            // Cute back round
            drawOval(brush = backBrush, topLeft = Offset(96f, 104f), size = Size(128f, 86f))
            drawOval(color = outlineColor, topLeft = Offset(96f, 104f), size = Size(128f, 86f), style = stroke)
            drawCircle(Color(0xFFFFD97D), radius = 9f, center = Offset(214f, 104f))
            drawCircle(outlineColor, radius = 9f, center = Offset(214f, 104f), style = Stroke(2.4f))
        }

        HairStyle.BRAID_CROWN -> {
            // Soft braided loops behind cheeks
            val back = Path().apply {
                moveTo(96f, 116f)
                cubicTo(88f, 162f, 96f, 216f, 116f, 232f)
                lineTo(204f, 232f)
                cubicTo(224f, 216f, 232f, 162f, 224f, 116f)
                close()
            }
            drawPath(back, brush = backBrush)
            drawPath(back, color = outlineColor, style = stroke)
            // Two braided tails peeking over shoulders
            listOf(110f, 210f).forEach { cx ->
                for (i in 0..3) {
                    val y = 176f + i * 19f
                    drawOval(
                        color = if (i % 2 == 0) hairColor else hairShade,
                        topLeft = Offset(cx - 12f + sway * (i * 0.15f), y),
                        size = Size(24f, 21f),
                    )
                    drawOval(
                        color = outlineColor,
                        topLeft = Offset(cx - 12f + sway * (i * 0.15f), y),
                        size = Size(24f, 21f),
                        style = Stroke(2.5f),
                    )
                }
            }
        }

        HairStyle.CURLY_PUFFS -> {
            val puffOffsets = listOf(
                Offset(84f, 92f) to 28f,
                Offset(70f, 118f) to 26f,
                Offset(78f, 146f) to 24f,
                Offset(236f, 92f) to 28f,
                Offset(250f, 118f) to 26f,
                Offset(242f, 146f) to 24f,
            )
            puffOffsets.forEach { (c, r) ->
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(lerp(hairColor, Color.White, 0.16f), hairColor, hairShade),
                        center = Offset(c.x - 6f, c.y - 6f),
                        radius = r * 1.4f,
                    ),
                    radius = r,
                    center = c,
                )
                drawCircle(outlineColor, radius = r, center = c, style = stroke)
            }
            drawOval(brush = backBrush, topLeft = Offset(94f, 102f), size = Size(132f, 88f))
            drawOval(color = outlineColor, topLeft = Offset(94f, 102f), size = Size(132f, 88f), style = stroke)
        }

        HairStyle.FAIRY_LONG -> {
            val fairy = Path().apply {
                moveTo(92f, 110f)
                cubicTo(60f, 170f, 52f + sway, 265f, 70f + sway * 1.7f, 344f)
                cubicTo(98f + sway, 358f, 126f + sway * 0.5f, 348f, 144f, 338f)
                quadraticTo(160f, 348f, 176f, 338f)
                cubicTo(194f + sway * 0.5f, 348f, 222f + sway, 358f, 250f + sway * 1.7f, 344f)
                cubicTo(268f + sway, 265f, 260f, 170f, 228f, 110f)
                close()
            }
            drawPath(fairy, brush = backBrush)
            drawPath(fairy, color = outlineColor, style = stroke)
            // Subtle fairy sparkles in hair
            drawCircle(Color.White.copy(alpha = 0.55f), radius = 3.2f, center = Offset(86f + sway, 240f))
            drawCircle(Color.White.copy(alpha = 0.5f), radius = 2.6f, center = Offset(234f + sway, 268f))
        }
    }
}

internal fun DrawScope.drawHairFront(
    style: HairStyle,
    hairColor: Color,
    hairShade: Color,
    outlineColor: Color,
) {
    val highlight = lerp(hairColor, Color.White, 0.42f)
    val crownBrush = Brush.verticalGradient(
        colors = listOf(lerp(hairColor, Color.White, 0.14f), hairColor, hairShade),
        startY = 58f,
        endY = 165f,
    )
    val stroke = Stroke(width = 3.1f, cap = StrokeCap.Round, join = StrokeJoin.Round)

    // Main top scalp dome
    val crown = Path().apply {
        moveTo(96f, 128f)
        cubicTo(90f, 80f, 122f, 58f, 160f, 58f)
        cubicTo(198f, 58f, 230f, 80f, 224f, 128f)
        // Cute soft swept bangs framing the forehead
        cubicTo(212f, 108f, 200f, 102f, 192f, 114f)
        cubicTo(182f, 102f, 172f, 100f, 160f, 116f)
        cubicTo(148f, 100f, 136f, 102f, 128f, 114f)
        cubicTo(118f, 102f, 106f, 108f, 96f, 128f)
        close()
    }
    drawPath(crown, brush = crownBrush)
    drawPath(crown, color = outlineColor, style = stroke)

    // Side framing tendrils
    val leftLock = Path().apply {
        moveTo(100f, 112f)
        cubicTo(92f, 136f, 94f, 164f, 107f, 180f)
        cubicTo(111f, 164f, 108f, 140f, 112f, 116f)
        close()
    }
    val rightLock = Path().apply {
        moveTo(220f, 112f)
        cubicTo(228f, 136f, 226f, 164f, 213f, 180f)
        cubicTo(209f, 164f, 212f, 140f, 208f, 116f)
        close()
    }
    drawPath(leftLock, brush = crownBrush)
    drawPath(leftLock, color = outlineColor, style = Stroke(width = 2.6f, join = StrokeJoin.Round))
    drawPath(rightLock, brush = crownBrush)
    drawPath(rightLock, color = outlineColor, style = Stroke(width = 2.6f, join = StrokeJoin.Round))

    // Extra braided headband detail for braid crown
    if (style == HairStyle.BRAID_CROWN) {
        for (i in 0..6) {
            val t = i / 6f
            val x = 114f + t * 92f
            val y = 84f - kotlin.math.sin(t * kotlin.math.PI).toFloat() * 14f
            drawOval(
                color = if (i % 2 == 0) highlight else hairColor,
                topLeft = Offset(x - 10f, y - 6f),
                size = Size(20f, 12f),
            )
            drawOval(
                color = outlineColor,
                topLeft = Offset(x - 10f, y - 6f),
                size = Size(20f, 12f),
                style = Stroke(2.1f),
            )
        }
    }

    // Glossy anime halo highlight across top bangs
    drawArc(
        color = highlight.copy(alpha = 0.72f),
        startAngle = 198f,
        sweepAngle = 52f,
        useCenter = false,
        topLeft = Offset(108f, 76f),
        size = Size(104f, 44f),
        style = Stroke(width = 6.5f, cap = StrokeCap.Round),
    )
    drawArc(
        color = highlight.copy(alpha = 0.65f),
        startAngle = 290f,
        sweepAngle = 44f,
        useCenter = false,
        topLeft = Offset(108f, 76f),
        size = Size(104f, 44f),
        style = Stroke(width = 6.0f, cap = StrokeCap.Round),
    )
    // Cute tiny sparkle strand dots
    drawCircle(Color.White.copy(alpha = 0.75f), radius = 3.0f, center = Offset(138f, 82f))
    drawCircle(Color.White.copy(alpha = 0.65f), radius = 2.2f, center = Offset(183f, 80f))
}
