package com.example.fitnessappcs446team14.data.remote.api.setUserPrivacy

import com.google.gson.annotations.SerializedName

data class SetUserPrivacyRequest(
    @SerializedName("public") val public: Boolean = false,
)
