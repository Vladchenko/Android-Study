package com.example.vladislav.androidstudy.kotlin.study.mvp.presentation

import android.text.Layout
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@Composable
fun ErrorScreen(errorMessage: String) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Error") })
        }
    ) {
        paddingValues ->
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            Text(
                text = errorMessage,
                color = androidx.compose.material.MaterialTheme.colors.error,
                textAlign = TextAlign.Center
            )
        }
    }
}