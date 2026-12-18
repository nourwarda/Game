package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.DollPose
import com.example.model.PhotoBackdrop
import com.example.model.PhotoFrameStyle
import com.example.model.PhotoScoreResult
import com.example.ui.components.CuteDollCanvas
import com.example.ui.components.CutePrimaryButton
import com.example.ui.components.SparkleBurstLayer
import com.example.ui.components.StudioBackdrop
import com.example.ui.components.StudioTopBar
import com.example.ui.components.backdropRes
import com.example.ui.theme.BerryInk
import com.example.ui.theme.BerryMuted
import com.example.ui.theme.BlushMist
import com.example.ui.theme.ButterGold
import com.example.ui.theme.ButterGoldSoft
import com.example.ui.theme.LavenderPop
import com.example.ui.theme.MintMacaroon
import com.example.ui.theme.MintSoft
import com.example.ui.theme.OutlineSoft
import com.example.ui.theme.StrawberryRose
import com.example.ui.viewmodel.StudioUiState
import com.example.ui.viewmodel.StudioViewModel

@Composable
fun PhotoShootScreen(
    state: StudioUiState,
    viewModel: StudioViewModel,
    onBack: () -> Unit,
    onOpenLookbook: () -> Unit,
) {
    var flashKey by remember { mutableStateOf(0) }
    val flashAlpha = remember { Animatable(0f) }

    LaunchedEffect(flashKey) {
        if (flashKey > 0) {
            flashAlpha.snapTo(0.95f)
            flashAlpha.animateTo(0f, animationSpec = tween(420))
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        StudioBackdrop(imageRes = backdropRes(state.selectedBackdrop), scrimAlpha = 0.14f)

        Column(modifier = Modifier.fillMaxSize()) {
            StudioTopBar(
                title = "Photo Shoot",
                stars = state.stars,
                onBack = onBack,
            )

            // Framed preview photo card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 24.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center,
            ) {
                FramedPhotoPreview(
                    state = state,
                    modifier = Modifier
                        .widthIn(max = 320.dp)
                        .aspectRatio(0.72f),
                )
                SparkleBurstLayer(
                    burstKey = state.sparkleTrigger,
                    confettiMode = state.photoScoreResult != null,
                )
            }

            // Pose / Backdrop / Frame controls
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
                        .padding(vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ChoiceChipStrip(
                        title = "Pose",
                        items = DollPose.entries.map { it.name to it.displayName },
                        selectedKey = state.selectedPose.name,
                        accent = StrawberryRose,
                        onSelect = { viewModel.selectPose(DollPose.valueOf(it)) },
                    )
                    ChoiceChipStrip(
                        title = "Scene",
                        items = PhotoBackdrop.entries.map { it.name to it.displayName },
                        selectedKey = state.selectedBackdrop.name,
                        accent = LavenderPop,
                        onSelect = { viewModel.selectBackdrop(PhotoBackdrop.valueOf(it)) },
                    )
                    ChoiceChipStrip(
                        title = "Frame",
                        items = PhotoFrameStyle.entries.map { it.name to it.displayName },
                        selectedKey = state.selectedFrame.name,
                        accent = MintMacaroon,
                        onSelect = { viewModel.selectFrame(PhotoFrameStyle.valueOf(it)) },
                    )
                    Spacer(Modifier.height(2.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp),
                    ) {
                        CutePrimaryButton(
                            text = "Snap Photo & Score!",
                            icon = Icons.Rounded.CameraAlt,
                            containerColor = StrawberryRose,
                            onClick = {
                                flashKey++
                                viewModel.snapPhotoAndSave()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("snap_photo_button"),
                        )
                    }
                }
            }
        }

        // Camera flash overlay
        if (flashAlpha.value > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White.copy(alpha = flashAlpha.value)),
            )
        }

        // Joyful Style Score Reveal Card
        AnimatedVisibility(
            visible = state.photoScoreResult != null,
            enter = fadeIn(tween(220)) + scaleIn(initialScale = 0.85f),
            exit = fadeOut(tween(180)),
            modifier = Modifier.align(Alignment.Center),
        ) {
            state.photoScoreResult?.let { result ->
                ScoreRevealOverlay(
                    result = result,
                    challengeTitle = state.activeChallenge.title,
                    onNextChallenge = { viewModel.dismissScoreAndNextChallenge() },
                    onOpenLookbook = {
                        viewModel.dismissScore()
                        onOpenLookbook()
                    },
                    onKeepPosing = { viewModel.dismissScore() },
                )
            }
        }
    }
}

