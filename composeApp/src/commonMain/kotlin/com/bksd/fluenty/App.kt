package com.bksd.fluenty

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.bksd.fluenty.navigation.NavigationRoot

@Composable
@Preview
fun App() {
    MaterialTheme {
        NavigationRoot()
    }
}