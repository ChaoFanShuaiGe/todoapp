package com.dsw.todoapp.ui.activity

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.os.CountDownTimer
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.BounceInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dsw.todoapp.R
import com.dsw.todoapp.databinding.ActivitySplashBinding
import es.dmoral.toasty.Toasty

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    private lateinit var countDownTimer: CountDownTimer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        val customFont = Typeface.createFromAsset(assets, "fonts/a1.ttf")
//        binding.titleTv.typeface = customFont


        val customFont = ResourcesCompat.getFont(this, R.font.a1)
        binding.titleTv.typeface = customFont





        startAnimation()

        countDown()
    }

    private fun countDown() {
        countDownTimer = object : CountDownTimer(5000, 1000){
            override fun onTick(millisUntilFinished: Long) {
                binding.timeTv.text = ((millisUntilFinished / 1000) + 1).toString()

                // 实现一个缩放动画，先150ms放大1.5倍，再150ms缩小回正常大小
                binding.timeTv.animate()
                    .scaleX(1.5f)
                    .scaleY(1.5f)
                    .setDuration(150)
                    .setInterpolator(OvershootInterpolator())
                    .withEndAction {
                        binding.timeTv.animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(150)
                            .setInterpolator(OvershootInterpolator())
                            .start()
                    }
                    .start()

            }

            override fun onFinish() {
                Toasty.success(this@SplashActivity, "倒计时结束", Toast.LENGTH_SHORT).show()
                val intent = Intent(this@SplashActivity, RegisterActivity::class.java)
                startActivity(intent)
            }

        }.start()
    }

    private fun startAnimation() {
        binding.titleTv.apply {
            alpha = 0f
            translationY = 500f
            scaleX = 0.8f
            scaleY = 0.8f
            rotation = 90f
            animate()
                .alpha(1f)
                .translationY(0f)
                .rotation(0f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1000)
                .setInterpolator(AccelerateDecelerateInterpolator())
                .withEndAction {
                    animate()
                        .scaleX(1.15f)
                        .scaleY(1.15f)
                        .setDuration(800)
                        .setInterpolator(BounceInterpolator())
                        .start()
                }
                .start()
        }
    }
}