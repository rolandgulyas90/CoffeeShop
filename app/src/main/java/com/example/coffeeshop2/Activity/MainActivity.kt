package com.example.coffeeshop2.Activity

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.coffeeshop2.Adapter.CategoryAdapter
import com.example.coffeeshop2.Adapter.PopularAdapter
import com.example.coffeeshop2.Domain.ItemsModel
import com.example.coffeeshop2.ViewModel.MainViewModel
import com.example.coffeeshop2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private var allItemsList = mutableListOf<ItemsModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadUserData()
        initBanner()
        initCategory()
        initPopular()
        initSearch()
        bottomNavigation()
    }

    override fun onResume() {
        super.onResume()
        loadUserData()
    }

    private fun loadUserData() {
        val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        binding.textView2.text = prefs.getString("userName", "Tina Anderson")
        
        val savedUri = prefs.getString("profileImageUri", null)
        if (savedUri != null) {
            Glide.with(this).load(Uri.parse(savedUri)).into(binding.imageView2)
        }
    }

    private fun initSearch() {
        binding.editTextText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val searchText = s.toString().lowercase()
                if (searchText.isNotEmpty()) {
                    val filteredList = allItemsList.filter {
                        it.title.lowercase().contains(searchText)
                    }.toMutableList()
                    binding.recyclerViewPopular.adapter = PopularAdapter(filteredList)
                } else {
                    val popularList = allItemsList.filter { it.rating >= 4.5 }.toMutableList()
                    binding.recyclerViewPopular.adapter = PopularAdapter(popularList)
                }
            }
        })
    }

    private fun bottomNavigation() {
        binding.cartBtn.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        binding.profileBtn.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        binding.orderBtn.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
        }
    }

    private fun initPopular() {
        binding.progressBarPopular.visibility = View.VISIBLE
        viewModel.loadPopular().observe(this) { popularList ->
            allItemsList = popularList
            val filteredPopular = popularList.filter { it.rating >= 4.5 }.toMutableList()
            binding.recyclerViewPopular.layoutManager = GridLayoutManager(this, 2)
            binding.recyclerViewPopular.adapter = PopularAdapter(filteredPopular)
            binding.progressBarPopular.visibility = View.GONE
        }

        binding.textView4.setOnClickListener {
            binding.recyclerViewPopular.adapter = PopularAdapter(allItemsList)
        }
    }

    private fun initCategory() {
        binding.progressBarCategory.visibility = View.VISIBLE
        viewModel.loadCategory().observe(this) { categoryList ->
            binding.categoryView.layoutManager = LinearLayoutManager(
                this@MainActivity, LinearLayoutManager.HORIZONTAL, false
            )
            binding.categoryView.adapter = CategoryAdapter(categoryList)
            binding.progressBarCategory.visibility = View.GONE
        }
    }

    private fun initBanner() {
        binding.progressBarBanner.visibility = View.VISIBLE
        viewModel.loadBanner().observe(this) { bannerList ->
            if (bannerList.isNotEmpty()) {
                Glide.with(this@MainActivity)
                    .load(bannerList[0].url)
                    .into(binding.banner)
            }
            binding.progressBarBanner.visibility = View.GONE
        }
    }
}
