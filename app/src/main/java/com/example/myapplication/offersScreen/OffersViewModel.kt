package com.example.myapplication.offersScreen

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.data.DataSource
import com.example.myapplication.model.Offer

class OffersViewModel : ViewModel() {
    private val defaultOffers = DataSource().defaultList

    val offers = mutableStateListOf<Offer>().apply {
        addAll(defaultOffers)
    }

    // Lab 8: Copies share the favorite state of their original destination.
    private val favorites = mutableStateMapOf<Int, Boolean>()

    fun findOffer(imageId: Int): Offer? = defaultOffers.find { it.imageId == imageId }

    fun isFavorite(imageId: Int): Boolean = imageId in favorites

    fun toggleFavorite(imageId: Int) {
        if (isFavorite(imageId)) {
            favorites.remove(imageId)
        } else {
            favorites[imageId] = true
        }
    }

    fun addItem(offer: Offer){
        val index = offers.indexOf(offer)
        offers.add(index + 1, offer.copy(title = "${offer.title} (Copy)"))
    }

    fun removeItem(offer: Offer){
        offers.remove(offer)
    }

    fun resetList(){
        offers.clear()
        offers.addAll(defaultOffers)
    }
}