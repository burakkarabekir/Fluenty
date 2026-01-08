package com.bksd.speaking.domain

sealed interface SpeakingState {
    data object Idle : SpeakingState
    data object Recording : SpeakingState
    data object Paused : SpeakingState
    data class Finished(val recording: AudioRecording) : SpeakingState
    data class Error(val message: String) : SpeakingState
}