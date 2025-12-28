package com.example.techcareservices.activities

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper

/**
 * Booking Detail Activity - Show detailed information about a booking
 */
class BookingDetailActivity : AppCompatActivity() {

    private lateinit var detailsText: TextView
    private lateinit var updateStatusButton: Button
    private lateinit var databaseHelper: DatabaseHelper
    private var bookingId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_detail)

        // Initialize views
        detailsText = findViewById(R.id.bookingDetailsText)
        updateStatusButton = findViewById(R.id.updateStatusButton)

        // Initialize database helper
        databaseHelper = DatabaseHelper(this)

        // Get booking ID from intent
        bookingId = intent.getIntExtra("booking_id", -1)

        if (bookingId > 0) {
            loadBookingDetails()
        } else {
            Toast.makeText(this, "Invalid booking", Toast.LENGTH_SHORT).show()
        }

        // Handle update status button
        updateStatusButton.setOnClickListener {
            updateBookingStatus()
        }

        supportActionBar?.title = "Booking Details"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadBookingDetails() {
        val booking = databaseHelper.getBookingById(bookingId)
        if (booking != null) {
            val details = """
                Booking ID: ${booking.id}
                Service: ${booking.serviceName}
                Device Type: ${booking.deviceType}
                Issue: ${booking.issueDescription}
                
                Service Method: ${booking.serviceMethod}
                Appointment Date: ${booking.appointmentDate}
                Appointment Time: ${booking.appointmentTime}
                
                Current Status: ${booking.status}
                Booked On: ${booking.createdAt}
            """.trimIndent()
            detailsText.text = details
        }
    }

    private fun updateBookingStatus() {
        val booking = databaseHelper.getBookingById(bookingId)
        if (booking != null) {
            val newStatus = when (booking.status) {
                "Received" -> "Under Repair"
                "Under Repair" -> "Ready for Pickup"
                "Ready for Pickup" -> "Completed"
                else -> "Received"
            }

            val result = databaseHelper.updateBookingStatus(bookingId, newStatus)
            if (result > 0) {
                Toast.makeText(this, "Status updated to: $newStatus", Toast.LENGTH_SHORT).show()
                loadBookingDetails()
            } else {
                Toast.makeText(this, "Failed to update status", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
