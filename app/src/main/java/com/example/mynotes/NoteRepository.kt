package com.example.mynotes

import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao){
    val allNotes: Flow<List<NoteEntity>> = noteDao.getAllNotes()

    suspend fun insertNote(note: NoteEntity){
        noteDao.insertNote(note)
    }

    suspend fun updateNote(note: NoteEntity){
        noteDao.updateNote(note)
    }

    suspend fun deleteNote(note: NoteEntity){
        noteDao.deleteNote(note)
    }
}