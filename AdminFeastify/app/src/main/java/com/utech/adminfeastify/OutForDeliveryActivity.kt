package com.utech.adminfeastify

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.utech.adminfeastify.Adapters.DeliveryAdapter
import com.utech.adminfeastify.databinding.ActivityOutForDeliveryBinding

class OutForDeliveryActivity : AppCompatActivity() {
    private val binding : ActivityOutForDeliveryBinding by lazy {
        ActivityOutForDeliveryBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        var customerNames = listOf("Rohan", "Ajay", "Simran", "Karan", "Neha", "Vikram")
        var paymentStatus = listOf("Received", "Received", "Pending", "Not Received", "Received", "Not Received")
        binding.BackButton.setOnClickListener {
            finish()
        }
        val adapter = DeliveryAdapter(ArrayList(customerNames),ArrayList(paymentStatus))
        binding.deliveryRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.deliveryRecyclerView.adapter = adapter
    }
}