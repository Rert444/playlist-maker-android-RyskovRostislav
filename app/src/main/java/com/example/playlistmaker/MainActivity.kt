package com.example.playlistmaker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.google.gson.Gson
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val searchViewModel: SearchViewModel = koinViewModel()
            val gson = Gson()

            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                PlaylistHost(
                    modifier = Modifier.padding(innerPadding),
                    navController = navController,
                    searchViewModel = searchViewModel,
                    gson = gson
                )
            }
        }
    }
}