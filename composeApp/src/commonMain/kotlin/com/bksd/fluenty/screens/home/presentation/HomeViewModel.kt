package com.bksd.fluenty.screens.home.presentation

import androidx.lifecycle.viewModelScope
import com.bksd.core.presentation.util.BaseViewModel
import com.bksd.core.presentation.util.UiText
import com.bksd.fluenty.screens.home.presentation.HomeEvent.NavigateToDailyTopic
import com.bksd.fluenty.screens.home.presentation.mapper.toUiState
import com.bksd.speaking.domain.AudioRecorder
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.error_couldnt_save_file
import fluenty.composeapp.generated.resources.error_recording_stop
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class HomeViewModel(
    private val audioRecorder: AudioRecorder
) : BaseViewModel<com.bksd.fluenty.screens.home.presentation.HomeAction, com.bksd.fluenty.screens.home.presentation.HomeEvent>() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(_root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeState())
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
            initialValue = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeState()
        )

    private fun observeRecordingState() = launch {
            audioRecorder.state.collect { domainState ->
                _state.update { it.copy(recordingUi = domainState.toUiState()) }
            }
    }

    override fun onAction(action: com.bksd.fluenty.screens.home.presentation.HomeAction) {
        when (action) {
            is com.bksd.fluenty.screens.home.presentation.HomeAction.OnDailyTopicClick -> sendEvent(NavigateToDailyTopic(action.dailyTopic))
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnRecordClick -> sendEvent(
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeEvent.RequestAudioPermission)
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnAudioPermissionGranted -> startRecording()
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnStopRecording -> stopRecording()
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnCancelRecording -> audioRecorder.cancel()
        }
    }

    private fun startRecording() = launch {
            audioRecorder.start()
                .onFailure { error ->
                    sendEvent(
                        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeEvent.ShowError(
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
                recordingUi = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Processing
            )
        }

        audioRecorder.stop()
            .onSuccess { recording ->
                _state.update {
                    it.copy(
                        recordingUi = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Completed(recording.filePath)
                    )
                }
                sendEvent(_root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeEvent.RecordingCompleted(recording.filePath))
            }
            .onFailure { error ->
                _state.update { it.copy(recordingUi = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Idle) }
                sendEvent(
                    _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeEvent.ShowError(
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