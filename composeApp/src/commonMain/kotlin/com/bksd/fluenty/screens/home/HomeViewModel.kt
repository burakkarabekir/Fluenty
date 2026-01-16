package com.bksd.fluenty.screens.home

import androidx.lifecycle.viewModelScope
import com.bksd.core.presentation.util.BaseViewModel
import com.bksd.core.presentation.util.UiText
import com.bksd.fluenty.screens.home.mapper.toRecordingDetails
import com.bksd.fluenty.screens.home.mapper.toUiState
import com.bksd.speaking.domain.AudioRecorder
import com.bksd.speaking.presentation.component.model.RecordingUiState
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.error_couldnt_save_file
import fluenty.composeapp.generated.resources.error_recording_stop
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class HomeViewModel(
    private val audioRecorder: AudioRecorder,
) : BaseViewModel<HomeAction, HomeEvent>() {

    private var hasLoadedInitialData = false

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

    private fun observeRecordingState() = launch {
            audioRecorder.state.collect { domainState ->
                _state.update { it.copy(recordingUi = domainState.toUiState()) }
            }
    }

    override fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.OnDailyTopicClick -> sendEvent(HomeEvent.NavigateToDailyTopic(action.dailyTopic))
            HomeAction.OnRecordClick -> sendEvent(
                HomeEvent.RequestAudioPermission)
            HomeAction.OnAudioPermissionGranted -> startRecording()
            HomeAction.OnStopRecording -> stopRecording()
            HomeAction.OnCancelRecording -> audioRecorder.cancel()
        }
    }

    private fun startRecording() = launch {
        audioRecorder.play()
                .onFailure { error ->
                    sendEvent(
                        HomeEvent.ShowError(
                            error.message
                                ?: UiText.Resource(Res.string.error_couldnt_save_file)
                                    .asStringAsync()
                        )
                    )
                }
        }

    private fun stopRecording() = launch {
        _state.update {
            it.copy(
                recordingUi = RecordingUiState.Processing
            )
        }

        audioRecorder.stop()
            .onSuccess { recording ->
                val recordingDetails = recording.toRecordingDetails()
                _state.update {
                    it.copy(
                        recordingUi = RecordingUiState.Completed(recordingDetails)
                    )
                }
                sendEvent(HomeEvent.RecordingCompleted(recordingDetails))
            }
            .onFailure { error ->
                _state.update { it.copy(recordingUi = RecordingUiState.Idle) }
                sendEvent(
                    HomeEvent.ShowError(
                        error.message
                            ?: UiText.Resource(Res.string.error_recording_stop).asStringAsync()
                    )
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioRecorder.cancel()
    }
}