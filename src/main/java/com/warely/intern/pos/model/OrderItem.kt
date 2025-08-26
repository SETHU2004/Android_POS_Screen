package com.warely.intern.pos.model
data class OrderItem(
    val product: Product,
    var quantity: Int = 1
) {
    fun getTotalPrice(): Double = product.price * quantity
}
