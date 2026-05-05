package com.example.tourism

// This is the correct "blueprint" for our data.
data class Attraction(
    val name: String,
    val shortDescription: String,
    val longDescription: String,
    val image: Int,
    val locationQuery: String,
    val recommendations: String
)