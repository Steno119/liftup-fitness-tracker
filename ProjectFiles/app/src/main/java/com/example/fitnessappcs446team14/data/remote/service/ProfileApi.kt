package com.example.fitnessappcs446team14.data.remote.service

import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileRequest
import com.example.fitnessappcs446team14.data.remote.api.editProfile.EditProfileResponse
import com.example.fitnessappcs446team14.data.remote.api.getUserProfile.GetUserProfileResponse
import com.example.fitnessappcs446team14.data.remote.api.setUserPrivacy.SetUserPrivacyRequest
import com.example.fitnessappcs446team14.data.remote.api.setUserPrivacy.SetUserPrivacyResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface ProfileApi {
    @Headers("Content-Type: application/json")
    @POST("save_profile")
    suspend fun saveProfile(@Body userData: EditProfileRequest): Response<EditProfileResponse>

    @Headers("Content-Type: application/json")
    @GET("get_user_profile")
    suspend fun getUserProfile(): Response<GetUserProfileResponse>

    @Headers("Content-Type: application/json")
    @POST("set_user_privacy")
    suspend fun setUserPrivacy(@Body userData: SetUserPrivacyRequest): Response<SetUserPrivacyResponse>

    @Headers("Content-Type: application/json")
    @POST("set_kpi_privacy")
    suspend fun setKpiPrivacy(@Body userData: SetUserPrivacyRequest): Response<SetUserPrivacyResponse>
}