package com.bksd.speaking.domain

import android.content.Context
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import java.io.File

internal actual fun createAudioRecorder(): AudioRecorder {
    return object : KoinComponent {
        val context: Context by inject()
    }.run {
        val dir = File(
            context.filesDir,
            "recordings"
        ).apply { mkdirs() }
        AndroidAudioRecorder(
            outputDir = dir,
            context = context
        )
    }
}

