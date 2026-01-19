package com.bksd.fluenty.screens.home

import com.bksd.core.presentation.util.UiText
import com.bksd.speaking.presentation.component.model.DailySpeakingTopic
import com.bksd.speaking.presentation.component.model.RecordingUiState

data class HomeState(
    val isLoading: Boolean = false,
    val error: UiText? = null,
    val username: String = "Burak",
    val dailyTopic: DailySpeakingTopic? = DailySpeakingTopic(),
    val recordingUi: RecordingUiState = RecordingUiState.Idle,
)