package com.example.recommendations_app.model

data class RecommendationsResponse(
    val status: String,
    val recommendations: List<ProductRecommendation>
)
// for the response of the top 5

data class ProductsResponse(
    val status: String,
    val page: Int,
    val products: List<Product>
)

data class LoginResponse(
    val status: String,
    val message: String,
    val user: UserData?
)

data class RegisterResponse(
    val status: String,
    val message: String
)

data class UserPreferencesResponse(
    val status: String,
    val userId: String?,
    val userData: Map<String, Any>?
)

