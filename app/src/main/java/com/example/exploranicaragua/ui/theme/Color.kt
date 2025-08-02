package com.example.exploranicaragua.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val Primary = Color(0xFFFA4C4C) // rojo estilo Airbnb

val LightColors = lightColorScheme(
    primary = Primary,
    secondary = Color(0xFFFAFAFA),
    background = Color.White,
    onPrimary = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSecondary = Color.Black
)

val DarkColors = darkColorScheme(
    primary = Primary,
    secondary = Color(0xFF1C1C1E),
    background = Color(0xFF121212),
    onPrimary = Color.White,
    onBackground = Color.White,
    surface = Color(0xFF1C1C1E),
    onSecondary = Color.White
)
