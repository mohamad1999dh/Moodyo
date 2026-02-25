package com.example.moodyo.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.data.model.MoodType

@Composable
fun MoodMetricsRow(
    modifier: Modifier = Modifier,
    totalMoods: Int,
    streak: Int,
    favoriteMood: MoodType?
) {
    Row(
        modifier = modifier.fillMaxWidth() .height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        MetricCard(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            title = stringResource(R.string.metric_total_title),
            value = totalMoods.toString()
        )
        MetricCard(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            title = stringResource(R.string.metric_favorite_title),
            value = favoriteMood?.emoji ?: "—",
            subtitle = favoriteMood?.name ?: stringResource(R.string.metric_unknown_subtitle)
        )
        MetricCard(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            title = stringResource(R.string.metric_streak_title),
            value = streak.toString(),
            subtitle = stringResource(R.string.day)
        )
    }
}