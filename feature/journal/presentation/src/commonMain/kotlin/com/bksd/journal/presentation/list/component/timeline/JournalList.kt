package com.bksd.journal.presentation.list.component.timeline

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bksd.journal.domain.model.TrackSizeInfo
import com.bksd.journal.presentation.list.component.timeline.model.ArrowDirection
import com.bksd.journal.presentation.list.component.timeline.model.JournalDaySection
import kotlinx.collections.immutable.ImmutableList

@Composable
fun JournalList(
    sections: ImmutableList<JournalDaySection>,
    listState: LazyListState,
    onPlayClick: (echoId: Int) -> Unit,
    onPauseClick: () -> Unit,
    onTrackSizeAvailable: (TrackSizeInfo) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        state = listState,
        reverseLayout = true,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        sections.forEachIndexed { sectionIndex, (dateHeader, journal) ->
            itemsIndexed(
                items = journal,
                key = { _, item -> item.id }
            ) { index, item ->
                val itemDirection =
                    if (index % 2 == 0) ArrowDirection.LEFT else ArrowDirection.RIGHT
                when (itemDirection) {
                    ArrowDirection.LEFT -> {
                        JournalTimelineItem(
                            itemUi = item,
                            arrowDirection = itemDirection,
                            onPlayClick = { onPlayClick(item.id) },
                            onPauseClick = onPauseClick
                        )
                    }

                    ArrowDirection.RIGHT -> {
                        Row(
                            modifier = modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
                        ) {
                            JournalTimelineItem(
                                itemUi = item,
                                arrowDirection = itemDirection,
                                onPlayClick = { onPlayClick(item.id) },
                                onPauseClick = onPauseClick
                            )
                        }
                    }
                }

                /*JournalTimeline(
                    journalItemUi = item,
                    relativePosition = when {
                        index == 0 && journal.size == 1 -> RelativePosition.SINGLE_ENTRY
                        index == 0 -> RelativePosition.FIRST
                        journal.lastIndex == index -> RelativePosition.LAST
                        else -> RelativePosition.IN_BETWEEN
                    },
                    onPlayClick = { onPlayClick(item.id) },
                    onPauseClick = onPauseClick,
                    onTrackSizeAvailable = onTrackSizeAvailable
                )*/
            }
            stickyHeader {
                if(sectionIndex > 0) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
                Text(
                    text = dateHeader.asString().uppercase(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}