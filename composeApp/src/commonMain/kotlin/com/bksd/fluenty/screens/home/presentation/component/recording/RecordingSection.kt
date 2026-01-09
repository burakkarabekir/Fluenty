package com.bksd.fluenty.screens.home.presentation.component.recording

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.DarkSurface
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.fluenty.screens.home.presentation.RecordingUiModel
import com.bksd.fluenty.screens.home.presentation.component.recording.drawActiveWaveform
import com.bksd.fluenty.screens.home.presentation.component.recording.drawIdleWaveform
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlin.math.PI
import kotlin.math.sin
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

private object RecordingSectionDefaults {
    val containerShape = RoundedCornerShape(24.dp)
    val containerPadding = 24.dp
    val waveformHeight = 48.dp
    const val waveformBarWidth = 4f
    const val waveformBarSpacing = 3f
    const val waveformCornerRadius = 2f
}

/**
 * Recording section that displays the audio waveform visualizer,
 * record button, and recording status/instructions.
 *
 * @param recordingUiModel Current state of recording
 * @param duration Current recording duration
 * @param amplitudes List of amplitude values for waveform visualization (0f to 1f)
 * @param onRecordClick Callback when record button is clicked
 * @param modifier Modifier for the component
 */
@Composable
fun RecordingSection(
    recordingUiModel: com.bksd.fluenty.screens.home.presentation.RecordingUiModel,
    duration: Duration,
    amplitudes: ImmutableList<Float>,
    onRecordClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isRecording = recordingUiModel is com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Recording

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(_root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSectionDefaults.containerShape)
            .background(MaterialTheme.colorScheme.surface)
            .border(
                width = 2.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                shape = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSectionDefaults.containerShape
            )
            .padding(_root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSectionDefaults.containerPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Waveform Visualizer
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.WaveformVisualizer(
            amplitudes = amplitudes,
            isRecording = isRecording,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(_root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSectionDefaults.waveformHeight)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Record Button
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordButton(
            isRecording = isRecording,
            onClick = onRecordClick,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Status Text
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingStatusText(
            recordingUiModel = recordingUiModel,
            duration = duration
        )
    }
}

@Composable
private fun WaveformVisualizer(
    amplitudes: ImmutableList<Float>,
    isRecording: Boolean,
    modifier: Modifier = Modifier
) {
    val waveformColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
    val activeWaveformColor = MaterialTheme.colorScheme.primary

    // Animation for idle state
    val infiniteTransition = rememberInfiniteTransition(label = "waveformAnimation")
    val idleAnimationProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "idleWaveProgress"
    )

    Canvas(modifier = modifier) {
        val barWidth = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSectionDefaults.waveformBarWidth.dp.toPx()
        val spacing = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSectionDefaults.waveformBarSpacing.dp.toPx()
        val cornerRadius = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSectionDefaults.waveformCornerRadius.dp.toPx()
        val totalBarWidth = barWidth + spacing
        val barCount = (size.width / totalBarWidth).toInt()
        val centerY = size.height / 2

        if (isRecording && amplitudes.isNotEmpty()) {
            // Draw actual waveform from amplitudes
            drawActiveWaveform(
                amplitudes = amplitudes,
                barCount = barCount,
                barWidth = barWidth,
                spacing = spacing,
                cornerRadius = cornerRadius,
                centerY = centerY,
                color = activeWaveformColor
            )
        } else {
            // Draw idle/static waveform
            drawIdleWaveform(
                barCount = barCount,
                barWidth = barWidth,
                spacing = spacing,
                cornerRadius = cornerRadius,
                centerY = centerY,
                color = waveformColor,
                animationProgress = idleAnimationProgress
            )
        }
    }
}

private fun DrawScope.drawActiveWaveform(
    amplitudes: List<Float>,
    barCount: Int,
    barWidth: Float,
    spacing: Float,
    cornerRadius: Float,
    centerY: Float,
    color: Color
) {
    val startX = (size.width - (barCount * (barWidth + spacing) - spacing)) / 2

    for (i in 0 until barCount) {
        val amplitudeIndex = (i * amplitudes.size / barCount).coerceIn(0, amplitudes.lastIndex)
        val amplitude = amplitudes.getOrElse(amplitudeIndex) { 0.2f }
        val barHeight = (amplitude * size.height).coerceIn(4.dp.toPx(), size.height)
        val x = startX + i * (barWidth + spacing)

        drawRoundRect(
            color = color,
            topLeft = Offset(x, centerY - barHeight / 2),
            size = Size(barWidth, barHeight),
            cornerRadius = CornerRadius(cornerRadius)
        )
    }
}

private fun DrawScope.drawIdleWaveform(
    barCount: Int,
    barWidth: Float,
    spacing: Float,
    cornerRadius: Float,
    centerY: Float,
    color: Color,
    animationProgress: Float
) {
    val startX = (size.width - (barCount * (barWidth + spacing) - spacing)) / 2
    val minHeight = 8.dp.toPx()
    val maxHeight = size.height * 0.4f

    for (i in 0 until barCount) {
        // Create a subtle wave pattern with animation
        val phase = (i.toFloat() / barCount + animationProgress) * 2 * PI.toFloat()
        val waveAmplitude = (sin(phase) * 0.5f + 0.5f)
        val barHeight = minHeight + (maxHeight - minHeight) * waveAmplitude * 0.3f
        val x = startX + i * (barWidth + spacing)

        drawRoundRect(
            color = color,
            topLeft = Offset(x, centerY - barHeight / 2),
            size = Size(barWidth, barHeight),
            cornerRadius = CornerRadius(cornerRadius)
        )
    }
}

@Preview
@Composable
private fun RecordingSectionLightIdlePreview() {
    FluentyTheme(darkTheme = false) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSection(
            recordingUiModel = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Idle,
            duration = 0.seconds,
            amplitudes = persistentListOf(),
            onRecordClick = {}
        )
    }
}

@Preview
@Composable
private fun RecordingSectionLightRecordingPreview() {
    FluentyTheme(darkTheme = false) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSection(
            recordingUiModel = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Recording(
                durationSeconds = 15,
                amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            ),
            duration = 15.seconds,
            amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            onRecordClick = {}
        )
    }
}

@Preview
@Composable
private fun RecordingSectionLightCompletePreview() {
    FluentyTheme(darkTheme = false) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSection(
            recordingUiModel = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Completed(
                audioFilePath = "/path/to/audio.mp3"
            ),
            duration = 15.seconds,
            amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            onRecordClick = {}
        )
    }
}

@Preview
@Composable
private fun RecordingSectionDarkIdlePreview() {
    FluentyTheme(darkTheme = true) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSection(
            recordingUiModel = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Idle,
            duration = 0.seconds,
            amplitudes = persistentListOf(),
            onRecordClick = {}
        )
    }
}

@Preview
@Composable
private fun RecordingSectionDarkRecordingPreview() {
    FluentyTheme(darkTheme = true) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSection(
            recordingUiModel = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Recording(
                durationSeconds = 15,
                amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            ),
            duration = 15.seconds,
            amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            onRecordClick = {}
        )
    }
}

