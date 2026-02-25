package com.example.moodyo.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.domain.usecase.GetMoodForDayUseCase
import com.example.moodyo.domain.usecase.InsertMoodUseCase
import com.example.moodyo.ui.screens.addmood.InsertMoodResult
import com.example.moodyo.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class AddMoodViewModel @Inject constructor(
    private val insertMoodUc: InsertMoodUseCase,
    private val getMoodForDayUc: GetMoodForDayUseCase
) : ViewModel() {
    private val todayStartMillis: Long by lazy { DateUtils.todayStartMillis() }

    val todayMood: StateFlow<MoodEntry?> =
        getMoodForDayUc(todayStartMillis).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = null
        )

    private val _insertMoodResult =
        MutableSharedFlow<InsertMoodResult>(replay = 0, extraBufferCapacity = 1)
    val insertMoodResult = _insertMoodResult.asSharedFlow()

    private val _isSaving = MutableStateFlow(false)
    val isSaving: StateFlow<Boolean> = _isSaving

    fun insertMood(mood: MoodEntry) {
        val existingMood = todayMood.value
        if (existingMood != null && mood.id != existingMood.id) {
            viewModelScope.launch {
                _insertMoodResult.emit(InsertMoodResult.DuplicateForToday(existingMood))
            }
            return
        }

        viewModelScope.launch {
            try {
                _isSaving.value = true

                val normalized = if (existingMood == null) {
                    mood.copy(id = 0, date = todayStartMillis)
                } else {
                    mood.copy(id = existingMood.id, date = existingMood.date)
                }

                insertMoodUc(normalized)

                _insertMoodResult.emit(
                    if (existingMood == null)
                        InsertMoodResult.Created(normalized)
                    else
                        InsertMoodResult.Updated(normalized)
                )
            } finally {
                _isSaving.value = false
            }
        }
    }
}