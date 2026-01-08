package com.bksd.speaking.domain

class StartRecordingUseCase(
    private val recorder: AudioRecorder
) {
    operator fun invoke(): Result<Unit> = recorder.start()
}

class StopRecordingUseCase(
    private val recorder: AudioRecorder
) {
    operator fun invoke(): Result<AudioRecording> = recorder.stop()
}