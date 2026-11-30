package com.example.notas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.notas.ui.notas.NotesScreen
import com.example.notas.ui.theme.ListaNotasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // La app dibuja detrás de las barras del sistema; el Scaffold deja los márgenes
        enableEdgeToEdge()
        setContent {
            ListaNotasTheme {
                NotesScreen()
            }
        }
    }
}
