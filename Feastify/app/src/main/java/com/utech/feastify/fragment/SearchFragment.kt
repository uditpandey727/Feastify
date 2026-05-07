package com.utech.feastify.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.utech.feastify.R
import com.utech.feastify.adapter.MenuAdapter
import com.utech.feastify.databinding.FragmentSearchBinding
import com.utech.feastify.model.MenuItems

class SearchFragment : Fragment() {

    private lateinit var binding: FragmentSearchBinding
    private lateinit var adapter: MenuAdapter

    // Full, unfiltered menu
    private val originalMenuItems = listOf(
        MenuItems("Burger", "$6","", R.drawable.menu_photo1.toString(), ""),
        MenuItems("Momos", "$7","", R.drawable.menu_photo2.toString(), ""),
        MenuItems("Canon", "$9","", R.drawable.menu_photo3.toString(), "")
    )

    // Mutable list used by adapter
    private val displayedMenuItems = mutableListOf<MenuItems>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSearchBinding.inflate(inflater, container, false)

        // Initialize adapter with full menu
        displayedMenuItems.addAll(originalMenuItems)
        adapter = MenuAdapter(displayedMenuItems, requireContext())

        binding.menuRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.menuRecyclerView.adapter = adapter

        setupSearchView()

        return binding.root
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String): Boolean {
                filterMenu(query)
                return true
            }

            override fun onQueryTextChange(newText: String): Boolean {
                filterMenu(newText)
                return true
            }
        })
    }

    private fun filterMenu(query: String) {
        val filteredList = if (query.isBlank()) {
            originalMenuItems
        } else {
            originalMenuItems.filter { it.foodName?.contains(query, ignoreCase = true) == true }
        }

        displayedMenuItems.clear()
        displayedMenuItems.addAll(filteredList)
        adapter.notifyDataSetChanged()
    }
}
