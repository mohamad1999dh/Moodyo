package com.example.moodyo.domain.usecase

import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.repository.MoodRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMoodsInRangeUseCase @Inject constructor(
    private val repository: MoodRepository
) {

    operator fun invoke(start: Long, end: Long): Flow<List<MoodEntry>> =
        repository.getMoodsBetween(start, end)
}