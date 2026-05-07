package com.utech.feastify.fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.utech.feastify.PayOutActivity
import com.utech.feastify.R
import com.utech.feastify.adapter.CartAdapter
import com.utech.feastify.databinding.FragmentCartBinding
import com.utech.feastify.model.CartItems
import kotlin.jvm.java


class CartFragment : Fragment() {
    private lateinit var binding: FragmentCartBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase
    private lateinit var foodNames: MutableList<String>
    private lateinit var foodPrices: MutableList<String>
    private lateinit var foodImagesUri: MutableList<Int>
    private lateinit var foodDescription: MutableList<String>
    private lateinit var foodQuantity: MutableList<Int>
    private lateinit var adapter: CartAdapter
    private lateinit var userId: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCartBinding.inflate(inflater, container, false)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        retrieveCartItems()


        binding.cartRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.cartRecyclerView.adapter = adapter
        binding.proceedBtn.setOnClickListener {
            getOrderItemDetails()
            val intent = Intent(requireContext(), PayOutActivity::class.java)

            startActivity(intent)
        }
        return binding.root
    }

    private fun getOrderItemDetails() {
        val orderIdsReference: DatabaseReference =
            database.reference.child("users").child(userId).child("CartItems")
        val foodName = mutableListOf<String>()
        val foodPrice = mutableListOf<String>()
        val foodImage = mutableListOf<Int>()
        val foodDescription = mutableListOf<String>()
        val foodQuantity = adapter.getUpdatedItemQuantity()

        orderIdsReference.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                for (orderSnapshot in snapshot.children) {
                    val orderItem = orderSnapshot.getValue(CartItems::class.java)
                    if (orderItem != null) {
                        foodName.add(orderItem.foodNames!!)
                        foodPrice.add(orderItem.foodPrices!!)
                        foodImage.add(orderItem.foodImage!!)
                        foodDescription.add(orderItem.foodDescriptions!!)
                    }
                }
                orderNow(foodName, foodPrice, foodImage, foodDescription, foodQuantity)
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(requireContext(), "$error", Toast.LENGTH_SHORT).show()
            }

        })
    }

    private fun orderNow(
        foodName: MutableList<String>,
        foodPrice: MutableList<String>,
        foodImage: MutableList<Int>,
        foodDescription: MutableList<String>,
        foodQuantity: MutableList<Int>
    ) {
        if (isAdded && context != null) {
            val intent = Intent(requireContext(), PayOutActivity::class.java)
            intent.putStringArrayListExtra("foodName", ArrayList(foodName))
            intent.putStringArrayListExtra("foodPrice", ArrayList(foodPrice))
            intent.putIntegerArrayListExtra("foodImage", ArrayList(foodImage))
            intent.putStringArrayListExtra("foodDescription", ArrayList(foodDescription))
            intent.putIntegerArrayListExtra("foodQuantity", ArrayList(foodQuantity))
            startActivity(intent)
        }
    }

    private fun retrieveCartItems() {
        database = FirebaseDatabase.getInstance()
        userId = auth.currentUser?.uid ?: ""
        val cartItemRef: DatabaseReference =
            database.reference.child("user").child(userId).child("CartItems")

        foodNames = mutableListOf()
        foodPrices = mutableListOf()
        foodImagesUri = mutableListOf()
        foodDescription = mutableListOf()
        foodQuantity = mutableListOf()

        cartItemRef.get().addOnSuccessListener { snapshot ->
            for (cartItemSnapshot in snapshot.children) {
                val cartItem = cartItemSnapshot.getValue(CartItems::class.java)
                if (cartItem != null) {
                    foodNames.add(cartItem.foodNames!!)
                    foodPrices.add(cartItem.foodPrices!!)
                    foodImagesUri.add(cartItem.foodImage!!)
                    foodDescription.add(cartItem.foodDescriptions!!)
                    foodQuantity.add(cartItem.foodQuantity!!)

                    val adapter = CartAdapter(
                        foodNames,
                        foodPrices,
                        foodImagesUri,
                        foodDescription,
                        foodQuantity,
                        this
                    )
                    binding.cartRecyclerView.layoutManager = LinearLayoutManager(requireContext())
                    binding.cartRecyclerView.adapter = adapter


                }
            }

        }
    }

    companion object {

    }
}