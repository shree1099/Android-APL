package com.example.tourism

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.Toolbar
import com.google.android.material.appbar.CollapsingToolbarLayout

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val title = intent.getStringExtra("EXTRA_TITLE")
        val imageResId = intent.getIntExtra("EXTRA_IMAGE", 0)
        val longDescription = intent.getStringExtra("EXTRA_LONG_DESC")
        val locationQuery = intent.getStringExtra("EXTRA_LOCATION")
        val recommendations = intent.getStringExtra("EXTRA_RECS")

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        val collapsingToolbar: CollapsingToolbarLayout = findViewById(R.id.toolbar_layout)
        val imageView: ImageView = findViewById(R.id.detailImage)
        val descriptionView: TextView = findViewById(R.id.detailDescription)
        val recommendationsTitle: TextView = findViewById(R.id.recommendationsTitle)
        val recommendationsView: TextView = findViewById(R.id.tvRecommendations)
        val btnViewOnMap: Button = findViewById(R.id.btnViewOnMap)

        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        collapsingToolbar.title = title

        if (imageResId != 0) {
            imageView.setImageResource(imageResId)
        }
        descriptionView.text = longDescription

        if (!recommendations.isNullOrEmpty()) {
            recommendationsTitle.visibility = View.VISIBLE
            recommendationsView.visibility = View.VISIBLE
            recommendationsView.text = recommendations
        }

        if (!locationQuery.isNullOrEmpty()) {
            btnViewOnMap.visibility = View.VISIBLE
            btnViewOnMap.setOnClickListener {
                // --- THIS IS THE NEW, MORE ROBUST MAP CODE ---
                // Create an intent for a map app
                val mapAppUri = Uri.parse("geo:0,0?q=${Uri.encode(locationQuery)}")
                val mapIntent = Intent(Intent.ACTION_VIEW, mapAppUri)
                mapIntent.setPackage("com.google.android.apps.maps")

                // Create an intent for a web browser
                val webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(locationQuery)}")
                val webIntent = Intent(Intent.ACTION_VIEW, webUri)

                // Try to open the map app first
                if (mapIntent.resolveActivity(packageManager) != null) {
                    startActivity(mapIntent)
                }
                // If no map app, open in a web browser
                else if (webIntent.resolveActivity(packageManager) != null) {
                    startActivity(webIntent)
                }
                // If nothing works, show a message
                else {
                    Toast.makeText(this, "No application can handle this request.", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}