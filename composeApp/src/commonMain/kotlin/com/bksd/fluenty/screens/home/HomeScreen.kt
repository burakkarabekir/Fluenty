package com.bksd.fluenty.screens.home

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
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
import com.bksd.core.domain.model.RecordingDetails
import com.bksd.core.presentation.permission.Permission
import com.bksd.core.presentation.permission.PermissionController
import com.bksd.core.presentation.permission.PermissionState
import com.bksd.core.presentation.permission.rememberPermissionController
import com.bksd.core.presentation.util.ObserveAsEvents
import com.bksd.core.presentation.util.UiText
import com.bksd.fluenty.screens.home.component.DailyTopicCard
import com.bksd.fluenty.screens.home.component.GreetingHeader
import com.bksd.speaking.presentation.component.SpeakingCard
import com.bksd.speaking.presentation.component.model.RecordingUiState
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.microphone_permission_denied
import fluenty.composeapp.generated.resources.permission_open_settings
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.seconds

@Composable
fun HomeRoot(
    navigateToCreateJournal: (RecordingDetails) -> Unit
) {
    val viewModel: HomeViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val permissionController = rememberPermissionController()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is HomeEvent.ShowError -> scope.launch {
                snackbarHostState.showSnackbar(event.message)
            }

            is HomeEvent.NavigateToDailyTopic -> Unit
            is HomeEvent.RecordingCompleted -> scope.launch {
                navigateToCreateJournal(event.recordingDetails)
                snackbarHostState.showSnackbar("Recording saved!")
            }

            HomeEvent.RequestAudioPermission -> {
                scope.launch {
                    handleAudioPermission(
                        permissionController = permissionController,
                        snackbarHostState = snackbarHostState,
                        onGranted = { viewModel.onAction(HomeAction.OnAudioPermissionGranted) }
                    )
                }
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
private fun HomeScreen(
    state: HomeState,
    onAction: (HomeAction) -> Unit,
    snackbarHostState: SnackbarHostState,
) {
    FluentyScaffold(
        snackbarHostState = snackbarHostState
    ) {
        FluentySurface(
            enableScrolling = true,
            header = {
                FluentyTopBar(
                    showDivider = false,
                    titleContent = {
                        GreetingHeader(
                            username = state.username
                        )
                    }
                )
            }
        ) {
            state.dailyTopic?.let { topic ->
                DailyTopicCard(
                    topic = topic,
                    onClick = {
                        onAction(
                            HomeAction.OnDailyTopicClick(
                                topic
                            )
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Recording Section
            val recordingState = state.recordingUi
            val (duration, amplitudes) = when (recordingState) {
                is RecordingUiState.Recording -> {
                    recordingState.duration to recordingState.amplitudes.toImmutableList()
                }

                else -> 0.seconds to persistentListOf()
            }
            SpeakingCard(
                uiState = recordingState,
                duration = duration,
                amplitudes = amplitudes,
                onRecordClick = {
                    when (recordingState) {
                        is RecordingUiState.Idle -> onAction(
                            HomeAction.OnRecordClick
                        )

                        is RecordingUiState.Recording -> onAction(
                            HomeAction.OnStopRecording
                        )

                        else -> Unit
                    }
                }
            )
        }
    }
}

private suspend fun handleAudioPermission(
    permissionController: PermissionController,
    snackbarHostState: SnackbarHostState,
    onGranted: () -> Unit
) {
    val currentState = permissionController.checkPermission(Permission.RECORD_AUDIO)

    val finalState = when (currentState) {
        PermissionState.GRANTED, PermissionState.PERMANENTLY_DENIED -> currentState
        else -> permissionController.requestPermission(Permission.RECORD_AUDIO)
    }

    when (finalState) {
        PermissionState.GRANTED -> onGranted()
        PermissionState.DENIED,
        PermissionState.PERMANENTLY_DENIED -> {
            showPermissionSnackbar(
                snackbarHostState = snackbarHostState,
                onActionClick = { permissionController.openAppSettings() }
            )
        }

        PermissionState.NOT_DETERMINED -> Unit // Should not happen after request
    }
}

private suspend fun showPermissionSnackbar(
    snackbarHostState: SnackbarHostState,
    onActionClick: () -> Unit
) {
    val result = snackbarHostState.showSnackbar(
        message = UiText.Resource(Res.string.microphone_permission_denied).asStringAsync(),
        actionLabel = UiText.Resource(Res.string.permission_open_settings).asStringAsync(),
        duration = SnackbarDuration.Short
    )
    if (result == SnackbarResult.ActionPerformed) {
        onActionClick()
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