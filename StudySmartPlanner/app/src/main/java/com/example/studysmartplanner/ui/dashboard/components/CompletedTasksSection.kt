package com.example.studysmartplanner.ui.tasks

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.studysmartplanner.domain.models.Task
import java.text.SimpleDateFormat
import java.util.*
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompletedTasksScreen(
    navController: NavController,
    viewModel: TaskViewModel = viewModel()
) {
    val tasks by viewModel.tasks.collectAsState()

    val completedTasks = tasks.filter { it.completed }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Completed Tasks") }
            )
        }
    ) { padding ->

        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            if (completedTasks.isEmpty()) {
                Text(
                    "No completed tasks yet.",
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {

                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(completedTasks) { task ->
                        CompletedTaskItem(
                            task = task,
                            onToggle = { checked ->
                                viewModel.updateTask(task.copy(completed = checked))
                            }
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = { viewModel.clearCompletedTasks() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF9A9A))
                ) {
                    Text("Clear Completed")
                }
            }
        }
    }
}

@Composable
fun CompletedTaskItem(
    task: Task,
    onToggle: (Boolean) -> Unit
) {
    Card(
        Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(Modifier.weight(1f)) {
                Text(task.title, style = MaterialTheme.typography.titleMedium)
                if (task.dueAt != null) {
                    Text(
                        "Due: " + viewModelFormattedDate(task.dueAt!!),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Checkbox(
                checked = task.completed,
                onCheckedChange = onToggle
            )
        }
    }
}


fun viewModelFormattedDate(millis: Long): String {
    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return sdf.format(Date(millis))
}
