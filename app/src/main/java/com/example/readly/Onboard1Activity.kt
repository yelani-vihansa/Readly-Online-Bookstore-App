package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class Onboard1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_onboard1)

            // Hide the action bar
            supportActionBar?.hide()

            // Set up next button click listener
            val btnNext = findViewById<MaterialButton>(R.id.btnNext)
            btnNext.setOnClickListener {
                try {
                    startActivity(Intent(this, Onboard2Activity::class.java))
                    finish()
                } catch (e: Exception) {
                    Toast.makeText(this, "Error navigating to next screen: ${e.message}", Toast.LENGTH_LONG).show()
                    e.printStackTrace()
                }
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error initializing screen: ${e.message}", Toast.LENGTH_LONG).show()
            e.printStackTrace()
        }
    }
}