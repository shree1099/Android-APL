package com.example.tourism

// This file now correctly uses the Attraction data class constructor.
object SearchRepository {
    fun getAllSearchableItems(): List<Attraction> {
        return listOf(
            Attraction("Mahalaxmi Temple", "Ancient temple of Shakti.", "A historic temple and a major pilgrimage site.", R.drawable.mahalaxmi_temple, "Mahalaxmi Temple, Kolhapur", ""),
            Attraction("New Palace", "A historic palace and museum.", "An architectural marvel housing a royal museum.", R.drawable.new_palace, "New Palace, Kolhapur", ""),
            Attraction("Rankala Lake", "A scenic, man-made lake.", "A popular spot for boating and evening strolls.", R.drawable.rankala_lake, "Rankala Lake, Kolhapur", ""),
            Attraction("Panhala Fort", "A large, historic fort.", "One of the largest forts in the Deccan with panoramic views.", R.drawable.panhala_fort, "Panhala Fort, Panhala", ""),
            Attraction("Jyotiba Temple", "A revered pilgrimage site.", "Situated on a hill, this temple is known for its vibrant celebrations.", R.drawable.jyotiba_templa, "Jyotiba Temple, Wadi Ratnagiri", ""),
            Attraction("Tambda & Pandhra Rassa", "Iconic spicy mutton curries.", "The soul of Kolhapuri non-vegetarian cuisine.", R.drawable.mutton_thali, "Restaurants in Kolhapur", "• Hotel Opal"),
            Attraction("Kolhapuri Misal", "Spicy sprouted bean curry.", "A famously spicy and flavorful breakfast dish.", R.drawable.kolhapuri_missal, "Misal joints in Kolhapur", "• Phadatare Misal Kendra"),
            Attraction("Kolhapuri Chappal", "Handcrafted leather footwear.", "These iconic handcrafted leather sandals are a must-buy souvenir.", R.drawable.kolhapuri_chappal, "Mahadwar Road, Kolhapur", "• Shops on Mahadwar Road"),
            Attraction("Kolhapuri Jaggery (Gul)", "Pure, organic jaggery.", "Kolhapur is a major producer of high-quality, chemical-free jaggery.", R.drawable.kolhapuri_jaggery, "Shahupuri Jaggery Market, Kolhapur", "• Shahupuri Market Yard"),
            Attraction("Kusti (Wrestling)", "Traditional Indian wrestling.", "Kolhapur is the heartland of Indian wrestling, known as Kusti.", R.drawable.kusti_wrestling, "Khasbag Maidan, Kolhapur", ""),
            Attraction("Mahadwar Road", "The bustling heart of the market.", "The main street leading to the Mahalaxmi Temple, lined with shops.", R.drawable.mahadwar_road, "Mahadwar Road, Kolhapur", "")
        )
    }
}