package com.example.moodyo.ui.screens.statistics

import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.model.MoodType
import com.example.moodyo.data.model.statistics.InsightItem
import com.example.moodyo.data.model.statistics.MoodDistributionSlice
import com.example.moodyo.data.model.statistics.MoodTrendPoint
import com.example.moodyo.data.model.statistics.StatisticsSummary
import java.time.LocalDate

sealed interface StatisticsUiState {
    data object Loading : StatisticsUiState
    data object Empty : StatisticsUiState
    data class Error(val message: String) : StatisticsUiState

    data class Content(
        val range: StatisticsRange,
        val summary: StatisticsSummary,
        val distribution: List<MoodDistributionSlice>,
        val trend: List<MoodTrendPoint>,
        val insights: List<InsightItem>,
        val recent: List<MoodEntry>
    ) : StatisticsUiState
}