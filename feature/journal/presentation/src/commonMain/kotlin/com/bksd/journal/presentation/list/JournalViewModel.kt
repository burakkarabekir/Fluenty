package com.bksd.journal.presentation.list

import androidx.lifecycle.viewModelScope
import com.bksd.core.presentation.util.BaseViewModel
import com.bksd.journal.domain.usecase.GetJournalsUseCase
import com.bksd.journal.presentation.list.mapper.toGroupedJournalItemUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class JournalViewModel(
    private val getJournalsUseCase: GetJournalsUseCase,
) : BaseViewModel<JournalAction, JournalEvent>() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(JournalState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                getJournals()
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = JournalState()
        )

    override fun onAction(action: JournalAction) {
        when (action) {
            JournalAction.OnPauseAudioClick -> {

            }

            is JournalAction.OnPlayJournalClick -> {

            }

            is JournalAction.OnTrackSizeAvailable -> {

            }
        }
    }

    private fun getJournals() = launch {
        getJournalsUseCase()
            .collect { journals ->
                _state.update {
                    it.copy(
                        journals = journals.toGroupedJournalItemUi()
                    )
                }
            }
    }
}