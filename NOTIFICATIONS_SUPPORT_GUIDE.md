# Notifications and Support Features - Implementation Guide

## Overview

The TechCare Services application now includes comprehensive **Notifications & Status Updates** and **Support & Tips** features to provide users with:

1. **Real-time booking and repair status notifications**
2. **Comprehensive FAQ and maintenance tips**
3. **Multiple customer support contact options**
4. **Promotional offers and alerts**

---

## 1. Notifications and Status Updates System

### 1.1 Features

#### Booking Confirmation Notifications
- Sent when a user books a service
- Contains booking details and appointment information
- Allows navigation to booking details

#### Repair Status Updates
- Automatically sent when repair status changes
- Status tracking:
  - **Received**: Service request received and acknowledged
  - **In Progress**: Technician has started working on the device
  - **Pending**: Waiting for parts or other resources
  - **Ready for Pickup**: Repair completed and ready for customer collection
  - **Completed**: Service fully completed
  - **Cancelled**: Booking cancelled

#### Completion Alerts
- Sent when repair is completed
- Includes device information and total cost
- Ready for pickup notification

#### Promotional Offers
- Marketing notifications for special offers
- Service discounts and promotional campaigns
- Can be targeted to specific user groups

### 1.2 Implementation Classes

#### `NotificationHelper.kt`
**Location**: `com.example.techcareservices.utils.NotificationHelper`

**Key Methods**:
```kotlin
// Send notifications for different events
fun sendBookingConfirmation(userId: Int, bookingId: Int, serviceName: String, appointmentDate: String)
fun sendStatusUpdate(userId: Int, bookingId: Int, status: String, deviceName: String)
fun sendCompletionAlert(userId: Int, bookingId: Int, deviceName: String, totalCost: String)
fun sendPromotionalOffer(userId: Int, title: String, message: String, offerDetails: String)
fun sendGeneralNotification(userId: Int, title: String, message: String, bookingId: Int?)

// Manage notifications
fun getUserNotifications(userId: Int): List<Notification>
fun getUnreadCount(userId: Int): Int
fun markAsRead(notificationId: Int)
fun markAllAsRead(userId: Int)
fun deleteNotification(notificationId: Int)
```

**Usage Example**:
```kotlin
val notificationHelper = NotificationHelper(context)

// Send booking confirmation
notificationHelper.sendBookingConfirmation(
    userId = 1,
    bookingId = 100,
    serviceName = "Screen Replacement",
    appointmentDate = "2025-01-15"
)

// Get user notifications
val notifications = notificationHelper.getUserNotifications(userId)

// Mark as read
notificationHelper.markAsRead(notificationId)
```

#### `BookingStatusManager.kt`
**Location**: `com.example.techcareservices.utils.BookingStatusManager`

**Key Methods**:
```kotlin
// Update booking status with automatic notification
fun updateBookingStatus(bookingId: Int, newStatus: String): Boolean
fun completeBooking(bookingId: Int, totalCost: String): Boolean
fun cancelBooking(bookingId: Int, reason: String): Boolean

// Get booking information
fun getBookingStatus(bookingId: Int): String?
fun getUserBookings(userId: Int): List<Booking>
fun getActiveBookings(userId: Int): List<Booking>
fun getPendingBookings(): List<Booking>
fun getReadyBookings(): List<Booking>

// Bulk operations
fun sendBulkStatusUpdate(bookingIds: List<Int>, status: String): Int
fun getBookingStatusStats(): Map<String, Int>
fun isBookingOverdue(bookingId: Int, expectedDays: Int): Boolean
```

**Usage Example**:
```kotlin
val statusManager = BookingStatusManager(context)

// Update status (automatically sends notification)
statusManager.updateBookingStatus(bookingId = 100, newStatus = "Under Repair")

// Complete booking
statusManager.completeBooking(bookingId = 100, totalCost = "₹500")

// Get active bookings
val activeBookings = statusManager.getActiveBookings(userId = 1)

// Check overdue bookings
if (statusManager.isBookingOverdue(bookingId = 100, expectedDays = 5)) {
    // Handle overdue booking
}
```

### 1.3 Database Schema

#### Notifications Table
```sql
CREATE TABLE notifications (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    booking_id INTEGER,
    type TEXT NOT NULL,  -- "booking_confirmation", "status_update", "completion", "promotional"
    title TEXT NOT NULL,
    message TEXT NOT NULL,
    is_read INTEGER DEFAULT 0,
    action_url TEXT,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(user_id) REFERENCES users(id),
    FOREIGN KEY(booking_id) REFERENCES bookings(id)
)
```

