package com.bksd.core.database.di

import com.bksd.core.database.DatabaseFactory
import org.koin.dsl.module

actual val platformDatabaseModule = module {
    single { DatabaseFactory() }
}