package com.bksd.speaking.domain

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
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

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var samplingJob: Job? = null
    private val amplitudes = mutableListOf<Float>()

    override fun play(): Result<Unit> = runCatching {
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
        amplitudes.clear()
        _state.value = RecordingState.Recording()
        startSampling()
    }

    override fun pause(): Result<Unit> = runCatching {
        recorder?.pause()
        samplingJob?.cancel()
        val currentData = getCurrentRecordingData()
        _state.value = RecordingState.Paused(currentData)
    }

    override fun resume(): Result<Unit> = runCatching {
        recorder?.resume()
        _state.value = RecordingState.Recording(getCurrentRecordingData())
        startSampling()
    }

    override fun stop(): Result<AudioRecording> = runCatching {
        val file = outputFile ?: error("No recording file")

        samplingJob?.cancel()
        recorder?.apply {
            stop()
            release()
        }

        recorder = null

        val duration =
            (System.currentTimeMillis() - startTimestamp).milliseconds

        AudioRecording(
            filePath = file.absolutePath,
            amplitudes = amplitudes.toPersistentList(),
            duration = duration
        )
    }.also {
        _state.value = RecordingState.Idle
        amplitudes.clear()
    }

    override fun cancel() {
        samplingJob?.cancel()
        runCatching {
            recorder?.apply {
                stop()
                release()
            }
        }

        recorder = null
        outputFile?.delete()
        outputFile = null
        amplitudes.clear()
        _state.value = RecordingState.Idle
    }

    private fun startSampling() {
        samplingJob?.cancel()
        samplingJob = scope.launch {
            while (isActive) {
                delay(SAMPLING_INTERVAL_MS)
                val amplitude = getAmplitude()
                amplitudes.add(amplitude)
                if (amplitudes.size > MAX_AMPLITUDE_SAMPLES) {
                    amplitudes.removeAt(0)
                }
                _state.value = RecordingState.Recording(getCurrentRecordingData())
            }
        }
    }

    private fun getAmplitude(): Float {
        val maxAmplitude = recorder?.maxAmplitude ?: 0
        return if (maxAmplitude > 0) {
            (maxAmplitude / MAX_AMPLITUDE.toFloat()).coerceIn(0f, 1f)
        } else {
            0f
        }
    }

    private fun getCurrentRecordingData(): RecordingData {
        val durationSeconds = ((System.currentTimeMillis() - startTimestamp) / 1000).toInt()
        return RecordingData(
            durationSeconds = durationSeconds,
            amplitudes = amplitudes.toPersistentList()
        )
    }

    private companion object {
        const val SAMPLING_INTERVAL_MS = 100L
        const val MAX_AMPLITUDE_SAMPLES = 50
        const val MAX_AMPLITUDE = 32767
    }
}