package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.RemoveRedEye
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.WardrobeCatalog
import com.example.model.BrowStyle
import com.example.model.GemStyle
import com.example.model.LashStyle
import com.example.model.MakeupCategory
import com.example.model.SwatchOption
import com.example.ui.components.CuteDollCanvas
import com.example.ui.components.CutePrimaryButton
import com.example.ui.components.SmallRoundActionButton
import com.example.ui.components.SparkleBurstLayer
import com.example.ui.components.StudioBackdrop
import com.example.ui.components.StudioTopBar
import com.example.ui.theme.BerryInk
import com.example.ui.theme.BerryMuted
import com.example.ui.theme.BlushMist
import com.example.ui.theme.CardGlassWhite
import com.example.ui.theme.LavenderPop
import com.example.ui.theme.OutlineSoft
import com.example.ui.theme.StrawberryRose
import com.example.ui.viewmodel.StudioUiState
import com.example.ui.viewmodel.StudioViewModel
import kotlin.math.roundToInt

@Composable
fun MakeupScreen(
    state: StudioUiState,
    viewModel: StudioViewModel,
    onBack: () -> Unit,
    onGoDressUp: () -> Unit,
) {
    val activeCategory = state.makeupCategory
    val isPaintableZone = activeCategory in setOf(
        MakeupCategory.BLUSH,
        MakeupCategory.SHADOW,
        MakeupCategory.LIPS,
    )
    var touchPos by remember { mutableStateOf<Offset?>(null) }
    var brushSparkle by remember { mutableStateOf(0) }

    Box(modifier = Modifier.fillMaxSize()) {
        StudioBackdrop(imageRes = R.drawable.img_bg_makeup, scrimAlpha = 0.06f)

        Column(modifier = Modifier.fillMaxSize()) {
            StudioTopBar(
                title = "Makeup Salon",
                stars = state.stars,
                onBack = onBack,
                trailingAction = {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        SmallRoundActionButton(
                            icon = Icons.AutoMirrored.Rounded.Undo,
                            contentDesc = stringResource(R.string.cd_undo),
                            onClick = { viewModel.undo() },
                            testTag = "makeup_undo_button",
                            enabled = state.undoStack.isNotEmpty(),
                        )
                        SmallRoundActionButton(
                            icon = Icons.Rounded.AutoAwesome,
                            contentDesc = stringResource(R.string.cd_randomize),
                            onClick = { viewModel.randomizeMakeup() },
                            testTag = "makeup_random_button",
                            tint = StrawberryRose,
                        )
                    }
                },
            )

            // Interactive close-up mirror stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp)
                    .pointerInput(activeCategory, isPaintableZone) {
                        if (isPaintableZone) {
                            detectDragGestures(
                                onDragStart = { offset ->
                                    touchPos = offset
                                    viewModel.strokeMakeupBrush(0.08f)
                                    brushSparkle++
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    touchPos = change.position
                                    viewModel.strokeMakeupBrush(0.045f)
                                },
                                onDragEnd = { touchPos = null },
                                onDragCancel = { touchPos = null },
                            )
                        }
                    }
                    .pointerInput(activeCategory, isPaintableZone) {
                        if (isPaintableZone) {
                            detectTapGestures { offset ->
                                touchPos = offset
                                viewModel.strokeMakeupBrush(0.22f)
                                brushSparkle++
                                touchPos = null
                            }
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                // Soft scalloped vanity glow behind portrait
                Box(
                    modifier = Modifier
                        .size(290.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(Color.White.copy(alpha = 0.72f), Color.Transparent),
                            ),
                        ),
                )

                CuteDollCanvas(
                    look = state.look,
                    portrait = true,
                    bounceTrigger = state.bounceTrigger,
                    highlightZone = if (isPaintableZone && state.activeBrushProgress < 0.85f) activeCategory else null,
                    modifier = Modifier.fillMaxSize(),
                )

                SparkleBurstLayer(burstKey = state.sparkleTrigger + brushSparkle)

                // Floating brush indicator while painting
                touchPos?.let { pos ->
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .offset { IntOffset((pos.x - 24f).roundToInt(), (pos.y - 24f).roundToInt()) }
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(StrawberryRose.copy(alpha = 0.28f))
                            .border(2.dp, Color.White, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Brush,
                            contentDescription = null,
                            tint = StrawberryRose,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }

                // Helpful swipe-to-apply hint pill
                if (isPaintableZone) {
                    val progress = when (activeCategory) {
                        MakeupCategory.BLUSH -> state.look.makeup.blushIntensity
                        MakeupCategory.SHADOW -> state.look.makeup.shadowIntensity
                        MakeupCategory.LIPS -> state.look.makeup.lipIntensity
                        else -> 0f
                    }
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = CardGlassWhite,
                        border = BorderStroke(1.dp, OutlineSoft),
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 8.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(Icons.Rounded.Brush, null, tint = StrawberryRose, modifier = Modifier.size(16.dp))
                            Text(
                                text = if (progress >= 0.85f) "Perfect ${activeCategory.label}!" else "Tap or swipe face to blend!",
                                style = MaterialTheme.typography.labelMedium,
                                color = BerryInk,
                            )
                            LinearProgressIndicator(
                                progress = { progress.coerceIn(0f, 1f) },
                                modifier = Modifier
                                    .width(56.dp)
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = StrawberryRose,
                                trackColor = BlushMist,
                                strokeCap = StrokeCap.Round,
                            )
                        }
                    }
                }
            }

            // Glam Palette Tray
            Surface(
                shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
                color = Color(0xF5FFF8FB),
                border = BorderStroke(1.5.dp, Color.White),
                shadowElevation = 14.dp,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(top = 12.dp, bottom = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    // Category Tabs
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(MakeupCategory.entries) { category ->
                            val selected = category == activeCategory
                            Surface(
                                onClick = { viewModel.selectMakeupCategory(category) },
                                shape = RoundedCornerShape(18.dp),
                                color = if (selected) StrawberryRose else Color.White,
                                contentColor = if (selected) Color.White else BerryInk,
                                border = BorderStroke(1.2.dp, if (selected) StrawberryRose else OutlineSoft),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("makeup_tab_${category.name.lowercase()}"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = makeupCategoryIcon(category),
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Text(
                                        text = category.label,
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            }
                        }
                    }

                    // Active Swatch / Option Row
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(82.dp),
                        contentAlignment = Alignment.CenterStart,
                    ) {
                        when (activeCategory) {
                            MakeupCategory.SKIN -> SwatchRow(
                                options = WardrobeCatalog.skinTones,
                                selectedId = state.look.makeup.skinId,
                                onSelect = { viewModel.selectSkin(it) },
                            )
                            MakeupCategory.EYES -> SwatchRow(
                                options = WardrobeCatalog.eyeColors,
                                selectedId = state.look.makeup.eyeColorId,
                                onSelect = { viewModel.selectEyeColor(it) },
                            )
                            MakeupCategory.SHADOW -> SwatchRow(
                                options = WardrobeCatalog.shadowColors,
                                selectedId = state.look.makeup.shadowColorId,
                                onSelect = { viewModel.selectShadowColor(it) },
                            )
                            MakeupCategory.BLUSH -> SwatchRow(
                                options = WardrobeCatalog.blushColors,
                                selectedId = state.look.makeup.blushColorId,
                                onSelect = { viewModel.selectBlushColor(it) },
                            )
                            MakeupCategory.LIPS -> SwatchRow(
                                options = WardrobeCatalog.lipColors,
                                selectedId = state.look.makeup.lipColorId,
                                onSelect = { viewModel.selectLipColor(it) },
                            )
                            MakeupCategory.BROWS -> PillOptionRow(
                                items = BrowStyle.entries.map { it.name to it.displayName },
                                selectedKey = state.look.makeup.browStyle.name,
                                onSelect = { key -> viewModel.selectBrowStyle(BrowStyle.valueOf(key)) },
                            )
                            MakeupCategory.LASHES -> PillOptionRow(
                                items = LashStyle.entries.map { it.name to it.displayName },
                                selectedKey = state.look.makeup.lashStyle.name,
                                onSelect = { key -> viewModel.selectLashStyle(LashStyle.valueOf(key)) },
                            )
                            MakeupCategory.GEMS -> PillOptionRow(
                                items = GemStyle.entries.map { it.name to it.displayName },
                                selectedKey = state.look.makeup.gemStyle.name,
                                onSelect = { key -> viewModel.selectGemStyle(GemStyle.valueOf(key)) },
                            )
                        }
                    }

                    // Bottom Action Strip
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        SmallRoundActionButton(
                            icon = Icons.Rounded.CleaningServices,
                            contentDesc = stringResource(R.string.cd_reset),
                            onClick = { viewModel.resetMakeup() },
                            testTag = "makeup_reset_button",
                            tint = BerryMuted,
                        )
                        if (activeCategory == MakeupCategory.LIPS) {
                            Surface(
                                onClick = { viewModel.toggleLipGloss() },
                                shape = RoundedCornerShape(22.dp),
                                color = if (state.look.makeup.glossyLips) Color(0xFFFFE0EE) else Color.White,
                                border = BorderStroke(1.2.dp, if (state.look.makeup.glossyLips) StrawberryRose else OutlineSoft),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("lip_gloss_toggle"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(Icons.Rounded.WaterDrop, null, tint = StrawberryRose, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = if (state.look.makeup.glossyLips) "Gloss On" else "Matte",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = BerryInk,
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        CutePrimaryButton(
                            text = "Dress-Up",
                            icon = Icons.AutoMirrored.Rounded.ArrowForward,
                            onClick = onGoDressUp,
                            containerColor = LavenderPop,
                            modifier = Modifier.testTag("makeup_next_dressup_button"),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SwatchRow(
    options: List<SwatchOption>,
    selectedId: String,
    onSelect: (String) -> Unit,
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items(options, key = { it.id }) { option ->
            val selected = option.id == selectedId
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onSelect(option.id) }
                    .padding(horizontal = 4.dp, vertical = 2.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(option.secondaryColor, option.color),
                                radius = 64f,
                            ),
                        )
                        .border(
                            width = if (selected) 3.dp else 1.5.dp,
                            color = if (selected) StrawberryRose else Color.White,
                            shape = CircleShape,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    if (selected) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = option.name,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = option.name,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Bold,
                    ),
                    color = if (selected) StrawberryRose else BerryMuted,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun PillOptionRow(
    items: List<Pair<String, String>>,
    selectedKey: String,
    onSelect: (String) -> Unit,
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items(items, key = { it.first }) { (key, label) ->
            val selected = key == selectedKey
            Surface(
                onClick = { onSelect(key) },
                shape = RoundedCornerShape(20.dp),
                color = if (selected) BlushMist else Color.White,
                border = BorderStroke(if (selected) 2.dp else 1.2.dp, if (selected) StrawberryRose else OutlineSoft),
                shadowElevation = if (selected) 3.dp else 1.dp,
                modifier = Modifier.height(50.dp),
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (selected) StrawberryRose else BerryInk,
                    )
                }
            }
        }
    }
}

private fun makeupCategoryIcon(category: MakeupCategory) = when (category) {
    MakeupCategory.SKIN -> Icons.Rounded.Face
    MakeupCategory.BROWS -> Icons.Rounded.Brush
    MakeupCategory.EYES -> Icons.Rounded.RemoveRedEye
    MakeupCategory.SHADOW -> Icons.Rounded.AutoAwesome
    MakeupCategory.LASHES -> Icons.Rounded.RemoveRedEye
    MakeupCategory.BLUSH -> Icons.Rounded.Favorite
    MakeupCategory.LIPS -> Icons.Rounded.WaterDrop
    MakeupCategory.GEMS -> Icons.Rounded.AutoAwesome
}
