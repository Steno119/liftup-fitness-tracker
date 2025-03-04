package com.example.fitnessappcs446team14.data.remote.service

import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterResponse
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {
    // Add API key later on for authentication
    @Headers("Content-Type: application/json")
    @POST("login")
    suspend fun login(@Body userData: LoginRegisterRequest): Response<LoginRegisterResponse>

    @Headers("Content-Type: application/json")
    @POST("register")
    suspend fun register(@Body userData: LoginRegisterRequest): Response<LoginRegisterResponse>
}