package com.warely.intern.pos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.warely.intern.pos.R
import com.warely.intern.pos.model.OrderItem

class OrderAdapter(
    private val orderList: MutableList<OrderItem>
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemName: TextView = itemView.findViewById(R.id.orderItemName)
        val itemQuantity: TextView = itemView.findViewById(R.id.orderItemQuantity)
        val itemPrice: TextView = itemView.findViewById(R.id.orderItemPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun getItemCount(): Int = orderList.size

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val orderItem = orderList[position]
        holder.itemName.text = orderItem.product.name
        holder.itemQuantity.text = "x${orderItem.quantity}"
        holder.itemPrice.text = "₹${orderItem.getTotalPrice()}"
    }
}