---

## 2. Support, FAQ, and Maintenance Tips

### 2.1 Features

#### FAQs (Frequently Asked Questions)
- Organized by category: General, Booking, Services, Payment, Repair
- Quick answers to common customer questions
- Search functionality
- Click to view detailed answers

#### Maintenance Tips
- Device-specific maintenance guides
- Tips for Smartphones, Laptops, TVs, AC, Refrigerator, Washing Machines
- Detailed step-by-step instructions
- Best practices for device care

#### Customer Support Contacts
- Multiple contact methods:
  - **Phone**: Direct phone call
  - **Email**: Email support
  - **WhatsApp**: Chat via WhatsApp
  - **Live Chat**: Website live chat
  - **Address**: Service center location

### 2.2 Implementation Classes

#### `NotificationsActivity.kt`
**Location**: `com.example.techcareservices.activities.NotificationsActivity`

**Features**:
- Display all notifications in chronological order
- Click to view notification details or navigate to related booking
- Long-press to delete notification
- Automatic time formatting (e.g., "5 minutes ago")
- Unread notification badge
- Empty state when no notifications

**Integration**:
Add to MainActivity menu:
```kotlin
// In MainActivity
val notificationsIntent = Intent(this, NotificationsActivity::class.java)
startActivity(notificationsIntent)
```

#### `SupportActivity.kt` (Enhanced)
**Location**: `com.example.techcareservices.activities.SupportActivity`

**Features**:
- **Three tabs**: FAQs, Maintenance Tips, Support Contacts
- **Search functionality**: Filter FAQs and tips
- **Interactive lists**: Click items to view full details
- **Contact integration**: Direct call, email, WhatsApp, maps
- **Material design UI**

**Main Components**:
```
┌─────────────────────────────────────┐
│  Support & Tips Activity            │
├─────────────────────────────────────┤
│  [Search Bar]                       │
├─────────────────────────────────────┤
│  [FAQs] [Tips] [Contact]            │
├─────────────────────────────────────┤
│                                     │
│  FAQ/Tips/Contact List View         │
│  (Tabbed Interface)                 │
│                                     │
└─────────────────────────────────────┘
```

### 2.3 Database Schema

#### FAQs Table
```sql
CREATE TABLE faqs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    category TEXT NOT NULL,  -- "General", "Booking", "Services", "Payment", "Repair"
    question TEXT NOT NULL,
    answer TEXT NOT NULL,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP
)
```

#### Maintenance Tips Table
```sql
CREATE TABLE maintenance_tips (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    device_type TEXT NOT NULL,
    title TEXT NOT NULL,
    description TEXT,
    tips TEXT NOT NULL,  -- Newline-separated or detailed tips
    created_at TEXT DEFAULT CURRENT_TIMESTAMP
)
```

#### Support Contacts Table
```sql
CREATE TABLE support_contacts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    contact_type TEXT NOT NULL,  -- "phone", "email", "whatsapp", "chat", "address"
    value TEXT NOT NULL,  -- Phone number, email, WhatsApp number, chat URL, or address
    label TEXT NOT NULL,
    is_active INTEGER DEFAULT 1,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP
)
```

### 2.4 Sample Data

#### Default FAQs
The database is pre-populated with 9 FAQs covering:
- General information
- Account creation
- Booking process
- Service offerings
- Payment methods
- Repair timelines
- Warranty information

#### Default Maintenance Tips
Pre-populated tips for:
- Smartphones (7 tips)
- Laptops (8 tips)
- TVs (8 tips)
- Air Conditioners (8 tips)
- Refrigerators (8 tips)
- Washing Machines (8 tips)

#### Default Support Contacts
- Customer Support Hotline: +1-800-123-4567
- Email Support: support@techcareservices.com
- WhatsApp Chat: +1-800-123-4568
- Live Chat: https://chat.techcareservices.com
- Address: Service Center Location

---

## 3. Integration with Main App

### 3.1 Add to MainActivity

