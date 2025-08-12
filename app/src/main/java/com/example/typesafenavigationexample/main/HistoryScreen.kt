package com.example.typesafenavigationexample.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HistoryScreen() {
    Column {
        Text(text = "History Screen", modifier = Modifier.fillMaxSize())
    }
}