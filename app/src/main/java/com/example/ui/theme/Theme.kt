package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val OasisColorScheme = lightColorScheme(
    primary = SageDeep,
    onPrimary = Color.White,
    primaryContainer = SageMist,
    onPrimaryContainer = MossInk,
    secondary = AnxietyAccent,
    onSecondary = Color.White,
    secondaryContainer = AnxietyMint,
    onSecondaryContainer = MossInk,
    tertiary = SafetyAccent,
    onTertiary = Color.White,
    tertiaryContainer = SafetyButtercream,
    onTertiaryContainer = MossInk,
    background = SageSoft,
    onBackground = MossInk,
    surface = WarmCream,
    onSurface = MossInk,
    surfaceVariant = SoftSand,
    onSurfaceVariant = SoftStone,
    outline = Color(0xFFB6C2AE)
)

val OasisShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(30.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun SafeOasisTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = OasisColorScheme,
        typography = OasisTypography,
        shapes = OasisShapes,
        content = content
    )
}
