package com.bksd.speaking.presentation.component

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.domain.model.RecordingDetails
import com.bksd.speaking.presentation.component.model.RecordingUiState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

private object RecordingSectionDefaults {
    val containerShape = RoundedCornerShape(24.dp)
    val containerPadding = 24.dp
    val waveformHeight = 48.dp
}

/**
 * Recording section that displays the audio waveform visualizer,
 * record button, and recording status/instructions.
 *
 * @param uiState Current state of recording
 * @param duration Current recording duration
 * @param amplitudes List of amplitude values for waveform visualization (0f to 1f)
 * @param onRecordClick Callback when record button is clicked
 * @param modifier Modifier for the component
 */
@Composable
fun SpeakingCard(
    uiState: RecordingUiState,
    duration: Duration,
    amplitudes: ImmutableList<Float>,
    onRecordClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isRecording = uiState is RecordingUiState.Recording

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RecordingSectionDefaults.containerShape)
            .background(MaterialTheme.colorScheme.surface)
            .border(
                width = 2.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                shape = RecordingSectionDefaults.containerShape
            )
            .padding(RecordingSectionDefaults.containerPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Waveform Visualizer
        VoiceVisualizer(
            amplitudes = amplitudes,
            isRecording = isRecording,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(RecordingSectionDefaults.waveformHeight)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Record Button
        RecordButton(
            isRecording = isRecording,
            onClick = onRecordClick,
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Status Text
        RecordingStatusText(
            recordingUiState = uiState,
            duration = duration
        )
    }
}

@Preview
@Composable
private fun SpeakingCardLightCompletePreview() {
    FluentyTheme(darkTheme = false) {
        SpeakingCard(
            uiState = RecordingUiState.Completed(
                RecordingDetails(
                    filePath = null,
                    duration = 15.seconds
                )
            ),
            duration = 15.seconds,
            amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            onRecordClick = {}
        )
    }
}

@Preview
@Composable
private fun RecordingSectionLightRecordingPreview() {
    FluentyTheme(darkTheme = false) {
        SpeakingCard(
            uiState = RecordingUiState.Recording(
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
private fun SpeakingCardDarkIdlePreview() {
    FluentyTheme(darkTheme = true) {
        SpeakingCard(
            uiState = RecordingUiState.Idle,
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
        SpeakingCard(
            uiState = RecordingUiState.Recording(
                durationSeconds = 15,
                amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            ),
            duration = 15.seconds,
            amplitudes = persistentListOf(0.3f, 0.5f, 0.8f, 0.4f, 0.6f, 0.9f, 0.3f, 0.7f),
            onRecordClick = {}
        )
    }
}

