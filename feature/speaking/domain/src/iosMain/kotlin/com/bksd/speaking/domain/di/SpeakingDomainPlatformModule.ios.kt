package com.bksd.speaking.domain.di

import com.bksd.speaking.domain.AudioRecorder
import com.bksd.speaking.domain.IosAudioRecorder
import org.koin.core.module.Module
import org.koin.dsl.module

actual val speakingDomainPlatformModule: Module = module {
    single<AudioRecorder> { IosAudioRecorder() }
}



