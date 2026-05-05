package com.example.tourism

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PlaceAdapter(private val places: List<Attraction>) :
    RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder>() {

    class PlaceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.placeImage)
        val name: TextView = itemView.findViewById(R.id.placeName)
        val description: TextView = itemView.findViewById(R.id.placeDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_place, parent, false)
        return PlaceViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlaceViewHolder, position: Int) {
        val place = places[position]
        holder.image.setImageResource(place.image)
        holder.name.text = place.name
        holder.description.text = place.shortDescription

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("EXTRA_TITLE", place.name)
                putExtra("EXTRA_IMAGE", place.image)
                putExtra("EXTRA_LONG_DESC", place.longDescription)
                putExtra("EXTRA_LOCATION", place.locationQuery)
                putExtra("EXTRA_RECS", place.recommendations)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = places.size
}