```kotlin
// In MainActivity, add notification badge
private fun updateNotificationBadge() {
    val userId = sessionManager.getUserId()
    val notificationHelper = NotificationHelper(this)
    val unreadCount = notificationHelper.getUnreadCount(userId)
    
    // Update badge on notification menu item
    if (unreadCount > 0) {
        notificationBadge.visibility = View.VISIBLE
        notificationBadge.text = unreadCount.toString()
    } else {
        notificationBadge.visibility = View.GONE
    }
}

// In menu click listener
R.id.menu_notifications -> {
    startActivity(Intent(this, NotificationsActivity::class.java))
    return true
}

R.id.menu_support -> {
    startActivity(Intent(this, SupportActivity::class.java))
    return true
}
```

### 3.2 Automatic Status Updates (Admin)

```kotlin
// In AdminDashboardActivity or a service
val statusManager = BookingStatusManager(context)

// Update when technician changes status
statusManager.updateBookingStatus(bookingId, "Under Repair")

// Mark as ready
statusManager.updateBookingStatus(bookingId, "Ready for Pickup")

// Complete service
statusManager.completeBooking(bookingId, "₹500")
```

### 3.3 Notification on Booking

```kotlin
// In BookingConfirmationActivity
val notificationHelper = NotificationHelper(this)
notificationHelper.sendBookingConfirmation(
    userId = currentUser.id,
    bookingId = booking.id,
    serviceName = booking.serviceName,
    appointmentDate = booking.appointmentDate
)
```

---

## 4. Permissions Required

The following permissions have been added to `AndroidManifest.xml`:

```xml
<!-- Notification Permission (Android 13+) -->
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />

<!-- Call/Support Permissions -->
<uses-permission android:name="android.permission.CALL_PHONE" />
<uses-permission android:name="android.permission.SEND_SMS" />
```

---

## 5. UI Components and Layouts

### 5.1 Created Layout Files

#### `activity_notifications.xml`
- ListView for notifications
- Empty state message
- Auto-refresh on activity open

#### `activity_support.xml` (Enhanced)
- Search view
- Tab buttons (FAQs, Tips, Contact)
- Three container FrameLayouts
- ListViews for each tab

#### `item_notification.xml`
- Notification title and message
- Type badge
- Time stamp (relative time)
- Long-press for delete

#### `item_support_contact.xml`
- Contact label
- Contact value (clickable)
- Contact type indicator
- Direct action button

#### `item_tip.xml` (Enhanced)
- Device type badge
- Title and description
- Expandable content preview

---

## 6. Model Classes

### `Notification.kt`
```kotlin
data class Notification(
    val id: Int = 0,
    val userId: Int,
    val bookingId: Int? = null,
    val type: String,  // "booking_confirmation", "status_update", "completion", "promotional"
    val title: String,
    val message: String,
    val isRead: Boolean = false,
    val createdAt: String = "",
    val actionUrl: String = ""
)
```

### `FAQ.kt`
```kotlin
data class FAQ(
    val id: Int = 0,
    val category: String,
    val question: String,
    val answer: String,
    val createdAt: String = ""
)
```

### `MaintenanceTip.kt`
```kotlin
data class MaintenanceTip(
    val id: Int = 0,
    val deviceType: String,
    val title: String,
    val description: String,
    val tips: String,
    val createdAt: String = ""
)
```

### `SupportContact.kt`
```kotlin
data class SupportContact(
    val id: Int = 0,
    val contactType: String,  // "phone", "email", "whatsapp", "chat", "address"
    val value: String,
    val label: String,
    val isActive: Boolean = true,
    val createdAt: String = ""
)
```

---

## 7. Database Updates

The database version has been updated to **2**. On first run:

1. New tables are created (notifications, faqs, maintenance_tips, support_contacts)
2. Sample FAQs are inserted
3. Sample maintenance tips are inserted
4. Sample support contacts are inserted

### Database Helper Methods

**Notification Operations**:
```kotlin
fun createNotification(notification: Notification): Long
fun getNotificationsByUserId(userId: Int): List<Notification>
fun getUnreadNotificationCount(userId: Int): Int
fun markNotificationAsRead(notificationId: Int): Int
fun markAllNotificationsAsRead(userId: Int): Int
fun deleteNotification(notificationId: Int): Int
```

**FAQ Operations**:
```kotlin
fun addFAQ(faq: FAQ): Long
fun getAllFAQs(): List<FAQ>
fun getFAQsByCategory(category: String): List<FAQ>
fun getFAQCategories(): List<String>
```

