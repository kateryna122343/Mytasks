package com.example.mytasks.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mytasks.ui.viewmodel.TaskDetailsUiState
import com.example.mytasks.data.toDisplayName

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailsScreen(
    uiState: TaskDetailsUiState,
    onBackClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onCompletedChange: (Int, Boolean) -> Unit
) {

    val task = uiState.task ?: return

    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text("Деталі завдання")
                }
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = task.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = task.description
            )

            Text(
                text = "Пріоритет: ${task.priority.toDisplayName()}"
            )

            Row {

                Checkbox(
                    checked = task.completed,
                    onCheckedChange = {
                        onCompletedChange(task.id, it)
                    }
                )

                Text(
                    text = "Виконано"
                )
            }

            Button(
                onClick = {
                    onEditClick(task.id)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Редагувати")
            }

            OutlinedButton(
                onClick = {
                    onDeleteClick(task.id)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Видалити")
            }

            OutlinedButton(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Назад")
            }
        }
    }
}