package com.bksd.journal.presentation.create

import com.bksd.core.presentation.model.PlaybackState
import com.bksd.journal.presentation.model.MoodUi
import kotlin.time.Duration

data class CreateJournalState(
    val titleText: String = "",
    val addTopicText: String = "",
    val topics: List<String> = listOf(),
    val noteText: String = "",
    val showMoodSelector: Boolean = true,
    val selectedMood: MoodUi = MoodUi.NEUTRAL,
    val showTopicSuggestions: Boolean = false,
    val mood: MoodUi? = MoodUi.PEACEFUL, // todo: null by default
    val showCreateTopicOption: Boolean = true,
    val canSaveJournal: Boolean = false,
    val playbackAmplitudes: List<Float> = emptyList(),
    val playbackTotalDuration: Duration = Duration.ZERO,
    val playbackState: PlaybackState = PlaybackState.STOPPED,
    val durationPlayed: Duration = Duration.ZERO,
    val showConfirmLeaveDialog: Boolean = false
) {
    val durationPlayedRatio = (durationPlayed / playbackTotalDuration).toFloat()
}