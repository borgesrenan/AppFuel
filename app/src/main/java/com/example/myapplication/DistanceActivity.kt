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
import java.time.Instant

class DistanceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distance)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //getting data from previous screen
        val fuelPrice = intent.getDoubleExtra("FUEL_PRICE", 0.0)

        val btnDistanceNext = findViewById<Button>(R.id.btnDistanceNext)
        val edtDistance = findViewById<EditText>(R.id.edtDistance)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarDistance)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)


        btnDistanceNext.setOnClickListener {

            val distance = edtDistance.text.toString().toInt()
            val intent = Intent(this, ConsumptionActivity::class.java)
            intent.putExtra("FUEL_PRICE", fuelPrice)
            intent.putExtra("DISTANCE", distance)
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