package com.example.techcareservices.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.techcareservices.R
import com.example.techcareservices.models.Service

/**
 * Adapter for displaying list of services in RecyclerView
 */
class ServiceAdapter(
    private val services: List<Service>,
    private val onItemClick: (Service) -> Unit
) : RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_service, parent, false)
        return ServiceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        val service = services[position]
        holder.bind(service)
    }

    override fun getItemCount(): Int = services.size

    inner class ServiceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val serviceName: TextView = itemView.findViewById(R.id.serviceName)
        private val serviceDescription: TextView = itemView.findViewById(R.id.serviceDescription)
        private val estimatedCost: TextView = itemView.findViewById(R.id.estimatedCost)

        fun bind(service: Service) {
            serviceName.text = service.serviceName
            serviceDescription.text = service.description
            estimatedCost.text = "Rs. ${service.estimatedCost}"

            itemView.setOnClickListener {
                onItemClick(service)
            }
        }
    }
}
