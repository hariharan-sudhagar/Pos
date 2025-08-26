package com.example.pos_frontend

data class OrderRequest(
    val customer_name: String? = null,
    val payment_method: String = "Cash",
    val items: List<OrderItemReq>
)

data class OrderItemReq(
    val product_id: Int,
    val qty: Int
)
