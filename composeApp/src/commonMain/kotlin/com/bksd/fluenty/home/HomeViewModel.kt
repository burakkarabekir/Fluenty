package com.bksd.fluenty.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private var hasLoadedInitialData = false

    private val eventChannel = Channel<HomeEvent>()
    val events = eventChannel.receiveAsFlow()

    private val _state = MutableStateFlow(HomeState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                /** Load initial data here **/
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = HomeState()
        )

    fun onAction(action: HomeAction) {
        when (action) {
            is HomeAction.OnDailyTopicClick -> viewModelScope.launch {
                eventChannel.send(HomeEvent.NavigateToDailyTopic(action.dailyTopic))
            }
            is HomeAction.OnRecordingProgress -> {

            }
            HomeAction.OnStartRecording -> {

            }
            HomeAction.OnStopRecording -> {

            }
            HomeAction.OnCancelRecording -> {

            }
        }
    }

}