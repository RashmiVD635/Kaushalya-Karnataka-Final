package com.example.completeapp.data.model

import java.util.UUID

data class ComponentTag(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val category: String = "",
    val estimatedCostMin: Double = 0.0,
    val estimatedCostMax: Double = 0.0,
    val hasWarranty: Boolean = false,
    val defaultWarrantyMonths: Int = 0
)
