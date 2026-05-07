package com.utech.adminfeastify

import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import com.utech.adminfeastify.Model.AllMenu
import com.utech.adminfeastify.databinding.ActivityAddItemBinding
import com.utech.adminfeastify.databinding.ActivitySignBinding

class AddItemActivity : AppCompatActivity() {

    //Food Item Detail
    private lateinit var foodName: String
    private lateinit var foodPrice:  String
    private lateinit var foodDescription: String
    private var foodImageUri: Uri? = null
    private lateinit var foodIngredients: String


    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase


    private val binding: ActivityAddItemBinding by lazy {
        ActivityAddItemBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        binding.addItemButton.setOnClickListener {
            foodName = binding.foodName.text.toString().trim()
            foodPrice = binding.foodPrice.text.toString().trim()
            foodDescription = binding.foodDescription.text.toString().trim()
            foodIngredients = binding.foodIngredients.text.toString().trim()
            if(foodName.isNotEmpty() && foodPrice.isNotEmpty() && foodDescription.isNotEmpty() && foodIngredients.isNotEmpty()){
                uploadData()
                Toast.makeText(this, "Item Added Successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
            }
        }

        binding.foodImage.setOnClickListener {
            pickImage.launch("image/*")
        }
        binding.BackButton.setOnClickListener {
            finish()
        }

    }
    val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()){
            uri ->
        if(uri!= null){
            binding.foodImage.setImageURI(uri)
            foodImageUri = uri
        }
    }
    private fun uploadData() {
        val menuRef = database.getReference("menu")
        val newItemKey = menuRef.push().key
        if (foodImageUri != null) {
            val storageRef = FirebaseStorage.getInstance().reference
            val imageRef = storageRef.child("menu_images/${newItemKey}.jpg")
            val uploadTask = imageRef.putFile(foodImageUri!!)
            uploadTask.addOnSuccessListener {
                imageRef.downloadUrl.addOnSuccessListener { uri ->
                    val newItem = AllMenu(
                        foodName,
                        foodPrice,
                        foodDescription,
                        uri.toString(),
                        foodIngredients
                    )
                    newItemKey?.let { key ->
                        menuRef.child(key).setValue(newItem).addOnSuccessListener {
                            Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show()
                        }.addOnFailureListener {
                            Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }.addOnFailureListener {
                Toast.makeText(this, "Failed to upload image", Toast.LENGTH_SHORT).show()
            }
        }else{
            Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show()
        }
    }


}