package com.example.a1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.a1.databinding.ActivitySuccessBinding

class SuccessActivity : AppCompatActivity() {

    lateinit var binding : ActivitySuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {

            btnBackHome.setOnClickListener {

                val intent = Intent(this@SuccessActivity, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}
