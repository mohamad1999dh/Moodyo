package com.example.moodyo.domain.usecase

import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.repository.MoodRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMoodForDayUseCase @Inject constructor(
    private val repository: MoodRepository
) {
    operator fun invoke(dayStart: Long): Flow<MoodEntry?> {
        return repository.getMoodForDay(dayStart)
    }
}