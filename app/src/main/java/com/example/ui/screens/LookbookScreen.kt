package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.LookbookEntry
import com.example.ui.components.CuteDollCanvas
import com.example.ui.components.CutePrimaryButton
import com.example.ui.components.StudioBackdrop
import com.example.ui.components.StudioTopBar
import com.example.ui.components.backdropRes
import com.example.ui.theme.BerryInk
import com.example.ui.theme.BerryMuted
import com.example.ui.theme.BlushMist
import com.example.ui.theme.ButterGold
import com.example.ui.theme.CardGlassWhite
import com.example.ui.theme.OutlineSoft
import com.example.ui.theme.StrawberryRose
import com.example.ui.viewmodel.StudioUiState

@Composable
fun LookbookScreen(
    state: StudioUiState,
    onBack: () -> Unit,
    onWearEntry: (LookbookEntry) -> Unit,
    onDeleteEntry: (String) -> Unit,
    onStartShoot: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        StudioBackdrop(imageRes = R.drawable.img_bg_home, scrimAlpha = 0.22f)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
        ) {
            StudioTopBar(
                title = "My Lookbook",
                stars = state.stars,
                onBack = onBack,
            )

            if (state.lookbook.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(28.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Surface(
                        shape = RoundedCornerShape(30.dp),
                        color = CardGlassWhite,
                        border = BorderStroke(1.5.dp, OutlineSoft),
                        shadowElevation = 6.dp,
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = BlushMist,
                                modifier = Modifier.size(72.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.PhotoLibrary,
                                        contentDescription = null,
                                        tint = StrawberryRose,
                                        modifier = Modifier.size(34.dp),
                                    )
                                }
                            }
                            Text(
                                text = "Your Lookbook Is Ready!",
                                style = MaterialTheme.typography.headlineSmall,
                                color = BerryInk,
                                textAlign = TextAlign.Center,
                            )
                            Text(
                                text = "Style a cute makeup look and outfit, then snap a Photo Shoot to save it here forever.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = BerryMuted,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(Modifier.height(4.dp))
                            CutePrimaryButton(
                                text = "Go to Photo Shoot",
                                icon = Icons.Rounded.CameraAlt,
                                onClick = onStartShoot,
                            )
                        }
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 152.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(state.lookbook, key = { it.id }) { entry ->
                        LookbookPolaroidCard(
                            entry = entry,
                            onWear = { onWearEntry(entry) },
                            onDelete = { onDeleteEntry(entry.id) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LookbookPolaroidCard(
    entry: LookbookEntry,
    onWear: () -> Unit,
    onDelete: () -> Unit,
) {
    Surface(
        onClick = onWear,
        shape = RoundedCornerShape(22.dp),
        color = Color.White,
        border = BorderStroke(1.5.dp, OutlineSoft),
        shadowElevation = 5.dp,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.78f)
                    .clip(RoundedCornerShape(16.dp)),
            ) {
                Image(
                    painter = painterResource(id = backdropRes(entry.backdrop)),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                CuteDollCanvas(
                    look = entry.look,
                    pose = entry.pose,
                )
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.88f),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(6.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.Rounded.Star, null, tint = ButterGold, modifier = Modifier.size(13.dp))
                        Text(
                            text = "${entry.stars}",
                            style = MaterialTheme.typography.labelSmall,
                            color = BerryInk,
                        )
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.weight(1f).padding(start = 4.dp)) {
                    Text(
                        text = entry.title,
                        style = MaterialTheme.typography.labelLarge,
                        color = BerryInk,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = "Tap to wear",
                        style = MaterialTheme.typography.labelSmall,
                        color = StrawberryRose,
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = stringResource(R.string.cd_delete),
                        tint = BerryMuted,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}
