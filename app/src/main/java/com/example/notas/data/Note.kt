package com.example.notas.data

// Modelo de la lista: cada nota tiene un id único
data class Note(
    val id: Int,
    val title: String,
    val content: String
)

// Datos de ejemplo para las previews y la pantalla
val sampleNotes = List(30) { i ->
    Note(id = i + 1, title = "Nota ${i + 1}", content = "Contenido de la nota ${i + 1}")
}
