package com.dsw.todoapp.ui.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.dsw.todoapp.R
import com.dsw.todoapp.databinding.ActivityRegisterBinding
import es.dmoral.toasty.Toasty

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        setupListener()

        binding.registerBtn.setOnClickListener {
            register()
        }




    }

    private fun setupListener() {
        binding.usernameInput.doAfterTextChanged {
            if (!it.isNullOrEmpty() && binding.usernameLayout.error != null) {
                binding.usernameLayout.error = null
            }
        }

        binding.passwordInput.doAfterTextChanged {
            if (!it.isNullOrEmpty() && binding.passwordLayout.error != null){
                binding.passwordLayout.error = null
            }
        }

        binding.passwordAgainInput.doAfterTextChanged {
            if (!it.isNullOrEmpty() && binding.passwordAgainLayout.error != null){
                binding.passwordAgainLayout.error = null
            }
        }
    }

    private fun register() {
        //1、获取输入框的值
        val username = binding.usernameInput.text.toString()
        val password = binding.passwordInput.text.toString()
        val confirmPassword = binding.passwordAgainInput.text.toString()
        // 校验
        when {
            username.isEmpty() -> {
                binding.usernameLayout.error = "用户名不能为空"
            }
            password.isEmpty() -> {
                binding.passwordLayout.error = "密码不能为空"
            }
            confirmPassword.isEmpty() -> {
                binding.passwordAgainLayout.error = "请再次输入密码"
            }
            password != confirmPassword -> {
                binding.passwordAgainLayout.error = "两次输入的密码不一致"
            }
            // 密码必须在6-12位之间
            password.length !in 6..12 -> {
                binding.passwordLayout.error = "密码必须在6-12位之间"
                binding.passwordAgainLayout.error = "密码必须在6-12位之间"
            }

            else -> {
                //注册成功
                Toasty.success(this, "注册成功", Toasty.LENGTH_SHORT).show()
            }
        }
    }
}