package com.utech.feastify

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.utech.feastify.databinding.ActivityDetailsBinding
import com.utech.feastify.model.CartItems

class DetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailsBinding
    private lateinit var auth: FirebaseAuth

    private var foodName: String? = null
    private var foodPrice: String? = null
    private var foodDescription: String? = null
    private var foodIngredients: String? = null
    private var foodImage: String? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_details)
        auth = FirebaseAuth.getInstance()

        foodName  = intent.getStringExtra("MenuItemName")
        foodDescription  = intent.getStringExtra("MenuItemDescription")
//        val foodPrice  = intent.getStringExtra("MenuItemPrice")
        foodIngredients  = intent.getStringExtra("MenuItemIngredients")
        foodImage  = intent.getStringExtra("MenuItemImage")
        binding.detailFoodName.text = foodName
//        binding.deatiledFoodImage.setImageResource(foodImage)
        binding.detailFoodDescription.text = foodDescription
//        binding.detailFoodPrice.text = foodPrice
        binding.detailFoodIngredients.text = foodIngredients

        binding.imageButton2.setOnClickListener {
            finish()
        }
        binding.addToCartBtn.setOnClickListener {
            addItemToCart()
        }
    }

    private fun addItemToCart() {
        val database = FirebaseDatabase.getInstance().reference
        val userId = auth.currentUser?.uid

        val cartItem = CartItems(
            foodName.toString(),
            foodPrice.toString(),
            foodDescription.toString(),
            foodImage.toString(),
            1)

        // Save data to cartItem to Firebase
        database.child("user").child(userId.toString()).child("CartItems").push().setValue(cartItem)
            .addOnSuccessListener {
                Toast.makeText(this,"Item Added To Cart",Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener{
                Toast.makeText(this,"Item Not Added To Cart",Toast.LENGTH_SHORT).show()
            }

    }
}