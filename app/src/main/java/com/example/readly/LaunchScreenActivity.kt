package com.example.readly

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LaunchScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.launch_screen)

        // Hide the action bar
        supportActionBar?.hide()

        // Delay for 2 seconds and then navigate to Onboard1Activity
        Handler(Looper.getMainLooper()).postDelayed({
            try {
                val intent = Intent(this, Onboard1Activity::class.java)
                startActivity(intent)
                finish()
            } catch (e: Exception) {
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                e.printStackTrace()
            }
        }, 2000) // 2 seconds delay
    }
}