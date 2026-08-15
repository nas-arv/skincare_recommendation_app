package com.example.recommendations_app.model


object UserSession {
    var currentUser: UserData? = null

    val jwtToken: String?
        get() = currentUser?.jwt
}