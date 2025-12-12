package com.example.studysmartplanner.ui.dashboard.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.studysmartplanner.domain.models.Task
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import com.example.studysmartplanner.ui.tasks.PriorityBadge
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TaskListItem(task: Task) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {

            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )

            Spacer(modifier = Modifier.height(6.dp))

            if (task.dueAt != null) {
                val formatter = DateTimeFormatter.ofPattern("MMM dd • h:mm a")
                val date = Instant.ofEpochMilli(task.dueAt)
                    .atZone(ZoneId.systemDefault())
                    .format(formatter)

                Text(text = date, style = MaterialTheme.typography.bodySmall)
            }

            if (task.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
@Composable
fun TaskItem(
    task: Task,
    onToggleComplete: (Boolean) -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(Modifier.padding(12.dp)) {

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row {
                    Checkbox(
                        checked = task.completed,
                        onCheckedChange = { onToggleComplete(it) }
                    )
                    Text(task.title, style = MaterialTheme.typography.titleMedium)
                }

                PriorityBadge(task.importance)
            }

            Spacer(Modifier.height(6.dp))
            Text(task.description)
        }
    }
}
