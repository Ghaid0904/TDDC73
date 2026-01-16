package com.example.lab3.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab3.model.Repository
import com.example.lab3.network.RetrofitInstance
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class TrendingViewModel : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    var repos by mutableStateOf<List<Repository>>(emptyList())
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadTrending(language: String, days: Int) {
        isLoading = true
        errorMessage = null

        val millisInDay = 24 * 60 * 60 * 1000L
        val pastTime = System.currentTimeMillis() - days * millisInDay

        val formatted = SimpleDateFormat(
            "yyyy-MM-dd",
            Locale.US
        ).format(Date(pastTime))

        val query = "language:$language created:>$formatted"

        viewModelScope.launch {
            try {
                val response =
                    RetrofitInstance.api.getTrendingRepositories(query)
                repos = response.items
            } catch (e: Exception) {
                errorMessage = e.message ?: "Unknown error"
                repos = emptyList()
            } finally {
                isLoading = false
            }
        }
    }
}
