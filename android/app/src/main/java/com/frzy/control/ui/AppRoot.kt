package com.frzy.control.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AppRoot() {
    Surface(modifier = Modifier, color = MaterialTheme.colorScheme.background) {
        HomeScreen()
    }
}

@Composable
fun HomeScreen() {
    // Placeholder
}
