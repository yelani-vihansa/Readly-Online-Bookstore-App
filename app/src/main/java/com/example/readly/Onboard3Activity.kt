package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class Onboard3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard3)

        // Hide the action bar
        supportActionBar?.hide()

        // Set up get started button click listener - Navigates to SignupActivity
        val btnGetStarted = findViewById<MaterialButton>(R.id.btnGetStarted)
        btnGetStarted.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
            finish()
        }

        // Set up back button click listener
        // Back button - simply go back to Onboard1
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            startActivity(Intent(this, Onboard2Activity::class.java))
        }
    }
}