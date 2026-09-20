package com.example.recommendations_app.data

import com.example.recommendations_app.model.LoginRequest
import com.example.recommendations_app.model.LoginResponse
import com.example.recommendations_app.model.Product
import com.example.recommendations_app.model.ProductRecommendation
import com.example.recommendations_app.model.ProductsResponse
import com.example.recommendations_app.model.Questionnaire
import com.example.recommendations_app.model.RecommendationsResponse
import com.example.recommendations_app.model.RegisterRequest
import com.example.recommendations_app.model.RegisterResponse
import com.example.recommendations_app.model.UserPreferencesResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface API {
    @POST("/recommend")
    fun getRecommendations(
        @Header("Authorization") authToken: String?,
        @Body survey: Questionnaire
    ): Call<RecommendationsResponse>

    // todo: fix
    @GET("/recommend")
    fun getUserPreferences(
        @Header("Authorization") authToken: String?,
        @Query("user_id") userId: String?
    ): Call<UserPreferencesResponse>

    @POST("/recommendationToDB")
    suspend fun postRecommendations(
        @Header("Authorization") authToken: String?,
        @Body survey: List<ProductRecommendation>
    ): Call<RecommendationsResponse>

    @GET("/products")
    fun getProducts(
        @Header("Authorization") token: String? = null,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
        @Query("search") search: String? = null
    ): Call<ProductsResponse>

    @GET("/products/{id}") //for viewing single product after clicking in future
    fun getProductDetails(
        @Path("id") productId: String
    ): Call<Product>

    @POST("/products/{id}/favorite")
    suspend fun addFavorite(
        @Header("Authorization") token: String?,
        @Path("id") productId: String?
    ): Response<Unit>

    @DELETE("/products/{id}/favorite")
    suspend fun removeFavorite(
        @Header("Authorization") token: String?,
        @Path("id") productId: String?
    ): Response<Unit>

    @GET("/favorites")
    fun getFavorites(
        @Header("Authorization") token: String? = null,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
        @Query("search") search: String? = null
    ): Call<ProductsResponse>

    @POST("/register")
    fun registerUser(@Body request: RegisterRequest): Call<RegisterResponse>

    @POST("/login")
    fun loginUser(@Body user: LoginRequest): Call<LoginResponse>
}