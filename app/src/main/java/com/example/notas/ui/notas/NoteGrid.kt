package com.example.notas.ui.notas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notas.data.Note

// Cuadrícula de notas como tarjetas.
// Se usa en la tarea: cambiar entre la lista y la cuadrícula desde la TopAppBar
@Composable
fun NoteGrid(
    notes: List<Note>,
    onNoteClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        // Tantas columnas como quepan, cada una de al menos 160 dp
        columns = GridCells.Adaptive(minSize = 160.dp),
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(notes, key = { it.id }) { note ->
            // Card con onClick: toda la tarjeta es pulsable
            Card(onClick = { onNoteClick(note.id) }) {
                NoteRow(note)
            }
        }
    }
}
