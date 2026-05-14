package com.example.togalugombe.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = AgedGold,
    onPrimary = ShadowBlack,
    primaryContainer = AgedGold.copy(alpha = 0.2f),
    onPrimaryContainer = AgedGold,
    secondary = DeepCrimson,
    onSecondary = ParchmentWhite,
    secondaryContainer = DeepCrimson.copy(alpha = 0.2f),
    onSecondaryContainer = DeepCrimson,
    tertiary = MutedSand,
    onTertiary = ShadowBlack,
    background = ShadowBlack,
    onBackground = ParchmentWhite,
    surface = SurfaceDark,
    onSurface = ParchmentWhite,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = MutedSand,
    outline = SurfaceBorder,
    error = ErrorRed,
    onError = ShadowBlack,
)

val TogaluGombeShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun TogaluGombeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = TogaluGombeTypography,
        shapes = TogaluGombeShapes,
        content = content
    )
}
