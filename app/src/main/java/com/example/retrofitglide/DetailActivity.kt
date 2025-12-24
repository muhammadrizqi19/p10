package com.example.retrofitglide

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.retrofitglide.R

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("EXTRA_NAME")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val avatar = intent.getStringExtra("EXTRA_AVATAR")

        val tvName: TextView = findViewById(R.id.tvNameDetail)
        val tvEmail: TextView = findViewById(R.id.tvEmailDetail)
        val imgAvatar: ImageView = findViewById(R.id.imgAvatarDetail)

        tvName.text = name
        tvEmail.text = email

        Glide.with(this)
            .load(avatar)
            .into(imgAvatar)
    }
}