package com.example.coffeeshop2.Activity

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.coffeeshop2.Adapter.PopularAdapter
import com.example.coffeeshop2.Domain.ItemsModel
import com.example.coffeeshop2.databinding.ActivityFavoritesBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FavoritesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFavoritesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initList()
        binding.backBtn.setOnClickListener { finish() }
    }

    private fun initList() {
        val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val gson = Gson()
        val json = prefs.getString("FavoriteList", null)
        val type = object : TypeToken<ArrayList<ItemsModel>>() {}.type
        val favList: ArrayList<ItemsModel> = if (json != null) gson.fromJson(json, type) else ArrayList()

        if (favList.isEmpty()) {
            binding.emptyTxt.visibility = View.VISIBLE
            binding.favView.visibility = View.GONE
        } else {
            binding.emptyTxt.visibility = View.GONE
            binding.favView.visibility = View.VISIBLE
            
            binding.favView.layoutManager = GridLayoutManager(this, 2)
            binding.favView.adapter = PopularAdapter(favList.toMutableList())
        }
    }
}
