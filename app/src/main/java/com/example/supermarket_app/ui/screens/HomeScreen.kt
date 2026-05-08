package com.example.supermarket_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.supermarket_app.data.CartManager
import com.example.supermarket_app.data.MockDatabase
import com.example.supermarket_app.models.Product

@Composable
fun HomeScreen(
    onCategorySelected: (String) -> Unit = {},
    onProfileSelected: () -> Unit = {} // Parámetro para navegar al perfil
) {
    var searchQuery by remember { mutableStateOf("") }

    val filteredProducts = if (searchQuery.isBlank()) {
        MockDatabase.products
    } else {
        MockDatabase.products.filter {
            it.name.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
            .verticalScroll(rememberScrollState())
    ) {
        HeaderSection(
            onProfileClick = onProfileSelected, // Conectamos el clic al perfil
            onLocationClick = { /* Acción silenciosa futura */ },
            onNotificationClick = { /* Acción silenciosa futura */ }
        )

        SearchBarSection(
            query = searchQuery,
            onQueryChange = { searchQuery = it }
        )

        PromoBannerSection(
            onPromoClick = { /* Acción silenciosa futura */ }
        )

        CategoriesSection(
            onCategoryClick = { categoria ->
                onCategorySelected(categoria)
            }
        )

        BestSellersSection(products = filteredProducts)

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun HeaderSection(
    onProfileClick: () -> Unit,
    onLocationClick: () -> Unit,
    onNotificationClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Círculo de perfil (Arriba a la izquierda)
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.LightGray)
                .clickable { onProfileClick() }, // Dispara la navegación
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, contentDescription = "Perfil", tint = Color.White)
        }

        // Selector de ubicación
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { onLocationClick() }
        ) {
            Icon(Icons.Outlined.LocationOn, contentDescription = "Ubicación", tint = Color(0xFF27AE60))
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = "Selecciona una ubicación...", fontSize = 14.sp, color = Color.DarkGray)
        }

        // Campanita de notificaciones
        IconButton(onClick = onNotificationClick) {
            Icon(Icons.Default.Notifications, contentDescription = "Notificaciones")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBarSection(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        placeholder = { Text("Busca tus productos...") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
        shape = RoundedCornerShape(12.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color(0xFF27AE60),
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
fun PromoBannerSection(onPromoClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .padding(horizontal = 16.dp)
            .clickable { onPromoClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("¡Llegaron las", fontSize = 18.sp, color = Color(0xFF2E7D32))
                Text("OFERTAS!", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onPromoClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF27AE60))
                ) {
                    Text("Ver más")
                }
            }
            Text("🛒", fontSize = 60.sp)
        }
    }
}

@Composable
fun CategoriesSection(onCategoryClick: (String) -> Unit) {
    Column(modifier = Modifier.padding(top = 24.dp)) {
        Text(
            text = "Categorías",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val categories = listOf(
                "Despensa" to "🥫", "Bebidas" to "🥤",
                "Frutas" to "🍎", "Lácteos" to "🧀", "Limpieza" to "🧼"
            )
            items(categories) { category ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { onCategoryClick(category.first) }
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(category.second, fontSize = 30.sp)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(category.first, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun BestSellersSection(products: List<Product>) {
    Column(modifier = Modifier.padding(top = 24.dp)) {
        Text(
            text = "Lo más vendido",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))

        if (products.isEmpty()) {
            Text(
                text = "No se encontraron productos :(",
                modifier = Modifier.padding(horizontal = 16.dp),
                color = Color.Gray
            )
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(products) { product ->
                    ProductCardModern(product)
                }
            }
        }
    }
}

@Composable
fun ProductCardModern(product: Product) {
    Card(
        modifier = Modifier.width(160.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = product.imageUrl, fontSize = 60.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "$${product.price}", color = Color(0xFF27AE60), fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { CartManager.addToCart(product) },
                modifier = Modifier.fillMaxWidth().height(36.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF27AE60))
            ) {
                Text("Agregar")
            }
        }
    }
}