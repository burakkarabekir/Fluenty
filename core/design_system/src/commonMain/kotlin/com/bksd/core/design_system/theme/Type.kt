package com.bksd.core.design_system.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import fluenty.core.design_system.generated.resources.Res
import fluenty.core.design_system.generated.resources.Urbanist_Bold
import fluenty.core.design_system.generated.resources.Urbanist_ExtraBold
import fluenty.core.design_system.generated.resources.Urbanist_Light
import fluenty.core.design_system.generated.resources.Urbanist_Medium
import fluenty.core.design_system.generated.resources.Urbanist_Regular
import fluenty.core.design_system.generated.resources.Urbanist_SemiBold
import org.jetbrains.compose.resources.Font

val Urbanist
    @Composable get() = FontFamily(
        Font(
            resource = Res.font.Urbanist_Light,
            weight = FontWeight.Light
        ),
        Font(
            resource = Res.font.Urbanist_Regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.Urbanist_Medium,
            weight = FontWeight.Medium
        ),
        Font(
            resource = Res.font.Urbanist_SemiBold,
            weight = FontWeight.SemiBold
        ),
        Font(
            resource = Res.font.Urbanist_Bold,
            weight = FontWeight.Bold
        ),
        Font(
            resource = Res.font.Urbanist_ExtraBold,
            weight = FontWeight.ExtraBold
        ),
    )

val Typography.labelXSmall: TextStyle
    @Composable get() = TextStyle(
        fontFamily = Urbanist,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 11.sp,
        lineHeight = 14.sp
    )

val Typography.titleXSmall: TextStyle
    @Composable get() = TextStyle(
        fontFamily = Urbanist,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp
    )

val Typography
    @Composable get() = Typography(
        titleLarge = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.SemiBold,
            fontSize = 30.sp,
            lineHeight = 36.sp
        ),
        titleMedium = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            lineHeight = 28.sp
        ),
        titleSmall = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.Normal,
            fontSize = 18.sp,
            lineHeight = 26.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        bodySmall = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        labelLarge = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            lineHeight = 24.sp
        ),
        labelMedium = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        labelSmall = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        headlineMedium = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = 32.sp
        ),
        headlineSmall = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 18.sp
        ),
        displayLarge = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 24.sp,
            lineHeight = 28.sp
        ),
        displayMedium = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            lineHeight = 14.sp
        ),
        displaySmall = TextStyle(
            fontFamily = Urbanist,
            fontWeight = FontWeight.SemiBold,
            fontSize = 11.sp,
            lineHeight = 14.sp
        ),
    )