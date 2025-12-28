package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.adapters.AdminBookingAdapter
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.Booking

/**
 * Admin Dashboard Activity - View and manage all bookings
 * Allows admins to track service progress and update booking status
 */
class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var bookingListView: ListView
    private lateinit var refreshButton: Button
    private lateinit var logoutButton: Button
    private lateinit var addServiceButton: Button
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var adapter: AdminBookingAdapter
    private var allBookings: List<Booking> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        // Initialize database helper
        databaseHelper = DatabaseHelper(this)

        // Initialize views
        bookingListView = findViewById(R.id.adminBookingListView)
        refreshButton = findViewById(R.id.adminRefreshButton)
        logoutButton = findViewById(R.id.adminLogoutButton)
        addServiceButton = findViewById(R.id.addServiceButton)

        // Set button listeners
        refreshButton.setOnClickListener {
            loadAllBookings()
        }

        logoutButton.setOnClickListener {
            startActivity(Intent(this, SplashActivity::class.java))
            finish()
        }

        addServiceButton.setOnClickListener {
            startActivity(Intent(this, AddServiceActivity::class.java))
        }

        // Load bookings on initialization
        loadAllBookings()
    }

    private fun loadAllBookings() {
        allBookings = databaseHelper.getAllBookings()

        if (allBookings.isEmpty()) {
            Toast.makeText(this, "No bookings found", Toast.LENGTH_SHORT).show()
        } else {
            // Create and set adapter
            adapter = AdminBookingAdapter(
                this,
                allBookings.toMutableList(),
                { bookingId, newStatus ->
                    updateBookingStatus(bookingId, newStatus)
                },
                { booking ->
                    showBookingDetails(booking)
                }
            )
            bookingListView.adapter = adapter
        }
    }

    private fun updateBookingStatus(bookingId: Int, newStatus: String) {
        val result = databaseHelper.updateBookingStatus(bookingId, newStatus)
        if (result > 0) {
            Toast.makeText(this, "Status updated to: $newStatus", Toast.LENGTH_SHORT).show()
            loadAllBookings()
        } else {
            Toast.makeText(this, "Failed to update status", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showBookingDetails(booking: Booking) {
        val intent = Intent(this, BookingDetailActivity::class.java).apply {
            putExtra("booking_id", booking.id)
        }
        startActivity(intent)
    }
}
