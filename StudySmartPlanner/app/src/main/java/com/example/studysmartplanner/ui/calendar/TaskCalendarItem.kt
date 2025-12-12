package com.example.studysmartplanner.ui.calendar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studysmartplanner.domain.models.Task
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TaskCalendarItem(task: Task, onClick: (() -> Unit)? = null) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(text = task.title, style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            Text(text = task.description, style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(6.dp))
            Text(text = "Due: ${formatDate(task.dueAt)}")
            Spacer(Modifier.height(4.dp))
            Text(text = getTimeRemaining(task.dueAt))
        }
    }
}

fun getTimeRemaining(dueAt: Long?): String {
    if (dueAt == null) return "No due date"

    val now = System.currentTimeMillis()
    val diff = dueAt - now

    if (diff < 0) {
        val hours = (-diff) / (1000 * 60 * 60)
        return "Overdue by ${hours}h"
    }

    val days = diff / (1000L * 60 * 60 * 24)
    val hours = (diff / (1000L * 60 * 60)) % 24
    val minutes = (diff / (1000L * 60)) % 60

    return "Due in ${days}d ${hours}h ${minutes}m"
}

fun formatDate(millis: Long?): String {
    if (millis == null) return "No date"
    val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return sdf.format(Date(millis))
}
