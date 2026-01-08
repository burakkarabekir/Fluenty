package com.bksd.fluenty.home.presentation

import androidx.compose.runtime.Immutable
import com.bksd.core.presentation.util.UiText
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

data class HomeState(
    val isLoading: Boolean = false,
    val error: UiText? = null,
    val username: String = "",
    val dailyTopic: DailySpeakingTopic? = DailySpeakingTopic(),
    val recordingState: RecordingState = RecordingState.Idle,
    val recordingDurationSeconds: Int = 0,
    val audioWaveformData: List<Float> = emptyList(),
)

data class DailySpeakingTopic(
    val id: String = "",
    val title: String = "City Travel", // "City Travel"
    val subtitle: String = "SPEAKING CHALLENGE", // "SPEAKING CHALLENGE"
    val imageUrl: String? = "https://picsum.photos/200/300",
    val prompt: String? = null, // "Describe your last trip to a new city..."
    val tags: ImmutableList<String> = listOf("travel", "past_tense", "adjectives").toImmutableList(), // ["#travel", "#past_tense", "#adjectives"]
)

@Immutable
sealed interface RecordingState {
    data object Idle : RecordingState
    data object Recording : RecordingState
    data object Processing : RecordingState
    data class Completed(val audioFilePath: String) : RecordingState
}