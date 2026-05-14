package com.example.completeapp.data.model

import java.util.UUID

data class Service(
    val id: String = UUID.randomUUID().toString(),
    val workerId: String = "",
    val title: String = "",
    val description: String = "",
    val basePrice: Double = 0.0,
    val isFixedPrice: Boolean = false,
    val hardwareTags: List<String> = emptyList(), // ComponentTag IDs
    val hasWarranty: Boolean = false,
    val warrantyMonths: Int = 0,
    val isPartsIncluded: Boolean = false,
    val category: String = "General"
)
