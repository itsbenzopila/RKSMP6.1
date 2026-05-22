package com.example.photocatalog.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.usecase.GetPhotosUseCase

sealed class ListUiState {
    object Loading : ListUiState()
    data class Success(val photos: List<Photo>) : ListUiState()
    data class Error(val message: String) : ListUiState()
}

@Composable
fun PhotoListScreen(
    useCase: GetPhotosUseCase,
    onPhotoClick: (Photo) -> Unit
) {
    var uiState by remember { mutableStateOf<ListUiState>(ListUiState.Loading) }

    LaunchedEffect(Unit) {
        loadData(useCase) { newState -> uiState = newState }
    }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(title = { Text("Photos") })
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when (val state = uiState) {
                is ListUiState.Loading -> CircularProgressIndicator()

                is ListUiState.Error -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = state.message, color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = {
                            uiState = ListUiState.Loading
                        }) {
                            Text("Повторить")
                        }
                    }
                }

                is ListUiState.Success -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.photos) { photo ->
                            PhotoCard(photo = photo, onClick = { onPhotoClick(photo) })
                        }
                    }
                }
            }
        }
    }
}

private suspend fun loadData(useCase: GetPhotosUseCase, updateState: (ListUiState) -> Unit) {
    val result = useCase(page = (1..10).random()) // Рандомная страница для разнообразия
    result.onSuccess { photos ->
        updateState(ListUiState.Success(photos))
    }.onFailure { error ->
        updateState(ListUiState.Error(error.localizedMessage ?: "Unknown Error"))
    }
}

@Composable
fun PhotoCard(photo: Photo, onClick: () -> Unit) {
    Card(modifier = Modifier.clickable { onClick() }) {
        Column {
            AsyncImage(
                model = photo.downloadUrl,
                contentDescription = photo.author,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
            )
            Text(
                text = photo.author,
                modifier = Modifier.padding(8.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}