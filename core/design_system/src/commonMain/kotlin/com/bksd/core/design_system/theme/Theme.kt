package com.bksd.core.design_system.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Brush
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
    surfaceContainerHighest = DarkOutline.copy(alpha = 0.3f),
    surfaceContainerLow = DailyTopicCardBgDark,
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
    errorContainer = ErrorContainer,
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
    surfaceContainerHighest = DailyTopicCardBgLight,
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

val ColorScheme.buttonGradientPressed: Brush
    get() = Brush.verticalGradient(
        listOf(
            Primary60,
            Primary40,
        )
    )

val ColorScheme.buttonGradient: Brush
    get() = Brush.verticalGradient(
        listOf(
            Primary60,
            Primary50,
        )
    )


val ColorScheme.primary95: Color
    get() = Primary95

val ColorScheme.primary90: Color
    get() = Primary90

val ColorScheme.secondary70: Color
    get() = Secondary70

val ColorScheme.secondary95: Color
    get() = Secondary95

val ColorScheme.textFieldBgPassive: Color
    get() = TextFieldBgPassive

val ColorScheme.textPrimary: Color
    get() = TextPrimary

val ColorScheme.textSecondary: Color
    get() = TextSecondary

val ColorScheme.textTertiary: Color
    get() = TextTertiary

val ColorScheme.textPlaceholder: Color
    get() = TextPlaceholder

val ColorScheme.textDisabled: Color
    get() = TextDisabled

val ColorScheme.disabledFill: Color
    get() = TextPrimary
val ColorScheme.disabledOutline: Color
    get() = DisabledOutline

val ColorScheme.destructiveSecondaryOutline: Color
    get() = DestructiveSecondaryOutline

val ColorScheme.bgCardDaily: Brush
    get() = Brush.verticalGradient(
        listOf(
            Primary60,
            Primary10,
        )
    )