package com.dsw.todoapp.demo.component

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.dsw.todoapp.R
import com.dsw.todoapp.databinding.ActivityImageViewDemoBinding

class ImageViewDemoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityImageViewDemoBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageViewDemoBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Glide
            .with(this)
            .setDefaultRequestOptions(RequestOptions().fitCenter())
            .load("http://172.19.1.231/media/disk/sd0/terminal/img/17930D67AF0043FB8B4EF0823F5DED6D.jpg?t=1762850994914")
            .into(binding.image3)

    }
}