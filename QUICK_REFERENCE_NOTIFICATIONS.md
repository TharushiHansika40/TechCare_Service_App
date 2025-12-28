# Quick Reference - Notifications & Support Features

## 🚀 Quick Start

### Send a Booking Confirmation Notification
```kotlin
val notificationHelper = NotificationHelper(context)
notificationHelper.sendBookingConfirmation(
    userId = 1,
    bookingId = 100,
    serviceName = "Screen Replacement",
    appointmentDate = "2025-01-15"
)
```

### Update Booking Status
```kotlin
val statusManager = BookingStatusManager(context)
statusManager.updateBookingStatus(bookingId = 100, newStatus = "Under Repair")
// Automatically sends notification to user
```

### Complete a Booking
```kotlin
val statusManager = BookingStatusManager(context)
statusManager.completeBooking(bookingId = 100, totalCost = "₹500")
// Sends completion alert notification
```

### Send Promotional Offer
```kotlin
val notificationHelper = NotificationHelper(context)
notificationHelper.sendPromotionalOffer(
    userId = 1,
    title = "Special Discount!",
    message = "Get 20% off on all services",
    offerDetails = "Valid until Jan 31, 2025"
)
```

### Get User Notifications
```kotlin
val notificationHelper = NotificationHelper(context)
val notifications = notificationHelper.getUserNotifications(userId = 1)
for (notification in notifications) {
    Log.d("Notification", notification.title)
}
```

### Get Unread Count
```kotlin
val notificationHelper = NotificationHelper(context)
val unreadCount = notificationHelper.getUnreadCount(userId = 1)
// Update badge on UI
notificationBadge.text = unreadCount.toString()
```

### Mark Notification as Read
```kotlin
val notificationHelper = NotificationHelper(context)
notificationHelper.markAsRead(notificationId = 50)
```

### Open Support Activity
```kotlin
val intent = Intent(this, SupportActivity::class.java)
startActivity(intent)
```

### Open Notifications Activity
```kotlin
val intent = Intent(this, NotificationsActivity::class.java)
startActivity(intent)
```

---

## 📱 Notification Types

| Type | When Sent | Example |
|------|-----------|---------|
| `booking_confirmation` | When user books service | "Your screen repair booking is confirmed for Jan 15" |
| `status_update` | When repair status changes | "Your phone is now under repair" |
| `completion` | When repair is complete | "Your phone is ready for pickup! Total: ₹500" |
| `promotional` | Marketing offers | "Special 20% discount on all services!" |

---

## 🔄 Booking Status Workflow

```
┌─────────────┐
│  Received   │  ← Initial status after booking
└──────┬──────┘
       ↓
┌─────────────────────┐
│  Under Repair       │  ← Technician working on device
└──────┬──────────────┘
       ↓
┌──────────────────────────────────┐
│  Pending (optional)              │  ← Waiting for parts
└──────┬──────────────────────────┘
       ↓
┌──────────────────────┐
│  Ready for Pickup    │  ← Ready for customer
└──────┬──────────────┘
       ↓
┌──────────────────────┐
│  Completed           │  ← Final status
└──────────────────────┘

At any point → Cancelled (user or admin initiated)
```

---

## 💾 Database Queries

### Get all notifications for user
```kotlin
val dbHelper = DatabaseHelper(context)
val notifications = dbHelper.getNotificationsByUserId(userId = 1)
```

### Get unread notification count
```kotlin
val count = dbHelper.getUnreadNotificationCount(userId = 1)
```

### Get all FAQs
```kotlin
val faqs = dbHelper.getAllFAQs()
```

### Get FAQs by category
```kotlin
val bookingFAQs = dbHelper.getFAQsByCategory("Booking")
```

### Get FAQ categories
```kotlin
val categories = dbHelper.getFAQCategories()
// Returns: ["General", "Booking", "Services", "Payment", "Repair"]
```

### Get all maintenance tips
```kotlin
val allTips = dbHelper.getAllMaintenanceTips()
```

### Get tips for specific device
```kotlin
val phoneTips = dbHelper.getTipsByDeviceType("Smartphone")
```

### Get all support contacts
```kotlin
val contacts = dbHelper.getActiveSupportContacts()
```

### Get contacts by type
```kotlin
val phoneContacts = dbHelper.getSupportContactsByType("phone")
```

---

## 🎨 UI Integration Points

### Add to MainActivity Menu
```kotlin
override fun onCreateOptionsMenu(menu: Menu?): Boolean {
    menuInflater.inflate(R.menu.menu_main, menu)
    
    val notificationItem = menu?.findItem(R.id.menu_notifications)
    val badge = notificationItem?.actionView as? TextView
    
    val userId = sessionManager.getUserId()
    val unreadCount = NotificationHelper(this).getUnreadCount(userId)
    if (unreadCount > 0) {
        badge?.text = unreadCount.toString()
        badge?.visibility = View.VISIBLE
    }
    
    return true
}

override fun onOptionsItemSelected(item: MenuItem): Boolean {
    return when (item.itemId) {
        R.id.menu_notifications -> {
            startActivity(Intent(this, NotificationsActivity::class.java))
            true
        }
        R.id.menu_support -> {
            startActivity(Intent(this, SupportActivity::class.java))
            true
        }
        else -> super.onOptionsItemSelected(item)
    }
}
```

### Add to Booking Flow
```kotlin
// In BookingConfirmationActivity
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    
    val notificationHelper = NotificationHelper(this)
    notificationHelper.sendBookingConfirmation(
        userId = currentUser.id,
        bookingId = booking.id,
        serviceName = booking.serviceName,
        appointmentDate = booking.appointmentDate
    )
}
```

