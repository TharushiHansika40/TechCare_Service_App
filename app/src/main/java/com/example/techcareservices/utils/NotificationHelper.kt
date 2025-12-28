package com.example.techcareservices.utils

import android.content.Context
import android.app.NotificationManager
import android.app.NotificationChannel
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.Notification

/**
 * NotificationManager utility class to handle all notification operations
 * Creates and manages local notifications for various events
 */
class NotificationHelper(private val context: Context) {

    private val dbHelper = DatabaseHelper(context)
    private val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    private val channelId = "techcare_services_notifications"

    init {
        createNotificationChannel()
    }

    /**
     * Create notification channel for Android 8.0+
     */
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "TechCare Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notifications for TechCare Services bookings and updates"
                enableVibration(true)
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    /**
     * Send booking confirmation notification
     */
    fun sendBookingConfirmation(userId: Int, bookingId: Int, serviceName: String, appointmentDate: String) {
        val title = "Booking Confirmed"
        val message = "Your $serviceName booking for $appointmentDate has been confirmed"
        
        createNotification(
            userId = userId,
            bookingId = bookingId,
            type = "booking_confirmation",
            title = title,
            message = message,
            actionUrl = "booking_detail?id=$bookingId"
        )
        
        showSystemNotification(title, message, bookingId)
    }

    /**
     * Send repair status update notification
     */
    fun sendStatusUpdate(userId: Int, bookingId: Int, status: String, deviceName: String) {
        val title = "Repair Status Update"
        val statusMessage = when (status) {
            "Received" -> "We received your $deviceName for repair"
            "In Progress" -> "Your $deviceName repair is in progress"
            "Under Repair" -> "Your $deviceName is under repair"
            "Pending" -> "Awaiting parts for your $deviceName repair"
            "Ready for Pickup" -> "Your $deviceName is ready for pickup!"
            else -> "Status: $status"
        }
        val message = statusMessage
        
        createNotification(
            userId = userId,
            bookingId = bookingId,
            type = "status_update",
            title = title,
            message = message,
            actionUrl = "booking_detail?id=$bookingId"
        )
        
        showSystemNotification(title, message, bookingId)
    }

    /**
     * Send repair completion notification
     */
    fun sendCompletionAlert(userId: Int, bookingId: Int, deviceName: String, totalCost: String) {
        val title = "Repair Completed"
        val message = "Your $deviceName repair is complete! Total cost: $totalCost. Ready for pickup."
        
        createNotification(
            userId = userId,
            bookingId = bookingId,
            type = "completion",
            title = title,
            message = message,
            actionUrl = "booking_detail?id=$bookingId"
        )
        
        showSystemNotification(title, message, bookingId)
    }

    /**
     * Send promotional offer notification
     */
    fun sendPromotionalOffer(userId: Int, title: String, message: String, offerDetails: String = "") {
        val fullMessage = if (offerDetails.isNotEmpty()) "$message - $offerDetails" else message
        
        createNotification(
            userId = userId,
            bookingId = null,
            type = "promotional",
            title = title,
            message = fullMessage,
            actionUrl = "promotions"
        )
        
        showSystemNotification(title, fullMessage, 9999)
    }

    /**
     * Send general notification
     */
    fun sendGeneralNotification(userId: Int, title: String, message: String, bookingId: Int? = null) {
        createNotification(
            userId = userId,
            bookingId = bookingId,
            type = "general",
            title = title,
            message = message
        )
        
        showSystemNotification(title, message, bookingId ?: 9999)
    }

    /**
     * Create notification record in database
     */
    private fun createNotification(
        userId: Int,
        bookingId: Int?,
        type: String,
        title: String,
        message: String,
        actionUrl: String = ""
    ) {
        val notification = Notification(
            userId = userId,
            bookingId = bookingId,
            type = type,
            title = title,
            message = message,
            actionUrl = actionUrl
        )
        dbHelper.createNotification(notification)
    }

    /**
     * Display system notification in notification tray
     */
    private fun showSystemNotification(title: String, message: String, notificationId: Int) {
        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        notificationManager.notify(notificationId, builder.build())
    }

    /**
     * Get user notifications
     */
    fun getUserNotifications(userId: Int): List<Notification> {
        return dbHelper.getNotificationsByUserId(userId)
    }

    /**
     * Get unread notification count
     */
    fun getUnreadCount(userId: Int): Int {
        return dbHelper.getUnreadNotificationCount(userId)
    }

    /**
     * Mark notification as read
     */
    fun markAsRead(notificationId: Int) {
        dbHelper.markNotificationAsRead(notificationId)
    }

    /**
     * Mark all notifications as read
     */
    fun markAllAsRead(userId: Int) {
        dbHelper.markAllNotificationsAsRead(userId)
    }

    /**
     * Delete notification
     */
    fun deleteNotification(notificationId: Int) {
        dbHelper.deleteNotification(notificationId)
    }
}
