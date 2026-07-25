package com.example.recommendations_app.data

import com.example.recommendations_app.model.Product
import com.example.recommendations_app.model.ProductsResponse
import com.example.recommendations_app.model.Questionnaire
import com.example.recommendations_app.model.RecommendationsResponse
import com.example.recommendations_app.model.RegisterRequest
import com.example.recommendations_app.model.RegisterResponse
import com.example.recommendations_app.model.User
import com.example.recommendations_app.model.UsersResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface API {
    @POST("/recommend")
    fun getRecommendations(@Body survey: Questionnaire): Call<RecommendationsResponse>

    @GET("/products")
    fun getProducts(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): Call<ProductsResponse>

    @GET("/products/{id}") //for viewing single product after clicking in future
    fun getProductDetails(
        @Path("id") productId: String
    ): Call<Product>

    @POST("/register")
    fun registerUser(@Body request: RegisterRequest): Call<RegisterResponse>

    @POST("/login")
    fun loginUser(@Body user: User): Call<UsersResponse>
}