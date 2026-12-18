package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.data.WardrobeCatalog
import com.example.model.BrowStyle
import com.example.model.DollPose
import com.example.model.GemStyle
import com.example.model.LashStyle
import com.example.model.LookState
import com.example.model.MakeupCategory
import kotlin.math.min
import kotlin.math.sin

@Composable
fun CuteDollCanvas(
    look: LookState,
    modifier: Modifier = Modifier,
    portrait: Boolean = false,
    pose: DollPose = DollPose.SWEET_WAVE,
    bounceTrigger: Int = 0,
    highlightZone: MakeupCategory? = null,
    contentDesc: String = "Styled character preview",
) {
    val infinite = rememberInfiniteTransition(label = "doll_idle")
    val breath by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "breath",
    )
    val blinkPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "blink",
    )
    val sway by infinite.animateFloat(
        initialValue = -3.2f,
        targetValue = 3.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "sway",
    )
    val pulse by infinite.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse",
    )

    val popAnim = remember { Animatable(1f) }
    LaunchedEffect(bounceTrigger) {
        if (bounceTrigger > 0) {
            popAnim.snapTo(1.055f)
            popAnim.animateTo(1f, animationSpec = spring(dampingRatio = 0.42f, stiffness = 340f))
        }
    }
    val popScale = popAnim.value
    val twirlShift = if (pose == DollPose.PRINCESS_TWIRL) 10f + sin(breath * Math.PI).toFloat() * 4f else 0f
    val isBlinking = (blinkPhase in 0.92f..0.97f)

    val skin = WardrobeCatalog.skinById(look.makeup.skinId)
    val hair = WardrobeCatalog.hairColorById(look.outfit.hairColorId)
    val eye = WardrobeCatalog.eyeColorById(look.makeup.eyeColorId)
    val shadow = WardrobeCatalog.shadowById(look.makeup.shadowColorId)
    val blush = WardrobeCatalog.blushById(look.makeup.blushColorId)
    val lip = WardrobeCatalog.lipById(look.makeup.lipColorId)
    val outlineColor = Color(0xFF4F2A3E)

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .semantics { contentDescription = contentDesc },
    ) {
        val logicalW = if (portrait) 216f else 300f
        val logicalH = if (portrait) 220f else 486f
        val baseScale = min(size.width / logicalW, size.height / logicalH)
        val scale = baseScale * popScale
        val centerOffsetX = (size.width - logicalW * scale) / 2f
        val centerOffsetY = (size.height - logicalH * scale) / 2f

        val originX = if (portrait) 160f - logicalW / 2f else 160f - logicalW / 2f
        val originY = if (portrait) 28f else 6f
        val bobY = if (portrait) breath * 2.2f else breath * 3.8f

        withTransform({
            translate(left = centerOffsetX, top = centerOffsetY)
            scale(scaleX = scale, scaleY = scale, pivot = Offset.Zero)
            translate(left = -originX, top = -originY + bobY)
        }) {
            if (!portrait) {
                // Soft contact ground shadow
                drawOval(
                    color = Color(0xFF8C4C6A).copy(alpha = 0.16f),
                    topLeft = Offset(94f, 456f - bobY * 0.4f),
                    size = Size(132f, 22f),
                )
            }

            // 1. Back hair layer
            drawHairBack(look.outfit.hairStyle, hair.color, hair.secondaryColor, outlineColor, sway)

            // 2. Full-body legs, arms, neck
            if (!portrait) {
                drawLegs(skin.color, skin.secondaryColor, outlineColor)
                drawShoes(look.outfit.shoeStyle, outlineColor)
            }

            drawArms(skin.color, skin.secondaryColor, outlineColor, pose, portrait)
            drawNeck(skin.color, skin.secondaryColor, outlineColor)

            // 3. Outfit layer
            drawOutfit(look.outfit, outlineColor, twirlShift)

            // 4. Jewelry necklace & earrings
            drawJewelry(look.outfit.jewelryAccessory, outlineColor)

            // 5. Head & Ears
            drawHead(skin.color, skin.secondaryColor, outlineColor)

            // 6. Makeup Layers (shadow -> eyes -> lashes -> brows -> blush -> lips -> gems)
            drawEyeshadow(
                color = shadow.color,
                intensity = if (look.makeup.shadowColorId == "none") 0f else look.makeup.shadowIntensity,
            )
            drawEyes(
                irisMain = eye.color,
                irisLight = eye.secondaryColor,
                outlineColor = outlineColor,
                isBlinking = isBlinking,
                winkRight = pose == DollPose.WINK_PEACE,
                lashStyle = look.makeup.lashStyle,
            )
            drawBrows(look.makeup.browStyle, lerp(hair.secondaryColor, outlineColor, 0.35f))
            drawBlush(
                color = blush.color,
                intensity = if (look.makeup.blushColorId == "none") 0f else look.makeup.blushIntensity,
            )
            drawCuteNose(skin.secondaryColor)
            drawLips(
                lipColor = lip.color,
                lipHighlight = lip.secondaryColor,
                intensity = if (look.makeup.lipColorId == "none") 0f else look.makeup.lipIntensity,
                glossy = look.makeup.glossyLips,
                outlineColor = outlineColor,
            )
            drawFaceGems(look.makeup.gemStyle)

            // 7. Front hair bangs + Head accessories
            drawHairFront(look.outfit.hairStyle, hair.color, hair.secondaryColor, outlineColor)
            drawHeadAccessory(look.outfit.headAccessory, outlineColor)

            // 8. Bag / Wand prop (full body)
            if (!portrait) {
                drawBagAccessory(look.outfit.bagAccessory, outlineColor)
            }

            // 9. Optional interactive Makeup Salon pulsing guide rings
            if (highlightZone != null) {
                drawMakeupGuideZone(highlightZone, pulse)
            }
        }
    }
}

