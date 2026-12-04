package com.example.recommendations_app.data

import com.example.recommendations_app.data.API
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.create

object RetrofitClient {
    private const val BASE_URL = "https://isarakaiimara.tail924670.ts.net/"  // http://10.0.2.2:5000/
    //for security tailscale
    private const val API_KEY = "LGBd4ofN_wTXw7fXMJ88qbnVcAM6M4ImIiMWkyn2cTc"

    private val apiKeyInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("X-API-Key", API_KEY)
            .build()
        chain.proceed(request)
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(apiKeyInterceptor)
            .build()
    }

    val instance: API by lazy {
//        val retrofit = Retrofit.Builder()
//            .baseUrl(BASE_URL)
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//
//        retrofit.create(API::class.java)

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(API::class.java)
    }
}