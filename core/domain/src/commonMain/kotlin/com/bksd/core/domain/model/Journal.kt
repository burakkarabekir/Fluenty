package com.bksd.core.domain.model

data class Journal(
    val id: Long,
    val title: String,
    val mood: Mood,
    val recordedAt: Long,
    val note: String?,
    val audioFilePath: String,
    val audioDurationMillis: Long,
    val audioAmplitudes: List<Float>
)