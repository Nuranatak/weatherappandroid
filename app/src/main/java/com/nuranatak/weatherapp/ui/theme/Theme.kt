package com.nuranatak.weatherapp.ui.theme

import android.app.Activity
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
    primary = WeatherBlueDarkTheme,
    secondary = WeatherBlueDarkThemeDark,
    tertiary = WeatherLightBlueDarkTheme,
    background = WeatherBackgroundDark,
    surface = WeatherSurfaceDark,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = WeatherOnBackgroundDark,
    onSurface = WeatherOnSurfaceDark,
    surfaceVariant = WeatherCardDark,
    onSurfaceVariant = WeatherTextSecondaryDark
)

private val LightColorScheme = lightColorScheme(
    primary = WeatherBlue,
    secondary = WeatherBlueDark,
    tertiary = WeatherLightBlue,
    background = WeatherBackground,
    surface = WeatherSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = WeatherOnBackground,
    onSurface = WeatherOnSurface,
    surfaceVariant = WeatherCardLight,
    onSurfaceVariant = WeatherTextSecondaryLight
)

@Composable
fun WeatherappandroidTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled to use our custom weather theme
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