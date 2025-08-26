package com.warely.intern.pos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.warely.intern.pos.R
import com.warely.intern.pos.model.Product

class ProductAdapter(
    private val productList: List<Product>,
    private val listener: OnProductClickListener? = null   // ✅ listener is now optional
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    interface OnProductClickListener {
        fun onAddToCart(product: Product)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.productName.text = product.name
        holder.productPrice.text = "₹ ${product.price}"
        holder.productImage.setImageResource(product.imageResId)

        // ✅ Only call listener if it's not null
        holder.addToCartBtn.setOnClickListener {
            listener?.onAddToCart(product)
        }
    }

    override fun getItemCount(): Int = productList.size

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productName: TextView = itemView.findViewById(R.id.productName)
        val productPrice: TextView = itemView.findViewById(R.id.productPrice)
        val productImage: ImageView = itemView.findViewById(R.id.productImage)
        val addToCartBtn: Button = itemView.findViewById(R.id.addToCartBtn)
    }
}
