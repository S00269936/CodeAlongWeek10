package com.example.codealongweek10

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

/*
DAO - Data Access Object (defines functions the app uses with the db)
For now, only using two operations
1. Create / Save a note
2. Read / Get saved notes
 */

@Dao
interface NoteDao {
    @Insert
    suspend fun insert(note: Note)

    @Query("SELECT * FROM notes ORDER BY id DESC")
    suspend fun getAllNotes(): List<Note>
}