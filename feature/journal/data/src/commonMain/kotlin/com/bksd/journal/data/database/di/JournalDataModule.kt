package com.bksd.journal.data.database.di

import com.bksd.journal.data.database.DatabaseFactory
import com.bksd.journal.data.database.JournalDatabase
import com.bksd.journal.data.database.createDatabase
import com.bksd.journal.data.database.datasource.JournalLocalDataSource
import com.bksd.journal.data.database.datasource.JournalLocalDataSourceImpl
import com.bksd.journal.data.repository.OfflineFirstJournalRepository
import com.bksd.journal.domain.repository.JournalRepository
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformJournalDataModule: Module

val journalDataModule: Module = module {
    includes(platformJournalDataModule)
    single<JournalDatabase> { get<DatabaseFactory>().createDatabase() }
    single { get<JournalDatabase>().journalDao() }
    single<JournalLocalDataSource> { JournalLocalDataSourceImpl(get()) }
    single<JournalRepository> { OfflineFirstJournalRepository(get()) }

}
