package com.example.supermarket_app.data

import androidx.compose.runtime.mutableStateListOf
import com.example.supermarket_app.models.Product

// NUEVO: Esta clase junta el producto con la cantidad que llevamos
data class CartItem(val product: Product, var quantity: Int = 1)

object CartManager {
    // Ahora guardamos CartItems en lugar de solo Products
    val cartItems = mutableStateListOf<CartItem>()

    fun addToCart(product: Product) {
        // Buscamos si el producto ya está en el carrito
        val existingItem = cartItems.find { it.product.id == product.id }

        if (existingItem != null) {
            // Si ya existe, reemplazamos ese item sumándole 1 a la cantidad
            val index = cartItems.indexOf(existingItem)
            cartItems[index] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            // Si no existe, lo agregamos con cantidad 1
            cartItems.add(CartItem(product = product, quantity = 1))
        }
    }

    fun decreaseQuantity(product: Product) {
        val existingItem = cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            if (existingItem.quantity > 1) {
                // Si hay más de 1, le restamos 1
                val index = cartItems.indexOf(existingItem)
                cartItems[index] = existingItem.copy(quantity = existingItem.quantity - 1)
            } else {
                // Si solo queda 1 y le damos al menos, lo eliminamos del carrito
                cartItems.remove(existingItem)
            }
        }
    }

    fun getTotalPrice(): Double {
        // Multiplicamos el precio del producto por su cantidad
        return cartItems.sumOf { it.product.price * it.quantity }
    }
}