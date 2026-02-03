package com.learn.myactivity.ui.theme

import TextPrimary
import YellowAccent
import YellowSoft
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White

private val LightColorScheme = lightColorScheme(
    background = White,
    surface = White,

    primary = YellowAccent,      // 🔥 ini yang bikin text Sign Out kuning
    secondary = YellowSoft,

    onPrimary = Color.Black,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun MyActivityTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

