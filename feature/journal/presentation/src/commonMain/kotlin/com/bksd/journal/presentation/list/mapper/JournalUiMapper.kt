@file:OptIn(ExperimentalTime::class)

package com.bksd.journal.presentation.list.mapper

import com.bksd.core.presentation.util.UiText
import com.bksd.journal.domain.model.Journal
import com.bksd.journal.domain.model.Mood
import com.bksd.journal.presentation.list.model.JournalItemUi
import com.bksd.journal.presentation.list.model.RecordingUi
import com.bksd.journal.presentation.model.MoodUi
import fluenty.core.design_system.generated.resources.Res
import fluenty.core.design_system.generated.resources.today
import fluenty.core.design_system.generated.resources.yesterday
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.toLocalDateTime
import kotlin.collections.emptyList
import kotlin.time.Clock
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.ExperimentalTime

/**
 * Groups a list of journals by date and creates a map with UiText labels.
 * - "Today" for journals recorded today
 * - "Yesterday" for journals recorded yesterday
 * - "Month Day" (e.g., "January 8") for older journals
 */
fun List<Journal>.toGroupedJournalItemUi(): Map<UiText, ImmutableList<JournalItemUi>> {
    val timeZone = TimeZone.currentSystemDefault()
    val now = Clock.System.now()
    val today = now.toLocalDateTime(timeZone).date
    val yesterday = today.minus(DatePeriod(days = 1))

    return this
        .sortedByDescending { it.recordedAt }
        .groupBy { journal ->
            journal.recordedAt
                .toLocalDateTime(timeZone)
                .date
        }
        .entries
        .sortedByDescending { it.key }
        .associate { (date, journals) ->
            date.toDateLabel(today, yesterday) to journals
                .map { it.toJournalItemUi() }
                .toImmutableList()
        }
}

private fun LocalDate.toDateLabel(
    today: LocalDate,
    yesterday: LocalDate
): UiText = when (this) {
    today -> UiText.Resource(Res.string.today)
    yesterday -> UiText.Resource(Res.string.yesterday)
    else -> UiText.Dynamic(
        "${
            month.name.lowercase().replaceFirstChar { it.uppercase() }
        } $day"
    )
}

fun Journal.toJournalItemUi() = JournalItemUi(
    id = id ?: 0,
    title = title,
    moodUi = mood.toMoodUi(),
    recordedAt = recordedAt,
    note = note,
    recordingUi = RecordingUi(
        durationMillis = audioDurationMillis,
        amplitudes = audioAmplitudes.toImmutableList(),
        filePath = audioFilePath
    ),
    hashtags = hashtags?.toImmutableList(), // TODO: Add topics when available in domain model
    playbackTotalDuration = audioDurationMillis.milliseconds,
    topic = "Daily Journal" // TODO: Add topic
)

fun Mood.toMoodUi(): MoodUi = when (this) {
    Mood.EXCITED -> MoodUi.EXCITED
    Mood.PEACEFUL -> MoodUi.PEACEFUL
    Mood.NEUTRAL -> MoodUi.NEUTRAL
    Mood.SAD -> MoodUi.SAD
    Mood.STRESSED -> MoodUi.STRESSED
}

fun MoodUi.toMood(): Mood = when (this) {
    MoodUi.EXCITED -> Mood.EXCITED
    MoodUi.PEACEFUL -> Mood.PEACEFUL
    MoodUi.NEUTRAL -> Mood.NEUTRAL
    MoodUi.SAD -> Mood.SAD
    MoodUi.STRESSED -> Mood.STRESSED
}
