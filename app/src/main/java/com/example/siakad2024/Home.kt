package com.example.siakad2024

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val jad = findViewById<TextView>(R.id.jadwal)
        jad.setOnClickListener {
            val intent = Intent(this, jadwal::class.java)
            startActivity(intent)
        }

        val toprof = findViewById<TextView>(R.id.profile)
        toprof.setOnClickListener {
            val intent = Intent(this, profile::class.java)
            startActivity(intent)
        }

        val sharedPreferences = getSharedPreferences("user_preference", MODE_PRIVATE)

        val tvnim = findViewById<TextView>(R.id.nim)
        val tvnama = findViewById<TextView>(R.id.nama)
        val tvkode = findViewById<TextView>(R.id.kode)
        val status = findViewById<TextView>(R.id.status)

        tvnim.text = sharedPreferences.getString("nim", "unkown")
        tvnama.text = sharedPreferences.getString("nama","unkown")
        tvkode.text = sharedPreferences.getString("kode_prodgi", "unkown")
        status.text = sharedPreferences.getString("status_akd", "unkown")
    }
}