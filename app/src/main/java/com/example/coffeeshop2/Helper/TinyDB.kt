package com.example.coffeeshop2.Helper

import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import android.text.TextUtils
import com.example.coffeeshop2.Domain.ItemsModel
import com.example.coffeeshop2.Domain.OrderModel
import com.google.gson.Gson
import java.util.*

class TinyDB(val context: Context) {
    private val preferences: SharedPreferences = PreferenceManager.getDefaultSharedPreferences(context)

    fun getListObject(key: String): ArrayList<ItemsModel> {
        val gson = Gson()
        val objArray = getListString(key)
        val playerList = ArrayList<ItemsModel>()
        for (j in objArray) {
            val player = gson.fromJson(j, ItemsModel::class.java)
            playerList.add(player)
        }
        return playerList
    }

    fun getListOrder(key: String): ArrayList<OrderModel> {
        val gson = Gson()
        val objArray = getListString(key)
        val list = ArrayList<OrderModel>()
        for (j in objArray) {
            val order = gson.fromJson(j, OrderModel::class.java)
            list.add(order)
        }
        return list
    }

    private fun getListString(key: String): ArrayList<String> {
        return ArrayList(Arrays.asList(*TextUtils.split(preferences.getString(key, ""), "‚‗‚")))
    }

    fun putListObject(key: String, playerList: ArrayList<ItemsModel>) {
        val gson = Gson()
        val objArray = ArrayList<String>()
        for (player in playerList) {
            objArray.add(gson.toJson(player))
        }
        putListString(key, objArray)
    }

    fun putListOrder(key: String, orderList: ArrayList<OrderModel>) {
        val gson = Gson()
        val objArray = ArrayList<String>()
        for (order in orderList) {
            objArray.add(gson.toJson(order))
        }
        putListString(key, objArray)
    }

    private fun putListString(key: String, stringList: ArrayList<String>) {
        val myStringList = stringList.toTypedArray()
        preferences.edit().putString(key, TextUtils.join("‚‗‚", myStringList)).apply()
    }
}
