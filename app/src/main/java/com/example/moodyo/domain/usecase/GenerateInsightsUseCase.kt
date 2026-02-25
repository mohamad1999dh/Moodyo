package com.example.moodyo.domain.usecase

import com.example.moodyo.data.model.statistics.InsightItem
import com.example.moodyo.domain.InsightStrings
import javax.inject.Inject

class GenerateInsightsUseCase @Inject constructor(
    private val calculateStreak: CalculateStreakUseCase,
    private val favoriteMood: CalculateFavoriteMoodUseCase,
    private val strings: InsightStrings
) {
    suspend operator fun invoke(range: ClosedRange<Long>?): List<InsightItem> {
        val favorite = favoriteMood(range)
        val streak = calculateStreak(range = range)

        val insights = mutableListOf<InsightItem>()
        if (favorite != null) {
            insights += InsightItem(
                title = strings.favoriteTitle,
                description = strings.favoriteDescription(favorite.name),
                emoji = favorite.emoji
            )
        }

        if (streak > 0) {
            insights += InsightItem(
                title = strings.streakTitle,
                description = strings.streakDescription(streak),
                emoji = "🔥"
            )
        }

        if (insights.isEmpty()) {
            insights += InsightItem(
                title = strings.emptyTitle,
                description = strings.emptyDescription,
                emoji = "✨"
            )
        }
        return insights
    }
}