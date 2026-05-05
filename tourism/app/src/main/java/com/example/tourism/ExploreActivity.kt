package com.example.tourism

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExploreActivity : AppCompatActivity() {

    private lateinit var exploreAdapter: ExploreAdapter
    private val allExploreItems = mutableListOf<ExploreItem>()
    private val allSearchableItems = SearchRepository.getAllSearchableItems()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_explore)

        setupRecyclerView()
        setupIntelligentSearch()
    }

    private fun setupRecyclerView() {
        val exploreRecyclerView: RecyclerView = findViewById(R.id.exploreRecyclerView)
        exploreRecyclerView.layoutManager = LinearLayoutManager(this)

        allExploreItems.addAll(
            listOf(
                ExploreItem(
                    "Visit a Talim",
                    "Experience the raw power of Kusti, traditional Indian wrestling, at a local training center.",
                    R.drawable.kusti_wrestling
                ),
                ExploreItem(
                    "Gaga-Bavda Ghat Drive",
                    "A breathtaking monsoon drive through the western ghats with stunning valley views and waterfalls.",
                    R.drawable.radhanagari_dam
                ),
                ExploreItem(
                    "Doodh Katta at Dawn",
                    "Witness a unique, decades-old tradition where milkmen sell fresh milk directly to locals at sunrise.",
                    R.drawable.doodh_katta
                ),
                ExploreItem(
                    "Street Shopping at Mahadwar Road",
                    "Beyond the main shops, find unique trinkets, spices, and local crafts in the bustling lanes.",
                    R.drawable.mahadwar_road
                )
            )
        )

        exploreAdapter = ExploreAdapter(allExploreItems)
        exploreRecyclerView.adapter = exploreAdapter
    }

    private fun setupIntelligentSearch() {
        val etSearch = findViewById<EditText>(R.id.etSearch)

        etSearch.setOnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = etSearch.text.toString().trim()
                performSearch(query)
                return@setOnEditorActionListener true
            }
            return@setOnEditorActionListener false
        }
    }

    private fun performSearch(query: String) {
        val lowerCaseQuery = query.lowercase()

        when (lowerCaseQuery) {
            "places", "famous places" -> {
                navigateToCategory("Famous Places")
                return
            }
            "food", "kolhapuri food" -> {
                navigateToCategory("Kolhapuri Food")
                return
            }
            "shopping" -> {
                navigateToCategory("Shopping")
                return
            }
            "specialities" -> {
                navigateToCategory("Specialities")
                return
            }
        }

        val matchedItem = allSearchableItems.find { it.name.lowercase() == lowerCaseQuery }
        if (matchedItem != null) {
            navigateToDetail(matchedItem)
            return
        }

        filterExploreList(lowerCaseQuery)
    }

    private fun navigateToCategory(categoryTitle: String) {
        val intent = Intent(this, CategoryListActivity::class.java)
        intent.putExtra("CATEGORY_TITLE", categoryTitle)
        startActivity(intent)
    }

    private fun navigateToDetail(item: Attraction) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("EXTRA_TITLE", item.name)
            putExtra("EXTRA_IMAGE", item.image)
            putExtra("EXTRA_LONG_DESC", item.longDescription)
            putExtra("EXTRA_LOCATION", item.locationQuery)
            putExtra("EXTRA_RECS", item.recommendations)
        }
        startActivity(intent)
    }

    private fun filterExploreList(text: String) {
        val filteredList = mutableListOf<ExploreItem>()
        for (item in allExploreItems) {
            if (item.title.lowercase().contains(text) || item.description.lowercase().contains(text)) {
                filteredList.add(item)
            }
        }
        exploreAdapter.filterList(filteredList)
    }
}