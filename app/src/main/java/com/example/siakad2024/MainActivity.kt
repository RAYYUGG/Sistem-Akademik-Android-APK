package com.example.siakad2024

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Handler(Looper.getMainLooper()).postDelayed({
            gotomain()
        }, 3000L)
    }

    private fun gotomain() {
        Intent(this, Login::class.java).also {
            startActivity(it)
            finish()
        }
    }
}


