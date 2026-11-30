package com.example.notas.ui.notas

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notas.data.Note
import kotlinx.coroutines.launch

// Lista de notas: LazyColumn con claves, eventos por fila y botón «Volver arriba».
// Es stateless: recibe las notas y avisa al padre con lambdas
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NoteList(
    notes: List<Note>,
    onNoteClick: (Int) -> Unit,
    onNoteLongClick: (Note) -> Unit,
    modifier: Modifier = Modifier
) {
    // 1. Estado de la lista, recordado entre recomposiciones
    val listState = rememberLazyListState()
    // 2. Scope para lanzar corrutinas desde un evento (el clic del botón)
    val scope = rememberCoroutineScope()
    // 3. derivedStateOf: solo recompone cuando el resultado pasa de false a true o al revés,
    //    no con cada píxel de scroll
    val showButton by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 0 }
    }

    Box(modifier.fillMaxSize()) {
        LazyColumn(state = listState) {
            // key: el estado sigue a la nota y no a la posición al borrar o insertar
            items(notes, key = { it.id }) { note ->
                NoteRow(
                    note = note,
                    modifier = Modifier
                        // Anima la fila cuando se añade, se borra o cambia de sitio
                        .animateItem()
                        .combinedClickable(
                            onClick = { onNoteClick(note.id) },
                            onLongClick = { onNoteLongClick(note) },
                            // Texto que lee TalkBack para la pulsación larga
                            onLongClickLabel = "Borrar nota"
                        )
                )
                HorizontalDivider()
            }
        }
        AnimatedVisibility(
            visible = showButton,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            SmallFloatingActionButton(onClick = {
                // 4. animateScrollToItem es suspend: se llama dentro de una corrutina
                scope.launch { listState.animateScrollToItem(0) }
            }) {
                Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Volver arriba")
            }
        }
    }
}
