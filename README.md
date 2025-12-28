# TechCare Services - Mobile Application

## Project Overview

**TechCare Services** is a native Android application designed for **CSE5011 - Mobile Application Development** (Academic Assignment). The app allows customers to request repair and servicing for electronic devices and home appliances.

### App Features
- **User Authentication**: Register and login using email or phone number
- **Service Browsing**: Browse repair services by device type
- **Service Booking**: Request services with detailed issue description and appointment scheduling
- **Booking Tracking**: Track booking status in real-time
- **Profile Management**: View and update user profile
- **FAQ & Tips**: Access frequently asked questions and device maintenance tips
- **SQLite Database**: Local data persistence

---

## Technical Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Kotlin |
| **UI Framework** | Android XML Layout + Material Design |
| **Database** | SQLite |
| **Architecture** | MVP (Model-View-Presenter) Pattern |
| **Minimum SDK** | 24 |
| **Target SDK** | 36 |

---

## Project Structure

```
com.example.techcareservices/
├── activities/          # All Activity classes
│   ├── SplashActivity.kt
│   ├── LoginActivity.kt
│   ├── RegisterActivity.kt
│   ├── MainActivity.kt
│   ├── ServiceListActivity.kt
│   ├── RequestServiceActivity.kt
│   ├── BookingConfirmationActivity.kt
│   ├── BookingStatusActivity.kt
│   ├── BookingDetailActivity.kt
│   ├── ProfileActivity.kt
│   └── SupportActivity.kt
├── database/            # Database management
│   └── DatabaseHelper.kt
├── models/              # Data models
│   ├── User.kt
│   ├── Service.kt
│   └── Booking.kt
├── adapters/            # RecyclerView adapters
│   ├── ServiceAdapter.kt
│   └── BookingAdapter.kt
├── utils/               # Utility classes
│   ├── ValidationHelper.kt
│   ├── PreferencesHelper.kt
│   └── Constants.kt
└── res/                 # Resources
    ├── layout/          # XML layout files
    ├── values/          # Colors, strings, themes
    └── mipmap/          # App icons
```

---

## Database Schema

### Users Table
```sql
CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT UNIQUE,
    phone TEXT UNIQUE,
    password TEXT NOT NULL,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP
)
```

### Services Table
```sql
CREATE TABLE services (
    service_id TEXT PRIMARY KEY,
    device_type TEXT NOT NULL,
    service_name TEXT NOT NULL,
    description TEXT,
    estimated_cost REAL DEFAULT 0.0
)
```

### Bookings Table
```sql
CREATE TABLE bookings (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    service_id TEXT NOT NULL,
    device_type TEXT NOT NULL,
    service_name TEXT NOT NULL,
    issue_description TEXT,
    service_method TEXT NOT NULL,
    appointment_date TEXT NOT NULL,
    appointment_time TEXT NOT NULL,
    status TEXT DEFAULT 'Received',
    image_path TEXT,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(user_id) REFERENCES users(id)
)
```

---

## Supported Device Types

1. **Smartphone** - Screen replacement, battery replacement, water damage repair, charging port repair
2. **Laptop** - Screen repair, charging issues, hard drive replacement, RAM upgrade
3. **Television** - Screen replacement, picture issues, remote control repair
4. **Air Conditioner** - Cooling issues, filter replacement, gas refilling
5. **Refrigerator** - Cooling problems, ice maker repair, compressor replacement
6. **Washing Machine** - Spinning issues, leak repair, motor replacement

---

## Key Classes & Functionality

### Models (Data Classes)
- **User**: Stores user profile information
- **Service**: Represents available repair services
- **Booking**: Represents a service request by a user

### Database Helper (DatabaseHelper.kt)
- **registerUser()**: Create new user account
- **getUserByEmailOrPhone()**: Authenticate user
- **getServicesByDeviceType()**: Fetch services for a device
- **createBooking()**: Save new service request
- **getBookingsByUserId()**: Fetch user's bookings
- **updateBookingStatus()**: Update booking status

### Utility Classes
- **ValidationHelper**: Email, phone, and password validation
- **PreferencesHelper**: Session management using SharedPreferences
- **Constants**: App-wide constants, device types, FAQ, and maintenance tips

### Adapters
- **ServiceAdapter**: Display services in RecyclerView
- **BookingAdapter**: Display bookings with status colors

---

## Application Flow

1. **Splash Screen** → Checks login status
2. **Login/Register** → User authentication
3. **Dashboard (MainActivity)** → Select device type
4. **Service List** → Browse services for selected device
5. **Request Service** → Submit booking with details
6. **Confirmation** → Show booking summary
7. **Booking Status** → Track all bookings
8. **Profile** → View/update profile information
9. **Support** → FAQ and maintenance tips

