package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = TealLight,
    onPrimary = TealDark,
    primaryContainer = TealPrimary,
    onPrimaryContainer = Color.White,
    secondary = AmberMedium,
    onSecondary = NavyDark,
    secondaryContainer = AmberPrimary,
    onSecondaryContainer = Color.White,
    tertiary = TealMedium,
    background = Color(0xFF0F172A),
    surface = Color(0xFF1E293B),
    onBackground = Color(0xFFF1F5F9),
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = Color(0xFF475569)
)

private val LightColorScheme = lightColorScheme(
    primary = SleekBluePrimary,
    onPrimary = Color.White,
    primaryContainer = SleekBlueContainer,
    onPrimaryContainer = SleekBlueDark,
    secondary = AmberPrimary,
    onSecondary = Color.White,
    secondaryContainer = SleekPurpleContainer,
    onSecondaryContainer = SleekPurpleDark,
    tertiary = SleekBlueMedium,
    onTertiary = Color.White,
    tertiaryContainer = SleekBlueContainer,
    onTertiaryContainer = SleekBlueDark,
    background = SleekBackground,
    surface = SurfaceWhite,
    onBackground = SleekTextDark,
    onSurface = SleekTextDark,
    surfaceVariant = SleekBorderLight,
    onSurfaceVariant = SleekTextSecondary,
    outline = SleekBorder
)

@Composable
fun JamiyatiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
