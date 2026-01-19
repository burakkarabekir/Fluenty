package com.bksd.fluenty.screens.home

import com.bksd.core.domain.model.RecordingDetails
import com.bksd.speaking.presentation.component.model.DailySpeakingTopic

sealed interface HomeEvent {
    data class ShowError(val message: String) : HomeEvent
    data class NavigateToDailyTopic(val dailyTopic: DailySpeakingTopic) : HomeEvent
    data class RecordingCompleted(val recordingDetails: RecordingDetails) : HomeEvent
    data object RequestAudioPermission: HomeEvent
}