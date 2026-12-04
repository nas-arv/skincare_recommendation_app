package com.example.recommendations_app.model

data class ProductRecommendation(
    val product_name: String,
    val brand_name: String,
    val highlights: String,
    val price_usd: Float
)