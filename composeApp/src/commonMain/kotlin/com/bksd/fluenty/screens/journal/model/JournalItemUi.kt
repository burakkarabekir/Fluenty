@file:OptIn(ExperimentalTime::class)

package com.bksd.fluenty.screens.journal.model

import androidx.compose.runtime.Immutable
import com.bksd.fluenty.screens.home.component.PlaybackState
import com.bksd.fluenty.screens.home.model.MoodUi
import com.bksd.fluenty.screens.journal.util.toReadableTime
import kotlin.time.Duration
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Immutable
data class JournalItemUi(
    val id: Int,
    val title: String,
    val mood: MoodUi,
    val recordedAt: Instant,
    val note: String?,
    val topics: List<String>,
    val amplitudes: List<Float>,
    val playbackTotalDuration: Duration,
    val audioFilePath: String,
    val playbackCurrentDuration: Duration = Duration.ZERO,
    val playbackState: PlaybackState = PlaybackState.STOPPED
) {
    val formattedRecordedAt = recordedAt.toReadableTime()
    val playbackRatio = (playbackCurrentDuration / playbackTotalDuration).toFloat()
}
