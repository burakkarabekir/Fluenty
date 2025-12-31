package com.bksd.fluenty

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.fluenty.navigation.NavigationRoot

@Composable
@Preview
fun App(
    // isDarkTheme: Boolean = isSystemInDarkTheme(),
) {
    FluentyTheme(
        // darkTheme = isDarkTheme
    ) {
        NavigationRoot()
    }
}