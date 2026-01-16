package com.bksd.speaking.presentation.component.model

import androidx.compose.runtime.Immutable
import com.bksd.core.domain.model.RecordingDetails
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

@Immutable
sealed interface RecordingUiState {
    data object Idle : RecordingUiState
    data class Recording(
        private val durationSeconds: Int = 0,
        val amplitudes: ImmutableList<Float> = persistentListOf(),
    ) : RecordingUiState {
        val duration: Duration get() = durationSeconds.seconds
    }

    data object Processing : RecordingUiState
    data class Completed(val recordingDetails: RecordingDetails) : RecordingUiState
}