package com.example.coffeeshop2.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.coffeeshop2.Domain.ItemsModel
import com.example.coffeeshop2.databinding.ViewholderOrderItemBinding

class OrderDetailAdapter(private val items: ArrayList<ItemsModel>) :
    RecyclerView.Adapter<OrderDetailAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ViewholderOrderItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ViewholderOrderItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.binding.titleTxt.text = item.title
        holder.binding.feeEachItem.text = "$" + item.price
        val totalItemPrice = Math.round(item.numberInCart * item.price * 100) / 100.0
        holder.binding.totalEachItem.text = "$" + totalItemPrice
        holder.binding.numberItemTxt.text = "Qty: ${item.numberInCart}"

        val requestOptions = RequestOptions().transform(CenterCrop(), RoundedCorners(30))
        Glide.with(holder.itemView.context)
            .load(item.picUrl[0])
            .apply(requestOptions)
            .into(holder.binding.pic)
    }

    override fun getItemCount(): Int = items.size
}
