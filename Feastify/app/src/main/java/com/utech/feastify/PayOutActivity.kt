package com.utech.feastify

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import com.utech.feastify.databinding.ActivityPayOutBinding

class PayOutActivity : AppCompatActivity() {
    lateinit var binding: ActivityPayOutBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    private lateinit var name: String
    private lateinit var address: String
    private lateinit var phoneNo: String
    private lateinit var paymentMethod: String
    private lateinit var totalAmount: String
    private lateinit var foodName: ArrayList<String>
    private lateinit var foodPrice: ArrayList<String>
    private lateinit var foodImage: ArrayList<Int>
    private lateinit var foodDescription: ArrayList<String>
    private lateinit var foodQuantity: ArrayList<Int>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPayOutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        binding.imageButton.setOnClickListener {
            finish()
        }

        setUserData()

        val intent = intent
        foodName = intent.getStringArrayListExtra("foodName") as ArrayList<String>
        foodPrice = intent.getStringArrayListExtra("foodPrice") as ArrayList<String>
        foodImage = intent.getIntegerArrayListExtra("foodImage") as ArrayList<Int>

        totalAmount = "₹" + calculateTotalAmount(foodPrice, foodQuantity).toString()
        binding.totalAmount.setText(totalAmount)

        binding.placeOrderButton.setOnClickListener {
            val bottomSheetDialog = CongratsBottomSheet()
            bottomSheetDialog.show(supportFragmentManager,"Test")
        }
    }

    private fun calculateTotalAmount(
        foodPrice: ArrayList<String>,
        foodQuantity: kotlin.collections.ArrayList<Int>
    ): String {
        var totalAmount = 0.0
        for (i in 0 until foodPrice.size) {
            val price = foodPrice[i].toDouble()
            val quantity = foodQuantity[i]
            totalAmount += price * quantity
        }
        return String.format("%.2f", totalAmount)
    }

    private fun setUserData() {
        val user = auth.currentUser
        if(user!=null){
            val userId = user.uid
            val userReference: DatabaseReference = database.child("users").child(userId)

            userReference.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val name = snapshot.child("name").getValue(String::class.java)
                        val address = snapshot.child("address").getValue(String::class.java)
                        val phoneNo = snapshot.child("phoneNo").getValue(String::class.java)
                        binding.apply {
                            this.name.setText(name)
                            this.address.setText(address)
                            this.phoneNo.setText(phoneNo)
                        }
                    }
                }
                override fun onCancelled(error: DatabaseError) {

                }

            })


        }

    }
}