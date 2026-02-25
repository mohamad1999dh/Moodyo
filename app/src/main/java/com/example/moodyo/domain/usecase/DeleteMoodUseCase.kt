package com.example.moodyo.domain.usecase

import com.example.moodyo.data.repository.MoodRepository
import javax.inject.Inject

class DeleteMoodUseCase@Inject constructor(
    private val repository: MoodRepository
) {
    suspend operator fun invoke(id: Int) {
        repository.deleteMoodById(id)
    }
}