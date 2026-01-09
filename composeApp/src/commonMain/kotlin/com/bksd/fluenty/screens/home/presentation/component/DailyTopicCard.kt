package com.bksd.fluenty.screens.home.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.bksd.core.design_system.component.HashtagChip
import com.bksd.core.design_system.component.divider.FluentyDivider
import com.bksd.core.design_system.theme.FluentyTheme
import com.bksd.core.design_system.theme.bgCardDaily
import com.bksd.core.design_system.theme.primary90
import com.bksd.core.design_system.theme.primary95
import kotlinx.collections.immutable.persistentListOf

@Composable
fun DailyTopicCard(
    topic: com.bksd.fluenty.screens.home.presentation.DailySpeakingTopic,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(360.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(3.dp, MaterialTheme.colorScheme.primary),
        colors = CardDefaults.cardColors()
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = topic.imageUrl,
                contentDescription = topic.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.bgCardDaily)
                    .padding(24.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                    ),
                   border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary90)
                ) {
                    Text(
                        text = topic.subtitle.uppercase(),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White,
                    )
                }

                Column(
                    modifier = Modifier
                        .wrapContentSize()
                ){
                    Text(
                        text = topic.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary95,
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = topic.subtitle.uppercase(),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )

                    FluentyDivider(modifier = Modifier.padding(vertical = 16.dp))

                    topic.prompt?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.background,
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    FlowRow (
                        modifier = Modifier
                            .height(IntrinsicSize.Min)
                            .padding(horizontal = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        topic.tags.forEach { tag ->
                            HashtagChip(
                                text = tag
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DailyChallengeCardLightPreview() {
    FluentyTheme {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.DailyTopicCard(
            topic = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.DailySpeakingTopic(
                id = "1",
                title = "City Travel",
                subtitle = "Daily Topic",
                imageUrl = "https://picsum.photos/200/300",
                prompt = "Describe your last trip to a new city...",
                tags = persistentListOf("travel", "past_tense", "adjectives")
            ),
            onClick = {}
        )
    }
}
@Preview(showBackground = true)
@Composable
private fun DailyChallengeCardDarkPreview() {
    FluentyTheme(darkTheme = true) {
        _root_ide_package_.com.bksd.fluenty.screens.home.presentation.component.DailyTopicCard(
            topic = _root_ide_package_.com.bksd.fluenty.screens.home.presentation.DailySpeakingTopic(
                id = "1",
                title = "City Travel",
                subtitle = "Daily Topic",
                imageUrl = "https://picsum.photos/200/300",
                prompt = "Describe your last trip to a new city...",
                tags = persistentListOf("travel", "past_tense", "adjectives")
            ),
            onClick = {}
        )
    }
}