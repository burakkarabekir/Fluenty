package com.bksd.speaking.domain

import kotlinx.coroutines.flow.StateFlow

interface AudioRecorder {
    val state: StateFlow<RecordingState>
    fun start(): Result<Unit>
    fun pause(): Result<Unit>
    fun resume(): Result<Unit>
    fun stop(): Result<AudioRecording>
    fun cancel()
}