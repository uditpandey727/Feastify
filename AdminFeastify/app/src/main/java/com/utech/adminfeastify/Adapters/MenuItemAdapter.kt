package com.utech.adminfeastify.Adapters

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.database.DatabaseReference
import com.utech.adminfeastify.Model.AllMenu
import com.utech.adminfeastify.databinding.ItemItemBinding

class MenuItemAdapter(
    private val context : Context,
    private val menuList: ArrayList<AllMenu>,
    private val databaseReference: DatabaseReference

) : RecyclerView.Adapter<MenuItemAdapter.CartViewHolder>(){

    private val itemQuantities = IntArray(menuList.size){1}
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return CartViewHolder(binding)
    }
    override fun getItemCount(): Int = menuList.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(position)
    }
    inner class CartViewHolder(private val binding: ItemItemBinding) :RecyclerView.ViewHolder(binding.root){
        fun bind(position: Int) {
            binding.apply {
                val quantity = itemQuantities[position]
                val menuItem = menuList[position]
                val uriString = menuItem.foodImage
                val uri = Uri.parse(uriString)
//                cartImage.setImageURI(uri)
                Glide.with(context).load(uri).into(cartImage)
                cartFoodName.text = menuItem.foodName
                cartItemPrice.text = menuItem.foodPrice
                quantityTextView.text = quantity.toString()
                minusButton.setOnClickListener {
                    decreaseQuantity(position)
                }
                plusButton.setOnClickListener {
                    increaseQuantity(position)
                }

                deleteBtn.setOnClickListener {
                    val itemPosition = adapterPosition
                    if(itemPosition != RecyclerView.NO_POSITION){
                        deleteItem(position)
                    }
                }


            }
        }
        private fun decreaseQuantity(position:Int){
            if(itemQuantities[position]>1){
                itemQuantities[position]--
                binding.quantityTextView.text = itemQuantities[position].toString()

            }
        }
        private fun increaseQuantity(position:Int){
            if(itemQuantities[position]<10){
                itemQuantities[position]++
                binding.quantityTextView.text = itemQuantities[position].toString()

            }
        }
        private fun deleteItem(position:Int){
            menuList.removeAt(position)
            menuList.removeAt(position)
            menuList.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, menuList.size)
        }

    }
}

