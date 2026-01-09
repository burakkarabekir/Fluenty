package com.bksd.fluenty.screens.journal

import com.bksd.fluenty.screens.home.HomeEvent

sealed interface JournalEvent {
    data class ShowError(val message: String) : JournalEvent

}