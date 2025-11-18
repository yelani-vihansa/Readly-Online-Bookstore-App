package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import android.util.Log
import android.widget.Toast

class BookListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("BookListActivity", "onCreate called")
        setContentView(R.layout.activity_booklist)
        Log.d("BookListActivity", "setContentView completed")

        // Set up back button
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // Set up bottom navigation
        findViewById<ImageButton>(R.id.btnHome).setOnClickListener {
            val intent = Intent(this, HomePageActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.btnCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
            finish()
        }

        findViewById<ImageButton>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }

        // Set up first book card click
        try {
            val cardBook1 = findViewById<CardView>(R.id.cardBook1)
            if (cardBook1 != null) {
                Log.d("BookListActivity", "Found cardBook1")
                cardBook1.setOnClickListener {
                    Log.d("BookListActivity", "First book card clicked")
                    try {
                        val intent = Intent(this, Book1Activity::class.java)
                        startActivity(intent)
                        Log.d("BookListActivity", "Started Book1Activity from card click")
                    } catch (e: Exception) {
                        Log.e("BookListActivity", "Error starting Book1Activity from card: ${e.message}")
                        Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                        e.printStackTrace()
                    }
                }
            } else {
                Log.e("BookListActivity", "cardBook1 is null")
            }
        } catch (e: Exception) {
            Log.e("BookListActivity", "Error setting up cardBook1 click: ${e.message}")
            e.printStackTrace()
        }
        
        // Set up howl image click
        try {
            val ivBook1 = findViewById<ImageView>(R.id.ivBook1)
            if (ivBook1 != null) {
                Log.d("BookListActivity", "Found ivBook1")
                ivBook1.setOnClickListener {
                    Log.d("BookListActivity", "Howl image clicked")
                    try {
                        val intent = Intent(this, Book1Activity::class.java)
                        startActivity(intent)
                        Log.d("BookListActivity", "Started Book1Activity from image click")
                    } catch (e: Exception) {
                        Log.e("BookListActivity", "Error starting Book1Activity from image: ${e.message}")
                        Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                        e.printStackTrace()
                    }
                }
            } else {
                Log.e("BookListActivity", "ivBook1 is null")
            }
        } catch (e: Exception) {
            Log.e("BookListActivity", "Error setting up ivBook1 click: ${e.message}")
            e.printStackTrace()
        }
    }
    
    override fun onResume() {
        super.onResume()
        Log.d("BookListActivity", "onResume called")
    }
}