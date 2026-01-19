package com.bksd.fluenty.navigation.route

import androidx.navigation3.runtime.NavKey
import com.bksd.core.domain.model.RecordingDetails
import kotlinx.serialization.Serializable

/**
 * Defines all navigation routes in the application.
 * Routes are organized hierarchically for better structure.
 */
@Serializable
sealed interface Route : NavKey {

    /** Authentication flow routes (not yet implemented) */
    @Serializable
    data object Auth : Route {
        @Serializable
        data object Login : Route

        @Serializable
        data object Register : Route
    }

    /** Main app routes accessible after authentication */
    @Serializable
    data object Main : Route {
        @Serializable
        data object Home : Route

        @Serializable
        data object Journal : Route

        @Serializable
        data object Favorites : Route
    }

    @Serializable
    data class CreateJournal(val recordingDetails: RecordingDetails) : Route

    fun NavKey.shouldShowBottomBar(): Boolean =
        when (this) {
            Main.Home,
            Main.Journal-> true
            else -> false
        }
}