package com.bksd.fluenty.screens.home

import com.bksd.speaking.presentation.component.model.DailySpeakingTopic

sealed interface HomeAction {
    data class OnDailyTopicClick(val dailyTopic: DailySpeakingTopic) : HomeAction

    data object OnRecordClick : HomeAction
    data object OnAudioPermissionGranted : HomeAction
    data object OnStopRecording : HomeAction
    data object OnCancelRecording : HomeAction

}