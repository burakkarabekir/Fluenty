package com.bksd.speaking.domain

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

sealed interface RecordingState {
    data object Idle : RecordingState
    data class Recording(val data: RecordingData = RecordingData()) : RecordingState
    data class Paused(val data: RecordingData = RecordingData()) : RecordingState
    data class Error(val message: String) : RecordingState
}

data class RecordingData(
    val durationSeconds: Int = 0,
    val amplitudes: ImmutableList<Float> = persistentListOf(),
)

