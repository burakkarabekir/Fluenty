package com.bksd.core.design_system.component.layout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.union
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bksd.core.design_system.theme.FluentyTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FluentyScaffold(
    snackbarHostState: SnackbarHostState? = null,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets.statusBars
            .union(WindowInsets.displayCutout)
            .union(WindowInsets.ime),
        snackbarHost = {
            snackbarHostState?.let {
                SnackbarHost(
                    hostState = it,
                    modifier = Modifier
                        .padding(bottom = 24.dp)
                )

            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            content()
        }
    }
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        FluentyScaffold(
            content = {
                Text(
                    text = "Fluenty Scaffold",
                    modifier = Modifier.padding(16.dp)
                )
            }
        )
    }
}

@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        FluentyScaffold(
            content = {
                Text(
                    text = "Fluenty Scaffold",
                    modifier = Modifier.padding(16.dp)
                )
            }
        )
    }
}