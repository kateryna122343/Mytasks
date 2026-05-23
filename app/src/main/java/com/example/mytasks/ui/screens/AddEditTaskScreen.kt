package com.example.mytasks.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mytasks.data.TaskPriority
import com.example.mytasks.data.toDisplayName
import com.example.mytasks.ui.viewmodel.AddEditTaskUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    uiState: AddEditTaskUiState,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onPriorityChange: (TaskPriority) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit
) {

    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text(
                        if (uiState.isEditMode)
                            "Редагування"
                        else
                            "Нове завдання"
                    )
                }
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = uiState.title,
                onValueChange = onTitleChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Назва завдання")
                }
            )

            OutlinedTextField(
                value = uiState.description,
                onValueChange = onDescriptionChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Опис")
                },
                minLines = 4
            )

            Text(
                text = "Пріоритет"
            )

            PriorityDropdown(
                selected = uiState.priority,
                onSelected = onPriorityChange
            )

            Button(
                onClick = onSaveClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (uiState.isEditMode)
                        "Зберегти"
                    else
                        "Створити"
                )
            }

            OutlinedButton(
                onClick = onCancelClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Скасувати")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PriorityDropdown(
    selected: TaskPriority,
    onSelected: (TaskPriority) -> Unit
) {

    var expanded = androidx.compose.runtime.remember {
        androidx.compose.runtime.mutableStateOf(false)
    }

    ExposedDropdownMenuBox(
        expanded = expanded.value,
        onExpandedChange = {
            expanded.value = !expanded.value
        }
    ) {

        OutlinedTextField(
            value = selected.toDisplayName(),
            onValueChange = {},
            readOnly = true,
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded.value,
            onDismissRequest = {
                expanded.value = false
            }
        ) {

            TaskPriority.values().forEach { priority ->

                DropdownMenuItem(
                    text = {
                        Text(priority.toDisplayName())
                    },
                    onClick = {
                        onSelected(priority)
                        expanded.value = false
                    }
                )
            }
        }
    }
}