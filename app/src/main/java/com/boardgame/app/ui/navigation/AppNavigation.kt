package com.boardgame.app.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.boardgame.app.ui.screens.HomeScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
}

@Composable
fun AppNavigation(innerPadding: PaddingValues = PaddingValues()) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(innerPadding = innerPadding)
        }
    }
}
