package com.example.recommendations_app.ui.viewmodel

import android.util.Log
import android.util.Patterns
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recommendations_app.data.RetrofitClient
import com.example.recommendations_app.model.LoginRequest
import com.example.recommendations_app.model.ProductRecommendation
import com.example.recommendations_app.model.Questionnaire
import com.example.recommendations_app.model.RecommendationHistory
import com.example.recommendations_app.model.RecommendationsResponse
import com.example.recommendations_app.model.RegisterRequest
import com.example.recommendations_app.model.UserData
import com.example.recommendations_app.model.UserPreferences
import com.example.recommendations_app.model.UserSession
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class UserViewModel() : ViewModel() {
    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var currentUser by mutableStateOf<UserData?>(null)
        private set

    var isLoggedIn: Boolean = false
        get() = currentUser != null

    private val _userPreferences = MutableStateFlow<UserPreferences?>(null)
    val userPreferences: StateFlow<UserPreferences?> = _userPreferences.asStateFlow() //these refer to the preferences from the questionnaire and saved in the user_data column
    var userRecommendations by mutableStateOf<List<ProductRecommendation>>(emptyList()) //for passing them for db and export

    fun logout() {
        UserSession.jwtToken = null
        UserSession.currentUser = null
        currentUser = null

        isLoggedIn = false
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
                    Log.e(null, response.body()?.message ?: "Registration failed: ${response.code()}")
                }
            } catch (e: Exception) {
                isLoading = false
                Log.e(null, "Error: ${e.localizedMessage}")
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
                        UserSession.currentUser = user
                        onSuccess()
                    }
                } else {
                    isLoading = false
                    Log.e(null, response.body()?.message ?: "Login failed: ${response.code()}")
                }
            } catch (e: Exception) {
                isLoading = false
                Log.e(null, "Error: ${e.localizedMessage}")
            }
        }
    }

    fun fetchUserPreferences(userId: String?) { //todo: this needs to run open opening the questionnaire page with some sort of trigger
        isLoading = true

        val jwtToken = currentUser?.jwt
        if (jwtToken == null) {
            Log.e(null, "User not logged in")
            return
        }

        val authHeader = "Bearer $jwtToken"

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitClient.instance.getUserPreferences(authHeader, userId).execute()

                if (response.isSuccessful && response.body()?.status == "success") {
                    val jsonData = response.body()?.userData

                    val parsedData = jsonData?.let { jsonStr ->
                        runCatching {
                            Json.decodeFromString<UserPreferences>(jsonStr)
                        }.getOrNull()
                    }

                    _userPreferences.value = parsedData
                }
            } catch (e: Exception) {
                    Log.e(null, "Network error: ${e.localizedMessage}")
            } finally {
                isLoading = false
            }
        }
    }

    fun postData( //posting the answers of the questionnaire along with jwt information to python
        survey: Questionnaire,
        onSuccess: (List<ProductRecommendation>) -> Unit,
        onError: (String) -> Unit
    ) {
        val jwtToken = currentUser?.jwt
//        if (jwtToken == null) {
//            onError("User not logged in")
//            return
//        }

        val authHeader = if (!jwtToken.isNullOrEmpty()) "Bearer $jwtToken" else null

        RetrofitClient.instance.getRecommendations(authHeader, survey)
            .enqueue(object : Callback<RecommendationsResponse> {
                override fun onResponse(
                    call: Call<RecommendationsResponse>,
                    response: Response<RecommendationsResponse>
                ) {
                    val rawJson = response.body()

                    Log.i(null, "Response code: ${response.code()}")
                    Log.i(null, "Is body null? ${rawJson == null}")

                    if (response.isSuccessful && response.body()?.status == "success") {
                        response.body()?.recommendations?.let { onSuccess(it) }
                    } else {
                        val errorBody = response.errorBody()?.string() // time to debug lol
                        Log.e(null, "Full error: $errorBody")
                        onError("Error: ${response.code()}")
                    }
                }

                override fun onFailure(call: Call<RecommendationsResponse>, t: Throwable) {
                    onError("Network failure: ${t.localizedMessage}")
                }
            })
    }

    //todo: check if works/correct
    suspend fun postRecommendations(
        onSuccess: () -> Unit = {},
        onError: (String) -> Unit
    ) {
        val jwtToken = currentUser?.jwt
        if (jwtToken == null) {
            onError("User not logged in")
            return
        }

        val authHeader = "Bearer $jwtToken"

        RetrofitClient.instance.postRecommendations(authHeader, userRecommendations)
            .enqueue(object : Callback<RecommendationsResponse> {
                override fun onResponse(
                    call: Call<RecommendationsResponse>,
                    response: Response<RecommendationsResponse>
                ) {
                    val errorBody = response.errorBody()?.string()
                    val rawJson = response.body()

                    Log.i(null, "Response code: ${response.code()}")
                    Log.i(null, "Is body null? ${rawJson == null}")

                    if (response.isSuccessful && response.body()?.status == "success") {
                        onSuccess()
                    } else {
                        Log.e(null, "Full error: $errorBody")
                        onError("Error: ${response.code()}")
                    }
                }

                override fun onFailure(call: Call<RecommendationsResponse>, t: Throwable) {
                    onError("Network failure: ${t.localizedMessage}")
                }
            })
    }

    //for getting the recommendation history
    private val _recommendationHistory = MutableStateFlow<List<RecommendationHistory>>(emptyList())
    val recommendationHistory: StateFlow<List<RecommendationHistory>> = _recommendationHistory.asStateFlow()

    fun fetchRecommendationHistory(userId: String) {
        viewModelScope.launch {

        }
    }
}

