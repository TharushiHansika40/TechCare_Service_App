package com.example.techcareservices.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * Preferences helper for managing SharedPreferences
 */
class PreferencesHelper(context: Context) {

    private val preferences: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "techcare_prefs"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_PHONE = "user_phone"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }

    // Save user session after login
    fun saveUserSession(userId: Int, name: String, email: String, phone: String) {
        preferences.edit().apply {
            putInt(KEY_USER_ID, userId)
            putString(KEY_USER_NAME, name)
            putString(KEY_USER_EMAIL, email)
            putString(KEY_USER_PHONE, phone)
            putBoolean(KEY_IS_LOGGED_IN, true)
            apply()
        }
    }

    // Get current logged-in user ID
    fun getUserId(): Int {
        return preferences.getInt(KEY_USER_ID, -1)
    }

    // Get current logged-in user name
    fun getUserName(): String {
        return preferences.getString(KEY_USER_NAME, "") ?: ""
    }

    // Get current logged-in user email
    fun getUserEmail(): String {
        return preferences.getString(KEY_USER_EMAIL, "") ?: ""
    }

    // Get current logged-in user phone
    fun getUserPhone(): String {
        return preferences.getString(KEY_USER_PHONE, "") ?: ""
    }

    // Check if user is logged in
    fun isLoggedIn(): Boolean {
        return preferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    // Clear session (logout)
    fun clearSession() {
        preferences.edit().clear().apply()
    }
}
