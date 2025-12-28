package com.example.techcareservices.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.utils.PreferencesHelper

/**
 * Profile Activity - User profile management
 * View and edit user profile information
 */
class ProfileActivity : AppCompatActivity() {

    private lateinit var nameInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var updateButton: Button
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var preferencesHelper: PreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        nameInput = findViewById(R.id.profileNameInput)
        emailInput = findViewById(R.id.profileEmailInput)
        phoneInput = findViewById(R.id.profilePhoneInput)
        updateButton = findViewById(R.id.updateProfileButton)

        // Initialize helpers
        databaseHelper = DatabaseHelper(this)
        preferencesHelper = PreferencesHelper(this)

        // Load current user data
        loadUserProfile()

        // Handle update button
        updateButton.setOnClickListener {
            updateProfile()
        }

        supportActionBar?.title = "My Profile"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadUserProfile() {
        val userId = preferencesHelper.getUserId()
        val user = databaseHelper.getUserById(userId)

        if (user != null) {
            nameInput.setText(user.name)
            emailInput.setText(user.email)
            phoneInput.setText(user.phone)
        }
    }

    private fun updateProfile() {
        val name = nameInput.text.toString().trim()
        val email = emailInput.text.toString().trim()
        val phone = phoneInput.text.toString().trim()

        // Basic validation
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
            return
        }

        val userId = preferencesHelper.getUserId()
        val user = databaseHelper.getUserById(userId)

        if (user != null) {
            val updatedUser = user.copy(name = name, email = email, phone = phone)
            val result = databaseHelper.updateUser(updatedUser)

            if (result > 0) {
                preferencesHelper.saveUserSession(user.id, name, email, phone)
                Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Failed to update profile", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
