package com.warely.intern.pos

import androidx.appcompat.widget.Toolbar
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.warely.intern.pos.adapter.ProductAdapter
import com.warely.intern.pos.model.Product
import com.warely.intern.pos.model.OrderItem

class MainActivity : AppCompatActivity(), ProductAdapter.OnProductClickListener {

    private lateinit var recyclerView: RecyclerView
    private lateinit var orderPlacedBtn: Button
    private val cart = mutableListOf<OrderItem>()
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Tasty Bites"
        recyclerView = findViewById(R.id.recyclerView)
        orderPlacedBtn = findViewById(R.id.orderSummaryBtn) // Make sure your XML button has this ID

        // Sample Menu
        val menuItems = listOf(
            Product("Pizza", 199.0, R.drawable.pizza),
            Product("Burger", 99.0, R.drawable.burger),
            Product("Pasta", 149.0, R.drawable.pasta),
            Product("Fries", 79.0, R.drawable.fries),
            Product("Coke", 49.0, R.drawable.coke)
        )

        adapter = ProductAdapter(menuItems, this)
        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter

        // Place Order button
        // Place Order button
        orderPlacedBtn.setOnClickListener {
            if (cart.isEmpty()) {
                Toast.makeText(this, "Please select items to order!", Toast.LENGTH_SHORT).show()
            } else {
                // Prepare order summary with quantities
                val itemsText = cart.joinToString("\n") { "${it.product.name} x ${it.quantity}" }
                val total = cart.sumOf { it.getTotalPrice() }

                // Send to QuickSummaryActivity
                val intent = Intent(this, QuickSummaryActivity::class.java)
                intent.putExtra("ORDER_SUMMARY", itemsText)
                intent.putExtra("ORDER_TOTAL", "₹ $total")
                startActivity(intent)
            }
        }

    }

    // Add item to cart
    // Add item to cart
    override fun onAddToCart(product: Product) {
        val existingItem = cart.find { it.product.name == product.name }
        if (existingItem != null) {
            existingItem.quantity += 1
        } else {
            cart.add(OrderItem(product))
        }
        Toast.makeText(this, "${product.name} added!", Toast.LENGTH_SHORT).show()
    }

}
