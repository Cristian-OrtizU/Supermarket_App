package com.example.supermarket_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.supermarket_app.data.CartManager

@Composable
fun CartScreen(onNavigateToCheckout: () -> Unit) {
    val cartItems = CartManager.cartItems
    val total = CartManager.getTotalPrice()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Mi Carrito 🛒", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        if (cartItems.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Tu carrito está vacío", color = Color.Gray)
            }
        } else {
            // Lista de productos agregados
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { product ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Agrupamos la imagen y el nombre a la izquierda
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = product.imageUrl, fontSize = 22.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = product.name, fontSize = 18.sp)
                        }

                        // Agrupamos el precio y el botón de borrar a la derecha
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "$${product.price}", fontWeight = FontWeight.Bold)
                            IconButton(onClick = { CartManager.removeFromCart(product) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar",
                                    tint = Color.Red
                                )
                            }
                        }
                    }
                    Divider() // Línea separadora
                }
            }

            // Sección del Total y Pagar
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Total:", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                // Usamos String.format para que el total siempre muestre 2 decimales
                Text(text = "$${String.format("%.2f", total)}", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF27AE60))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { onNavigateToCheckout() }, // <-- Agregamos la acción aquí
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Proceder al Pago", fontSize = 18.sp)
            }
        }
    }
}