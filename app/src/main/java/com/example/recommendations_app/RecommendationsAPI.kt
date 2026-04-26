package com.example.recommendations_app

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface RecommendationsAPI {
    @POST("/recommend")
    fun getRecommendations(@Body survey: Questionnaire): Call<RecommendationsResponse>
}