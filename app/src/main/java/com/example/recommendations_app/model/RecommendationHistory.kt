package com.example.recommendations_app.model
//todo: change this accordingly
data class RecommendationHistory (
    val id: String = "",
    val timestamp: String = "",
    val questionnaire: Questionnaire? = null,
    val productRecs: List<ProductRecommendation> = emptyList()
)