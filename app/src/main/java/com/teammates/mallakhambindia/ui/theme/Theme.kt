package com.teammates.mallakhambindia.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = BrandOrange,
    onPrimary = AppWhite,
    primaryContainer = BrandOrangeDark,
    onPrimaryContainer = AppWhite,
    secondary = BrandOrangeDark,
    onSecondary = AppWhite,
    background = AppWhite,
    onBackground = AppBlack,
    surface = AppWhite,
    onSurface = AppBlack,
    error = Color(0xFFF44336),
    onError = AppWhite
)

private val DarkColors = darkColorScheme(
    primary = BrandOrange,
    onPrimary = AppBlack,
    primaryContainer = BrandOrangeDark,
    onPrimaryContainer = AppWhite,
    secondary = BrandOrangeDark,
    onSecondary = AppWhite,
    background = AppBlack,
    onBackground = AppWhite,
    surface = Color(0xFF121212),
    onSurface = AppWhite,
    error = Color(0xFFFF8A80),
    onError = AppBlack
)

@Composable
fun MallakhambIndiaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
