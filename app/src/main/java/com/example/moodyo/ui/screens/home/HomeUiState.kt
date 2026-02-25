package com.example.moodyo.ui.screens.home

import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.model.MoodType

sealed interface HomeUiState {
    object Loading : HomeUiState
    object Empty : HomeUiState
    data class Content(
        val moods: List<MoodEntry>,          // لیست اصلی یا کل snapshot
        val filteredMoods: List<MoodEntry>,  // لیست بر اساس بازه‌ی انتخابی
        val selectedRange: HomeDateRange,    // بازه‌ی فعلی کاربر
        val streak: Int,                     // خروجی CalculateStreakUseCase
        val favoriteMood: MoodType?          // خروجی CalculateFavoriteMoodUseCase
    ) : HomeUiState

    data class Error(val throwable: Throwable) : HomeUiState
}