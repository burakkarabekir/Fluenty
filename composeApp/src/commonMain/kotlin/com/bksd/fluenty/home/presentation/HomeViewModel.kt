package com.bksd.fluenty.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bksd.fluenty.home.presentation.HomeEvent.NavigateToDailyTopic
import com.bksd.speaking.domain.AudioRecorder
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import com.bksd.speaking.domain.RecordingState as DomainRecordingState

class HomeViewModel(
    private val audioRecorder: AudioRecorder
) : ViewModel() {

    private var hasLoadedInitialData = false

    private val eventChannel = Channel<HomeEvent>()
    val events = eventChannel.receiveAsFlow()

    private val _state = MutableStateFlow(HomeState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                observeRecordingState()
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = HomeState()
        )

    private var recordingTimerJob: Job? = null
    private var amplitudeSamplingJob: Job? = null

    private fun observeRecordingState() {
        viewModelScope.launch {
            audioRecorder.state.collect { domainState ->
                val uiState = when (domainState) {
                    is DomainRecordingState.Idle -> RecordingState.Idle
                    is DomainRecordingState.Recording -> RecordingState.Recording
                    is DomainRecordingState.Paused -> RecordingState.Recording // Treat paused as recording for UI
                    is DomainRecordingState.Error -> RecordingState.Idle
                }
                _state.update { it.copy(recordingState = uiState) }
            }
        }
    }

    fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.OnDailyTopicClick -> viewModelScope.launch {
                eventChannel.send(NavigateToDailyTopic(action.dailyTopic))
            }
            is HomeAction.OnRecordingProgress -> {
                _state.update {
                    it.copy(
                        recordingDurationSeconds = action.durationSeconds,
                        audioWaveformData = action.waveformData
                    )
                }
            }
            HomeAction.OnRecordClick -> requestAudioPermission()
            HomeAction.OnAudioPermissionGranted -> startRecording()
            HomeAction.OnStopRecording -> stopRecording()
            HomeAction.OnCancelRecording -> cancelRecording()
        }
    }

    private fun requestAudioPermission() = viewModelScope.launch {
        eventChannel.send(HomeEvent.RequestAudioPermission)
    }

    private fun startRecording() {
        viewModelScope.launch {
            audioRecorder.start()
                .onSuccess {
                    _state.update {
                        it.copy(
                            recordingState = RecordingState.Recording,
                            recordingDurationSeconds = 0,
                            audioWaveformData = emptyList()
                        )
                    }
                    startRecordingTimer()
                    startAmplitudeSampling()
                }
                .onFailure { error ->
                    eventChannel.send(HomeEvent.ShowError(error.message ?: "Failed to start recording"))
                }
        }
    }

    private fun stopRecording() {
        viewModelScope.launch {
            _state.update { it.copy(recordingState = RecordingState.Processing) }

            audioRecorder.stop()
                .onSuccess { recording ->
                    stopTimers()
                    _state.update {
                        it.copy(
                            recordingState = RecordingState.Completed(recording.filePath),
                            audioWaveformData = emptyList()
                        )
                    }
                    eventChannel.send(HomeEvent.RecordingCompleted(recording.filePath))
                }
                .onFailure { error ->
                    stopTimers()
                    _state.update { it.copy(recordingState = RecordingState.Idle) }
                    eventChannel.send(HomeEvent.ShowError(error.message ?: "Failed to stop recording"))
                }
        }
    }

    private fun cancelRecording() {
        audioRecorder.cancel()
        stopTimers()
        _state.update {
            it.copy(
                recordingState = RecordingState.Idle,
                recordingDurationSeconds = 0,
                audioWaveformData = emptyList()
            )
        }
    }

    private fun startRecordingTimer() {
        recordingTimerJob?.cancel()
        recordingTimerJob = viewModelScope.launch {
            var seconds = 0
            while (isActive) {
                delay(1000L)
                seconds++
                _state.update { it.copy(recordingDurationSeconds = seconds) }
            }
        }
    }

    private fun startAmplitudeSampling() {
        amplitudeSamplingJob?.cancel()
        amplitudeSamplingJob = viewModelScope.launch {
            val waveformData = mutableListOf<Float>()
            val maxBars = 50 // Maximum number of bars to display

            while (isActive) {
                delay(100L) // Sample every 100ms

                // Generate simulated amplitude (in production, get from AudioRecorder)
                val amplitude = generateSimulatedAmplitude()

                waveformData.add(amplitude)
                if (waveformData.size > maxBars) {
                    waveformData.removeAt(0)
                }

                _state.update { it.copy(audioWaveformData = waveformData.toList()) }
            }
        }
    }

    /**
     * Generates simulated amplitude values for waveform visualization.
     * In production, this should be replaced with actual amplitude from AudioRecorder.
     */
    private fun generateSimulatedAmplitude(): Float {
        return (0.2f + kotlin.random.Random.nextFloat() * 0.6f)
    }

    private fun stopTimers() {
        recordingTimerJob?.cancel()
        recordingTimerJob = null
        amplitudeSamplingJob?.cancel()
        amplitudeSamplingJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopTimers()
        audioRecorder.cancel()
    }
}