package com.example.completeapp.data.model

import java.util.UUID

data class Review(
    val id: String = UUID.randomUUID().toString(),
    val workerId: String = "",
    val customerName: String = "",
    val rating: Float = 0f, // e.g., 4.5
    val isThumbsUp: Boolean = true,
    val feedbackText: String = "",
    val timestampMillis: Long = System.currentTimeMillis()
)
