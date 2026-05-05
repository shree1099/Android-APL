package com.example.tourism

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Handler(Looper.getMainLooper()).postDelayed({
            // Check if user is signed in (non-null) and update UI accordingly.
            val currentUser = FirebaseAuth.getInstance().currentUser
            if (currentUser != null) {
                // User is logged in, go to Home
                startActivity(Intent(this, HomeActivity::class.java))
            } else {
                // User is not logged in, go to Login
                startActivity(Intent(this, LoginActivity::class.java))
            }
            finish() // Close the splash screen
        }, 2000) // Reduced delay to 2 seconds
    }
}