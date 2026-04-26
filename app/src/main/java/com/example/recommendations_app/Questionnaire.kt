package com.example.recommendations_app

data class Questionnaire(
    val skin_tone: String,
    val skin_type: String,
    val secondary_category: String,
    val highlights: String,
    val price_usd: Float
)

// for posting the user's answers to get response
