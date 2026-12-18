package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.WardrobeCatalog
import com.example.model.BagAccessory
import com.example.model.BottomStyle
import com.example.model.DressStyle
import com.example.model.DressUpCategory
import com.example.model.HairStyle
import com.example.model.HeadAccessory
import com.example.model.JewelryAccessory
import com.example.model.ShoeStyle
import com.example.model.TopStyle
import com.example.ui.components.AccessoryMiniPreview
import com.example.ui.components.BottomMiniPreview
import com.example.ui.components.CuteDollCanvas
import com.example.ui.components.CutePrimaryButton
import com.example.ui.components.DressMiniPreview
import com.example.ui.components.HairMiniPreview
import com.example.ui.components.ShoeMiniPreview
import com.example.ui.components.SmallRoundActionButton
import com.example.ui.components.SparkleBurstLayer
import com.example.ui.components.StudioBackdrop
import com.example.ui.components.StudioTopBar
import com.example.ui.components.TopMiniPreview
import com.example.ui.theme.BerryInk
import com.example.ui.theme.BerryMuted
import com.example.ui.theme.BlushMist
import com.example.ui.theme.CardGlassWhite
import com.example.ui.theme.LavenderPop
import com.example.ui.theme.LavenderSoft
import com.example.ui.theme.MintMacaroon
import com.example.ui.theme.MintSoft
import com.example.ui.theme.OutlineSoft
import com.example.ui.theme.StrawberryRose
import com.example.ui.viewmodel.StudioUiState
import com.example.ui.viewmodel.StudioViewModel

