package com.bksd.speaking.domain

sealed interface RecordingState {
    data object Idle : RecordingState
    data object Recording : RecordingState
    data object Paused : RecordingState
    data class Error(val message: String) : RecordingState
}
