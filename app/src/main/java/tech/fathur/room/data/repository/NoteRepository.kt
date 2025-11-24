package tech.fathur.room.data.repository

import kotlinx.coroutines.flow.Flow
import tech.fathur.room.data.local.dao.NoteDao
import tech.fathur.room.data.local.entity.Note

class NoteRepository(private val dao: NoteDao) {
    fun getAllNotes(): Flow<List<Note>> = dao.getAllNotes()
    suspend fun insert(note: Note) = dao.insert(note = note)
    suspend fun update(note: Note) = dao.update(note = note)
    suspend fun delete(note: Note) = dao.delete(note = note)
    suspend fun getById(id: Long): Note? = dao.getById(id = id)
}