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

data class UsersResponse( //or login response????
    val status: String,
    val message: String,
    val user: User?
)

data class RegisterResponse(
    val status: String,
    val message: String
)