private fun DrawScope.drawNeck(skin: Color, skinShade: Color, outlineColor: Color) {
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(skinShade, skin), 174f, 206f),
        topLeft = Offset(146f, 174f),
        size = Size(28f, 34f),
        cornerRadius = CornerRadius(10f, 10f),
    )
    drawLine(outlineColor, Offset(147f, 178f), Offset(147f, 202f), strokeWidth = 2.6f, cap = StrokeCap.Round)
    drawLine(outlineColor, Offset(173f, 178f), Offset(173f, 202f), strokeWidth = 2.6f, cap = StrokeCap.Round)
}

private fun DrawScope.drawLegs(skin: Color, skinShade: Color, outlineColor: Color) {
    val legBrush = Brush.horizontalGradient(listOf(skin, lerp(skin, Color.White, 0.1f), skinShade))
    val stroke = Stroke(width = 2.8f, cap = StrokeCap.Round)
    listOf(127f, 173f).forEach { x ->
        drawRoundRect(brush = legBrush, topLeft = Offset(x, 348f), size = Size(22f, 92f), cornerRadius = CornerRadius(11f, 11f))
        drawRoundRect(color = outlineColor, topLeft = Offset(x, 348f), size = Size(22f, 92f), cornerRadius = CornerRadius(11f, 11f), style = stroke)
        // Soft knee highlight blush
        drawOval(skinShade.copy(alpha = 0.4f), Offset(x + 4f, 392f), Size(14f, 10f))
    }
}

