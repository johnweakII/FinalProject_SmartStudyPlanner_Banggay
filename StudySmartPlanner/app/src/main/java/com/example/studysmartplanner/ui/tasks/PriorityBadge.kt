package com.example.studysmartplanner.ui.tasks

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color

/**
 * Priority system A: 1 = Low, 2 = Medium, 3 = High
 */
@Composable
fun PriorityBadge(importance: Int, modifier: Modifier = Modifier) {
    val color = when {
        importance >= 3 -> Color(0xFFFF6B6B)   // High - Red
        importance == 2 -> Color(0xFFFFA94D)   // Medium - Orange
        else -> Color(0xFF51CF66)              // Low - Green
    }

    Box(
        modifier = modifier
            .size(12.dp)
            .background(color = color, shape = CircleShape)
    )
}
