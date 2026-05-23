package com.example.mytasks.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mytasks.ui.components.TaskCard
import com.example.mytasks.ui.viewmodel.TasksListUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksListScreen(
    uiState: TasksListUiState,
    onAddClick: () -> Unit,
    onTaskClick: (Int) -> Unit
) {

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text("Мої завдання")
                }
            )
        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = onAddClick
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null
                )
            }
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(uiState.tasks) { task ->

                TaskCard(
                    task = task,
                    onClick = {
                        onTaskClick(task.id)
                    }
                )
            }
        }
    }
}