package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.LookbookEntry
import com.example.model.StudioScreen
import com.example.ui.components.CuteDollCanvas
import com.example.ui.components.SparkleBurstLayer
import com.example.ui.components.StarCounterPill
import com.example.ui.components.StudioBackdrop
import com.example.ui.theme.BerryInk
import com.example.ui.theme.BerryMuted
import com.example.ui.theme.BlushMist
import com.example.ui.theme.ButterGold
import com.example.ui.theme.CardGlassWhite
import com.example.ui.theme.LavenderPop
import com.example.ui.theme.LavenderSoft
import com.example.ui.theme.MintMacaroon
import com.example.ui.theme.MintSoft
import com.example.ui.theme.OutlineSoft
import com.example.ui.theme.StrawberryRose
import com.example.ui.viewmodel.StudioUiState

@Composable
fun HomeScreen(
    state: StudioUiState,
    onNavigate: (StudioScreen) -> Unit,
    onOpenLook: (LookbookEntry) -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        StudioBackdrop(imageRes = R.drawable.img_bg_home, scrimAlpha = 0.04f)

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
        ) {
            val isWide = maxWidth >= 600.dp

            if (isWide) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(modifier = Modifier.weight(0.48f).fillMaxHeight()) {
                        CuteDollCanvas(
                            look = state.look,
                            pose = state.selectedPose,
                            bounceTrigger = state.bounceTrigger,
                        )
                        SparkleBurstLayer(burstKey = state.sparkleTrigger)
                    }
                    Column(
                        modifier = Modifier.weight(0.52f).fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceBetween,
                    ) {
                        HomeHeader(state)
                        ChallengeBannerCard(state, onStart = { onNavigate(StudioScreen.DRESS_UP) })
                        PlayModeGrid(onNavigate = onNavigate)
                        LookbookStrip(
                            entries = state.lookbook,
                            onSeeAll = { onNavigate(StudioScreen.LOOKBOOK) },
                            onOpenLook = onOpenLook,
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    HomeHeader(
                        state = state,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )

                    // Center live doll showcase in sunlit boutique
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        CuteDollCanvas(
                            look = state.look,
                            pose = state.selectedPose,
                            bounceTrigger = state.bounceTrigger,
                            modifier = Modifier
                                .fillMaxSize()
                                .clickable { onNavigate(StudioScreen.DRESS_UP) },
                        )
                        SparkleBurstLayer(burstKey = state.sparkleTrigger)

                        // Floating active challenge pill in top-left of stage
                        ChallengeBannerCard(
                            state = state,
                            compact = true,
                            onStart = { onNavigate(StudioScreen.DRESS_UP) },
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .padding(top = 4.dp),
                        )
                    }

                    // Bottom boutique hub sheet
                    Surface(
                        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                        color = Color(0xF0FFF8FB),
                        border = BorderStroke(1.5.dp, Color.White),
                        shadowElevation = 14.dp,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            PlayModeGrid(onNavigate = onNavigate)
                            LookbookStrip(
                                entries = state.lookbook,
                                onSeeAll = { onNavigate(StudioScreen.LOOKBOOK) },
                                onOpenLook = onOpenLook,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeHeader(
    state: StudioUiState,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = CardGlassWhite,
            border = BorderStroke(1.5.dp, OutlineSoft),
            shadowElevation = 4.dp,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(StrawberryRose, LavenderPop))),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Column {
                    Text(
                        text = "Petal Pop",
                        style = MaterialTheme.typography.titleLarge,
                        color = BerryInk,
                    )
                    Text(
                        text = state.stylistRank,
                        style = MaterialTheme.typography.labelSmall,
                        color = StrawberryRose,
                    )
                }
            }
        }

        StarCounterPill(stars = state.stars)
    }
}

