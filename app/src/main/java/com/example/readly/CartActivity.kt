package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // Back button click handler
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            startActivity(Intent(this, HomePageActivity::class.java))
            finish()
        }

        // Proceed to Payment button click handler
        findViewById<AppCompatButton>(R.id.btnCheckout).setOnClickListener {
            startActivity(Intent(this, CardPaymentActivity::class.java))
            finish()
        }

        // Bottom navigation click handlers
        findViewById<ImageButton>(R.id.btnHome).setOnClickListener {
            startActivity(Intent(this, HomePageActivity::class.java))
            finish()
        }

        findViewById<ImageButton>(R.id.btnCart).setOnClickListener {
            // Already in cart, no need to navigate
        }

        findViewById<ImageButton>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }
} 