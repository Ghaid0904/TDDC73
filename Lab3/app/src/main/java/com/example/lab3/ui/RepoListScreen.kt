package com.example.lab3.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab3.model.Repository

@Composable
fun RepoListScreen(
    isLoading: Boolean,
    repos: List<Repository>,
    errorMessage: String?,
    onRepoClicked: (Repository) -> Unit
) {
    when {
        isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        errorMessage != null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Error: $errorMessage")
            }
        }

        else -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(repos) { repo ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                onRepoClicked(repo)
                            }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(repo.name, style = MaterialTheme.typography.titleMedium)
                            Text("⭐ Stars: ${repo.stargazers_count}")
                            Text("Owner: ${repo.owner.login}")
                        }
                    }
                }
            }
        }
    }
}
