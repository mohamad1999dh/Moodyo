package com.example.moodyo.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.model.MoodType
import androidx.core.graphics.toColorInt
import com.example.moodyo.R
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.ui.theme.spacing

@Composable
fun HeroHeader(
    modifier: Modifier = Modifier,
    moods: List<MoodEntry>,
    selectedRange: HomeDateRange,
    streak: Int,
    favoriteMood: MoodType?
) {
    val dominantColor = favoriteMood?.let {
        Color(it.colorHex.toColorInt())
    } ?: MaterialTheme.colorScheme.primary

    val gradient = remember(dominantColor) {
        Brush.verticalGradient(
            colors = listOf(
                dominantColor.copy(alpha = 0.85f),
                dominantColor.copy(alpha = 0.55f)
            )
        )
    }

    ElevatedCard(
        modifier = modifier.fillMaxSize(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .padding(androidx.compose.material.MaterialTheme.spacing.biggerMedium),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.range_favorite_mood_title),
                style = Typography.h1,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = favoriteMood?.let { "${it.emoji} ${it.name}" }
                    ?: stringResource(R.string.range_favorite_mood_empty),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(60.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(R.string.mood_count_label),
                        style = Typography.h2,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                    )
                    Text(
                        text = moods.size.toString(),
                        style =  Typography.h2,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(R.string.active_streak_label),
                        style =  Typography.h2,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                    )

                    Text(
                        text = stringResource(R.string.streak_days_value, streak),
                        style = Typography.h2.copy(
                            textDirection = TextDirection.ContentOrRtl
                        ),
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = selectedRange.description,
                style =  Typography.h2,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
            )
        }
    }
}