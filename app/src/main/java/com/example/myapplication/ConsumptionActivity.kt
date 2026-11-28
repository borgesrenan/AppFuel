package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class ConsumptionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_consumption)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val fuelPrice = intent.getDoubleExtra("FUEL_PRICE", 0.0)
        println("PRICE: $fuelPrice")
        val distance = intent.getIntExtra("DISTANCE", 0)

        val btnConsumptionCalc = findViewById<Button>(R.id.btnConsumptionCalc)
        val edtConsumption = findViewById<EditText>(R.id.edtConsumption)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarConsumption)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        btnConsumptionCalc.setOnClickListener {

            val consumption = edtConsumption.text.toString().toInt()

            //Calc liters needed
            val litersNeeded = distance / consumption

            //Calc Total Cost
            val totalCost = litersNeeded * fuelPrice

            val intent = Intent(this, Result::class.java)
            intent.putExtra("CONSUMPTION", consumption)
            intent.putExtra("PRICE", fuelPrice)
            intent.putExtra("DISTANCE", distance)
            intent.putExtra("TOTAL_COST", totalCost)
            startActivity(intent)

        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            android.R.id.home -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}