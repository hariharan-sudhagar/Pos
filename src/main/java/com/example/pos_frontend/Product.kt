package com.example.pos_frontend

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val image_url: String? // nullable
)
