package com.example.studysmartplanner.ui.tasks

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.studysmartplanner.domain.models.Task
import com.example.studysmartplanner.util.AlarmScheduler
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Calendar
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddEditTaskScreen(
    navController: NavController,
    taskId: String?,
    viewModel: TaskViewModel = viewModel()
) {
    val scope = rememberCoroutineScope()
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var importance by remember { mutableStateOf(1) }
    var courseName by remember { mutableStateOf("") }
    var dueAt by remember { mutableStateOf<Long?>(null) }
    var loading by remember { mutableStateOf(false) }
    var courseError by remember { mutableStateOf(false) }

    val context = LocalContext.current

    LaunchedEffect(taskId) {
        if (!taskId.isNullOrEmpty()) {
            loading = true
            viewModel.getTaskById(taskId)?.let {
                title = it.title
                description = it.description
                importance = it.importance
                dueAt = it.dueAt
                courseName = it.courseName ?: ""
                it.dueAt?.let { ms -> viewModel.updateDueDate(ms) }
            }
            loading = false
        } else viewModel.updateDueDate(null)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (taskId == null) "Add Task" else "Edit Task") }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(padding)
        ) {

            // Title Field
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            // Description Field
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(Modifier.height(12.dp))

            // Course Field (REQUIRED)
            OutlinedTextField(
                value = courseName,
                onValueChange = {
                    courseName = it
                    courseError = it.isBlank()
                },
                label = { Text("Course") },
                modifier = Modifier.fillMaxWidth(),
                isError = courseError
            )

            if (courseError) {
                Text(
                    text = "Course name is required",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            // Date & Time Picker Button
            Button(onClick = {
                val now = Calendar.getInstance()
                DatePickerDialog(
                    context,
                    { _, year, month, dayOfMonth ->
                        TimePickerDialog(
                            context,
                            { _, hourOfDay, minute ->
                                val cal = Calendar.getInstance()
                                cal.set(year, month, dayOfMonth, hourOfDay, minute, 0)
                                dueAt = cal.timeInMillis
                                viewModel.updateDueDate(dueAt)
                            },
                            now.get(Calendar.HOUR_OF_DAY),
                            now.get(Calendar.MINUTE),
                            false
                        ).show()
                    },
                    now.get(Calendar.YEAR),
                    now.get(Calendar.MONTH),
                    now.get(Calendar.DAY_OF_MONTH)
                ).show()
            }, modifier = Modifier.fillMaxWidth()) {
                Text(
                    if (dueAt == null) "Select Due Date & Time" else {
                        val formatted = Instant.ofEpochMilli(dueAt!!)
                            .atZone(ZoneId.systemDefault())
                            .format(DateTimeFormatter.ofPattern("MMM d, yyyy • h:mm a"))
                        "Due: $formatted"
                    }
                )
            }

            Spacer(Modifier.height(16.dp))

            // Importance Slider
            Text("Importance (1 = Low, 3 = High): $importance")
            Slider(
                value = importance.toFloat(),
                onValueChange = { importance = it.toInt() },
                valueRange = 1f..3f,
                steps = 1
            )

            Spacer(Modifier.height(20.dp))

            // Save/Create Button
            Button(
                onClick = {
                    if (courseName.isBlank()) {
                        courseError = true
                        return@Button
                    }

                    val task = Task(
                        id = taskId ?: UUID.randomUUID().toString(),
                        title = title,
                        description = description,
                        dueAt = dueAt,
                        completed = false,
                        importance = importance,
                        userId = FirebaseAuth.getInstance().currentUser!!.uid,
                        courseName = courseName
                    )

                    loading = true
                    scope.launch {
                        if (taskId == null) viewModel.addTask(task) else viewModel.updateTask(task)

                        // 🔔 Schedule notifications
                        if (dueAt != null) {
                            AlarmScheduler.scheduleTaskReminder(context, task.id, task.title, dueAt!!)
                            AlarmScheduler.scheduleDueNotification(context, task.id, task.title, dueAt!!)
                        }

                        loading = false
                        navController.popBackStack()
                    }
                }
                ,
                enabled = title.isNotBlank() && courseName.isNotBlank() && !loading,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (loading) CircularProgressIndicator(Modifier.size(18.dp)) else Icon(Icons.Default.Save, null)
                Spacer(Modifier.width(8.dp))
                Text(if (taskId == null) "Create" else "Save")
            }
        }
    }
}
