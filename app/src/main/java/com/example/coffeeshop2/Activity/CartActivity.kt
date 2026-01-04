package com.example.coffeeshop2.Activity

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coffeeshop2.Adapter.CartAdapter
import com.example.coffeeshop2.Helper.ManagmentCart
import com.example.coffeeshop2.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCartBinding
    private lateinit var managmentCart: ManagmentCart

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)

        initCartList()
        calculateCart()
        setVariable()
    }

    private fun setVariable() {
        binding.backBtn.setOnClickListener { finish() }
        binding.appCompatButton.setOnClickListener {
            managmentCart.checkOut()
            finish()
        }
    }

    private fun initCartList() {
        if (managmentCart.getListCart().isEmpty()) {
            binding.emptyTxt.visibility = View.VISIBLE
            binding.cartView.visibility = View.GONE
        } else {
            binding.emptyTxt.visibility = View.GONE
            binding.cartView.visibility = View.VISIBLE
        }

        binding.cartView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.cartView.adapter =
            CartAdapter(managmentCart.getListCart(), this, object : ManagmentCart.ChangeNumberItemsListener {
                override fun onChanged() {
                    calculateCart()
                }
            })
    }

    private fun calculateCart() {
        val total = Math.round(managmentCart.getTotalFee() * 100) / 100.0
        binding.totalTxt.text = "$" + total
    }
}
