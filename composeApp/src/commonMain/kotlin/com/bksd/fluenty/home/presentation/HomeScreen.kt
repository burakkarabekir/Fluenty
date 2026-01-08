package com.bksd.fluenty.home.presentation

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bksd.core.design_system.component.layout.FluentyScaffold
import com.bksd.core.design_system.component.layout.FluentySurface
import com.bksd.core.design_system.component.layout.FluentyTopBar
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.presentation.util.ObserveAsEvents
import com.bksd.fluenty.home.presentation.component.DailyTopicCard
import com.bksd.fluenty.home.presentation.component.GreetingHeader
import com.bksd.fluenty.home.presentation.component.recording.RecordingSection
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.seconds

@Composable
fun HomeRoot() {
    val viewModel: HomeViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is HomeEvent.ShowError -> scope.launch {
                snackbarHostState.showSnackbar(event.message)
            }

            is HomeEvent.NavigateToDailyTopic -> Unit

            is HomeEvent.RecordingCompleted -> scope.launch {
                snackbarHostState.showSnackbar("Recording saved!")
            }
        }
    }

    HomeScreen(
        state = state,
        onAction = viewModel::onAction,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun HomeScreen(
    state: HomeState,
    onAction: (HomeAction) -> Unit,
    snackbarHostState: SnackbarHostState,
) {
    FluentyScaffold(
        snackbarHostState = snackbarHostState
    ) {
        FluentySurface(
            header = {
                FluentyTopBar(
                    showDivider = false,
                    titleContent = {
                        GreetingHeader(
                            username = "Burak"
                        )
                    }
                )
            }
        ) {
            state.dailyTopic?.let { topic ->
                DailyTopicCard(
                    topic = topic,
                    onClick = { onAction(HomeAction.OnDailyTopicClick(topic)) }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Recording Section
            RecordingSection(
                recordingState = state.recordingState,
                duration = state.recordingDurationSeconds.seconds,
                amplitudes = state.audioWaveformData.toImmutableList(),
                onRecordClick = {
                    when (state.recordingState) {
                        is RecordingState.Idle -> onAction(HomeAction.OnStartRecording)
                        is RecordingState.Recording -> onAction(HomeAction.OnStopRecording)
                        else -> Unit
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

        }
    }
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme(darkTheme = true) {
        HomeScreen(
            state = HomeState(),
            onAction = {},
            snackbarHostState = remember { SnackbarHostState() }
        )
    }
}