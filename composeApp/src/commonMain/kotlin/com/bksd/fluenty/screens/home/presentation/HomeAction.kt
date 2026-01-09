package com.bksd.fluenty.screens.home.presentation

sealed interface HomeAction {
    data class OnDailyTopicClick(val dailyTopic: com.bksd.fluenty.screens.home.presentation.DailySpeakingTopic) : HomeAction

    data object OnRecordClick : HomeAction
    data object OnAudioPermissionGranted : HomeAction
    data object OnStopRecording : HomeAction
    data object OnCancelRecording : HomeAction

}