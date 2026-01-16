package com.bksd.fluenty.screens.home.mapper

import com.bksd.core.domain.model.RecordingDetails
import com.bksd.speaking.domain.AudioRecording
import com.bksd.speaking.domain.RecordingState
import com.bksd.speaking.presentation.component.model.RecordingUiState
import kotlinx.collections.immutable.toPersistentList

fun RecordingState.toUiState(): RecordingUiState = when (this) {
    is RecordingState.Idle -> RecordingUiState.Idle
    is RecordingState.Recording -> RecordingUiState.Recording(
        durationSeconds = data.durationSeconds,
        amplitudes = data.amplitudes
    )

    is RecordingState.Paused -> RecordingUiState.Recording(
        durationSeconds = data.durationSeconds,
        amplitudes = data.amplitudes
    )

    is RecordingState.Error -> RecordingUiState.Idle
}

fun RecordingDetails.toAudioRecording(): AudioRecording = AudioRecording(
    filePath = filePath.orEmpty(),
    amplitudes = amplitudes,
    duration = duration
)

fun AudioRecording.toRecordingDetails(): RecordingDetails = RecordingDetails(
    filePath = filePath,
    amplitudes = amplitudes.toPersistentList(),
    duration = duration
)