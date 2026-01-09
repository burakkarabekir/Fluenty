package com.bksd.fluenty.home.presentation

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
import com.bksd.core.presentation.permission.Permission
import com.bksd.core.presentation.permission.PermissionState
import com.bksd.core.presentation.permission.rememberPermissionController
import com.bksd.core.presentation.util.ObserveAsEvents
import com.bksd.core.presentation.util.UiText
import com.bksd.fluenty.home.presentation.component.DailyTopicCard
import com.bksd.fluenty.home.presentation.component.GreetingHeader
import com.bksd.fluenty.home.presentation.component.recording.RecordingSection
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.microphone_permission_denied
import fluenty.composeapp.generated.resources.permission_open_settings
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
    val permissionController = rememberPermissionController()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is HomeEvent.ShowError -> scope.launch {
                snackbarHostState.showSnackbar(event.message)
            }

            is HomeEvent.NavigateToDailyTopic -> Unit

            is HomeEvent.RecordingCompleted -> scope.launch {
                snackbarHostState.showSnackbar("Recording saved!")
            }

            HomeEvent.RequestAudioPermission -> {
                scope.launch {
                    val currentState = permissionController.checkPermission(Permission.RECORD_AUDIO)

                    when (currentState) {
                        PermissionState.GRANTED -> {
                            viewModel.onAction(HomeAction.OnAudioPermissionGranted)
                        }
                        PermissionState.PERMANENTLY_DENIED -> {
                            showPermissionSnackbar(
                                snackbarHostState = snackbarHostState,
                                message = UiText.Resource(Res.string.microphone_permission_denied).asStringAsync(),
                                actionLabel = UiText.Resource(Res.string.permission_open_settings).asStringAsync(),
                                onActionClick = { permissionController.openAppSettings() }
                            )
                        }
                        else -> {
                            // Request permission for NOT_DETERMINED or DENIED states
                            when (permissionController.requestPermission(Permission.RECORD_AUDIO)) {
                                PermissionState.GRANTED -> {
                                    viewModel.onAction(HomeAction.OnAudioPermissionGranted)
                                }
                                PermissionState.PERMANENTLY_DENIED -> {
                                    showPermissionSnackbar(
                                        snackbarHostState = snackbarHostState,
                                        message = UiText.Resource(Res.string.microphone_permission_denied).asStringAsync(),
                                        actionLabel = UiText.Resource(Res.string.permission_open_settings).asStringAsync(),
                                        onActionClick = { permissionController.openAppSettings() }
                                    )
                                }
                                PermissionState.DENIED -> {
                                    showPermissionSnackbar(
                                        snackbarHostState = snackbarHostState,
                                        message = UiText.Resource(Res.string.microphone_permission_denied).asStringAsync(),
                                        actionLabel = UiText.Resource(Res.string.permission_open_settings).asStringAsync(),
                                        onActionClick = { permissionController.openAppSettings() }
                                    )
                                }
                                PermissionState.NOT_DETERMINED -> {
                                    // Request permission again - dialog will show
                                    viewModel.onAction(HomeAction.OnRecordClick)
                                }
                            }
                        }
                    }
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
                        is RecordingState.Idle -> onAction(HomeAction.OnRecordClick)
                        is RecordingState.Recording -> onAction(HomeAction.OnStopRecording)
                        else -> Unit
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

        }
    }
}

private suspend fun showPermissionSnackbar(
    snackbarHostState: SnackbarHostState,
    message: String,
    actionLabel: String,
    onActionClick: () -> Unit
) {
    val result = snackbarHostState.showSnackbar(
        message = message,
        actionLabel = actionLabel,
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