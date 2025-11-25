package com.dsw.todoapp.demo.component

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dsw.todoapp.R
import com.dsw.todoapp.databinding.ActivityToastDemoBinding
import es.dmoral.toasty.Toasty

class ToastDemoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityToastDemoBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityToastDemoBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.normalToastBtn.setOnClickListener {
            Toast.makeText(this, "Normal Text", Toast.LENGTH_SHORT).show()
        }

        binding.toastyBtn.setOnClickListener {
            Toasty.success(this,"登录成功").show()
        }

        binding.toastyBtn2.setOnClickListener {
            Toasty.error(this,"登录失败").show()
        }

        binding.toastyBtn3.setOnClickListener {
            Toasty.info(this,"info提示").show()
        }

        binding.toastyBtn4.setOnClickListener {
            Toasty.warning(this,"警告").show()
        }

        binding.toastyBtn5.setOnClickListener {
            Toasty.normal(this,"普通").show()
        }
    }
}