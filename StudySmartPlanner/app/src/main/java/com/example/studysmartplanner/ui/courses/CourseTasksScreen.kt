package com.example.studysmartplanner.ui.courses

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.studysmartplanner.ui.tasks.TaskViewModel
import com.example.studysmartplanner.ui.tasks.PriorityBadge
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CourseTasksScreen(
    navController: NavController,
    courseName: String,
    viewModel: TaskViewModel = viewModel()
) {
    val tasks by viewModel.tasks.collectAsState()
    val now = System.currentTimeMillis()

    // Filter tasks by courseName
    val courseTasks = tasks.filter { it.courseName == courseName }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(courseName) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp)
        ) {
            if (courseTasks.isEmpty()) {
                Text("No tasks under this course.")
                return@Column
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(courseTasks) { task ->
                    // Card for each task
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(Modifier.padding(12.dp)) {

                            // Title + Priority Badge + Checkbox Row
                            Row(
                                Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row {
                                    Checkbox(
                                        checked = task.completed,
                                        onCheckedChange = { isChecked ->
                                            viewModel.toggleCompleted(task, isChecked)
                                        }
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = task.title,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                                        )
                                    )
                                }

                                PriorityBadge(task.importance)
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            // Overdue label
                            if (!task.completed && task.dueAt != null && task.dueAt!! < now) {
                                Text(
                                    text = "Overdue",
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                            }

                            // Due date
                            if (task.dueAt != null) {
                                val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy • h:mm a")
                                val date = Instant.ofEpochMilli(task.dueAt)
                                    .atZone(ZoneId.systemDefault())
                                    .format(formatter)
                                Text(
                                    text = "Due: $date",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            // Description
                            if (task.description.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = task.description,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
