package com.bksd.speaking.domain.di

import android.content.Context
import com.bksd.speaking.domain.AndroidAudioRecorder
import com.bksd.speaking.domain.AudioRecorder
import org.koin.core.module.Module
import org.koin.dsl.module
import java.io.File

actual val speakingDomainPlatformModule: Module = module {
    single<AudioRecorder> {
        val context: Context = get()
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



