package com.example.studysmartplanner.ui.tasks

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studysmartplanner.domain.models.Task
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TaskRow(
    task: Task,
    onClick: () -> Unit = {},
    onToggleComplete: (Task) -> Unit = {},
    onDelete: (String) -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(task.title, style = MaterialTheme.typography.titleMedium)

                    // Priority badge
                    PriorityBadge(task.importance)
                }

                Spacer(modifier = Modifier.height(6.dp))

                val dueText = task.dueAt?.let {
                    val dt = Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault())
                    dt.format(DateTimeFormatter.ofPattern("MMM d, yyyy • h:mm a"))
                } ?: "No due date"

                Text("${task.description.take(100)}", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(4.dp))

                Text("Due: $dueText", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }

            Column(horizontalAlignment = Alignment.End) {
                IconButton(onClick = { onToggleComplete(task) }) {
                    Icon(Icons.Filled.Check, contentDescription = "Toggle complete")
                }
                Spacer(modifier = Modifier.height(8.dp))
                TextButton(onClick = { onDelete(task.id) }) {
                    Text("Delete")
                }
            }
        }
    }
}
