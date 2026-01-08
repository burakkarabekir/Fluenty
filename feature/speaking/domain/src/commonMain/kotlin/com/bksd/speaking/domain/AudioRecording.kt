package com.bksd.speaking.domain

import kotlin.time.Duration

data class AudioRecording(
    val filePath: String,
    val duration: Duration
)