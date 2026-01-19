package com.bksd.journal.domain.model

import kotlin.time.Clock
import kotlin.time.Instant

data class Journal(
    val id: Int? = null,
    val title: String,
    val mood: Mood,
    val recordedAt: Instant = Clock.System.now(),
    val note: String?,
    val audioFilePath: String,
    val audioDurationMillis: Long,
    val audioAmplitudes: List<Float>,
    val hashtags: List<String>? = null
)