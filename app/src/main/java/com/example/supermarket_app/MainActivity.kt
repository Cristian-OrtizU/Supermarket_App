package com.example.supermarket_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.supermarket_app.ui.screens.MainAppScreen // ¡Importamos la nueva pantalla!
import com.example.supermarket_app.ui.theme.Supermarket_AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Supermarket_AppTheme {
                // Ahora llamamos al contenedor principal que tiene la barra inferior
                MainAppScreen()
            }
        }
    }
}