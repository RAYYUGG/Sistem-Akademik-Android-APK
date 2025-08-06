package com.example.siakad2024

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.net.HttpURLConnection
import java.net.URL

class jadwal : AppCompatActivity() {
    private val list: ArrayList<JadwalResponse> = ArrayList()
    lateinit var recyclerView: RecyclerView
    lateinit var adapter: JadwalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_jadwal)

        recyclerView = findViewById(R.id.rv_post)
        adapter = JadwalAdapter(list)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val call = RetrofitClient.instance.getJadwal()
        call.enqueue(object : Callback<List<JadwalResponse>> {
            override fun onResponse(
                call: Call<List<JadwalResponse>>,
                response: Response<List<JadwalResponse>>,
            ) {
                if(response.isSuccessful) {
                    val respon = response.code().toString()
                    response.body()?.let {
                        list.clear()
                        list.addAll(it)
                        adapter.notifyDataSetChanged()
                    }
                } else {
                    Toast.makeText(this@jadwal, "Can't load", Toast.LENGTH_SHORT).show()
                }

            }

            override fun onFailure(call: Call<List<JadwalResponse>>, t: Throwable) {

                Toast.makeText(this@jadwal, "Can't get data", Toast.LENGTH_SHORT).show()
            }

        })
    }
}