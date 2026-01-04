package com.example.coffeeshop2.Activity

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.widget.EditText
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.coffeeshop2.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            // Update UI
            Glide.with(this).load(it).into(binding.profileImg)
            
            // Save URI to SharedPreferences
            val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            prefs.edit().putString("profileImageUri", it.toString()).apply()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
        
        // Load saved name
        binding.userNameTxt.text = prefs.getString("userName", "Tina Anderson")
        
        // Load saved profile image
        val savedUri = prefs.getString("profileImageUri", null)
        if (savedUri != null) {
            Glide.with(this).load(Uri.parse(savedUri)).into(binding.profileImg)
        }

        binding.backBtn.setOnClickListener { finish() }

        binding.editProfileBtn.setOnClickListener {
            showEditNameDialog()
        }

        binding.profileImg.setOnClickListener {
            pickImage.launch("image/*")
        }
    }

    private fun showEditNameDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Change Name")

        val input = EditText(this)
        input.setText(binding.userNameTxt.text)
        builder.setView(input)

        builder.setPositiveButton("Save") { _, _ ->
            val newName = input.text.toString()
            binding.userNameTxt.text = newName
            
            val prefs = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            prefs.edit().putString("userName", newName).apply()
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.cancel() }

        builder.show()
    }
}
