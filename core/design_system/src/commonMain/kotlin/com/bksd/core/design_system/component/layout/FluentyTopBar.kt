package com.bksd.core.design_system.component.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.component.divider.FluentyDivider
import com.bksd.core.design_system.theme.FluentyTheme

sealed class AppBarStyle {
    data object Root : AppBarStyle()
    data object Child : AppBarStyle()
}

@Composable
fun FluentyTopBar(
    title: String? = null,
    titleContent: (@Composable () -> Unit)? = null,
    style: AppBarStyle= AppBarStyle.Root,
    modifier: Modifier = Modifier,
    navigationIcon: (@Composable () -> Unit)? = {},
    actions: (@Composable RowScope.() -> Unit)? = {},
    showDivider: Boolean = true,

    ) {
    val titleTextAlign = when (style) {
        AppBarStyle.Root -> TextAlign.Start
        AppBarStyle.Child -> TextAlign.Center
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
    ) {
        Column {
            Row(
                modifier = Modifier
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                when (style) {
                    AppBarStyle.Root -> Unit // no nav icon
                    AppBarStyle.Child -> navigationIcon?.invoke()
                }
                if (title != null) {
                    Text(
                        text = title,
                        style = when (style) {
                            AppBarStyle.Root -> MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold
                            )

                            AppBarStyle.Child -> MaterialTheme.typography.titleMedium
                        },
                        textAlign = titleTextAlign,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                    )
                } else {
                    titleContent?.invoke()
                }

                actions?.let {
                    Row(
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically,
                        content = it
                    )
                }
            }
            if(showDivider) FluentyDivider()
        }
    }
}


@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        FluentyTopBar(
            title = "News List",
            style = AppBarStyle.Child
        )
    }
}

@Preview
@Composable
private fun PreviewWithBack() {
    FluentyTheme {
        FluentyTopBar(
            title = "News List",
            style = AppBarStyle.Child
        )
    }
}