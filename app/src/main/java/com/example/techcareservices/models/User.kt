package com.example.techcareservices.models

/**
 * User model representing a customer account
 */
data class User(
    val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String,
    val password: String,
    val createdAt: String = ""
)
