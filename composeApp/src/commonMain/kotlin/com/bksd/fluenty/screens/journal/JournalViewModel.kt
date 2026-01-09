package com.bksd.fluenty.screens.journal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bksd.core.presentation.util.BaseViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class JournalViewModel : BaseViewModel<JournalAction, JournalEvent>() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(JournalState())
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
            initialValue = JournalState()
        )

    override fun onAction(action: JournalAction) {
        when (action) {
            else -> {}
        }
    }

}