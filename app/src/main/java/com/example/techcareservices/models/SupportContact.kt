package com.example.techcareservices.models

/**
 * SupportContact model for customer support contact information
 */
data class SupportContact(
    val id: Int = 0,
    val contactType: String,  // "phone", "email", "whatsapp", "chat", "address"
    val value: String,  // Phone number, email, WhatsApp number, chat URL, or address
    val label: String,  // Display label
    val isActive: Boolean = true,
    val createdAt: String = ""
)
