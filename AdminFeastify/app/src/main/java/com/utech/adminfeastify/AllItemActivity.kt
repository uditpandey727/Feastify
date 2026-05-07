package com.utech.adminfeastify

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.utech.adminfeastify.Adapters.MenuItemAdapter
import com.utech.adminfeastify.Model.AllMenu
import com.utech.adminfeastify.databinding.ActivityAllItemBinding

class AllItemActivity : AppCompatActivity() {
    private lateinit var databaseReference: DatabaseReference
    private lateinit var database: FirebaseDatabase
    private var menuItem: ArrayList<AllMenu> = ArrayList()

    private val binding : ActivityAllItemBinding by lazy {
        ActivityAllItemBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        database = FirebaseDatabase.getInstance()
        databaseReference = database.reference
        retrieveMenuItem()

        var cartFoodName = listOf("Burger", "Momo", "Canon")
        var cartItemPrice = listOf("$6", "$7","$9")
        var cartImage = listOf(
            R.drawable.menu_photo1,
            R.drawable.menu_photo2,
            R.drawable.menu_photo3
        )
        binding.BackButton.setOnClickListener {
            finish()
        }


//        binding.proceedBtn.setOnClickListener {
//            val intent = Intent(requireContext(),PayOutActivity::class.java)
//            startActivity(intent)
//        }
    }
    private fun retrieveMenuItem(){
        val foodRef: DatabaseReference = database.reference.child("menu")
        // Fetch Data from database
//        foodRef.addListenerForSingleValueEvent(object )
        foodRef.addListenerForSingleValueEvent(object :ValueEventListener{

            override fun onDataChange(snapshot: DataSnapshot) {
                menuItem.clear()
                for(foodSnapshot in snapshot.children) {
                    val food = foodSnapshot.getValue(AllMenu::class.java)
                    food?.let {
                        menuItem.add(it)
                    }
                }
                setAdapter()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.d("Database Error", "Error : ${error.message}")
            }
        })
    }
    private fun setAdapter(){
        val adapter = MenuItemAdapter(this,menuItem,databaseReference)
        binding.menuRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.menuRecyclerView.adapter = adapter
    }
}