package com.uuthman.kinetix.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = KinetixIndigoPrimary,
    onPrimary = Color.White,
    primaryContainer = KinetixIndigoContainer,
    onPrimaryContainer = KinetixOnIndigoContainer,

    secondary = KinetixEmerald,
    onSecondary = Color.Black,
    secondaryContainer = KinetixEmeraldContainer,
    onSecondaryContainer = KinetixOnEmeraldContainer,

    tertiary = KinetixAmber,
    onTertiary = Color.Black,
    tertiaryContainer = KinetixAmberContainer,
    onTertiaryContainer = KinetixAmberLight,

    background = KinetixSurface,
    onBackground = KinetixOnSurface,

    surface = KinetixSurface,
    onSurface = KinetixOnSurface,
    surfaceVariant = KinetixSurfaceContainerHigh,
    onSurfaceVariant = KinetixOnSurfaceVariant,

    outline = KinetixOutline,
    outlineVariant = KinetixOutlineVariant
)


@Composable
fun KinetixTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}