package com.example.lab3.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onSearchClicked: (String, Int) -> Unit
) {
    var language by remember { mutableStateOf("kotlin") }
    var days by remember { mutableStateOf("7") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "GitHub Trending",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = language,
            onValueChange = { language = it },
            label = { Text("Programming language") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = days,
            onValueChange = { days = it },
            label = { Text("Days (e.g. 7)") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            onSearchClicked(language, days.toIntOrNull() ?: 7)
        }) {
            Text("Show trending repositories")
        }
    }
}
