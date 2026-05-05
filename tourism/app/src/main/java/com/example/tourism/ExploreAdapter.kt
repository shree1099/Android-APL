package com.example.tourism

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ExploreAdapter(private var items: List<ExploreItem>) : // Changed to var
    RecyclerView.Adapter<ExploreAdapter.ExploreViewHolder>() {

    class ExploreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.exploreItemImage)
        val title: TextView = itemView.findViewById(R.id.exploreItemTitle)
        val description: TextView = itemView.findViewById(R.id.exploreItemDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExploreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_explore, parent, false)
        return ExploreViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExploreViewHolder, position: Int) {
        val item = items[position]
        holder.image.setImageResource(item.image)
        holder.title.text = item.title
        holder.description.text = item.description
    }

    override fun getItemCount() = items.size

    // --- NEW FUNCTION TO UPDATE THE LIST ---
    fun filterList(filteredList: List<ExploreItem>) {
        items = filteredList
        notifyDataSetChanged()
    }
    // --- END OF NEW FUNCTION ---
}