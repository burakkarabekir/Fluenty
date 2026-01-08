package com.bksd.speaking.presentation

sealed interface SpeakingEvent {
    data object Start : SpeakingEvent
    data object Pause : SpeakingEvent
    data object Resume : SpeakingEvent
    data object Stop : SpeakingEvent
}