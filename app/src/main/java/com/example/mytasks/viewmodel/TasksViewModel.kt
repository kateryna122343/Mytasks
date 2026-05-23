package com.example.mytasks.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.mytasks.data.Task
import com.example.mytasks.data.TaskPriority

class TasksViewModel : ViewModel() {

    private var nextId = 4

    private val tasks = mutableListOf(

        Task(
            1,
            "Підготовка презентації",
            "Створити слайди",
            TaskPriority.HIGH,
            false
        ),

        Task(
            2,
            "Написати звіт",
            "Лабораторна робота",
            TaskPriority.MEDIUM,
            false
        ),

        Task(
            3,
            "Оновити контакти",
            "Перевірити список",
            TaskPriority.LOW,
            true
        )
    )

    private val _tasksListUiState =
        MutableStateFlow(
            TasksListUiState(tasks)
        )

    val tasksListUiState =
        _tasksListUiState.asStateFlow()

    private val _addEditTaskUiState =
        MutableStateFlow(
            AddEditTaskUiState()
        )

    val addEditTaskUiState =
        _addEditTaskUiState.asStateFlow()

    private val _taskDetailsUiState =
        MutableStateFlow(
            TaskDetailsUiState()
        )

    val taskDetailsUiState =
        _taskDetailsUiState.asStateFlow()

    fun prepareNewTask() {
        _addEditTaskUiState.value =
            AddEditTaskUiState()
    }

    fun prepareEditTask(taskId: Int) {

        val task =
            tasks.find { it.id == taskId }
                ?: return

        _addEditTaskUiState.value =
            AddEditTaskUiState(
                taskId = task.id,
                title = task.title,
                description = task.description,
                priority = task.priority,
                isEditMode = true
            )
    }

    fun prepareDetails(taskId: Int) {

        _taskDetailsUiState.value =
            TaskDetailsUiState(
                tasks.find { it.id == taskId }
            )
    }

    fun updateTitle(title: String) {

        _addEditTaskUiState.value =
            _addEditTaskUiState.value.copy(
                title = title
            )
    }

    fun updateDescription(description: String) {

        _addEditTaskUiState.value =
            _addEditTaskUiState.value.copy(
                description = description
            )
    }

    fun updatePriority(priority: TaskPriority) {

        _addEditTaskUiState.value =
            _addEditTaskUiState.value.copy(
                priority = priority
            )
    }

    fun saveTask() {

        val state =
            _addEditTaskUiState.value

        if (state.isEditMode) {

            val index =
                tasks.indexOfFirst {
                    it.id == state.taskId
                }

            if (index != -1) {

                tasks[index] =
                    tasks[index].copy(
                        title = state.title,
                        description = state.description,
                        priority = state.priority
                    )
            }

        } else {

            tasks.add(
                Task(
                    id = nextId++,
                    title = state.title,
                    description = state.description,
                    priority = state.priority,
                    completed = false
                )
            )
        }

        refreshList()
    }

    fun deleteTask(taskId: Int) {

        tasks.removeAll {
            it.id == taskId
        }

        refreshList()
    }

    fun updateCompleted(
        taskId: Int,
        completed: Boolean
    ) {

        val index =
            tasks.indexOfFirst {
                it.id == taskId
            }

        if (index != -1) {

            tasks[index] =
                tasks[index].copy(
                    completed = completed
                )
        }

        prepareDetails(taskId)

        refreshList()
    }

    private fun refreshList() {

        _tasksListUiState.value =
            TasksListUiState(
                tasks.toList()
            )
    }
}