package com.example.moodyo.domain.usecase

import com.example.moodyo.data.model.MoodType
import com.example.moodyo.data.repository.MoodRepository
import javax.inject.Inject

class CalculateFavoriteMoodUseCase @Inject constructor(
    private val repository: MoodRepository
) {
    suspend operator fun invoke(range: ClosedRange<Long>? = null): MoodType? {
        val entries = repository.getAllMoodsSnapshot()
            .filter { range == null || it.date in range }

        if (entries.isEmpty()) return null

        return entries
            .groupingBy { it.moodType }
            .eachCount()
            .maxByOrNull { it.value }
            ?.key
    }
}