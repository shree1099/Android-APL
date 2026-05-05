// File: app/java/com/example/tourism/CategoryAdapter.kt
package com.example.tourism

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CategoryAdapter(private val categories: List<Category>) :
    RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.categoryImage)
        val title: TextView = itemView.findViewById(R.id.categoryTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun getItemCount() = categories.size

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.image.setImageResource(category.image)
        holder.title.text = category.title

        // --- NEW CODE STARTS HERE ---
        // Set a click listener on the item view
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            // Create an Intent to start the CategoryListActivity
            val intent = Intent(context, CategoryListActivity::class.java)
            // Pass the title of the clicked category to the new activity
            intent.putExtra("CATEGORY_TITLE", category.title)
            context.startActivity(intent)
        }
        // --- NEW CODE ENDS HERE ---
    }
}