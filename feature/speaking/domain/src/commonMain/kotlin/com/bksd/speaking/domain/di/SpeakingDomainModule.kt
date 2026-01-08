package com.bksd.speaking.domain.di

import org.koin.core.module.Module
import org.koin.dsl.module

expect val speakingDomainPlatformModule: Module

val speakingDomainModule = module {
    includes(speakingDomainPlatformModule)
}




