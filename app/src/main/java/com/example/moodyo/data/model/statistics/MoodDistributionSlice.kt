package com.example.moodyo.data.model.statistics

import com.example.moodyo.data.model.MoodType

data class MoodDistributionSlice(
    val mood: MoodType,
    val count: Int,
    val percent: Float
)
