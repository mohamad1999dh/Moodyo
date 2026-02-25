package com.example.moodyo.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.model.MoodType
import com.example.moodyo.data.model.statistics.StatisticsSummary
import com.example.moodyo.domain.usecase.CalculateFavoriteMoodUseCase
import com.example.moodyo.domain.usecase.CalculateMoodDistributionUseCase
import com.example.moodyo.domain.usecase.CalculateMoodTrendUseCase
import com.example.moodyo.domain.usecase.CalculateStreakUseCase
import com.example.moodyo.domain.usecase.GenerateInsightsUseCase
import com.example.moodyo.domain.usecase.GetAllMoodsUseCase
import com.example.moodyo.domain.usecase.GetMoodsInRangeUseCase
import com.example.moodyo.ui.screens.statistics.StatisticsRange
import com.example.moodyo.ui.screens.statistics.StatisticsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject
import kotlin.math.abs
import kotlin.math.roundToInt

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val getMoodsInRangeUseCase: GetMoodsInRangeUseCase,
    private val getAllMoodsUseCase: GetAllMoodsUseCase,
    private val calculateStreakUseCase: CalculateStreakUseCase,
    private val calculateFavoriteMoodUseCase: CalculateFavoriteMoodUseCase,
    private val calculateMoodDistributionUseCase: CalculateMoodDistributionUseCase,
    private val calculateMoodTrendUseCase: CalculateMoodTrendUseCase,
    private val generateInsightsUseCase: GenerateInsightsUseCase
) : ViewModel() {

    private val _selectedRange = MutableStateFlow(StatisticsRange.Last30Days)
    val selectedRange: StateFlow<StatisticsRange> = _selectedRange.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    private val recentMoodsFlow = getAllMoodsUseCase()
        .mapLatest { moods -> moods.sortedByDescending { it.date }.take(10) }

    val zoneId = ZoneId.systemDefault()

    val refreshNonce = MutableStateFlow(0)

    @OptIn(ExperimentalCoroutinesApi::class)
    private val moodsInRangeFlow = selectedRange.flatMapLatest { range ->
        val epochRange = range.toEpochRange(zoneId)
        if (epochRange != null) {
            getMoodsInRangeUseCase(epochRange.start, epochRange.endInclusive)
        } else {
            getAllMoodsUseCase()
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<StatisticsUiState> =
        combine(
            refreshNonce,
            selectedRange,
            moodsInRangeFlow,
            recentMoodsFlow
        ) { _, range, moods, recent -> Triple(range, moods, recent) }
            .mapLatest { (range, moods, recent) ->
                if (moods.isEmpty()) return@mapLatest StatisticsUiState.Empty

                val epochRange = range.toEpochRange(zoneId)

                val distribution = calculateMoodDistributionUseCase(epochRange)
                val trendRange = epochRange ?: run {
                    // AllTime: اگر رینج نداری، از اولین تا آخرین مود ثبت‌شده بساز
                    val start = moods.minOfOrNull { it.date } ?: 0L
                    val end = moods.maxOfOrNull { it.date } ?: start
                    start..end
                }
                val trend = calculateMoodTrendUseCase(trendRange)
                val nowMillis = LocalDate.now(zoneId)
                    .atStartOfDay(zoneId)
                    .toInstant()
                    .toEpochMilli()

                val streak = calculateStreakUseCase(
                    referenceTime = nowMillis,
                    range = epochRange
                )
                val favoriteMood = calculateFavoriteMoodUseCase(epochRange)
                val insights = generateInsightsUseCase(epochRange)

                StatisticsUiState.Content(
                    range = range,
                    summary = StatisticsSummary(
                        totalCount = moods.size,
                        totalChangePercent = trend.lastOrNull()?.value,
                        dominantMood = favoriteMood,
                        currentStreak = streak,
                        longestStreak = streak,
                        diversityCount = distribution.size
                    ),
                    distribution = distribution,
                    trend = trend,
                    insights = insights,
                    recent = recent
                )
            }
            .catch { emit(StatisticsUiState.Error(it.message ?: "خطای ناشناخته")) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = StatisticsUiState.Loading
            )

    fun setRange(range: StatisticsRange) {
        _selectedRange.value = range
    }

    fun refresh() {
        refreshNonce.update { it + 1 }
    }
}