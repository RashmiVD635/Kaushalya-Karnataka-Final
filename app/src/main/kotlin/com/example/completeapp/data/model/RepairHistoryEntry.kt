package com.example.completeapp.data.model

import java.util.UUID

data class RepairHistoryEntry(
    val id: String = UUID.randomUUID().toString(),
    val workerId: String = "",
    val customerId: String = "",
    val deviceType: String = "",
    val description: String = "",
    val diagnosisText: String = "", // Gemini generated diagnosis
    val beforePhotoUrl: String? = null,
    val afterPhotoUrl: String? = null,
    val partsUsed: List<String> = emptyList(), // List of ComponentTag names
    val totalCost: Double = 0.0,
    val labourCost: Double = 0.0,
    val partsCost: Double = 0.0,
    val warrantyProvided: Boolean = false,
    val warrantyMonths: Int = 0,
    val timestampMillis: Long = System.currentTimeMillis()
)
