package com.example.moodyo.data.model

enum class MoodType(val emoji: String, val colorHex: String, val trendScore: Int) {

    HAPPY("\uD83D\uDE0A", "#FFD54F", 2),
    LOVE("\u2764\uFE0F", "#F06292", 2),
    EXCITED("\uD83E\uDD29", "#BA68C8", 2),

    MOTIVATED("\uD83D\uDCAA", "#FFD54F", 1),
    RELAXED("\uD83D\uDE0C", "#81C784", 1),

    NEUTRAL("\uD83D\uDE10", "#B0BEC5", 0),

    BORED("\uD83E\uDD71", "#A1887F", -1),
    SAD("\uD83D\uDE22", "#64B5F6", -1),
    STRESSED("\uD83D\uDE30", "#4DD0E1", -1),

    ANGRY("\uD83D\uDE21", "#E57373", -2);

    override fun toString(): String = emoji
}

