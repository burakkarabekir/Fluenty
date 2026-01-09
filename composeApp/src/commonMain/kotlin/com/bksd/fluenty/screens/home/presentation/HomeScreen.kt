package com.bksd.fluenty.screens.home.presentation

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
import com.bksd.core.presentation.permission.PermissionController
import com.bksd.core.presentation.permission.PermissionState
import com.bksd.core.presentation.permission.rememberPermissionController
import com.bksd.core.presentation.util.ObserveAsEvents
import com.bksd.core.presentation.util.UiText
import com.bksd.fluenty.screens.home.presentation.component.DailyTopicCard
import com.bksd.fluenty.screens.home.presentation.component.GreetingHeader
import com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSection
import fluenty.composeapp.generated.resources.Res
import fluenty.composeapp.generated.resources.microphone_permission_denied
import fluenty.composeapp.generated.resources.permission_open_settings
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.seconds

@Composable
fun HomeRoot() {
    val viewModel: com.bksd.fluenty.screens.home.presentation.HomeViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val permissionController = rememberPermissionController()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is com.bksd.fluenty.screens.home.presentation.HomeEvent.ShowError -> scope.launch {
                snackbarHostState.showSnackbar(event.message)
            }

            is com.bksd.fluenty.screens.home.presentation.HomeEvent.NavigateToDailyTopic -> Unit
            is com.bksd.fluenty.screens.home.presentation.HomeEvent.RecordingCompleted -> scope.launch {
                snackbarHostState.showSnackbar("Recording saved!")
            }

            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeEvent.RequestAudioPermission -> {
                scope.launch {
                    _root_ide_package_.com.bksd.fluenty.screens.home.presentation.handleAudioPermission(
                        permissionController = permissionController,
                        snackbarHostState = snackbarHostState,
                        onGranted = { viewModel.onAction(_root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnAudioPermissionGranted) }
                    )
                }
            }
        }
    }

    _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeScreen(
        state = state,
        onAction = viewModel::onAction,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun HomeScreen(
    state: com.bksd.fluenty.screens.home.presentation.HomeState,
    onAction: (com.bksd.fluenty.screens.home.presentation.HomeAction) -> Unit,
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
                        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.GreetingHeader(
                            username = state.username
                        )
                    }
                )
            }
        ) {
            state.dailyTopic?.let { topic ->
                _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.DailyTopicCard(
                    topic = topic,
                    onClick = {
                        onAction(
                            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnDailyTopicClick(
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
                is com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Recording -> {
                    recordingState.duration to recordingState.amplitudes.toImmutableList()
                }

                else -> 0.seconds to persistentListOf()
            }
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.recording.RecordingSection(
                recordingUiModel = recordingState,
                duration = duration,
                amplitudes = amplitudes,
                onRecordClick = {
                    when (recordingState) {
                        is com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Idle -> onAction(
                            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnRecordClick
                        )

                        is com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Recording -> onAction(
                            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeAction.OnStopRecording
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
            _root_ide_package_.com.bksd.fluenty.screens.home.presentation.showPermissionSnackbar(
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
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeScreen(
            state = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.HomeState(),
            onAction = {},
            snackbarHostState = remember { SnackbarHostState() }
        )
    }
}