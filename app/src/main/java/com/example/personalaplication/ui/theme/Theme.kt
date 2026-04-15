package com.example.personalaplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = SoftPrimary,
    secondary = SoftAccent,

    background = SoftBackground,
    surface = SoftCard,

    onPrimary = SoftCard,
    onSecondary = SoftCard,

    onBackground = SoftText,
    onSurface = SoftText,

    secondaryContainer = SoftSecondary,
    onSecondaryContainer = SoftText
)

@Composable
fun PersonalAplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}