package com.warely.intern.pos

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QuickSummaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quick_summary)

        val orderDetails = findViewById<TextView>(R.id.summaryText)
        val orderTotal = findViewById<TextView>(R.id.totalText)
        val checkoutBtn = findViewById<Button>(R.id.checkoutBtn)

        // Get data from intent
        val summary = intent.getStringExtra("ORDER_SUMMARY")
        val total = intent.getStringExtra("ORDER_TOTAL")

        orderDetails.text = summary
        orderTotal.text = total

        checkoutBtn.setOnClickListener {
            Toast.makeText(this, "✅ Order Checked Out Successfully!", Toast.LENGTH_SHORT).show()
            finish() // Close page after checkout
        }
    }
}
