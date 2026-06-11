package com.example.labo04.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.labo04.data.Model.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun getAllTasks(): Flow<List<Task>>

    @Insert
    suspend fun insertTask(task: Task)
}