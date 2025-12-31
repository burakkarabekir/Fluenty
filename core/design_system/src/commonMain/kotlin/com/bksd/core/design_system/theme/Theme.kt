package com.bksd.core.design_system.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val DarkColorScheme = darkColorScheme(
    // Primary colors
    primary = FluentyBlue,
    onPrimary = Color.White,
    primaryContainer = FluentyBlueDark,
    onPrimaryContainer = FluentyBlueLight,

    // Secondary colors (using AccentCyan)
    secondary = AccentCyan,
    onSecondary = DarkBackground,
    secondaryContainer = AccentCyan.copy(alpha = 0.2f),
    onSecondaryContainer = AccentCyan.copy(alpha = 0.8f),

    // Tertiary colors (using SuccessGreen)
    tertiary = SuccessGreen,
    onTertiary = DarkBackground,
    tertiaryContainer = SuccessGreen.copy(alpha = 0.2f),
    onTertiaryContainer = SuccessGreen.copy(alpha = 0.8f),

    // Background
    background = DarkBackground,
    onBackground = DarkTextPrimary,

    // Surface colors
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    surfaceTint = FluentyBlue,

    // Surface containers
    surfaceContainer = DarkSurfaceVariant,
    surfaceContainerHigh = DarkSurfaceElevated,
    surfaceContainerHighest = DarkOutline,
    surfaceContainerLow = DarkSurface,
    surfaceContainerLowest = DarkBackground,

    // Inverse colors
    inverseSurface = LightSurface,
    inverseOnSurface = LightTextPrimary,
    inversePrimary = FluentyBlueDark,

    // Outline
    outline = DarkOutline,
    outlineVariant = DarkOutline.copy(alpha = 0.5f),

    // Scrim
    scrim = Color.Black.copy(alpha = 0.5f),

    // Error
    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorRed.copy(alpha = 0.2f),
    onErrorContainer = ErrorRed.copy(alpha = 0.8f)
)

val LightColorScheme = lightColorScheme(
    // Primary colors
    primary = FluentyBlue,
    onPrimary = Color.White,
    primaryContainer = FluentyBlueLight,
    onPrimaryContainer = LightTextPrimary,

    // Secondary colors (using AccentCyan)
    secondary = AccentCyan,
    onSecondary = Color.White,
    secondaryContainer = AccentCyan.copy(alpha = 0.2f),
    onSecondaryContainer = LightTextPrimary,

    // Tertiary colors (using SuccessGreen)
    tertiary = SuccessGreen,
    onTertiary = Color.White,
    tertiaryContainer = SuccessGreen.copy(alpha = 0.2f),
    onTertiaryContainer = LightTextPrimary,

    // Background
    background = LightBackground,
    onBackground = LightTextPrimary,

    // Surface colors
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    surfaceTint = FluentyBlue,

    // Surface containers
    surfaceContainer = LightSurfaceVariant,
    surfaceContainerHigh = LightSurfaceElevated,
    surfaceContainerHighest = LightOutline.copy(alpha = 0.3f),
    surfaceContainerLow = LightSurface,
    surfaceContainerLowest = Color.White,

    // Inverse colors
    inverseSurface = DarkSurface,
    inverseOnSurface = DarkTextPrimary,
    inversePrimary = FluentyBlueLight,

    // Outline
    outline = LightOutline,
    outlineVariant = LightOutline.copy(alpha = 0.5f),

    // Scrim
    scrim = LightTextPrimary.copy(alpha = 0.3f),

    // Error
    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorRed.copy(alpha = 0.2f),
    onErrorContainer = LightTextPrimary
)