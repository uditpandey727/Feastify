package com.utech.feastify

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import com.utech.feastify.databinding.ActivityChooseLocationBinding
import com.utech.feastify.databinding.ActivityLoginBinding

class ChooseLocationActivity : AppCompatActivity() {
    private val binding: ActivityChooseLocationBinding by lazy {
        ActivityChooseLocationBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        val locationList = arrayOf("Prayagraj", "Lucknow", "Noida", "Istanbul", "Karachi", "Los Angeles", "Tokyo")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1,locationList)
        val autoCompleteTextView = binding.listOflocation
        autoCompleteTextView.setAdapter(adapter)
    }
}