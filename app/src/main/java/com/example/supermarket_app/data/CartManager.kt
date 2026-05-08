package com.example.supermarket_app.data

import androidx.compose.runtime.mutableStateListOf
import com.example.supermarket_app.models.Product

object CartManager {
    val cartItems = mutableStateListOf<Product>()

    fun addToCart(product: Product) {
        cartItems.add(product)
    }

    // NUEVO: Función para eliminar un producto
    fun removeFromCart(product: Product) {
        cartItems.remove(product)
    }

    fun getTotalPrice(): Double {
        return cartItems.sumOf { it.price }
    }
}