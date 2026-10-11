package com.example.recommendations_app.model


object UserSession {
    var currentUser: UserData? = null

    var jwtToken: String? = null
        get() = currentUser?.jwt
}