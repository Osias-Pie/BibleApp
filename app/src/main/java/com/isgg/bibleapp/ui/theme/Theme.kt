package com.isgg.bibleapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = Burgundy,
    onPrimary = OnBurgundy,
    primaryContainer = BurgundyContainer,
    onPrimaryContainer = OnBurgundyContainer,
    secondary = Gold,
    secondaryContainer = GoldContainer,
    background = Parchment,
    surface = Parchment,
    surfaceVariant = ParchmentVariant,
    onBackground = Ink,
    onSurface = Ink,
    onSurfaceVariant = InkVariant
)

private val DarkColors = darkColorScheme(
    primary = BurgundyDark,
    onPrimary = OnBurgundyDark,
    primaryContainer = BurgundyContainerDark,
    onPrimaryContainer = InkDark,
    secondary = GoldDark,
    background = NightBackground,
    surface = NightBackground,
    surfaceVariant = NightSurfaceVariant,
    onBackground = InkDark,
    onSurface = InkDark
)

@Composable
fun BibleAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
