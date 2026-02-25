package com.example.moodyo.ui.screens.statistics

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Leaderboard
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.moodyo.R
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.model.MoodType
import com.example.moodyo.data.model.statistics.InsightItem
import com.example.moodyo.data.model.statistics.MoodDistributionSlice
import com.example.moodyo.data.model.statistics.MoodTrendPoint
import com.example.moodyo.data.model.statistics.StatisticsSummary
import com.example.moodyo.ui.components.AppTopBar
import com.example.moodyo.ui.components.EmptyStateView
import com.example.moodyo.ui.theme.Typography
import com.example.moodyo.viewmodel.StatisticsViewModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun StatisticsScreen(
    navController: NavController,
    viewModel: StatisticsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val range by viewModel.selectedRange.collectAsState()
    val listState = rememberLazyListState()
    val haptics = LocalHapticFeedback.current

    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.statistics)
            )
        }
    ) { paddingValues ->
        when (val state = uiState) {
            StatisticsUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            StatisticsUiState.Empty -> {
                EmptyStateView(
                    title = stringResource(R.string.empty_state_statistics)
                )
            }


            is StatisticsUiState.Content -> {
                val accentColor by animateColorAsState(
                    targetValue = state.summary.dominantMood
                        ?.let { Color(android.graphics.Color.parseColor(it.colorHex)).copy(alpha = 0.06f) }
                        ?: MaterialTheme.colorScheme.background,
                    label = "statsBgAnim"
                )

                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .background(accentColor)
                        .padding(paddingValues)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        StatisticsRangeRow(
                            selected = range,
                            onSelect = {
                                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                viewModel.setRange(it)
                            }
                        )
                    }

                    item { Spacer(modifier = Modifier.height(10.dp)) }

                    item { MetricsSection(state.summary) }

                    if (state.distribution.isNotEmpty()) {
                        item { Spacer(modifier = Modifier.height(16.dp)) }
                        item { MoodDistributionCard(state.distribution) }
                        item { Spacer(modifier = Modifier.height(16.dp)) }
                        item {
                            MoodDistributionPieChart(
                                slices = state.distribution,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)
                            )
                        }
                    }

                    if (state.trend.isNotEmpty()) {
                        item { Spacer(modifier = Modifier.height(16.dp)) }
                        item { TrendChartCard(state.trend) }
                    }

                    if (state.insights.isNotEmpty()) {
                        item { Spacer(modifier = Modifier.height(16.dp)) }
                        item { InsightsSection(state.insights) }
                    }

                    if (state.recent.isNotEmpty()) {
                        item { Spacer(modifier = Modifier.height(12.dp)) }
                        recentMoodsSection(state.recent)
                    }
                }
            }

            is StatisticsUiState.Error -> ErrorState(
                message = state.message,
                onRetry = { viewModel.refresh() },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
private fun LazyListScope.recentMoodsSection(recent: List<MoodEntry>) {
    item {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.End
        ) {
            Text(stringResource(R.string.recent_moods), style = Typography.h1)
        }
    }
    items(
        items = recent,
        key = { it.id }
    ) { mood ->
        RecentMoodCard(mood = mood)
        Spacer(modifier = Modifier.height(8.dp))
    }
}


@Composable
private fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.error_generic),
            style = Typography.h2
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text(
                stringResource(R.string.try_again),
                style = Typography.h2
            )
        }
    }
}

