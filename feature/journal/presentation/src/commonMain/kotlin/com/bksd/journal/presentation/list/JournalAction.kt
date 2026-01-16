package com.bksd.journal.presentation.list

import com.bksd.journal.domain.model.TrackSizeInfo

sealed interface JournalAction {
    data class OnTrackSizeAvailable(val trackSizeInfo: TrackSizeInfo): JournalAction
    data class OnPlayJournalClick(val journalId: Int): JournalAction
    data object OnPauseAudioClick : JournalAction
}