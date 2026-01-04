package com.bksd.fluenty.home

sealed interface HomeEvent {
    data class ShowError(val message: String) : HomeEvent
    data class NavigateToDailyTopic(val dailyTopic: DailySpeakingTopic) : HomeEvent
}