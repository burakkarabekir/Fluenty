package com.bksd.fluenty.screens.home

import com.bksd.core.presentation.util.UiText
import com.bksd.speaking.presentation.component.model.RecordingUiState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

data class HomeState(
    val isLoading: Boolean = false,
    val error: UiText? = null,
    val username: String = "Burak",
    val dailyTopic: DailySpeakingTopic? = DailySpeakingTopic(),
    val recordingUi: RecordingUiState = RecordingUiState.Idle,
)

data class DailySpeakingTopic(
    val id: String = "",
    val title: String = "City Travel", // "City Travel"
    val subtitle: String = "SPEAKING CHALLENGE", // "SPEAKING CHALLENGE"
    val imageUrl: String? = "https://picsum.photos/200/300",
    val prompt: String? = null, // "Describe your last trip to a new city..."
    val tags: ImmutableList<String> = listOf("travel", "past_tense", "adjectives").toImmutableList(), // ["#travel", "#past_tense", "#adjectives"]
)