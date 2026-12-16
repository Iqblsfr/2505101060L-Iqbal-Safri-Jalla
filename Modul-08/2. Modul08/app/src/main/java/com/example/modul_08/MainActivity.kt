package com.example.modul_08

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.modul_08.model.ApiResponse
import com.example.modul_08.model.Student
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var apiService: ApiService

    private val BASE_URL = "http://192.168.1.11:3000/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etAge = findViewById<EditText>(R.id.etAge)
        val btnSendData = findViewById<Button>(R.id.btnSendData)
        val btnFetchData = findViewById<Button>(R.id.btnFetchData)
        val tvResponse = findViewById<TextView>(R.id.tvResponse)

        // Setup Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        apiService = retrofit.create(ApiService::class.java)

        // POST - Kirim data
        btnSendData.setOnClickListener {
            val name = etName.text.toString().trim()
            val age = etAge.text.toString().trim()

            if (name.isEmpty() || age.isEmpty()) {
                Toast.makeText(this, "Nama dan usia wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val student = Student(name = name, age = age.toInt())

            apiService.sendData(student).enqueue(object : Callback<ApiResponse> {
                override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                    if (response.isSuccessful) {
                        val msg = response.body()?.message ?: "Success"
                        tvResponse.text = "✅ $msg"
                        etName.text.clear()
                        etAge.text.clear()
                        Toast.makeText(this@MainActivity, "Data terkirim", Toast.LENGTH_SHORT).show()
                    } else {
                        tvResponse.text = "❌ Error: ${response.code()}"
                    }
                }

                override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                    tvResponse.text = "❌ Gagal: ${t.message}\n\nPastikan server Node.js berjalan!"
                    Toast.makeText(this@MainActivity, "Gagal: ${t.message}", Toast.LENGTH_LONG).show()
                }
            })
        }

        // GET - Ambil data
        btnFetchData.setOnClickListener {
            apiService.getData().enqueue(object : Callback<ApiResponse> {
                override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                    if (response.isSuccessful) {
                        val body = response.body()
                        val message = body?.message ?: ""
                        val dataList = body?.data ?: emptyList()

                        if (dataList.isEmpty()) {
                            tvResponse.text = "📭 Data kosong"
                        } else {
                            var text = "📋 $message\n\n"
                            for (s in dataList) {
                                text += "• ID: ${s.id}, Nama: ${s.name}, Usia: ${s.age}\n"
                            }
                            tvResponse.text = text
                        }
                    } else {
                        tvResponse.text = "❌ Error: ${response.code()}"
                    }
                }

                override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                    tvResponse.text = "❌ Gagal: ${t.message}"
                }
            })
        }
    }
}