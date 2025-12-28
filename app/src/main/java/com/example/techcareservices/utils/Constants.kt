package com.example.techcareservices.utils

/**
 * Constants used throughout the application
 */
object Constants {

    // Device types
    const val DEVICE_SMARTPHONE = "Smartphone"
    const val DEVICE_LAPTOP = "Laptop"
    const val DEVICE_TELEVISION = "Television"
    const val DEVICE_AC = "Air Conditioner"
    const val DEVICE_REFRIGERATOR = "Refrigerator"
    const val DEVICE_WASHING_MACHINE = "Washing Machine"

    // Service methods
    const val SERVICE_METHOD_PICKUP = "Home Pickup"
    const val SERVICE_METHOD_DROPOFF = "Drop-off"

    // Booking statuses
    const val STATUS_RECEIVED = "Received"
    const val STATUS_UNDER_REPAIR = "Under Repair"
    const val STATUS_READY_FOR_PICKUP = "Ready for Pickup"
    const val STATUS_COMPLETED = "Completed"

    // Intent extras
    const val EXTRA_DEVICE_TYPE = "device_type"
    const val EXTRA_SERVICE_ID = "service_id"
    const val EXTRA_BOOKING_ID = "booking_id"
    const val EXTRA_USER_ID = "user_id"

    // Request codes
    const val REQUEST_CODE_PICK_IMAGE = 100
    const val REQUEST_CODE_CAMERA = 101

    // FAQ Items
    val FAQ_ITEMS = listOf(
        Pair("What is TechCare Services?", "TechCare Services is a professional repair and servicing company for electronic devices and home appliances."),
        Pair("What devices do you repair?", "We repair smartphones, laptops, televisions, air conditioners, refrigerators, and washing machines."),
        Pair("How do I request a service?", "Select your device type, choose a service, fill in the issue details, and schedule a pickup or drop-off."),
        Pair("Can I upload an image of the issue?", "Yes, you can upload images to help us better understand the problem."),
        Pair("How long does repair take?", "Repair duration depends on the device and issue. We provide estimates during booking."),
        Pair("Do you provide home pickup?", "Yes, we offer home pickup service for your convenience."),
        Pair("What is the warranty on repairs?", "We provide 30 days warranty on parts and labor for all repairs."),
        Pair("Can I track my booking?", "Yes, you can track your booking status in real-time from the Booking Status section.")
    )

    // Maintenance tips
    val MAINTENANCE_TIPS = listOf(
        Pair("Smartphone", "Clean your phone regularly with a soft cloth. Avoid exposing it to extreme temperatures or moisture. Use a protective case."),
        Pair("Laptop", "Keep your laptop's vents clean to prevent overheating. Use a cooling pad. Avoid eating near your laptop to prevent dust accumulation."),
        Pair("Television", "Avoid touching the screen with wet hands. Use proper ventilation around the TV. Unplug during thunderstorms."),
        Pair("Air Conditioner", "Clean or replace filters monthly. Ensure proper room insulation. Check for refrigerant leaks regularly."),
        Pair("Refrigerator", "Clean the coils at least twice a year. Don't overfill. Keep the door sealed. Check temperature settings."),
        Pair("Washing Machine", "Don't overload with clothes. Clean the detergent dispenser regularly. Check hoses for leaks. Use appropriate detergent.")
    )
}
