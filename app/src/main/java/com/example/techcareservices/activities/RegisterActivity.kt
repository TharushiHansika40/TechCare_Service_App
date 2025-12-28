package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.User
import com.example.techcareservices.utils.ValidationHelper

/**
 * Register Activity - User registration screen
 * Users can register with email or phone and create an account
 */
class RegisterActivity : AppCompatActivity() {

    private lateinit var nameInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var confirmPasswordInput: EditText
    private lateinit var registerButton: Button
    private lateinit var backToLoginButton: Button
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Initialize views
        nameInput = findViewById(R.id.nameInput)
        emailInput = findViewById(R.id.emailInput)
        phoneInput = findViewById(R.id.phoneInput)
        passwordInput = findViewById(R.id.passwordInput)
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput)
        registerButton = findViewById(R.id.registerButton)
        backToLoginButton = findViewById(R.id.backToLoginButton)

        // Initialize database helper
        databaseHelper = DatabaseHelper(this)

        // Set button listeners
        registerButton.setOnClickListener {
            performRegistration()
        }

        backToLoginButton.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun performRegistration() {
        val name = nameInput.text.toString().trim()
        val email = emailInput.text.toString().trim()
        val phone = phoneInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()
        val confirmPassword = confirmPasswordInput.text.toString().trim()

        // Validate name
        if (!ValidationHelper.isValidName(name)) {
            Toast.makeText(this, "Please enter a valid name (at least 2 characters)", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate email (optional but if provided, must be valid)
        if (email.isNotEmpty() && !ValidationHelper.isValidEmail(email)) {
            Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate phone
        if (!ValidationHelper.isValidPhone(phone)) {
            Toast.makeText(this, "Please enter a valid phone number (10+ digits)", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate password
        if (!ValidationHelper.isValidPassword(password)) {
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate password confirmation
        if (password != confirmPassword) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            return
        }

        // Check if email already exists
        if (email.isNotEmpty() && databaseHelper.getUserByEmailOrPhone(email) != null) {
            Toast.makeText(this, "Email already registered", Toast.LENGTH_SHORT).show()
            return
        }

        // Check if phone already exists
        if (databaseHelper.getUserByEmailOrPhone(phone) != null) {
            Toast.makeText(this, "Phone number already registered", Toast.LENGTH_SHORT).show()
            return
        }

        // Create and save new user
        val newUser = User(
            name = name,
            email = email,
            phone = phone,
            password = password
        )

        val result = databaseHelper.registerUser(newUser)
        if (result > 0) {
            Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Registration failed. Please try again.", Toast.LENGTH_SHORT).show()
        }
    }
}
