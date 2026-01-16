package com.example.sdk.password

interface StrengthAlgorithm {
    fun evaluate(password: String): StrengthResult
}