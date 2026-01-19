package com.bksd.journal.presentation.model

import androidx.compose.ui.graphics.Color
import com.bksd.core.design_system.theme.Excited25
import com.bksd.core.design_system.theme.Excited35
import com.bksd.core.design_system.theme.Excited80
import com.bksd.core.design_system.theme.Neutral25
import com.bksd.core.design_system.theme.Neutral35
import com.bksd.core.design_system.theme.Neutral80
import com.bksd.core.design_system.theme.Peaceful25
import com.bksd.core.design_system.theme.Peaceful35
import com.bksd.core.design_system.theme.Peaceful80
import com.bksd.core.design_system.theme.Sad25
import com.bksd.core.design_system.theme.Sad35
import com.bksd.core.design_system.theme.Sad80
import com.bksd.core.design_system.theme.Stressed25
import com.bksd.core.design_system.theme.Stressed35
import com.bksd.core.design_system.theme.Stressed80
import com.bksd.core.presentation.util.UiText
import com.bksd.journal.presentation.Res
import com.bksd.journal.presentation.emoji_excited
import com.bksd.journal.presentation.emoji_excited_outline
import com.bksd.journal.presentation.emoji_neutral
import com.bksd.journal.presentation.emoji_neutral_outline
import com.bksd.journal.presentation.emoji_peaceful
import com.bksd.journal.presentation.emoji_peaceful_outline
import com.bksd.journal.presentation.emoji_sad
import com.bksd.journal.presentation.emoji_sad_outline
import com.bksd.journal.presentation.emoji_stressed
import com.bksd.journal.presentation.emoji_stressed_outline
import com.bksd.journal.presentation.excited
import com.bksd.journal.presentation.neutral
import com.bksd.journal.presentation.peaceful
import com.bksd.journal.presentation.sad
import com.bksd.journal.presentation.stressed
import org.jetbrains.compose.resources.DrawableResource

/**
 * Icon resources for a mood, providing both filled and outlined variants.
 */
data class MoodIconSet(
    val fill: DrawableResource,
    val outline: DrawableResource,
)

/**
 * Color palette for a mood with three intensity levels.
 * @property vivid High saturation color for emphasis (e.g., selected state, icons)
 * @property desaturated Medium saturation for secondary elements (e.g., borders, accents)
 * @property faded Low saturation for backgrounds and subtle fills
 */
data class MoodColorSet(
    val vivid: Color,
    val desaturated: Color,
    val faded: Color,
)

/**
 * UI representation of user moods with associated visual assets.
 * Used for mood selection, filtering, and display throughout the app.
 */
enum class MoodUi(
    val iconSet: MoodIconSet,
    val colorSet: MoodColorSet,
    val title: UiText,
) {
    STRESSED(
        iconSet = MoodIconSet(
            fill = Res.drawable.emoji_stressed,
            outline = Res.drawable.emoji_stressed_outline
        ),
        colorSet = MoodColorSet(
            vivid = Stressed80,
            desaturated = Stressed35,
            faded = Stressed25
        ),
        title = UiText.Resource(Res.string.stressed)

    ),
    SAD(
        iconSet = MoodIconSet(
            fill = Res.drawable.emoji_sad,
            outline = Res.drawable.emoji_sad_outline
        ),
        colorSet = MoodColorSet(
            vivid = Sad80,
            desaturated = Sad35,
            faded = Sad25
        ),
        title = UiText.Resource(Res.string.sad)
    ),
    NEUTRAL(
        iconSet = MoodIconSet(
            fill = Res.drawable.emoji_neutral,
            outline = Res.drawable.emoji_neutral_outline
        ),
        colorSet = MoodColorSet(
            vivid = Neutral80,
            desaturated = Neutral35,
            faded = Neutral25
        ),
        title = UiText.Resource(Res.string.neutral)
    ),
    PEACEFUL(
        iconSet = MoodIconSet(
            fill = Res.drawable.emoji_peaceful,
            outline = Res.drawable.emoji_peaceful_outline
        ),
        colorSet = MoodColorSet(
            vivid = Peaceful80,
            desaturated = Peaceful35,
            faded = Peaceful25
        ),
        title = UiText.Resource(Res.string.peaceful)
    ),
    EXCITED(
        iconSet = MoodIconSet(
            fill = Res.drawable.emoji_excited,
            outline = Res.drawable.emoji_excited_outline
        ),
        colorSet = MoodColorSet(
            vivid = Excited80,
            desaturated = Excited35,
            faded = Excited25
        ),
        title = UiText.Resource(Res.string.excited)
    );

    companion object {
        /**
         * Returns moods ordered from negative to positive sentiment.
         */
        val orderedBySentiment: List<MoodUi>
            get() = listOf(STRESSED, SAD, NEUTRAL, PEACEFUL, EXCITED)
    }
}