package com.example.techcareservices.activities

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.techcareservices.R
import com.example.techcareservices.database.DatabaseHelper
import com.example.techcareservices.models.Notification
import com.example.techcareservices.utils.NotificationHelper
import com.example.techcareservices.utils.PreferencesHelper

/**
 * Notifications Activity - Display all notifications for user
 */
class NotificationsActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var notificationHelper: NotificationHelper
    private lateinit var preferencesHelper: PreferencesHelper
    private lateinit var notificationsListView: ListView
    private lateinit var emptyView: TextView
    private var currentUserId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        dbHelper = DatabaseHelper(this)
        notificationHelper = NotificationHelper(this)
        preferencesHelper = PreferencesHelper(this)

        // Get current user ID
        currentUserId = preferencesHelper.getUserId()

        // Initialize views
        notificationsListView = findViewById(R.id.notificationsListView)
        emptyView = findViewById(R.id.emptyNotificationsView)

        supportActionBar?.title = "Notifications"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Load and display notifications
        displayNotifications()

        // Setup list view interactions
        setupListViewInteractions()

        // Mark all as read when viewing
        notificationHelper.markAllAsRead(currentUserId)
    }

    private fun displayNotifications() {
        val notifications = notificationHelper.getUserNotifications(currentUserId)

        if (notifications.isEmpty()) {
            emptyView.visibility = View.VISIBLE
            notificationsListView.visibility = View.GONE
            return
        }

        emptyView.visibility = View.GONE
        notificationsListView.visibility = View.VISIBLE

        val notificationList = mutableListOf<Map<String, String>>()
        for (notification in notifications) {
            notificationList.add(
                mapOf(
                    "title" to notification.title,
                    "message" to notification.message,
                    "type" to notification.type,
                    "time" to formatTime(notification.createdAt),
                    "id" to notification.id.toString()
                )
            )
        }

        val adapter = SimpleAdapter(
            this,
            notificationList,
            R.layout.item_notification,
            arrayOf("title", "message", "type", "time"),
            intArrayOf(R.id.notificationTitle, R.id.notificationMessage, R.id.notificationType, R.id.notificationTime)
        )
        notificationsListView.adapter = adapter
    }

    private fun setupListViewInteractions() {
        notificationsListView.setOnItemClickListener { _, _, position, _ ->
            val notifications = notificationHelper.getUserNotifications(currentUserId)
            if (position < notifications.size) {
                val notification = notifications[position]
                handleNotificationClick(notification)
            }
        }

        notificationsListView.setOnItemLongClickListener { _, _, position, _ ->
            val notifications = notificationHelper.getUserNotifications(currentUserId)
            if (position < notifications.size) {
                val notification = notifications[position]
                showDeleteConfirmation(notification)
            }
            true
        }
    }

    private fun handleNotificationClick(notification: Notification) {
        // Navigate based on notification type and action URL
        when {
            notification.actionUrl.contains("booking_detail") -> {
                val bookingId = notification.actionUrl.split("=").getOrNull(1)?.toIntOrNull()
                if (bookingId != null) {
                    openBookingDetail(bookingId)
                }
            }
            notification.actionUrl.contains("promotions") -> {
                // Navigate to promotions/special offers
                val intent = intent.apply {
                    action = "com.example.techcareservices.PROMOTIONS"
                }
                startActivity(intent)
            }
            else -> {
                // Show notification details
                showNotificationDetail(notification)
            }
        }
    }

    private fun openBookingDetail(bookingId: Int) {
        val booking = dbHelper.getBookingById(bookingId)
        if (booking != null) {
            val intent = android.content.Intent(this, BookingDetailActivity::class.java)
            intent.putExtra("bookingId", bookingId)
            startActivity(intent)
        }
    }

    private fun showNotificationDetail(notification: Notification) {
        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(notification.title)
            .setMessage(notification.message)
            .setNeutralButton("Type: ${notification.type}", null)
            .setPositiveButton("Close") { dialog, _ -> dialog.dismiss() }
            .setNegativeButton("Delete") { _, _ ->
                notificationHelper.deleteNotification(notification.id)
                displayNotifications()
            }
            .create()
        dialog.show()
    }

    private fun showDeleteConfirmation(notification: Notification) {
        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Delete Notification?")
            .setMessage("Are you sure you want to delete this notification?")
            .setPositiveButton("Delete") { _, _ ->
                notificationHelper.deleteNotification(notification.id)
                displayNotifications()
            }
            .setNegativeButton("Cancel", null)
            .create()
        dialog.show()
    }

    private fun formatTime(dateTimeString: String): String {
        return try {
            val inputFormat = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
            val date = inputFormat.parse(dateTimeString) ?: return dateTimeString
            
            val now = System.currentTimeMillis()
            val diff = now - date.time
            
            val seconds = diff / 1000
            val minutes = seconds / 60
            val hours = minutes / 60
            val days = hours / 24
            
            when {
                seconds < 60 -> "just now"
                minutes < 60 -> "$minutes minute${if (minutes != 1L) "s" else ""} ago"
                hours < 24 -> "$hours hour${if (hours != 1L) "s" else ""} ago"
                days < 7 -> "$days day${if (days != 1L) "s" else ""} ago"
                else -> {
                    val outputFormat = java.text.SimpleDateFormat("MMM dd", java.util.Locale.getDefault())
                    outputFormat.format(date)
                }
            }
        } catch (e: Exception) {
            dateTimeString
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