@Composable
fun DressUpScreen(
    state: StudioUiState,
    viewModel: StudioViewModel,
    onBack: () -> Unit,
    onGoPhotoShoot: () -> Unit,
) {
    val activeCategory = state.dressUpCategory
    val activeHairColor = WardrobeCatalog.hairColorById(state.look.outfit.hairColorId).color

    Box(modifier = Modifier.fillMaxSize()) {
        StudioBackdrop(imageRes = R.drawable.img_bg_dressup, scrimAlpha = 0.04f)

        Column(modifier = Modifier.fillMaxSize()) {
            StudioTopBar(
                title = "Dress-Up",
                stars = state.stars,
                onBack = onBack,
                trailingAction = {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        SmallRoundActionButton(
                            icon = Icons.AutoMirrored.Rounded.Undo,
                            contentDesc = stringResource(R.string.cd_undo),
                            onClick = { viewModel.undo() },
                            testTag = "dressup_undo_button",
                            enabled = state.undoStack.isNotEmpty(),
                        )
                        SmallRoundActionButton(
                            icon = Icons.Rounded.AutoAwesome,
                            contentDesc = stringResource(R.string.cd_randomize),
                            onClick = { viewModel.randomizeOutfit() },
                            testTag = "dressup_random_button",
                            tint = LavenderPop,
                        )
                    }
                },
            )

            // Style Challenge match pill
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.Center,
            ) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = CardGlassWhite,
                    border = BorderStroke(1.2.dp, OutlineSoft),
                    shadowElevation = 2.dp,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "${state.activeChallenge.title}:",
                            style = MaterialTheme.typography.labelMedium,
                            color = BerryInk,
                        )
                        state.activeChallenge.targetTags.forEach { tag ->
                            val hit = tag in state.matchedChallengeTags
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                if (hit) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = MintMacaroon,
                                        modifier = Modifier.size(13.dp),
                                    )
                                }
                                Text(
                                    text = tag.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (hit) Color(0xFF1E7E63) else BerryMuted,
                                )
                            }
                        }
                    }
                }
            }

            // Full-body doll on plush pink rug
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
                )
                SparkleBurstLayer(burstKey = state.sparkleTrigger)
            }

            // Boutique Wardrobe Tray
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
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    // Category Tabs
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(DressUpCategory.entries) { category ->
                            val selected = category == activeCategory
                            Surface(
                                onClick = { viewModel.selectDressUpCategory(category) },
                                shape = RoundedCornerShape(18.dp),
                                color = if (selected) LavenderPop else Color.White,
                                contentColor = if (selected) Color.White else BerryInk,
                                border = BorderStroke(1.2.dp, if (selected) LavenderPop else OutlineSoft),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("dressup_tab_${category.name.lowercase()}"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = dressUpCategoryIcon(category),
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

                    // Hair color strip appears right when Hair is selected
                    if (activeCategory == DressUpCategory.HAIR) {
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 14.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            items(WardrobeCatalog.hairColors, key = { it.id }) { colorOpt ->
                                val selected = colorOpt.id == state.look.outfit.hairColorId
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clickable { viewModel.selectHairColor(colorOpt.id) },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(colorOpt.color)
                                            .border(
                                                width = if (selected) 3.dp else 1.5.dp,
                                                color = if (selected) BerryInk else Color.White,
                                                shape = CircleShape,
                                            ),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        if (selected) {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = colorOpt.name,
                                                tint = Color.White,
                                                modifier = Modifier.size(16.dp),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Garment / Accessory Preview Cards
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        when (activeCategory) {
                            DressUpCategory.HAIR -> items(HairStyle.entries) { style ->
                                WardrobeItemCard(
                                    label = style.displayName,
                                    selected = state.look.outfit.hairStyle == style,
                                    onClick = { viewModel.selectHairStyle(style) },
                                ) {
                                    HairMiniPreview(style = style, hairColor = activeHairColor)
                                }
                            }
                            DressUpCategory.DRESS -> items(DressStyle.entries) { dress ->
                                WardrobeItemCard(
                                    label = dress.displayName,
                                    selected = state.look.outfit.dressStyle == dress,
                                    onClick = { viewModel.selectDress(dress) },
                                ) {
                                    DressMiniPreview(dress = dress)
                                }
                            }
                            DressUpCategory.TOP -> items(TopStyle.entries) { top ->
                                WardrobeItemCard(
                                    label = top.displayName,
                                    selected = state.look.outfit.dressStyle == DressStyle.NONE && state.look.outfit.topStyle == top,
                                    onClick = { viewModel.selectTop(top) },
                                ) {
                                    TopMiniPreview(top = top)
                                }
                            }
                            DressUpCategory.BOTTOM -> items(BottomStyle.entries) { bottom ->
                                WardrobeItemCard(
                                    label = bottom.displayName,
                                    selected = state.look.outfit.dressStyle == DressStyle.NONE && state.look.outfit.bottomStyle == bottom,
                                    onClick = { viewModel.selectBottom(bottom) },
                                ) {
                                    BottomMiniPreview(bottom = bottom)
                                }
                            }
                            DressUpCategory.SHOES -> items(ShoeStyle.entries) { shoe ->
                                WardrobeItemCard(
                                    label = shoe.displayName,
                                    selected = state.look.outfit.shoeStyle == shoe,
                                    onClick = { viewModel.selectShoes(shoe) },
                                ) {
                                    ShoeMiniPreview(shoe = shoe)
                                }
                            }
                            DressUpCategory.HEAD -> items(HeadAccessory.entries) { head ->
                                WardrobeItemCard(
                                    label = head.displayName,
                                    selected = state.look.outfit.headAccessory == head,
                                    onClick = { viewModel.selectHeadAccessory(head) },
                                ) {
                                    AccessoryMiniPreview(head = head)
                                }
                            }
                            DressUpCategory.JEWELRY -> items(JewelryAccessory.entries) { jewel ->
                                WardrobeItemCard(
                                    label = jewel.displayName,
                                    selected = state.look.outfit.jewelryAccessory == jewel,
                                    onClick = { viewModel.selectJewelry(jewel) },
                                ) {
                                    AccessoryMiniPreview(jewelry = jewel)
                                }
                            }
                            DressUpCategory.BAG -> items(BagAccessory.entries) { bag ->
                                WardrobeItemCard(
                                    label = bag.displayName,
                                    selected = state.look.outfit.bagAccessory == bag,
                                    onClick = { viewModel.selectBag(bag) },
                                ) {
                                    AccessoryMiniPreview(bag = bag)
                                }
                            }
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
                            icon = Icons.Rounded.BookmarkAdd,
                            contentDesc = stringResource(R.string.cd_save),
                            onClick = { viewModel.quickSaveLook() },
                            testTag = "dressup_save_button",
                            tint = StrawberryRose,
                        )
                        Spacer(Modifier.weight(1f))
                        CutePrimaryButton(
                            text = "Photo Shoot",
                            icon = Icons.Rounded.CameraAlt,
                            onClick = onGoPhotoShoot,
                            containerColor = MintMacaroon,
                            modifier = Modifier.testTag("dressup_next_photo_button"),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WardrobeItemCard(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    preview: @Composable () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = if (selected) LavenderSoft else Color.White,
        border = BorderStroke(
            width = if (selected) 2.2.dp else 1.2.dp,
            color = if (selected) LavenderPop else OutlineSoft,
        ),
        shadowElevation = if (selected) 4.dp else 1.dp,
        modifier = Modifier.width(80.dp),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (selected) Color.White else BlushMist.copy(alpha = 0.65f)),
                contentAlignment = Alignment.Center,
            ) {
                preview()
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Bold,
                ),
                color = if (selected) LavenderPop else BerryInk,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

private fun dressUpCategoryIcon(category: DressUpCategory) = when (category) {
    DressUpCategory.HAIR -> Icons.Rounded.Face
    DressUpCategory.DRESS, DressUpCategory.TOP, DressUpCategory.BOTTOM -> Icons.Rounded.Checkroom
    DressUpCategory.SHOES -> Icons.Rounded.Style
    DressUpCategory.HEAD, DressUpCategory.JEWELRY -> Icons.Rounded.AutoAwesome
    DressUpCategory.BAG -> Icons.Rounded.ShoppingBag
}
