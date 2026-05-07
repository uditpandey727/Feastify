package com.utech.adminfeastify

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.utech.adminfeastify.Adapters.PendingOrderAdapter
import com.utech.adminfeastify.databinding.ActivityPendingOrderBinding

class PendingOrderActivity : AppCompatActivity() {
    private val binding : ActivityPendingOrderBinding by lazy {
        ActivityPendingOrderBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.BackButton.setOnClickListener {
            finish()
        }
        var customerNames = listOf("Rohan", "Ajay", "Simran", "Karan", "Neha", "Vikram")

        var quantities= listOf("6", "7","9","2","4","3")
        var foodImages = listOf(
            R.drawable.menu_photo1,
            R.drawable.menu_photo2,
            R.drawable.menu_photo3,
            R.drawable.menu_photo1,
            R.drawable.menu_photo2,
            R.drawable.menu_photo3
        )
        val adapter = PendingOrderAdapter(ArrayList(customerNames),ArrayList(quantities),ArrayList(foodImages))
        binding.pendingOrderRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.pendingOrderRecyclerView.adapter = adapter
    }
}