package com.utech.feastify.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.utech.feastify.R
import com.utech.feastify.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentProfileBinding.inflate(inflater, container, false)

        auth = FirebaseAuth.getInstance()
        setUserData()

        binding.saveInfoButton.setOnClickListener {
            val name = binding.profileName.text.toString()
            val address = binding.profileAddress.text.toString()
            val email = binding.profileEmail.text.toString()
            val phoneNo = binding.profilePhoneNo.text.toString()
            val user = auth.currentUser
            if(user!=null){
                val userId = user.uid
                val userReference: DatabaseReference = database.reference.child("users").child(userId)
                val userData = hashMapOf(
                    "name" to name,
                    "address" to address,
                    "email" to email,
                    "phoneNo" to phoneNo
                )
                userReference.setValue(userData).addOnSuccessListener {
                    Toast.makeText(requireContext(),"Profile Updated",Toast.LENGTH_SHORT).show()
                }.addOnFailureListener {
                    Toast.makeText(requireContext(),"Profile Updation Failed!!",Toast.LENGTH_SHORT).show()
                }

            }
        }

        return binding.root
    }

    private fun setUserData() {
        val user = auth.currentUser
        if(user!=null){
            val userId = user.uid
            val userReference: DatabaseReference = database.reference.child("users").child(userId)

            userReference.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val name = snapshot.child("name").getValue(String::class.java)
                        val address = snapshot.child("address").getValue(String::class.java)
                        val email = snapshot.child("email").getValue(String::class.java)
                        val phoneNo = snapshot.child("phoneNo").getValue(String::class.java)
                        binding.apply {
                            this.profileName.setText(name)
                            this.profileAddress.setText(address)
                            this.profileEmail.setText(email)
                            this.profilePhoneNo.setText(phoneNo)
                        }
                    }
                }
                override fun onCancelled(error: DatabaseError) {

                }

            })


        }

    }
}