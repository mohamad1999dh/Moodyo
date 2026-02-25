package com.example.moodyo.ui.screens.addmood

import com.example.moodyo.data.local.MoodEntry

sealed interface InsertMoodResult {
    data class Created(val mood: MoodEntry) : InsertMoodResult
    data class Updated(val mood: MoodEntry) : InsertMoodResult
    data class DuplicateForToday(val existingMood: MoodEntry) : InsertMoodResult
}