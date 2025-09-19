package com.example.maptoinviteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.maptoinviteapp.MapScreenPages.EventMapScreen
import com.example.maptoinviteapp.ViewModel.EventViewModel

class MainActivity : ComponentActivity() {
    private val customerViewModel: EventViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EventMapScreen(customerViewModel)
        }
    }
}

