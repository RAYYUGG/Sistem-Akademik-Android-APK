package com.example.siakad2024

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnlog = findViewById<Button>(R.id.login)
        btnlog.setOnClickListener {
            val nimtext = findViewById<TextView>(R.id.et_nim)
            val pass = findViewById<TextView>(R.id.et_pass)

            val nim = nimtext.text.toString();
            val password = pass.text.toString();

            if(nimtext.text.isNullOrEmpty() ||pass.text.isNullOrEmpty()) {
                Toast.makeText(this, "All input must be fill", Toast.LENGTH_SHORT).show()
            } else {
                val loginRequest = LoginRequest(nim, password)

                val call = RetrofitClient.instance.login(loginRequest)
                call.enqueue(object : Callback<LoginResponse>{
                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>,
                    ) {
                        Log.d("API_RESPONSE", "Code: ${response.code()}, Body: ${response.errorBody()?.string()}")

                        if(response.isSuccessful) {
                            val loginResponse = response.body()
                            if (loginResponse != null) {
                                val mahasiswa = loginResponse.mahasiswa
                                Toast.makeText(this@Login, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                                val sharedPreferences = getSharedPreferences("user_preference", MODE_PRIVATE)
                                val editor = sharedPreferences.edit()
                                editor.putString("nim", mahasiswa.nim)
                                editor.putString("nama", mahasiswa.nama)
                                editor.putString("kode_prodgi", mahasiswa.kode_prodgi)
                                editor.putString("status_akd", mahasiswa.status_akd)
                                editor.putString("status_reg", mahasiswa.status_reg)
                                editor.apply()

                                val intent = Intent(this@Login, Home::class.java)
                                startActivity(intent)
                                finish()
                            }
                        } else {
                            Toast.makeText(this@Login, "Login Failed: ${response.message()}", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                        Toast.makeText(applicationContext, "Network Error: ${t.message}", Toast.LENGTH_SHORT).show()
                    }

                })

            }

        }
    }
}