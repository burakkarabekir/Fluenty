@file:OptIn(ExperimentalComposeUiApi::class)

package com.bksd.journal.presentation.create

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bksd.core.design_system.component.button.FluentyButton
import com.bksd.core.design_system.component.button.FluentyButtonStyle
import com.bksd.core.design_system.component.layout.AppBarStyle
import com.bksd.core.design_system.component.layout.FluentyScaffold
import com.bksd.core.design_system.component.layout.FluentySurface
import com.bksd.core.design_system.component.layout.FluentyTopBar
import com.bksd.core.design_system.component.textfield.TransparentHintTextField
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.design_system.theme.secondary70
import com.bksd.core.design_system.theme.secondary95
import com.bksd.core.domain.model.RecordingDetails
import com.bksd.core.presentation.util.ObserveAsEvents
import com.bksd.journal.presentation.component.AudioPlaybackBar
import fluenty.feature.journal.presentation.generated.resources.Res
import fluenty.feature.journal.presentation.generated.resources.add_description
import fluenty.feature.journal.presentation.generated.resources.add_mood
import fluenty.feature.journal.presentation.generated.resources.add_title
import fluenty.feature.journal.presentation.generated.resources.cancel
import fluenty.feature.journal.presentation.generated.resources.discard
import fluenty.feature.journal.presentation.generated.resources.discard_recording
import fluenty.feature.journal.presentation.generated.resources.journal
import fluenty.feature.journal.presentation.generated.resources.navigate_back
import fluenty.feature.journal.presentation.generated.resources.save
import fluenty.feature.journal.presentation.generated.resources.this_cannot_be_undone
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import kotlin.time.Duration

@Composable
fun CreateJournalRoot(
    tempFilePath: String,
    amplitudes: ImmutableList<Float>,
    duration: Duration,
    onConfirmLeave: () -> Unit,
) {
    val viewModel: CreateJournalViewModel =
        koinViewModel {
            parametersOf(
                RecordingDetails(
                    duration = duration,
                    amplitudes = amplitudes,
                    filePath = tempFilePath
                )
            )
        }
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            CreateJournalEvent.FailedToSaveFile -> {
                // todo: show a snackbar
                onConfirmLeave()
            }

            CreateJournalEvent.JournalSuccessfullySaved -> {
                onConfirmLeave()
            }
        }
    }

    CreateJournalScreen(
        state = state,
        onAction = viewModel::onAction,
        onConfirmLeave = onConfirmLeave,
        snackbarHostState = snackbarHostState
    )
}

