package com.example.employeapp.network

import android.util.Log
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    const val BASE_URL = "https://something.com/api/"
    fun getInstance(): ApiService {

        // digunakan untuk logging
        // debuging melihat apa yang diterima response dari server
        val mHttpLoggingInterceptor = HttpLoggingInterceptor{ msg -> Log.d("HTTP", msg) }
            .setLevel(HttpLoggingInterceptor.Level.BODY)

        val mOkHttpClient = OkHttpClient
            .Builder()
            .addInterceptor(mHttpLoggingInterceptor)
            .build()

        val builder = Retrofit.Builder()
            .baseUrl(BASE_URL)
            // Gson digunakan untuk mapping dari json ke object kotlin
            .addConverterFactory(GsonConverterFactory.create())
            .client(mOkHttpClient)
            .build()

        return builder.create(ApiService::class.java)
    }
}