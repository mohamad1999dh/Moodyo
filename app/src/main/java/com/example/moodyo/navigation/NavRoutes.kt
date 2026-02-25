package com.example.moodyo.navigation

sealed class NavRoutes(val route: String) {
    data object Splash : NavRoutes("splash_screen")

    data object HOME : NavRoutes("home")

    data object AddMood : NavRoutes("add_mood")
    data object Statistics : NavRoutes("statistics")
}