package com.example.studysmartplanner.data.local.dao

import androidx.room.*
import com.example.studysmartplanner.data.local.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks ORDER BY dueAt ASC")
    fun getAllTasks(): Flow<List<TaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity)

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("UPDATE tasks SET completed = :completed WHERE task_id = :taskId")
    suspend fun setTaskCompleted(taskId: Int, completed: Boolean)
}
