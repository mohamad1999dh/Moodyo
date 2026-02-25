package com.example.moodyo.domain.usecase

import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.repository.MoodRepository
import javax.inject.Inject

class InsertMoodUseCase @Inject constructor(
    private val repository: MoodRepository
) {
    suspend operator fun invoke(mood: MoodEntry) {
        repository.insertMood(mood)
    }
}