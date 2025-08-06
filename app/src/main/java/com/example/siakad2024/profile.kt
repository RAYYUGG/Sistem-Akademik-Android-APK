package com.example.siakad2024

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val text = findViewById<TextView>(R.id.username)

        val sharedPreferences = getSharedPreferences("userpreference", MODE_PRIVATE)
        val username = sharedPreferences.getString("username", "Guest")

        text.text = "Selamat datang ${username.toString()}"

        val btnlog = findViewById<Button>(R.id.btn_logout)
        btnlog.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }
    }
}