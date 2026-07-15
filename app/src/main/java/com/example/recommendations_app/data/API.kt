package com.example.recommendations_app.data

import com.example.recommendations_app.model.Product
import com.example.recommendations_app.model.ProductsResponse
import com.example.recommendations_app.model.Questionnaire
import com.example.recommendations_app.model.RecommendationsResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface API {
    @POST("/recommend")
    fun getRecommendations(@Body survey: Questionnaire): Call<RecommendationsResponse>

    @GET("/products")
    fun getProducts(@Body survey: Product): Call<ProductsResponse>
}