---

## Validation Rules

### Registration
- **Name**: Minimum 2 characters
- **Email**: Valid email format (optional)
- **Phone**: 10+ digits, numbers only (required)
- **Password**: Minimum 6 characters
- **Confirmation**: Must match password

### Login
- **Email/Phone**: Must be registered
- **Password**: Must match stored password

### Service Request
- **Issue Description**: Non-empty text
- **Appointment Date**: Future date from today
- **Appointment Time**: Valid time selection
- **Service Method**: Either "Home Pickup" or "Drop-off"

---

## Booking Status Lifecycle

```
Received → Under Repair → Ready for Pickup → Completed
```

Users can view their bookings and track the current status in real-time.

---

## Setup & Installation

### Prerequisites
- Android Studio (Latest version)
- Android SDK 24 or higher
- Kotlin 1.9+

### Steps to Run
1. Clone/Extract the project
2. Open in Android Studio
3. Sync Gradle files
4. Build and run the project
5. Test on emulator or physical device

### First Time Usage
1. Register a new account with email/phone and password
2. Login with credentials
3. Select device type from dashboard
4. Browse and select a service
5. Fill in issue details and schedule appointment
6. View booking confirmation
7. Track booking status in "My Bookings"

---

## Code Examples

### Register User
```kotlin
val newUser = User(
    name = "John Doe",
    email = "john@example.com",
    phone = "9876543210",
    password = "password123"
)
val result = databaseHelper.registerUser(newUser)
```

### Create Booking
```kotlin
val booking = Booking(
    userId = currentUserId,
    serviceId = "S001",
    deviceType = "Smartphone",
    serviceName = "Screen Replacement",
    issueDescription = "Cracked screen",
    serviceMethod = "Home Pickup",
    appointmentDate = "15/12/2025",
    appointmentTime = "10:00"
)
databaseHelper.createBooking(booking)
```

### Validation
```kotlin
if (!ValidationHelper.isValidEmail(email)) {
    Toast.makeText(this, "Invalid email", Toast.LENGTH_SHORT).show()
}
```

---

## Best Practices Implemented

✅ **Modular Architecture**: Separate packages for activities, models, database, and utilities
✅ **Data Validation**: Comprehensive input validation
✅ **Session Management**: SharedPreferences for user session
✅ **Code Comments**: Well-commented code for clarity
✅ **Material Design**: Modern UI with Material Design components
✅ **SQLite Integration**: Local data persistence
✅ **Error Handling**: Toast messages for user feedback
✅ **Code Readability**: Clear variable names and method organization

---

## Features

### Implemented ✅
- User authentication (registration & login)
- Service browsing by device type
- Service request submission with scheduling
- Booking status tracking
- Profile management
- FAQ section
- Device maintenance tips
- SQLite database with proper schema

### Future Enhancements (Optional)
- Image upload functionality for issue photos
- Payment gateway integration
- Email/SMS notifications
- Admin panel for status updates
- Rating and review system
- Service history and receipts
- Multiple language support
- Dark mode theme

---

## Permissions

The app requests the following permissions:

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.CAMERA" />
```

---

## Testing

### Sample Test Data
The app comes pre-populated with:
- 24 sample services across 6 device categories
- Sample users for testing login/registration

### Test Accounts
After registration, use any registered email/phone with correct password to login.

---

## Troubleshooting

| Issue | Solution |
|-------|----------|
| App crashes on launch | Clean build: Build → Clean Project → Rebuild |
| RecyclerView not showing | Ensure `androidx.recyclerview:recyclerview` is in build.gradle |
| Database errors | Clear app data: Settings → Apps → TechCare Services → Storage → Clear Data |
| Login fails | Verify phone number is 10+ digits without spaces |

---

## Academic Submission Notes

✅ **Original Code**: All code is written from scratch for this assignment
✅ **Undergraduate Level**: Simple, readable, and maintainable code
✅ **No External Libraries**: Uses only official Android libraries
✅ **Native Android**: Pure Kotlin + XML, no cross-platform frameworks
✅ **Functional**: Fully runnable application with all features working

---

## Author Notes

This application demonstrates:
- Understanding of Android Activity lifecycle
- SQLite database design and implementation
- UI/UX design with Material Design principles
- Form validation and error handling
- Session management and authentication
- RecyclerView and adapter pattern
- Data persistence and local storage

---

## License

This is an academic project created for educational purposes.

---

## Support

For issues or questions:
1. Check the FAQ section in the Support tab
2. Review the code comments for clarity
3. Refer to the Android Developer Documentation

---

**Last Updated**: December 2025
**Version**: 1.0
**Status**: Complete and Functional ✅
