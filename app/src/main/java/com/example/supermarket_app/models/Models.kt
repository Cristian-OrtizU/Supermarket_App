package com.example.supermarket_app.models

data class User(val id: Int, val fullName: String, val email: String)


data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val category: String // <--- Añadimos esto
)