package com.example.pos_frontend

data class OrderResponse(
    val message: String,
    val order_id: Int,
    val total: Double
)
