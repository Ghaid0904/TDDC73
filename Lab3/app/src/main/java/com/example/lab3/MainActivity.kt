package com.example.lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import com.example.lab3.model.Repository
import com.example.lab3.ui.HomeScreen
import com.example.lab3.ui.RepoDetailScreen
import com.example.lab3.ui.RepoListScreen
import com.example.lab3.ui.theme.Lab3Theme
import com.example.lab3.viewmodel.TrendingViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab3Theme {

                val navController = rememberNavController()
                val viewModel = remember { TrendingViewModel() }
                var selectedRepo by remember { mutableStateOf<Repository?>(null) }

                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {

                    composable("home") {
                        HomeScreen { language, days ->
                            viewModel.loadTrending(language, days)
                            navController.navigate("repos")
                        }
                    }

                    composable("repos") {
                        RepoListScreen(
                            isLoading = viewModel.isLoading,
                            repos = viewModel.repos,
                            errorMessage = viewModel.errorMessage,
                            onRepoClicked = { repo ->
                                selectedRepo = repo
                                navController.navigate("detail")
                            }
                        )
                    }
                    composable("detail") {
                        selectedRepo?.let { repo ->
                            RepoDetailScreen(
                                repo = repo,
                                onBackClicked = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }

                }
                }
            }
        }
    }

