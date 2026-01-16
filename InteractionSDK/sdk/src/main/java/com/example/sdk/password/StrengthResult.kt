package com.example.sdk.password

data class StrengthResult(
    val level: StrengthLevel,
    val score: Int,      // 0..100
    val message: String
)
