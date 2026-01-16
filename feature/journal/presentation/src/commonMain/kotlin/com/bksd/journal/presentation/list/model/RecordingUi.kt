package com.bksd.journal.presentation.list.model

import androidx.compose.runtime.Immutable
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class RecordingUi(
    val durationMillis: Long,
    val amplitudes: ImmutableList<Float>,
    val filePath: String?
)
