package com.bksd.fluenty.home.presentation.component.recording

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.presentation.util.UiText
import com.bksd.core.presentation.util.formatMMSS
import com.bksd.fluenty.home.presentation.RecordingUiModel
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.recording_completed
import fluenty.composeapp.generated.resources.recording_idle_prompt
import fluenty.composeapp.generated.resources.recording_in_progress
import fluenty.composeapp.generated.resources.recording_processing
import kotlin.time.Duration

@Composable
fun RecordingStatusText(
    recordingUiModel: RecordingUiModel,
    duration: Duration
) {
    val statusText: UiText = when (recordingUiModel) {
        is RecordingUiModel.Idle -> UiText.Resource(Res.string.recording_idle_prompt)
        is RecordingUiModel.Recording -> UiText.Resource(
            id = Res.string.recording_in_progress,
            args = arrayOf(duration.formatMMSS())
        )
        is RecordingUiModel.Processing -> UiText.Resource(Res.string.recording_processing)
        is RecordingUiModel.Completed -> UiText.Resource(Res.string.recording_completed)
    }

    val textColor = when (recordingUiModel) {
        is RecordingUiModel.Recording -> MaterialTheme.colorScheme.primary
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
            recordingUiModel = RecordingUiModel.Idle,
            duration = Duration.ZERO
        )
    }
}