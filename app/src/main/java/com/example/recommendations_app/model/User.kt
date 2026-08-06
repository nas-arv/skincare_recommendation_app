package com.example.recommendations_app.model

data class User(
    val id: String? = null,
    val username: String,
    val email: String,
    val password: String
)

data class UserData(
    val id: String?,
    val username: String,
    val email: String,
    val jwt: String
)