package com.example.gymtracking.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gymtracking.ui.components.Footer
import com.example.gymtracking.ui.screens.Chats
import com.example.gymtracking.ui.screens.ExercisesScreen
import com.example.gymtracking.ui.screens.Stats


@Composable
fun Navigation() {

    Column {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = "exercisesScreen"
        )
        {
            composable("exercisesScreen") {
                ExercisesScreen()
            }
            composable("stats") {
                Stats()
            }
            composable("chat") {
                Chats()
            }
        }
        Footer(navController)
    }
}
