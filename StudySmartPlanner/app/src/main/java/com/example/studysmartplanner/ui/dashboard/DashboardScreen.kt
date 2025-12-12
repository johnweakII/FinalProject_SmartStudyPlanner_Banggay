package com.example.studysmartplanner.ui.dashboard

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studysmartplanner.domain.models.Task
import com.example.studysmartplanner.R
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import com.example.studysmartplanner.ui.tasks.PriorityBadge
import com.example.studysmartplanner.ui.dashboard.components.TaskItem

import com.example.studysmartplanner.ui.tasks.TaskViewModel

// --------------------------------------------------
// FIXED FILTER FUNCTION (INCLUDES REAL OverDue)
// --------------------------------------------------
@RequiresApi(Build.VERSION_CODES.O)
fun filterTasks(tasks: List<Task>, filter: String): List<Task> {
    val zone = ZoneId.systemDefault()
    val now = LocalDateTime.now(zone)
    val today = now.toLocalDate()

    fun normalize(task: Task): LocalDateTime? {
        val raw = task.dueAt ?: return null

        // AUTO-DETECT SECONDS VS MILLISECONDS
        val millis =
            if (raw < 2_000_000_000L) raw * 1000       // seconds → convert
            else raw                                  // already ms

        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), zone)
    }

    return (
            when (filter) {

                "OverDue" ->
                    tasks.filter { t ->
                        !t.completed &&
                                normalize(t)?.isBefore(now.minusNanos(-1)) == true
                    }

                "Today" ->
                    tasks.filter { t ->
                        !t.completed &&
                                normalize(t)?.toLocalDate() == today
                    }

                "Tomorrow" ->
                    tasks.filter { t ->
                        !t.completed &&
                                normalize(t)?.toLocalDate() == today.plusDays(1)
                    }

                "Next 7 days" ->
                    tasks.filter { t ->
                        !t.completed &&
                                normalize(t)?.toLocalDate()?.let { d ->
                                    !d.isBefore(today) && d.isBefore(today.plusDays(8))
                                } == true
                    }

                else -> tasks.filter { !it.completed }
            }
                // 🔥 Sort by priority: High → Medium → Low
                .sortedByDescending { it.importance }
            )

    }






// --------------------------------------------------
// MAIN DASHBOARD SCREEN
// --------------------------------------------------
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardScreen(
    allTasks: List<Task>,
    onOverdueClick: () -> Unit,
    onAddTask: () -> Unit,
    onCoursesClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onCompletedClick: () -> Unit,

    ) {
    val viewModel: TaskViewModel = viewModel()

    var selectedFilter by remember { mutableStateOf("Today") }
    val filteredTasks = filterTasks(allTasks, selectedFilter)

    val date = LocalDate.now().format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {

        // -------------------------------
        // HEADER
        // -------------------------------
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Home",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = date,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            IconButton(onClick = onSettingsClick) {
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // ----------------------------------------------------
        // COURSES CARD
        // ----------------------------------------------------
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp),
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF68E1E8))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 22.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(modifier = Modifier.weight(1f)) {

                    Text(
                        text = "Take a look to your courses &\ntrack your progress",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = onCoursesClick,
                        shape = RoundedCornerShape(30.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD34D)),
                        contentPadding = PaddingValues(horizontal = 22.dp, vertical = 10.dp)
                    ) {
                        Text("Go to courses", color = Color.Black, fontWeight = FontWeight.Medium)
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Image(
                    painter = painterResource(id = R.drawable.blue),
                    contentDescription = "books",
                    modifier = Modifier
                        .width(120.dp)
                        .height(95.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        // -------------------------------
        // TASKS TITLE
        // -------------------------------
        Text(
            text = "Tasks",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(modifier = Modifier.height(6.dp))


        Row( modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(17.dp)) {
            Button(
                onClick = { onOverdueClick() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE57373)),
                shape = RoundedCornerShape(26.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text("View Overdue Tasks", color = Color.White)
            }


            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { onCompletedClick() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF64B5F6)),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(horizontal = 26.dp, vertical = 8.dp)
            ) {
                Text("View Completed Tasks", color = Color.White,fontSize = 13.sp)
            }

        }
        Spacer(modifier = Modifier.height(15.dp))
        // -------------------------------
        // FILTER CHIPS
        // -------------------------------


        // -------------------------------
        // GREEN TASK CARD
        // -------------------------------
        Box(modifier = Modifier.fillMaxWidth()) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 190.dp),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF7ED957))
            ) {

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier=Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp))  {
                    val filters = listOf("Today", "Tomorrow", "Next 7 days")

                    filters.forEach { f ->
                        SmallFilterChip(
                            text = f,
                            selected = selectedFilter == f,
                            onClick = { selectedFilter = f }
                        )
                    }
                }}
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.green),
                        contentDescription = "illustration",
                        modifier = Modifier
                            .width(210.dp)
                            .height(240.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {

                        if (filteredTasks.isEmpty()) {
                            Text(
                                text = "No tasks for $selectedFilter!",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Press + button to add task",
                                fontSize = 14.sp
                            )
                        } else {
                            Text(
                                text = "Tasks for $selectedFilter:",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            LazyColumn(
                                modifier = Modifier.heightIn(max = 120.dp)
                            ) {
                                items(filteredTasks.size) { i ->
                                    val t = filteredTasks[i]
                                    TaskRow(task = t)
                                    Spacer(modifier = Modifier.height(6.dp)
                                        .fillMaxWidth()
                                        .verticalScroll(rememberScrollState()))
                                }
                            }
                        }
                    }
                }
            }

            // ADD BUTTON
            FloatingActionButton(
                onClick = onAddTask,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = (-18).dp, y = (18).dp),
                containerColor = Color.Black,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "+", tint = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        // -------------------------------
