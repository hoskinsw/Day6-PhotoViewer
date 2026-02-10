package com.example.day6.data

import retrofit2.http.GET

interface PhotoApiService {
    @GET("photos")
    suspend fun getPhotos(): List<Photo>
}