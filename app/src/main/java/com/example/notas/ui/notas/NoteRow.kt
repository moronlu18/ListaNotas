package com.example.notas.ui.notas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.notas.data.Note
import com.example.notas.data.sampleNotes
import com.example.notas.ui.theme.ListaNotasTheme

// Diseño de cada fila: se reutiliza en la lista y en la cuadrícula
@Composable
fun NoteRow(note: Note, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(note.title, style = MaterialTheme.typography.titleMedium)
        Text(
            text = note.content,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NoteRowPreview() {
    ListaNotasTheme {
        NoteRow(note = sampleNotes.first())
    }
}
