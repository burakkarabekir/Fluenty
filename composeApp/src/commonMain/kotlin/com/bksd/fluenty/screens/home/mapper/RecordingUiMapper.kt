package com.bksd.fluenty.screens.home.mapper

import com.bksd.core.domain.model.RecordingDetails
import com.bksd.fluenty.screens.home.RecordingUiModel
import com.bksd.speaking.domain.AudioRecording
import com.bksd.speaking.domain.RecordingState
import kotlinx.collections.immutable.toPersistentList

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