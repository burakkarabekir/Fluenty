package com.bksd.journal.presentation.create

sealed interface CreateJournalEvent {
    data object FailedToSaveFile : CreateJournalEvent
    data object JournalSuccessfullySaved : CreateJournalEvent
}