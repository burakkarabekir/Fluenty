package com.bksd.speaking.domain

import kotlin.time.Duration

data class AudioRecording(
    val filePath: String,
    val amplitudes: List<Float>,
    val duration: Duration
)