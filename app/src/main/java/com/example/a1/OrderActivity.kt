package com.example.a1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.a1.databinding.ActivityOrderBinding

class OrderActivity : AppCompatActivity() {

    lateinit var binding : ActivityOrderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sendingInfo()
    }

    private fun sendingInfo() = with(binding) {

        val carName = intent.getStringExtra("CAR_NAME")
        val carPrice = intent.getDoubleExtra("CAR_PRICE",0.0)
        val carBadge = intent.getStringExtra("CAR_BADGE")

        var expressFee = 1700.0
        val discount = carPrice * 0.05
        val discountedPrice = carPrice - discount

        tvSelectedCar.text = carName
        tvItemPrice.text = getString(R.string.price_whole_format,carPrice)
        tvOriginalPrice.text = getString(R.string.original_price_format,carPrice)
        tvCarBadge.text = getString(R.string.badge_format,carBadge)
        tvFinalTotal.text = getString(R.string.total_format,discountedPrice + expressFee)

        when (carBadge) {
            "BMW" -> imgSelectedCar.setImageResource(R.drawable.car_one)
            "MB" -> imgSelectedCar.setImageResource(R.drawable.car_two)
            "911" -> imgSelectedCar.setImageResource(R.drawable.car_three)
            "488" -> imgSelectedCar.setImageResource(R.drawable.car_four)
        }

        optionStandard.setOnClickListener {
            expressFee = 0.0
            imgStandard.setImageResource(R.drawable.bg_radio_checked)
            imgExpress.setImageResource(R.drawable.bg_radio_unchecked)
            tvFinalTotal.text = getString(R.string.total_format,discountedPrice + expressFee)
        }

        optionExpress.setOnClickListener {
            expressFee = 1700.0
            imgStandard.setImageResource(R.drawable.bg_radio_unchecked)
            imgExpress.setImageResource(R.drawable.bg_radio_checked)
            tvFinalTotal.text = getString(R.string.total_format,discountedPrice + expressFee)
        }

        btnPay.setOnClickListener {
            val intent = Intent(this@OrderActivity, SuccessActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
