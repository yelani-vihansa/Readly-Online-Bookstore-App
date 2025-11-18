package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.readly.databinding.ActivityCardpaymentBinding

class CardPaymentActivity : AppCompatActivity() {
    private val TAG = "CardPaymentActivity"
    private lateinit var binding: ActivityCardpaymentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCardpaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()

        // Initialize views and set up click listeners
        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Back button
        binding.btnBack.setOnClickListener {
            Log.d(TAG, "Back button clicked")
            
            finish()
        }

        // Cancel button
        binding.btnCancel.setOnClickListener {
            Log.d(TAG, "Cancel button clicked")
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Pay button
        binding.btnPay.setOnClickListener {
            Log.d(TAG, "Pay button clicked")
            // Validate card details
            if (validateCardDetails()) {
                // Navigate to success page
                val intent = Intent(this, SuccessActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

        // Card type selection
        binding.ivMastercard.setOnClickListener {
            Log.d(TAG, "Mastercard selected")
            // Handle mastercard selection
            binding.ivMastercard.alpha = 1.0f
            binding.ivVisa.alpha = 0.5f
        }

        binding.ivVisa.setOnClickListener {
            Log.d(TAG, "Visa selected")
            // Handle visa selection
            binding.ivVisa.alpha = 1.0f
            binding.ivMastercard.alpha = 0.5f
        }
    }

    private fun validateCardDetails(): Boolean {
        val etCardNumber = binding.etCardNumber
        val etExpirationMonth = binding.etExpirationMonth
        val etExpirationYear = binding.etExpirationYear
        val etCVN = binding.etCVN

        // Simple validation - check if fields are not empty
        if (etCardNumber.text.toString().trim().isEmpty()) {
            etCardNumber.error = "Card number is required"
            return false
        }

        if (etExpirationMonth.text.toString().trim().isEmpty()) {
            etExpirationMonth.error = "Expiration month is required"
            return false
        }

        if (etExpirationYear.text.toString().trim().isEmpty()) {
            etExpirationYear.error = "Expiration year is required"
            return false
        }

        if (etCVN.text.toString().trim().isEmpty()) {
            etCVN.error = "CVN is required"
            return false
        }

        // Additional validations
        val cardNumber = etCardNumber.text.toString().trim()
        if (cardNumber.length < 16 || cardNumber.length > 19) {
            etCardNumber.error = "Invalid card number length"
            return false
        }

        val month = etExpirationMonth.text.toString().trim().toIntOrNull()
        if (month == null || month < 1 || month > 12) {
            etExpirationMonth.error = "Invalid month"
            return false
        }

        val year = etExpirationYear.text.toString().trim().toIntOrNull()
        if (year == null || year < 23) {
            etExpirationYear.error = "Invalid year"
            return false
        }

        val cvn = etCVN.text.toString().trim()
        if (cvn.length != 3) {
            etCVN.error = "CVN must be 3 digits"
            return false
        }

        return true
    }
} 