package com.bksd.fluenty.screens.journal.component.timeline

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.bksd.core.design_system.theme.FluentyTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bksd.core.design_system.component.FluentyExpandableText
import com.bksd.core.design_system.component.HashtagChip
import com.bksd.core.design_system.util.defaultShadow
import com.bksd.fluenty.screens.home.component.AudioPlayer
import com.bksd.fluenty.screens.home.model.MoodUi
import com.bksd.fluenty.screens.home.model.TrackSizeInfo
import com.bksd.fluenty.screens.journal.model.JournalItemUi
import com.bksd.fluenty.screens.journal.preview.PreviewModels
import kotlinx.collections.immutable.toImmutableList
import org.jetbrains.compose.resources.vectorResource
import kotlin.time.ExperimentalTime

@Composable
fun JournalCard(
    journalItemUi: JournalItemUi,
    onTrackSizeAvailable: (TrackSizeInfo) -> Unit,
    onPlayClick: () -> Unit,
    onPauseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier
            .defaultShadow(shape = RoundedCornerShape(8.dp))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = journalItemUi.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Image(
                    imageVector = vectorResource(journalItemUi.mood.iconSet.fill),
                    contentDescription = journalItemUi.title,
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(4.dp)
                        .size(32.dp)
                )
            }

            AudioPlayer(
                moodUi = journalItemUi.mood,
                playbackState = journalItemUi.playbackState,
                playerProgress = { journalItemUi.playbackRatio },
                durationPlayed = journalItemUi.playbackCurrentDuration,
                totalPlaybackDuration = journalItemUi.playbackTotalDuration,
                powerRatios = journalItemUi.amplitudes.toImmutableList(),
                onPlayClick = onPlayClick,
                onPauseClick = onPauseClick,
                onTrackSizeAvailable = onTrackSizeAvailable
            )

            if(!journalItemUi.note.isNullOrBlank()) {
                FluentyExpandableText(journalItemUi.note)
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                journalItemUi.topics.forEach { topic ->
                    HashtagChip(text = topic)
                }
            }
        }
    }
}

@OptIn(ExperimentalTime::class)
@Preview
@Composable
private fun PreviewLight() {
    FluentyTheme {
        JournalCard(
            journalItemUi = PreviewModels.journalItemUi.copy(
                mood = MoodUi.EXCITED
            ),
            onTrackSizeAvailable = {},
            onPauseClick = {},
            onPlayClick = {}
        )
    }
}

@OptIn(ExperimentalTime::class)
@Preview
@Composable
private fun PreviewDark() {
    FluentyTheme(darkTheme = true) {
        JournalCard(
            journalItemUi = PreviewModels.journalItemUi.copy(
                mood = MoodUi.EXCITED
            ),
            onTrackSizeAvailable = {},
            onPauseClick = {},
            onPlayClick = {}
        )
    }
}