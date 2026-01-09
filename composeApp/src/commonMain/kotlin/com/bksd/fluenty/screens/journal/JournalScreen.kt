package com.bksd.fluenty.screens.journal

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.bksd.core.design_system.theme.FluentyTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bksd.core.design_system.component.layout.FluentyScaffold
import com.bksd.core.design_system.component.layout.FluentySurface
import com.bksd.core.design_system.component.layout.FluentyTopBar
import com.bksd.fluenty.screens.journal.component.timeline.JournalList
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.journal
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun JournalRoot() {
    val viewModel: JournalViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    JournalScreen(
        state = state,
        onAction = viewModel::onAction,
        snackbarHostState = snackbarHostState
    )
}

@Composable
private fun JournalScreen(
    state: JournalState,
    onAction: (JournalAction) -> Unit,
    snackbarHostState: SnackbarHostState,
) {
    FluentyScaffold(
        snackbarHostState = snackbarHostState
    ) {
        FluentySurface(
            header = {
                FluentyTopBar(
                    title = stringResource(Res.string.journal),

                )
            }
        ) {
            JournalList(
                sections = state.journalDaySections,
                onPlayClick = {
                    onAction(JournalAction.OnPlayJournalClick(it))
                },
                onPauseClick = {
                    onAction(JournalAction.OnPauseAudioClick)
                },
                onTrackSizeAvailable = { trackSize ->
                    onAction(JournalAction.OnTrackSizeAvailable(trackSize))
                }
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        JournalScreen(
            state = JournalState(),
            onAction = {},
            snackbarHostState = remember { SnackbarHostState() }
        )
    }
}