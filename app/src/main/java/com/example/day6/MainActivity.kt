package com.example.day6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.day6.data.PhotoViewModel
import com.example.day6.ui.screens.ErrorScreen
import com.example.day6.ui.screens.HomeScreen
import com.example.day6.ui.screens.LoadingScreen
import com.example.day6.ui.theme.Day6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Day6Theme {
                val viewModel: PhotoViewModel = viewModel()

                HomeScreen(
                    viewModel.uiState,
                    retryAction = { viewModel.getPhotos() }
                )
            }
        }
    }
}
