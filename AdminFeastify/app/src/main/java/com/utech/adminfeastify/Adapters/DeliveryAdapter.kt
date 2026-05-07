package com.utech.adminfeastify.Adapters

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.collection.LLRBNode
import com.utech.adminfeastify.Adapters.DeliveryAdapter.DeliveryViewHolder
import com.utech.adminfeastify.databinding.DeliveryItemBinding

class DeliveryAdapter(private val customerNames: ArrayList<String>, private val paymentStatus: ArrayList<String>)  : RecyclerView.Adapter<DeliveryViewHolder>(){

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeliveryViewHolder {
        var binding = DeliveryItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return DeliveryViewHolder(binding)
    }

    inner class DeliveryViewHolder(private val binding: DeliveryItemBinding) :RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int){
            binding.apply{
                customerNameText.text = customerNames[position]
                moneyStatus.text = paymentStatus[position]
                val colorMap = mapOf(
                    "received" to Color.GREEN, "notReceived" to Color.GRAY
                )
                moneyStatus.setTextColor(colorMap[paymentStatus[position]]?: Color.BLACK)
                deliveryStatus.setCardBackgroundColor(colorMap[paymentStatus[position]]?: Color.BLACK)



            }
        }

    }

    override fun onBindViewHolder(
        holder: DeliveryViewHolder,
        position: Int
    ) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = customerNames.size

}