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

enum class KpiUnit(val displayString: String) {
    NA("N/A"),
    SETS("sets"),
    REPS("reps"),
    KG("kg"),
    LBS("lbs"),
    SEC("seconds"),
    MIN("minutes"),
    HOUR("hours"),
    M("meters"),
    KM("kilometers"),
    MI("miles"),
    MIN_PER_KM("min/km"),
    MIN_PER_MI("min/mile"),
    CAL("kcal");

    fun toDisplayString(): String = displayString
}

// An enum of kpi types with display strings
enum class KpiType(val displayString: String, val units: List<KpiUnit>) {
    NA("N/A", listOf(KpiUnit.NA)),
    SETS("Sets", listOf(KpiUnit.SETS)),
    REPS("Reps", listOf(KpiUnit.REPS)),
    WEIGHT("Weight", listOf(KpiUnit.KG, KpiUnit.LBS)),
    DURATION("Duration", listOf(KpiUnit.SEC, KpiUnit.MIN, KpiUnit.HOUR)),
    DISTANCE("Distance", listOf(KpiUnit.M, KpiUnit.KM, KpiUnit.MI)),
    PACE("Pace", listOf(KpiUnit.MIN_PER_KM, KpiUnit.MIN_PER_MI)),
    REST("Rest", listOf(KpiUnit.SEC, KpiUnit.MIN)),
    CALORIES("Calories", listOf(KpiUnit.CAL));

    fun toDisplayString(): String = displayString
}

data class Exercise(
    val name: String = "",
    val kpis: List<Metric> = emptyList(),
    val id: String = "",
)

// A data class representing a metric
data class Metric(
    val name: KpiType,
    val value: String,
    val unit: KpiUnit
) {
    init {
        require(unit in name.units) {
            "Invalid unit '${unit.displayString}' for KPI type '${name.displayString}'. Allowed units: ${name.units}"
        }
    }
}
