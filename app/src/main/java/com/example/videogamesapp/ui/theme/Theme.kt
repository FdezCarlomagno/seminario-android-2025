package com.example.videogamesapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// --- COLORES ---
private val PrimaryLight = Color(0xFF1E88E5)
private val PrimaryDark = Color(0xFF90CAF9)

private val SecondaryLight = Color(0xFFD81B60)
private val SecondaryDark = Color(0xFFF48FB1)

private val TertiaryLight = Color(0xFFFFC107)
private val TertiaryDark = Color(0xFFFFF176)

private val BackgroundLight = Color(0xFFFAFAFA)
private val BackgroundDark = Color(0xFF121212)

private val SurfaceLight = Color(0xFFFFFFFF)
private val SurfaceDark = Color(0xFF1E1E1E)

private val OnPrimaryLight = Color(0xFFFFFFFF)
private val OnPrimaryDark = Color(0xFF000000)

private val OnSecondaryLight = Color(0xFFFFFFFF)
private val OnSecondaryDark = Color(0xFF000000)

private val OnTertiaryLight = Color(0xFF000000)
private val OnTertiaryDark = Color(0xFF000000)

private val OnBackgroundLight = Color(0xFF121212)
private val OnBackgroundDark = Color(0xFFFFFFFF)

private val OnSurfaceLight = Color(0xFF121212)
private val OnSurfaceDark = Color(0xFFFFFFFF)

// --- SCHEMES ---
private val LightColors = lightColorScheme(
    primary = PrimaryLight,
    secondary = SecondaryLight,
    tertiary = TertiaryLight,
    background = BackgroundLight,
    surface = SurfaceLight,
    onPrimary = OnPrimaryLight,
    onSecondary = OnSecondaryLight,
    onTertiary = OnTertiaryLight,
    onBackground = OnBackgroundLight,
    onSurface = OnSurfaceLight
)

private val DarkColors = darkColorScheme(
    primary = PrimaryDark,
    secondary = SecondaryDark,
    tertiary = TertiaryDark,
    background = BackgroundDark,
    surface = SurfaceDark,
    onPrimary = OnPrimaryDark,
    onSecondary = OnSecondaryDark,
    onTertiary = OnTertiaryDark,
    onBackground = OnBackgroundDark,
    onSurface = OnSurfaceDark
)

// --- THEME COMPOSABLE ---
@Composable
fun VideogamesAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Ya definido en tu proyecto
        content = content
    )
}
