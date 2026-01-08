package com.bksd.speaking.domain

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.File
import kotlin.time.Duration.Companion.milliseconds

internal class AndroidAudioRecorder(
    private val outputDir: File,
    private val context: Context
) : AudioRecorder {

    private val _state = MutableStateFlow<RecordingState>(RecordingState.Idle)
    override val state: StateFlow<RecordingState> = _state

    private var recorder: MediaRecorder? = null
    private var startTimestamp: Long = 0L
    private var outputFile: File? = null

    override fun start(): Result<Unit> = runCatching {
        check(_state.value == RecordingState.Idle) {
            "Recorder is not idle"
        }

        val file = File(
            outputDir,
            "recording_${System.currentTimeMillis()}.m4a"
        )

        recorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(context)
        } else {
            @Suppress("DEPRECATION")
            MediaRecorder()
        }.apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setAudioSamplingRate(44100)
            setAudioEncodingBitRate(128_000)
            setOutputFile(file.absolutePath)
            prepare()
            start()
        }

        outputFile = file
        startTimestamp = System.currentTimeMillis()
        _state.value = RecordingState.Recording
    }

    override fun pause(): Result<Unit> = runCatching {
        recorder?.pause()
        _state.value = RecordingState.Paused
    }

    override fun resume(): Result<Unit> = runCatching {
        recorder?.resume()
        _state.value = RecordingState.Recording
    }

    override fun stop(): Result<AudioRecording> = runCatching {
        val file = outputFile ?: error("No recording file")

        recorder?.apply {
            stop()
            release()
        }

        recorder = null

        val duration =
            (System.currentTimeMillis() - startTimestamp).milliseconds

        _state.value = RecordingState.Idle

        AudioRecording(
            filePath = file.absolutePath,
            duration = duration
        )
    }

    override fun cancel() {
        runCatching {
            recorder?.apply {
                stop()
                release()
            }
        }

        recorder = null
        outputFile?.delete()
        outputFile = null
        _state.value = RecordingState.Idle
    }
}