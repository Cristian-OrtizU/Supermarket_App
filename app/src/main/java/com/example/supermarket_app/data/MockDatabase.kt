package com.example.supermarket_app.data

import com.example.supermarket_app.models.Product

object MockDatabase {
    val products = listOf(
        Product(1, "Manzana", 1.50, "🍎", "Frutas"),
        Product(2, "Leche", 2.30, "🥛", "Lácteos"),
        Product(3, "Pan", 1.10, "🍞", "Despensa"),
        Product(4, "Coca Cola", 1.80, "🥤", "Bebidas"),
        Product(5, "Jabón", 3.50, "🧼", "Limpieza"),
        Product(6, "Plátano", 0.80, "🍌", "Frutas"),
        Product(7, "Queso", 4.20, "🧀", "Lácteos"),
        Product(8, "Jugo de Naranja", 2.50, "🧃", "Bebidas")
    )
}