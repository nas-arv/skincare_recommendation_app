package com.example.recommendations_app

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int = 0,
    val product_name: String,
    val brand_name: String,
    val rating: Float,
    val size: String,
    val ingredients: String,
    val price_usd: Int,
    val highlights: String,
    val secondary_category: String
    //@SerialName("image_url") val imageUrl: String
)
