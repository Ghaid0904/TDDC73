package com.example.lab3.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab3.model.Repository

@Composable
fun RepoDetailScreen(
    repo: Repository,
    onBackClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = repo.name,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        DetailRow(label = "Owner", value = repo.owner.login)
        DetailRow(label = "Stars", value = repo.stargazers_count.toString())
        DetailRow(label = "Last update", value = repo.updated_at)

        Spacer(modifier = Modifier.weight(1f))

        Button(onClick = onBackClicked) {
            Text("TILLBAKA")
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        Text(value)
    }
}
