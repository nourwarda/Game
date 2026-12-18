package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.PhotoBackdrop
import com.example.ui.theme.BerryInk
import com.example.ui.theme.ButterGold
import com.example.ui.theme.ButterGoldSoft
import com.example.ui.theme.CardGlassWhite
import com.example.ui.theme.OutlineSoft

@DrawableRes
fun backdropRes(backdrop: PhotoBackdrop): Int = when (backdrop) {
    PhotoBackdrop.STAGE -> R.drawable.img_bg_stage
    PhotoBackdrop.BOUTIQUE -> R.drawable.img_bg_home
    PhotoBackdrop.CLOSET -> R.drawable.img_bg_dressup
    PhotoBackdrop.VANITY -> R.drawable.img_bg_makeup
}

@Composable
fun StudioBackdrop(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier,
    scrimAlpha: Float = 0.08f,
) {
    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = scrimAlpha + 0.12f),
                            Color.Transparent,
                            Color(0xFFFFF2F7).copy(alpha = scrimAlpha + 0.10f),
                        ),
                    ),
                ),
        )
    }
}

@Composable
fun StudioTopBar(
    title: String,
    stars: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    trailingAction: @Composable (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Surface(
            shape = CircleShape,
            color = CardGlassWhite,
            border = BorderStroke(1.5.dp, OutlineSoft),
            shadowElevation = 4.dp,
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("top_back_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint = BerryInk,
                )
            }
        }
        Spacer(Modifier.width(10.dp))
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = CardGlassWhite,
            border = BorderStroke(1.5.dp, OutlineSoft),
            shadowElevation = 3.dp,
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = BerryInk,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
        }
        Spacer(Modifier.weight(1f))
        if (trailingAction != null) {
            trailingAction()
            Spacer(Modifier.width(6.dp))
        }
        StarCounterPill(stars = stars)
    }
}

@Composable
fun StarCounterPill(
    stars: Int,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = ButterGoldSoft,
        border = BorderStroke(1.5.dp, ButterGold.copy(alpha = 0.65f)),
        shadowElevation = 3.dp,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = stringResource(R.string.cd_stars),
                tint = ButterGold,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = stars.toString(),
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = BerryInk,
            )
        }
    }
}

@Composable
fun SmallRoundActionButton(
    icon: ImageVector,
    contentDesc: String,
    onClick: () -> Unit,
    testTag: String,
    tint: Color = BerryInk,
    containerColor: Color = CardGlassWhite,
    enabled: Boolean = true,
) {
    Surface(
        shape = CircleShape,
        color = if (enabled) containerColor else containerColor.copy(alpha = 0.55f),
        border = BorderStroke(1.5.dp, OutlineSoft),
        shadowElevation = if (enabled) 4.dp else 0.dp,
    ) {
        IconButton(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier.testTag(testTag),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDesc,
                tint = if (enabled) tint else tint.copy(alpha = 0.35f),
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
fun CutePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = Color.White,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(26.dp),
        color = containerColor,
        contentColor = contentColor,
        shadowElevation = 5.dp,
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.55f)),
        modifier = modifier.height(50.dp),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
            )
        }
    }
}