@Composable
private fun ChallengeBannerCard(
    state: StudioUiState,
    onStart: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
) {
    val challenge = state.activeChallenge
    val matched = state.matchedChallengeTags.toSet()

    Surface(
        onClick = onStart,
        shape = RoundedCornerShape(22.dp),
        color = CardGlassWhite,
        border = BorderStroke(1.5.dp, OutlineSoft),
        shadowElevation = 4.dp,
        modifier = modifier
            .fillMaxWidth()
            .testTag("challenge_banner"),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = if (compact) 8.dp else 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = StrawberryRose,
                        modifier = Modifier.size(15.dp),
                    )
                    Text(
                        text = "Style Goal: ${challenge.title}",
                        style = MaterialTheme.typography.titleMedium,
                        color = BerryInk,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (!compact) {
                    Text(
                        text = challenge.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = BerryMuted,
                    )
                }
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    challenge.targetTags.forEach { tag ->
                        val isHit = tag in matched
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isHit) MintSoft else BlushMist,
                            border = BorderStroke(1.dp, if (isHit) MintMacaroon else OutlineSoft),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp),
                            ) {
                                if (isHit) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = MintMacaroon,
                                        modifier = Modifier.size(12.dp),
                                    )
                                }
                                Text(
                                    text = tag.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isHit) Color(0xFF1F7A61) else BerryInk,
                                )
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.width(8.dp))
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFFFF5D6),
                border = BorderStroke(1.dp, ButterGold.copy(alpha = 0.6f)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Rounded.Star, null, tint = ButterGold, modifier = Modifier.size(14.dp))
                    Text(
                        text = "+${challenge.rewardStars}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = BerryInk,
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayModeGrid(
    onNavigate: (StudioScreen) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        ModeActionCard(
            title = "Makeup",
            subtitle = "Glam Vanity",
            icon = Icons.Rounded.Brush,
            accent = StrawberryRose,
            container = BlushMist,
            testTag = "play_makeup_button",
            onClick = { onNavigate(StudioScreen.MAKEUP) },
            modifier = Modifier.weight(1f),
        )
        ModeActionCard(
            title = "Dress-Up",
            subtitle = "Boutique",
            icon = Icons.Rounded.Checkroom,
            accent = LavenderPop,
            container = LavenderSoft,
            testTag = "play_dressup_button",
            onClick = { onNavigate(StudioScreen.DRESS_UP) },
            modifier = Modifier.weight(1f),
        )
        ModeActionCard(
            title = "Photo",
            subtitle = "Star Stage",
            icon = Icons.Rounded.CameraAlt,
            accent = MintMacaroon,
            container = MintSoft,
            testTag = "play_photoshoot_button",
            onClick = { onNavigate(StudioScreen.PHOTO_SHOOT) },
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun ModeActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    container: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        color = container,
        border = BorderStroke(1.5.dp, Color.White),
        shadowElevation = 4.dp,
        modifier = modifier
            .height(104.dp)
            .testTag(testTag),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(accent),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = BerryInk,
                maxLines = 1,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = BerryMuted,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun LookbookStrip(
    entries: List<LookbookEntry>,
    onSeeAll: () -> Unit,
    onOpenLook: (LookbookEntry) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.PhotoLibrary,
                    contentDescription = null,
                    tint = StrawberryRose,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "My Lookbook (${entries.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = BerryInk,
                )
            }
            Surface(
                onClick = onSeeAll,
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, OutlineSoft),
                modifier = Modifier.testTag("lookbook_button"),
            ) {
                Text(
                    text = "See All",
                    style = MaterialTheme.typography.labelSmall,
                    color = StrawberryRose,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
        }

        if (entries.isEmpty()) {
            Surface(
                onClick = onSeeAll,
                shape = RoundedCornerShape(18.dp),
                color = Color.White.copy(alpha = 0.85f),
                border = BorderStroke(1.dp, OutlineSoft),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = "Snap a cute Photo Shoot to fill your lookbook!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = BerryMuted,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                )
            }
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(end = 4.dp),
            ) {
                items(entries.take(6), key = { it.id }) { entry ->
                    Surface(
                        onClick = { onOpenLook(entry) },
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, OutlineSoft),
                        shadowElevation = 2.dp,
                        modifier = Modifier.size(width = 62.dp, height = 74.dp),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(3.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(BlushMist),
                            ) {
                                CuteDollCanvas(
                                    look = entry.look,
                                    portrait = true,
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(top = 2.dp),
                            ) {
                                Icon(Icons.Rounded.Star, null, tint = ButterGold, modifier = Modifier.size(10.dp))
                                Text(
                                    text = "${entry.stars}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BerryInk,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
