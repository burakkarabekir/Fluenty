package com.bksd.speaking.presentation.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.speaking.presentation.component.model.VisualizerDimensions
import com.bksd.speaking.presentation.component.model.VisualizerStyle
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlin.math.PI
import kotlin.math.sin

@Composable
internal fun rememberVisualizerDimensions(
    style: VisualizerStyle
): VisualizerDimensions {
    val density = LocalDensity.current

    return remember(density, style) {
        with(density) {
            VisualizerDimensions(
                barWidth = style.barWidth.toPx(),
                spacing = style.barSpacing.toPx(),
                cornerRadius = CornerRadius(style.cornerRadius.toPx()),
                minBarHeight = style.minBarHeight.toPx(),
                idleMinBarHeight = style.idleMinBarHeight.toPx()
            )
        }
    }
}

@Composable
fun VoiceVisualizer(
    amplitudes: ImmutableList<Float>,
    isRecording: Boolean,
    modifier: Modifier = Modifier,
    style: VisualizerStyle = VisualizerStyle()
) {
    val dimensions = rememberVisualizerDimensions(style)

    val onSurfaceColor = MaterialTheme.colorScheme.onSurface
    val visualizerColor = remember(onSurfaceColor) { onSurfaceColor.copy(alpha = 0.4f) }
    val activeVoiceLevelColor = MaterialTheme.colorScheme.primary

    // Animation for idle state
    val idleAnimationProgress = if (!isRecording) {
        val transition = rememberInfiniteTransition(label = "voiceLevelAnimation")
        transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(2000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "idleVoiceLevels"
        ).value
    } else 0f

    Canvas(modifier = modifier) {
        val totalBarWidth = dimensions.barWidth + dimensions.spacing
        val barCount = (size.width / totalBarWidth).toInt()
        val centerY = size.height / 2

        if (barCount <= 0) return@Canvas

        if (isRecording && amplitudes.isNotEmpty()) {
            drawActiveVoiceLevels(
                amplitudes = amplitudes,
                barCount = barCount,
                dimensions = dimensions,
                centerY = centerY,
                color = activeVoiceLevelColor
            )
        } else {
            drawIdleVoiceLevels(
                barCount = barCount,
                dimensions = dimensions,
                centerY = centerY,
                color = visualizerColor,
                animationProgress = idleAnimationProgress
            )
        }
    }
}

private fun DrawScope.drawActiveVoiceLevels(
    amplitudes: List<Float>,
    barCount: Int,
    dimensions: VisualizerDimensions,
    centerY: Float,
    color: Color
) {
    val contentWidth = barCount * (dimensions.barWidth + dimensions.spacing) - dimensions.spacing
    val startX = (size.width - contentWidth) / 2

    for (i in 0 until barCount) {
        val ratio = i.toFloat() / barCount
        val amplitudeIndex = (ratio * amplitudes.size).toInt().coerceIn(0, amplitudes.lastIndex)
        val amplitude = amplitudes.getOrElse(amplitudeIndex) { 0f }
        val barHeight = (amplitude * size.height).coerceIn(dimensions.minBarHeight, size.height)
        val x = startX + i * (dimensions.barWidth + dimensions.spacing)

        drawRoundRect(
            color = color,
            topLeft = Offset(x, centerY - barHeight / 2),
            size = Size(dimensions.barWidth, barHeight),
            cornerRadius = dimensions.cornerRadius
        )
    }
}

private fun DrawScope.drawIdleVoiceLevels(
    barCount: Int,
    dimensions: VisualizerDimensions,
    centerY: Float,
    color: Color,
    animationProgress: Float
) {
    val contentWidth = barCount * (dimensions.barWidth + dimensions.spacing) - dimensions.spacing
    val startX = (size.width - contentWidth) / 2
    val maxHeight = size.height * 0.4f

    for (i in 0 until barCount) {
        val phase = (i.toFloat() / barCount + animationProgress) * 2 * PI.toFloat()
        val waveAmplitude = (sin(phase) * 0.5f + 0.5f)
        val barHeight =
            dimensions.idleMinBarHeight + (maxHeight - dimensions.idleMinBarHeight) * waveAmplitude * 0.3f
        val x = startX + i * (dimensions.barWidth + dimensions.spacing)

        drawRoundRect(
            color = color,
            topLeft = Offset(x, centerY - barHeight / 2),
            size = Size(dimensions.barWidth, barHeight),
            cornerRadius = dimensions.cornerRadius
        )
    }
}

@Preview
@Composable
fun PreviewIdle() {
    FluentyTheme {
        VoiceVisualizer(
            amplitudes = persistentListOf(0.3f, 0.5f),
            isRecording = false
        )
    }
}

@Preview
@Composable
fun PreviewRecording() {
    FluentyTheme {
        VoiceVisualizer(
            amplitudes = persistentListOf(0.3f, 0.5f),
            isRecording = true
        )
    }
}