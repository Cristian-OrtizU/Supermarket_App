package com.example.supermarket_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Modelo de datos simulado para los pedidos
data class Order(val id: String, val date: String, val total: Double, val status: String)

// Lista de pedidos de prueba
val mockOrders = listOf(
    Order("00145", "16 Mayo 2026", 45.50, "En camino"),
    Order("00144", "10 Mayo 2026", 120.00, "Entregado"),
    Order("00140", "02 Mayo 2026", 32.20, "Cancelado"),
    Order("00125", "15 Abril 2026", 85.90, "Entregado")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(onBackClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // --- Barra Superior ---
        TopAppBar(
            title = { Text("Mis Pedidos", fontWeight = FontWeight.Bold) },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
        )

        // --- Lista de Pedidos ---
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(mockOrders) { order ->
                OrderCard(order)
            }
        }
    }
}

@Composable
fun OrderCard(order: Order) {
    // Definimos el color según el estado del pedido
    val statusColor = when (order.status) {
        "Entregado" -> Color(0xFF27AE60) // Verde
        "En camino" -> Color(0xFFF39C12) // Naranja
        else -> Color(0xFFE74C3C) // Rojo para cancelado/error
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícono decorativo
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFFF0F9F4),
                modifier = Modifier.size(50.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = null,
                        tint = Color(0xFF27AE60),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Textos del pedido
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "Pedido #${order.id}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = order.date, color = Color.Gray, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = order.status, color = statusColor, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }

            // Precio Total
            Text(
                text = "$${String.format("%.2f", order.total)}",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color(0xFF2D3436)
            )
        }
    }
}