package com.bksd.journal.presentation.create

import androidx.lifecycle.viewModelScope
import com.bksd.core.domain.model.RecordingDetails
import com.bksd.core.domain.storage.RecordingStorage
import com.bksd.core.presentation.model.PlaybackState
import com.bksd.core.presentation.util.BaseViewModel
import com.bksd.journal.domain.model.Journal
import com.bksd.journal.domain.model.Mood
import com.bksd.journal.domain.model.TrackSizeInfo
import com.bksd.journal.domain.usecase.SaveJournalUseCase
import com.bksd.journal.presentation.model.MoodUi
import com.bksd.journal.presentation.util.AmplitudeNormalizer
import com.bksd.speaking.domain.AudioRecorder
import com.bksd.speaking.domain.RecordingState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration
import kotlin.time.ExperimentalTime

class CreateJournalViewModel(
    private val recordingDetails: RecordingDetails,
    private val audioPlayer: AudioRecorder,
    private val recordingStorage: RecordingStorage,
    private val saveJournalUseCase: SaveJournalUseCase
) : BaseViewModel<CreateJournalAction, CreateJournalEvent>() {

    private var hasLoadedInitialData = false
    private var durationJob: Job? = null

    private val _state = MutableStateFlow(CreateJournalState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                /** Load initial data here **/
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = CreateJournalState()
        )

    override fun onAction(action: CreateJournalAction) {
        when (action) {
            is CreateJournalAction.OnAddTopicTextChange -> onAddTopicTextChange(action.text)
            CreateJournalAction.OnConfirmMood -> onConfirmMood()
            CreateJournalAction.OnDismissMoodSelector -> onDismissMoodSelector()
            CreateJournalAction.OnDismissTopicSuggestions -> onDismissTopicSuggestions()
            is CreateJournalAction.OnMoodClick -> onMoodClick(action.moodUi)
            is CreateJournalAction.OnNoteTextChange -> onNoteTextChange(action.text)
            CreateJournalAction.OnPauseAudioClick -> audioPlayer.pause()
            CreateJournalAction.OnPlayAudioClick -> onPlayAudioClick()
            is CreateJournalAction.OnRemoveTopicClick -> onRemoveTopicClick(action.topic)
            CreateJournalAction.OnSaveClick -> onSaveClick()
            is CreateJournalAction.OnTitleTextChange -> onTitleTextChange(action.text)
            is CreateJournalAction.OnTopicClick -> onTopicClick(action.topic)
            is CreateJournalAction.OnTrackSizeAvailable -> onTrackSizeAvailable(action.trackSizeInfo)
            CreateJournalAction.OnSelectMoodClick -> onSelectMoodClick()
            CreateJournalAction.OnDismissConfirmLeaveDialog -> onDismissConfirmLeaveDialog()
            CreateJournalAction.OnCancelClick,
            CreateJournalAction.OnNavigateBackClick,
            CreateJournalAction.OnGoBack -> onShowConfirmLeaveDialog()
        }
    }

    private fun onNoteTextChange(text: String) {
        _state.update {
            it.copy(
                noteText = text
            )
        }
    }

    private fun onPlayAudioClick() {
        if (state.value.playbackState == PlaybackState.PAUSED) {
            audioPlayer.resume()
        } else {
            audioPlayer.play(
                /*filePath = recordingDetails.filePath ?: throw IllegalArgumentException(
                    "File path can't be null"
                ),
                onComplete = {
                    _state.update {
                        it.copy(
                            playbackState = PlaybackState.STOPPED,
                            durationPlayed = Duration.ZERO
                        )
                    }
                }*/
            )

            durationJob = audioPlayer
                .state
                .filterNotNull()
                .onEach { track ->
                    _state.update {
                        it.copy(
                            playbackState = if (track is RecordingState.Recording) PlaybackState.PLAYING else PlaybackState.PAUSED,
                            durationPlayed = when (track) {
                                is RecordingState.Recording,
                                is RecordingState.Paused -> state.value.durationPlayed

                                else -> Duration.ZERO
                            },
                        )
                    }
                }
                .launchIn(viewModelScope)
        }
    }

    private fun onTrackSizeAvailable(trackSizeInfo: TrackSizeInfo) {
        viewModelScope.launch(Dispatchers.Default) {
            val finalAmplitudes = AmplitudeNormalizer.normalize(
                sourceAmplitudes = recordingDetails.amplitudes,
                trackWidth = trackSizeInfo.trackWidth,
                barWidth = trackSizeInfo.barWidth,
                spacing = trackSizeInfo.spacing
            )

            _state.update {
                it.copy(
                    playbackAmplitudes = finalAmplitudes
                )
            }
        }
    }

    private fun onTitleTextChange(text: String) {
        _state.update {
            it.copy(
                titleText = text,
                canSaveJournal = text.isNotBlank() && it.mood != null
            )
        }
    }

    @OptIn(ExperimentalTime::class)
    private fun onSaveClick() {
        if (recordingDetails.filePath == null || !state.value.canSaveJournal) {
            return
        }

        viewModelScope.launch {
            val savedFilePath = recordingStorage.savePersistently(
                tempFilePath = recordingDetails.filePath.orEmpty()
            )
            if (savedFilePath == null) {
                sendEvent(CreateJournalEvent.FailedToSaveFile)
                return@launch
            }

            val currentState = state.value
            val journal = Journal(
                mood = currentState.mood?.let {
                    Mood.valueOf(it.name)
                } ?: throw IllegalStateException("Mood must be set before saving echo."),
                title = currentState.titleText.trim(),
                note = currentState.noteText.ifBlank { null },
                audioFilePath = savedFilePath,
                audioDurationMillis = currentState.playbackTotalDuration.inWholeMilliseconds,
                audioAmplitudes = recordingDetails.amplitudes,
            )
            saveJournalUseCase(
                SaveJournalUseCase.Params(
                    audioFilePath = journal.audioFilePath,
                    audioDurationMillis = journal.audioDurationMillis,
                    audioAmplitudes = journal.audioAmplitudes,
                    title = journal.title,
                    mood = journal.mood,
                    note = journal.note
                )
            )
            sendEvent(CreateJournalEvent.JournalSuccessfullySaved)
        }
    }

    private fun onShowConfirmLeaveDialog() {
        _state.update {
            it.copy(
                showConfirmLeaveDialog = true
            )
        }
    }

    private fun onDismissConfirmLeaveDialog() {
        _state.update {
            it.copy(
                showConfirmLeaveDialog = false
            )
        }
    }

    private fun onDismissTopicSuggestions() {
        _state.update {
            it.copy(
                showTopicSuggestions = false
            )
        }
    }

    private fun onRemoveTopicClick(topic: String) {
        _state.update {
            it.copy(
                topics = it.topics - topic
            )
        }
    }

    private fun onTopicClick(topic: String) {
        _state.update {
            it.copy(
                addTopicText = "",
                topics = (it.topics + topic).distinct()
            )
        }
    }

    private fun onAddTopicTextChange(text: String) {
        _state.update {
            it.copy(
                addTopicText = text.filter {
                    it.isLetterOrDigit()
                }
            )
        }
    }

    private fun onConfirmMood() {
        _state.update {
            it.copy(
                mood = it.selectedMood,
                canSaveJournal = it.titleText.isNotBlank(),
                showMoodSelector = false
            )
        }
    }

    private fun onDismissMoodSelector() {
        _state.update {
            it.copy(
                showMoodSelector = false
            )
        }
    }

    private fun onSelectMoodClick() {
        _state.update {
            it.copy(
                showMoodSelector = true
            )
        }
    }

    private fun onMoodClick(mood: MoodUi) {
        _state.update {
            it.copy(
                selectedMood = mood,
                showMoodSelector = false
            )
        }
    }
}