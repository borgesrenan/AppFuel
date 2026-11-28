package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Result : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val distance = intent.getIntExtra("DISTANCE", 0)
        val price = intent.getDoubleExtra("PRICE", 0.0)
        val consumption = intent.getIntExtra("CONSUMPTION", 0)
        val totalCost = intent.getDoubleExtra("TOTAL_COST", 0.0)

        val btnResultNew = findViewById<Button>(R.id.btnResultNew)

        val tvTripResult = findViewById<TextView>(R.id.tvTripPrice)
        tvTripResult.text = totalCost.toString()

        val fuelPrice = findViewById<TextView>(R.id.tvFuelPriceResult)
        fuelPrice.text = price.toString()

        val consumptionTrip = findViewById<TextView>(R.id.tvConsumptionResult)
        consumptionTrip.text = consumption.toString()

        val distanceTrip = findViewById<TextView>(R.id.tvDistanceResult)
        distanceTrip.text = distance.toString()

        btnResultNew.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}