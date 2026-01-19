package com.bksd.fluenty.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.bksd.fluenty.navigation.route.Route
import com.bksd.fluenty.navigation.route.Route.Auth.Login.shouldShowBottomBar
import com.bksd.fluenty.screens.home.HomeRoot
import com.bksd.journal.presentation.create.CreateJournalRoot
import com.bksd.journal.presentation.list.JournalRoot
import kotlinx.collections.immutable.toImmutableSet
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier,
) {
    val navigationState = rememberNavigationState(
        startRoute = Route.Main.Home,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys.toImmutableSet()
    )

    val navigator = koinInject<Navigator> { parametersOf(navigationState) }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            AnimatedVisibility(
                visible = navigationState.currentRoute.shouldShowBottomBar(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                AppNavigationBar(
                    selectedKey = navigationState.topLevelRoute,
                    onSelectKey = {
                        navigator.navigate(it)
                    }
                )
            }
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            onBack = navigator::goBack,
            transitionSpec = {
                slideInHorizontally { it } + fadeIn() togetherWith
                        slideOutHorizontally { -it } + fadeOut()
            },
            popTransitionSpec = {
                slideInHorizontally { -it } + fadeIn() togetherWith
                        slideOutHorizontally { it } + fadeOut()
            },
            predictivePopTransitionSpec = {
                slideInHorizontally { -it } + fadeIn() togetherWith
                        slideOutHorizontally { it } + fadeOut()
            },
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Route.Main.Home> {
                        HomeRoot(
                            navigateToCreateJournal = { recordingDetails ->
                                navigator.navigate(
                                    Route.CreateJournal(recordingDetails)
                                )
                            }
                        )
                    }

                    entry<Route.Main.Journal> {
                        JournalRoot()
                    }

                    entry<Route.Main.Favorites> {
                        FavoriteScreen()
                    }
                    entry<Route.CreateJournal> { backStackEntry ->
                        CreateJournalRoot(
                            tempFilePath = backStackEntry.recordingDetails.filePath.orEmpty(),
                            amplitudes = backStackEntry.recordingDetails.amplitudes,
                            duration = backStackEntry.recordingDetails.duration,
                            onConfirmLeave = { navigator.goBack() }
                        )
                    }
                }
            )
        )
    }
}