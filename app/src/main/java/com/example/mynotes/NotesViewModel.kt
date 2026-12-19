package com.example.mynotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NotesViewModel(private val repository: NoteRepository) : ViewModel(){
    val allNotes = repository.allNotes

    fun insertNote(title: String,body: String){
        viewModelScope.launch {
            val note = NoteEntity(title = title, body = body)
            repository.insertNote(note)
        }
    }

    fun updateNote(note: NoteEntity){
        viewModelScope.launch {
            repository.updateNote(note)
        }
    }

    fun deleteNote(note: NoteEntity){
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
}