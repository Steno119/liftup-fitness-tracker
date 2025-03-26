package com.example.fitnessappcs446team14.data.remote.service

import com.example.fitnessappcs446team14.data.remote.api.loginRegister.LoginRegisterRequest
import com.example.fitnessappcs446team14.data.remote.api.loginRegister.AuthResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface AuthApi {
    // Add API key later on for authentication
    @Headers("Content-Type: application/json")
    @GET("auth")
    suspend fun authenticate(): Response<AuthResponse>

    @Headers("Content-Type: application/json")
    @POST("login")
    suspend fun login(@Body userData: LoginRegisterRequest): Response<AuthResponse>

    @Headers("Content-Type: application/json")
    @POST("register")
    suspend fun register(@Body userData: LoginRegisterRequest): Response<AuthResponse>
}