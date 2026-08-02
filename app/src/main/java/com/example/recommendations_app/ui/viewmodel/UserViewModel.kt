package com.example.recommendations_app.ui.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recommendations_app.data.API
import com.example.recommendations_app.data.RetrofitClient
import com.example.recommendations_app.model.LoginRequest
import com.example.recommendations_app.model.Product
import com.example.recommendations_app.model.RegisterRequest
import com.example.recommendations_app.model.User
import com.example.recommendations_app.model.UserData
import com.example.recommendations_app.ui.screens.RegisterScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject

class UserViewModel() : ViewModel() {
    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var currentUser by mutableStateOf<UserData?>(null)
        private set

    val isLoggedIn: Boolean
        get() = currentUser != null

    fun logout() {
        currentUser = null
    }

    fun register(
        usernameInput: String,
        emailInput: String,
        passwordInput: String,
        confirmPasswordInput: String,
        onSuccess: () -> Unit
    ) {
        isLoading = true
        errorMessage = null

        if (
            usernameInput.isBlank() ||
            emailInput.isBlank() ||
            passwordInput.isBlank() ||
            confirmPasswordInput.isBlank()
            ) {
            errorMessage = "Please fill the required fields"
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(emailInput).matches()) {
            errorMessage = "Please enter a valid email address"
            return
        }

        if (passwordInput.length < 8) {
            errorMessage = "Password must be at least 8 characters long"
            return
        }

        if (passwordInput != confirmPasswordInput) {
            errorMessage = "Passwords don't match"
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val requestPayload = RegisterRequest(usernameInput, emailInput, passwordInput)
                val response = RetrofitClient.instance.registerUser(requestPayload).execute()

                if (response.isSuccessful && response.body()?.status == "success") {
                    isLoading = false
                    launch(Dispatchers.Main) {
                        onSuccess()
                    }
                } else {
                    isLoading = false
                    println(response.body()?.message ?: "Registration failed: ${response.code()}")
                }
            } catch (e: Exception) {
                isLoading = false
                println("Error: ${e.localizedMessage}")
            }
        }
    }

    fun login(
        emailInput: String,
        passwordInput: String,
        onSuccess: () -> Unit
        )
    {
        if (emailInput.isBlank() || passwordInput.isBlank()) {
            errorMessage = "Please fill in all the fields"
            return
        }

        isLoading = true
        errorMessage = null

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val payload = LoginRequest(emailInput, passwordInput)
                val response = RetrofitClient.instance.loginUser(payload).execute()

                if (response.isSuccessful && response.body()?.status == "success") {
                    val user = response.body()?.user

                    launch(Dispatchers.Main) {
                        isLoading = false
                        currentUser = user
                        onSuccess()
                    }
                } else {
                    isLoading = false
                    println(response.body()?.message ?: "Login failed: ${response.code()}")
                }
            } catch (e: Exception) {
                isLoading = false
                println("Error: ${e.localizedMessage}")
            }
        }
    }

    fun fetchUserPreferences(userId: String) {
        isLoading = true

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitClient.instance.getUserPreferences(userId).execute()

                if (response.isSuccessful && response.body()?.status == "success") {
                    val foundData = response.body()?.userData

                    launch(Dispatchers.Main) {
                        isLoading = false
                    }
                } else {
                    launch(Dispatchers.Main) {
                        isLoading = false
                        println("Failed to load previous responses")
                    }
                }
            } catch (e: Exception) {
                launch(Dispatchers.Main) {
                    isLoading = false
                    println("Network error: ${e.localizedMessage}")
                }
            }
        }
    }


}