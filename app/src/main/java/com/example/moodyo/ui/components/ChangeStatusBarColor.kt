@file:Suppress("DEPRECATION")

package com.example.moodyo.ui.components

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.moodyo.navigation.NavRoutes
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.example.moodyo.ui.theme.Purple200


@Composable
fun ChangeStatusBarColor(navController: NavHostController) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val systemUiController =  rememberSystemUiController()



    when (navBackStackEntry?.destination?.route) {
        NavRoutes.Splash.route -> {
            SideEffect {
                systemUiController.isNavigationBarContrastEnforced = false

                systemUiController.setStatusBarColor(
                    color = Purple200
                )
            }
        }
        else -> {
            SideEffect {
                systemUiController.setStatusBarColor(
                    color = Color.White
                )
            }
        }
    }
}