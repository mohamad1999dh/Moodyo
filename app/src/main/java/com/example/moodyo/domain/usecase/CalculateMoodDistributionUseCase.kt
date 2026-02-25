package com.example.moodyo.domain.usecase

import com.example.moodyo.data.model.statistics.MoodDistributionSlice
import com.example.moodyo.data.repository.MoodRepository
import javax.inject.Inject
import kotlin.math.round

class CalculateMoodDistributionUseCase @Inject constructor(
    private val repository: MoodRepository
) {
    suspend operator fun invoke(range: ClosedRange<Long>? = null): List<MoodDistributionSlice> {
        val data = if (range == null) {
            repository.getAllMoodsSnapshot()
        } else {
            repository.getMoodsBetweenSnapshot(range.start, range.endInclusive)
        }
        if (data.isEmpty()) return emptyList()

        val total = data.size.toFloat()
        return data
            .groupingBy { it.moodType }
            .eachCount()
            .map { (mood, count) ->
                MoodDistributionSlice(
                    mood = mood,
                    count = count,
                    percent = round((count / total) * 1000f) / 10f // مثال: 52.3%
                )
            }
            .sortedByDescending { it.count }
    }
}