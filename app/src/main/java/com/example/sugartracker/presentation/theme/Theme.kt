package com.example.sugartracker.presentation.theme

import androidx.compose.runtime.Composable
import androidx.wear.compose.material.MaterialTheme

@Composable
fun SugarTrackerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colors = wearColorPalette,
        // typography = Typography,
        // shapes = Shapes,
        content = content
    )
}
