package com.example.studysmartplanner.ui.tasks

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studysmartplanner.domain.models.Task
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.ZoneId
import java.util.*

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun OverdueTaskItem(
    task: Task,
    onDelete: (Task) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    task.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Row {
                    // ⭐ Priority Badge
                    PriorityBadge(task.importance)

                    Spacer(modifier = Modifier.width(10.dp))

                    // 🗑️ DELETE BUTTON
                    IconButton(onClick = { onDelete(task) }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete Task"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            task.dueAt?.let {
                val date = Instant.ofEpochMilli(it)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate()
                Text("Due: $date", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}


/* --- SHARED LOGIC (same as calendar screen) --- */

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
