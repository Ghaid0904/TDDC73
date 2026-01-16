package com.example.lab3.model

data class Repository(
    val name: String,
    val stargazers_count: Int,
    val updated_at: String,
    val owner: Owner
)
