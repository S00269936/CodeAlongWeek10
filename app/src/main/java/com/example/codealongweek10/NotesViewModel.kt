package com.example.codealongweek10

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NotesViewModel(
    application: Application
): AndroidViewModel(application){
    //step 1, connect db
    private val database = NotesDatabase.getDatabase(application)
    private val noteDao = database.noteDao()

    //step 2, create a stateflow
    //empty list means no notes when it first starts
    private val _notes = MutableStateFlow<List<Note>>(emptyList())

    //expose our notes as a readonly state flow
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    //step 3, load notes on startup
    init {
        loadNotes()
    }

    //step 4, read notes from the room db
    private fun loadNotes(){
        viewModelScope.launch {
            val savedNotes = noteDao.getAllNotes()

            //update stateflow with saved notes
            _notes.value - savedNotes
        }
    }

    //step 5, function to add a note
    fun addNote(text: String){
        //remove spaces from start or end
        val cleanText = text.trim()

        //don't save empty notes
        if(cleanText.isEmpty()) return

        //start a coroutine associated with the viewmodel
        viewModelScope.launch {
            //create a new note object
            val newNote = Note(text = cleanText)

            //call dao to insert new note into the db
            noteDao.insert(newNote)

            //after saving, retrieve the notes so the ui can update
            _notes.value = noteDao.getAllNotes()
        }
    }
}