package com.bksd.fluenty.home.presentation.component.recording

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.presentation.util.UiText
import com.bksd.core.presentation.util.formatMMSS
import com.bksd.fluenty.home.presentation.RecordingState
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.recording_completed
import fluenty.composeapp.generated.resources.recording_idle_prompt
import fluenty.composeapp.generated.resources.recording_in_progress
import fluenty.composeapp.generated.resources.recording_processing
import kotlin.time.Duration

@Composable
fun RecordingStatusText(
    recordingState: RecordingState,
    duration: Duration
) {
    val statusText: UiText = when (recordingState) {
        is RecordingState.Idle -> UiText.Resource(Res.string.recording_idle_prompt)
        is RecordingState.Recording -> UiText.Resource(
            id = Res.string.recording_in_progress,
            args = arrayOf(duration.formatMMSS())
        )
        is RecordingState.Processing -> UiText.Resource(Res.string.recording_processing)
        is RecordingState.Completed -> UiText.Resource(Res.string.recording_completed)
    }

    val textColor = when (recordingState) {
        is RecordingState.Recording -> MaterialTheme.colorScheme.primary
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
            recordingState = RecordingState.Idle,
            duration = Duration.ZERO
        )
    }
}