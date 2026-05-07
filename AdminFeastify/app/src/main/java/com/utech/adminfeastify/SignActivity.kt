package com.utech.adminfeastify

import android.R
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database
import com.utech.adminfeastify.Model.UserModel
import com.utech.adminfeastify.databinding.ActivitySignBinding
import kotlin.math.log

class SignActivity : AppCompatActivity() {

    private lateinit var auth:FirebaseAuth
    private lateinit var userName: String
    private lateinit var email : String
    private lateinit var password : String
    private lateinit var nameOfRestaurant :String
    private lateinit var database: DatabaseReference
    private val binding: ActivitySignBinding by lazy {
        ActivitySignBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        database = Firebase.database.reference


        setContentView(binding.root)
        val locationList = arrayOf("Prayagraj", "Lucknow", "Noida", "Istanbul", "Karachi", "Los Angeles", "Tokyo")
        val adapter = ArrayAdapter(this, R.layout.simple_list_item_1,locationList)
        val autoCompleteTextView = binding.listOflocation
        autoCompleteTextView.setAdapter(adapter)
        binding.alreadyHaveAccButton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
        binding.signUpBtn.setOnClickListener {

            userName = binding.editTextOwnerName.text.toString().trim()
            nameOfRestaurant = binding.editTextRestaurantName.text.toString().trim()
            email = binding.editTextTextEmailAddress.text.toString().trim()
            password = binding.editTextTextPassword.text.toString().trim()
            if(userName.isBlank() ||nameOfRestaurant.isBlank() ||email.isBlank() ||password.isBlank() ){
                Toast.makeText(this, "Please FIll all Details", Toast.LENGTH_LONG)
            }
            else{
                createAccount(email,password)
            }
        }
    }
    private fun createAccount(email:String,password:String){
        auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener { task ->
            if(task.isSuccessful){
                Toast.makeText(this,"Account Created Successful",Toast.LENGTH_SHORT)
                saveUserData()
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
            else{
                Toast.makeText(this,"Account Creation Failed",Toast.LENGTH_SHORT)
                Log.d("Account","createAcccount : Failure",task.exception)
            }
        }
    }
    private fun saveUserData(){
        userName = binding.editTextOwnerName.text.toString()
        nameOfRestaurant = binding.editTextRestaurantName.text.toString()
        email = binding.editTextTextEmailAddress.text.toString()
        password = binding.editTextTextPassword.text.toString()
        val user = UserModel(userName,nameOfRestaurant,email,password)
        val userId = auth.currentUser!!.uid
        database.child("user").child(userId).setValue(user)

    }
}
