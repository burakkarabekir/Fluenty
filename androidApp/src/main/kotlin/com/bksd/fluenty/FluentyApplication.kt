package com.bksd.fluenty

import android.app.Application
import com.bksd.fluenty.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class FluentyApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@FluentyApplication)
            androidLogger()
        }
    }
}