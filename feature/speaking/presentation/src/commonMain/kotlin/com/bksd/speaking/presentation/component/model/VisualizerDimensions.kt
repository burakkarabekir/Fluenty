package com.bksd.speaking.presentation.component.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.geometry.CornerRadius

@Immutable
internal data class VisualizerDimensions(
    val barWidth: Float,
    val spacing: Float,
    val cornerRadius: CornerRadius,
    val minBarHeight: Float,
    val idleMinBarHeight: Float
)
