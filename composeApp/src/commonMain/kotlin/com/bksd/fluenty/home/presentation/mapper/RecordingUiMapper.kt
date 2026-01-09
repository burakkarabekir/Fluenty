package com.bksd.fluenty.home.presentation.mapper

import com.bksd.fluenty.home.presentation.RecordingUiModel
import com.bksd.speaking.domain.RecordingState

fun RecordingState.toUiState(): RecordingUiModel = when (this) {
    is RecordingState.Idle -> RecordingUiModel.Idle
    is RecordingState.Recording -> RecordingUiModel.Recording(
        durationSeconds = data.durationSeconds,
        amplitudes = data.amplitudes
    )
    is RecordingState.Paused -> RecordingUiModel.Recording(
        durationSeconds = data.durationSeconds,
        amplitudes = data.amplitudes
    )
    is RecordingState.Error -> RecordingUiModel.Idle
}