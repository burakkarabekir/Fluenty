package com.bksd.fluenty.screens.journal.component.timeline

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.design_system.theme.primary95
import com.bksd.fluenty.screens.home.model.TrackSizeInfo
import com.bksd.fluenty.screens.journal.component.timeline.JournalTimelineItemDefaults.noVerticalLineAboveIconModifier
import com.bksd.fluenty.screens.journal.component.timeline.JournalTimelineItemDefaults.noVerticalLineBelowIconModifier
import com.bksd.fluenty.screens.journal.component.timeline.model.RelativePosition
import com.bksd.fluenty.screens.journal.model.JournalItemUi
import com.bksd.fluenty.screens.journal.preview.PreviewModels
import kotlin.time.ExperimentalTime

private object JournalTimelineItemDefaults {
    val noVerticalLineAboveIconModifier = Modifier.padding(top = 16.dp)
    val noVerticalLineBelowIconModifier = Modifier.height(8.dp)
}

@Composable
fun JournalTimelineItem(
    journalItemUi: JournalItemUi,
    relativePosition: RelativePosition,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit,
    onTrackSizeAvailable: (TrackSizeInfo) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight(),
            contentAlignment = Alignment.TopCenter
        ) {
            if (relativePosition != RelativePosition.SINGLE_ENTRY) {
                VerticalDivider(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    thickness = 2.dp,
                    modifier = when (relativePosition) {
                        RelativePosition.FIRST -> noVerticalLineAboveIconModifier
                        RelativePosition.LAST -> noVerticalLineBelowIconModifier
                        RelativePosition.IN_BETWEEN -> Modifier
                        else -> Modifier
                    }
                )
            }

            Text(
                text = journalItemUi.formattedRecordedAt,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(vertical = 2.dp, horizontal = 1.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))

        JournalCard(
            journalItemUi = journalItemUi,
            onTrackSizeAvailable = onTrackSizeAvailable,
            onPlayClick = onPlayClick,
            onPauseClick = onPauseClick,
            modifier = Modifier
                .padding(vertical = 8.dp)
        )
    }
}

@OptIn(ExperimentalTime::class)
@Preview(showBackground = true)
@Composable
private fun PreviewLight() {
    FluentyTheme {
        JournalTimelineItem(
            journalItemUi = PreviewModels.journalItemUi,
            relativePosition = RelativePosition.IN_BETWEEN,
            onPlayClick = {},
            onPauseClick = {},
            onTrackSizeAvailable = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}


@OptIn(ExperimentalTime::class)
@Preview(showBackground = true)
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        JournalTimelineItem( journalItemUi = PreviewModels.journalItemUi,
            relativePosition = RelativePosition.IN_BETWEEN,
            onPlayClick = {},
            onPauseClick = {},
            onTrackSizeAvailable = {},
            modifier = Modifier.fillMaxWidth()
        )
    }
}