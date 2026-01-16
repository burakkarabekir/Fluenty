package com.bksd.journal.presentation.list.di

import com.bksd.journal.presentation.list.JournalViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val journalListPresentationModule = module {
    viewModelOf(::JournalViewModel)
}
