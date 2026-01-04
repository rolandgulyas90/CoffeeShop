package com.example.coffeeshop2.Domain

import java.io.Serializable

data class OrderModel(
    var orderId: String = "",
    var orderDate: String = "",
    var items: ArrayList<ItemsModel> = ArrayList(),
    var totalPrice: Double = 0.0,
    var status: String = "Pending"
) : Serializable
