package com.bksd.core.data.di

import com.bksd.core.data.logging.KermitLogger
import com.bksd.core.domain.logging.AppLogger
import org.koin.dsl.module

val coreDataModule = module {
    single<AppLogger> { KermitLogger }
}