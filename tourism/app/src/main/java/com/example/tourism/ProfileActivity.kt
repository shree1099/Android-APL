package com.example.tourism

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.google.firebase.auth.FirebaseAuth

class ProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        auth = FirebaseAuth.getInstance()

        val tvUserEmail = findViewById<TextView>(R.id.tvUserEmail)
        val btnSignOut = findViewById<Button>(R.id.btnSignOut)

        val currentUser = auth.currentUser
        if (currentUser != null) {
            tvUserEmail.text = currentUser.email
        } else {
            // This should not happen if the logic is correct, but as a fallback
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        btnSignOut.setOnClickListener {
            auth.signOut()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finishAffinity() // Clear all activities from the back stack
        }
    }
}