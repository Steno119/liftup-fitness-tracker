package com.example.fitnessappcs446team14.types

import com.example.fitnessappcs446team14.common.CurrentTime

data class KpiItem(
    val IntroLine: String = "",
    val Value: String = "",
    val Unit: String = "",
)

data class KpiItemResponse(
    val _id: String = "",
    val kpis: KpiItemResponseNested = KpiItemResponseNested()
)
data class KpiItemResponseNested(
    val most_common: String = "",
    val total_workouts: Int = 0,
    val workouts_by_month: Map<String, Int> = emptyMap()
)

fun KpiItemResponse.toKpiItemList(): List<KpiItem> {
    val workoutsThisMonth: Int = this.kpis.workouts_by_month[CurrentTime().yearMonth]?: 0
    return listOf(
        KpiItem(
            IntroLine = "Workouts",
            Value = workoutsThisMonth.toString(),
            Unit = "Scheduled during this month"
        ),
        KpiItem(
            IntroLine = "Workouts",
            Value = this.kpis.total_workouts.toString(),
            Unit = "Scheduled in total"
        ),
        KpiItem(
            IntroLine = "Exercise",
            Value = this.kpis.most_common,
            Unit = "Scheduled most commonly"
        )
    )
}