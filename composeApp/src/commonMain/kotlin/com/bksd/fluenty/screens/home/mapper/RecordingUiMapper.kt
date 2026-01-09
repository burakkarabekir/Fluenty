package com.bksd.fluenty.screens.home.mapper

import com.bksd.fluenty.screens.home.RecordingUiModel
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