package com.example.completeapp.data.model

import java.util.UUID

data class PortfolioItem(
    val id: String = UUID.randomUUID().toString(),
    val workerId: String = "",
    val imageUrl: String = "", // e.g., URL or local URI
    val description: String = "",
    val timestampMillis: Long = System.currentTimeMillis()
)
