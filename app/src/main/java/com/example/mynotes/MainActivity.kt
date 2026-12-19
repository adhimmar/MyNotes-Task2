package com.example.mynotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.mynotes.ui.theme.MynotesTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = NoteDatabase.getDatabase(applicationContext)
        val repository = NoteRepository(database.noteDao())
        val factory = NotesViewModelFactory(repository)
        val notesViewModel = ViewModelProvider(this,factory)
            .get(NotesViewModel::class.java)
        setContent {
            MynotesTheme {
                var showAddNoteDialog by remember { mutableStateOf(false) }
                var selectedNote by remember {
                    mutableStateOf<NoteEntity?>(null)
                }
                var noteToDelete by remember { mutableStateOf<NoteEntity?>(null) }
                Scaffold(modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFFFF9EF),
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = {
                                showAddNoteDialog = true
                            },
                            containerColor = Color(0xFF7656D6),
                            contentColor = Color.White
                        ) {
                            Text(
                                text = "+",
                                style = MaterialTheme.typography.headlineMedium
                            )
                        }
                    },
                    )   { innerPadding ->
                    NotesScreen(
                        notesViewModel = notesViewModel,
                        onEditNote = { note ->
                            selectedNote = note
                        },
                        onDeleteNote = { noteToDelete = it },
                        modifier = Modifier.padding(innerPadding)
                    )
                    if (showAddNoteDialog) {
                        AddNoteDialog(
                            onDismiss = {
                                showAddNoteDialog = false
                            },
                            onSave = { title, body ->
                                notesViewModel.insertNote(title, body)
                                showAddNoteDialog = false
                            }
                        )
                    }
                    if (selectedNote != null) {
                        EditNoteDialog(
                            note = selectedNote!!,
                            onDismiss = {
                                selectedNote = null
                            },
                            onSave = { updatedNote ->
                                notesViewModel.updateNote(updatedNote)
                                selectedNote = null
                            }
                        )
                    }

                    if (noteToDelete != null) {
                        AlertDialog(
                            onDismissRequest = {
                                noteToDelete = null
                            },
                            title = {
                                Text("Delete Note?")
                            },
                            text = {
                                Text("Are you sure you want to delete this note?")
                            },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        notesViewModel.deleteNote(noteToDelete!!)
                                        noteToDelete = null
                                    }
                                ) {
                                    Text("Delete", color = Color(0xFFD94B65))
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        noteToDelete = null
                                    }
                                ) {
                                    Text("Cancel")
                                }
                            },
                            containerColor = Color(0xFFFFF9EF),
                            titleContentColor = Color(0xFF292943)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 24.dp)) {
        Text(
            text = "MyNotes",
            style = MaterialTheme.typography.headlineMedium
        )
//        Spacer(modifier = modifier.height(8.dp))
    }
}

@Composable
fun NoteCard(id: Int,
             title: String,
             body: String,
             createdAt: Long,
             onEdit: () -> Unit,
             onDelete: () -> Unit
             ){
    val cardColors = listOf(
        Color(0xFFFFF0C9), // Soft Yellow
        Color(0xFFDDF4E7), // Soft Green
        Color(0xFFE6E0FF), // Soft Purple
        Color(0xFFFFE1E8), // Soft Pink
        Color(0xFFDDEEFF)  // Soft Blue
    )
    val formattedDateTime = SimpleDateFormat(
        "dd MMM yyyy • hh:mm a",
        Locale.getDefault()
    ).format(Date(createdAt))
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardColors[
                (id - 1) % cardColors.size
            ]
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF292943)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF626278)
            )
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "🕒 $formattedDateTime",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF77778B)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onEdit
                ) {
                    Text(
                        text = "✎ Edit",
                        color = Color(0xFF6650B8)
                    )
                }

                TextButton(
                    onClick = onDelete
                ) {
                    Text(
                        text = "✕ Delete",
                        color = Color(0xFFD94B65)
                    )
                }
            }
        }
    }
}

@Composable
fun NotesScreen(
    notesViewModel: NotesViewModel,
    onEditNote: (NoteEntity) -> Unit,
    onDeleteNote: (NoteEntity) -> Unit,
    modifier: Modifier = Modifier
){
    val notes = notesViewModel.allNotes.collectAsState(
        initial = emptyList()
    ).value

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Text(
            text = "MyNotes",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF292943),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Capture your ideas and stay organized ✨",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF77778B)
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (notes.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 100.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "📝",
                    style = MaterialTheme.typography.displayLarge
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "No Notes Yet!",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFF292943),
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "You haven't created any notes yet.",
                    color = Color(0xFF77778B)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Tap the + button to add your first note.",
                    color = Color(0xFF7656D6),
                    fontWeight = FontWeight.Medium
                )
            }
        } else {
            LazyColumn {
                items(notes) { note ->
                    NoteCard(
                        id = note.id,
                        title = note.title,
                        body = note.body,
                        createdAt = note.createdAt,
                        onEdit = {
                            onEditNote(note)
                        },
                        onDelete = {
                            onDeleteNote(note)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AddNoteDialog(
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFFF5F6FC),
        titleContentColor = Color(0xFF292943),
        title = {
            Text("Add New Note")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Note Title") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0xFF292943),
                        unfocusedTextColor = Color(0xFF292943),
                        focusedBorderColor = Color(0xFF7656D6),
                        unfocusedBorderColor = Color(0xFFB8B4CC),
                        focusedLabelColor = Color(0xFF7656D6),
                        unfocusedLabelColor = Color(0xFF77778B),
                        cursorColor = Color(0xFF7656D6)
                    )
                )

                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text("Note Body") },
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0xFF292943),
                        unfocusedTextColor = Color(0xFF292943),
                        focusedBorderColor = Color(0xFF7656D6),
                        unfocusedBorderColor = Color(0xFFB8B4CC),
                        focusedLabelColor = Color(0xFF7656D6),
                        unfocusedLabelColor = Color(0xFF77778B),
                        cursorColor = Color(0xFF7656D6)
                    )
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (title.isNotBlank() && body.isNotBlank()) {
                        onSave(title, body)
                    }
                }
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun EditNoteDialog(
    note: NoteEntity,
    onDismiss: () -> Unit,
    onSave: (NoteEntity) -> Unit
) {
    var title by remember { mutableStateOf(note.title) }
    var body by remember { mutableStateOf(note.body) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFFF5F6FC),
        titleContentColor = Color(0xFF292943),
        title = {
            Text("Edit Note")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Note Title") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0xFF292943),
                        unfocusedTextColor = Color(0xFF292943),
                        focusedBorderColor = Color(0xFF7656D6),
                        unfocusedBorderColor = Color(0xFFB8B4CC),
                        focusedLabelColor = Color(0xFF7656D6),
                        unfocusedLabelColor = Color(0xFF77778B),
                        cursorColor = Color(0xFF7656D6)
                    )
                )

                OutlinedTextField(
                    value = body,
                    onValueChange = { body = it },
                    label = { Text("Note Body") },
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0xFF292943),
                        unfocusedTextColor = Color(0xFF292943),
                        focusedBorderColor = Color(0xFF7656D6),
                        unfocusedBorderColor = Color(0xFFB8B4CC),
                        focusedLabelColor = Color(0xFF7656D6),
                        unfocusedLabelColor = Color(0xFF77778B),
                        cursorColor = Color(0xFF7656D6)
                    )
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (title.isNotBlank() && body.isNotBlank()) {
                        onSave(note.copy(title = title, body = body))
                    }
                }
            ) {
                Text("Update")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MynotesTheme {
        Greeting("Android")
    }
}