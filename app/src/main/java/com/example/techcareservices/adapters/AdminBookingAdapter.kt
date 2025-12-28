package com.example.techcareservices.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView
import com.example.techcareservices.R
import com.example.techcareservices.models.Booking

/**
 * Admin Booking Adapter - Display all bookings with status management
 * Allows admins to update booking status (Received / Under Repair / Ready for pickup)
 */
class AdminBookingAdapter(
    context: Context,
    private val bookings: MutableList<Booking>,
    private val onStatusUpdate: (Int, String) -> Unit,
    private val onItemClick: (Booking) -> Unit
) : ArrayAdapter<Booking>(context, 0, bookings) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var view = convertView
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_admin_booking, parent, false)
        }

        val booking = getItem(position) ?: return view

        // Initialize views
        val bookingIdText: TextView = view.findViewById(R.id.adminBookingId)
        val serviceNameText: TextView = view.findViewById(R.id.adminServiceName)
        val deviceTypeText: TextView = view.findViewById(R.id.adminDeviceType)
        val statusText: TextView = view.findViewById(R.id.adminStatus)
        val appointmentText: TextView = view.findViewById(R.id.adminAppointmentInfo)
        val repairingButton: Button = view.findViewById(R.id.statusUnderRepairButton)
        val readyButton: Button = view.findViewById(R.id.statusReadyButton)
        val detailsButton: Button = view.findViewById(R.id.adminDetailsButton)

        // Set text values
        bookingIdText.text = "Booking #${booking.id}"
        serviceNameText.text = "Service: ${booking.serviceName}"
        deviceTypeText.text = "Device: ${booking.deviceType}"
        statusText.text = "Status: ${booking.status}"
        appointmentText.text = "Date: ${booking.appointmentDate} | Time: ${booking.appointmentTime}"

        // Highlight current status button
        val statusColor = when (booking.status) {
            "Received" -> android.graphics.Color.parseColor("#4CAF50")
            "Under Repair" -> android.graphics.Color.parseColor("#FF9800")
            "Ready for pickup" -> android.graphics.Color.parseColor("#2196F3")
            else -> android.graphics.Color.GRAY
        }

        // Set button listeners for status updates
        repairingButton.setOnClickListener {
            onStatusUpdate(booking.id, "Under Repair")
        }

        readyButton.setOnClickListener {
            onStatusUpdate(booking.id, "Ready for pickup")
        }

        detailsButton.setOnClickListener {
            onItemClick(booking)
        }

        return view
    }
}
