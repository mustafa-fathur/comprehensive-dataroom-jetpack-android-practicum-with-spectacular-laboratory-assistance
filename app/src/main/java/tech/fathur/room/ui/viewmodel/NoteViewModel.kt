package tech.fathur.room.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import tech.fathur.room.data.local.entity.Note
import tech.fathur.room.data.repository.NoteRepository

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {
    val notes: StateFlow<List<Note>> = repository
        .getAllNotes()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun insert(title: String, description: String) = viewModelScope.launch {
        if (title.isBlank() && description.isBlank()) return@launch
        repository.insert(Note(title = title.trim(), description = description.trim()))
    }

    fun update(id: Long, title: String, description: String) = viewModelScope.launch {
        if (id < 0) return@launch
        repository.update(Note(id = id, title = title.trim(), description = description.trim()))
    }

    fun delete(note: Note) = viewModelScope.launch {
        repository.delete(note = note)
    }
}