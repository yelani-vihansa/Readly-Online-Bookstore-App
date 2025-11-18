package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    private val TAG = "ProfileActivity"
    private lateinit var etUsername: EditText
    private lateinit var etEmail: EditText
    private lateinit var etContact: EditText
    private lateinit var etAddress: EditText
    private lateinit var btnEdit: Button
    private lateinit var btnSave: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        etUsername = findViewById(R.id.etUsername)
        etEmail = findViewById(R.id.etEmail)
        etContact = findViewById(R.id.etContact)
        etAddress = findViewById(R.id.etAddress)
        btnEdit = findViewById(R.id.btnEdit)
        btnSave = findViewById(R.id.btnSave)
        btnLogout = findViewById(R.id.btnLogout)

        // Initially disable save button
        btnSave.isEnabled = false

        // Set up edit button click listener
        btnEdit.setOnClickListener {
            enableEditing(true)
            btnSave.isEnabled = true
            btnEdit.isEnabled = false
        }

        // Set up save button click listener
        btnSave.setOnClickListener {
            enableEditing(false)
            btnSave.isEnabled = false
            btnEdit.isEnabled = true
            // Here you would typically save the changes to your database
        }

        // Set up logout button click listener
        btnLogout.setOnClickListener {
            Log.d(TAG, "Logout button clicked")
            // Navigate to SignupActivity and clear the activity stack
            val intent = Intent(this, SignupActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Set up back button
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            startActivity(Intent(this, HomePageActivity::class.java))
            finish()
        }

        // Bottom navigation click handlers
        findViewById<ImageButton>(R.id.btnHome).setOnClickListener {
            startActivity(Intent(this, HomePageActivity::class.java))
            finish()
        }

        findViewById<ImageButton>(R.id.btnCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
            finish()
        }

        findViewById<ImageButton>(R.id.btnProfile).setOnClickListener {
            // Already on profile page, no need to navigate
        }
    }

    private fun enableEditing(enabled: Boolean) {
        etUsername.isEnabled = enabled
        etEmail.isEnabled = enabled
        etContact.isEnabled = enabled
        etAddress.isEnabled = enabled
    }
} 