// COMPLETED TASKS SECTION
// -------------------------------
        CompletedTasksSection(
            tasks = viewModel.tasks.collectAsState().value.filter { it.completed },
            onToggleComplete = { task, checked ->
                viewModel.toggleCompleted(task, checked)
            },
            onClearCompleted = {
                viewModel.clearCompletedTasks()
            }
        )




    }
}
@Composable
fun CompletedTasksSection(
    tasks: List<Task>,
    onToggleComplete: (Task, Boolean) -> Unit,
    onClearCompleted: () -> Unit   // <-- NEW
) {
    Column(Modifier.fillMaxWidth()) {

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Completed Tasks",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // ---- CLEAR COMPLETED BUTTON ----
            if (tasks.isNotEmpty()) {
                TextButton(onClick = onClearCompleted) {
                    Text("Clear All")
                }
            }
        }

        if (tasks.isEmpty()) {
            Text(
                "No completed tasks yet.",
                modifier = Modifier.padding(vertical = 4.dp)
            )
            return
        }

        tasks.forEach { task ->
            TaskItem(
                task = task,
                onToggleComplete = { checked ->
                    onToggleComplete(task, checked)
                },
                onClick = {}
            )
            Spacer(Modifier.height(6.dp))
        }
    }
}


// --------------------------------------------------
// TASK ROW
// --------------------------------------------------
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TaskRow(task: Task) {
    Column {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Task Title
            Text(
                text = "• ${task.title}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            // ⭐ Priority Badge (same as task screen)
            PriorityBadge(task.importance)
        }

        task.dueAt?.let {
            val date = Instant.ofEpochMilli(it)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()

            Text(
                text = "    Due: $date",
                fontSize = 12.sp
            )
        }
    }
}


// --------------------------------------------------
// FILTER CHIP
// --------------------------------------------------
@Composable
fun SmallFilterChip(text: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) Color(0xFFFFEB6B) else Color(0xFFE8E8E8),
        modifier = Modifier
            .height(32.dp)
            .wrapContentWidth(),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 14.dp)
                .fillMaxHeight(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = 13.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = Color.Black
            )
        }
    }
}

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

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )

                // ⭐ Priority badge added
                PriorityBadge(task.importance)
            }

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
