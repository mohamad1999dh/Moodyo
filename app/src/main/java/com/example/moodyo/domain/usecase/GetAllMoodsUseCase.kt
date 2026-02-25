package com.example.moodyo.domain.usecase

import com.example.moodyo.data.local.MoodEntry
import com.example.moodyo.data.repository.MoodRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllMoodsUseCase @Inject constructor(
    private val repository: MoodRepository
){
    operator fun invoke(): Flow<List<MoodEntry>> = repository.getAllMoods()

}