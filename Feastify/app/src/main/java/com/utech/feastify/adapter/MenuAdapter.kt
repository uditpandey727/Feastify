package com.utech.feastify.adapter

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.utech.feastify.DetailsActivity
import com.utech.feastify.databinding.MenuItemBinding
import com.utech.feastify.model.MenuItems

class MenuAdapter(private val menuItems: MutableList<MenuItems>, private val requireContext: Context) :RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = MenuItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return MenuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = menuItems.size

    inner class MenuViewHolder(private val binding: MenuItemBinding) :RecyclerView.ViewHolder(binding.root){
        init{
            binding.root.setOnClickListener {
                val position = adapterPosition
                if(position != RecyclerView.NO_POSITION){
                    openDetailActivity(position)
                }
            }
        }

        private fun openDetailActivity(position: Int) {
            val menuItem = menuItems[position]
            val intent = Intent(requireContext,DetailsActivity::class.java)
            intent.putExtra("MenuItemName",menuItem.foodName)
            intent.putExtra("MenuItemDescription",menuItem.foodDescription)
            intent.putExtra("MenuItemImage",menuItem.foodImage)
            intent.putExtra("MenuItemPrice",menuItem.foodPrice)
            intent.putExtra("MenuItemIngredients",menuItem.foodIngredients)
            requireContext.startActivity(intent)

        }

        fun bind(position: Int) {
            binding.apply {
                menuFoodName.text= menuItems[position].foodName
                menuPrice.text = menuItems[position].foodPrice
                val uri = Uri.parse(menuItems[position].foodImage)
                menuImage.setImageURI(uri)
            }

        }
    }
}