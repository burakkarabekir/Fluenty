package com.bksd.journal.data.database.di

import com.bksd.core.data.storage.InternalRecordingStorage
import com.bksd.core.domain.storage.RecordingStorage
import com.bksd.journal.data.database.DatabaseFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platformJournalDataModule = module {
    single { DatabaseFactory(androidContext()) }
    single<RecordingStorage> { InternalRecordingStorage(androidContext()) }
}
