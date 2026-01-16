package com.bksd.journal.presentation.list.component.timeline.model

import com.bksd.core.presentation.util.UiText
import com.bksd.journal.presentation.list.model.JournalItemUi
import kotlinx.collections.immutable.ImmutableList

data class JournalDaySection(
    val dateHeader: UiText,
    val journals: ImmutableList<JournalItemUi>
)
