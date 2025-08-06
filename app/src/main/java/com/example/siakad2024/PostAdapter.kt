package com.example.siakad2024

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class JadwalAdapter(private val list: List<JadwalResponse>): RecyclerView.Adapter<JadwalAdapter.JadwalViewHolder>() {
    inner class JadwalViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        fun bind(jadwalResponse: JadwalResponse) {
            with(itemView) {
                val textmk = findViewById<TextView>(R.id.kodemk)
                val textmatkul = findViewById<TextView>(R.id.matkuljad)
                val textkelp = findViewById<TextView>(R.id.klpjad)
                val textjad1 = findViewById<TextView>(R.id.jad1)
                val textjad2 = findViewById<TextView>(R.id.jad2)

                val btnpost = findViewById<Button>(R.id.btnaddkr)
                btnpost.setOnClickListener {
                    GlobalScope.launch(Dispatchers.IO) {
                        val save = JSONObject();
                        val connector =
                            URL("http://10.0.2.2:5036/api/krs").openConnection() as HttpURLConnection
                        save.put("nim", "1")
                        save.put("kode_mk", textmk.text)
                        save.put("kelp", textkelp.text)
                        save.put("status", "A")

                        connector.requestMethod = "POST"
                        connector.setRequestProperty("content-type", "application/json")
                       connector.outputStream.write(save.toString().toByteArray())

                        val respon = connector.responseCode
                        GlobalScope.launch(Dispatchers.Main) {
                            if (respon in 200..299) {
                                Toast.makeText(itemView.context, "Request Successful", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Failed: $respon", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
                textmk.text = jadwalResponse.kode_mk.toString()
                textkelp.text = jadwalResponse.kelp.toString()
                textjad1.text = "${jadwalResponse.hari1}" +
                        "${jadwalResponse.jam1}" +
                        "${jadwalResponse.ruang1}"

                textjad2.text = "${jadwalResponse.hari2}" +
                        "${jadwalResponse.jam2}" +
                        "${jadwalResponse.ruang2}"
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): JadwalAdapter.JadwalViewHolder {
       val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return JadwalViewHolder(view)
    }

    override fun onBindViewHolder(holder: JadwalAdapter.JadwalViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}