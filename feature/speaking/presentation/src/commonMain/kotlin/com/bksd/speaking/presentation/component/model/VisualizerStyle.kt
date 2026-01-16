package com.bksd.speaking.presentation.component.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class VisualizerStyle(
    val barWidth: Dp = 4.dp,
    val barSpacing: Dp = 3.dp,
    val cornerRadius: Dp = 2.dp,
    val minBarHeight: Dp = 4.dp,
    val idleMinBarHeight: Dp = 8.dp,
    val idleWaveIntensity: Float = 0.3f
)