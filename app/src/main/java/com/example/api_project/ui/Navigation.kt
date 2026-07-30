package com.example.api_project.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun VinylApp() {
    val navController = rememberNavController()
    val viewModel: VinylViewModel = viewModel()

    NavHost(navController = navController, startDestination = "main_screen") {
        composable("main_screen") {
            MainScreen(
                viewModel = viewModel,
                onAlbumClick = { album ->
                    viewModel.selectAlbum(album)
                    navController.navigate("detail_screen")
                }
            )
        }
        composable("detail_screen") {
            DetailScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
