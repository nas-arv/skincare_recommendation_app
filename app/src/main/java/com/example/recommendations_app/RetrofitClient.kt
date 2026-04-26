package com.example.recommendations_app

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = ""

    val instance: RecommendationsAPI by lazy {
        val retrofit = Retrofit.Builder() // my own local IP address i guess
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(RecommendationsAPI::class.java)
    }
}