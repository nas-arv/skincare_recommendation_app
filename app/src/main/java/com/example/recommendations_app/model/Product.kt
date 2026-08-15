package com.example.recommendations_app.model

data class Product(
    val id: String? = null, //uuid added in database but not used elsewhere for now
    val product_name: String,
    val brand_name: String,
    val rating: String, //normally float but has data problem
    val size: String,
    val ingredients: String,
    val price_usd: Float,
    val highlights: String,
    val secondary_category: String,
    var is_favorite: Boolean = false
)