package com.bksd.fluenty.screens.home.presentation.mapper

import com.bksd.fluenty.screens.home.presentation.RecordingUiModel
import com.bksd.speaking.domain.RecordingState

fun RecordingState.toUiState(): com.bksd.fluenty.screens.home.presentation.RecordingUiModel = when (this) {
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