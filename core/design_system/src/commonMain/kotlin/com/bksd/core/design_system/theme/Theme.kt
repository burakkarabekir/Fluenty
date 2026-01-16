package com.bksd.core.design_system.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

val ColorScheme.extended: ExtendedColors
    @ReadOnlyComposable
    @Composable
    get() = LocalExtendedColors.current

@Immutable
data class ExtendedColors(
    // Button states
    val primaryHover: Color,
    val destructiveHover: Color,
    val destructiveSecondaryOutline: Color,
    val disabledOutline: Color,
    val disabledFill: Color,
    val successOutline: Color,
    val success: Color,
    val onSuccess: Color,
    val secondaryFill: Color,

    // Text variants
    val textPrimary: Color,
    val textTertiary: Color,
    val textSecondary: Color,
    val textPlaceholder: Color,
    val textDisabled: Color,

    // Surface variants
    val surfaceLower: Color,
    val surfaceHigher: Color,
    val surfaceOutline: Color,
    val overlay: Color,

    // Accent colors
    val accentBlue: Color,
    val accentPurple: Color,
    val accentViolet: Color,
    val accentPink: Color,
    val accentOrange: Color,
    val accentYellow: Color,
    val accentGreen: Color,
    val accentTeal: Color,
    val accentLightBlue: Color,
    val accentGrey: Color,

    // Cake colors for chat bubbles
    val cakeViolet: Color,
    val cakeGreen: Color,
    val cakeBlue: Color,
    val cakePink: Color,
    val cakeOrange: Color,
    val cakeYellow: Color,
    val cakeTeal: Color,
    val cakePurple: Color,
    val cakeRed: Color,
    val cakeMint: Color,
)

val LightExtendedColors = ExtendedColors(
    primaryHover = FluentyBrand600,
    destructiveHover = FluentyRed600,
    destructiveSecondaryOutline = FluentyRed200,
    disabledOutline = FluentyBase200,
    disabledFill = FluentyBase150,
    successOutline = FluentyBrand100,
    success = FluentyBrand600,
    onSuccess = FluentyBase0,
    secondaryFill = FluentyBase100,

    textPrimary = FluentyBase1000,
    textTertiary = FluentyBase800,
    textSecondary = FluentyBase900,
    textPlaceholder = FluentyBase700,
    textDisabled = FluentyBase400,

    surfaceLower = FluentyBase100,
    surfaceHigher = FluentyBase100,
    surfaceOutline = FluentyBase1000Alpha14,
    overlay = FluentyBase1000Alpha80,

    accentBlue = FluentyBlue,
    accentPurple = FluentyPurple,
    accentViolet = FluentyViolet,
    accentPink = FluentyPink,
    accentOrange = FluentyOrange,
    accentYellow = FluentyYellow,
    accentGreen = FluentyGreen,
    accentTeal = FluentyTeal,
    accentLightBlue = FluentyLightBlue,
    accentGrey = FluentyGrey,

    cakeViolet = FluentyCakeLightViolet,
    cakeGreen = FluentyCakeLightGreen,
    cakeBlue = FluentyCakeLightBlue,
    cakePink = FluentyCakeLightPink,
    cakeOrange = FluentyCakeLightOrange,
    cakeYellow = FluentyCakeLightYellow,
    cakeTeal = FluentyCakeLightTeal,
    cakePurple = FluentyCakeLightPurple,
    cakeRed = FluentyCakeLightRed,
    cakeMint = FluentyCakeLightMint,
)

val DarkExtendedColors = ExtendedColors(
    primaryHover = FluentyBrand600,
    destructiveHover = FluentyRed600,
    destructiveSecondaryOutline = FluentyRed200,
    disabledOutline = FluentyBase900,
    disabledFill = FluentyBase1000,
    successOutline = FluentyBrand500Alpha40,
    success = FluentyBrand500,
    onSuccess = FluentyBase1000,
    secondaryFill = FluentyBase900,

    textPrimary = FluentyBase0,
    textTertiary = FluentyBase200,
    textSecondary = FluentyBase150,
    textPlaceholder = FluentyBase400,
    textDisabled = FluentyBase500,

    surfaceLower = FluentyBase1000,
    surfaceHigher = FluentyBase900,
    surfaceOutline = FluentyBase100Alpha10Alt,
    overlay = FluentyBase1000Alpha80,

    accentBlue = FluentyBlue,
    accentPurple = FluentyPurple,
    accentViolet = FluentyViolet,
    accentPink = FluentyPink,
    accentOrange = FluentyOrange,
    accentYellow = FluentyYellow,
    accentGreen = FluentyGreen,
    accentTeal = FluentyTeal,
    accentLightBlue = FluentyLightBlue,
    accentGrey = FluentyGrey,

    cakeViolet = FluentyCakeDarkViolet,
    cakeGreen = FluentyCakeDarkGreen,
    cakeBlue = FluentyCakeDarkBlue,
    cakePink = FluentyCakeDarkPink,
    cakeOrange = FluentyCakeDarkOrange,
    cakeYellow = FluentyCakeDarkYellow,
    cakeTeal = FluentyCakeDarkTeal,
    cakePurple = FluentyCakeDarkPurple,
    cakeRed = FluentyCakeDarkRed,
    cakeMint = FluentyCakeDarkMint,
)

val LightColorScheme = lightColorScheme(
    primary = FluentyBrand500,
    onPrimary = FluentyBrand1000,
    primaryContainer = FluentyBrand100,
    onPrimaryContainer = FluentyBrand900,

    secondary = FluentyBase700,
    onSecondary = FluentyBase0,
    secondaryContainer = FluentyBase100,
    onSecondaryContainer = FluentyBase900,

    tertiary = FluentyBrand900,
    onTertiary = FluentyBase0,
    tertiaryContainer = FluentyBrand100,
    onTertiaryContainer = FluentyBrand1000,

    error = FluentyRed500,
    onError = FluentyBase0,
    errorContainer = FluentyRed200,
    onErrorContainer = FluentyRed600,

    background = FluentyBrand1000,
    onBackground = FluentyBase0,
    surface = FluentyBase0,
    onSurface = FluentyBase1000,
    surfaceVariant = FluentyBase100,
    onSurfaceVariant = FluentyBase900,

    outline = FluentyBase1000Alpha8,
    outlineVariant = FluentyBase200,
)

val DarkColorScheme = darkColorScheme(
    primary = FluentyBrand500,
    onPrimary = FluentyBrand1000,
    primaryContainer = FluentyBrand900,
    onPrimaryContainer = FluentyBrand500,

    secondary = FluentyBase400,
    onSecondary = FluentyBase1000,
    secondaryContainer = FluentyBase900,
    onSecondaryContainer = FluentyBase150,

    tertiary = FluentyBrand500,
    onTertiary = FluentyBase1000,
    tertiaryContainer = FluentyBrand900,
    onTertiaryContainer = FluentyBrand500,

    error = FluentyRed500,
    onError = FluentyBase0,
    errorContainer = FluentyRed600,
    onErrorContainer = FluentyRed200,

    background = FluentyBase1000,
    onBackground = FluentyBase0,
    surface = FluentyBase950,
    onSurface = FluentyBase0,
    surfaceVariant = FluentyBase900,
    onSurfaceVariant = FluentyBase150,

    outline = FluentyBase100Alpha10,
    outlineVariant = FluentyBase800,
)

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