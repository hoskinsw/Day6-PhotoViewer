package com.example.day6.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.day6.network.MockPhotoRepository
import com.example.day6.network.NetworkPhotosRespository
import com.example.day6.network.PhotosRepository
import kotlinx.coroutines.launch
import okio.IOException

sealed interface PhotoUIState {
    data class Success(val photos: List<Photo>): PhotoUIState
    object Error: PhotoUIState
    object Loading: PhotoUIState
}

class PhotoViewModel: ViewModel() {
    var uiState: PhotoUIState by mutableStateOf(PhotoUIState.Loading)
    val repository: PhotosRepository = NetworkPhotosRespository()

    init {
        getPhotos()
    }

    fun getPhotos() {
        viewModelScope.launch {
            uiState = PhotoUIState.Loading
            try {
                val listResult = repository.getPhotos()
                uiState = PhotoUIState.Success(listResult)
            } catch(e: IOException) {
                uiState = PhotoUIState.Error
            }
        }
    }
}