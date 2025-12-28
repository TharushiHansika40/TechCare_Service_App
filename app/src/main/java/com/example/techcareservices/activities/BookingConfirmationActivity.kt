package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper

/**
 * Booking Confirmation Activity - Shows booking summary after successful submission
 */
class BookingConfirmationActivity : AppCompatActivity() {

    private lateinit var confirmationMessageText: TextView
    private lateinit var bookingDetailsText: TextView
    private lateinit var continueShoppingButton: Button
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_confirmation)

        // Initialize views
        confirmationMessageText = findViewById(R.id.confirmationMessage)
        bookingDetailsText = findViewById(R.id.bookingDetails)
        continueShoppingButton = findViewById(R.id.continueShoppingButton)

        // Initialize database helper
        databaseHelper = DatabaseHelper(this)

        // Get booking ID from intent
        val bookingId = intent.getIntExtra("booking_id", -1)

        if (bookingId > 0) {
            val booking = databaseHelper.getBookingById(bookingId)
            if (booking != null) {
                // Display booking details
                confirmationMessageText.text = "Booking Confirmed!"
                val details = """
                    Service: ${booking.serviceName}
                    Device: ${booking.deviceType}
                    Date: ${booking.appointmentDate}
                    Time: ${booking.appointmentTime}
                    Method: ${booking.serviceMethod}
                    Status: ${booking.status}
                    
                    Booking ID: ${booking.id}
                    
                    You will receive a confirmation via SMS and email shortly.
                """.trimIndent()
                bookingDetailsText.text = details
            } else {
                Toast.makeText(this, "Booking not found", Toast.LENGTH_SHORT).show()
            }
        }

        continueShoppingButton.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        supportActionBar?.title = "Booking Confirmation"
    }
}
