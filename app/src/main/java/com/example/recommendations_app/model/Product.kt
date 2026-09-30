package com.example.recommendations_app.model

data class Product(
    val rating: Int,
    val is_recommended: Float,
    val total_feedback_count: Int,
    val total_neg_feedback_count: Int,
    val total_pos_feedback_count: Int,
    val skin_tone: String,
    val skin_type: String,
    val id: String,
    val product_name: String,
    val brand_name: String,
    val price_usd: Float,
    val loves_count: Int,
    val reviews: Int,
    val size: Float,
    val highlights: String,
    val secondary_category: String,
    val tertiary_category: String
//    var is_favorite: Boolean
)