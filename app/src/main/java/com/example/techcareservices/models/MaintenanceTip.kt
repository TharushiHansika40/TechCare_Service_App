package com.example.techcareservices.models

/**
 * MaintenanceTip model representing device maintenance tips
 */
data class MaintenanceTip(
    val id: Int = 0,
    val deviceType: String,  // "Smartphone", "Laptop", "Television", etc.
    val title: String,
    val description: String,
    val tips: String,  // Comma-separated or newline-separated tips
    val createdAt: String = ""
)
