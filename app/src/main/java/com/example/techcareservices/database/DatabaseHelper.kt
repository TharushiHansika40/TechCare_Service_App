package com.example.techcareservices.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.techcareservices.models.User
import com.example.techcareservices.models.Service
import com.example.techcareservices.models.Booking
import com.example.techcareservices.models.Notification
import com.example.techcareservices.models.FAQ
import com.example.techcareservices.models.MaintenanceTip
import com.example.techcareservices.models.SupportContact

/**
 * SQLite Database Helper for TechCare Services app
 * Manages Users, Services, Bookings, Notifications, FAQs, Tips, and Support Contacts tables
 */
class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "techcare_services.db"
        private const val DATABASE_VERSION = 3

        // Users Table
        private const val USERS_TABLE = "users"
        private const val USER_ID = "id"
        private const val USER_NAME = "name"
        private const val USER_EMAIL = "email"
        private const val USER_PHONE = "phone"
        private const val USER_PASSWORD = "password"
        private const val USER_CREATED_AT = "created_at"

        // Services Table
        private const val SERVICES_TABLE = "services"
        private const val SERVICE_ID = "service_id"
        private const val SERVICE_DEVICE_TYPE = "device_type"
        private const val SERVICE_NAME = "service_name"
        private const val SERVICE_DESCRIPTION = "description"
        private const val SERVICE_COST = "estimated_cost"

        // Bookings Table
        private const val BOOKINGS_TABLE = "bookings"
        private const val BOOKING_ID = "id"
        private const val BOOKING_USER_ID = "user_id"
        private const val BOOKING_SERVICE_ID = "service_id"
        private const val BOOKING_DEVICE_TYPE = "device_type"
        private const val BOOKING_SERVICE_NAME = "service_name"
        private const val BOOKING_ISSUE_DESCRIPTION = "issue_description"
        private const val BOOKING_SERVICE_METHOD = "service_method"
        private const val BOOKING_APPOINTMENT_DATE = "appointment_date"
        private const val BOOKING_APPOINTMENT_TIME = "appointment_time"
        private const val BOOKING_STATUS = "status"
        private const val BOOKING_IMAGE_PATH = "image_path"
        private const val BOOKING_CREATED_AT = "created_at"

        // Notifications Table
        private const val NOTIFICATIONS_TABLE = "notifications"
        private const val NOTIFICATION_ID = "id"
        private const val NOTIFICATION_USER_ID = "user_id"
        private const val NOTIFICATION_BOOKING_ID = "booking_id"
        private const val NOTIFICATION_TYPE = "type"
        private const val NOTIFICATION_TITLE = "title"
        private const val NOTIFICATION_MESSAGE = "message"
        private const val NOTIFICATION_IS_READ = "is_read"
        private const val NOTIFICATION_ACTION_URL = "action_url"
        private const val NOTIFICATION_CREATED_AT = "created_at"

        // FAQs Table
        private const val FAQS_TABLE = "faqs"
        private const val FAQ_ID = "id"
        private const val FAQ_CATEGORY = "category"
        private const val FAQ_QUESTION = "question"
        private const val FAQ_ANSWER = "answer"
        private const val FAQ_CREATED_AT = "created_at"

        // Maintenance Tips Table
        private const val MAINTENANCE_TIPS_TABLE = "maintenance_tips"
        private const val TIP_ID = "id"
        private const val TIP_DEVICE_TYPE = "device_type"
        private const val TIP_TITLE = "title"
        private const val TIP_DESCRIPTION = "description"
        private const val TIP_CONTENT = "tips"
        private const val TIP_CREATED_AT = "created_at"

        // Support Contacts Table
        private const val SUPPORT_CONTACTS_TABLE = "support_contacts"
        private const val SUPPORT_CONTACT_ID = "id"
        private const val SUPPORT_CONTACT_TYPE = "contact_type"
        private const val SUPPORT_CONTACT_VALUE = "value"
        private const val SUPPORT_CONTACT_LABEL = "label"
        private const val SUPPORT_CONTACT_IS_ACTIVE = "is_active"
        private const val SUPPORT_CONTACT_CREATED_AT = "created_at"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Create Users table
        val createUsersTable = """
            CREATE TABLE $USERS_TABLE (
                $USER_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $USER_NAME TEXT NOT NULL,
                $USER_EMAIL TEXT UNIQUE,
                $USER_PHONE TEXT UNIQUE,
                $USER_PASSWORD TEXT NOT NULL,
                $USER_CREATED_AT TEXT DEFAULT CURRENT_TIMESTAMP
            )
        """.trimIndent()
        db.execSQL(createUsersTable)  

        // Create Services table
        val createServicesTable = """
            CREATE TABLE $SERVICES_TABLE (
                $SERVICE_ID TEXT PRIMARY KEY,
                $SERVICE_DEVICE_TYPE TEXT NOT NULL,
                $SERVICE_NAME TEXT NOT NULL,
                $SERVICE_DESCRIPTION TEXT,
                $SERVICE_COST REAL DEFAULT 0.0
            )
        """.trimIndent()
        db.execSQL(createServicesTable)

        // Create Bookings table
        val createBookingsTable = """
            CREATE TABLE $BOOKINGS_TABLE (
                $BOOKING_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $BOOKING_USER_ID INTEGER NOT NULL,
                $BOOKING_SERVICE_ID TEXT NOT NULL,
                $BOOKING_DEVICE_TYPE TEXT NOT NULL,
                $BOOKING_SERVICE_NAME TEXT NOT NULL,
                $BOOKING_ISSUE_DESCRIPTION TEXT,
                $BOOKING_SERVICE_METHOD TEXT NOT NULL,
                $BOOKING_APPOINTMENT_DATE TEXT NOT NULL,
                $BOOKING_APPOINTMENT_TIME TEXT NOT NULL,
                $BOOKING_STATUS TEXT DEFAULT 'Received',
                $BOOKING_IMAGE_PATH TEXT,
                $BOOKING_CREATED_AT TEXT DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY($BOOKING_USER_ID) REFERENCES $USERS_TABLE($USER_ID)
            )
        """.trimIndent()
        db.execSQL(createBookingsTable)

        // Create Notifications table
        val createNotificationsTable = """
            CREATE TABLE $NOTIFICATIONS_TABLE (
                $NOTIFICATION_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $NOTIFICATION_USER_ID INTEGER NOT NULL,
                $NOTIFICATION_BOOKING_ID INTEGER,
                $NOTIFICATION_TYPE TEXT NOT NULL,
                $NOTIFICATION_TITLE TEXT NOT NULL,
                $NOTIFICATION_MESSAGE TEXT NOT NULL,
                $NOTIFICATION_IS_READ INTEGER DEFAULT 0,
                $NOTIFICATION_ACTION_URL TEXT,
                $NOTIFICATION_CREATED_AT TEXT DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY($NOTIFICATION_USER_ID) REFERENCES $USERS_TABLE($USER_ID),
                FOREIGN KEY($NOTIFICATION_BOOKING_ID) REFERENCES $BOOKINGS_TABLE($BOOKING_ID)
            )
        """.trimIndent()
        db.execSQL(createNotificationsTable)

        // Create FAQs table
        val createFAQsTable = """
            CREATE TABLE $FAQS_TABLE (
                $FAQ_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $FAQ_CATEGORY TEXT NOT NULL,
                $FAQ_QUESTION TEXT NOT NULL,
                $FAQ_ANSWER TEXT NOT NULL,
                $FAQ_CREATED_AT TEXT DEFAULT CURRENT_TIMESTAMP
            )
        """.trimIndent()
        db.execSQL(createFAQsTable)

        // Create Maintenance Tips table
        val createTipsTable = """
            CREATE TABLE $MAINTENANCE_TIPS_TABLE (
                $TIP_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $TIP_DEVICE_TYPE TEXT NOT NULL,
                $TIP_TITLE TEXT NOT NULL,
                $TIP_DESCRIPTION TEXT,
                $TIP_CONTENT TEXT NOT NULL,
                $TIP_CREATED_AT TEXT DEFAULT CURRENT_TIMESTAMP
            )
        """.trimIndent()
        db.execSQL(createTipsTable)

        // Create Support Contacts table
        val createSupportContactsTable = """
            CREATE TABLE $SUPPORT_CONTACTS_TABLE (
                $SUPPORT_CONTACT_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $SUPPORT_CONTACT_TYPE TEXT NOT NULL,
                $SUPPORT_CONTACT_VALUE TEXT NOT NULL,
                $SUPPORT_CONTACT_LABEL TEXT NOT NULL,
                $SUPPORT_CONTACT_IS_ACTIVE INTEGER DEFAULT 1,
                $SUPPORT_CONTACT_CREATED_AT TEXT DEFAULT CURRENT_TIMESTAMP
            )
        """.trimIndent()
        db.execSQL(createSupportContactsTable)

        // Insert sample services, FAQs, tips, and support contacts
        insertSampleServices(db)
        insertSampleFAQs(db)
        insertSampleMaintenanceTips(db)
        insertSampleSupportContacts(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $NOTIFICATIONS_TABLE")
        db.execSQL("DROP TABLE IF EXISTS $SUPPORT_CONTACTS_TABLE")
        db.execSQL("DROP TABLE IF EXISTS $MAINTENANCE_TIPS_TABLE")
        db.execSQL("DROP TABLE IF EXISTS $FAQS_TABLE")
        db.execSQL("DROP TABLE IF EXISTS $BOOKINGS_TABLE")
        db.execSQL("DROP TABLE IF EXISTS $SERVICES_TABLE")
        db.execSQL("DROP TABLE IF EXISTS $USERS_TABLE")
        onCreate(db)
    }

    // ==================== USER OPERATIONS ====================

    fun registerUser(user: User): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(USER_NAME, user.name)
            put(USER_EMAIL, user.email)
            put(USER_PHONE, user.phone)
            put(USER_PASSWORD, user.password)
        }
        return db.insert(USERS_TABLE, null, contentValues)
    }

    fun getUserByEmailOrPhone(emailOrPhone: String): User? {
        val db = readableDatabase
        val cursor = db.query(
            USERS_TABLE,
            null,
            "$USER_EMAIL = ? OR $USER_PHONE = ?",
            arrayOf(emailOrPhone, emailOrPhone),
            null,
            null,
            null
        )

        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)),
                name = cursor.getString(cursor.getColumnIndexOrThrow(USER_NAME)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(USER_EMAIL)),
                phone = cursor.getString(cursor.getColumnIndexOrThrow(USER_PHONE)),
                password = cursor.getString(cursor.getColumnIndexOrThrow(USER_PASSWORD)),
                createdAt = cursor.getString(cursor.getColumnIndexOrThrow(USER_CREATED_AT))
            )
        }
        cursor.close()
        return user
    }

    fun getUserById(userId: Int): User? {
        val db = readableDatabase
        val cursor = db.query(
            USERS_TABLE,
            null,
            "$USER_ID = ?",
            arrayOf(userId.toString()),
            null,
            null,
            null
        )

        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)),
                name = cursor.getString(cursor.getColumnIndexOrThrow(USER_NAME)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(USER_EMAIL)),
                phone = cursor.getString(cursor.getColumnIndexOrThrow(USER_PHONE)),
                password = cursor.getString(cursor.getColumnIndexOrThrow(USER_PASSWORD)),
                createdAt = cursor.getString(cursor.getColumnIndexOrThrow(USER_CREATED_AT))
            )
        }
        cursor.close()
        return user
    }

    fun updateUser(user: User): Int {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(USER_NAME, user.name)
            put(USER_EMAIL, user.email)
            put(USER_PHONE, user.phone)
        }
        return db.update(USERS_TABLE, contentValues, "$USER_ID = ?", arrayOf(user.id.toString()))
    }

    // ==================== SERVICE OPERATIONS ====================

    private fun insertSampleServices(db: SQLiteDatabase) {
        val services = listOf(
            // Smartphone services
            Service("S001", "Smartphone", "Screen Replacement", "Replace broken or cracked screen", 1500.0),
            Service("S002", "Smartphone", "Battery Replacement", "Replace old or degraded battery", 2500.0),
            Service("S003", "Smartphone", "Water Damage Repair", "Fix water damage and corrosion", 2000.0),
            Service( "S004", "Smartphone", "Charging Port Repair", "Repair or replace charging port", 5000.0),

            // Laptop services
            Service("L001", "Laptop", "Screen Repair", "Replace or repair laptop display", 8000.0),
            Service("L002", "Laptop", "Not Charging", "Diagnose and fix charging issues", 3000.0),
            Service("L003", "Laptop", "Hard Drive Replacement", "Replace HDD with SSD", 10000.0),
            Service("L004", "Laptop", "RAM Upgrade", "Upgrade RAM for better performance", 9000.0),

            // TV services
            Service("T001", "Television", "Screen Replacement", "Replace broken TV screen", 4000.0),
            Service("T002", "Television", "No Picture", "Fix display and video issues", 5000.0),
            Service("T003", "Television", "Remote Not Working", "Replace or repair remote control", 1500.0),

            // AC services
            Service("A001", "Air Conditioner", "Cooling Issue", "Fix AC cooling problems", 2000.0),
            Service("A002", "Air Conditioner", "Filter Replacement", "Replace air filter", 3000.0),
            Service("A003", "Air Conditioner", "Gas Refilling", "Refill refrigerant gas", 1500.0),

            // Refrigerator services
            Service("R001", "Refrigerator", "Not Cooling", "Diagnose and fix cooling issue", 1800.0),
            Service("R002", "Refrigerator", "Ice Maker Repair", "Repair ice maker", 1000.0),
            Service("R003", "Refrigerator", "Compressor Replacement", "Replace compressor", 3500.0),

            // Washing Machine services
            Service("W001", "Washing Machine", "Not Spinning", "Fix spinning mechanism", 1500.0),
            Service("W002", "Washing Machine", "Leaking", "Repair water leaks", 1200.0),
            Service("W003", "Washing Machine", "Motor Replacement", "Replace motor", 2500.0)
        )

        for (service in services) {
            val contentValues = ContentValues().apply {
                put(SERVICE_ID, service.serviceId)
                put(SERVICE_DEVICE_TYPE, service.deviceType)
                put(SERVICE_NAME, service.serviceName)
                put(SERVICE_DESCRIPTION, service.description)
                put(SERVICE_COST, service.estimatedCost)
            }
            db.insert(SERVICES_TABLE, null, contentValues)
        }
    }

    fun getAllDeviceTypes(): List<String> {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT DISTINCT $SERVICE_DEVICE_TYPE FROM $SERVICES_TABLE ORDER BY $SERVICE_DEVICE_TYPE",
            null
        )

        val deviceTypes = mutableListOf<String>()
        while (cursor.moveToNext()) {
            deviceTypes.add(cursor.getString(0))
        }
        cursor.close()
        return deviceTypes
    }

    fun addNewDeviceType(deviceType: String): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(SERVICE_DEVICE_TYPE, deviceType)
            put(SERVICE_NAME, "Sample Service for $deviceType")
            put(SERVICE_DESCRIPTION, "Service description")
            put(SERVICE_ID, "TEMP_${System.currentTimeMillis()}")
            put(SERVICE_COST, 0.0)
        }
        return db.insert(SERVICES_TABLE, null, contentValues)
    }

    fun addNewService(service: Service): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(SERVICE_ID, service.serviceId)
            put(SERVICE_DEVICE_TYPE, service.deviceType)
            put(SERVICE_NAME, service.serviceName)
            put(SERVICE_DESCRIPTION, service.description)
            put(SERVICE_COST, service.estimatedCost)
        }
        return db.insert(SERVICES_TABLE, null, contentValues)
    }

    fun getServicesByDeviceType(deviceType: String): List<Service> {
        val db = readableDatabase
        val cursor = db.query(
            SERVICES_TABLE,
            null,
            "$SERVICE_DEVICE_TYPE = ?",
            arrayOf(deviceType),
            null,
            null,
            null
        )

        val services = mutableListOf<Service>()
        while (cursor.moveToNext()) {
            services.add(
                Service(
                    serviceId = cursor.getString(cursor.getColumnIndexOrThrow(SERVICE_ID)),
                    deviceType = cursor.getString(cursor.getColumnIndexOrThrow(SERVICE_DEVICE_TYPE)),
                    serviceName = cursor.getString(cursor.getColumnIndexOrThrow(SERVICE_NAME)),
                    description = cursor.getString(cursor.getColumnIndexOrThrow(SERVICE_DESCRIPTION)),
                    estimatedCost = cursor.getDouble(cursor.getColumnIndexOrThrow(SERVICE_COST))
                )
            )
        }
        cursor.close()
        return services
    }

    // ==================== BOOKING OPERATIONS ====================

    fun createBooking(booking: Booking): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(BOOKING_USER_ID, booking.userId)
            put(BOOKING_SERVICE_ID, booking.serviceId)
            put(BOOKING_DEVICE_TYPE, booking.deviceType)
            put(BOOKING_SERVICE_NAME, booking.serviceName)
            put(BOOKING_ISSUE_DESCRIPTION, booking.issueDescription)
            put(BOOKING_SERVICE_METHOD, booking.serviceMethod)
            put(BOOKING_APPOINTMENT_DATE, booking.appointmentDate)
            put(BOOKING_APPOINTMENT_TIME, booking.appointmentTime)
            put(BOOKING_STATUS, booking.status)
            put(BOOKING_IMAGE_PATH, booking.imagePath)
        }
        return db.insert(BOOKINGS_TABLE, null, contentValues)
    }

    fun getAllBookings(): List<Booking> {
        val db = readableDatabase
        val cursor = db.query(
            BOOKINGS_TABLE,
            null,
            null,
            null,
            null,
            null,
            "$BOOKING_CREATED_AT DESC"
        )

        val bookings = mutableListOf<Booking>()
        while (cursor.moveToNext()) {
            bookings.add(
                Booking(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(BOOKING_ID)),
                    userId = cursor.getInt(cursor.getColumnIndexOrThrow(BOOKING_USER_ID)),
                    serviceId = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_ID)),
                    deviceType = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_DEVICE_TYPE)),
                    serviceName = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_NAME)),
                    issueDescription = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_ISSUE_DESCRIPTION)),
                    serviceMethod = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_METHOD)),
                    appointmentDate = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_APPOINTMENT_DATE)),
                    appointmentTime = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_APPOINTMENT_TIME)),
                    status = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_STATUS)),
                    imagePath = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_IMAGE_PATH)),
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_CREATED_AT))
                )
            )
        }
        cursor.close()
        return bookings
    }

    fun getBookingsByUserId(userId: Int): List<Booking> {
        val db = readableDatabase
        val cursor = db.query(
            BOOKINGS_TABLE,
            null,
            "$BOOKING_USER_ID = ?",
            arrayOf(userId.toString()),
            null,
            null,
            "$BOOKING_CREATED_AT DESC"
        )

        val bookings = mutableListOf<Booking>()
        while (cursor.moveToNext()) {
            bookings.add(
                Booking(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(BOOKING_ID)),
                    userId = cursor.getInt(cursor.getColumnIndexOrThrow(BOOKING_USER_ID)),
                    serviceId = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_ID)),
                    deviceType = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_DEVICE_TYPE)),
                    serviceName = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_NAME)),
                    issueDescription = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_ISSUE_DESCRIPTION)),
                    serviceMethod = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_METHOD)),
                    appointmentDate = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_APPOINTMENT_DATE)),
                    appointmentTime = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_APPOINTMENT_TIME)),
                    status = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_STATUS)),
                    imagePath = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_IMAGE_PATH)),
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_CREATED_AT))
                )
            )
        }
        cursor.close()
        return bookings
    }

    fun getBookingById(bookingId: Int): Booking? {
        val db = readableDatabase
        val cursor = db.query(
            BOOKINGS_TABLE,
            null,
            "$BOOKING_ID = ?",
            arrayOf(bookingId.toString()),
            null,
            null,
            null
        )

        var booking: Booking? = null
        if (cursor.moveToFirst()) {
            booking = Booking(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(BOOKING_ID)),
                userId = cursor.getInt(cursor.getColumnIndexOrThrow(BOOKING_USER_ID)),
                serviceId = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_ID)),
                deviceType = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_DEVICE_TYPE)),
                serviceName = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_NAME)),
                issueDescription = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_ISSUE_DESCRIPTION)),
                serviceMethod = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_SERVICE_METHOD)),
                appointmentDate = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_APPOINTMENT_DATE)),
                appointmentTime = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_APPOINTMENT_TIME)),
                status = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_STATUS)),
                imagePath = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_IMAGE_PATH)),
                createdAt = cursor.getString(cursor.getColumnIndexOrThrow(BOOKING_CREATED_AT))
            )
        }
        cursor.close()
        return booking
    }

    fun updateBookingStatus(bookingId: Int, newStatus: String): Int {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(BOOKING_STATUS, newStatus)
        }
        return db.update(BOOKINGS_TABLE, contentValues, "$BOOKING_ID = ?", arrayOf(bookingId.toString()))
    }

    fun deleteBooking(bookingId: Int): Int {
        val db = writableDatabase
        return db.delete(BOOKINGS_TABLE, "$BOOKING_ID = ?", arrayOf(bookingId.toString()))
    }

    // ==================== NOTIFICATION OPERATIONS ====================

    fun createNotification(notification: Notification): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(NOTIFICATION_USER_ID, notification.userId)
            put(NOTIFICATION_BOOKING_ID, notification.bookingId)
            put(NOTIFICATION_TYPE, notification.type)
            put(NOTIFICATION_TITLE, notification.title)
            put(NOTIFICATION_MESSAGE, notification.message)
            put(NOTIFICATION_IS_READ, if (notification.isRead) 1 else 0)
            put(NOTIFICATION_ACTION_URL, notification.actionUrl)
        }
        return db.insert(NOTIFICATIONS_TABLE, null, contentValues)
    }

    fun getNotificationsByUserId(userId: Int): List<Notification> {
        val db = readableDatabase
        val cursor = db.query(
            NOTIFICATIONS_TABLE,
            null,
            "$NOTIFICATION_USER_ID = ?",
            arrayOf(userId.toString()),
            null,
            null,
            "$NOTIFICATION_CREATED_AT DESC"
        )

        val notifications = mutableListOf<Notification>()
        while (cursor.moveToNext()) {
            notifications.add(
                Notification(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(NOTIFICATION_ID)),
                    userId = cursor.getInt(cursor.getColumnIndexOrThrow(NOTIFICATION_USER_ID)),
                    bookingId = cursor.getInt(cursor.getColumnIndexOrThrow(NOTIFICATION_BOOKING_ID)),
                    type = cursor.getString(cursor.getColumnIndexOrThrow(NOTIFICATION_TYPE)),
                    title = cursor.getString(cursor.getColumnIndexOrThrow(NOTIFICATION_TITLE)),
                    message = cursor.getString(cursor.getColumnIndexOrThrow(NOTIFICATION_MESSAGE)),
                    isRead = cursor.getInt(cursor.getColumnIndexOrThrow(NOTIFICATION_IS_READ)) == 1,
                    actionUrl = cursor.getString(cursor.getColumnIndexOrThrow(NOTIFICATION_ACTION_URL)),
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(NOTIFICATION_CREATED_AT))
                )
            )
        }
        cursor.close()
        return notifications
    }

    fun getUnreadNotificationCount(userId: Int): Int {
        val db = readableDatabase
        val cursor = db.query(
            NOTIFICATIONS_TABLE,
            null,
            "$NOTIFICATION_USER_ID = ? AND $NOTIFICATION_IS_READ = 0",
            arrayOf(userId.toString()),
            null,
            null,
            null
        )
        val count = cursor.count
        cursor.close()
        return count
    }

    fun markNotificationAsRead(notificationId: Int): Int {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(NOTIFICATION_IS_READ, 1)
        }
        return db.update(NOTIFICATIONS_TABLE, contentValues, "$NOTIFICATION_ID = ?", arrayOf(notificationId.toString()))
    }

    fun markAllNotificationsAsRead(userId: Int): Int {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(NOTIFICATION_IS_READ, 1)
        }
        return db.update(NOTIFICATIONS_TABLE, contentValues, "$NOTIFICATION_USER_ID = ?", arrayOf(userId.toString()))
    }

    fun deleteNotification(notificationId: Int): Int {
        val db = writableDatabase
        return db.delete(NOTIFICATIONS_TABLE, "$NOTIFICATION_ID = ?", arrayOf(notificationId.toString()))
    }

    // ==================== FAQ OPERATIONS ====================

    fun addFAQ(faq: FAQ): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(FAQ_CATEGORY, faq.category)
            put(FAQ_QUESTION, faq.question)
            put(FAQ_ANSWER, faq.answer)
        }
        return db.insert(FAQS_TABLE, null, contentValues)
    }

    fun getAllFAQs(): List<FAQ> {
        val db = readableDatabase
        val cursor = db.query(
            FAQS_TABLE,
            null,
            null,
            null,
            null,
            null,
            "$FAQ_CATEGORY ASC, $FAQ_CREATED_AT DESC"
        )

        val faqs = mutableListOf<FAQ>()
        while (cursor.moveToNext()) {
            faqs.add(
                FAQ(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(FAQ_ID)),
                    category = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_CATEGORY)),
                    question = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_QUESTION)),
                    answer = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_ANSWER)),
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_CREATED_AT))
                )
            )
        }
        cursor.close()
        return faqs
    }

    fun getFAQsByCategory(category: String): List<FAQ> {
        val db = readableDatabase
        val cursor = db.query(
            FAQS_TABLE,
            null,
            "$FAQ_CATEGORY = ?",
            arrayOf(category),
            null,
            null,
            "$FAQ_CREATED_AT DESC"
        )

        val faqs = mutableListOf<FAQ>()
        while (cursor.moveToNext()) {
            faqs.add(
                FAQ(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(FAQ_ID)),
                    category = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_CATEGORY)),
                    question = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_QUESTION)),
                    answer = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_ANSWER)),
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(FAQ_CREATED_AT))
                )
            )
        }
        cursor.close()
        return faqs
    }

    fun getFAQCategories(): List<String> {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT DISTINCT $FAQ_CATEGORY FROM $FAQS_TABLE ORDER BY $FAQ_CATEGORY ASC",
            null
        )

        val categories = mutableListOf<String>()
        while (cursor.moveToNext()) {
            categories.add(cursor.getString(0))
        }
        cursor.close()
        return categories
    }

    // ==================== MAINTENANCE TIP OPERATIONS ====================

    fun addMaintenanceTip(tip: MaintenanceTip): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(TIP_DEVICE_TYPE, tip.deviceType)
            put(TIP_TITLE, tip.title)
            put(TIP_DESCRIPTION, tip.description)
            put(TIP_CONTENT, tip.tips)
        }
        return db.insert(MAINTENANCE_TIPS_TABLE, null, contentValues)
    }

    fun getAllMaintenanceTips(): List<MaintenanceTip> {
        val db = readableDatabase
        val cursor = db.query(
            MAINTENANCE_TIPS_TABLE,
            null,
            null,
            null,
            null,
            null,
            "$TIP_DEVICE_TYPE ASC, $TIP_CREATED_AT DESC"
        )

        val tips = mutableListOf<MaintenanceTip>()
        while (cursor.moveToNext()) {
            tips.add(
                MaintenanceTip(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(TIP_ID)),
                    deviceType = cursor.getString(cursor.getColumnIndexOrThrow(TIP_DEVICE_TYPE)),
                    title = cursor.getString(cursor.getColumnIndexOrThrow(TIP_TITLE)),
                    description = cursor.getString(cursor.getColumnIndexOrThrow(TIP_DESCRIPTION)),
                    tips = cursor.getString(cursor.getColumnIndexOrThrow(TIP_CONTENT)),
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(TIP_CREATED_AT))
                )
            )
        }
        cursor.close()
        return tips
    }

    fun getTipsByDeviceType(deviceType: String): List<MaintenanceTip> {
        val db = readableDatabase
        val cursor = db.query(
            MAINTENANCE_TIPS_TABLE,
            null,
            "$TIP_DEVICE_TYPE = ?",
            arrayOf(deviceType),
            null,
            null,
            "$TIP_CREATED_AT DESC"
        )

        val tips = mutableListOf<MaintenanceTip>()
        while (cursor.moveToNext()) {
            tips.add(
                MaintenanceTip(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(TIP_ID)),
                    deviceType = cursor.getString(cursor.getColumnIndexOrThrow(TIP_DEVICE_TYPE)),
                    title = cursor.getString(cursor.getColumnIndexOrThrow(TIP_TITLE)),
                    description = cursor.getString(cursor.getColumnIndexOrThrow(TIP_DESCRIPTION)),
                    tips = cursor.getString(cursor.getColumnIndexOrThrow(TIP_CONTENT)),
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(TIP_CREATED_AT))
                )
            )
        }
        cursor.close()
        return tips
    }

    // ==================== SUPPORT CONTACT OPERATIONS ====================

    fun addSupportContact(contact: SupportContact): Long {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(SUPPORT_CONTACT_TYPE, contact.contactType)
            put(SUPPORT_CONTACT_VALUE, contact.value)
            put(SUPPORT_CONTACT_LABEL, contact.label)
            put(SUPPORT_CONTACT_IS_ACTIVE, if (contact.isActive) 1 else 0)
        }
        return db.insert(SUPPORT_CONTACTS_TABLE, null, contentValues)
    }

    fun getActiveSupportContacts(): List<SupportContact> {
        val db = readableDatabase
        val cursor = db.query(
            SUPPORT_CONTACTS_TABLE,
            null,
            "$SUPPORT_CONTACT_IS_ACTIVE = 1",
            null,
            null,
            null,
            "$SUPPORT_CONTACT_TYPE ASC"
        )

        val contacts = mutableListOf<SupportContact>()
        while (cursor.moveToNext()) {
            contacts.add(
                SupportContact(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_ID)),
                    contactType = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_TYPE)),
                    value = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_VALUE)),
                    label = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_LABEL)),
                    isActive = cursor.getInt(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_IS_ACTIVE)) == 1,
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_CREATED_AT))
                )
            )
        }
        cursor.close()
        return contacts
    }

    fun getSupportContactsByType(contactType: String): List<SupportContact> {
        val db = readableDatabase
        val cursor = db.query(
            SUPPORT_CONTACTS_TABLE,
            null,
            "$SUPPORT_CONTACT_TYPE = ? AND $SUPPORT_CONTACT_IS_ACTIVE = 1",
            arrayOf(contactType),
            null,
            null,
            "$SUPPORT_CONTACT_CREATED_AT DESC"
        )

        val contacts = mutableListOf<SupportContact>()
        while (cursor.moveToNext()) {
            contacts.add(
                SupportContact(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_ID)),
                    contactType = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_TYPE)),
                    value = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_VALUE)),
                    label = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_LABEL)),
                    isActive = cursor.getInt(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_IS_ACTIVE)) == 1,
                    createdAt = cursor.getString(cursor.getColumnIndexOrThrow(SUPPORT_CONTACT_CREATED_AT))
                )
            )
        }
        cursor.close()
        return contacts
    }

    fun updateSupportContact(contact: SupportContact): Int {
        val db = writableDatabase
        val contentValues = ContentValues().apply {
            put(SUPPORT_CONTACT_TYPE, contact.contactType)
            put(SUPPORT_CONTACT_VALUE, contact.value)
            put(SUPPORT_CONTACT_LABEL, contact.label)
            put(SUPPORT_CONTACT_IS_ACTIVE, if (contact.isActive) 1 else 0)
        }
        return db.update(SUPPORT_CONTACTS_TABLE, contentValues, "$SUPPORT_CONTACT_ID = ?", arrayOf(contact.id.toString()))
    }

    fun deleteSupportContact(contactId: Int): Int {
        val db = writableDatabase
        return db.delete(SUPPORT_CONTACTS_TABLE, "$SUPPORT_CONTACT_ID = ?", arrayOf(contactId.toString()))
    }

    // ==================== SAMPLE DATA INSERTION ====================

    private fun insertSampleFAQs(db: SQLiteDatabase) {
        val faqs = listOf(
            FAQ(category = "General", question = "What is TechCare Services?", answer = "TechCare Services is a comprehensive electronic device repair and maintenance service platform that provides professional repair services for smartphones, laptops, TVs, AC units, refrigerators, washing machines, and more."),
            FAQ(category = "General", question = "How do I create an account?", answer = "You can create an account by clicking the 'Register' button on the login screen. Provide your name, email, phone number, and password to complete the registration."),
            FAQ(category = "Booking", question = "How do I book a service?", answer = "Navigate to the Services section, select the device type and service you need, fill in the details about your device issue, choose your preferred appointment date and time, and submit the booking request."),
            FAQ(category = "Booking", question = "Can I change my appointment date and time?", answer = "Yes, you can modify your appointment details through your booking history. Click on the booking you wish to change and update the date/time as needed."),
            FAQ(category = "Services", question = "What services do you offer?", answer = "We offer repair services for: Smartphones (screen, battery, water damage, charging port), Laptops (screen, charging, hard drive, RAM), TVs (screen, picture issues, remote), AC units, Refrigerators, and Washing Machines."),
            FAQ(category = "Services", question = "Do you offer home pickup and delivery?", answer = "Yes, we offer both home pickup and drop-off services. You can choose your preferred service method during booking."),
            FAQ(category = "Payment", question = "What payment methods do you accept?", answer = "We accept cash payment at service completion. Digital payment options will be available soon."),
            FAQ(category = "Repair", question = "What is your repair turnaround time?", answer = "Most repairs are completed within 3-5 business days. Complex repairs may take longer. You'll receive updates about your repair status via notifications."),
            FAQ(category = "Repair", question = "Do you provide warranty on repairs?", answer = "Yes, we provide a 30-day warranty on all parts replaced and labor. If any issue arises within this period, we'll fix it at no extra cost.")
        )

        for (faq in faqs) {
            val contentValues = ContentValues().apply {
                put(FAQ_CATEGORY, faq.category)
                put(FAQ_QUESTION, faq.question)
                put(FAQ_ANSWER, faq.answer)
            }
            db.insert(FAQS_TABLE, null, contentValues)
        }
    }

    private fun insertSampleMaintenanceTips(db: SQLiteDatabase) {
        val tips = listOf(
            MaintenanceTip(
                deviceType = "Smartphone",
                title = "Phone Care Tips",
                description = "Best practices for smartphone maintenance",
                tips = "1. Keep phone away from water and moisture\n2. Use a protective case and screen protector\n3. Clean screen with soft microfiber cloth\n4. Don't expose to extreme temperatures\n5. Avoid overcharging the battery\n6. Uninstall unused apps to free memory\n7. Update apps and OS regularly"
            ),
            MaintenanceTip(
                deviceType = "Laptop",
                title = "Laptop Maintenance Guide",
                description = "How to maintain your laptop for longevity",
                tips = "1. Keep vents and fans clean from dust\n2. Use laptop on hard surfaces to avoid overheating\n3. Clean keyboard and screen regularly\n4. Backup important files regularly\n5. Update antivirus and security software\n6. Avoid using laptop on soft surfaces like beds\n7. Use proper cable management\n8. Keep away from food and liquids"
            ),
            MaintenanceTip(
                deviceType = "Television",
                title = "TV Care Tips",
                description = "Proper maintenance for your television",
                tips = "1. Use a surge protector to prevent power fluctuations\n2. Dust the screen and vents regularly\n3. Maintain proper ventilation around the TV\n4. Avoid using too high brightness constantly\n5. Keep remote batteries fresh\n6. Protect from extreme temperatures\n7. Use soft cloth to clean screen\n8. Schedule professional maintenance annually"
            ),
            MaintenanceTip(
                deviceType = "Air Conditioner",
                title = "AC Maintenance Tips",
                description = "Keep your AC running efficiently",
                tips = "1. Clean filters every 2 weeks during heavy use\n2. Ensure proper airflow and ventilation\n3. Don't block the AC vents\n4. Keep outdoor unit clean\n5. Set temperature 2-3 degrees higher for efficiency\n6. Service professionally before summer\n7. Close doors and windows while running\n8. Avoid frequent on/off cycles"
            ),
            MaintenanceTip(
                deviceType = "Refrigerator",
                title = "Refrigerator Maintenance",
                description = "Tips to keep your fridge in good condition",
                tips = "1. Clean coils at the back every 6 months\n2. Don't overload the refrigerator\n3. Keep door seals clean and intact\n4. Set ideal temperature (37-40°F for fridge, 0°F for freezer)\n5. Clean shelves and drawers regularly\n6. Ensure proper ventilation around fridge\n7. Don't place hot food directly inside\n8. Check water drain holes for blockages"
            ),
            MaintenanceTip(
                deviceType = "Washing Machine",
                title = "Washing Machine Care",
                description = "Maintain your washing machine efficiently",
                tips = "1. Clean detergent dispenser regularly\n2. Leave door open after each wash to air dry\n3. Clean rubber seals monthly\n4. Don't overload the machine\n5. Use recommended detergent quantity\n6. Run empty wash cycle monthly\n7. Check inlet and outlet filters\n8. Service professionally annually"
            )
        )

        for (tip in tips) {
            val contentValues = ContentValues().apply {
                put(TIP_DEVICE_TYPE, tip.deviceType)
                put(TIP_TITLE, tip.title)
                put(TIP_DESCRIPTION, tip.description)
                put(TIP_CONTENT, tip.tips)
            }
            db.insert(MAINTENANCE_TIPS_TABLE, null, contentValues)
        }
    }

    private fun insertSampleSupportContacts(db: SQLiteDatabase) {
        val contacts = listOf(
            SupportContact(
                contactType = "phone",
                value = "+1-800-123-4567",
                label = "Customer Support Hotline",
                isActive = true
            ),
            SupportContact(
                contactType = "email",
                value = "support@techcareservices.com",
                label = "Email Support",
                isActive = true
            ),
            SupportContact(
                contactType = "whatsapp",
                value = "+1-800-123-4568",
                label = "WhatsApp Chat Support",
                isActive = true
            ),
            SupportContact(
                contactType = "address",
                value = "123 Tech Street, Service City, SC 12345",
                label = "Service Center Address",
                isActive = true
            ),
            SupportContact(
                contactType = "chat",
                value = "https://chat.techcareservices.com",
                label = "Live Chat Support",
                isActive = true
            )
        )

        for (contact in contacts) {
            val contentValues = ContentValues().apply {
                put(SUPPORT_CONTACT_TYPE, contact.contactType)
                put(SUPPORT_CONTACT_VALUE, contact.value)
                put(SUPPORT_CONTACT_LABEL, contact.label)
                put(SUPPORT_CONTACT_IS_ACTIVE, if (contact.isActive) 1 else 0)
            }
            db.insert(SUPPORT_CONTACTS_TABLE, null, contentValues)
        }
    }
}
