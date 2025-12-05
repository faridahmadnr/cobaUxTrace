package com.example.employeapp.network

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    // ✅ Test route
    @GET("coba")
    fun testCoba(): Call<String>

    // ✅ KUR Routes
    @GET("kur-page-stay")
    fun getKurPageStay(): Call<String>

    @GET("kur-page-slide")
    fun getKurPageSlide(): Call<String>

    @GET("kur-page-enter")
    fun getKurPageEnter(): Call<String>

    @GET("kur-button-show")
    fun getKurButtonShow(): Call<String>

    @GET("kur-button-click")
    fun getKurButtonClick(): Call<String>

    @GET("kur-confirm-result")
    fun getKurConfirmResult(): Call<String>

    @GET("kur-confirm-value")
    fun getKurConfirmValue(): Call<String>
}
