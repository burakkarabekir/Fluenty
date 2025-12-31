package com.bksd.fluenty.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import com.bksd.fluenty.navigation.route.Route

data class BottomNavItem(
    val icon: ImageVector,
    val title: String,
)

val TOP_LEVEL_DESTINATIONS: Map<NavKey, BottomNavItem> = mapOf(
    Route.Main.Home to BottomNavItem(
        icon = Icons.Outlined.Home,
        title = "Home"
    ),
    Route.Main.Journal to BottomNavItem(
        icon = Icons.Outlined.Book,
        title = "Journal"
    ),
    Route.Main.Favorites to BottomNavItem(
        icon = Icons.Outlined.Favorite,
        title = "Favorites"
    ),
)