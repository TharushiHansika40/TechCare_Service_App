package com.example.techcareservices.models

/**
 * Notification model representing notifications sent to users
 */
data class Notification(
    val id: Int = 0,
    val userId: Int,
    val bookingId: Int? = null,  // Optional, for booking-related notifications
    val type: String,  // "booking_confirmation", "status_update", "completion", "promotional"
    val title: String,
    val message: String,
    val isRead: Boolean = false,
    val createdAt: String = "",
    val actionUrl: String = ""  // Optional URL to navigate to
)
