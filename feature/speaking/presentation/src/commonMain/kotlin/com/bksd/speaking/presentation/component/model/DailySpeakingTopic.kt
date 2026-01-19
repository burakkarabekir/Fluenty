package com.bksd.speaking.presentation.component.model

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

data class DailySpeakingTopic(
    val id: String = "",
    val title: String = "City Travel", // "City Travel"
    val subtitle: String = "SPEAKING CHALLENGE", // "SPEAKING CHALLENGE"
    val imageUrl: String? = "https://picsum.photos/200/300",
    val prompt: String? = null, // "Describe your last trip to a new city..."
    val tags: ImmutableList<String> = listOf(
        "travel",
        "past_tense",
        "adjectives"
    ).toImmutableList(), // ["#travel", "#past_tense", "#adjectives"]
)