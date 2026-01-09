@file:OptIn(ExperimentalTime::class)

package com.bksd.fluenty.screens.journal.preview

import com.bksd.fluenty.screens.home.component.PlaybackState
import com.bksd.fluenty.screens.home.model.MoodUi
import com.bksd.fluenty.screens.journal.model.JournalItemUi
import kotlin.random.Random
import kotlin.time.Clock
import kotlin.time.Duration.Companion.seconds
import kotlin.time.ExperimentalTime

data object PreviewModels {

    val journalItemUi = JournalItemUi(
        id = 0,
        title = "My audio memo",
        mood = MoodUi.STRESSED,
        recordedAt = Clock.System.now(),
        note = (1..50).joinToString(" ") { "Hello" },
        topics = listOf("Love", "Work"),
        amplitudes = (1..30).map { Random.nextFloat() },
        playbackTotalDuration = 250.seconds,
        playbackCurrentDuration = 120.seconds,
        playbackState = PlaybackState.PAUSED,
        audioFilePath = ""
    )
}