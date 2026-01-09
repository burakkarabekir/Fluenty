package com.bksd.fluenty.di

import com.bksd.core.data.di.coreDataModule
import com.bksd.fluenty.screens.home.di.homeModule
import com.bksd.speaking.domain.di.speakingDomainModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            appModule,
            coreDataModule,
            navigationModule,
            _root_ide_package_.com.bksd.fluenty.screens.home.di.homeModule,
            speakingDomainModule
        )
    }
}