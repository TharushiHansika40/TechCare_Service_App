package com.example.techcareservices.models

/**
 * FAQ model representing frequently asked questions
 */
data class FAQ(
    val id: Int = 0,
    val category: String,  // "General", "Booking", "Services", "Payment", "Repair"
    val question: String,
    val answer: String,
    val createdAt: String = ""
)
