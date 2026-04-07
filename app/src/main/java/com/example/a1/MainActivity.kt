package com.example.a1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.a1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {

            tvCarOneName.text = "BMW M3 (F80 generation)"
            tvCarOnePrice.text = getString(R.string.price_whole_format, 38000.0)

            tvCarTwoName.text = "Mercedes-Benz CLA-Class (Second Generation)"
            tvCarTwoPrice.text = getString(R.string.price_whole_format, 46400.0)

            tvCarThreeName.text = "Porsche 911 GT3 RS (991.1 Generation)"
            tvCarThreePrice.text = getString(R.string.price_whole_format, 189000.0)

            tvCarFourName.text = "Ferrari 488 Spider"
            tvCarFourPrice.text = getString(R.string.price_whole_format, 260000.0)

            cardCarOne.setOnClickListener {
                val intent = Intent(this@MainActivity, OrderActivity::class.java)
                intent.putExtra("CAR_NAME", "BMW M3 (F80 generation)")
                intent.putExtra("CAR_PRICE", 38000.0)
                intent.putExtra("CAR_BADGE", "BMW")
                startActivity(intent)
                finish()
            }

            cardCarTwo.setOnClickListener {
                val intent = Intent(this@MainActivity, OrderActivity::class.java)
                intent.putExtra("CAR_NAME", "Mercedes-Benz CLA-Class (Second Generation)")
                intent.putExtra("CAR_PRICE", 46400.0)
                intent.putExtra("CAR_BADGE", "MB")
                startActivity(intent)
                finish()
            }

            cardCarThree.setOnClickListener {
                val intent = Intent(this@MainActivity, OrderActivity::class.java)
                intent.putExtra("CAR_NAME", "Porsche 911 GT3 RS (991.1 Generation)")
                intent.putExtra("CAR_PRICE", 189000.0)
                intent.putExtra("CAR_BADGE", "911")
                startActivity(intent)
                finish()
            }

            cardCarFour.setOnClickListener {
                val intent = Intent(this@MainActivity, OrderActivity::class.java)
                intent.putExtra("CAR_NAME", "Ferrari 488 Spider")
                intent.putExtra("CAR_PRICE", 260000.0)
                intent.putExtra("CAR_BADGE", "488")
                startActivity(intent)
                finish()
            }
        }
    }
}
