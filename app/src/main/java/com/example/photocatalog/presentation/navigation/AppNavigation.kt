package com.example.photocatalog.presentation.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.usecase.GetPhotosUseCase
import com.example.photocatalog.presentation.screens.PhotoDetailScreen
import com.example.photocatalog.presentation.screens.PhotoListScreen

@Composable
fun AppNavigation(useCase: GetPhotosUseCase) {
    val navController = rememberNavController()
    var selectedPhoto by remember { mutableStateOf<Photo?>(null) }

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            PhotoListScreen(
                useCase = useCase,
                onPhotoClick = { photo ->
                    selectedPhoto = photo
                    navController.navigate("detail")
                }
            )
        }

        composable("detail") {
            selectedPhoto?.let { photo ->
                PhotoDetailScreen(
                    photo = photo,
                    onBack = { navController.popBackStack() }
                )
            } ?: run {
                navController.popBackStack()
            }
        }
    }
}