package com.bksd.fluenty.di

import com.bksd.core.domain.logging.AppLogger
import com.bksd.fluenty.navigation.NavigationState
import com.bksd.fluenty.navigation.Navigator
import org.koin.dsl.module

/**
 * Koin module for navigation-related dependencies.
 * Provides Navigator and NavigationState as scoped instances per navigation lifecycle.
 */
val navigationModule = module {

    /**
     * Provides Navigator instance with injected AppLogger.
     * Factory scope ensures a new instance is created each time it's requested.
     */
    factory { (navigationState: NavigationState) ->
        Navigator(
            state = navigationState,
            logger = get<AppLogger>()
        )
    }
}

