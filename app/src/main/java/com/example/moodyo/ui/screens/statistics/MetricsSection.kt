package com.example.moodyo.ui.screens.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddChart
import androidx.compose.material.icons.filled.AssistantPhoto
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.data.model.statistics.StatisticsSummary

@Composable
fun MetricsSection(summary: StatisticsSummary) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatisticMetricCard(
                title = stringResource(R.string.metric_total_title),
                value = summary.totalCount.toString(),
                icon = Icons.Filled.Tag,
                modifier = Modifier.weight(1f)
            )
            StatisticMetricCard(
                title = stringResource(R.string.metric_favorite_title),
                value = summary.dominantMood?.let { "${it.emoji} ${it.name}" } ?: "—",
                icon = Icons.Filled.AddChart,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatisticMetricCard(
                title = stringResource(R.string.active_streak_label),
                value = stringResource(R.string.streak_days_value , summary.currentStreak),
                icon = Icons.Filled.AssistantPhoto,
                modifier = Modifier.weight(1f)
            )
            StatisticMetricCard(
                title = stringResource(R.string.best_streak_label),
                value = stringResource(R.string.streak_days_value , summary.longestStreak),
                icon = Icons.Filled.Whatshot,
                modifier = Modifier.weight(1f)
            )
        }

        StatisticMetricCard(
            title = stringResource(R.string.insight_variety_title),
            value = summary.diversityCount.toString(),
            icon = Icons.Outlined.Insights,
            modifier = Modifier.fillMaxWidth()
        )
    }
}