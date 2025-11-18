package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class HomePageActivity : AppCompatActivity() {
    private val TAG = "HomePageActivity"
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_homepage)

        // Educational button (in the grid) - no ID in layout
        val categoriesGrid = findViewById<GridLayout>(R.id.categoriesGrid)
        if (categoriesGrid != null) {
            // Find the Educational button (it's the 5th button in the grid)
            val educationalButton = categoriesGrid.getChildAt(4)
            if (educationalButton is Button) {
                educationalButton.setOnClickListener {
                    Log.d(TAG, "Educational button clicked")
                    val intent = Intent(this, Book2Activity::class.java)
                    startActivity(intent)
                }
            }
        }

        // Bottom navigation click handlers
        findViewById<ImageButton>(R.id.homeButton).setOnClickListener {
            // Already on home page, no need to navigate
        }

        findViewById<ImageButton>(R.id.cartButton).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
            finish()
        }

        findViewById<ImageButton>(R.id.profileButton).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }

        // Novel button click handler
        findViewById<Button>(R.id.novelbtn).setOnClickListener {
            // Simple, direct navigation to BookListActivity
            val intent = Intent()
            intent.setClass(this, BookListActivity::class.java)
            startActivity(intent)
        }
        
        // Fiction button click handler
        findViewById<Button>(R.id.fictionbtn).setOnClickListener {
            // Simple, direct navigation to BookListActivity
            val intent = Intent()
            intent.setClass(this, BookListActivity::class.java)
            startActivity(intent)
        }
        
        // Harry Potter book click handler
        findViewById<ImageView>(R.id.imageView2).setOnClickListener {
            Log.d(TAG, "Harry Potter book clicked")
            val intent = Intent(this, Book2Activity::class.java)
            startActivity(intent)
        }
    }
} 