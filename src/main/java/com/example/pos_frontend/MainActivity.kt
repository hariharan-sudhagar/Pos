package com.example.pos_frontend

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private val cart = mutableMapOf<Int, Int>() // productId -> quantity
    private var products: List<Product> = emptyList()

    private lateinit var rvProducts: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var btnCheckout: Button
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvProducts = findViewById(R.id.rvProducts)
        tvTotal = findViewById(R.id.tvTotal)
        btnCheckout = findViewById(R.id.btnCheckout)

        rvProducts.layoutManager = GridLayoutManager(this, 2) // Changed to 2 columns for better card layout

        loadProducts()
        btnCheckout.setOnClickListener { showCheckoutDialog() }
    }

    private fun loadProducts() {
        ApiClient.api.getProducts().enqueue(object : Callback<ApiListResponse<List<Product>>> {
            override fun onResponse(
                call: Call<ApiListResponse<List<Product>>>,
                response: Response<ApiListResponse<List<Product>>>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    products = response.body()?.data ?: emptyList()
                    productAdapter = ProductAdapter(products) { product ->
                        addToCart(product)
                    }
                    rvProducts.adapter = productAdapter
                } else {
                    Toast.makeText(this@MainActivity, "Failed to load products", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<ApiListResponse<List<Product>>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Network Error: ${t.localizedMessage}", Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun addToCart(product: Product) {
        val currentQty = cart[product.id] ?: 0
        cart[product.id] = currentQty + 1
        updateTotal()

        // Show feedback
        Toast.makeText(this, "${product.name} added to cart!", Toast.LENGTH_SHORT).show()
    }

    private fun updateTotal() {
        var total = 0.0
        var itemCount = 0

        for ((pid, qty) in cart) {
            val product = products.find { it.id == pid }
            if (product != null) {
                total += product.price * qty
                itemCount += qty
            }
        }

        tvTotal.text = if (itemCount > 0) {
            "₹${String.format("%.2f", total)}"
        } else {
            "₹0.00"
        }

        // Update button text with item count
        btnCheckout.text = if (itemCount > 0) {
            "CHECKOUT ($itemCount items)"
        } else {
            "CHECKOUT"
        }

        btnCheckout.isEnabled = itemCount > 0
    }

    private fun showCheckoutDialog() {
        if (cart.isEmpty()) {
            Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show()
            return
        }

        // Calculate totals for confirmation
        var total = 0.0
        var itemCount = 0
        val cartItems = mutableListOf<String>()

        for ((pid, qty) in cart) {
            val product = products.find { it.id == pid }
            if (product != null) {
                val lineTotal = product.price * qty
                total += lineTotal
                itemCount += qty
                cartItems.add("${product.name} x$qty = ₹${String.format("%.2f", lineTotal)}")
            }
        }

        // Create confirmation dialog
        val message = buildString {
            appendLine("Order Summary:")
            appendLine("━━━━━━━━━━━━━━━━━━━━")
            cartItems.forEach { appendLine(it) }
            appendLine("━━━━━━━━━━━━━━━━━━━━")
            appendLine("Total: ₹${String.format("%.2f", total)}")
            appendLine("Items: $itemCount")
        }

        AlertDialog.Builder(this)
            .setTitle("Confirm Order")
            .setMessage(message)
            .setPositiveButton("CONFIRM") { _, _ ->
                processCheckout()
            }
            .setNegativeButton("CANCEL", null)
            .setNeutralButton("CLEAR CART") { _, _ ->
                clearCart()
            }
            .show()
    }

    private fun processCheckout() {
        // Disable checkout button during processing
        btnCheckout.isEnabled = false
        btnCheckout.text = "PROCESSING..."

        val items = cart.map { OrderItemReq(it.key, it.value) }
        val request = OrderRequest(
            customer_name = "Walk-in Customer", // You can add customer name input if needed
            payment_method = "Cash", // You can add payment method selection if needed
            items = items
        )

        ApiClient.api.createOrder(request).enqueue(object : Callback<OrderResponse> {
            override fun onResponse(call: Call<OrderResponse>, response: Response<OrderResponse>) {
                btnCheckout.isEnabled = true

                if (response.isSuccessful && response.body() != null) {
                    val order = response.body()!!
                    showSuccessDialog(order)
                } else {
                    btnCheckout.text = "CHECKOUT"
                    Toast.makeText(this@MainActivity, "Checkout failed. Please try again.", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<OrderResponse>, t: Throwable) {
                btnCheckout.isEnabled = true
                btnCheckout.text = "CHECKOUT"
                Toast.makeText(this@MainActivity, "Network Error: ${t.localizedMessage}", Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun showSuccessDialog(order: OrderResponse) {
        AlertDialog.Builder(this)
            .setTitle("✅ Order Completed!")
            .setMessage("Order #${order.order_id}\nTotal: ₹${String.format("%.2f", order.total)}\n\nThank you for your purchase!")
            .setPositiveButton("NEW ORDER") { _, _ ->
                clearCart()
            }
            .setCancelable(false)
            .show()
    }

    private fun clearCart() {
        cart.clear()
        updateTotal()
        Toast.makeText(this, "Cart cleared", Toast.LENGTH_SHORT).show()
    }
}