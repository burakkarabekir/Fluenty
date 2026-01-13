package com.bksd.fluenty.di

import com.bksd.core.data.di.coreDataModule
import com.bksd.fluenty.screens.home.di.homeUiModule
import com.bksd.journal.data.database.di.journalDataModule
import com.bksd.journal.domain.di.journalDomainModule
import com.bksd.journal.presentation.create.di.createJournalPresentationModule
import com.bksd.journal.presentation.list.di.journalListPresentationModule
import com.bksd.speaking.domain.di.speakingDomainModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            appModule,
            homeUiModule,
            coreDataModule,
            navigationModule,
            speakingDomainModule,
            journalDomainModule,
            journalDataModule,
            journalListPresentationModule,
            createJournalPresentationModule
        )
    }
}