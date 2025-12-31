package com.bksd.core.design_system.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import fluenty.core.design_system.generated.resources.Manrope_Bold
import fluenty.core.design_system.generated.resources.Manrope_Light
import fluenty.core.design_system.generated.resources.Manrope_Medium
import fluenty.core.design_system.generated.resources.Manrope_Regular
import fluenty.core.design_system.generated.resources.Manrope_SemiBold
import fluenty.core.design_system.generated.resources.Res
import org.jetbrains.compose.resources.Font

val Manrope
    @Composable get() = FontFamily(
        Font(
            resource = Res.font.Manrope_Light,
            weight = FontWeight.Light
        ),
        Font(
            resource = Res.font.Manrope_Regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.Manrope_Medium,
            weight = FontWeight.Medium
        ),
        Font(
            resource = Res.font.Manrope_SemiBold,
            weight = FontWeight.SemiBold
        ),
        Font(
            resource = Res.font.Manrope_Bold,
            weight = FontWeight.Bold
        ),
    )

val Typography.labelXSmall: TextStyle
    @Composable get() = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        lineHeight = 14.sp
    )

val Typography.titleXSmall: TextStyle
    @Composable get() = TextStyle(
        fontFamily = Manrope,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp
    )

val Typography
    @Composable get() = Typography(
        titleLarge = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 30.sp,
            lineHeight = 36.sp
        ),
        titleMedium = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            lineHeight = 28.sp
        ),
        titleSmall = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.Normal,
            fontSize = 18.sp,
            lineHeight = 26.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        bodySmall = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        labelMedium = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        labelSmall = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        headlineSmall = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 18.sp
        ),
        displaySmall = TextStyle(
            fontFamily = Manrope,
            fontWeight = FontWeight.SemiBold,
            fontSize = 11.sp,
            lineHeight = 14.sp
        ),
    )