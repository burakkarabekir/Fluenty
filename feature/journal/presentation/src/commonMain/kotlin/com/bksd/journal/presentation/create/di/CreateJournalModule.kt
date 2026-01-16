package com.bksd.journal.presentation.create.di

import com.bksd.journal.presentation.create.CreateJournalViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val createJournalPresentationModule = module {
    viewModelOf(::CreateJournalViewModel)
}