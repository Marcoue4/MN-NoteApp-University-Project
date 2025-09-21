package com.example.mn_noteapp.data

class NoteRepository(private val dao: NoteDao) {
    val notes = dao.getNotes()
    suspend fun insert(note: Note) = dao.insert(note)
    suspend fun delete(note: Note) = dao.delete(note)
}