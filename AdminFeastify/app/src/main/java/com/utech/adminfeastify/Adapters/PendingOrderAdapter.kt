package com.utech.adminfeastify.Adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.utech.adminfeastify.databinding.PendingOrderItemBinding

class PendingOrderAdapter (private val customerNames: MutableList<String>, private val quantity: MutableList<String>, private val foodImages:MutableList<Int>) : RecyclerView.Adapter<PendingOrderAdapter.PendingOrderViewHolder>(){
    inner class PendingOrderViewHolder(private val binding: PendingOrderItemBinding) :RecyclerView.ViewHolder(binding.root) {
        private var isAccepted = false
        fun bind(position: Int) {
            binding.apply {
                customerName.text = customerNames[position]
                quantityText.text = quantity[position]
                foodImage.setImageResource(foodImages[position])
                interactionButton.apply{
                    if(!isAccepted){
                        text = "Accepted"
                    }else{
                        text = "Dispatch"
                    }
                    setOnClickListener {
                        if(!isAccepted){
                            text = "Dispatch"
                            isAccepted = true
                            showToast("Order Accepted")
                        }
                        else{
                            customerNames.removeAt(adapterPosition)
                            notifyItemRemoved(adapterPosition)
                            showToast("Order is Dispatched")
                        }
                    }
                }
            }

        }
        private fun showToast(message:String){
            Toast.makeText(binding.root.context,message,Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PendingOrderViewHolder {
        var binding = PendingOrderItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return PendingOrderViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PendingOrderViewHolder,
        position: Int
    ) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = customerNames.size
}