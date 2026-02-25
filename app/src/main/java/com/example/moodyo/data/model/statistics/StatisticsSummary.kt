package com.example.moodyo.data.model.statistics

import com.example.moodyo.data.model.MoodType

data class StatisticsSummary(
    val totalCount: Int,
    val totalChangePercent: Int?,
    val dominantMood: MoodType?,
    val currentStreak: Int,
    val longestStreak: Int,
    val diversityCount: Int
)
