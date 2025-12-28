package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R

/**
 * Admin Login Activity - Admin authentication screen
 * Uses predefined admin credentials for security
 */
class AdminLoginActivity : AppCompatActivity() {

    private lateinit var usernameInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var backButton: Button

    companion object {
        // Simple admin credentials (hardcoded for this demo)
        // In production, these should be stored securely
        private const val ADMIN_USERNAME = "admin"
        private const val ADMIN_PASSWORD = "admin123"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize views
        usernameInput = findViewById(R.id.emailPhoneInput)
        passwordInput = findViewById(R.id.passwordInput)
        loginButton = findViewById(R.id.loginButton)


        // Set button listeners
        loginButton.setOnClickListener {
            performAdminLogin()
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun performAdminLogin() {
        val username = usernameInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        // Validate inputs
        if (username.isEmpty()) {
            Toast.makeText(this, "Please enter username", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show()
            return
        }

        // Check admin credentials
        if (username == ADMIN_USERNAME && password == ADMIN_PASSWORD) {
            // Login successful - navigate to admin dashboard
            Toast.makeText(this, "Admin login successful!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, AdminDashboardActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Invalid admin credentials", Toast.LENGTH_SHORT).show()
        }
    }
}
