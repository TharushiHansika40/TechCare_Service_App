package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.Service

/**
 * Add Service Activity - Allow admins to add services for device types
 */
class AddServiceActivity : AppCompatActivity() {

    private lateinit var deviceTypeSpinner: Spinner
    private lateinit var serviceNameInput: EditText
    private lateinit var serviceDescriptionInput: EditText
    private lateinit var serviceCostInput: EditText
    private lateinit var addButton: Button
    private lateinit var backButton: Button
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_service)

        // Initialize views
        deviceTypeSpinner = findViewById(R.id.deviceTypeSpinner)
        serviceNameInput = findViewById(R.id.serviceNameInput)
        serviceDescriptionInput = findViewById(R.id.serviceDescriptionInput)
        serviceCostInput = findViewById(R.id.serviceCostInput)
        addButton = findViewById(R.id.addServiceButton)
        backButton = findViewById(R.id.backServiceButton)

        // Initialize database
        databaseHelper = DatabaseHelper(this)

        // Load device types into spinner
        loadDeviceTypes()

        // Set button listeners
        addButton.setOnClickListener {
            addNewService()
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun loadDeviceTypes() {
        val deviceTypes = databaseHelper.getAllDeviceTypes()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            deviceTypes
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        deviceTypeSpinner.adapter = adapter

        // Set preselected device type if passed from AddDeviceActivity
        val passedDeviceType = intent.getStringExtra("device_type")
        if (!passedDeviceType.isNullOrEmpty()) {
            val position = adapter.getPosition(passedDeviceType)
            if (position >= 0) {
                deviceTypeSpinner.setSelection(position)
            }
        }
    }

    private fun addNewService() {
        val deviceType = deviceTypeSpinner.selectedItem?.toString() ?: ""
        val serviceName = serviceNameInput.text.toString().trim()
        val description = serviceDescriptionInput.text.toString().trim()
        val costString = serviceCostInput.text.toString().trim()

        // Validate inputs
        if (deviceType.isEmpty()) {
            Toast.makeText(this, "Please select a device type", Toast.LENGTH_SHORT).show()
            return
        }

        if (serviceName.isEmpty()) {
            Toast.makeText(this, "Please enter service name", Toast.LENGTH_SHORT).show()
            return
        }

        if (description.isEmpty()) {
            Toast.makeText(this, "Please enter service description", Toast.LENGTH_SHORT).show()
            return
        }

        if (costString.isEmpty()) {
            Toast.makeText(this, "Please enter service cost", Toast.LENGTH_SHORT).show()
            return
        }

        val cost = try {
            costString.toDouble()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Invalid cost format", Toast.LENGTH_SHORT).show()
            return
        }

        // Create service with unique ID
        val serviceId = "SVC_${System.currentTimeMillis()}"
        val newService = Service(
            serviceId = serviceId,
            deviceType = deviceType,
            serviceName = serviceName,
            description = description,
            estimatedCost = cost
        )

        // Add service to database
        val result = databaseHelper.addNewService(newService)
        if (result > 0) {
            Toast.makeText(this, "Service added successfully!", Toast.LENGTH_SHORT).show()
            
            // Clear inputs
            serviceNameInput.text.clear()
            serviceDescriptionInput.text.clear()
            serviceCostInput.text.clear()

            // Go back to admin dashboard
            val intent = Intent(this, AdminDashboardActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Failed to add service", Toast.LENGTH_SHORT).show()
        }
    }
}
