package com.bksd.journal.presentation.list.component.timeline

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.component.HashtagChip
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.design_system.theme.extended
import com.bksd.core.presentation.model.PlaybackState
import com.bksd.journal.domain.model.TrackSizeInfo
import com.bksd.journal.presentation.component.AudioPlaybackBar
import com.bksd.journal.presentation.component.AudioPlaybackInline
import com.bksd.journal.presentation.list.component.timeline.model.ArrowDirection
import com.bksd.journal.presentation.list.model.JournalItemUi
import com.bksd.journal.presentation.list.model.RecordingUi
import com.bksd.journal.presentation.list.preview.PreviewModels.journalItemUi
import com.bksd.journal.presentation.model.MoodUi
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.vectorResource
import kotlin.time.Clock
import kotlin.time.Duration

@Composable
fun JournalTimelineItem(
    itemUi: JournalItemUi,
    arrowDirection: ArrowDirection,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.extended.surfaceHigher,
    triangleSize: Dp = 16.dp,
    padding: Dp = 16.dp,
    onLongClick: (() -> Unit)? = null,
    onPlayClick: () -> Unit = {},
    onPauseClick: () -> Unit = {},
) {
    Column {
        Text(
            text = journalItemUi.formattedRecordedAt,
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .align(
                    when (arrowDirection) {
                        ArrowDirection.LEFT -> Alignment.Start
                        ArrowDirection.RIGHT -> Alignment.End
                    }
                )
                .padding(vertical = 8.dp, horizontal = 16.dp)
        )
        Column(
            modifier = modifier
                .then(
                    if(onLongClick != null) {
                        Modifier.combinedClickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(
                                color = MaterialTheme.colorScheme.extended.surfaceOutline
                            ),
                            onLongClick = onLongClick,
                            onClick = {}
                        )
                    } else Modifier
                )
                .clip(
                    JournalTimelineItemShape(
                        arrowDirection = arrowDirection,
                        triangleSize = triangleSize
                    )
                )
                .background(color)
                .padding(
                    start = if(arrowDirection == ArrowDirection.LEFT) {
                        padding + triangleSize
                    } else padding,
                    end = if(arrowDirection == ArrowDirection.RIGHT) {
                        padding + triangleSize
                    } else padding,
                    top = padding,
                    bottom = padding
                )
                .width(IntrinsicSize.Max),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                JournalTimelineFeedback(
                    feedbackText = itemUi.feedback,
                    color = itemUi.moodUi.colorSet.vivid
                )
                Spacer(modifier = Modifier.width(20.dp))
                Text(
                    text = itemUi.topic,
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.extended.textSecondary,
                )
            }

            Text(
                text = itemUi.title,
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.extended.textPrimary,
                modifier = modifier
                    .fillMaxWidth()
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AudioPlaybackInline(
                    moodUi = itemUi.moodUi,
                    modifier = modifier,
                    duration = itemUi.playbackTotalDuration,
                    onPlayClick = onPlayClick,
                    onPauseClick = onPauseClick
                )

                Image(
                    imageVector = vectorResource(itemUi.moodUi.iconSet.fill),
                    contentDescription = itemUi.title,
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .size(48.dp)
                )
            }
            FlowRow(
                modifier = modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                itemUi.hashtags?.forEach { topic ->
                    HashtagChip(text = topic)
                }
            }
        }

    }

}

@Preview
@Composable
private fun PreviewLight() {
    FluentyTheme {
        JournalTimelineItem(
            itemUi = JournalItemUi(
                hashtags = persistentListOf("coffee", "routine"),
                topic = "Daily Topic: Daily Life",
                title = "Morning Coffee Routine",
                feedback = "Grammar 95 %",
                moodUi = MoodUi.NEUTRAL,
                recordedAt = Clock.System.now(),
                recordingUi = RecordingUi(
                    durationMillis = 0,
                    amplitudes = persistentListOf(),
                    filePath = null
                ),
                note = null,
                playbackTotalDuration = Duration.ZERO,
                id = 0

            ),
                arrowDirection = ArrowDirection.LEFT,
                onLongClick = {},
        )
    }
}

@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
            JournalTimelineItem(
                itemUi = JournalItemUi(
                    hashtags = persistentListOf("coffee", "routine"),
                    topic = "Daily Topic: Daily Life",
                    title = "Morning Coffee Routine",
                    moodUi = MoodUi.PEACEFUL,
                    feedback = "Grammar 95 %",
                    recordedAt = Clock.System.now(),
                    recordingUi = RecordingUi(
                        durationMillis = 0,
                        amplitudes = persistentListOf(),
                        filePath = null
                    ),
                    note = null,
                    playbackTotalDuration = Duration.ZERO,
                    id = 0
                ),
                arrowDirection = ArrowDirection.LEFT,
                onLongClick = {},
                )
    }
}