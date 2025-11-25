package com.dsw.todoapp.demo.intentdemo

import android.app.ComponentCaller
import android.content.Intent
import android.os.Bundle
import android.os.Parcelable
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dsw.todoapp.R
import com.dsw.todoapp.databinding.ActivityFirstBinding
import es.dmoral.toasty.Toasty
import kotlinx.parcelize.Parcelize
import java.io.Serializable

class FirstActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFirstBinding
    // 1.定义launcher
    private val launcher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (RESULT_OK == result.resultCode) {
            //4.接收数据
            val name = result.data?.getStringExtra("name")
            Toasty.success(this, "name=${name}", Toasty.LENGTH_SHORT).show()
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFirstBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun jump1(view: View) {
        val intent = Intent(this, SecondActivity::class.java)
        startActivity(intent)
    }

    fun jump2(view: View) {
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("name","hcf")
        intent.putExtra("age",18)
        intent.putExtra("is_student", true)
        startActivity(intent)
    }

    fun jump3(view: View) {
        val person = Person("hcf", 18)
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("person", person)
        startActivity(intent)
    }

    fun jump4(view: View) {
        val intent = Intent(this, SecondActivity::class.java)
        val person2 = Person2("hcf2", 99)
        intent.putExtra("person2", person2)
        startActivity(intent)
    }

    fun jump5(view: View) {
        val intent = Intent(this, SecondActivity::class.java)
        startActivityForResult(intent, 100)
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?,
        caller: ComponentCaller
    ) {
        super.onActivityResult(requestCode, resultCode, data, caller)
        Log.d("FirstActivity", "onActivityResult: ")
        if (requestCode == 100 && resultCode == RESULT_OK) {
            val name = data?.getStringExtra("name")
            Toasty.success(this, "name=${name}", Toasty.LENGTH_SHORT).show()
        }
    }

    // 2.使用launcher启动页面
    fun jump6(view: View) {
        val intent = Intent(this, SecondActivity::class.java)
        launcher.launch(intent)
    }
}
data class Person(val name: String, val age: Int) : Serializable


@Parcelize
data class Person2(val name: String, val age: Int): Parcelable