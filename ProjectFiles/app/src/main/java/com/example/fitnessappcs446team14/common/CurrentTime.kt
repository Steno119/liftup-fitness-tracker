package com.example.fitnessappcs446team14.common

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class CurrentTime(
    val yearMonth: String = SimpleDateFormat("yyyy/MM", Locale.US).format(Date()),
    val day: Int = SimpleDateFormat("dd", Locale.US).format(Date()).toInt(),
    val time: String = SimpleDateFormat("hh:mm a", Locale.US).format(Date().time),
    val oneHourLater: String = SimpleDateFormat("hh:mm a", Locale.US).format(Date().time + 3600000)
)