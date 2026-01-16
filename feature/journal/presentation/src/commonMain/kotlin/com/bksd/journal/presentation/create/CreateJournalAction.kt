package com.bksd.journal.presentation.create

import com.bksd.journal.domain.model.TrackSizeInfo
import com.bksd.journal.presentation.model.MoodUi

sealed interface CreateJournalAction {
    data object OnNavigateBackClick : CreateJournalAction
    data class OnTitleTextChange(val text: String) : CreateJournalAction
    data class OnAddTopicTextChange(val text: String) : CreateJournalAction
    data class OnNoteTextChange(val text: String) : CreateJournalAction
    data object OnSelectMoodClick : CreateJournalAction
    data object OnDismissMoodSelector : CreateJournalAction
    data class OnMoodClick(val moodUi: MoodUi) : CreateJournalAction
    data object OnConfirmMood : CreateJournalAction
    data class OnTopicClick(val topic: String) : CreateJournalAction
    data object OnDismissTopicSuggestions : CreateJournalAction
    data object OnCancelClick : CreateJournalAction
    data object OnSaveClick : CreateJournalAction
    data object OnPlayAudioClick : CreateJournalAction
    data object OnPauseAudioClick : CreateJournalAction
    data class OnTrackSizeAvailable(val trackSizeInfo: TrackSizeInfo) : CreateJournalAction
    data class OnRemoveTopicClick(val topic: String) : CreateJournalAction
    data object OnGoBack : CreateJournalAction
    data object OnDismissConfirmLeaveDialog : CreateJournalAction
}