package com.example.recommendations_app.model

data class RegisterRequest(
    val username: String,
    val email: String,
    val password_hash: String
)

data class LoginRequest(
    val username: String,
    val password: String
)

