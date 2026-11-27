package com.example.vladislav.androidstudy.compose.wellnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.vladislav.androidstudy.compose.wellnessapp.ui.theme.AndroidStudyTheme

/**
 * Entry-point [ComponentActivity] for the Wellness App.
 *
 * Initializes the Edge-to-Edge mode and sets up the root UI tree:
 * [AndroidStudyTheme] → [Scaffold] → [Surface] → [WellnessScreen].
 *
 * @see [Google's State in Jetpack Compose](https://developer.android.com/codelabs/jetpack-compose-state)
 */
class WellnessAppActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidStudyTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        WellnessScreen()
                    }
                }
            }
        }
    }
}