package com.example.myapplication.data

import com.example.myapplication.model.Offer
import com.example.myapplication.R
class DataSource {
    val defaultList = listOf(
        Offer(
            title = "Barcelona, 3 nights" ,
            imageId = R.drawable.offer_1,
            description = "Architecture, markets, and Mediterranean beaches.",
            price = "300 EUR",
            // Lab 8: Full description for the details screen.
            fullDescription = "Spend three nights in Barcelona exploring Gaudí's architecture, the lanes of the Gothic Quarter, and the stalls of La Boqueria. Leave an afternoon for the beachfront promenade at Barceloneta."
        ),
        Offer(
            title = "Maldive, 7 nights",
            imageId = R.drawable.offer_2,
            description = "Coral reefs, turquoise lagoons, and island beaches.",
            price = "1050 EUR",
            // Lab 8: Full description for the details screen.
            fullDescription = "Spend a week in the Maldives exploring coral reefs, swimming in calm lagoons, and relaxing on white-sand beaches. Take a boat trip to see nearby islands and watch the sunset over the Indian Ocean."
        ),
        Offer(
            title = "Thailand, 10 nights",
            imageId = R.drawable.offer_3,
            description = "Temples, street food, and tropical coastlines.",
            price = "1250 EUR",
            // Lab 8: Full description for the details screen.
            fullDescription = "Spend ten nights in Thailand visiting Bangkok's temples and street-food markets. Continue to the coast for limestone cliffs, island boat trips, and days on the beach."
        )
    )
}