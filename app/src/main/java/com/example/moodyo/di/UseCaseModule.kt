package com.example.moodyo.di

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.example.moodyo.data.repository.MoodRepository
import com.example.moodyo.domain.InsightStrings
import com.example.moodyo.domain.usecase.CalculateFavoriteMoodUseCase
import com.example.moodyo.domain.usecase.CalculateMoodDistributionUseCase
import com.example.moodyo.domain.usecase.CalculateMoodTrendUseCase
import com.example.moodyo.domain.usecase.CalculateStreakUseCase
import com.example.moodyo.domain.usecase.ClearAllMoodsUseCase
import com.example.moodyo.domain.usecase.DeleteMoodUseCase
import com.example.moodyo.domain.usecase.GenerateInsightsUseCase
import com.example.moodyo.domain.usecase.GetAllMoodsUseCase
import com.example.moodyo.domain.usecase.GetMoodForDayUseCase
import com.example.moodyo.domain.usecase.GetMoodsInRangeUseCase
import com.example.moodyo.domain.usecase.InsertMoodUseCase
import com.example.moodyo.ui.screens.statistics.InsightStringsImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetAllMoodsUseCase(repository: MoodRepository) =
        GetAllMoodsUseCase(repository)

    @Provides
    @Singleton
    fun provideCalculateStreakUseCase(repository: MoodRepository) =
        CalculateStreakUseCase(repository)

    @Provides
    @Singleton
    fun provideCalculateFavoriteMoodUseCase(
        repository: MoodRepository
    ) = CalculateFavoriteMoodUseCase(repository)

    @Provides
    fun provideCalculateMoodDistributionUseCase(repository: MoodRepository) =
        CalculateMoodDistributionUseCase(repository)

    @RequiresApi(Build.VERSION_CODES.O)
    @Provides
    fun provideCalculateMoodTrendUseCase(repository: MoodRepository) =
        CalculateMoodTrendUseCase(repository)

    @Provides
    fun provideGenerateInsightsUseCase(
        calculateStreak: CalculateStreakUseCase,
        favoriteMood: CalculateFavoriteMoodUseCase,
        strings: InsightStrings
    ) = GenerateInsightsUseCase(calculateStreak, favoriteMood,strings)

    @Provides
    @Singleton
    fun provideGetMoodForDayUseCase(
        repository: MoodRepository
    ): GetMoodForDayUseCase = GetMoodForDayUseCase(repository)

    @Provides
    @Singleton
    fun provideGetMoodsInRangeUseCase(repository: MoodRepository) =
        GetMoodsInRangeUseCase(repository)

    @Provides
    @Singleton
    fun provideInsertMoodUseCase(repository: MoodRepository) =
        InsertMoodUseCase(repository)

    @Provides
    @Singleton
    fun provideDeleteMoodUseCase(repository: MoodRepository) =
        DeleteMoodUseCase(repository)

    @Provides
    @Singleton
    fun provideClearAllMoodsUseCase(repository: MoodRepository) =
        ClearAllMoodsUseCase(repository)

    @Provides
    @Singleton
    fun provideInsightStrings(
        @ApplicationContext context: Context
    ): InsightStrings = InsightStringsImpl(context.resources)
}