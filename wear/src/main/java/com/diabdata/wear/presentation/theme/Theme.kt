package com.diabdata.wear.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.wear.compose.material3.ColorScheme
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.MaterialTheme.colorScheme
import androidx.wear.compose.material3.dynamicColorScheme

@Composable
fun DiabDataTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val diabDataColorScheme = ColorScheme(
        primary = Color(0xFF0DAEFF)
    )

    val colorScheme = dynamicColorScheme(context) ?: diabDataColorScheme

    MaterialTheme(
        content = content,
        colorScheme = colorScheme
    )
}
