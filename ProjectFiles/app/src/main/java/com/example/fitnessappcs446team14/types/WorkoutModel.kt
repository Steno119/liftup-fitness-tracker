package com.example.fitnessappcs446team14.types

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.format.Padding
import kotlinx.datetime.format.char

data class WorkoutItem(
    val id: String = "",
    val yearMonth: String = "",
    val day: Int = 0,
    val startTime: String = "",
    val endTime: String = "",
    val workoutName: String = "",
    val exercises: List<Exercise> = emptyList()
) : Comparable<WorkoutItem> {
    override fun compareTo(other: WorkoutItem): Int {
        val thisDateTime = this.getStartTime()
        val otherDateTime = other.getStartTime()
        return thisDateTime.compareTo(otherDateTime)
    }

    private fun getStartTime(): LocalDateTime {
        val formatter = LocalDateTime.Format {
            date(
                LocalDate.Format {
                    year()
                    char('/')
                    monthNumber()
                    char(' ')
                    dayOfMonth(padding = Padding.NONE)
                }
            )
            char(' ')
            time(
                LocalTime.Format {
                    amPmHour()
                    char(':')
                    minute()
                    char(' ')
                    amPmMarker(am = "AM", pm = "PM")
                }
            )
        }
        return LocalDateTime.parse(
            input = "$yearMonth $day $startTime",
            format = formatter
        )
    }
}

// An enum of kpi types
enum class KpiType {
    NA, SETS, REPS, WEIGHT, DURATION, DISTANCE, PACE, REST, CALORIES
}

// A translation of a kpi type to a string
fun KpiType.toDisplayString(): String {
    return when (this) {
        KpiType.NA -> "N/A"
        KpiType.SETS -> "Sets"
        KpiType.REPS -> "Reps"
        KpiType.WEIGHT -> "Weight"
        KpiType.DURATION -> "Duration"
        KpiType.DISTANCE -> "Distance"
        KpiType.PACE -> "Pace"
        KpiType.REST -> "Rest"
        KpiType.CALORIES -> "Calories"
    }
}

data class Exercise(
    val name: String,
    val kpiType1: KpiType,
    val kpiValue1: String,
    val kpiType2: KpiType,
    val kpiValue2: String,
    val kpiType3: KpiType,
    val kpiValue3: String,
    val kpiType4: KpiType,
    val kpiValue4: String
)