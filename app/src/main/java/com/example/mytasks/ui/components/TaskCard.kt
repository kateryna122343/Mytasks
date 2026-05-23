package com.example.mytasks.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mytasks.data.Task
import com.example.mytasks.data.TaskPriority
import com.example.mytasks.data.toDisplayName

@Composable
fun TaskCard(
    task: Task,
    onClick: () -> Unit
) {

    val priorityColor =
        when (task.priority) {
            TaskPriority.HIGH -> Color.Red
            TaskPriority.MEDIUM -> Color(0xFFFF9800)
            TaskPriority.LOW -> Color(0xFF4CAF50)
        }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {

        Row {

            Box(
                modifier = Modifier
                    .width(8.dp)
                    .height(120.dp)
                    .background(priorityColor)
            )

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = task.description
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = task.priority.toDisplayName(),
                    color = priorityColor,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}