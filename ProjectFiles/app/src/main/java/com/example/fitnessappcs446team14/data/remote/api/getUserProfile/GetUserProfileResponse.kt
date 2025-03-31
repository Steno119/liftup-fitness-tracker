package com.example.fitnessappcs446team14.data.remote.api.getUserProfile

import com.example.fitnessappcs446team14.types.KpiItemResponse
import com.example.fitnessappcs446team14.types.SettingsModel
import com.google.gson.annotations.SerializedName

data class GetUserProfileResponse(
    @SerializedName("kpis") val kpisWrapper: KpiItemResponse = KpiItemResponse(),
    @SerializedName("settings") val settings: SettingsModel = SettingsModel(),
)
