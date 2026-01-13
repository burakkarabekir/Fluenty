package com.bksd.fluenty.screens.home.di

import com.bksd.fluenty.screens.home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val homeUiModule = module {
    viewModelOf(::HomeViewModel)
}
