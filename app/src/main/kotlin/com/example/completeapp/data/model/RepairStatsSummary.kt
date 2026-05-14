package com.example.completeapp.data.model

data class RepairStatsSummary(
    val workerId: String = "",
    val totalJobs: Int = 0,
    val totalLabourEarned: Double = 0.0,
    val avgJobValue: Double = 0.0,
    val mostRepairedDevice: String = "",
    val mostUsedComponent: String = "",
    val lastUpdatedMillis: Long = System.currentTimeMillis()
)
