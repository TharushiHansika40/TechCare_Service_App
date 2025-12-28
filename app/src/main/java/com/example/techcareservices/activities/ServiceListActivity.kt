package com.example.techcareservices.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.techcareservices.R
import com.example.techcareservices.adapters.ServiceAdapter
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.Service

/**
 * Service List Activity - Display services for selected device type
 */
class ServiceListActivity : AppCompatActivity() {

    private lateinit var servicesRecyclerView: RecyclerView
    private lateinit var databaseHelper: DatabaseHelper
    private var deviceType: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_list)

        // Initialize views
        servicesRecyclerView = findViewById(R.id.servicesRecyclerView)

        // Initialize database helper
        databaseHelper = DatabaseHelper(this)

        // Get device type from intent
        deviceType = intent.getStringExtra("device_type") ?: ""

        // Set up RecyclerView
        servicesRecyclerView.layoutManager = LinearLayoutManager(this)

        // Load and display services
        loadServices()

        // Set up back button
        supportActionBar?.title = "$deviceType Services"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadServices() {
        val services = databaseHelper.getServicesByDeviceType(deviceType)

        if (services.isEmpty()) {
            Toast.makeText(this, "No services available", Toast.LENGTH_SHORT).show()
            return
        }

        val adapter = ServiceAdapter(services) { service ->
            onServiceSelected(service)
        }
        servicesRecyclerView.adapter = adapter
    }

    private fun onServiceSelected(service: Service) {
        // Navigate to request service activity with selected service
        val intent = Intent(this, RequestServiceActivity::class.java)
        intent.putExtra("service_id", service.serviceId)
        intent.putExtra("service_name", service.serviceName)
        intent.putExtra("device_type", service.deviceType)
        intent.putExtra("description", service.description)
        intent.putExtra("estimated_cost", service.estimatedCost)
        startActivity(intent)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
