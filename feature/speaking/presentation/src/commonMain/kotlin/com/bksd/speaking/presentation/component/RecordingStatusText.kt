package com.bksd.speaking.presentation.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.presentation.util.UiText
import com.bksd.core.presentation.util.formatMMSS
import com.bksd.speaking.presentation.component.model.RecordingUiState
import fluenty.feature.speaking.presentation.generated.resources.Res
import fluenty.feature.speaking.presentation.generated.resources.recording_completed
import fluenty.feature.speaking.presentation.generated.resources.recording_idle_prompt
import fluenty.feature.speaking.presentation.generated.resources.recording_in_progress
import fluenty.feature.speaking.presentation.generated.resources.recording_processing
import kotlin.time.Duration

@Composable
fun RecordingStatusText(
    recordingUiState: RecordingUiState,
    duration: Duration
) {
    val statusText: UiText = when (recordingUiState) {
        is RecordingUiState.Idle -> UiText.Resource(Res.string.recording_idle_prompt)
        is RecordingUiState.Recording -> UiText.Resource(
            id = Res.string.recording_in_progress,
            args = arrayOf(duration.formatMMSS())
        )

        is RecordingUiState.Processing -> UiText.Resource(Res.string.recording_processing)
        is RecordingUiState.Completed -> UiText.Resource(Res.string.recording_completed)
    }

    val textColor = when (recordingUiState) {
        is RecordingUiState.Recording -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
    }

    Text(
        text = statusText.asString(),
        style = MaterialTheme.typography.bodyMedium,
        color = textColor
    )
}

@Preview
@Composable
fun Preview() {
    FluentyTheme {
        RecordingStatusText(
            recordingUiState = RecordingUiState.Idle,
            duration = Duration.ZERO
        )
    }
}