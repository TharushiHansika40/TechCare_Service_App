package com.example.techcareservices.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.techcareservices.R
import com.example.techcareservices.models.TimeSlot

/**
 * Time Slot Adapter - Display available time slots in a grid
 */
class TimeSlotAdapter(
    context: Context,
    private val slots: List<TimeSlot>,
    private val onSlotSelected: (TimeSlot) -> Unit
) : ArrayAdapter<TimeSlot>(context, 0, slots) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var view = convertView
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_time_slot, parent, false)
        }

        val slot = getItem(position) ?: return view

        val slotText: TextView = view.findViewById(R.id.slotText)
        slotText.text = slot.displayText

        // Style based on selection
        if (slot.isSelected) {
            view.setBackgroundColor(android.graphics.Color.parseColor("#2196F3"))
            slotText.setTextColor(android.graphics.Color.WHITE)
        } else {
            view.setBackgroundColor(android.graphics.Color.parseColor("#ffffff"))
            slotText.setTextColor(android.graphics.Color.parseColor("#333333"))
        }

        view.setOnClickListener {
            // Deselect previous selection
            slots.forEach { it.isSelected = false }
            // Select current slot
            slot.isSelected = true
            notifyDataSetChanged()
            onSlotSelected(slot)
        }

        return view
    }
}
