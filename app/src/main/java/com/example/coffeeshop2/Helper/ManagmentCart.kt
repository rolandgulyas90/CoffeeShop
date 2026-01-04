package com.example.coffeeshop2.Helper

import android.content.Context
import android.widget.Toast
import com.example.coffeeshop2.Domain.ItemsModel
import com.example.coffeeshop2.Domain.OrderModel
import java.text.SimpleDateFormat
import java.util.*
import kotlin.collections.ArrayList

class ManagmentCart(val context: Context) {
    private val tinyDB = TinyDB(context)

    fun insertItem(item: ItemsModel) {
        val listItems = getListCart()
        var existAlready = false
        var n = 0
        for (i in 0 until listItems.size) {
            if (listItems[i].title == item.title) {
                existAlready = true
                n = i
                break
            }
        }
        if (existAlready) {
            listItems[n].numberInCart = item.numberInCart
        } else {
            listItems.add(item)
        }
        tinyDB.putListObject("CartList", listItems)
        Toast.makeText(context, "Added to your Cart", Toast.LENGTH_SHORT).show()
    }

    fun getListCart(): ArrayList<ItemsModel> {
        return tinyDB.getListObject("CartList")
    }

    fun getListHistory(): ArrayList<OrderModel> {
        return tinyDB.getListOrder("HistoryList")
    }

    fun checkOut() {
        val cartList = getListCart()
        if (cartList.isEmpty()) {
            Toast.makeText(context, "Cart is empty", Toast.LENGTH_SHORT).show()
            return
        }

        val historyList = getListHistory()
        
        // Create a new Order
        val sdf = SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault())
        val currentDate = sdf.format(Date())
        
        val newOrder = OrderModel(
            orderId = UUID.randomUUID().toString(),
            orderDate = currentDate,
            items = ArrayList(cartList),
            totalPrice = getTotalFee()
        )
        
        historyList.add(0, newOrder) // Add new order to top
        
        tinyDB.putListOrder("HistoryList", historyList)
        tinyDB.putListObject("CartList", ArrayList<ItemsModel>())
        Toast.makeText(context, "Order placed successfully!", Toast.LENGTH_SHORT).show()
    }

    fun minusItem(listItems: ArrayList<ItemsModel>, position: Int, listener: ChangeNumberItemsListener) {
        if (listItems[position].numberInCart == 1) {
            listItems.removeAt(position)
        } else {
            listItems[position].numberInCart -= 1
        }
        tinyDB.putListObject("CartList", listItems)
        listener.onChanged()
    }

    fun plusItem(listItems: ArrayList<ItemsModel>, position: Int, listener: ChangeNumberItemsListener) {
        listItems[position].numberInCart += 1
        tinyDB.putListObject("CartList", listItems)
        listener.onChanged()
    }

    fun getTotalFee(): Double {
        val listItems = getListCart()
        var fee = 0.0
        for (i in 0 until listItems.size) {
            fee += (listItems[i].price * listItems[i].numberInCart)
        }
        return Math.round(fee * 100) / 100.0
    }

    interface ChangeNumberItemsListener {
        fun onChanged()
    }
}
