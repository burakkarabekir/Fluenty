package com.bksd.fluenty.navigation

import androidx.navigation3.runtime.NavKey
import com.bksd.core.domain.logging.AppLogger
import com.bksd.fluenty.navigation.route.Route

/**
 * Navigator handles all navigation actions in the app.
 * Provides type-safe navigation methods and graceful error handling.
 */
class Navigator(
    val state: NavigationState,
    private val logger: AppLogger,
) {

    /**
     * Generic navigate function with type safety.
     * Validates that the route is a valid NavKey at compile time.
     */
    fun <T : NavKey> navigate(route: T) {
        if (route in state.backStacks.keys) {
            state.topLevelRoute = route
            logger.debug ("Navigated to top-level route: $route" )
        } else {
            val currentStack = state.backStacks[state.topLevelRoute]
            if (currentStack != null) {
                currentStack.add(route)
                logger.debug ( "Added route $route to stack of ${state.topLevelRoute}" )
            } else {
                logger.debug ("Failed to navigate: back stack for ${state.topLevelRoute} is null" )
            }
        }
    }

    /**
     * Navigate to a specific Main route.
     * Provides compile-time safety for Main section routes.
     */
    fun navigateToMain(mainRoute: Route.Main) {
        navigate(mainRoute)
    }

    /**
     * Navigate to Home screen.
     */
    fun navigateToHome() {
        navigate(Route.Main.Home)
    }

    /**
     * Navigate to Journal screen.
     */
    fun navigateToJournal() {
        navigate(Route.Main.Journal)
    }

    /**
     * Navigate to Favorites screen.
     */
    fun navigateToFavorites() {
        navigate(Route.Main.Favorites)
    }

    /**
     * Navigate to a specific Auth route.
     * Provides compile-time safety for Auth section routes.
     */
    fun navigateToAuth(authRoute: Route.Auth) {
        navigate(authRoute)
    }

    /**
     * Navigate to Login screen.
     */
    fun navigateToLogin() {
        navigate(Route.Auth.Login)
    }

    /**
     * Navigate to Register screen.
     */
    fun navigateToRegister() {
        navigate(Route.Auth.Register)
    }

    /**
     * Handles back navigation with graceful error handling.
     * Falls back to start route if navigation stack is corrupted or empty.
     */
    fun goBack() {
        val currentStack = state.backStacks[state.topLevelRoute]

        if (currentStack == null) {
            logger.debug ("Back stack for ${state.topLevelRoute} doesn't exist. Falling back to start route." )
            state.topLevelRoute = state.startRoute
            return
        }

        if (currentStack.isEmpty()) {
            logger.debug ("Back stack is empty. Staying at current route: ${state.topLevelRoute}" )
            return
        }

        val currentRoute = currentStack.last()

        if (currentRoute == state.topLevelRoute) {
            logger.debug ( "At top-level route. Navigating to start route: ${state.startRoute}" )
            state.topLevelRoute = state.startRoute
        } else {
            val removed = currentStack.removeLastOrNull()
            logger.debug ( "Removed route from stack: $removed" )
        }
    }

    /**
     * Navigate back to the start route.
     * Useful for resetting navigation state.
     */
    fun navigateToStart() {
        logger.debug ( "Navigating to start route: ${state.startRoute}" )
        state.topLevelRoute = state.startRoute
    }

    /**
     * Check if back navigation is possible.
     * Returns false if we're at the top-level route or stack is empty.
     */
    fun canGoBack(): Boolean {
        val currentStack = state.backStacks[state.topLevelRoute] ?: return false
        val currentRoute = currentStack.lastOrNull() ?: return false
        return currentRoute != state.topLevelRoute
    }
}