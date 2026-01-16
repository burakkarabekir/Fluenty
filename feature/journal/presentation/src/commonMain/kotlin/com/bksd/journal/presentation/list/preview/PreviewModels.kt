@file:OptIn(ExperimentalTime::class)

package com.bksd.journal.presentation.list.preview

import com.bksd.journal.presentation.list.model.JournalItemUi
import com.bksd.journal.presentation.list.model.RecordingUi
import com.bksd.journal.presentation.model.MoodUi
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Duration.Companion.seconds
import kotlin.time.ExperimentalTime

data object PreviewModels {

    val journalItemUi = JournalItemUi(
        id = 0,
        title = "My audio memo",
        moodUi = MoodUi.STRESSED,
        recordedAt = Clock.System.now(),
        note = (1..50).joinToString(" ") { "Hello" },
        recordingUi = RecordingUi(
            durationMillis = 240,
            amplitudes = (1..30).map { Random.nextFloat() }.toImmutableList(),
            filePath = ""
        ),
        hashtags = persistentListOf(), // TODO: Add topics when available in domain model
        topic = "Daily Journal", // TODO: Add topic
        playbackTotalDuration = 250.seconds,
        playbackCurrentDuration = 120.seconds,
    )
}