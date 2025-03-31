package com.example.fitnessappcs446team14.data.remote.service

import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileRequest
import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ProfileApi {
    @Headers("Content-Type: application/json")
    @POST("save_profile")
    suspend fun saveProfile(@Body userData: EditProfileRequest): Response<EditProfileResponse>
}