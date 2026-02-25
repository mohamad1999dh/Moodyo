package com.example.moodyo.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.moodyo.ui.screens.addmood.AddMoodScreen
import com.example.moodyo.ui.screens.home.HomeScreen
import com.example.moodyo.ui.screens.splash.SplashScreen
import com.example.moodyo.ui.screens.statistics.StatisticsScreen
import com.google.accompanist.navigation.animation.AnimatedNavHost

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun MoodyoNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    AnimatedNavHost(
        modifier = modifier,
        navController = navController,
        startDestination = NavRoutes.Splash.route,
        enterTransition = {
            slideInHorizontally(initialOffsetX = { it / 2 }) + fadeIn(tween(400))
        },
        exitTransition = {
            slideOutHorizontally(targetOffsetX = { -it / 3 }) + fadeOut(tween(300))
        },
        popEnterTransition = {
            slideInHorizontally(initialOffsetX = { -it / 2 }) + fadeIn(tween(350))
        },
        popExitTransition = {
            slideOutHorizontally(targetOffsetX = { it / 3 }) + fadeOut(tween(250))
        }
    ) {
        composable(NavRoutes.Splash.route) { SplashScreen(navController) }
        composable(NavRoutes.HOME.route) { HomeScreen(navController) }
        composable(NavRoutes.AddMood.route) { AddMoodScreen(navController) }
        composable(NavRoutes.Statistics.route) { StatisticsScreen(navController) }
    }
}