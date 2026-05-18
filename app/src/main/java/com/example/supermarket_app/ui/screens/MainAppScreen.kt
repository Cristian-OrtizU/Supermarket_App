package com.example.supermarket_app.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun MainAppScreen() {
    var currentScreen by remember { mutableStateOf("Home") }
    var selectedCategory by remember { mutableStateOf("") }

    Scaffold(
        bottomBar = {
            // Solo dejamos Inicio y Carrito abajo
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") },
                    selected = currentScreen == "Home" || currentScreen == "Category",
                    onClick = { currentScreen = "Home" }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito") },
                    label = { Text("Carrito") },
                    selected = currentScreen == "Cart",
                    onClick = { currentScreen = "Cart" }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                "Home" -> HomeScreen(
                    onCategorySelected = { categoryName ->
                        selectedCategory = categoryName
                        currentScreen = "Category"
                    },
                    onProfileSelected = { currentScreen = "Profile" } // <--- Nueva conexión
                )
                "Cart" -> CartScreen(onNavigateToCheckout = { currentScreen = "Checkout" })

                // ... dentro del when(currentScreen) de MainAppScreen ...
                "Checkout" -> CheckoutScreen(
                    onBackClick = { currentScreen = "Cart" },
                    onOrderConfirmed = { currentScreen = "Success" } // <--- Esta línea dispara el SuccessScreen
                )
                "Success" -> SuccessScreen(
                    onBackToHome = { currentScreen = "Home" } // <--- Esta línea regresa al inicio
                )
                "Category" -> CategoryScreen(
                    categoryName = selectedCategory,
                    onBackClick = { currentScreen = "Home" }
                )
                "Profile" -> ProfileScreen(
                    onNavigateToOrders = { currentScreen = "Orders" }
                )
            }
        }
    }
}