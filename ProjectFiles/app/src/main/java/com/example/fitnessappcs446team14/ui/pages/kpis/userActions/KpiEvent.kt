package com.example.fitnessappcs446team14.ui.pages.kpis.userActions

interface KpiEvent {
    data class GetKPIs(val userId: String): KpiEvent
}