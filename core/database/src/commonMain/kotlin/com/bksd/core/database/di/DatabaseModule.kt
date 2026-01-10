package com.bksd.core.database.di

import com.bksd.core.database.DatabaseFactory
import com.bksd.core.database.JournalDatabase
import com.bksd.core.database.createDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformDatabaseModule: Module

val databaseModule: Module = module {
    includes(platformDatabaseModule)
    single<JournalDatabase> { get<DatabaseFactory>().createDatabase() }
    single { get<JournalDatabase>().journalDao() }
}
