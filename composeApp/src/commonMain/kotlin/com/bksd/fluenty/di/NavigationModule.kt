package com.bksd.fluenty.di

import com.bksd.fluenty.navigation.NavigationState
import com.bksd.fluenty.navigation.Navigator
import org.koin.dsl.module

val navigationModule = module {
    factory { (navigationState: NavigationState) ->
        Navigator(
            state = navigationState,
           //  logger = get<AppLogger>()
        )
    }
}

