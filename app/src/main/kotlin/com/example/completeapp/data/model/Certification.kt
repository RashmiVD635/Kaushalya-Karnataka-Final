package com.example.completeapp.data.model

import java.util.UUID

data class Certification(
    val id: String = UUID.randomUUID().toString(),
    val workerId: String = "",
    val name: String = "",
    val issuingAuthority: String = "",
    val documentUrl: String = "",
    val dateIssuedMillis: Long = 0L,
    val isVerifiedByAdmin: Boolean = false,
    val aiGeneratedBioBoost: String = "" // Gemini generated bio boost
)
