package com.example.fitnessappcs446team14.data.remote.api.addExercise

import com.example.fitnessappcs446team14.types.Exercise
import com.google.gson.annotations.SerializedName

data class AddExerciseRequest(
    @SerializedName("exercise") val exercise: Exercise = Exercise(),
)