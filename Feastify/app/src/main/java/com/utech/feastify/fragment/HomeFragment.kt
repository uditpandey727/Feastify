package com.utech.feastify.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.denzcoskun.imageslider.constants.ScaleTypes
import com.denzcoskun.imageslider.interfaces.ItemClickListener
import com.denzcoskun.imageslider.models.SlideModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.utech.feastify.R
import com.utech.feastify.adapter.MenuAdapter
import com.utech.feastify.adapter.PopularAdapter
import com.utech.feastify.databinding.FragmentHomeBinding
import com.utech.feastify.model.MenuItems

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var database: FirebaseDatabase
    private lateinit var menuItems: MutableList<MenuItems>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        binding.viewMenuTxt.setOnClickListener{
            val bottomSheetDialog = MenuBottomSheetFragment()
            bottomSheetDialog.show(parentFragmentManager,"test")
        }
        retreiveAndDisplayPopularItem()
        return binding.root
    }
    private fun retreiveAndDisplayPopularItem(){
        database = FirebaseDatabase.getInstance()
        val foodRef: DatabaseReference =  database.reference.child("menu")
        menuItems = mutableListOf()

        // Retrieve data from database

        foodRef.addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                for(foodSnapshot in snapshot.children){
                    val menuItem = foodSnapshot.getValue(MenuItems::class.java)
                    if(menuItem != null){
                        menuItems.add(menuItem)
                    }
                }
                // Dispaly Random Popular Items
                randomPopularItems()
            }



            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(requireContext(),"$error", Toast.LENGTH_SHORT).show()
            }
        })

    }
    private fun randomPopularItems() {
        // Shuffle List of item
        val index = menuItems.indices.toList().shuffled()
        val numItems = 6
        val randomMenuItems = index.take(numItems).map { menuItems[it] }

        setPopularItemsAdapter(randomMenuItems)
    }

    private fun setPopularItemsAdapter(randomMenuItems: List<MenuItems>) {
        val adapter = MenuAdapter(randomMenuItems as MutableList<MenuItems>, requireContext())
        binding.popularRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.popularRecyclerView.adapter = adapter

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imageList = ArrayList<SlideModel>()
        imageList.add(SlideModel(R.drawable.banner1,ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.banner2,ScaleTypes.FIT))
        imageList.add(SlideModel(R.drawable.banner3,ScaleTypes.FIT))

        val imageSlider = binding.imageSlider
        imageSlider.setImageList(imageList)
        imageSlider.setImageList(imageList, ScaleTypes.FIT)
        imageSlider.setItemClickListener(object : ItemClickListener {
            override fun doubleClick(position: Int) {
                TODO("Not yet implemented")
            }

            override fun onItemSelected(position: Int) {
                val itemPosition = 1//imageList(position)
                val itemMesssage = "Selected Image $position"
                Toast.makeText(requireContext(),itemMesssage,Toast.LENGTH_SHORT).show()

            }
        },
        )
//        val foodName = listOf("Burger", "Sandwich","momos", "Fryy Rice")
//        val price = listOf("5$","7$", "4$","64$")
//        val  popularFoodImages = listOf(
//            R.drawable.menu_photo1,
//            R.drawable.menu_photo2,
//            R.drawable.menu_photo3,
//            R.drawable.menu_photo4)
//        val adapter = PopularAdapter(foodName,price,popularFoodImages,requireContext())
//        binding.popularRecyclerView.layoutManager = LinearLayoutManager(requireContext())
//        binding.popularRecyclerView.adapter = adapter
    }

    companion object {

    }
}