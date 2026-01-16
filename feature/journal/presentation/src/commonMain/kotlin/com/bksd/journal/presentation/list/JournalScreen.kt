package com.bksd.journal.presentation.list

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bksd.core.design_system.component.layout.FluentyScaffold
import com.bksd.core.design_system.component.layout.FluentySurface
import com.bksd.core.design_system.component.layout.FluentyTopBar
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.journal.presentation.list.component.timeline.JournalList
import fluenty.feature.journal.presentation.generated.resources.Res
import fluenty.feature.journal.presentation.generated.resources.journal
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun JournalRoot() {
    val viewModel: JournalViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val journalListState = rememberLazyListState()

    JournalScreen(
        state = state,
        onAction = viewModel::onAction,
        snackbarHostState = snackbarHostState,
        journalListState = journalListState
    )
}

@Composable
private fun JournalScreen(
    state: JournalState,
    onAction: (JournalAction) -> Unit,
    snackbarHostState: SnackbarHostState,
    journalListState: LazyListState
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
                modifier = Modifier
                    .fillMaxSize(),
                listState = journalListState,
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
            snackbarHostState = remember { SnackbarHostState() },
            journalListState = rememberLazyListState()
        )
    }
}