package com.bksd.fluenty.screens.journal.di

import com.bksd.fluenty.screens.journal.JournalViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val journalModule = module {
    viewModelOf(::JournalViewModel)
}