private fun DrawScope.drawArms(
    skin: Color,
    skinShade: Color,
    outlineColor: Color,
    pose: DollPose,
    portrait: Boolean,
) {
    val stroke = Stroke(width = 2.8f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val leftArm = Path().apply {
        if (pose == DollPose.HEART_HANDS && !portrait) {
            moveTo(118f, 212f)
            quadraticTo(96f, 240f, 126f, 250f)
            lineTo(132f, 238f)
            quadraticTo(114f, 232f, 128f, 216f)
        } else {
            moveTo(118f, 212f)
            cubicTo(100f, 242f, 92f, 276f, 92f, 304f)
            lineTo(108f, 304f)
            cubicTo(110f, 276f, 116f, 246f, 128f, 222f)
        }
        close()
    }
    drawPath(leftArm, color = skin)
    drawPath(leftArm, color = outlineColor, style = stroke)
    if (!portrait && pose != DollPose.HEART_HANDS) {
        drawCircle(skin, radius = 9.5f, center = Offset(100f, 308f))
        drawCircle(outlineColor, radius = 9.5f, center = Offset(100f, 308f), style = Stroke(2.4f))
    }

    val rightArm = Path().apply {
        when {
            !portrait && (pose == DollPose.SWEET_WAVE || pose == DollPose.WINK_PEACE) -> {
                moveTo(202f, 212f)
                cubicTo(228f, 214f, 246f, 196f, 248f, 168f)
                lineTo(234f, 168f)
                cubicTo(232f, 190f, 218f, 200f, 198f, 206f)
            }
            pose == DollPose.HEART_HANDS && !portrait -> {
                moveTo(202f, 212f)
                quadraticTo(224f, 240f, 194f, 250f)
                lineTo(188f, 238f)
                quadraticTo(206f, 232f, 192f, 216f)
            }
            else -> {
                moveTo(202f, 212f)
                cubicTo(220f, 242f, 228f, 276f, 228f, 304f)
                lineTo(212f, 304f)
                cubicTo(210f, 276f, 204f, 246f, 192f, 222f)
            }
        }
        close()
    }
    drawPath(rightArm, color = skin)
    drawPath(rightArm, color = outlineColor, style = stroke)
    if (!portrait) {
        val handCenter = when (pose) {
            DollPose.SWEET_WAVE, DollPose.WINK_PEACE -> Offset(241f, 165f)
            DollPose.HEART_HANDS -> Offset(160f, 244f)
            else -> Offset(220f, 308f)
        }
        if (pose == DollPose.HEART_HANDS) {
            drawHeart(Offset(160f, 244f), 9f, Color(0xFFFF6CA2))
        } else {
            drawCircle(skin, radius = 9.5f, center = handCenter)
            drawCircle(outlineColor, radius = 9.5f, center = handCenter, style = Stroke(2.4f))
        }
    }
    // Slight warm shoulder dimple
    drawCircle(skinShade.copy(alpha = 0.25f), radius = 4f, center = Offset(116f, 220f))
}

private fun DrawScope.drawHead(skin: Color, skinShade: Color, outlineColor: Color) {
    val stroke = Stroke(width = 3.2f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    // Ears
    drawOval(color = skin, topLeft = Offset(94f, 126f), size = Size(18f, 24f))
    drawOval(color = outlineColor, topLeft = Offset(94f, 126f), size = Size(18f, 24f), style = Stroke(2.6f))
    drawOval(color = skin, topLeft = Offset(208f, 126f), size = Size(18f, 24f))
    drawOval(color = outlineColor, topLeft = Offset(208f, 126f), size = Size(18f, 24f), style = Stroke(2.6f))

    // Cute rounded chin face shape
    val face = Path().apply {
        moveTo(104f, 122f)
        cubicTo(104f, 78f, 128f, 68f, 160f, 68f)
        cubicTo(192f, 68f, 216f, 78f, 216f, 122f)
        cubicTo(216f, 160f, 194f, 184f, 160f, 186f)
        cubicTo(126f, 184f, 104f, 160f, 104f, 122f)
        close()
    }
    drawPath(
        face,
        brush = Brush.radialGradient(
            colors = listOf(lerp(skin, Color.White, 0.22f), skin, skinShade),
            center = Offset(160f, 124f),
            radius = 74f,
        ),
    )
    drawPath(face, color = outlineColor, style = stroke)
}

private fun DrawScope.drawEyeshadow(color: Color, intensity: Float) {
    if (intensity <= 0.02f) return
    val a = (intensity * 0.62f).coerceIn(0f, 0.72f)
    listOf(134f, 186f).forEach { cx ->
        drawOval(
            brush = Brush.radialGradient(
                colors = listOf(color.copy(alpha = a), color.copy(alpha = a * 0.35f), Color.Transparent),
                center = Offset(cx, 128f),
                radius = 24f,
            ),
            topLeft = Offset(cx - 24f, 110f),
            size = Size(48f, 34f),
        )
    }
}

private fun DrawScope.drawEyes(
    irisMain: Color,
    irisLight: Color,
    outlineColor: Color,
    isBlinking: Boolean,
    winkRight: Boolean,
    lashStyle: LashStyle,
) {
    val eyeCenters = listOf(135f, 185f)
    eyeCenters.forEachIndexed { idx, cx ->
        val closed = isBlinking || (winkRight && idx == 1)
        if (closed) {
            drawArc(
                color = outlineColor,
                startAngle = 15f,
                sweepAngle = 150f,
                useCenter = false,
                topLeft = Offset(cx - 15f, 128f),
                size = Size(30f, 18f),
                style = Stroke(width = 3.8f, cap = StrokeCap.Round),
            )
        } else {
            // Soft sclera
            drawOval(color = Color.White, topLeft = Offset(cx - 16f, 119f), size = Size(32f, 32f))
            // Large glossy iris
            drawOval(
                brush = Brush.verticalGradient(
                    colors = listOf(lerp(irisMain, Color(0xFF1F0C18), 0.35f), irisMain, irisLight),
                    startY = 121f,
                    endY = 150f,
                ),
                topLeft = Offset(cx - 12.5f, 122f),
                size = Size(25f, 27f),
            )
            // Pupil
            drawOval(color = Color(0xFF28121E), topLeft = Offset(cx - 6.5f, 129f), size = Size(13f, 14f))
            // Bottom glowing crescent reflection
            drawArc(
                color = irisLight.copy(alpha = 0.85f),
                startAngle = 18f,
                sweepAngle = 144f,
                useCenter = false,
                topLeft = Offset(cx - 9f, 134f),
                size = Size(18f, 11f),
                style = Stroke(width = 3.5f, cap = StrokeCap.Round),
            )
            // Dual kawaii eye sparkles
            drawCircle(Color.White, radius = 5.2f, center = Offset(cx - 5f, 128f))
            drawCircle(Color.White, radius = 2.6f, center = Offset(cx + 6f, 141f))

            // Upper lash line
            val lashWidth = when (lashStyle) {
                LashStyle.NATURAL -> 3.6f
                LashStyle.DOLL -> 5.0f
                LashStyle.WINGED -> 5.2f
                LashStyle.GLITTER -> 5.0f
            }
            drawArc(
                color = outlineColor,
                startAngle = 192f,
                sweepAngle = 156f,
                useCenter = false,
                topLeft = Offset(cx - 17f, 117f),
                size = Size(34f, 24f),
                style = Stroke(width = lashWidth, cap = StrokeCap.Round),
            )
            // Outer lashes
            val dir = if (idx == 0) -1f else 1f
            if (lashStyle == LashStyle.DOLL || lashStyle == LashStyle.WINGED || lashStyle == LashStyle.GLITTER) {
                drawLine(
                    outlineColor,
                    Offset(cx + dir * 15f, 126f),
                    Offset(cx + dir * 23f, 120f),
                    strokeWidth = if (lashStyle == LashStyle.WINGED) 4.0f else 3.0f,
                    cap = StrokeCap.Round,
                )
            }
            if (lashStyle == LashStyle.DOLL || lashStyle == LashStyle.GLITTER) {
                drawLine(outlineColor, Offset(cx + dir * 12f, 121f), Offset(cx + dir * 19f, 113f), strokeWidth = 2.6f, cap = StrokeCap.Round)
            }
            if (lashStyle == LashStyle.GLITTER) {
                drawSparkleStar(Offset(cx + dir * 17f, 116f), 4.5f, Color(0xFFFFE585))
            }
        }
    }
}

private fun DrawScope.drawBrows(style: BrowStyle, color: Color) {
    val stroke = Stroke(width = 3f, cap = StrokeCap.Round)
    listOf(134f, 186f).forEachIndexed { idx, cx ->
        val path = Path().apply {
            when (style) {
                BrowStyle.SOFT -> {
                    moveTo(cx - 12f, 108f)
                    quadraticTo(cx, 103f, cx + 12f, 108f)
                }
                BrowStyle.ARCHED -> {
                    val peak = if (idx == 0) cx - 4f else cx + 4f
                    moveTo(cx - 13f, 109f)
                    quadraticTo(peak, 99f, cx + 13f, 108f)
                }
                BrowStyle.CUTE -> {
                    moveTo(cx - 10f, 107f)
                    quadraticTo(cx, 101f, cx + 10f, 107f)
                }
            }
        }
        drawPath(path, color = color, style = stroke)
    }
}

private fun DrawScope.drawBlush(color: Color, intensity: Float) {
    if (intensity <= 0.02f) return
    val alpha = (intensity * 0.62f).coerceIn(0f, 0.72f)
    listOf(124f, 196f).forEach { cx ->
        drawOval(
            brush = Brush.radialGradient(
                colors = listOf(color.copy(alpha = alpha), color.copy(alpha = alpha * 0.25f), Color.Transparent),
                center = Offset(cx, 152f),
                radius = 18f,
            ),
            topLeft = Offset(cx - 19f, 140f),
            size = Size(38f, 24f),
        )
    }
}

private fun DrawScope.drawCuteNose(skinShade: Color) {
    drawCircle(skinShade.copy(alpha = 0.75f), radius = 2.0f, center = Offset(160f, 150f))
}

private fun DrawScope.drawLips(
    lipColor: Color,
    lipHighlight: Color,
    intensity: Float,
    glossy: Boolean,
    outlineColor: Color,
) {
    if (intensity <= 0.02f) {
        // Sweet bare smile
        drawArc(
            color = outlineColor,
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(150f, 158f),
            size = Size(20f, 11f),
            style = Stroke(width = 2.6f, cap = StrokeCap.Round),
        )
        return
    }
    val tint = lipColor.copy(alpha = (0.35f + intensity * 0.65f).coerceIn(0f, 1f))
    val mouthPath = Path().apply {
        moveTo(146f, 165f)
        quadraticTo(154f, 159f, 160f, 163f)
        quadraticTo(166f, 159f, 174f, 165f)
        cubicTo(170f, 176f, 150f, 176f, 146f, 165f)
        close()
    }
    drawPath(mouthPath, color = tint)
    drawPath(mouthPath, color = outlineColor.copy(alpha = 0.55f), style = Stroke(width = 1.6f, join = StrokeJoin.Round))
    // Smile center crease
    drawArc(
        color = outlineColor.copy(alpha = 0.45f),
        startAngle = 18f,
        sweepAngle = 144f,
        useCenter = false,
        topLeft = Offset(150f, 161f),
        size = Size(20f, 6f),
        style = Stroke(width = 1.5f, cap = StrokeCap.Round),
    )
    if (glossy) {
        drawOval(
            color = lipHighlight.copy(alpha = 0.65f * intensity),
            topLeft = Offset(154f, 168f),
            size = Size(9f, 4f),
        )
        drawCircle(Color.White.copy(alpha = 0.85f * intensity), radius = 1.9f, center = Offset(156f, 169.5f))
    }
}

private fun DrawScope.drawFaceGems(style: GemStyle) {
    when (style) {
        GemStyle.NONE -> Unit
        GemStyle.PEARLS -> {
            listOf(Offset(118f, 148f), Offset(126f, 155f), Offset(202f, 148f), Offset(194f, 155f)).forEach { pt ->
                drawCircle(Color(0xFFFFFBF7), radius = 3.2f, center = pt)
                drawCircle(Color(0xFFD2A4B8), radius = 3.2f, center = pt, style = Stroke(0.9f))
            }
        }
        GemStyle.HEARTS -> {
            drawHeart(Offset(122f, 149f), 4.6f, Color(0xFFEA4C84))
            drawHeart(Offset(198f, 149f), 4.6f, Color(0xFFEA4C84))
        }
        GemStyle.STARS -> {
            drawSparkleStar(Offset(120f, 147f), 5.6f, Color(0xFFFFDC6E))
            drawSparkleStar(Offset(200f, 147f), 5.6f, Color(0xFFFFDC6E))
            drawSparkleStar(Offset(160f, 108f), 4.2f, Color(0xFFFFE585))
        }
        GemStyle.PETALS -> {
            listOf(Offset(119f, 149f), Offset(201f, 149f)).forEach { c ->
                drawOval(Color(0xFFFF9CC0), Offset(c.x - 4.5f, c.y - 2.5f), Size(9f, 5f))
                drawCircle(Color(0xFFFFF1A8), radius = 1.8f, center = c)
            }
        }
    }
}

private fun DrawScope.drawMakeupGuideZone(zone: MakeupCategory, pulse: Float) {
    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)
    val guideColor = Color(0xFFEA4C84).copy(alpha = pulse)
    val stroke = Stroke(width = 2.8f, pathEffect = dash, cap = StrokeCap.Round)

    when (zone) {
        MakeupCategory.SHADOW -> {
            drawOval(guideColor, Offset(115f, 112f), Size(40f, 22f), style = stroke)
            drawOval(guideColor, Offset(165f, 112f), Size(40f, 22f), style = stroke)
        }
        MakeupCategory.BLUSH -> {
            drawOval(guideColor, Offset(104f, 138f), Size(40f, 26f), style = stroke)
            drawOval(guideColor, Offset(176f, 138f), Size(40f, 26f), style = stroke)
        }
        MakeupCategory.LIPS -> {
            drawOval(guideColor, Offset(138f, 154f), Size(44f, 26f), style = stroke)
        }
        MakeupCategory.BROWS -> {
            drawRoundRect(guideColor, Offset(118f, 96f), Size(84f, 18f), CornerRadius(9f, 9f), style = stroke)
        }
        MakeupCategory.EYES, MakeupCategory.LASHES -> {
            drawOval(guideColor, Offset(116f, 116f), Size(38f, 38f), style = stroke)
            drawOval(guideColor, Offset(166f, 116f), Size(38f, 38f), style = stroke)
        }
        MakeupCategory.GEMS -> {
            drawCircle(guideColor, radius = 11f, center = Offset(121f, 149f), style = stroke)
            drawCircle(guideColor, radius = 11f, center = Offset(199f, 149f), style = stroke)
        }
        MakeupCategory.SKIN -> {
            drawOval(guideColor, Offset(100f, 70f), Size(120f, 120f), style = stroke)
        }
    }
}
