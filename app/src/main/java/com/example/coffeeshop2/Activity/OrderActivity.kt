package com.example.coffeeshop2.Activity

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coffeeshop2.Adapter.OrderAdapter
import com.example.coffeeshop2.Helper.ManagmentCart
import com.example.coffeeshop2.databinding.ActivityOrderBinding

class OrderActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderBinding
    private lateinit var managmentCart: ManagmentCart

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)

        initOrderList()
        binding.backBtn.setOnClickListener { finish() }
    }

    private fun initOrderList() {
        val history = managmentCart.getListHistory()
        if (history.isEmpty()) {
            binding.emptyTxt.visibility = View.VISIBLE
            binding.orderView.visibility = View.GONE
        } else {
            binding.emptyTxt.visibility = View.GONE
            binding.orderView.visibility = View.VISIBLE
        }

        binding.orderView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.orderView.adapter = OrderAdapter(history)
    }
}
