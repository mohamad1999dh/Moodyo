package com.example.moodyo.ui.screens.statistics

import android.content.res.Resources
import com.example.moodyo.R
import com.example.moodyo.domain.InsightStrings

class InsightStringsImpl(
    private val resources: Resources
) : InsightStrings {

    override val favoriteTitle: String =
        resources.getString(R.string.insight_favorite_title)

    override fun favoriteDescription(moodName: String): String =
        resources.getString(R.string.insight_favorite_description, moodName)

    override val streakTitle: String =
        resources.getString(R.string.insight_streak_title)

    override fun streakDescription(days: Int): String =
        resources.getString(R.string.insight_streak_description, days)

    override val emptyTitle: String =
        resources.getString(R.string.insight_empty_title)

    override val emptyDescription: String =
        resources.getString(R.string.insight_empty_description)
}