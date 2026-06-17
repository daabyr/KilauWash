package com.kilauwash.membership.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = KilauBlue,
    onPrimary = OnBrand,
    primaryContainer = KilauBlueLight,
    onPrimaryContainer = OnBrand,
    secondary = KilauSlate,
    onSecondary = OnBrand,
    background = BgLight,
    onBackground = TextDark,
    surface = BgLight,
    onSurface = TextDark,
    surfaceVariant = CardSoft,
    onSurfaceVariant = TextDark
)

@Composable
fun KilauWashTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}
