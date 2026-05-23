package com.example.mytasks.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColors = lightColorScheme(
    primary = Color(0xFF1976D2),
    secondary = Color(0xFF26A69A),
    tertiary = Color(0xFFFF9800)
)

@Composable
fun MyTasksTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = AppColors,
        content = content
    )
}