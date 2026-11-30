package com.example.notas.ui.notas

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.notas.data.sampleNotes
import com.example.notas.ui.theme.ListaNotasTheme

// TopAppBar de Material 3 todavía pide esta anotación
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen() {
    // Estado elevado: la lista vive en el padre (en el tema 4 pasará al ViewModel)
    var notes by remember { mutableStateOf(sampleNotes) }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis notas") }
                // TAREA: añade en actions un interruptor (Switch o IconButton)
                // para cambiar entre NoteList y NoteGrid
            )
        }
    ) { innerPadding ->
        NoteList(
            notes = notes,
            // Sin .show() el Toast se crea pero no aparece
            onNoteClick = { id ->
                Toast.makeText(context, "Nota $id", Toast.LENGTH_SHORT).show()
            },
            // Una lista nueva sin esa nota: Compose detecta el cambio y animateItem lo anima
            onNoteLongClick = { note -> notes = notes - note },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NotesScreenPreview() {
    ListaNotasTheme {
        NotesScreen()
    }
}
