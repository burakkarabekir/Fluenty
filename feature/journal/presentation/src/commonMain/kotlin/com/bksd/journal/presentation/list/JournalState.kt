package com.bksd.journal.presentation.list

import com.bksd.core.presentation.util.UiText
import com.bksd.journal.presentation.list.component.timeline.model.JournalDaySection
import com.bksd.journal.presentation.list.model.JournalItemUi
import com.bksd.speaking.domain.RecordingState
import fluenty.feature.journal.presentation.generated.resources.Res
import fluenty.feature.journal.presentation.generated.resources.all_topics
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlin.time.Duration
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
data class JournalState(
    val journals: Map<UiText, ImmutableList<JournalItemUi>> = emptyMap(),
    val recordingElapsedDuration: Duration = Duration.ZERO,
    val hasEchosRecorded: Boolean = false,
    val hasActiveTopicFilters: Boolean = false,
    val hasActiveMoodFilters: Boolean = false,
    val isLoadingData: Boolean = true,
    val recordingState: RecordingState = RecordingState.Idle,
    /* val moods: List<Selectable<MoodUi>> = emptyList(),
     val topics: List<Selectable<String>> = emptyList(),
     val moodChipContent: MoodChipContent = MoodChipContent(),
     val selectedEchoFilterChip: EchoFilterChip? = null,*/
    val topicChipTitle: UiText = UiText.Resource(Res.string.all_topics)
) {
    val journalDaySections = journals
        .toList()
        .map { (dateHeader, journals) ->
            JournalDaySection(dateHeader, journals)
        }
        .toImmutableList()

    val formattedRecordDuration: String
        get() {
            val minutes = (recordingElapsedDuration.inWholeMinutes % 60).toInt()
            val seconds = (recordingElapsedDuration.inWholeSeconds % 60).toInt()
            val centiseconds = ((recordingElapsedDuration.inWholeMilliseconds % 1000) / 10).toInt()

            return "${minutes.toString().padStart(2, '0')}:" +
                    "${seconds.toString().padStart(2, '0')}:" +
                    centiseconds.toString().padStart(2, '0')
        }
}