package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = BiharNavyPrimaryDark,
    onPrimary = BiharNavyOnPrimaryDark,
    primaryContainer = BiharNavyPrimaryContainerDark,
    onPrimaryContainer = BiharNavyOnPrimaryContainerDark,
    secondary = BiharSaffronSecondaryDark,
    onSecondary = BiharSaffronOnSecondaryDark,
    secondaryContainer = BiharSaffronSecondaryContainerDark,
    onSecondaryContainer = BiharSaffronOnSecondaryContainerDark,
    tertiary = BiharEmeraldTertiaryDark,
    onTertiary = BiharEmeraldOnTertiaryDark,
    tertiaryContainer = BiharEmeraldTertiaryContainerDark,
    onTertiaryContainer = BiharEmeraldOnTertiaryContainerDark,
    background = BiharBackgroundDark,
    onBackground = BiharOnBackgroundDark,
    surface = BiharSurfaceDark,
    onSurface = BiharOnSurfaceDark,
    surfaceVariant = BiharSurfaceVariantDark,
    onSurfaceVariant = BiharOnSurfaceVariantDark,
    outline = BiharOutline
)

private val LightColorScheme = lightColorScheme(
    primary = BiharNavyPrimary,
    onPrimary = BiharNavyOnPrimary,
    primaryContainer = BiharNavyPrimaryContainerDark.copy(alpha = 0.12f),
    onPrimaryContainer = BiharNavyPrimary,
    secondary = BiharSaffronSecondary,
    onSecondary = BiharSaffronOnSecondary,
    secondaryContainer = BiharSaffronSecondaryContainer,
    onSecondaryContainer = BiharSaffronOnSecondaryContainer,
    tertiary = BiharEmeraldTertiary,
    onTertiary = BiharEmeraldOnTertiary,
    tertiaryContainer = BiharEmeraldTertiaryContainer,
    onTertiaryContainer = BiharEmeraldOnTertiaryContainer,
    background = BiharBackground,
    onBackground = BiharOnBackground,
    surface = BiharSurface,
    onSurface = BiharOnSurface,
    surfaceVariant = BiharSurfaceVariant,
    onSurfaceVariant = BiharOnSurfaceVariant,
    outline = BiharOutline,
    outlineVariant = BiharOutlineVariant
)

@Composable
fun BiharSevaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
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
