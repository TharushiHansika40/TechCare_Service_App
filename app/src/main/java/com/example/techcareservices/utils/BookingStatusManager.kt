package com.example.techcareservices.utils

import android.content.Context
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.Booking

/**
 * BookingStatusManager handles tracking and updating repair statuses
 * Automatically sends notifications when status changes
 */
class BookingStatusManager(private val context: Context) {

    private val dbHelper = DatabaseHelper(context)
    private val notificationHelper = NotificationHelper(context)

    companion object {
        const val STATUS_RECEIVED = "Received"
        const val STATUS_IN_PROGRESS = "Under Repair"
        const val STATUS_PENDING = "Pending"
        const val STATUS_READY = "Ready for Pickup"
        const val STATUS_COMPLETED = "Completed"
        const val STATUS_CANCELLED = "Cancelled"
    }

    /**
     * Update booking status and send notification
     */
    fun updateBookingStatus(bookingId: Int, newStatus: String): Boolean {
        return try {
            val booking = dbHelper.getBookingById(bookingId)
            if (booking != null) {
                dbHelper.updateBookingStatus(bookingId, newStatus)
                
                // Send appropriate notification based on status
                notificationHelper.sendStatusUpdate(
                    userId = booking.userId,
                    bookingId = bookingId,
                    status = newStatus,
                    deviceName = booking.deviceType
                )
                true
            } else {
                false
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Mark booking as completed and send completion notification
     */
    fun completeBooking(bookingId: Int, totalCost: String = "TBD"): Boolean {
        return try {
            val booking = dbHelper.getBookingById(bookingId)
            if (booking != null) {
                dbHelper.updateBookingStatus(bookingId, STATUS_COMPLETED)
                
                notificationHelper.sendCompletionAlert(
                    userId = booking.userId,
                    bookingId = bookingId,
                    deviceName = booking.deviceType,
                    totalCost = totalCost
                )
                true
            } else {
                false
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Get current booking status
     */
    fun getBookingStatus(bookingId: Int): String? {
        return dbHelper.getBookingById(bookingId)?.status
    }

    /**
     * Get all bookings for a user
     */
    fun getUserBookings(userId: Int): List<Booking> {
        return dbHelper.getBookingsByUserId(userId)
    }

    /**
     * Get all active bookings (not completed or cancelled)
     */
    fun getActiveBookings(userId: Int): List<Booking> {
        val allBookings = dbHelper.getBookingsByUserId(userId)
        return allBookings.filter { 
            it.status != STATUS_COMPLETED && it.status != STATUS_CANCELLED 
        }
    }

    /**
     * Get pending bookings (waiting for parts or in queue)
     */
    fun getPendingBookings(): List<Booking> {
        val allBookings = dbHelper.getAllBookings()
        return allBookings.filter { 
            it.status == STATUS_PENDING || it.status == STATUS_RECEIVED 
        }
    }

    /**
     * Get ready for pickup bookings
     */
    fun getReadyBookings(): List<Booking> {
        val allBookings = dbHelper.getAllBookings()
        return allBookings.filter { 
            it.status == STATUS_READY 
        }
    }

    /**
     * Cancel booking with reason
     */
    fun cancelBooking(bookingId: Int, reason: String = ""): Boolean {
        return try {
            val booking = dbHelper.getBookingById(bookingId)
            if (booking != null) {
                dbHelper.updateBookingStatus(bookingId, STATUS_CANCELLED)
                
                val message = if (reason.isNotEmpty()) {
                    "Your booking has been cancelled. Reason: $reason"
                } else {
                    "Your booking has been cancelled."
                }
                
                notificationHelper.sendGeneralNotification(
                    userId = booking.userId,
                    title = "Booking Cancelled",
                    message = message,
                    bookingId = bookingId
                )
                true
            } else {
                false
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Send bulk status update to multiple users
     */
    fun sendBulkStatusUpdate(bookingIds: List<Int>, status: String): Int {
        var successCount = 0
        for (bookingId in bookingIds) {
            if (updateBookingStatus(bookingId, status)) {
                successCount++
            }
        }
        return successCount
    }

    /**
     * Get booking status statistics
     */
    fun getBookingStatusStats(): Map<String, Int> {
        val allBookings = dbHelper.getAllBookings()
        return allBookings.groupingBy { it.status }.eachCount()
    }

    /**
     * Check if booking is overdue (repair taking longer than expected)
     */
    fun isBookingOverdue(bookingId: Int, expectedDays: Int = 5): Boolean {
        val booking = dbHelper.getBookingById(bookingId) ?: return false
        
        val createdDate = booking.createdAt.split(" ")[0]
        val createdTime = try {
            java.text.SimpleDateFormat("yyyy-MM-dd").parse(createdDate)?.time ?: 0L
        } catch (e: Exception) {
            0L
        }
        
        val currentTime = System.currentTimeMillis()
        val daysDifference = (currentTime - createdTime) / (1000 * 60 * 60 * 24)
        
        return daysDifference > expectedDays && booking.status != STATUS_COMPLETED && booking.status != STATUS_CANCELLED
    }
}
