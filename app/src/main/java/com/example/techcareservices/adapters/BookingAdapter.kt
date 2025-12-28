package com.example.techcareservices.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.techcareservices.R
import com.example.techcareservices.models.Booking

/**
 * Adapter for displaying list of bookings in RecyclerView
 */
class BookingAdapter(
    private val bookings: List<Booking>,
    private val onItemClick: (Booking) -> Unit,
    private val onViewDetailsClick: (Booking) -> Unit
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_booking, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        holder.bind(booking)
    }

    override fun getItemCount(): Int = bookings.size

    inner class BookingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val serviceNameText: TextView = itemView.findViewById(R.id.bookingServiceName)
        private val deviceTypeText: TextView = itemView.findViewById(R.id.bookingDeviceType)
        private val statusText: TextView = itemView.findViewById(R.id.bookingStatus)
        private val dateText: TextView = itemView.findViewById(R.id.bookingDate)
        private val detailsButton: Button = itemView.findViewById(R.id.viewDetailsButton)

        fun bind(booking: Booking) {
            serviceNameText.text = booking.serviceName
            deviceTypeText.text = "Device: ${booking.deviceType}"
            statusText.text = "Status: ${booking.status}"
            dateText.text = "Date: ${booking.appointmentDate}"

            // Set status color based on current status
            val statusColor = when (booking.status) {
                "Received" -> android.graphics.Color.parseColor("#FF9800")
                "Under Repair" -> android.graphics.Color.parseColor("#2196F3")
                "Ready for Pickup" -> android.graphics.Color.parseColor("#4CAF50")
                else -> android.graphics.Color.GRAY
            }
            statusText.setTextColor(statusColor)

            detailsButton.setOnClickListener {
                onViewDetailsClick(booking)
            }

            itemView.setOnClickListener {
                onItemClick(booking)
            }
        }
    }
}
