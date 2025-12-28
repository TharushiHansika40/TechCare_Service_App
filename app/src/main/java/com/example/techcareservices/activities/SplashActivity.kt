package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.utils.PreferencesHelper

/**
 * Splash Activity - Initial screen shown when app starts
 * Checks user login status and navigates accordingly
 */
class SplashActivity : AppCompatActivity() {

    private lateinit var preferencesHelper: PreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        preferencesHelper = PreferencesHelper(this)

        // Delay for 2 seconds before navigating
        Handler(Looper.getMainLooper()).postDelayed({
            navigateToNextScreen()
        }, 2000)
    }

    private fun navigateToNextScreen() {
        val isLoggedIn = preferencesHelper.isLoggedIn()

        val intent = if (isLoggedIn) {
            // User already logged in, go to main activity
            Intent(this, MainActivity::class.java)
        } else {
            // User not logged in, go to login activity
            Intent(this, LoginActivity::class.java)
        }

        startActivity(intent)
        finish()
    }
}