@Composable
fun CreateJournalScreen(
    state: CreateJournalState,
    onAction: (CreateJournalAction) -> Unit,
    onConfirmLeave: () -> Unit,
    snackbarHostState: SnackbarHostState,
) {

    BackHandler(
        enabled = !state.showConfirmLeaveDialog
    ) {
        onAction(CreateJournalAction.OnGoBack)
    }

    FluentyScaffold(
        snackbarHostState = snackbarHostState
    ) {
        FluentySurface(
            header = {
                FluentyTopBar(
                    title = stringResource(Res.string.journal),
                    style = AppBarStyle.Child,
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                onAction(CreateJournalAction.OnNavigateBackClick)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                contentDescription = stringResource(Res.string.navigate_back)
                            )
                        }
                    }
                )
            }
        ) {
            val descriptionFocusRequester = remember {
                FocusRequester()
            }
            val focusManager = LocalFocusManager.current
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (state.mood == null) {
                        FilledIconButton(
                            onClick = {
                                onAction(CreateJournalAction.OnSelectMoodClick)
                            },
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = MaterialTheme.colorScheme.secondary95,
                                contentColor = MaterialTheme.colorScheme.secondary70
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = stringResource(Res.string.add_mood)
                            )
                        }
                    } else {
                        Image(
                            imageVector = vectorResource(state.mood.iconSet.fill),
                            contentDescription = state.mood.title.asString(),
                            modifier = Modifier
                                .height(32.dp)
                                .clickable {
                                    onAction(CreateJournalAction.OnSelectMoodClick)
                                },
                            contentScale = ContentScale.FillHeight
                        )
                    }

                    TransparentHintTextField(
                        text = state.titleText,
                        onValueChange = {
                            onAction(CreateJournalAction.OnTitleTextChange(it))
                        },
                        modifier = Modifier
                            .weight(1f),
                        hintText = stringResource(Res.string.add_title),
                        textStyle = MaterialTheme.typography.headlineLarge.copy(
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        maxLines = 1,
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = {
                                descriptionFocusRequester.requestFocus()
                            }
                        )
                    )
                }

                AudioPlaybackBar(
                    moodUi = state.mood,
                    playbackState = state.playbackState,
                    playerProgress = { state.durationPlayedRatio },
                    durationPlayed = state.durationPlayed,
                    totalPlaybackDuration = state.playbackTotalDuration,
                    powerRatios = state.playbackAmplitudes.toImmutableList(),
                    onPlayClick = {
                        onAction(CreateJournalAction.OnPlayAudioClick)
                    },
                    onPauseClick = {
                        onAction(CreateJournalAction.OnPauseAudioClick)
                    },
                    onTrackSizeAvailable = {
                        onAction(CreateJournalAction.OnTrackSizeAvailable(it))
                    }
                )

                /*EchoTopicsRow(
                    topics = state.topics,
                    addTopicText = state.addTopicText,
                    showCreateTopicOption = state.showCreateTopicOption,
                    showTopicSuggestions = state.showTopicSuggestions,
                    searchResults = state.searchResults,
                    onTopicClick = {
                        onAction(CreateJournalAction.OnTopicClick(it))
                    },
                    onDismissTopicSuggestions = {
                        onAction(CreateJournalAction.OnDismissTopicSuggestions)
                    },
                    onRemoveTopicClick = {
                        onAction(CreateJournalAction.OnRemoveTopicClick(it))
                    },
                    onAddTopicTextChange = {
                        onAction(CreateJournalAction.OnAddTopicTextChange(it))
                    }
                )*/

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Create,
                        contentDescription = stringResource(Res.string.add_description),
                        tint = MaterialTheme.colorScheme.outlineVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    TransparentHintTextField(
                        text = state.noteText,
                        onValueChange = {
                            onAction(CreateJournalAction.OnNoteTextChange(it))
                        },
                        modifier = Modifier
                            .weight(1f)
                            .focusRequester(descriptionFocusRequester),
                        hintText = stringResource(Res.string.add_description),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                            }
                        ),
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Done
                        )
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FluentyButton(
                        style = FluentyButtonStyle.SECONDARY,
                        text = stringResource(Res.string.cancel),
                        onClick = {
                            onAction(CreateJournalAction.OnCancelClick)
                        },
                        modifier = Modifier
                            .fillMaxHeight()
                    )
                    FluentyButton(
                        text = stringResource(Res.string.save),
                        onClick = {
                            onAction(CreateJournalAction.OnSaveClick)
                        },
                        modifier = Modifier.weight(1f),
                        enabled = state.canSaveJournal,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = stringResource(Res.string.save),
                                modifier = Modifier
                                    .size(16.dp)
                            )
                        }
                    )
                }
            }

            /* if(state.showMoodSelector) {
                 SelectMoodSheet(
                     selectedMood = state.selectedMood,
                     onMoodClick = {
                         onAction(CreateJournalAction.OnMoodClick(it))
                     },
                     onDismiss = {
                         onAction(CreateJournalAction.OnDismissMoodSelector)
                     },
                     onConfirmClick = {
                         onAction(CreateJournalAction.OnConfirmMood)
                     }
                 )
             }*/

            if (state.showConfirmLeaveDialog) {
                AlertDialog(
                    onDismissRequest = {
                        onAction(CreateJournalAction.OnDismissConfirmLeaveDialog)
                    },
                    confirmButton = {
                        TextButton(
                            onClick = onConfirmLeave,
                        ) {
                            Text(
                                text = stringResource(Res.string.discard),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                onAction(CreateJournalAction.OnDismissConfirmLeaveDialog)
                            },
                        ) {
                            Text(text = stringResource(Res.string.cancel))
                        }
                    },
                    title = {
                        Text(
                            text = stringResource(Res.string.discard_recording)
                        )
                    },
                    text = {
                        Text(
                            text = stringResource(Res.string.this_cannot_be_undone)
                        )
                    }
                )
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    FluentyTheme {
        CreateJournalScreen(
            state = CreateJournalState(),
            onAction = {},
            onConfirmLeave = {},
            snackbarHostState = remember { SnackbarHostState() }
        )
    }
}