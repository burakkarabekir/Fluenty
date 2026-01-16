package com.bksd.journal.presentation.list

sealed interface JournalEvent {
    data class ShowError(val message: String) : JournalEvent

}