package com.example.techcareservices.models

/**
 * Service model representing an available repair service for a device
 */
data class Service(
    //val id: Int = 0,
    val serviceId: String,
    val deviceType: String,  // Smartphone, Laptop, TV, AC, Refrigerator, Washing Machine
    val serviceName: String,  // e.g., "Screen Replacement"
    val description: String,
    val estimatedCost: Double = 0.0
)
