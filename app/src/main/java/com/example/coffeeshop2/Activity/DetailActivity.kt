package com.example.coffeeshop2.Activity

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.example.coffeeshop2.Domain.ItemsModel
import com.example.coffeeshop2.Helper.ManagmentCart
import com.example.coffeeshop2.R
import com.example.coffeeshop2.databinding.ActivityDetailBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var item: ItemsModel
    private var numberOrder = 1
    private lateinit var managmentCart: ManagmentCart
    private var basePrice: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)

        getBundle()
        initSizeSelection()
        initQuantitySelector()
        initFavorite()
        initExtras()
    }

    private fun getBundle() {
        item = intent.getSerializableExtra("object") as ItemsModel
        basePrice = item.price

        binding.titleTxt.text = item.title
        binding.descriptionTxt.text = item.description
        binding.ratingTxt.text = item.rating.toString()

        Glide.with(this)
            .load(item.picUrl[0])
            .into(binding.itemPic)

        binding.addToCartBtn.setOnClickListener {
            // Update item with current selection before inserting
            item.numberInCart = numberOrder
            item.price = calculateTotalPrice() / numberOrder // Store unit price with size/extras

            val extras = mutableListOf<String>()
            if (binding.extraSweetener.isChecked) extras.add("Sweetener")
            if (binding.extraMilk.isChecked) extras.add("Oat Milk")
            item.selectedExtra = extras.joinToString(", ")
            
            managmentCart.insertItem(item)
        }

        binding.backBtn.setOnClickListener { finish() }
        
        refreshPriceDisplay()
    }

    private fun initSizeSelection() {
        binding.sizeS.setOnClickListener {
            item.selectedSize = "Small"
            updateSizeUI()
            refreshPriceDisplay()
        }
        binding.sizeM.setOnClickListener {
            item.selectedSize = "Medium"
            updateSizeUI()
            refreshPriceDisplay()
        }
        binding.sizeL.setOnClickListener {
            item.selectedSize = "Large"
            updateSizeUI()
            refreshPriceDisplay()
        }
        updateSizeUI() // Initial UI state
    }

    private fun updateSizeUI() {
        val size = item.selectedSize
        binding.sizeS.setBackgroundResource(if (size == "Small") R.drawable.brown_full_corner_bg else R.drawable.white_full_corner_bg)
        binding.sizeS.setTextColor(if (size == "Small") ContextCompat.getColor(this, R.color.white) else ContextCompat.getColor(this, R.color.darkBrown))

        binding.sizeM.setBackgroundResource(if (size == "Medium") R.drawable.brown_full_corner_bg else R.drawable.white_full_corner_bg)
        binding.sizeM.setTextColor(if (size == "Medium") ContextCompat.getColor(this, R.color.white) else ContextCompat.getColor(this, R.color.darkBrown))

        binding.sizeL.setBackgroundResource(if (size == "Large") R.drawable.brown_full_corner_bg else R.drawable.white_full_corner_bg)
        binding.sizeL.setTextColor(if (size == "Large") ContextCompat.getColor(this, R.color.white) else ContextCompat.getColor(this, R.color.darkBrown))
    }

    private fun initQuantitySelector() {
        binding.plusBtn.setOnClickListener {
            numberOrder++
            binding.qtyTxt.text = numberOrder.toString()
            refreshPriceDisplay()
        }
        binding.minusBtn.setOnClickListener {
            if (numberOrder > 1) {
                numberOrder--
                binding.qtyTxt.text = numberOrder.toString()
                refreshPriceDisplay()
            }
        }
    }

    private fun initExtras() {
        binding.extraSweetener.setOnCheckedChangeListener { _, _ -> refreshPriceDisplay() }
        binding.extraMilk.setOnCheckedChangeListener { _, _ -> refreshPriceDisplay() }
    }

    private fun calculateTotalPrice(): Double {
        var totalPrice = basePrice
        
        // Size adjustments
        when (item.selectedSize) {
            "Small" -> totalPrice -= 0.5
            "Large" -> totalPrice += 1.0
        }

        // Extras adjustments
        if (binding.extraMilk.isChecked) {
            totalPrice += 0.7
        }
        // Sweetener is free, so no logic needed here

        return Math.round(totalPrice * numberOrder * 100) / 100.0
    }

    private fun refreshPriceDisplay() {
        binding.priceTxt.text = "$" + calculateTotalPrice()
    }

    private fun initFavorite() {
        val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        val gson = Gson()
        val json = prefs.getString("FavoriteList", null)
        val type = object : TypeToken<ArrayList<ItemsModel>>() {}.type
        val favList: ArrayList<ItemsModel> = if (json != null) gson.fromJson(json, type) else ArrayList()
        
        item.isFavorite = favList.any { it.title == item.title }
        updateFavoriteIcon()

        binding.favBtn.setOnClickListener {
            item.isFavorite = !item.isFavorite
            updateFavoriteIcon()
            
            if (item.isFavorite) {
                favList.add(item)
            } else {
                favList.removeAll { it.title == item.title }
            }
            
            prefs.edit().putString("FavoriteList", gson.toJson(favList)).apply()
        }
    }

    private fun updateFavoriteIcon() {
        if (item.isFavorite) {
            binding.favBtn.setColorFilter(ContextCompat.getColor(this, R.color.orange))
        } else {
            binding.favBtn.setColorFilter(ContextCompat.getColor(this, R.color.darkBrown))
        }
    }
}
