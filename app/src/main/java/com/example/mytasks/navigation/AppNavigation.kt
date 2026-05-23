package com.example.mytasks.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.mytasks.ui.screens.*
import com.example.mytasks.ui.viewmodel.TasksViewModel

object AppRoutes {

    const val TASKS_LIST = "tasks_list"
    const val TASK_ADD = "task_add"
    const val TASK_EDIT = "task_edit/{taskId}"
    const val TASK_DETAILS = "details/{taskId}"

    fun taskEdit(taskId: Int) =
        "task_edit/$taskId"

    fun taskDetails(taskId: Int) =
        "details/$taskId"
}

@Composable
fun AppNavigation(
    viewModel: TasksViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.TASKS_LIST
    ) {

        composable(AppRoutes.TASKS_LIST) {

            val uiState by
            viewModel.tasksListUiState.collectAsState()

            TasksListScreen(
                uiState = uiState,
                onAddClick = {
                    viewModel.prepareNewTask()
                    navController.navigate(AppRoutes.TASK_ADD)
                },
                onTaskClick = {
                    navController.navigate(
                        AppRoutes.taskDetails(it)
                    )
                }
            )
        }

        composable(AppRoutes.TASK_ADD) {

            val uiState by
            viewModel.addEditTaskUiState.collectAsState()

            AddEditTaskScreen(
                uiState = uiState,
                onTitleChange = viewModel::updateTitle,
                onDescriptionChange = viewModel::updateDescription,
                onPriorityChange = viewModel::updatePriority,
                onSaveClick = {
                    viewModel.saveTask()
                    navController.popBackStack()
                },
                onCancelClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = AppRoutes.TASK_EDIT,
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.IntType
                }
            )
        ) {

            val taskId =
                it.arguments?.getInt("taskId")

            LaunchedEffect(taskId) {
                if (taskId != null) {
                    viewModel.prepareEditTask(taskId)
                }
            }

            val uiState by
            viewModel.addEditTaskUiState.collectAsState()

            AddEditTaskScreen(
                uiState = uiState,
                onTitleChange = viewModel::updateTitle,
                onDescriptionChange = viewModel::updateDescription,
                onPriorityChange = viewModel::updatePriority,
                onSaveClick = {
                    viewModel.saveTask()
                    navController.popBackStack()
                },
                onCancelClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = AppRoutes.TASK_DETAILS,
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.IntType
                }
            )
        ) {

            val taskId =
                it.arguments?.getInt("taskId")

            LaunchedEffect(taskId) {
                if (taskId != null) {
                    viewModel.prepareDetails(taskId)
                }
            }

            val uiState by
            viewModel.taskDetailsUiState.collectAsState()

            TaskDetailsScreen(
                uiState = uiState,
                onBackClick = {
                    navController.popBackStack()
                },
                onEditClick = {
                    navController.navigate(
                        AppRoutes.taskEdit(it)
                    )
                },
                onDeleteClick = {
                    viewModel.deleteTask(it)
                    navController.popBackStack()
                },
                onCompletedChange = { id, completed ->
                    viewModel.updateCompleted(id, completed)
                }
            )
        }
    }
}