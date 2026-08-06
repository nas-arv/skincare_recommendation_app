package com.example.recommendations_app.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// created for decoding the user given info into this object from JSON,
// for using in state flow in questionnaire
@Serializable
data class UserPreferences(
    @SerialName("skin_tone") val skinTone: String,
    @SerialName("skin_type") val skinType: String,
    @SerialName("product_type") val productType: String,
    @SerialName("skin_concerns") val skinConcerns: String,
    @SerialName("price_range") val priceRange: Float
)
