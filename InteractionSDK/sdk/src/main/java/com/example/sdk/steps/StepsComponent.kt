package com.example.sdk.steps

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StepsComponent(
    steps: List<Step>,
    currentIndex: Int,
    modifier: Modifier = Modifier,
    onStepSelected: (Int) -> Unit = {}
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        steps.forEachIndexed { index, step ->
            val isCurrent = index == currentIndex

            Surface(
                tonalElevation = if (isCurrent) 4.dp else 0.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onStepSelected(index) }
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${index + 1}. ${step.title}")
                    if (isCurrent) Text("●")
                }
            }
        }

        Text(
            text = "Steps left: ${steps.size - (currentIndex + 1)}",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
