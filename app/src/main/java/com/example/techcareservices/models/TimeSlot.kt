package com.example.techcareservices.models

/**
 * Time Slot model for service scheduling
 */
data class TimeSlot(
    val id: String,
    val startTime: String,
    val endTime: String,
    val displayText: String,
    var isSelected: Boolean = false
) {
    companion object {
        fun getAvailableSlots(): List<TimeSlot> {
            return listOf(
                TimeSlot("1", "09:00", "10:00", "9:00 AM - 10:00 AM"),
                TimeSlot("2", "10:00", "11:00", "10:00 AM - 11:00 AM"),
                TimeSlot("3", "11:00", "12:00", "11:00 AM - 12:00 PM"),
                TimeSlot("4", "12:00", "13:00", "12:00 PM - 1:00 PM"),
                TimeSlot("5", "13:00", "14:00", "1:00 PM - 2:00 PM"),
                TimeSlot("6", "14:00", "15:00", "2:00 PM - 3:00 PM"),
                TimeSlot("7", "15:00", "16:00", "3:00 PM - 4:00 PM"),
                TimeSlot("8", "16:00", "17:00", "4:00 PM - 5:00 PM"),
                TimeSlot("9", "17:00", "18:00", "5:00 PM - 6:00 PM"),
                TimeSlot("10", "18:00", "19:00", "6:00 PM - 7:00 PM"),
                TimeSlot("11", "19:00", "20:00", "7:00 PM - 8:00 PM"),
                TimeSlot("12", "20:00", "21:00", "8:00 PM - 9:00 PM")
            )
        }
    }
}