**Maintenance Tip Operations**:
```kotlin
fun addMaintenanceTip(tip: MaintenanceTip): Long
fun getAllMaintenanceTips(): List<MaintenanceTip>
fun getTipsByDeviceType(deviceType: String): List<MaintenanceTip>
```

**Support Contact Operations**:
```kotlin
fun addSupportContact(contact: SupportContact): Long
fun getActiveSupportContacts(): List<SupportContact>
fun getSupportContactsByType(contactType: String): List<SupportContact>
fun updateSupportContact(contact: SupportContact): Int
fun deleteSupportContact(contactId: Int): Int
```

---

## 8. Usage Workflows

### Workflow 1: Booking Confirmation
```
User Books Service
    ↓
BookingConfirmationActivity Created
    ↓
NotificationHelper.sendBookingConfirmation() called
    ↓
Notification created in database
    ↓
System notification shown in tray
    ↓
User can view in NotificationsActivity
```

### Workflow 2: Status Update
```
Admin Updates Booking Status
    ↓
BookingStatusManager.updateBookingStatus() called
    ↓
Database status updated
    ↓
NotificationHelper sends status update
    ↓
Notification created and shown
    ↓
User navigates to booking details
```

### Workflow 3: Support Inquiry
```
User Opens Support Activity
    ↓
FAQs Loaded from Database
    ↓
User Searches or Browses
    ↓
User Clicks FAQ for Details
    ↓
User Can Switch Tabs:
   - View Maintenance Tips
   - View Contact Options
```

### Workflow 4: Contact Support
```
User in Support Activity
    ↓
Switches to Contact Tab
    ↓
Sees List of Support Options
    ↓
Clicks on Contact
    ↓
System Opens:
   - Phone Dialer (for phone)
   - Email Client (for email)
   - WhatsApp (for WhatsApp)
   - Maps (for address)
   - Browser (for live chat)
```

---

## 9. Testing the Features

### Test Notifications
```kotlin
// In a test activity or debug code
val notificationHelper = NotificationHelper(this)

// Test booking confirmation
notificationHelper.sendBookingConfirmation(1, 100, "Screen Repair", "2025-01-15")

// Test status update
val statusManager = BookingStatusManager(this)
statusManager.updateBookingStatus(100, "Under Repair")

// Test promotional offer
notificationHelper.sendPromotionalOffer(1, "Special Offer!", "Get 20% off on all services", "Valid until Jan 31")
```

### Test Support Features
```kotlin
// View all FAQs
val faqs = DatabaseHelper(this).getAllFAQs()
Log.d("FAQs", "Found ${faqs.size} FAQs")

// View tips for specific device
val phoneTimeips = DatabaseHelper(this).getTipsByDeviceType("Smartphone")

// View contact options
val contacts = DatabaseHelper(this).getActiveSupportContacts()
```

---

## 10. Future Enhancements

1. **Push Notifications**: Integrate Firebase Cloud Messaging
2. **Email Notifications**: Add email sending capability
3. **SMS Alerts**: Send repair status via SMS
4. **Notification Preferences**: Let users customize notification types
5. **Analytics**: Track notification engagement
6. **Multi-language Support**: Localize FAQs and tips
7. **Video Tutorials**: Add video maintenance guides
8. **Chatbot Integration**: AI-powered customer support
9. **Rating & Feedback**: Post-service user feedback system
10. **Knowledge Base**: Expand FAQ database

---

## 11. File Summary

### New Files Created
- `NotificationHelper.kt` - Notification management utility
- `BookingStatusManager.kt` - Status tracking and updates
- `NotificationsActivity.kt` - Display notifications
- `Notification.kt` - Notification model
- `FAQ.kt` - FAQ model
- `MaintenanceTip.kt` - Maintenance tip model
- `SupportContact.kt` - Support contact model
- `activity_notifications.xml` - Notifications UI
- `item_notification.xml` - Notification list item
- `item_support_contact.xml` - Support contact list item

### Modified Files
- `DatabaseHelper.kt` - Added 4 new tables and CRUD operations
- `SupportActivity.kt` - Enhanced with tabs, search, and multiple features
- `item_tip.xml` - Enhanced layout with more fields
- `AndroidManifest.xml` - Added new activities and permissions

---

## 12. API Reference

For complete API documentation, refer to the JavaDoc comments in each class file.

---

**Implementation Complete!** ✅

The TechCare Services app now has a complete notification and support system ready for production use.
