# ListaNotas

Ejercicio de la lección **Lista desplazable Jetpack Compose** del curso DEINT Jetpack Compose
([apuntes](https://moronlu18.com/wordpress/stm-lessons/crear-una-lista/)).

Lista de notas de `com.example.notas` (la misma app que se amplía en el tema 4) hecha con
`LazyColumn`: claves, botón «Volver arriba», clic con `Toast` y borrado con pulsación larga.

## Estructura

| Fichero | Qué contiene |
|---|---|
| `data/Note.kt` | Modelo `Note` con `id` único y 30 notas de ejemplo |
| `ui/notas/NoteRow.kt` | Diseño de cada fila (título y contenido) |
| `ui/notas/NoteList.kt` | `LazyColumn` con `key`, `animateItem`, `combinedClickable` y botón «Volver arriba» con `LazyListState` |
| `ui/notas/NoteGrid.kt` | `LazyVerticalGrid` con tarjetas, lista para la tarea |
| `ui/notas/NotesScreen.kt` | `Scaffold` con `TopAppBar`; guarda la lista y decide qué hace cada evento |
| `ui/theme/Theme.kt` | Tema de Material 3 con color dinámico |

## Qué comprobar

1. Al bajar por la lista aparece el botón «Volver arriba»; al pulsarlo la lista sube con animación.
2. Un clic en una nota muestra un `Toast` con su número.
3. Una pulsación larga borra la nota y las demás se recolocan con animación.
4. Gracias a `key = { it.id }`, al borrar una nota el estado no pasa a la fila de al lado.

## Tarea

Añade un interruptor en la `TopAppBar` para cambiar entre la lista (`NoteList`) y la
cuadrícula (`NoteGrid`). La cuadrícula ya está hecha en `NoteGrid.kt`.

Pista: guarda en `NotesScreen` un estado `var verCuadricula by rememberSaveable { mutableStateOf(false) }`
y elige qué composable mostrar con un `if`.
