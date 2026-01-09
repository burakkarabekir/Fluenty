package com.bksd.fluenty.screens.home.presentation

sealed interface HomeEvent {
    data class ShowError(val message: String) : HomeEvent
    data class NavigateToDailyTopic(val dailyTopic: com.bksd.fluenty.screens.home.presentation.DailySpeakingTopic) : HomeEvent
    data class RecordingCompleted(val audioFilePath: String) : HomeEvent
    data object RequestAudioPermission: HomeEvent
}