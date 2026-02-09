package com.example.day6.network

import com.example.day6.data.Photo
import kotlinx.coroutines.delay

interface PhotosRepository {
    suspend fun getPhotos(): List<Photo>
}

class MockPhotoRepository: PhotosRepository {
    override suspend fun getPhotos(): List<Photo> {
        delay(2000L);

        return listOf(
            Photo("1", "https://picsum.photos/400/400"),
            Photo("2", "https://picsum.photos/400/401"),
            Photo("3", "https://picsum.photos/400/402"),
            Photo("4", "https://picsum.photos/400/403"),
            Photo("5", "https://picsum.photos/400/404"),
            Photo("6", "https://picsum.photos/400/405"),
        )
    }
}