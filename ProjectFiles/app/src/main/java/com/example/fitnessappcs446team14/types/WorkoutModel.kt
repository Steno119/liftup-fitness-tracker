package com.example.fitnessappcs446team14.types

data class WorkoutItem(
    val id: String = "",
    val yearMonth: String = "",
    val day: Int = 0,
    val startTime: String = "",
    val endTime: String = "",
    val workoutName: String = "",
    val isPublic: Boolean = false,
    val exercises: List<Exercise> = emptyList()
)

// An enum of kpi types with display strings
enum class KpiType(val displayString: String) {
    NA("N/A"),
    SETS("Sets"),
    REPS("Reps"),
    WEIGHT("Weight"),
    DURATION("Duration"),
    DISTANCE("Distance"),
    PACE("Pace"),
    REST("Rest"),
    CALORIES("Calories");

    fun toDisplayString(): String = displayString
}


enum class KpiUnit(val displayString: String) {
    NA("N/A"),
    SETS("Sets"),
    REPS("Reps"),
    KG("kg"),
    LBS("lbs"),
    MIN("min"),
    SEC("sec"),
    M("m"),
    KM("km"),
    MI("mi"),
    MPH("mph"),
    KPH("kph"),
    CAL("cal");

    fun toDisplayString(): String = displayString
}


data class Exercise(
    val name: String,
    val kpis: List<Metric>
)

// A data class representing a metric
data class Metric(
    val name: KpiType,
    val value: String,
    val unit: KpiUnit
)