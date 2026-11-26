package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = ElectricLime,
    onPrimary = PitchObsidian,
    primaryContainer = TacticalCardElevated,
    onPrimaryContainer = ElectricLime,
    secondary = PitchEmerald,
    onSecondary = PitchObsidian,
    secondaryContainer = Color(0xFF0E3325),
    onSecondaryContainer = Color(0xFFA7F3D0),
    tertiary = TacticalAmber,
    onTertiary = PitchObsidian,
    tertiaryContainer = Color(0xFF3A280A),
    onTertiaryContainer = Color(0xFFFDE68A),
    background = PitchObsidian,
    onBackground = CrispChalk,
    surface = TurfSlate,
    onSurface = CrispChalk,
    surfaceVariant = TacticalCard,
    onSurfaceVariant = MutedChalk,
    outline = SubtlePitchBorder,
    outlineVariant = Color(0xFF1D3327),
    error = AlertCrimson,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = DeepPitchGreen,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD1FAE5),
    onPrimaryContainer = Color(0xFF064E3B),
    secondary = LimeOlive,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFECFCCB),
    onSecondaryContainer = Color(0xFF365314),
    tertiary = AmberBronze,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFEF3C7),
    onTertiaryContainer = Color(0xFF78350F),
    background = ChalkPaper,
    onBackground = InkObsidian,
    surface = DaylightSurface,
    onSurface = InkObsidian,
    surfaceVariant = DaylightCard,
    onSurfaceVariant = SlateSage,
    outline = DaylightBorder,
    outlineVariant = Color(0xFFE2ECE6),
    error = AlertCrimson,
    onError = Color.White
)

val EliteShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun FootballEliteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = EliteTypography,
        shapes = EliteShapes,
        content = content
    )
}
