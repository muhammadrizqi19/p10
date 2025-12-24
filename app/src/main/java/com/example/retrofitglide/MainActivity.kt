package com.example.retrofitglide

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitglide.api.ApiConfig
import com.example.retrofitglide.user.UserAdapter
import com.example.retrofitglide.user.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvUsers: RecyclerView = findViewById(R.id.rvUsers)
        val progressBar: ProgressBar = findViewById(R.id.progressBar)

        // Setup RecyclerView
        adapter = UserAdapter(arrayListOf())
        rvUsers.layoutManager = LinearLayoutManager(this)
        rvUsers.adapter = adapter

        // 1. Tampilkan Loading saat aplikasi baru dibuka
        progressBar.visibility = View.VISIBLE

        // 2. Ambil data menggunakan Retrofit
        ApiConfig.getApiService().getListUsers().enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                // Sembunyikan Loading saat data berhasil didapat
                progressBar.visibility = View.GONE

                if (response.isSuccessful) {
                    val users = response.body()?.data
                    if (users != null) {
                        adapter.setData(users) // Mengisi data ke adapter
                    }
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                // Sembunyikan Loading saat gagal
                progressBar.visibility = View.GONE
                Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}