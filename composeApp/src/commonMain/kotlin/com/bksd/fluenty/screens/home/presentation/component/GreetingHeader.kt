package com.bksd.fluenty.screens.home.presentation.component

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.bksd.core.design_system.theme.FluentyTheme
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.home_greeting
import org.jetbrains.compose.resources.stringResource

@Composable
fun GreetingHeader(
    username: String,
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface),
        text = buildAnnotatedString {
            withStyle(
                style = SpanStyle(
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            ) {
                append(stringResource(Res.string.home_greeting))
            }
            withStyle(
                style = SpanStyle(
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            ) {
                append(username)
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun GreetingHeaderPreview() {
    FluentyTheme {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.GreetingHeader(
            username = "Burak",
        )
    }
}
@Preview(showBackground = true)
@Composable
private fun GreetingHeaderDarkPreview() {
    FluentyTheme(darkTheme = true) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.GreetingHeader(
            username = "Burak",
        )
    }
}