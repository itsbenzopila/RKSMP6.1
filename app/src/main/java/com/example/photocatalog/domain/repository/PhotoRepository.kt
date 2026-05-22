package com.example.photocatalog.domain.repository

import com.example.photocatalog.domain.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(page: Int, limit: Int): Result<List<Photo>>
}