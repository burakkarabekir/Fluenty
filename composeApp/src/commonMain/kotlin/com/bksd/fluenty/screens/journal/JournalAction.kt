package com.bksd.fluenty.screens.journal

import com.bksd.fluenty.screens.home.model.TrackSizeInfo

sealed interface JournalAction {
    data class OnTrackSizeAvailable(val trackSizeInfo: TrackSizeInfo): JournalAction
    data class OnPlayJournalClick(val journalId: Int): JournalAction
    data object OnPauseAudioClick : JournalAction
}