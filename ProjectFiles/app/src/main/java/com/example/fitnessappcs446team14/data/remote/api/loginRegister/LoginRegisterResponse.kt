package com.example.fitnessappcs446team14.data.remote.api.loginRegister

import com.google.gson.annotations.SerializedName

data class LoginRegisterResponse(
    @SerializedName("success") val success: Boolean = false
)
