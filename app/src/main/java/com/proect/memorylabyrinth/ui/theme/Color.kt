package com.proect.memorylabyrinth.ui.theme



import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

// Базовые цвета (можно менять под стиль игры)
val Primary = Color(0xFF4F46E5)      // индиго
val PrimaryDark = Color(0xFF312E81)

val Secondary = Color(0xFF06B6D4)    // циан
val Tertiary = Color(0xFFF59E0B)     // янтарный

val BackgroundLight = Color(0xFFF7F7FB)
val BackgroundDark = Color(0xFF0B1020)

val SurfaceLight = Color(0xFFFFFFFF)
val SurfaceDark = Color(0xFF121A33)

val ErrorRed = Color(0xFFEF4444)

// Можно использовать прямо в Theme.kt
val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = Color.White,
    secondary = Secondary,
    onSecondary = Color.Black,
    tertiary = Tertiary,
    onTertiary = Color.Black,

    background = BackgroundLight,
    onBackground = Color(0xFF0F172A),

    surface = SurfaceLight,
    onSurface = Color(0xFF0F172A),

    error = ErrorRed,
    onError = Color.White
)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8B86FF),
    onPrimary = Color(0xFF0B1020),
    secondary = Color(0xFF67E8F9),
    onSecondary = Color(0xFF0B1020),
    tertiary = Color(0xFFFBBF24),
    onTertiary = Color(0xFF0B1020),

    background = BackgroundDark,
    onBackground = Color(0xFFE5E7EB),

    surface = SurfaceDark,
    onSurface = Color(0xFFE5E7EB),

    error = ErrorRed,
    onError = Color.White
)

// === Игровые семантические цвета (Тёмная) ===
val DarkPathShown = Color(0xFF60A5FA)
val DarkPathPlayer = Color(0xFF34D399)
val DarkCellEmpty = Color(0xFF374151)
val DarkSuccess = Color(0xFF4ADE80)
val DarkFail = Color(0xFFF87171)