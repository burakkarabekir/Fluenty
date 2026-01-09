package com.bksd.fluenty.screens.journal.component.timeline.model

import com.bksd.core.presentation.util.UiText
import com.bksd.fluenty.screens.journal.model.JournalItemUi
import kotlinx.collections.immutable.ImmutableList

data class JournalDaySection(
    val dateHeader: UiText,
    val journals: ImmutableList<JournalItemUi>
)
