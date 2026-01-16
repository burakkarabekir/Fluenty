package com.bksd.speaking.domain.usecase

import com.bksd.speaking.domain.AudioRecorder
import com.bksd.speaking.domain.AudioRecording

class StartRecordingUseCase(
    private val recorder: AudioRecorder
) {
    operator fun invoke(): Result<Unit> = recorder.play()
}

class StopRecordingUseCase(
    private val recorder: AudioRecorder
) {
    operator fun invoke(): Result<AudioRecording> = recorder.stop()
}