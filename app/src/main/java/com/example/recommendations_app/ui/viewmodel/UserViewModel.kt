package com.example.recommendations_app.ui.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recommendations_app.data.API
import com.example.recommendations_app.data.RetrofitClient
import com.example.recommendations_app.model.Product
import com.example.recommendations_app.model.RegisterRequest
import com.example.recommendations_app.model.User
import com.example.recommendations_app.ui.screens.RegisterScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UserViewModel() : ViewModel() {
    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun register(
        usernameInput: String,
        emailInput: String,
        passwordInput: String,
        confirmPasswordInput: String,
        onSuccess: () -> Unit
    ) {
        isLoading = true
        errorMessage = null

        if (usernameInput.isBlank() || emailInput.isBlank() || passwordInput.isBlank()) {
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
                    errorMessage = response.body()?.message ?: "Registration failed: ${response.code()}"
                }
            } catch (e: Exception) {
                isLoading = false
                errorMessage = "Error: ${e.localizedMessage}"
            }
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {

            } catch (e: Exception) {

            }
        }
    }
}