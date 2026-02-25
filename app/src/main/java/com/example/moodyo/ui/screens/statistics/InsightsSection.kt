package com.example.moodyo.ui.screens.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.example.moodyo.R
import com.example.moodyo.data.model.statistics.InsightItem
import com.example.moodyo.ui.theme.Typography
import kotlin.collections.forEach

@Composable
fun InsightsSection(insights: List<InsightItem>) {
    if (insights.isEmpty()) return
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                stringResource(R.string.statistics_insights_title),
                style = Typography.h1
            )
            insights.forEach { insight ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(insight.emoji, style = Typography.h3.copy(textDirection = TextDirection.ContentOrRtl))
                    Column(
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(insight.title, style = Typography.h3.copy(textDirection = TextDirection.ContentOrRtl))
                        Text(insight.description, style = Typography.h3.copy(textDirection = TextDirection.ContentOrRtl))
                    }
                }
            }
        }
    }
}