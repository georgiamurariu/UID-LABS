package com.example.myapplication.model


data class Offer (
    val title: String,
    val imageId: Int,
    val description: String,
    val price: String,
    // Lab 8: Keep the list summary and full details separate.
    val fullDescription: String = description
    )