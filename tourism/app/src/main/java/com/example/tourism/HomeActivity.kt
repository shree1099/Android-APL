package com.example.tourism

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.lang.Runnable
import kotlin.math.abs

class HomeActivity : AppCompatActivity() {

    private lateinit var imageSlider: ViewPager2
    private val sliderHandler = Handler(Looper.getMainLooper())
    private lateinit var sliderRunnable: Runnable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        setupImageSlider()
        setupCategoryGrid()
        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.setOnItemReselectedListener { /* Do nothing */ }

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    // Already on the home screen
                    true
                }
                R.id.navigation_explore -> {
                    // --- UPDATED CODE ---
                    startActivity(Intent(this, ExploreActivity::class.java))
                    true
                }
                R.id.navigation_profile -> {
                    // --- UPDATED CODE ---
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun setupImageSlider() {
        imageSlider = findViewById(R.id.imageSlider)
        val sliderImages = listOf(
            R.drawable.mahalaxmi_temple,
            R.drawable.rankala_lake,
            R.drawable.new_palace,
            R.drawable.panhala_fort
        )
        imageSlider.adapter = ImageSliderAdapter(sliderImages)

        imageSlider.clipToPadding = false
        imageSlider.clipChildren = false
        imageSlider.offscreenPageLimit = 3
        imageSlider.getChildAt(0).overScrollMode = RecyclerView.OVER_SCROLL_NEVER

        val compositePageTransformer = CompositePageTransformer()
        compositePageTransformer.addTransformer(MarginPageTransformer(40))
        compositePageTransformer.addTransformer { page, position ->
            val r = 1 - abs(position)
            page.scaleY = 0.85f + r * 0.15f
        }
        imageSlider.setPageTransformer(compositePageTransformer)

        sliderRunnable = Runnable {
            var currentItem = imageSlider.currentItem
            currentItem++
            if (currentItem >= sliderImages.size) {
                currentItem = 0
            }
            imageSlider.setCurrentItem(currentItem, true)
            sliderHandler.postDelayed(sliderRunnable, 3000)
        }
    }

    private fun setupCategoryGrid() {
        val categoryRecyclerView: RecyclerView = findViewById(R.id.categoryRecyclerView)
        categoryRecyclerView.layoutManager = GridLayoutManager(this, 2)

        val categories = listOf(
            Category("Famous Places", R.drawable.famous_place),
            Category("Kolhapuri Food", R.drawable.food),
            Category("Shopping", R.drawable.shopping),
            Category("Specialities", R.drawable.speciality)
        )

        val adapter = CategoryAdapter(categories)
        categoryRecyclerView.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        sliderHandler.postDelayed(sliderRunnable, 3000)
    }

    override fun onPause() {
        super.onPause()
        sliderHandler.removeCallbacks(sliderRunnable)
    }
}