package com.example.mytasks.ui.viewmodel

import com.example.mytasks.data.Task
import com.example.mytasks.data.TaskPriority

data class TasksListUiState(
    val tasks: List<Task> = emptyList()
)

data class AddEditTaskUiState(
    val taskId: Int? = null,
    val title: String = "",
    val description: String = "",
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val isEditMode: Boolean = false
)

data class TaskDetailsUiState(
    val task: Task? = null
)