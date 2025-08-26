package com.example.pos_frontend

import android.animation.ObjectAnimator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.request.CachePolicy

class ProductAdapter(
    private val items: List<Product>,
    private val onClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.imgThumb)
        val name: TextView = v.findViewById(R.id.tvName)
        val price: TextView = v.findViewById(R.id.tvPrice)
        val addText: TextView = v.findViewById(R.id.tvAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return VH(v)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, pos: Int) {
        val product = items[pos]
        holder.name.text = product.name
        holder.price.text = "₹${String.format("%.2f", product.price)}"

        // Load product image
        if (!product.image_url.isNullOrEmpty()) {
            holder.img.load(product.image_url) {
                crossfade(true)
                placeholder(android.R.drawable.ic_menu_gallery)
                error(android.R.drawable.ic_menu_close_clear_cancel)
                memoryCachePolicy(CachePolicy.ENABLED)
                diskCachePolicy(CachePolicy.ENABLED)
            }
        } else {
            holder.img.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        // Click animation and feedback
        holder.itemView.setOnClickListener {
            // Animate the card
            val scaleX = ObjectAnimator.ofFloat(holder.itemView, "scaleX", 1.0f, 0.95f, 1.0f)
            val scaleY = ObjectAnimator.ofFloat(holder.itemView, "scaleY", 1.0f, 0.95f, 1.0f)
            scaleX.duration = 150
            scaleY.duration = 150
            scaleX.start()
            scaleY.start()

            // Animate the "TAP TO ADD" text
            val alpha = ObjectAnimator.ofFloat(holder.addText, "alpha", 1.0f, 0.3f, 1.0f)
            alpha.duration = 300
            alpha.start()

            // Call the click handler
            onClick(product)
        }
    }
}