@file:OptIn(ExperimentalTime::class)

package com.bksd.journal.presentation.list.model

import androidx.compose.runtime.Immutable
import com.bksd.journal.presentation.list.util.toReadableTime
import com.bksd.journal.presentation.model.MoodUi
import kotlinx.collections.immutable.ImmutableList
import kotlin.time.Duration
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@Immutable
data class JournalItemUi(
    val id: Int,
    val title: String,
    val moodUi: MoodUi,
    val feedback: String= "",
    val recordedAt: Instant,
    val recordingUi: RecordingUi,
    val topic: String,
    val note: String?,
    val hashtags: ImmutableList<String>?,
    val playbackTotalDuration: Duration,
    val playbackCurrentDuration: Duration = Duration.ZERO,
) {
    val formattedRecordedAt = recordedAt.toReadableTime()
    val playbackRatio = (playbackCurrentDuration / playbackTotalDuration).toFloat()
}
