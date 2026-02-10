package com.example.day6.network

import com.example.day6.data.Photo
import com.example.day6.data.PhotoApi

class NetworkPhotosRespository: PhotosRepository {
    override suspend fun getPhotos(): List<Photo> {
        return PhotoApi.retrofitService.getPhotos()
    }
}