@Composable
private fun FramedPhotoPreview(
    state: StudioUiState,
    modifier: Modifier = Modifier,
) {
    val frameColor = when (state.selectedFrame) {
        PhotoFrameStyle.POLAROID -> Color.White
        PhotoFrameStyle.HEARTS -> Color(0xFFFFD8E8)
        PhotoFrameStyle.GOLD_STAR -> Color(0xFFFFF2C6)
        PhotoFrameStyle.MAGAZINE -> Color(0xFFF3ECFF)
    }
    val borderColor = when (state.selectedFrame) {
        PhotoFrameStyle.POLAROID -> OutlineSoft
        PhotoFrameStyle.HEARTS -> StrawberryRose.copy(alpha = 0.7f)
        PhotoFrameStyle.GOLD_STAR -> ButterGold
        PhotoFrameStyle.MAGAZINE -> LavenderPop
    }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = frameColor,
        border = BorderStroke(2.5.dp, borderColor),
        shadowElevation = 10.dp,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (state.selectedFrame == PhotoFrameStyle.MAGAZINE) {
                Text(
                    text = "PETAL POP",
                    style = MaterialTheme.typography.titleLarge,
                    color = StrawberryRose,
                    modifier = Modifier.padding(bottom = 4.dp),
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp)),
            ) {
                Image(
                    painter = painterResource(id = backdropRes(state.selectedBackdrop)),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                CuteDollCanvas(
                    look = state.look,
                    pose = state.selectedPose,
                    bounceTrigger = state.bounceTrigger,
                )
                if (state.selectedFrame == PhotoFrameStyle.HEARTS) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = StrawberryRose,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .size(22.dp),
                    )
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = StrawberryRose.copy(alpha = 0.85f),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                            .size(18.dp),
                    )
                } else if (state.selectedFrame == PhotoFrameStyle.GOLD_STAR) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = ButterGold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .size(24.dp),
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = state.activeChallenge.title,
                style = MaterialTheme.typography.titleMedium,
                color = BerryInk,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun ChoiceChipStrip(
    title: String,
    items: List<Pair<String, String>>,
    selectedKey: String,
    accent: Color,
    onSelect: (String) -> Unit,
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        item {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = BerryMuted,
                modifier = Modifier.padding(end = 4.dp),
            )
        }
        items(items, key = { it.first }) { (key, label) ->
            val selected = key == selectedKey
            Surface(
                onClick = { onSelect(key) },
                shape = RoundedCornerShape(18.dp),
                color = if (selected) accent else Color.White,
                contentColor = if (selected) Color.White else BerryInk,
                border = BorderStroke(1.2.dp, if (selected) accent else OutlineSoft),
                modifier = Modifier.height(48.dp),
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreRevealOverlay(
    result: PhotoScoreResult,
    challengeTitle: String,
    onNextChallenge: () -> Unit,
    onOpenLookbook: () -> Unit,
    onKeepPosing: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BerryInk.copy(alpha = 0.36f))
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            shape = RoundedCornerShape(30.dp),
            color = Color.White,
            border = BorderStroke(2.5.dp, BlushMist),
            shadowElevation = 16.dp,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 360.dp),
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = result.compliment,
                    style = MaterialTheme.typography.headlineSmall,
                    color = StrawberryRose,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = "$challengeTitle Photoshoot Saved!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = BerryMuted,
                    textAlign = TextAlign.Center,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    for (i in 1..5) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = if (i <= result.starRating) ButterGold else OutlineSoft,
                            modifier = Modifier.size(34.dp),
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = ButterGoldSoft,
                    border = BorderStroke(1.2.dp, ButterGold.copy(alpha = 0.6f)),
                ) {
                    Text(
                        text = "+${result.bonusStars} Stars Earned!",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = BerryInk,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
                if (result.matchedTags.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        result.matchedTags.forEach { tag ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MintSoft,
                            ) {
                                Text(
                                    text = tag.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF1E7E63),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                        }
                    }
                }
                CutePrimaryButton(
                    text = "Next Style Challenge",
                    icon = Icons.Rounded.AutoAwesome,
                    onClick = onNextChallenge,
                    containerColor = StrawberryRose,
                    modifier = Modifier.fillMaxWidth().testTag("next_challenge_button"),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Surface(
                        onClick = onOpenLookbook,
                        shape = RoundedCornerShape(22.dp),
                        color = BlushMist,
                        modifier = Modifier.weight(1f).height(48.dp),
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(Icons.Rounded.PhotoLibrary, null, tint = StrawberryRose, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.size(6.dp))
                            Text("Lookbook", style = MaterialTheme.typography.labelLarge, color = BerryInk)
                        }
                    }
                    Surface(
                        onClick = onKeepPosing,
                        shape = RoundedCornerShape(22.dp),
                        color = Color(0xFFF6F2FA),
                        modifier = Modifier.weight(1f).height(48.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("Keep Posing", style = MaterialTheme.typography.labelLarge, color = BerryInk)
                        }
                    }
                }
            }
        }
    }
}
