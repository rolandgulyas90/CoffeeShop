package com.example.coffeeshop2.Activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coffeeshop2.Adapter.OrderDetailAdapter
import com.example.coffeeshop2.Domain.OrderModel
import com.example.coffeeshop2.databinding.ActivityOrderDetailBinding

class OrderDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderDetailBinding
    private lateinit var order: OrderModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        order = intent.getSerializableExtra("order") as OrderModel

        initList()
        binding.totalTxt.text = "$" + order.totalPrice
        binding.backBtn.setOnClickListener { finish() }
    }

    private fun initList() {
        binding.itemList.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.itemList.adapter = OrderDetailAdapter(order.items)
    }
}
