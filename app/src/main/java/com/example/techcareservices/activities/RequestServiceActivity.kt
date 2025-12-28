package com.example.techcareservices.activities

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.GridView
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.techcareservices.R
import com.example.techcareservices.adapters.TimeSlotAdapter
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.Booking
import com.example.techcareservices.models.TimeSlot
import com.example.techcareservices.utils.PreferencesHelper
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * Request Service Activity - Form to submit a service request
 * User provides issue details, schedules pickup/dropoff with available time slots, and uploads device image
 */
class RequestServiceActivity : AppCompatActivity() {

    companion object {
        private const val IMAGE_PICK_REQUEST = 1001
    }

    private lateinit var serviceNameText: TextView
    private lateinit var deviceTypeText: TextView
    private lateinit var descriptionText: TextView
    private lateinit var costText: TextView
    private lateinit var issueDescriptionInput: EditText
    private lateinit var dateInput: EditText
    private lateinit var serviceMethodGroup: RadioGroup
    private lateinit var uploadImageButton: Button
    private lateinit var submitButton: Button
    private lateinit var deviceImageView: ImageView
    private lateinit var timeSlotGridView: GridView
    private lateinit var databaseHelper: DatabaseHelper
    private lateinit var preferencesHelper: PreferencesHelper

    private var serviceId: String = ""
    private var serviceName: String = ""
    private var deviceType: String = ""
    private var selectedDate: String = ""
    private var selectedTime: String = ""
    private var selectedTimeSlot: TimeSlot? = null
    private var selectedServiceMethod: String = "Home Pickup"
    private var imagePath: String = ""
    private var photoUri: Uri? = null
    private var timeSlots: List<TimeSlot> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_request_service)

        // Initialize views
        serviceNameText = findViewById(R.id.serviceNameDisplay)
        deviceTypeText = findViewById(R.id.deviceTypeDisplay)
        descriptionText = findViewById(R.id.serviceDescriptionDisplay)
        costText = findViewById(R.id.estimatedCostDisplay)
        issueDescriptionInput = findViewById(R.id.issueDescriptionInput)
        dateInput = findViewById(R.id.appointmentDateInput)
        serviceMethodGroup = findViewById(R.id.serviceMethodGroup)
        uploadImageButton = findViewById(R.id.uploadImageButton)
        submitButton = findViewById(R.id.submitRequestButton)
        deviceImageView = findViewById(R.id.deviceImageView)
        timeSlotGridView = findViewById(R.id.timeSlotGridView)

        // Initialize helpers
        databaseHelper = DatabaseHelper(this)
        preferencesHelper = PreferencesHelper(this)

        // Get service details from intent
        serviceId = intent.getStringExtra("service_id") ?: ""
        serviceName = intent.getStringExtra("service_name") ?: ""
        deviceType = intent.getStringExtra("device_type") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val estimatedCost = intent.getDoubleExtra("estimated_cost", 0.0)

        // Display service details
        serviceNameText.text = serviceName
        deviceTypeText.text = "Device: $deviceType"
        descriptionText.text = description
        costText.text = "Estimated Cost: Rs. $estimatedCost"

        // Set up date picker
        dateInput.setOnClickListener {
            showDatePicker()
        }

        // Load and display time slots
        loadTimeSlots()

        // Handle image upload
        uploadImageButton.setOnClickListener {
            pickImageFromGallery()
        }

        // Handle service method selection
        serviceMethodGroup.setOnCheckedChangeListener { _, checkedId ->
            selectedServiceMethod = when (checkedId) {
                R.id.homePickupOption -> "Home Pickup"
                R.id.dropoffOption -> "Drop-off"
                else -> "Home Pickup"
            }
        }

        // Handle submit button
        submitButton.setOnClickListener {
            submitServiceRequest()
        }

        supportActionBar?.title = "Request Service"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadTimeSlots() {
        timeSlots = TimeSlot.getAvailableSlots()
        val adapter = TimeSlotAdapter(
            this,
            timeSlots.toMutableList(),
            { selectedSlot ->
                selectedTimeSlot = selectedSlot
                selectedTime = "${selectedSlot.startTime} - ${selectedSlot.endTime}"
                Toast.makeText(this, "Selected: ${selectedSlot.displayText}", Toast.LENGTH_SHORT).show()
            }
        )
        timeSlotGridView.adapter = adapter
    }

    private fun pickImageFromGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(intent, IMAGE_PICK_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK && requestCode == IMAGE_PICK_REQUEST) {
            val selectedImage = data?.data
            if (selectedImage != null) {
                try {
                    // Get the image bitmap
                    val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, selectedImage)
                    
                    // Display image in preview
                    deviceImageView.setImageBitmap(bitmap)
                    
                    // Save image to app directory
                    imagePath = saveImageToAppDirectory(bitmap)
                    
                    Toast.makeText(this, "Image selected successfully", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this, "Failed to load image: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                selectedDate = String.format(
                    Locale.getDefault(),
                    "%02d/%02d/%04d",
                    selectedDay,
                    selectedMonth + 1,
                    selectedYear
                )
                dateInput.setText(selectedDate)
            },
            year, month, day
        )
        datePickerDialog.datePicker.minDate = calendar.timeInMillis
        datePickerDialog.show()
    }

    private fun submitServiceRequest() {
        val issueDescription = issueDescriptionInput.text.toString().trim()

        // Validate inputs
        if (issueDescription.isEmpty()) {
            Toast.makeText(this, "Please describe the issue", Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedDate.isEmpty()) {
            Toast.makeText(this, "Please select appointment date", Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedTimeSlot == null) {
            Toast.makeText(this, "Please select a time slot", Toast.LENGTH_SHORT).show()
            return
        }

        // Create booking
        val userId = preferencesHelper.getUserId()
        val booking = Booking(
            userId = userId,
            serviceId = serviceId,
            deviceType = deviceType,
            serviceName = serviceName,
            issueDescription = issueDescription,
            serviceMethod = selectedServiceMethod,
            appointmentDate = selectedDate,
            appointmentTime = selectedTime,
            status = "Received",
            imagePath = imagePath  // Include image path
        )

        // Save to database
        val result = databaseHelper.createBooking(booking)
        if (result > 0) {
            Toast.makeText(this, "Service request submitted successfully!", Toast.LENGTH_SHORT).show()

            // Show booking confirmation
            val intent = Intent(this, BookingConfirmationActivity::class.java)
            intent.putExtra("booking_id", result.toInt())
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Failed to submit request. Please try again.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun saveImageToAppDirectory(bitmap: Bitmap): String {
        try {
            val filename = "device_${System.currentTimeMillis()}.jpg"
            val file = File(getExternalFilesDir(null), filename)
            
            val outputStream = file.outputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 85, outputStream)
            outputStream.flush()
            outputStream.close()
            
            return file.absolutePath
        } catch (e: Exception) {
            Toast.makeText(this, "Error saving image: ${e.message}", Toast.LENGTH_SHORT).show()
            return ""
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
