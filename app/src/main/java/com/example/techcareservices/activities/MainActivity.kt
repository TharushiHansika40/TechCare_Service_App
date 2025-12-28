package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.GridView
import android.widget.SimpleAdapter
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.utils.PreferencesHelper

/**
 * Main Activity - Dashboard with device categories
 * Shows all available device types that can be serviced
 */
class MainActivity : AppCompatActivity() {

    private lateinit var welcomeText: TextView
    private lateinit var deviceGrid: GridView
    private lateinit var profileButton: Button
    private lateinit var bookingStatusButton: Button
    private lateinit var supportButton: Button
    private lateinit var logoutButton: Button
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var preferencesHelper: PreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        welcomeText = findViewById(R.id.welcomeText)
        deviceGrid = findViewById(R.id.deviceGrid)
        profileButton = findViewById(R.id.profileButton)
        bookingStatusButton = findViewById(R.id.bookingStatusButton)
        supportButton = findViewById(R.id.supportButton)
        logoutButton = findViewById(R.id.logoutButton)

        // Initialize helpers
        databaseHelper = DatabaseHelper(this)
        preferencesHelper = PreferencesHelper(this)

        // Set welcome text
        val userName = preferencesHelper.getUserName()
        welcomeText.text = "Welcome, $userName!"

        // Load and display device types
        loadDeviceCategories()

        // Set button listeners
        profileButton.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        bookingStatusButton.setOnClickListener {
            startActivity(Intent(this, BookingStatusActivity::class.java))
        }

        supportButton.setOnClickListener {
            startActivity(Intent(this, SupportActivity::class.java))
        }

        logoutButton.setOnClickListener {
            preferencesHelper.clearSession()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // Handle device selection
        deviceGrid.setOnItemClickListener { _, _, position, _ ->
            val deviceTypes = databaseHelper.getAllDeviceTypes()
            if (position < deviceTypes.size) {
                val selectedDevice = deviceTypes[position]
                val intent = Intent(this, ServiceListActivity::class.java)
                intent.putExtra("device_type", selectedDevice)
                startActivity(intent)
            }
        }
    }

    private fun loadDeviceCategories() {
        val deviceTypes = databaseHelper.getAllDeviceTypes()

        // Create list for grid adapter
        val deviceList = mutableListOf<Map<String, Any>>()
        val icons = listOf(
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground,
            R.drawable.ic_launcher_foreground
        )

        for ((index, device) in deviceTypes.withIndex()) {
            deviceList.add(
                mapOf(
                    "device" to device,
                    "icon" to (if (index < icons.size) icons[index] else R.drawable.ic_launcher_foreground)
                )
            )
        }

        // Set up adapter
        val adapter = SimpleAdapter(
            this,
            deviceList,
            R.layout.item_device_grid,
            arrayOf("device", "icon"),
            intArrayOf(R.id.deviceName, R.id.deviceIcon)
        )
        deviceGrid.adapter = adapter
    }
}
