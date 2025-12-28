package com.example.techcareservices.models

/**
 * Booking model representing a service request by a user
 */
data class Booking(
    val id: Int = 0,
    val userId: Int,
    val serviceId: String,
    val deviceType: String,
    val serviceName: String,
    val issueDescription: String,
    val serviceMethod: String,  // "Home Pickup" or "Drop-off"
    val appointmentDate: String,
    val appointmentTime: String,
    val status: String = "Received",  // Received, Under Repair, Ready for Pickup
    val imagePath: String = "",
    val createdAt: String = ""
)
