package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.utils.PreferencesHelper
import com.example.techcareservices.utils.ValidationHelper

/**
 * Login Activity - User and Admin login screen
 * Supports login via email/phone for users and username/password for admins
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var emailPhoneInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginButton: Button
    private lateinit var registerButton: Button
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var preferencesHelper: PreferencesHelper

    companion object {
        // Admin credentials
        private const val ADMIN_USERNAME = "admin"
        private const val ADMIN_PASSWORD = "admin123"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize views
        emailPhoneInput = findViewById(R.id.emailPhoneInput)
        passwordInput = findViewById(R.id.passwordInput)
        loginButton = findViewById(R.id.loginButton)
        registerButton = findViewById(R.id.goToRegisterButton)

        // Initialize helpers
        databaseHelper = DatabaseHelper(this)
        preferencesHelper = PreferencesHelper(this)

        // Set button listeners
        loginButton.setOnClickListener {
            performLogin()
        }

        registerButton.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun performLogin() {
        val credential = emailPhoneInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        // Validate inputs
        if (!ValidationHelper.isNotEmpty(credential)) {
            Toast.makeText(this, "Please enter username, email or phone number", Toast.LENGTH_SHORT).show()
            return
        }

        if (!ValidationHelper.isNotEmpty(password)) {
            Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show()
            return
        }

        // First check if it's admin login
        if (credential == ADMIN_USERNAME && password == ADMIN_PASSWORD) {
            Toast.makeText(this, "Admin login successful!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, AdminDashboardActivity::class.java))
            finish()
            return
        }

        // Otherwise, check if user exists and password matches
        val user = databaseHelper.getUserByEmailOrPhone(credential)
        if (user == null) {
            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
            return
        }

        if (user.password != password) {
            Toast.makeText(this, "Invalid password", Toast.LENGTH_SHORT).show()
            return
        }

        // User login successful - save session
        preferencesHelper.saveUserSession(user.id, user.name, user.email, user.phone)
        Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()

        // Navigate to main activity
        val mainActivityIntent = Intent(this, MainActivity::class.java)
        startActivity(mainActivityIntent)
        finish()
    }
}
