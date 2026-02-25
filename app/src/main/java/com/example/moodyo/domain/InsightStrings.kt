package com.example.moodyo.domain

interface InsightStrings {
    val favoriteTitle: String
    fun favoriteDescription(moodName: String): String

    val streakTitle: String
    fun streakDescription(days: Int): String

    val emptyTitle: String
    val emptyDescription: String
}