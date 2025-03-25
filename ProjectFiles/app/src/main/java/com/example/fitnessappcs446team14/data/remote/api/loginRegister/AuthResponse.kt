package com.example.fitnessappcs446team14.data.remote.api.loginRegister

import com.google.gson.annotations.SerializedName

data class AuthResponse(
    @SerializedName("authenticated") val authenticated: Boolean?,
    @SerializedName("token") val token: String?
)
