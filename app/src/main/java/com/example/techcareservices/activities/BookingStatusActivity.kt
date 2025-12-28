package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.techcareservices.R
import com.example.techcareservices.adapters.BookingAdapter
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.utils.PreferencesHelper

/**
 * Booking Status Activity - Display user's bookings and track status
 */
class BookingStatusActivity : AppCompatActivity() {

    private lateinit var bookingsRecyclerView: RecyclerView
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var preferencesHelper: PreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_status)

        // Initialize views
        bookingsRecyclerView = findViewById(R.id.bookingsRecyclerView)

        // Initialize helpers
        databaseHelper = DatabaseHelper(this)
        preferencesHelper = PreferencesHelper(this)

        // Set up RecyclerView
        bookingsRecyclerView.layoutManager = LinearLayoutManager(this)

        // Load and display user's bookings
        loadBookings()

        supportActionBar?.title = "My Bookings"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadBookings() {
        val userId = preferencesHelper.getUserId()
        val bookings = databaseHelper.getBookingsByUserId(userId)

        if (bookings.isEmpty()) {
            Toast.makeText(this, "No bookings found", Toast.LENGTH_SHORT).show()
            return
        }

        val adapter = BookingAdapter(
            bookings,
            { booking ->
                // Handle item click
                Toast.makeText(this, "Booking ID: ${booking.id}", Toast.LENGTH_SHORT).show()
            },
            { booking ->
                // Handle view details click
                val intent = Intent(this, BookingDetailActivity::class.java)
                intent.putExtra("booking_id", booking.id)
                startActivity(intent)
            }
        )
        bookingsRecyclerView.adapter = adapter
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
