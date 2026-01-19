package com.bksd.journal.domain.di

import com.bksd.journal.domain.usecase.GetJournalsUseCase
import com.bksd.journal.domain.usecase.SaveJournalUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val journalDomainModule = module {
    factoryOf(::SaveJournalUseCase)
    factoryOf(::GetJournalsUseCase)
}