### Add to Status Update
```kotlin
// In admin panel or status update screen
val statusManager = BookingStatusManager(context)
statusManager.updateBookingStatus(bookingId, newStatus)
// Notification is automatically sent
```

---

## 📊 Activity Parameters & Returns

### NotificationsActivity
**Intent Extras**: None required
**Return Value**: None
**Behavior**: 
- Displays all notifications for logged-in user
- Auto marks as read on open
- Click notification to navigate to booking

### SupportActivity
**Intent Extras**: None required
**Return Value**: None
**Behavior**:
- Displays FAQs, Tips, and Contacts in tabs
- Search filters across FAQs and Tips
- Contact items trigger appropriate intents

---

## 🛠️ Common Tasks

### Create New FAQ Programmatically
```kotlin
val dbHelper = DatabaseHelper(context)
val newFAQ = FAQ(
    category = "Services",
    question = "How long does a repair take?",
    answer = "Most repairs take 3-5 business days."
)
dbHelper.addFAQ(newFAQ)
```

### Add New Maintenance Tip
```kotlin
val dbHelper = DatabaseHelper(context)
val newTip = MaintenanceTip(
    deviceType = "Smartphone",
    title = "Battery Care",
    description = "Extend your battery life",
    tips = "1. Avoid extreme temperatures\n2. Don't let battery drain completely\n3. Use original charger"
)
dbHelper.addMaintenanceTip(newTip)
```

### Add New Support Contact
```kotlin
val dbHelper = DatabaseHelper(context)
val newContact = SupportContact(
    contactType = "email",
    value = "support@example.com",
    label = "Email Support"
)
dbHelper.addSupportContact(newContact)
```

### Bulk Send Status Updates
```kotlin
val statusManager = BookingStatusManager(context)
val bookingIds = listOf(100, 101, 102, 103)
val successCount = statusManager.sendBulkStatusUpdate(bookingIds, "Ready for Pickup")
Log.d("Status", "Updated $successCount bookings")
```

### Get Booking Statistics
```kotlin
val statusManager = BookingStatusManager(context)
val stats = statusManager.getBookingStatusStats()
// Returns: {"Received": 5, "Under Repair": 10, "Ready for Pickup": 3, ...}
```

---

## ⚠️ Important Notes

1. **Database Version**: Updated to v2 (auto-migrates from v1)
2. **Thread Safety**: Use on main thread (Database operations should be on background thread in production)
3. **Permissions**: POST_NOTIFICATIONS required for Android 13+
4. **Notification Channel**: Automatically created on first use
5. **Time Formatting**: Relative times (e.g., "5 minutes ago") in NotificationsActivity
6. **Empty States**: Activities handle empty data gracefully

---

## 🔍 Debugging Tips

### View All Notifications in Database
```kotlin
val dbHelper = DatabaseHelper(context)
val notifications = dbHelper.getNotificationsByUserId(userId)
for (notif in notifications) {
    Log.d("Notification", "${notif.type}: ${notif.title}")
}
```

### Check Unread Count
```kotlin
val count = NotificationHelper(context).getUnreadCount(userId)
Log.d("Unread", "Count: $count")
```

### List All FAQs
```kotlin
val faqs = DatabaseHelper(context).getAllFAQs()
Log.d("FAQs", "Total: ${faqs.size}")
for (faq in faqs) {
    Log.d("FAQ", "${faq.category}: ${faq.question}")
}
```

### Monitor Database Operations
```kotlin
try {
    DatabaseHelper(context).getNotificationsByUserId(userId)
} catch (e: Exception) {
    Log.e("Database", "Error: ${e.message}")
    e.printStackTrace()
}
```

---

## 📚 Sample Data Reference

### Default FAQ Categories
- **General** (2 FAQs)
- **Booking** (2 FAQs)
- **Services** (2 FAQs)
- **Payment** (1 FAQ)
- **Repair** (2 FAQs)

### Device Types with Tips
- Smartphone
- Laptop
- Television
- Air Conditioner
- Refrigerator
- Washing Machine

### Default Support Contacts
```
Type: phone
Value: +1-800-123-4567
Label: Customer Support Hotline

Type: email
Value: support@techcareservices.com
Label: Email Support

Type: whatsapp
Value: +1-800-123-4568
Label: WhatsApp Chat Support

Type: chat
Value: https://chat.techcareservices.com
Label: Live Chat Support

Type: address
Value: 123 Tech Street, Service City, SC 12345
Label: Service Center Address
```

---

## 🎯 Testing Commands

```kotlin
// Quick test in debug activity
val context = this
val notHelper = NotificationHelper(context)
val statusMgr = BookingStatusManager(context)
val dbHelper = DatabaseHelper(context)

// Create test booking notification
notHelper.sendBookingConfirmation(1, 999, "Test Service", "2025-02-01")

// Send test status update
notHelper.sendStatusUpdate(1, 999, "Under Repair", "Test Device")

// Send promotional offer
notHelper.sendPromotionalOffer(1, "Test Promo", "25% off!", "Limited time")

// Get all FAQs
val faqs = dbHelper.getAllFAQs()
Log.d("Test", "FAQs: ${faqs.size}")

// Get all tips
val tips = dbHelper.getAllMaintenanceTips()
Log.d("Test", "Tips: ${tips.size}")

// Get support contacts
val contacts = dbHelper.getActiveSupportContacts()
Log.d("Test", "Contacts: ${contacts.size}")
```

---

**Happy Coding!** 🚀
