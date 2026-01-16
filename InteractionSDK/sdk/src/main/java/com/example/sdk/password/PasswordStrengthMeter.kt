package com.example.sdk.password

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun PasswordStrengthMeter(
    password: String,
    modifier: Modifier = Modifier,
    algorithm: StrengthAlgorithm = DefaultStrengthAlgorithm(),
    onResult: (StrengthResult) -> Unit = {}
) {
    val result = remember(password) { algorithm.evaluate(password) }
    LaunchedEffect(result) { onResult(result) }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "Strength: ${result.message}",
            modifier = Modifier.testTag("strengthText")
        )

        LinearProgressIndicator(
            progress = { result.score / 100f },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Score: ${result.score}/100", style = MaterialTheme.typography.bodySmall)
    }
}
