package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val PetalLightColorScheme = lightColorScheme(
    primary = StrawberryRose,
    onPrimary = Color.White,
    primaryContainer = BlushMist,
    onPrimaryContainer = StrawberryDeep,
    secondary = LavenderPop,
    onSecondary = Color.White,
    secondaryContainer = LavenderSoft,
    onSecondaryContainer = BerryInk,
    tertiary = MintMacaroon,
    onTertiary = Color.White,
    tertiaryContainer = MintSoft,
    onTertiaryContainer = BerryInk,
    background = PetalCream,
    onBackground = BerryInk,
    surface = Color.White,
    onSurface = BerryInk,
    surfaceVariant = SoftRoseCard,
    onSurfaceVariant = BerryMuted,
    outline = OutlineSoft,
    outlineVariant = BlushMist,
    error = Color(0xFFD93F67),
    onError = Color.White,
)

private val PetalDarkColorScheme = darkColorScheme(
    primary = NightRose,
    onPrimary = NightPlum,
    primaryContainer = StrawberryDeep,
    onPrimaryContainer = NightCream,
    secondary = LavenderPop,
    onSecondary = NightPlum,
    secondaryContainer = Color(0xFF473366),
    onSecondaryContainer = NightCream,
    tertiary = MintMacaroon,
    onTertiary = NightPlum,
    background = NightPlum,
    onBackground = NightCream,
    surface = NightSurface,
    onSurface = NightCream,
    surfaceVariant = Color(0xFF3E2939),
    onSurfaceVariant = NightMuted,
    outline = NightOutline,
)

val PetalShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(34.dp),
)

@Composable
fun PetalPopTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) PetalDarkColorScheme else PetalLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = PetalPopTypography,
        shapes = PetalShapes,
        content = content,
    )
}
