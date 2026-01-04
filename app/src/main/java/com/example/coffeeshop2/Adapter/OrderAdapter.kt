package com.example.coffeeshop2.Adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.coffeeshop2.Activity.OrderDetailActivity
import com.example.coffeeshop2.Domain.OrderModel
import com.example.coffeeshop2.databinding.ViewholderOrderBinding

class OrderAdapter(private val orders: ArrayList<OrderModel>) :
    RecyclerView.Adapter<OrderAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ViewholderOrderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ViewholderOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val order = orders[position]
        holder.binding.dateTxt.text = "Date: ${order.orderDate}"
        holder.binding.orderIdTxt.text = "Order ID: #${order.orderId.take(8)}"
        holder.binding.totalTxt.text = "$${order.totalPrice}"

        holder.binding.picListLayout.removeAllViews()
        for (item in order.items) {
            val imageView = ImageView(holder.itemView.context)
            val params = LinearLayout.LayoutParams(100, 100)
            params.setMargins(0, 0, 8, 0)
            imageView.layoutParams = params
            imageView.scaleType = ImageView.ScaleType.CENTER_CROP
            
            Glide.with(holder.itemView.context)
                .load(item.picUrl[0])
                .into(imageView)
            
            holder.binding.picListLayout.addView(imageView)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, OrderDetailActivity::class.java)
            intent.putExtra("order", order)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = orders.size
}
