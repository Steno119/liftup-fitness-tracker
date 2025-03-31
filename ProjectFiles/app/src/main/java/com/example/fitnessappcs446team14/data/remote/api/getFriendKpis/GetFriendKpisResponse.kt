package com.example.fitnessappcs446team14.data.remote.api.getFriendKpis

import com.example.fitnessappcs446team14.types.KpiItemResponse
import com.google.gson.annotations.SerializedName

data class GetFriendKpisResponse(
    @SerializedName("kpis") val kpisWrapper: KpiItemResponse = KpiItemResponse(),
)