package com.example.moodyo.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.domain.usecase.CalculateFavoriteMoodUseCase
import com.example.moodyo.domain.usecase.CalculateStreakUseCase
import com.example.moodyo.domain.usecase.DeleteMoodUseCase
import com.example.moodyo.domain.usecase.GetAllMoodsUseCase
import com.example.moodyo.domain.usecase.GetMoodsInRangeUseCase
import com.example.moodyo.ui.screens.home.HomeDateRange
import com.example.moodyo.ui.screens.home.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.mapLatest


@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getMoodsInRangeUc: GetMoodsInRangeUseCase,
    private val deleteMoodUc: DeleteMoodUseCase,
    private val calculateStreakUc: CalculateStreakUseCase,
    private val calculateFavoriteMoodUc: CalculateFavoriteMoodUseCase
) : ViewModel() {

    private val _selectedRange = MutableStateFlow(HomeDateRange.Last7Days)
    val selectedRange: StateFlow<HomeDateRange> = _selectedRange.asStateFlow()

    fun onDateRangeSelected(range: HomeDateRange) {
        _selectedRange.value = range
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private val moodsFlow: Flow<List<MoodEntry>> =
        _selectedRange.flatMapLatest { range ->
            getMoodsInRangeUc(
                start = range.startProvider(),
                end = range.endProvider()
            )
        }

    @OptIn(ExperimentalCoroutinesApi::class)
    val homeUiState: StateFlow<HomeUiState> =
        combine(moodsFlow, _selectedRange) { moods, range -> moods to range }
            .mapLatest { (moods, range) ->
                if (moods.isEmpty()) {
                    HomeUiState.Empty
                } else {

                    val bounds: ClosedRange<Long> =
                        range.startProvider()..range.endProvider()
                    val streak = calculateStreakUc()
                    val favoriteMood = calculateFavoriteMoodUc(bounds)

                    HomeUiState.Content(
                        moods = moods,
                        filteredMoods = moods,          // اگر لیست کامل دیگری داری اینجا جایگزین کن
                        selectedRange = range,
                        streak = streak,
                        favoriteMood = favoriteMood
                    )
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = HomeUiState.Loading
            )

    fun deleteMood(mood: MoodEntry) {
        viewModelScope.launch {
            deleteMoodUc(mood.id)
        }
    }
}