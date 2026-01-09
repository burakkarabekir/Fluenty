package com.bksd.fluenty.screens.home.presentation

import androidx.compose.runtime.Immutable
import com.bksd.core.presentation.util.UiText
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

data class HomeState(
    val isLoading: Boolean = false,
    val error: UiText? = null,
    val username: String = "Burak",
    val dailyTopic: com.bksd.fluenty.screens.home.presentation.DailySpeakingTopic? = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.DailySpeakingTopic(),
    val recordingUi: com.bksd.fluenty.screens.home.presentation.RecordingUiModel = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.RecordingUiModel.Idle,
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
sealed interface RecordingUiModel {
    data object Idle : RecordingUiModel
    data class Recording(
        private val durationSeconds: Int = 0,
        val amplitudes: ImmutableList<Float> = persistentListOf(),
    ) : RecordingUiModel {
        val duration: Duration get() = durationSeconds.seconds
    }
    data object Processing : RecordingUiModel
    data class Completed(val audioFilePath: String) : RecordingUiModel
}