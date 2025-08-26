package com.warely.intern.pos.model

data class Product(
    val name: String,
    val price: Double,
    val imageResId: Int   // ✅ added image resource ID
)
