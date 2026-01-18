@file:OptIn(ExperimentalForeignApi::class)

package com.bksd.speaking.domain

import kotlinx.cinterop.ExperimentalForeignApi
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
import platform.AVFAudio.AVAudioRecorder
import platform.AVFAudio.AVAudioSession
import platform.AVFAudio.AVAudioSessionCategoryRecord
import platform.AVFAudio.AVEncoderBitRateKey
import platform.AVFAudio.AVFormatIDKey
import platform.AVFAudio.AVNumberOfChannelsKey
import platform.AVFAudio.AVSampleRateKey
import platform.AVFAudio.setActive
import platform.CoreAudioTypes.kAudioFormatMPEG4AAC
import platform.Foundation.NSDate
import platform.Foundation.NSFileManager
import platform.Foundation.NSTemporaryDirectory
import platform.Foundation.NSURL
import platform.Foundation.timeIntervalSince1970
import kotlin.time.Duration.Companion.milliseconds

internal class IosAudioRecorder : AudioRecorder {

    private val _state = MutableStateFlow<RecordingState>(RecordingState.Idle)
    override val state: StateFlow<RecordingState> = _state

    private var recorder: AVAudioRecorder? = null
    private var startTimestamp: Long = 0L
    private var outputUrl: NSURL? = null

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var samplingJob: Job? = null
    private val amplitudes = mutableListOf<Float>()

    override fun play(): Result<Unit> = runCatching {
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
        ).apply {
            meteringEnabled = true
        }

        recorder?.prepareToRecord()
        recorder?.record()

        startTimestamp =
            (NSDate().timeIntervalSince1970 * 1000).toLong()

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
        recorder?.record()
        _state.value = RecordingState.Recording(getCurrentRecordingData())
        startSampling()
    }

    override fun stop(): Result<AudioRecording> = runCatching {
        val url = outputUrl ?: error("No recording in progress")

        samplingJob?.cancel()
        recorder?.stop()
        recorder = null

        val endTimestamp =
            (NSDate().timeIntervalSince1970 * 1000).toLong()

        val duration =
            (endTimestamp - startTimestamp).milliseconds

        amplitudes.clear()
        _state.value = RecordingState.Idle

        AudioRecording(
            filePath = url.path ?: "",
            duration = duration,
            amplitudes = amplitudes.toList()
        )
    }

    override fun cancel() {
        samplingJob?.cancel()
        recorder?.stop()
        recorder = null

        outputUrl?.let {
            NSFileManager.defaultManager.removeItemAtURL(it, null)
        }

        outputUrl = null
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
        recorder?.updateMeters()
        // averagePowerForChannel returns dB value, typically -160 to 0
        val power = recorder?.averagePowerForChannel(0u) ?: -160f
        // Normalize to 0-1 range
        return ((power + 160f) / 160f).coerceIn(0f, 1f)
    }

    private fun getCurrentRecordingData(): RecordingData {
        val currentTimestamp = (NSDate().timeIntervalSince1970 * 1000).toLong()
        val durationSeconds = ((currentTimestamp - startTimestamp) / 1000).toInt()
        return RecordingData(
            durationSeconds = durationSeconds,
            amplitudes = amplitudes.toPersistentList()
        )
    }

    private companion object {
        const val SAMPLING_INTERVAL_MS = 100L
        const val MAX_AMPLITUDE_SAMPLES = 50
    }
}