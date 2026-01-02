package com.bksd.core.design_system.component.divider

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bksd.core.design_system.theme.FluentyTheme
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun FluentyDivider(
    modifier: Modifier = Modifier,
) {
    HorizontalDivider(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.outline
    )
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        FluentyDivider()
    }
}

@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        FluentyDivider()
    }
}