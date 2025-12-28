package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper

/**
 * Add Device Activity - Allow admins to add new device types
 */
class AddDeviceActivity : AppCompatActivity() {

    private lateinit var deviceNameInput: EditText
    private lateinit var addButton: Button
    private lateinit var backButton: Button
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_device)

        // Initialize views
        deviceNameInput = findViewById(R.id.deviceNameInput)
        addButton = findViewById(R.id.addDeviceButton)
        backButton = findViewById(R.id.backDeviceButton)

        // Initialize database
        databaseHelper = DatabaseHelper(this)

        // Set button listeners
        addButton.setOnClickListener {
            addNewDevice()
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun addNewDevice() {
        val deviceName = deviceNameInput.text.toString().trim()

        // Validate input
        if (deviceName.isEmpty()) {
            Toast.makeText(this, "Please enter device name", Toast.LENGTH_SHORT).show()
            return
        }

        // Check if device type already exists
        val existingDevices = databaseHelper.getAllDeviceTypes()
        if (existingDevices.contains(deviceName)) {
            Toast.makeText(this, "Device type already exists", Toast.LENGTH_SHORT).show()
            return
        }

        // Add new device type
        val result = databaseHelper.addNewDeviceType(deviceName)
        if (result > 0) {
            Toast.makeText(this, "Device added successfully!", Toast.LENGTH_SHORT).show()
            deviceNameInput.text.clear()
            
            // Navigate to add service for this device
            val intent = Intent(this, AddServiceActivity::class.java).apply {
                putExtra("device_type", deviceName)
            }
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Failed to add device", Toast.LENGTH_SHORT).show()
        }
    }
}
