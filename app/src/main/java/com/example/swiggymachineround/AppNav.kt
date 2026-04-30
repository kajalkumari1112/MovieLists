package com.example.swiggymachineround

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.swiggymachineround.presentation.ui.DetailScreen
import com.example.swiggymachineround.presentation.ui.HomeScreen

@Composable
fun AppNav(modifier: Modifier) {

    val navController = rememberNavController()
    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen(modifier, navigateToDetail = { imdbId -> navController.navigate("detail/$imdbId")})
        }

        composable("detail/{imdbId}",
            arguments = listOf(navArgument("imdbId"){ type = NavType.StringType})) { backStackEntry ->
            val imdbId = backStackEntry.arguments?.getString("imdbId")
            if(!imdbId.isNullOrEmpty()) {
                DetailScreen(modifier, imdbId = imdbId, navigateBack = {navController.popBackStack()})
            }
        }
    }

}