@file:OptIn(ExperimentalForeignApi::class)

package com.bksd.speaking.domain

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import platform.AVFAudio.AVAudioRecorder
import platform.AVFAudio.AVAudioSession
import platform.AVFAudio.AVAudioSessionCategoryRecord
import platform.AVFAudio.AVEncoderBitRateKey
import platform.AVFAudio.AVFormatIDKey
import platform.AVFAudio.AVNumberOfChannelsKey
import platform.AVFAudio.AVSampleRateKey
import platform.AVFAudio.setActive
import platform.CoreAudioTypes.kAudioFormatMPEG4AAC
import platform.Foundation.*
import kotlin.time.Duration.Companion.milliseconds

internal class IosAudioRecorder : AudioRecorder {

    private val _state = MutableStateFlow<RecordingState>(RecordingState.Idle)
    override val state: StateFlow<RecordingState> = _state

    private var recorder: AVAudioRecorder? = null
    private var startTimestamp: Long = 0L
    private var outputUrl: NSURL? = null

    override fun start(): Result<Unit> = runCatching {
        val session = AVAudioSession.sharedInstance()

        session.setCategory(
            AVAudioSessionCategoryRecord,
            error = null
        )
        session.setActive(true, error = null)

        val fileName =
            "recording_${NSDate().timeIntervalSince1970}.m4a"
        val path =
            NSTemporaryDirectory() + fileName

        val url = NSURL.fileURLWithPath(path)
        outputUrl = url

        val settings: Map<Any?, Any?> = mapOf(
            AVFormatIDKey to kAudioFormatMPEG4AAC,
            AVSampleRateKey to 44_100,
            AVNumberOfChannelsKey to 1,
            AVEncoderBitRateKey to 128_000
        )

        recorder = AVAudioRecorder(
            uRL = url,
            settings = settings,
            error = null
        )

        recorder?.prepareToRecord()
        recorder?.record()

        startTimestamp =
            (NSDate().timeIntervalSince1970 * 1000).toLong()

        _state.value = RecordingState.Recording
    }

    override fun pause(): Result<Unit> = runCatching {
        recorder?.pause()
        _state.value = RecordingState.Paused
    }

    override fun resume(): Result<Unit> = runCatching {
        recorder?.record()
        _state.value = RecordingState.Recording
    }

    override fun stop(): Result<AudioRecording> = runCatching {
        val url = outputUrl ?: error("No recording in progress")

        recorder?.stop()
        recorder = null

        val endTimestamp =
            (NSDate().timeIntervalSince1970 * 1000).toLong()

        val duration =
            (endTimestamp - startTimestamp).milliseconds

        _state.value = RecordingState.Idle

        AudioRecording(
            filePath = url.path ?: "",
            duration = duration
        )
    }

    override fun cancel() {
        recorder?.stop()
        recorder = null

        outputUrl?.let {
            NSFileManager.defaultManager.removeItemAtURL(it, null)
        }

        outputUrl = null
        _state.value = RecordingState.Idle
    }
}