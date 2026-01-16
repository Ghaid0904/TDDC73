package com.example.sdk.password

class DefaultStrengthAlgorithm : StrengthAlgorithm {
    override fun evaluate(password: String): StrengthResult {
        var score = 0

        if (password.length >= 8) score += 30
        if (password.length >= 12) score += 20
        if (password.any { it.isDigit() }) score += 20
        if (password.any { it.isUpperCase() }) score += 15
        if (password.any { !it.isLetterOrDigit() }) score += 15

        score = score.coerceIn(0, 100)

        val level = when {
            score < 25 -> StrengthLevel.VERY_WEAK
            score < 50 -> StrengthLevel.WEAK
            score < 75 -> StrengthLevel.OK
            else -> StrengthLevel.STRONG
        }

        val msg = when (level) {
            StrengthLevel.VERY_WEAK -> "Very weak"
            StrengthLevel.WEAK -> "Weak"
            StrengthLevel.OK -> "Okay"
            StrengthLevel.STRONG -> "Strong"
        }

        return StrengthResult(level, score, msg)
    }
}
