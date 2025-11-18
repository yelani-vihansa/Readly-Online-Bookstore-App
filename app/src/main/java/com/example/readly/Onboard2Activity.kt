package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class Onboard2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard2)

        // Hide the action bar
        supportActionBar?.hide()

        // Next button
        findViewById<MaterialButton>(R.id.btnNext).setOnClickListener {
            startActivity(Intent(this, Onboard3Activity::class.java))
        }

        // Back button - simply go back to Onboard1
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            startActivity(Intent(this, Onboard1Activity::class.java))
        }
    }
}