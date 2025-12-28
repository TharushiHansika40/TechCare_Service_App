package com.example.techcareservices.utils

import android.util.Patterns

/**
 * Validation helper class for form validation
 */
object ValidationHelper {

    /**
     * Validate email format
     */
    fun isValidEmail(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    /**
     * Validate phone number (10 digits for most countries)
     */
    fun isValidPhone(phone: String): Boolean {
        return phone.isNotEmpty() && phone.length >= 10 && phone.all { it.isDigit() }
    }

    /**
     * Validate password (minimum 6 characters)
     */
    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    /**
     * Check if field is not empty
     */
    fun isNotEmpty(text: String): Boolean {
        return text.trim().isNotEmpty()
    }

    /**
     * Validate name (at least 2 characters)
     */
    fun isValidName(name: String): Boolean {
        return name.trim().length >= 2
    }
}
