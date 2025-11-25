package com.dsw.todoapp.demo.intentdemo

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dsw.todoapp.R
import com.dsw.todoapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       /* val name = intent.getStringExtra("name") ?: ""
        val age = intent.getIntExtra("age", 0)
        val isStudent = intent.getBooleanExtra("is_student", false)*/

//        val person = intent.getSerializableExtra("person") as Person
        val person = IntentCompat.getParcelableExtra(intent, "person2", Person2::class.java)

        binding.contentTv.text = "Name: ${person?.name}, Age: ${person?.age}"
    }

    // 3.回传数据
    fun returnData(view: View) {
        val intent = Intent()   // 不用指定跳转的Activity，因为结束自动返回上一个Activity
        intent.putExtra("name", "张三")
        setResult(RESULT_OK,  intent)   // 这里是返回码，不是请求码

        finish()
    }
}