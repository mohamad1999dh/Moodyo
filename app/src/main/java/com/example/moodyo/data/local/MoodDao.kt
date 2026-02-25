package com.example.moodyo.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMood(mood: MoodEntry)

    @Query("SELECT * FROM mood_entries ORDER BY date DESC")
    fun getAllMoods(): Flow<List<MoodEntry>>

    @Query("SELECT * FROM mood_entries ORDER BY date DESC")
    suspend fun getAllMoodsSnapshot(): List<MoodEntry>

    @Query("SELECT * FROM mood_entries WHERE date = :dayStart LIMIT 1")
    fun getMoodForDay(dayStart: Long): Flow<MoodEntry?>

    @Query("""
    SELECT * FROM mood_entries 
    WHERE date BETWEEN :start AND :end 
    ORDER BY date DESC
""")
    fun getMoodsBetween(start: Long, end: Long): Flow<List<MoodEntry>>

    @Query("""
    SELECT * FROM mood_entries
    WHERE date BETWEEN :start AND :end
    ORDER BY date DESC
""")
    suspend fun getMoodsBetweenSnapshot(start: Long, end: Long): List<MoodEntry>

    @Query("DELETE FROM mood_entries WHERE id = :id")
    suspend fun deleteMoodById(id: Int)

    @Query("DELETE FROM mood_entries")
    suspend fun clearAll()
}