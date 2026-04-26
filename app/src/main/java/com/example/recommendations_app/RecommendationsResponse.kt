package com.example.recommendations_app

data class RecommendationsResponse(
    val status: String,
    val recommendations: List<ProductRecommendation>
)

// for the response of the top 5
