package com.dsw.todoapp.demo.component

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dsw.todoapp.R

class ButtonDemoActivity : AppCompatActivity(), View.OnClickListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_button_demo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn2 = findViewById<TextView>(R.id.btn2)
        btn2.setOnClickListener {
            Toast.makeText(this, "click2", Toast.LENGTH_SHORT).show()
        }


        val btn3 = findViewById<TextView>(R.id.btn3)
        val btn4 = findViewById<TextView>(R.id.btn4)
        btn3.setOnClickListener(this)
        btn4.setOnClickListener(this)
    }

    fun click1(view: View) {
        Toast.makeText(this, "click1", Toast.LENGTH_SHORT).show()
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btn3 -> {
                Toast.makeText(this, "click3", Toast.LENGTH_SHORT).show()
            }
            R.id.btn4 -> {
                Toast.makeText(this, "click4", Toast.LENGTH_SHORT).show()
            }
        }

    }
}