package com.bksd.fluenty.screens.journal

import com.bksd.core.presentation.util.UiText
import com.bksd.fluenty.screens.home.model.MoodUi
import com.bksd.fluenty.screens.journal.component.timeline.model.JournalDaySection
import com.bksd.fluenty.screens.journal.model.JournalItemUi
import com.bksd.speaking.domain.RecordingState
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.all_topics
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlin.time.Clock
import kotlin.time.Duration
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
data class JournalState(
    val journals: Map<UiText, ImmutableList<JournalItemUi>> = sampleJournals,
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

    companion object {
        val sampleJournals: Map<UiText, ImmutableList<JournalItemUi>>
            get() {
                val now = Clock.System.now()
                return mapOf(
                    UiText.Dynamic("Today") to persistentListOf(
                        JournalItemUi(
                            id = 1,
                            title = "Morning reflection",
                            mood = MoodUi.EXCITED,
                            recordedAt = now - 2.hours,
                            note = "Felt great starting the day with meditation",
                            topics = listOf("Meditation", "Morning Routine"),
                            amplitudes = listOf(0.2f, 0.4f, 0.6f, 0.8f, 0.5f, 0.3f),
                            playbackTotalDuration = 45.seconds,
                            audioFilePath = "/audio/morning_reflection.m4a"
                        ),
                        JournalItemUi(
                            id = 2,
                            title = "Work thoughts",
                            mood = MoodUi.NEUTRAL,
                            recordedAt = now - 5.hours,
                            note = "Productive meeting with the team",
                            topics = listOf("Work", "Productivity"),
                            amplitudes = listOf(0.3f, 0.5f, 0.7f, 0.4f, 0.6f, 0.2f),
                            playbackTotalDuration = 1.minutes + 30.seconds,
                            audioFilePath = "/audio/work_thoughts.m4a"
                        )
                    ),
                    UiText.Dynamic("Yesterday") to persistentListOf(
                        JournalItemUi(
                            id = 3,
                            title = "Evening walk",
                            mood = MoodUi.PEACEFUL,
                            recordedAt = now - 20.hours,
                            note = "Beautiful sunset at the park",
                            topics = listOf("Nature", "Exercise"),
                            amplitudes = listOf(0.1f, 0.3f, 0.5f, 0.4f, 0.2f),
                            playbackTotalDuration = 2.minutes,
                            audioFilePath = "/audio/evening_walk.m4a"
                        ),
                        JournalItemUi(
                            id = 34,
                            title = "Weekend plans",
                            mood = MoodUi.EXCITED,
                            recordedAt = now - 48.hours,
                            note = "Planning a trip with friends",
                            topics = listOf("Travel", "Friends"),
                            amplitudes = listOf(0.4f, 0.6f, 0.8f, 0.9f, 0.7f, 0.5f),
                            playbackTotalDuration = 55.seconds,
                            audioFilePath = "/audio/weekend_plans.m4a"
                        ),
                            JournalItemUi(
                                id = 333,
                                title = "Weekend plans",
                                mood = MoodUi.EXCITED,
                                recordedAt = now - 48.hours,
                                note = "Planning a trip with friends",
                                topics = listOf("Travel", "Friends"),
                                amplitudes = listOf(0.4f, 0.6f, 0.8f, 0.9f, 0.7f, 0.5f),
                                playbackTotalDuration = 55.seconds,
                                audioFilePath = "/audio/weekend_plans.m4a"
                            )
                    ),
                    UiText.Dynamic("January 8") to persistentListOf(
                        JournalItemUi(
                            id = 4,
                            title = "Weekend plans",
                            mood = MoodUi.EXCITED,
                            recordedAt = now - 48.hours,
                            note = "Planning a trip with friends",
                            topics = listOf("Travel", "Friends"),
                            amplitudes = listOf(0.4f, 0.6f, 0.8f, 0.9f, 0.7f, 0.5f),
                            playbackTotalDuration = 55.seconds,
                            audioFilePath = "/audio/weekend_plans.m4a"
                        ),
                        JournalItemUi(
                            id = 222,
                            title = "Weekend plans",
                            mood = MoodUi.EXCITED,
                            recordedAt = now - 48.hours,
                            note = "Planning a trip with friends",
                            topics = listOf("Travel", "Friends"),
                            amplitudes = listOf(0.4f, 0.6f, 0.8f, 0.9f, 0.7f, 0.5f),
                            playbackTotalDuration = 55.seconds,
                            audioFilePath = "/audio/weekend_plans.m4a"
                        )
                    ),
                )
            }
    }
}