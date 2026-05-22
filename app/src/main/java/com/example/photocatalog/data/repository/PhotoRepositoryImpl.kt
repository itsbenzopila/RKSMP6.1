package com.example.photocatalog.data.repository

import com.example.photocatalog.data.api.PicsumApi
import com.example.photocatalog.domain.model.Photo
import com.example.photocatalog.domain.repository.PhotoRepository

class PhotoRepositoryImpl(private val api: PicsumApi) : PhotoRepository {
    override suspend fun getPhotos(page: Int, limit: Int): Result<List<Photo>> {
        return try {
            val dtoList = api.getPhotos(page, limit)
            Result.success(dtoList.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}