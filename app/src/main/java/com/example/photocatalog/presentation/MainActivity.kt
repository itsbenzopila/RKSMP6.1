package com.example.photocatalog.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.photocatalog.data.api.RetrofitClient
import com.example.photocatalog.data.repository.PhotoRepositoryImpl
import com.example.photocatalog.domain.usecase.GetPhotosUseCase
import com.example.photocatalog.presentation.navigation.AppNavigation
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val api = RetrofitClient.api
        val repository = PhotoRepositoryImpl(api)
        val getPhotosUseCase = GetPhotosUseCase(repository)

        setContent {
            MaterialTheme {
                AppNavigation(useCase = getPhotosUseCase)
            }
        }
    }
}